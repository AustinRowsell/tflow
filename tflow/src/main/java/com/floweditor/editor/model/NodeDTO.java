package com.floweditor.editor.model;

import java.util.HashMap;
import java.util.Map;

public class NodeDTO {
    public String type;
    public String title;
    public int x;
    public int y;
    public Map<String, Object> body = new HashMap<>();
    public String id; // unique identifier
}
