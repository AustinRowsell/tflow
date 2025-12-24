package com.floweditor.editor.ui.components.accordion;

import io.qt.widgets.QVBoxLayout;
import io.qt.widgets.QWidget;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.prefs.Preferences;

class Accordion extends QWidget {
    private final QVBoxLayout layout;
    private final ArrayList<AccordionSection> sections = new ArrayList<>();
    private static final Preferences prefs = Preferences.userRoot().node("AccordionPrefs");
    private boolean multiExpandEnabled = getStoredMultiExpand();

    public Accordion() {
        layout = new QVBoxLayout(this);
        layout.setSpacing(5);
        layout.setContentsMargins(0, 0, 0, 0);
    }

    public void addSection(String title, QWidget contentWidget) {
        AccordionSection section = new AccordionSection(title, contentWidget, this);
        sections.add(section);
        layout.addWidget(section);
    }

    public void collapseAllExcept(AccordionSection exception) {
        for (AccordionSection section : sections) {
            if (section != exception) {
                section.collapse();
            }
        }
    }

    public static void updateStoredExpandedSections(String sectionTitle, boolean expanded) {
        Set<String> current = getStoredExpandedSections();
        if (expanded) {
            current.add(sectionTitle);
        } else {
            current.remove(sectionTitle);
        }
        prefs.put("expandedMultiple", String.join(",", current));
    }

    public static Set<String> getStoredExpandedSections() {
        String raw = prefs.get("expandedMultiple", "");
        Set<String> set = new HashSet<>();
        for (String s : raw.split(",")) {
            if (!s.isEmpty()) {
                set.add(s);
            }
        }
        return set;
    }

    public void setMultiExpandEnabled(boolean enabled) {
        this.multiExpandEnabled = enabled;
        prefs.putBoolean("multiExpand", enabled);
    }

    public boolean isMultiExpandEnabled() {
        return multiExpandEnabled;
    }

    private static boolean getStoredMultiExpand() {
        return prefs.getBoolean("multiExpand", true);
    }
}