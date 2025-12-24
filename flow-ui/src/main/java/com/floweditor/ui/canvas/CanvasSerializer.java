package com.floweditor.ui.canvas;

import com.floweditor.core.model.CanvasDTO;
import com.floweditor.core.model.ConnectionDTO;
import com.floweditor.core.model.NodeDTO;
import com.floweditor.ui.connection.ConnectionLine;
import com.floweditor.ui.node.BaseNode;
import com.floweditor.ui.node.NodeRegistry;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.qt.core.QPointF;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CanvasSerializer {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static String serializeCanvas(FlowScene scene) {
        CanvasDTO dto = new CanvasDTO();

        for (BaseNode node : scene.getNodes()) {
            NodeDTO nd = node.toDTO();
            if (nd.id == null) nd.id = UUID.randomUUID().toString();
            dto.nodes.add(nd);
        }

        for (ConnectionLine conn : scene.getConnections()) {
            ConnectionDTO cd = new ConnectionDTO();
            cd.fromNodeId = conn.getStartNodeId(); // implement getter
            cd.toNodeId = conn.getEndNodeId();     // implement getter
            dto.connections.add(cd);
        }

        return new GsonBuilder().setPrettyPrinting().create().toJson(dto);
    }

    public static FlowScene deserializeCanvas(String json, FlowScene scene) {
        CanvasDTO dto = new Gson().fromJson(json, CanvasDTO.class);
        Map<String, BaseNode> idMap = new HashMap<>();

        for (NodeDTO nd : dto.nodes) {
            BaseNode node = NodeRegistry.create(nd.type);
            node.fromDTO(nd);
            idMap.put(nd.id, node);
            scene.addNodeWidget(node, new QPointF(nd.x, nd.y));
        }

        for (ConnectionDTO cd : dto.connections) {
            BaseNode from = idMap.get(cd.fromNodeId);
            BaseNode to = idMap.get(cd.toNodeId);
            if (from != null && to != null) {
                ConnectionLine conn = new ConnectionLine(from, to);
                scene.addConnection(conn);
            }
        }

        return scene;
    }
}
