package com.floweditor.ui.search;

import com.floweditor.ui.canvas.FlowCanvas;
import io.qt.widgets.QDialog;
import io.qt.widgets.QLineEdit;
import io.qt.widgets.QListWidget;
import io.qt.widgets.QVBoxLayout;

import java.util.Arrays;
import java.util.List;

public class SearchDialog extends QDialog {
    private final QLineEdit searchInput = new QLineEdit();
    private final QListWidget results = new QListWidget();
    private final List<String> nodeNames = Arrays.asList("HTTP Node", "Trigger Node", "Function Node", "Logger Node", "Merge Node");

    public SearchDialog(FlowCanvas canvas) {
        setWindowTitle("Search Nodes");
        setLayout(new QVBoxLayout());
        layout().addWidget(searchInput);
        layout().addWidget(results);

        searchInput.textChanged.connect(text -> {
            results.clear();
            nodeNames.stream()
                .filter(name -> name.toLowerCase().contains(text.toLowerCase()))
                .forEach(results::addItem);
        });

        results.itemDoubleClicked.connect(item -> {
//            canvas.addNodeVisual(item.text(), 100, 100);
            accept();
        });
    }
}
