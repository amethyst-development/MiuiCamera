package org.apache.poi.hslf.model;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsConfiguration;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.Paint;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Stroke;
import java.awt.Toolkit;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.BufferedImageOp;
import java.awt.image.ImageObserver;
import java.awt.image.RenderedImage;
import java.awt.image.renderable.RenderableImage;
import java.text.AttributedCharacterIterator;
import java.util.Map;
import org.apache.poi.hslf.exceptions.HSLFException;
import org.apache.poi.hslf.usermodel.RichTextRun;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class PPGraphics2D extends Graphics2D implements Cloneable {
    private ShapeGroup _group;
    protected POILogger log = POILogFactory.getLogger(PPGraphics2D.class);
    private AffineTransform _transform = new AffineTransform();
    private Stroke _stroke = new BasicStroke();
    private Paint _paint = Color.black;
    private Font _font = new Font(HSSFFont.FONT_ARIAL, 0, 12);
    private Color _background = Color.black;
    private Color _foreground = Color.white;
    private RenderingHints _hints = new RenderingHints((Map) null);

    public PPGraphics2D(ShapeGroup shapeGroup) {
        this._group = shapeGroup;
    }

    public void addRenderingHints(Map map) {
        this._hints.putAll(map);
    }

    public void applyPaint(SimpleShape simpleShape) {
        if (this._paint instanceof Color) {
            simpleShape.getFill().setForegroundColor((Color) this._paint);
        }
    }

    public void applyStroke(SimpleShape simpleShape) {
        BasicStroke basicStroke = this._stroke;
        if (basicStroke instanceof BasicStroke) {
            BasicStroke basicStroke2 = basicStroke;
            simpleShape.setLineWidth(basicStroke2.getLineWidth());
            if (basicStroke2.getDashArray() != null) {
                simpleShape.setLineDashing(7);
            }
        }
    }

    public void clearRect(int i10, int i11, int i12, int i13) {
        Paint paint = getPaint();
        setColor(getBackground());
        fillRect(i10, i11, i12, i13);
        setPaint(paint);
    }

    public void clip(java.awt.Shape shape) {
        this.log.log(5, "Not implemented");
    }

    public void clipRect(int i10, int i11, int i12, int i13) {
        clip(new Rectangle(i10, i11, i12, i13));
    }

    public void copyArea(int i10, int i11, int i12, int i13, int i14, int i15) {
    }

    public Graphics create() {
        try {
            return (Graphics) clone();
        } catch (CloneNotSupportedException e) {
            throw new HSLFException(e);
        }
    }

    public void dispose() {
    }

    public void draw(java.awt.Shape shape) {
        GeneralPath generalPath = new GeneralPath(this._transform.createTransformedShape(shape));
        Freeform freeform = new Freeform(this._group);
        freeform.setPath(generalPath);
        freeform.getFill().setForegroundColor(null);
        applyStroke(freeform);
        Paint paint = this._paint;
        if (paint instanceof Color) {
            freeform.setLineColor((Color) paint);
        }
        this._group.addShape(freeform);
    }

    public void drawArc(int i10, int i11, int i12, int i13, int i14, int i15) {
        draw(new Arc2D.Float(i10, i11, i12, i13, i14, i15, 0));
    }

    public void drawGlyphVector(GlyphVector glyphVector, float f10, float f11) {
        fill(glyphVector.getOutline(f10, f11));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean drawImage(Image image, int i10, int i11, Color color, ImageObserver imageObserver) {
        this.log.log(5, "Not implemented");
        return false;
    }

    public void drawLine(int i10, int i11, int i12, int i13) {
        draw(new Line2D.Float(i10, i11, i12, i13));
    }

    public void drawOval(int i10, int i11, int i12, int i13) {
        draw(new Ellipse2D.Float(i10, i11, i12, i13));
    }

    public void drawPolygon(int[] iArr, int[] iArr2, int i10) {
        draw(new java.awt.Polygon(iArr, iArr2, i10));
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
        draw(new Rectangle(i10, i11, i12, i13));
    }

    public void drawRenderableImage(RenderableImage renderableImage, AffineTransform affineTransform) {
        this.log.log(5, "Not implemented");
    }

    public void drawRenderedImage(RenderedImage renderedImage, AffineTransform affineTransform) {
        this.log.log(5, "Not implemented");
    }

    public void drawRoundRect(int i10, int i11, int i12, int i13, int i14, int i15) {
        draw(new RoundRectangle2D.Float(i10, i11, i12, i13, i14, i15));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void drawString(String str, float f10, float f11) {
        TextBox textBox = new TextBox(this._group);
        textBox.getTextRun().supplySlideShow(this._group.getSheet().getSlideShow());
        textBox.getTextRun().setSheet(this._group.getSheet());
        textBox.setText(str);
        RichTextRun richTextRun = textBox.getTextRun().getRichTextRuns()[0];
        richTextRun.setFontSize(this._font.getSize());
        richTextRun.setFontName(this._font.getFamily());
        if (getColor() != null) {
            richTextRun.setFontColor(getColor());
        }
        if (this._font.isBold()) {
            richTextRun.setBold(true);
        }
        if (this._font.isItalic()) {
            richTextRun.setItalic(true);
        }
        textBox.setMarginBottom(0.0f);
        textBox.setMarginTop(0.0f);
        textBox.setMarginLeft(0.0f);
        textBox.setMarginRight(0.0f);
        textBox.setWordWrap(2);
        textBox.setHorizontalAlignment(0);
        textBox.setVerticalAlignment(1);
        float ascent = new TextLayout(str, this._font, getFontRenderContext()).getAscent();
        float f12 = ascent * 2.0f;
        textBox.setAnchor(new Rectangle2D.Float(f10, f11 - ((ascent / 2.0f) + (f12 / 2.0f)), (float) Math.floor(r1.getAdvance()), f12));
        this._group.addShape(textBox);
    }

    public void fill(java.awt.Shape shape) {
        GeneralPath generalPath = new GeneralPath(this._transform.createTransformedShape(shape));
        Freeform freeform = new Freeform(this._group);
        freeform.setPath(generalPath);
        applyPaint(freeform);
        freeform.setLineColor(null);
        this._group.addShape(freeform);
    }

    public void fillArc(int i10, int i11, int i12, int i13, int i14, int i15) {
        fill(new Arc2D.Float(i10, i11, i12, i13, i14, i15, 2));
    }

    public void fillOval(int i10, int i11, int i12, int i13) {
        fill(new Ellipse2D.Float(i10, i11, i12, i13));
    }

    public void fillPolygon(int[] iArr, int[] iArr2, int i10) {
        fill(new java.awt.Polygon(iArr, iArr2, i10));
    }

    public void fillRect(int i10, int i11, int i12, int i13) {
        fill(new Rectangle(i10, i11, i12, i13));
    }

    public void fillRoundRect(int i10, int i11, int i12, int i13, int i14, int i15) {
        fill(new RoundRectangle2D.Float(i10, i11, i12, i13, i14, i15));
    }

    public Color getBackground() {
        return this._background;
    }

    public java.awt.Shape getClip() {
        this.log.log(5, "Not implemented");
        return null;
    }

    public Rectangle getClipBounds() {
        java.awt.Shape clip = getClip();
        if (clip == null) {
            return null;
        }
        return clip.getBounds();
    }

    public Color getColor() {
        return this._foreground;
    }

    public Composite getComposite() {
        this.log.log(5, "Not implemented");
        return null;
    }

    public GraphicsConfiguration getDeviceConfiguration() {
        return GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().getDefaultConfiguration();
    }

    public Font getFont() {
        return this._font;
    }

    public FontMetrics getFontMetrics(Font font) {
        return Toolkit.getDefaultToolkit().getFontMetrics(font);
    }

    public FontRenderContext getFontRenderContext() {
        return new FontRenderContext(new AffineTransform(), RenderingHints.VALUE_TEXT_ANTIALIAS_ON.equals(getRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING)), RenderingHints.VALUE_FRACTIONALMETRICS_ON.equals(getRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS)));
    }

    public Paint getPaint() {
        return this._paint;
    }

    public Object getRenderingHint(RenderingHints.Key key) {
        return this._hints.get(key);
    }

    public RenderingHints getRenderingHints() {
        return this._hints;
    }

    public ShapeGroup getShapeGroup() {
        return this._group;
    }

    public Stroke getStroke() {
        return this._stroke;
    }

    public AffineTransform getTransform() {
        return new AffineTransform(this._transform);
    }

    public boolean hit(Rectangle rectangle, java.awt.Shape shape, boolean z4) {
        if (z4) {
            shape = getStroke().createStrokedShape(shape);
        }
        return getTransform().createTransformedShape(shape).intersects(rectangle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void rotate(double d) {
        this._transform.rotate(d);
    }

    public void scale(double d, double d10) {
        this._transform.scale(d, d10);
    }

    public void setBackground(Color color) {
        if (color == null) {
            return;
        }
        this._background = color;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setClip(java.awt.Shape shape) {
        this.log.log(5, "Not implemented");
    }

    public void setColor(Color color) {
        setPaint(color);
    }

    public void setComposite(Composite composite) {
        this.log.log(5, "Not implemented");
    }

    public void setFont(Font font) {
        this._font = font;
    }

    public void setPaint(Paint paint) {
        if (paint == null) {
            return;
        }
        this._paint = paint;
        if (paint instanceof Color) {
            this._foreground = (Color) paint;
        }
    }

    public void setPaintMode() {
        this.log.log(5, "Not implemented");
    }

    public void setRenderingHint(RenderingHints.Key key, Object obj) {
        this._hints.put(key, obj);
    }

    public void setRenderingHints(Map map) {
        this._hints = new RenderingHints(map);
    }

    public void setStroke(Stroke stroke) {
        this._stroke = stroke;
    }

    public void setTransform(AffineTransform affineTransform) {
        this._transform = new AffineTransform(affineTransform);
    }

    public void setXORMode(Color color) {
        this.log.log(5, "Not implemented");
    }

    public void shear(double d, double d10) {
        this._transform.shear(d, d10);
    }

    public void transform(AffineTransform affineTransform) {
        this._transform.concatenate(affineTransform);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void translate(int i10, int i11) {
        this._transform.translate(i10, i11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public boolean drawImage(Image image, int i10, int i11, int i12, int i13, Color color, ImageObserver imageObserver) {
        this.log.log(5, "Not implemented");
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void rotate(double d, double d10, double d11) {
        this._transform.rotate(d, d10, d11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setClip(int i10, int i11, int i12, int i13) {
        setClip(new Rectangle(i10, i11, i12, i13));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void translate(double d, double d10) {
        this._transform.translate(d, d10);
    }

    public boolean drawImage(Image image, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, ImageObserver imageObserver) {
        this.log.log(5, "Not implemented");
        return false;
    }

    public boolean drawImage(Image image, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Color color, ImageObserver imageObserver) {
        this.log.log(5, "Not implemented");
        return false;
    }

    public boolean drawImage(Image image, int i10, int i11, ImageObserver imageObserver) {
        this.log.log(5, "Not implemented");
        return false;
    }

    public void drawImage(BufferedImage bufferedImage, BufferedImageOp bufferedImageOp, int i10, int i11) {
        drawImage((Image) bufferedImageOp.filter(bufferedImage, (BufferedImage) null), i10, i11, (ImageObserver) null);
    }

    public boolean drawImage(Image image, AffineTransform affineTransform, ImageObserver imageObserver) {
        this.log.log(5, "Not implemented");
        return false;
    }

    public boolean drawImage(Image image, int i10, int i11, int i12, int i13, ImageObserver imageObserver) {
        this.log.log(5, "Not implemented");
        return false;
    }

    public void drawString(String str, int i10, int i11) {
        drawString(str, i10, i11);
    }

    public void drawString(AttributedCharacterIterator attributedCharacterIterator, int i10, int i11) {
        drawString(attributedCharacterIterator, i10, i11);
    }

    public void drawString(AttributedCharacterIterator attributedCharacterIterator, float f10, float f11) {
        this.log.log(5, "Not implemented");
    }
}
