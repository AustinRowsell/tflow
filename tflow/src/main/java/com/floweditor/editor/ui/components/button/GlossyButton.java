package com.floweditor.editor.ui.components.button;

import io.qt.core.*;
import io.qt.gui.*;
import io.qt.widgets.QPushButton;
import io.qt.widgets.QSizePolicy;


public class GlossyButton extends QPushButton {

    private boolean hovering = false;
    private boolean pressing = false;
    private final QColor baseColor = QColor.fromRgb(0x3377cc);
    private final QColor hoverColor = QColor.fromRgb(0x5ba9ff);
    private final QColor pressColor = QColor.fromRgb(0x225599);
    private QIcon icon;
    private double glowOpacity = 0;
    private final QPropertyAnimation glowAnim;

    public GlossyButton(String text) {
        super(text);
        setCursor(new QCursor(Qt.CursorShape.PointingHandCursor));
        setFlat(false);
        setFont(new QFont("Arial", 12, QFont.Weight.Bold.value()));
        setMinimumHeight(30);
        setSizePolicy(QSizePolicy.Policy.Preferred, QSizePolicy.Policy.Fixed);

        // Setup glow
        glowAnim = new QPropertyAnimation(this, "glowOpacity");
        glowAnim.setDuration(300);
        glowAnim.setStartValue(0.0);
        glowAnim.setEndValue(1.0);
        glowAnim.setEasingCurve(QEasingCurve.Type.InOutQuad);
    }

    public void setButtonIcon(QIcon icon) {
        this.icon = icon;
        update();
    }

    @Override
    protected void enterEvent(QEnterEvent event) {
        hovering = true;
        glowAnim.stop();
        glowAnim.setDirection(QAbstractAnimation.Direction.Forward);
        glowAnim.start();
        super.enterEvent(event);
    }

    @Override
    protected void leaveEvent(QEvent event) {
        hovering = false;
        glowAnim.stop();
        glowAnim.setDirection(QAbstractAnimation.Direction.Backward);
        glowAnim.start();
        super.leaveEvent(event);
    }

    @Override
    protected void mousePressEvent(QMouseEvent event) {
        pressing = true;
        update();
        super.mousePressEvent(event);
    }

    @Override
    protected void mouseReleaseEvent(QMouseEvent event) {
        pressing = false;
        update();
        super.mouseReleaseEvent(event);
    }

    @Override
    protected void paintEvent(QPaintEvent event) {
        QPainter painter = new QPainter(this);
        painter.setRenderHint(QPainter.RenderHint.Antialiasing);

        int w = width();
        int h = height();
        QRect rect = new QRect(0, 0, w, h);

        // Determine current color
        QColor color = baseColor;
        if (pressing) {
            color = pressColor;
        } else if (hovering) {
            color = hoverColor;
        }

        if (hovering || pressing) {
            int alpha = (int)(pressing ? 100 : 50 * glowOpacity);
            QRadialGradient glow = new QRadialGradient(w / 2, h / 2, w / 1.5);
            glow.setColorAt(0, new QColor(255, 255, 255, alpha));
            glow.setColorAt(1, new QColor(255, 255, 255, 0));
            painter.setBrush(glow);
            painter.drawEllipse(new QPoint(w / 2, h / 2), w / 2, h / 2);
        }

        // Background gradient
        QLinearGradient bg = new QLinearGradient(0, 0, 0, h);
        bg.setColorAt(0.0, color.lighter(120));
        bg.setColorAt(1.0, color.darker(120));

        painter.setBrush(new QBrush(bg));
        painter.setPen(new QPen(Qt.PenStyle.NoPen));
        painter.drawRoundedRect(rect, 5, 5);

//        // Top shine
//        QLinearGradient shine = new QLinearGradient(0, 0, 0, h / 2);
//        shine.setColorAt(0, new QColor(255, 255, 255, 90));
//        shine.setColorAt(1, new QColor(255, 255, 255, 0));
//        painter.setBrush(shine);
//        painter.drawRoundedRect(0, 0, w, h / 2, 5, 5);

        // Glow (on hover or press)
        if (hovering || pressing) {
            QRadialGradient glow = new QRadialGradient(w / 2, h / 2, w / 1.5);
            glow.setColorAt(0, new QColor(255, 255, 255, pressing ? 100 : 50));
            glow.setColorAt(1, new QColor(255, 255, 255, 0));
            painter.setBrush(glow);
            painter.drawEllipse(new QPoint(w / 2, h / 2), w / 2, h / 2);
        }

        // Drop shadow at bottom
        QLinearGradient shadow = new QLinearGradient(0, h - 5, 0, h);
        shadow.setColorAt(0.0, new QColor(0, 0, 0, 30));
        shadow.setColorAt(1.0, new QColor(0, 0, 0, 0));
        painter.setBrush(shadow);
        painter.drawRoundedRect(0, h - 5, w, 5, 5, 5);

        // Draw icon (optional)
        int iconSize = 24;
        int textOffset = 0;
        if (icon != null) {
            QRect iconRect = new QRect(10, (h - iconSize) / 2, iconSize, iconSize);
            icon.paint(painter, iconRect);
            textOffset = iconSize + 12;
        }

        // Draw text
        painter.setPen(new QColor(Qt.GlobalColor.white));
        painter.drawText(new QRect(textOffset, 0, w - textOffset, h), text(), Qt.AlignmentFlag.AlignCenter.asFlags());
    }

    public void setGlowOpacity(double value) {
        this.glowOpacity = value;
        update(); // triggers repaint
    }

    public double getGlowOpacity() {
        return glowOpacity;
    }

}







