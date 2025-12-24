package com.floweditor.editor.ui.components.sidebar;

import com.google.gson.Gson;
import com.floweditor.editor.ui.components.sidebar.model.SidebarSectionData;

import java.io.InputStream;
import java.io.InputStreamReader;

public class SidebarConfigLoader {

    public static SidebarSectionData[] loadSectionsFromResource(String resourcePath) {
        InputStream stream = SidebarConfigLoader.class.getClassLoader().getResourceAsStream(resourcePath);
        if (stream == null) {
            System.err.println("Could not find resource: " + resourcePath);
            return new SidebarSectionData[0];
        }

        try (InputStreamReader reader = new InputStreamReader(stream)) {
            Gson gson = new Gson();
            return gson.fromJson(reader, SidebarSectionData[].class);
        } catch (Exception e) {
            e.printStackTrace();
            return new SidebarSectionData[0];
        }
    }
}
