package com.floweditor.editor.theme;

import com.floweditor.editor.ui.node.BaseNode;
import io.qt.widgets.*;

public class NodeStyleUtil {
    public static void applyStyle(QWidget widget, String type) {
        switch (type.toLowerCase()) {
            case "http" -> widget.setStyleSheet("""
                QWidget#BaseNode {
                    background-color: #1e1e1e;
                    border-radius: 10px;
                    border: 1px solid #333;
                }
                QFrame#NodeHeader {
                    background-color: #0078D7;
                    border-top-left-radius: 10px;
                    border-top-right-radius: 10px;
                }
                QLabel#NodeTitle {
                    color: white;
                    font-weight: bold;
                    font-size: 14px;
                }
                QWidget#NodeBody {
                    background-color: #1e1e1e;
                }
            """);

            case "math" -> widget.setStyleSheet("""
                QWidget#BaseNode {
                    background-color: #1a1a1a;
                    border-radius: 10px;
                    border: 1px solid #444;
                }
                QFrame#NodeHeader {
                    background-color: #28c76f;
                    border-top-left-radius: 10px;
                    border-top-right-radius: 10px;
                }
                QLabel#NodeTitle {
                    color: white;
                    font-weight: bold;
                    font-size: 14px;
                }
                QWidget#NodeBody {
                    background-color: #1a1a1a;
                }
            """);

            case "log" -> widget.setStyleSheet("""
                QWidget#BaseNode {
                    background-color: #191919;
                    border-radius: 10px;
                    border: 1px solid #555;
                }
                QFrame#NodeHeader {
                    background-color: #ff9f43;
                    border-top-left-radius: 10px;
                    border-top-right-radius: 10px;
                }
                QLabel#NodeTitle {
                    color: white;
                    font-weight: bold;
                    font-size: 14px;
                }
                QWidget#NodeBody {
                    background-color: #191919;
                }
            """);

            case "logic" -> widget.setStyleSheet("""
                QWidget#BaseNode {
                    background-color: #212121;
                    border-radius: 10px;
                    border: 1px solid #3a3a3a;
                }
                QFrame#NodeHeader {
                    background-color: #7367f0;
                    border-top-left-radius: 10px;
                    border-top-right-radius: 10px;
                }
                QLabel#NodeTitle {
                    color: white;
                    font-weight: bold;
                    font-size: 14px;
                }
                QWidget#NodeBody {
                    background-color: #212121;
                }
            """);
        }
    }

    public static void addStandardAnchors(BaseNode node, boolean hasInput, boolean hasOutput) {
        if (hasInput) node.addInputAnchor("input");
        if (hasOutput) node.addOutputAnchor("output");
    }
}
