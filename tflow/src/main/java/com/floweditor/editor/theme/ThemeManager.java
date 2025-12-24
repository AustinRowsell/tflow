package com.floweditor.editor.theme;

import com.floweditor.editor.api.Themeable;

import java.util.ArrayList;
import java.util.List;

public class ThemeManager {
    private static final List<Themeable> registered = new ArrayList<>();

    public static void register(Themeable t) {
        registered.add(t);
    }

    public static void applyToAll() {
        for (Themeable t : registered) {
            t.applyTheme();
        }
    }

    public static void clear() {
        registered.clear();
    }
}
