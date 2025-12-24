package com.floweditor.editor;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class AppState {
    private static final String APP_DIR = System.getProperty("user.home") + "/.myapp/config";
    private static final String STATE_FILE = APP_DIR + "/state.json";

    private static final Map<String, Boolean> categoryExpansionState = new HashMap<>();
    private static final Map<String, Object> generalSettings = new HashMap<>();

    public static void setCategoryExpanded(String category, boolean expanded) {
        categoryExpansionState.put(category, expanded);
        save();
    }

    public static boolean isCategoryExpanded(String category) {
        return categoryExpansionState.getOrDefault(category, false);
    }

    public static void set(String key, Object value) {
        generalSettings.put(key, value);
        save();
    }

    public static String getString(String key, String def) {
        return (String) generalSettings.getOrDefault(key, def);
    }

    public static Boolean getBoolean(String key, Boolean def) {
        return (Boolean) generalSettings.getOrDefault(key, def);
    }

    public static double getDouble(String key, double def) {
        Object val = generalSettings.get(key);
        return (val instanceof Number) ? ((Number) val).doubleValue() : def;
    }

    public static void load() {
        try {
            Path configDir = Paths.get(APP_DIR);
            if (!Files.exists(configDir)) Files.createDirectories(configDir);

            File file = new File(STATE_FILE);
            if (!file.exists()) return;

            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> loaded = mapper.readValue(file, Map.class);

            categoryExpansionState.clear();
            generalSettings.clear();

            if (loaded.containsKey("categories")) {
                categoryExpansionState.putAll((Map<String, Boolean>) loaded.get("categories"));
            }
            if (loaded.containsKey("settings")) {
                generalSettings.putAll((Map<String, Object>) loaded.get("settings"));
            }
        } catch (IOException e) {
            System.err.println("❌ Failed to load app state: " + e.getMessage());
        }
    }

    public static void save() {
        try {
            Map<String, Object> toSave = new HashMap<>();
            toSave.put("categories", categoryExpansionState);
            toSave.put("settings", generalSettings);

            ObjectMapper mapper = new ObjectMapper();
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(STATE_FILE), toSave);
        } catch (IOException e) {
            System.err.println("❌ Failed to save app state: " + e.getMessage());
        }
    }
}
