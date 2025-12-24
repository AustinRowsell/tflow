package io.magi.tasker.tcanvas;

import com.google.gson.*;
import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;

import java.io.*;
import java.util.*;

public class WorkflowSerializer {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void save(List<BaseNode> nodes, String filepath) throws IOException {
        List<Map<String, Object>> data = new ArrayList<>();
        for (BaseNode node : nodes) {
            Map<String, Object> nodeData = new HashMap<>();
            nodeData.put("type", node.getClass().getName());
            nodeData.put("name", node.getName());
            nodeData.put("inputs", node.getInputs());
            nodeData.put("outputs", node.getOutputs());
            data.add(nodeData);
        }

        try (Writer writer = new FileWriter(filepath)) {
            gson.toJson(data, writer);
        }
    }

    public static List<BaseNode> load(String filepath) throws Exception {
        try (Reader reader = new FileReader(filepath)) {
            List<BaseNode> result = new ArrayList<>();
            JsonArray arr = JsonParser.parseReader(reader).getAsJsonArray();
            for (JsonElement elem : arr) {
                JsonObject obj = elem.getAsJsonObject();
                String className = obj.get("type").getAsString();
                BaseNode node = (BaseNode) Class.forName(className).getDeclaredConstructor().newInstance();

                if (obj.has("inputs")) {
                    node.setInputs(gson.fromJson(obj.get("inputs"), Map.class));
                }

                result.add(node);
            }
            return result;
        }
    }
}
