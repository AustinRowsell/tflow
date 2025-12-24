package com.floweditor.editor.theme;

import java.io.*;

public class ThemeDetector {

    public static String detectSystemTheme() {
        String os = System.getProperty("os.name").toLowerCase();

        try {
            if (os.contains("win")) {
                return detectWindowsTheme();
            } else if (os.contains("mac")) {
                return detectMacTheme();
            } else {
                return detectLinuxTheme();
            }
        } catch (Exception e) {
            System.err.println("⚠️ Failed to detect theme: " + e.getMessage());
            return "light";
        }
    }

    private static String detectWindowsTheme() throws Exception {
        Process proc = Runtime.getRuntime().exec(new String[]{
            "reg", "query", "HKEY_CURRENT_USER\\Software\\Microsoft\\Windows\\CurrentVersion\\Themes\\Personalize",
            "/v", "AppsUseLightTheme"
        });
        BufferedReader reader = new BufferedReader(new InputStreamReader(proc.getInputStream()));
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.contains("AppsUseLightTheme")) {
                return line.trim().endsWith("0") ? "dark" : "light";
            }
        }
        return "light";
    }

    private static String detectMacTheme() throws Exception {
        Process proc = Runtime.getRuntime().exec(new String[]{"defaults", "read", "-g", "AppleInterfaceStyle"});
        BufferedReader reader = new BufferedReader(new InputStreamReader(proc.getInputStream()));
        return reader.readLine() != null ? "dark" : "light";
    }

    private static String detectLinuxTheme() {
        String home = System.getProperty("user.home");
        File file = new File(home + "/.config/gtk-3.0/settings.ini");
        if (!file.exists()) return "light";

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("gtk-application-prefer-dark-theme=1")) {
                    return "dark";
                }
            }
        } catch (IOException ignored) {}

        return "light";
    }
}
