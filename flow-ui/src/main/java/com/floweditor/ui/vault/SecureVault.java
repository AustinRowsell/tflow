package com.floweditor.ui.vault;

import com.google.gson.Gson;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class SecureVault {
    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";
    private static final int KEY_SIZE = 256;
    private static final int ITERATIONS = 65536;
    private static final byte[] SALT = "change_this_salt".getBytes(StandardCharsets.UTF_8); // or generate securely and persist

    private final Map<String, String> data = new ConcurrentHashMap<>();
    private final Map<String, Long> expiryTimestamps = new ConcurrentHashMap<>();
    private final List<String> auditLog = Collections.synchronizedList(new ArrayList<>());
    private SecretKeySpec secretKey;
    private final Gson gson = new Gson();
    private boolean initialized = false;

    private static final SecureVault instance = new SecureVault();

    public static SecureVault getInstance() {
        return instance;
    }

    public void initialize(char[] password) throws Exception {
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        KeySpec spec = new PBEKeySpec(password, SALT, ITERATIONS, KEY_SIZE);
        SecretKey tmp = factory.generateSecret(spec);
        secretKey = new SecretKeySpec(tmp.getEncoded(), "AES");
        initialized = true;
    }

    public void store(String key, String value) {
        checkInitialized();
        data.put(key, value);
        expiryTimestamps.remove(key); // reset expiry on overwrite
        auditLog.add("Stored key: " + key + " @" + System.currentTimeMillis());
    }

    public String retrieve(String key) {
        checkInitialized();
        Long expiry = expiryTimestamps.get(key);
        if (expiry != null && expiry < System.currentTimeMillis()) {
            data.remove(key);
            expiryTimestamps.remove(key);
            auditLog.add("Expired key accessed: " + key);
            return null;
        }
        auditLog.add("Retrieved key: " + key + " @" + System.currentTimeMillis());
        return data.get(key);
    }

    public void persistToDisk(Path path) throws Exception {
        checkInitialized();
        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, new IvParameterSpec(iv));
        String json = gson.toJson(data);
        byte[] encrypted = cipher.doFinal(json.getBytes(StandardCharsets.UTF_8));

        byte[] output = new byte[iv.length + encrypted.length];
        System.arraycopy(iv, 0, output, 0, iv.length);
        System.arraycopy(encrypted, 0, output, iv.length, encrypted.length);
        Files.write(path, output);
    }

    public void loadFromDisk(Path path) throws Exception {
        checkInitialized();
        byte[] input = Files.readAllBytes(path);
        byte[] iv = Arrays.copyOfRange(input, 0, 16);
        byte[] encrypted = Arrays.copyOfRange(input, 16, input.length);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, secretKey, new IvParameterSpec(iv));
        byte[] decrypted = cipher.doFinal(encrypted);
        String json = new String(decrypted, StandardCharsets.UTF_8);
        Map<String, String> loaded = gson.fromJson(json, Map.class);
        data.clear();
        data.putAll(loaded);
    }

    private void checkInitialized() {
        if (!initialized) {
            throw new IllegalStateException("Vault is not initialized with a master password.");
        }
    }

    public Set<String> getKeys() {
        checkInitialized();
        return new HashSet<>(data.keySet());
    }



    public Map<String, String> getReadOnlyMap() {
        checkInitialized();
        return Collections.unmodifiableMap(new HashMap<>(data));
    }

    public Optional<String> searchKey(String query) {
        checkInitialized();
        return data.keySet().stream()
                .filter(k -> k.toLowerCase().contains(query.toLowerCase()))
                .findFirst();
    }

    public void expireKey(String key) {
        checkInitialized();
        data.remove(key);
        expiryTimestamps.remove(key);
        auditLog.add("Manually expired key: " + key);
    }

    public void expireAll() {
        checkInitialized();
        data.clear();
        expiryTimestamps.clear();
        auditLog.add("All keys expired @" + System.currentTimeMillis());
    }

    public void setExpiry(String key, long millisFromNow) {
        checkInitialized();
        if (data.containsKey(key)) {
            expiryTimestamps.put(key, System.currentTimeMillis() + millisFromNow);
            auditLog.add("Expiry set for key: " + key + " in " + millisFromNow + "ms");
        }
    }

    public List<String> getAuditLog() {
        checkInitialized();
        return new ArrayList<>(auditLog);
    }
}
