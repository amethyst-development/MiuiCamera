package org.apache.poi.xslf.usermodel;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import org.apache.poi.util.Internal;
import org.apache.xmlbeans.XmlObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class XSLFShape {
    public void applyTransform(Graphics2D graphics2D) {
        Rectangle2D anchor = getAnchor();
        AffineTransform affineTransform = (AffineTransform) graphics2D.getRenderingHint(XSLFRenderingHint.GROUP_TRANSFORM);
        if (affineTransform != null) {
            anchor = affineTransform.createTransformedShape(anchor).getBounds2D();
        }
        double rotation = getRotation();
        if (rotation != 0.0d) {
            double width = (anchor.getWidth() / 2.0d) + anchor.getX();
            double height = (anchor.getHeight() / 2.0d) + anchor.getY();
            graphics2D.translate(width, height);
            graphics2D.rotate(Math.toRadians(rotation));
            graphics2D.translate(-width, -height);
        }
        if (getFlipHorizontal()) {
            graphics2D.translate(anchor.getX() + anchor.getWidth(), anchor.getY());
            graphics2D.scale(-1.0d, 1.0d);
            graphics2D.translate(-anchor.getX(), -anchor.getY());
        }
        if (getFlipVertical()) {
            graphics2D.translate(anchor.getX(), anchor.getY() + anchor.getHeight());
            graphics2D.scale(1.0d, -1.0d);
            graphics2D.translate(-anchor.getX(), -anchor.getY());
        }
    }

    @Internal
    public void copy(XSLFShape xSLFShape) {
        if (getClass().isInstance(xSLFShape)) {
            setAnchor(xSLFShape.getAnchor());
            return;
        }
        throw new IllegalArgumentException("Can't copy " + xSLFShape.getClass().getSimpleName() + " into " + getClass().getSimpleName());
    }

    public abstract void draw(Graphics2D graphics2D);

    public abstract Rectangle2D getAnchor();

    public abstract boolean getFlipHorizontal();

    public abstract boolean getFlipVertical();

    public abstract double getRotation();

    public abstract int getShapeId();

    public abstract String getShapeName();

    public abstract XmlObject getXmlObject();

    public abstract void setAnchor(Rectangle2D rectangle2D);

    public abstract void setFlipHorizontal(boolean z4);

    public abstract void setFlipVertical(boolean z4);

    public abstract void setRotation(double d);
}
