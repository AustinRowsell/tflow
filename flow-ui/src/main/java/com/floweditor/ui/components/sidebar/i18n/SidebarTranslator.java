
package com.floweditor.ui.components.sidebar.i18n;

import java.util.ResourceBundle;

public class SidebarTranslator {
    private static ResourceBundle bundle = ResourceBundle.getBundle("translations");

    public static String translate(String key) {
        return bundle.containsKey(key) ? bundle.getString(key) : key;
    }
}
