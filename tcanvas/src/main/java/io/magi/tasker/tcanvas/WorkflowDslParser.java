package io.magi.tasker.tcanvas;

import java.io.*;
import java.util.*;

import com.google.gson.*;
import io.magi.tasker.tflow.ui.workflow.node.nodes.BaseNode;
import org.yaml.snakeyaml.Yaml;


public class WorkflowDslParser {

    public static List<BaseNode> parseJson(String filepath) throws Exception {
        try (Reader reader = new FileReader(filepath)) {
            JsonArray arr = JsonParser.parseReader(reader).getAsJsonArray();
            List<BaseNode> result = new ArrayList<>();

            for (JsonElement elem : arr) {
                JsonObject obj = elem.getAsJsonObject();
                String type = obj.get("type").getAsString();
                BaseNode node = (BaseNode) Class.forName(type).getDeclaredConstructor().newInstance();

                Map<String, Object> inputs = new Gson().fromJson(obj.get("inputs"), Map.class);
                node.setInputs(inputs);
                result.add(node);
            }

            return result;
        }
    }

    public static List<BaseNode> parseYaml(InputStream input) throws Exception {
        Yaml yaml = new Yaml();
        Object loaded = yaml.load(input);

        if (!(loaded instanceof List<?> list)) {
            throw new IllegalArgumentException("Expected YAML to be a list of nodes");
        }

        List<BaseNode> nodes = new ArrayList<>();
        for (Object item : list) {
            if (!(item instanceof Map<?, ?> map)) continue;

            String type = (String) map.get("type");
            BaseNode node = (BaseNode) Class.forName(type).getDeclaredConstructor().newInstance();

            Map<String, Object> inputs = (Map<String, Object>) map.get("inputs");
            node.setInputs(inputs);
            nodes.add(node);
        }
        return nodes;
    }
}
