package com.floweditor.editor.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class JsonUtils {
    public static JsonElement extractValue(JsonObject json, String dottedKey) {
        String[] parts = dottedKey.split("\\.");
        JsonElement current = json;
        for (String part : parts) {
            if (current.isJsonObject()) {
                JsonObject obj = current.getAsJsonObject();
                if (!obj.has(part)) return null;
                current = obj.get(part);
            } else if (current.isJsonArray()) {
                try {
                    int index = Integer.parseInt(part);
                    JsonArray array = current.getAsJsonArray();
                    if (index >= 0 && index < array.size()) {
                        current = array.get(index);
                    } else return null;
                } catch (NumberFormatException e) {
                    return null;
                }
            } else return null;
        }
        return current;
    }
}
