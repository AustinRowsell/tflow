package com.floweditor.ui.utils;

import io.qt.core.QEasingCurve;
import io.qt.core.QPoint;
import io.qt.core.QPropertyAnimation;
import io.qt.widgets.QGraphicsOpacityEffect;
import io.qt.widgets.QWidget;

public class AnimationUtil {
    public static QPropertyAnimation fadeIn(QWidget widget, int duration) {
        QGraphicsOpacityEffect effect = new QGraphicsOpacityEffect(widget);
        widget.setGraphicsEffect(effect);

        QPropertyAnimation anim = new QPropertyAnimation(effect, "opacity");
        anim.setDuration(duration);
        anim.setStartValue(0.0);
        anim.setEndValue(1.0);
        anim.setEasingCurve(QEasingCurve.Type.InOutQuad);
        anim.finished.connect(() -> widget.setGraphicsEffect(null));
        return anim;
    }

    public static QPropertyAnimation slideTo(QWidget widget, QPoint start, QPoint end, int duration) {
        widget.setGeometry(start.x(), start.y(), widget.width(), widget.height());
        widget.show();

        QPropertyAnimation anim = new QPropertyAnimation(widget, "pos");
        anim.setDuration(duration);
        anim.setStartValue(start);
        anim.setEndValue(end);
        anim.setEasingCurve(QEasingCurve.Type.InOutCubic);
        return anim;
    }

    public static void fadeOutAndHide(QWidget widget, int duration) {
        QGraphicsOpacityEffect effect = new QGraphicsOpacityEffect(widget);
        widget.setGraphicsEffect(effect);

        QPropertyAnimation anim = new QPropertyAnimation(effect, "opacity");
        anim.setDuration(duration);
        anim.setStartValue(1.0);
        anim.setEndValue(0.0);
        anim.setEasingCurve(QEasingCurve.Type.InOutQuad);
        anim.finished.connect(() -> widget.setVisible(false));
        anim.start();
    }
}
