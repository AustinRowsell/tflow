package com.floweditor.ui.theme;

import io.qt.core.QTemporaryFile;
import io.qt.gui.QColor;
import io.qt.gui.QFont;
import io.qt.gui.QFontDatabase;
import io.qt.widgets.QApplication;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class Theme {

    private static final Map<String, Object> themeData = new HashMap<>();

    public static void registerFonts() {
        registerFont("/icons/fonts/Inter-Regular.ttf");
        registerFont("/icons/fonts/Inter-Bold.ttf");
    }

    private static void registerFont(String path) {
        try (InputStream in = Theme.class.getResourceAsStream(path)) {
            if (in != null) {
                byte[] data = in.readAllBytes();
                QTemporaryFile tempFile = new QTemporaryFile();
                if (tempFile.open()) {
                    tempFile.write(data);
                    tempFile.flush();
                    int id = QFontDatabase.addApplicationFont(tempFile.fileName());
                    String family = QFontDatabase.applicationFontFamilies(id).get(0);
                    System.out.println("✅ Registered font: " + family);
                }
            }
        } catch (IOException e) {
            System.err.println("❌ Failed to load font: " + e.getMessage());
        }
    }

    public static void applyQssTheme(String filePath) {
        try (InputStream in = Theme.class.getResourceAsStream(filePath)) {
            if (in == null) {
                System.err.println("❌ QSS theme not found: " + filePath);
                return;
            }

            String qss = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            QApplication.instance().setStyleSheet(qss);
            System.out.println("✅ QSS theme applied: " + filePath);
        } catch (IOException e) {
            System.err.println("❌ Failed to load QSS theme: " + e.getMessage());
        }
    }

    public static QColor color(String key) {
        Object val = themeData.get(key);
        if (val instanceof String hex) {
            return QColor.fromRgb(Integer.parseUnsignedInt(hex.substring(1), 16));
        }
        return QColor.fromRgb(0,0,0); // fallback
    }

    public static QFont font(String key) {
        Object val = themeData.get(key);
        if (val instanceof String str) {
            return new QFont(str, 10);
        }
        return new QFont("Inter", 10);
    }

    public static int size(String key) {
        Object val = themeData.get(key);
        return val instanceof Number ? ((Number) val).intValue() : 0;
    }

    public static String qss(String key) {
        Object val = themeData.get(key);
        return val instanceof String str ? str : "";
    }
}
