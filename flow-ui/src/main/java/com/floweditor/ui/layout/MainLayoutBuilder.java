
package com.floweditor.ui.layout;

import io.qt.core.Qt;
import io.qt.widgets.QSplitter;
import io.qt.widgets.QWidget;

public class MainLayoutBuilder {

    public static QSplitter build(QWidget sidebar, QWidget ribbon, QWidget canvas, QWidget debugger, QWidget palette, QWidget inspector) {
        QSplitter verticalSplitter = new QSplitter(Qt.Orientation.Vertical);
        verticalSplitter.addWidget(ribbon);
        verticalSplitter.addWidget(canvas);
        verticalSplitter.addWidget(debugger);
        verticalSplitter.setStretchFactor(1, 1);
        debugger.setMaximumHeight(120);

        QSplitter centerSplitter = new QSplitter(Qt.Orientation.Horizontal);
        centerSplitter.addWidget(palette);
        centerSplitter.addWidget(verticalSplitter);
        centerSplitter.addWidget(inspector);
        centerSplitter.setStretchFactor(1, 1);

        QSplitter mainLayout = new QSplitter(Qt.Orientation.Horizontal);
        mainLayout.addWidget(sidebar);
        mainLayout.addWidget(centerSplitter);

        return mainLayout;
    }
}
