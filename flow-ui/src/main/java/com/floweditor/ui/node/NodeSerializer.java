package com.floweditor.ui.node;

import com.floweditor.core.model.NodeDTO;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class NodeSerializer {

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static String serializeNode(BaseNode node) {
        NodeDTO dto = node.toDTO();
        return gson.toJson(dto);
    }

    public static BaseNode deserializeNode(String json) {
        NodeDTO dto = gson.fromJson(json, NodeDTO.class);
        BaseNode node = NodeRegistry.create(dto.type);

        node.fromDTO(dto);
        return node;
    }
}
