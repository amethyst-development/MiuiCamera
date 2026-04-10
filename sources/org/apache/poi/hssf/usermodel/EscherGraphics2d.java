package org.apache.poi.hssf.usermodel;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsConfiguration;
import java.awt.Image;
import java.awt.Paint;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Area;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ImageObserver;
import java.awt.image.RenderedImage;
import java.awt.image.renderable.RenderableImage;
import java.text.AttributedCharacterIterator;
import java.util.Hashtable;
import java.util.Map;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class EscherGraphics2d extends Graphics2D {
    private Shape _deviceclip;
    private EscherGraphics _escherGraphics;
    private BufferedImage _img;
    private Paint _paint;
    private Stroke _stroke;
    private AffineTransform _trans;
    private POILogger logger = POILogFactory.getLogger(EscherGraphics2d.class);

    public EscherGraphics2d(EscherGraphics escherGraphics) {
        this._escherGraphics = escherGraphics;
        setImg(new BufferedImage(1, 1, 2));
        setColor(Color.black);
    }

    private Shape getDeviceclip() {
        return this._deviceclip;
    }

    private EscherGraphics getEscherGraphics() {
        return this._escherGraphics;
    }

    private Graphics2D getG2D() {
        return this._img.getGraphics();
    }

    private BufferedImage getImg() {
        return this._img;
    }

    private AffineTransform getTrans() {
        return this._trans;
    }

    private void setDeviceclip(Shape shape) {
        this._deviceclip = shape;
    }

    private void setImg(BufferedImage bufferedImage) {
        this._img = bufferedImage;
    }

    private void setTrans(AffineTransform affineTransform) {
        this._trans = affineTransform;
    }

    public void addRenderingHints(Map map) {
        getG2D().addRenderingHints(map);
    }

    public void clearRect(int i10, int i11, int i12, int i13) {
        Paint paint = getPaint();
        setColor(getBackground());
        fillRect(i10, i11, i12, i13);
        setPaint(paint);
    }

    public void clip(Shape shape) {
        if (getDeviceclip() != null) {
            Shape area = new Area(getClip());
            if (shape != null) {
                area.intersect(new Area(shape));
            }
            shape = area;
        }
        setClip(shape);
    }

    public void clipRect(int i10, int i11, int i12, int i13) {
        clip(new Rectangle(i10, i11, i12, i13));
    }

    public void copyArea(int i10, int i11, int i12, int i13, int i14, int i15) {
        getG2D().copyArea(i10, i11, i12, i13, i14, i15);
    }

    public Graphics create() {
        return new EscherGraphics2d(this._escherGraphics);
    }

    public void dispose() {
        getEscherGraphics().dispose();
        getG2D().dispose();
        getImg().flush();
    }

    public void draw(Shape shape) {
        if (shape instanceof Line2D) {
            Line2D line2D = (Line2D) shape;
            BasicStroke basicStroke = this._stroke;
            drawLine((int) line2D.getX1(), (int) line2D.getY1(), (int) line2D.getX2(), (int) line2D.getY2(), (basicStroke == null || !(basicStroke instanceof BasicStroke)) ? 0 : ((int) basicStroke.getLineWidth()) * 12700);
        } else if (this.logger.check(5)) {
            this.logger.log(5, "draw not fully supported");
        }
    }

    public void drawArc(int i10, int i11, int i12, int i13, int i14, int i15) {
        draw(new Arc2D.Float(i10, i11, i12, i13, i14, i15, 0));
    }

    public void drawGlyphVector(GlyphVector glyphVector, float f10, float f11) {
        fill(glyphVector.getOutline(f10, f11));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean drawImage(Image image, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Color color, ImageObserver imageObserver) {
        if (!this.logger.check(5)) {
            return true;
        }
        this.logger.log(5, "drawImage() not supported");
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void drawLine(int i10, int i11, int i12, int i13, int i14) {
        getEscherGraphics().drawLine(i10, i11, i12, i13, i14);
    }

    public void drawOval(int i10, int i11, int i12, int i13) {
        getEscherGraphics().drawOval(i10, i11, i12, i13);
    }

    public void drawPolygon(int[] iArr, int[] iArr2, int i10) {
        getEscherGraphics().drawPolygon(iArr, iArr2, i10);
    }

    public void drawPolyline(int[] iArr, int[] iArr2, int i10) {
        if (i10 > 0) {
            GeneralPath generalPath = new GeneralPath();
            generalPath.moveTo(iArr[0], iArr2[0]);
            for (int i11 = 1; i11 < i10; i11++) {
                generalPath.lineTo(iArr[i11], iArr2[i11]);
            }
            draw(generalPath);
        }
    }

    public void drawRect(int i10, int i11, int i12, int i13) {
        this._escherGraphics.drawRect(i10, i11, i12, i13);
    }

    public void drawRenderableImage(RenderableImage renderableImage, AffineTransform affineTransform) {
        drawRenderedImage(renderableImage.createDefaultRendering(), affineTransform);
    }

    public void drawRenderedImage(RenderedImage renderedImage, AffineTransform affineTransform) {
        BufferedImage bufferedImage = new BufferedImage(renderedImage.getColorModel(), renderedImage.getData().createCompatibleWritableRaster(), false, (Hashtable) null);
        bufferedImage.setData(renderedImage.getData());
        drawImage(bufferedImage, affineTransform, null);
    }

    public void drawRoundRect(int i10, int i11, int i12, int i13, int i14, int i15) {
        draw(new RoundRectangle2D.Float(i10, i11, i12, i13, i14, i15));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void drawString(String str, float f10, float f11) {
        getEscherGraphics().drawString(str, (int) f10, (int) f11);
    }

    public void fill(Shape shape) {
        if (this.logger.check(5)) {
            this.logger.log(5, "fill(Shape) not supported");
        }
    }

    public void fillArc(int i10, int i11, int i12, int i13, int i14, int i15) {
        fill(new Arc2D.Float(i10, i11, i12, i13, i14, i15, 2));
    }

    public void fillOval(int i10, int i11, int i12, int i13) {
        this._escherGraphics.fillOval(i10, i11, i12, i13);
    }

    public void fillPolygon(int[] iArr, int[] iArr2, int i10) {
        this._escherGraphics.fillPolygon(iArr, iArr2, i10);
    }

    public void fillRect(int i10, int i11, int i12, int i13) {
        getEscherGraphics().fillRect(i10, i11, i12, i13);
    }

    public void fillRoundRect(int i10, int i11, int i12, int i13, int i14, int i15) {
        fill(new RoundRectangle2D.Float(i10, i11, i12, i13, i14, i15));
    }

    public Color getBackground() {
        return getEscherGraphics().getBackground();
    }

    public Shape getClip() {
        try {
            return getTrans().createInverse().createTransformedShape(getDeviceclip());
        } catch (Exception unused) {
            return null;
        }
    }

    public Rectangle getClipBounds() {
        if (getDeviceclip() != null) {
            return getClip().getBounds();
        }
        return null;
    }

    public Color getColor() {
        return this._escherGraphics.getColor();
    }

    public Composite getComposite() {
        return getG2D().getComposite();
    }

    public GraphicsConfiguration getDeviceConfiguration() {
        return getG2D().getDeviceConfiguration();
    }

    public Font getFont() {
        return getEscherGraphics().getFont();
    }

    public FontMetrics getFontMetrics(Font font) {
        return getEscherGraphics().getFontMetrics(font);
    }

    public FontRenderContext getFontRenderContext() {
        getG2D().setTransform(getTrans());
        return getG2D().getFontRenderContext();
    }

    public Paint getPaint() {
        return this._paint;
    }

    public Object getRenderingHint(RenderingHints.Key key) {
        return getG2D().getRenderingHint(key);
    }

    public RenderingHints getRenderingHints() {
        return getG2D().getRenderingHints();
    }

    public Stroke getStroke() {
        return this._stroke;
    }

    public AffineTransform getTransform() {
        return (AffineTransform) getTrans().clone();
    }

    public boolean hit(Rectangle rectangle, Shape shape, boolean z4) {
        getG2D().setTransform(getTrans());
        getG2D().setStroke(getStroke());
        getG2D().setClip(getClip());
        return getG2D().hit(rectangle, shape, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void rotate(double d) {
        getTrans().rotate(d);
    }

    public void scale(double d, double d10) {
        getTrans().scale(d, d10);
    }

    public void setBackground(Color color) {
        getEscherGraphics().setBackground(color);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setClip(int i10, int i11, int i12, int i13) {
        setClip(new Rectangle(i10, i11, i12, i13));
    }

    public void setColor(Color color) {
        this._escherGraphics.setColor(color);
    }

    public void setComposite(Composite composite) {
        getG2D().setComposite(composite);
    }

    public void setFont(Font font) {
        getEscherGraphics().setFont(font);
    }

    public void setPaint(Paint paint) {
        if (paint != null) {
            this._paint = paint;
            if (paint instanceof Color) {
                setColor((Color) paint);
            }
        }
    }

    public void setPaintMode() {
        getEscherGraphics().setPaintMode();
    }

    public void setRenderingHint(RenderingHints.Key key, Object obj) {
        getG2D().setRenderingHint(key, obj);
    }

    public void setRenderingHints(Map map) {
        getG2D().setRenderingHints(map);
    }

    public void setStroke(Stroke stroke) {
        this._stroke = stroke;
    }

    public void setTransform(AffineTransform affineTransform) {
        setTrans((AffineTransform) affineTransform.clone());
    }

    public void setXORMode(Color color) {
        getEscherGraphics().setXORMode(color);
    }

    public void shear(double d, double d10) {
        getTrans().shear(d, d10);
    }

    public void transform(AffineTransform affineTransform) {
        getTrans().concatenate(affineTransform);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void translate(double d, double d10) {
        getTrans().translate(d, d10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void drawLine(int i10, int i11, int i12, int i13) {
        BasicStroke basicStroke = this._stroke;
        getEscherGraphics().drawLine(i10, i11, i12, i13, (basicStroke == null || !(basicStroke instanceof BasicStroke)) ? 0 : ((int) basicStroke.getLineWidth()) * 12700);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void drawString(String str, int i10, int i11) {
        getEscherGraphics().drawString(str, i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void rotate(double d, double d10, double d11) {
        getTrans().rotate(d, d10, d11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setClip(Shape shape) {
        setDeviceclip(getTrans().createTransformedShape(shape));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void translate(int i10, int i11) {
        getTrans().translate(i10, i11);
    }

    public boolean drawImage(Image image, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, ImageObserver imageObserver) {
        if (this.logger.check(5)) {
            this.logger.log(5, "drawImage() not supported");
        }
        return drawImage(image, i10, i11, i12, i13, i14, i15, i16, i17, null, imageObserver);
    }

    public void drawString(AttributedCharacterIterator attributedCharacterIterator, float f10, float f11) {
        TextLayout textLayout = new TextLayout(attributedCharacterIterator, getFontRenderContext());
        Paint paint = getPaint();
        setColor(getColor());
        fill(textLayout.getOutline(AffineTransform.getTranslateInstance(f10, f11)));
        setPaint(paint);
    }

    public boolean drawImage(Image image, int i10, int i11, int i12, int i13, Color color, ImageObserver imageObserver) {
        if (!this.logger.check(5)) {
            return true;
        }
        this.logger.log(5, "drawImage() not supported");
        return true;
    }

    public boolean drawImage(Image image, int i10, int i11, int i12, int i13, ImageObserver imageObserver) {
        return drawImage(image, i10, i11, i12, i13, null, imageObserver);
    }

    public void drawString(AttributedCharacterIterator attributedCharacterIterator, int i10, int i11) {
        getEscherGraphics().drawString(attributedCharacterIterator, i10, i11);
    }

    public boolean drawImage(Image image, int i10, int i11, Color color, ImageObserver imageObserver) {
        return drawImage(image, i10, i11, image.getWidth(imageObserver), image.getHeight(imageObserver), color, imageObserver);
    }

    public boolean drawImage(Image image, int i10, int i11, ImageObserver imageObserver) {
        return drawImage(image, i10, i11, image.getWidth(imageObserver), image.getHeight(imageObserver), imageObserver);
    }

    public boolean drawImage(Image image, AffineTransform affineTransform, ImageObserver imageObserver) {
        AffineTransform affineTransform2 = (AffineTransform) getTrans().clone();
        getTrans().concatenate(affineTransform);
        drawImage(image, 0, 0, imageObserver);
        setTrans(affineTransform2);
        return true;
    }

    public void drawImage(BufferedImage bufferedImage, BufferedImageOp bufferedImageOp, int i10, int i11) {
        drawImage(bufferedImageOp.filter(bufferedImage, (BufferedImage) null), new AffineTransform(1.0f, 0.0f, 0.0f, 1.0f, i10, i11), null);
    }
}
