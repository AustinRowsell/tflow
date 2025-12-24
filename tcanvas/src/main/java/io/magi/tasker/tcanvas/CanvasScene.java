package io.magi.tasker.tcanvas;

import io.magi.tasker.tflow.api.CanvasConfig;
import io.magi.tasker.tflow.api.GridRenderer;
import io.magi.tasker.tflow.api.SnapStrategy;
import io.magi.tasker.tflow.ui.workflow.canvas.DefaultGridRenderer;
import io.magi.tasker.tflow.ui.workflow.canvas.DefaultSnapStrategy;
import io.magi.tasker.tflow.ui.workflow.node.TNode;
import io.qt.core.QPointF;
import io.qt.core.QRectF;
import io.qt.core.Qt;
import io.qt.gui.QColor;
import io.qt.gui.QPainter;
import io.qt.gui.QPen;
import io.qt.widgets.QGraphicsItem;
import io.qt.widgets.QGraphicsLineItem;
import io.qt.widgets.QGraphicsScene;

public class CanvasScene extends QGraphicsScene {
    private QGraphicsLineItem guideX, guideY;
    private final CanvasConfig config;
    private final GridRenderer gridRenderer;
    private final SnapStrategy snapStrategy;

    public CanvasScene(CanvasConfig config) {
        this.config = config;
        this.gridRenderer = new DefaultGridRenderer(config);
        this.snapStrategy = new DefaultSnapStrategy(config);
        setSceneRect(0, 0, 5000, 5000);
        guideX = new QGraphicsLineItem();
        guideY = new QGraphicsLineItem();
        guideX.setPen(new QPen(new QColor(255, 0, 0, 150), 1, Qt.PenStyle.DashLine));
        guideY.setPen(new QPen(new QColor(255, 0, 0, 150), 1, Qt.PenStyle.DashLine));
        addItem(guideX);
        addItem(guideY);
        guideX.setVisible(false);
        guideY.setVisible(false);
    }

    @Override
    protected void drawBackground(QPainter painter, QRectF rect) {
        gridRenderer.drawGrid(painter, rect);
    }

    public QPointF snapToGrid(QPointF point) {
        if (!config.snapToGrid) return point;
        return this.snapStrategy.snap(point);
    }

    public void updateGuides(QGraphicsItem movingItem) {
        double tol = 5.0;
        guideX.setVisible(false);
        guideY.setVisible(false);

        QRectF rect = movingItem.sceneBoundingRect();
        double cx = rect.center().x();
        double cy = rect.center().y();

        for (QGraphicsItem item : items()) {
            if (item == movingItem || !(item instanceof TNode)) continue;

            QRectF r = item.sceneBoundingRect();
            double tx = r.center().x();
            double ty = r.center().y();

            if (Math.abs(cx - tx) < tol) {
                guideX.setLine(tx, sceneRect().top(), tx, sceneRect().bottom());
                guideX.setVisible(true);
            }
            if (Math.abs(cy - ty) < tol) {
                guideY.setLine(sceneRect().left(), ty, sceneRect().right(), ty);
                guideY.setVisible(true);
            }
        }
    }
    public CanvasConfig getConfig() {
        return config;
    }
}
