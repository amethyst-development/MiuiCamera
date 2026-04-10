package org.apache.poi.hslf.model;

import A.W;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class ShapePainter {
    protected static POILogger logger = POILogFactory.getLogger(ShapePainter.class);

    public static void paint(SimpleShape simpleShape, Graphics2D graphics2D) {
        float[] fArr;
        Rectangle2D logicalAnchor2D = simpleShape.getLogicalAnchor2D();
        java.awt.Shape outline = simpleShape.getOutline();
        if (simpleShape.getFlipVertical()) {
            graphics2D.translate(logicalAnchor2D.getX(), logicalAnchor2D.getY() + logicalAnchor2D.getHeight());
            graphics2D.scale(1.0d, -1.0d);
            graphics2D.translate(-logicalAnchor2D.getX(), -logicalAnchor2D.getY());
        }
        if (simpleShape.getFlipHorizontal()) {
            graphics2D.translate(logicalAnchor2D.getX() + logicalAnchor2D.getWidth(), logicalAnchor2D.getY());
            graphics2D.scale(-1.0d, 1.0d);
            graphics2D.translate(-logicalAnchor2D.getX(), -logicalAnchor2D.getY());
        }
        double rotation = simpleShape.getRotation();
        if (rotation != 0.0d) {
            double width = (logicalAnchor2D.getWidth() / 2.0d) + logicalAnchor2D.getX();
            double height = (logicalAnchor2D.getHeight() / 2.0d) + logicalAnchor2D.getY();
            graphics2D.translate(width, height);
            graphics2D.rotate(Math.toRadians(rotation));
            graphics2D.translate(-width, -height);
        }
        Color foregroundColor = simpleShape.getFill().getForegroundColor();
        if (foregroundColor != null) {
            graphics2D.setPaint(foregroundColor);
            graphics2D.fill(outline);
        }
        Color lineColor = simpleShape.getLineColor();
        if (lineColor != null) {
            graphics2D.setPaint(lineColor);
            float lineWidth = (float) simpleShape.getLineWidth();
            int lineDashing = simpleShape.getLineDashing();
            if (lineDashing == 1) {
                fArr = null;
            } else if (lineDashing == 2) {
                fArr = new float[]{lineWidth, lineWidth};
            } else if (lineDashing != 6) {
                W.k("unsupported dashing: ", lineDashing, logger, 5);
                fArr = new float[]{lineWidth, lineWidth};
            } else {
                fArr = new float[]{4.0f * lineWidth, 3.0f * lineWidth};
            }
            graphics2D.setStroke(new BasicStroke(lineWidth, 0, 0, 10.0f, fArr, 0.0f));
            graphics2D.draw(outline);
        }
    }
}
