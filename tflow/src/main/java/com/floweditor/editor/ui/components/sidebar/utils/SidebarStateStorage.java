
package com.floweditor.editor.ui.components.sidebar.utils;

import com.google.gson.*;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class SidebarStateStorage {
    private static final String STATE_FILE = "sidebar-state.json";

    public static void saveState(Map<String, Boolean> states) {
        try (Writer writer = new FileWriter(STATE_FILE)) {
            new Gson().toJson(states, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Map<String, Boolean> loadState() {
        Map<String, Boolean> states = new HashMap<>();
        try (Reader reader = new FileReader(STATE_FILE)) {
            states = new Gson().fromJson(reader, Map.class);
        } catch (IOException e) {
            System.out.println("No sidebar state file found. Starting fresh.");
        }
        return states;
    }
}
