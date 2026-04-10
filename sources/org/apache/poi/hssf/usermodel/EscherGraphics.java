package org.apache.poi.hssf.usermodel;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.Toolkit;
import java.awt.image.ImageObserver;
import java.text.AttributedCharacterIterator;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public class EscherGraphics extends Graphics {
    private static POILogger logger = POILogFactory.getLogger(EscherGraphics.class);
    private Color background;
    private HSSFShapeGroup escherGroup;
    private Font font;
    private Color foreground;
    private float verticalPixelsPerPoint;
    private float verticalPointsPerPixel;
    private HSSFWorkbook workbook;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EscherGraphics(HSSFShapeGroup hSSFShapeGroup, HSSFWorkbook hSSFWorkbook, Color color, float f10) {
        this.verticalPointsPerPixel = 1.0f;
        this.background = Color.white;
        this.escherGroup = hSSFShapeGroup;
        this.workbook = hSSFWorkbook;
        this.verticalPointsPerPixel = f10;
        this.verticalPixelsPerPoint = 1.0f / f10;
        this.font = new Font(HSSFFont.FONT_ARIAL, 0, 10);
        this.foreground = color;
    }

    private int[] addToAll(int[] iArr, int i10) {
        int[] iArr2 = new int[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            iArr2[i11] = iArr[i11] + i10;
        }
        return iArr2;
    }

    private int findBiggest(int[] iArr) {
        int i10 = Integer.MIN_VALUE;
        for (int i11 : iArr) {
            if (i11 > i10) {
                i10 = i11;
            }
        }
        return i10;
    }

    private int findSmallest(int[] iArr) {
        int i10 = Integer.MAX_VALUE;
        for (int i11 : iArr) {
            if (i11 < i10) {
                i10 = i11;
            }
        }
        return i10;
    }

    private HSSFFont matchFont(Font font) {
        HSSFColor hSSFColorFindColor = this.workbook.getCustomPalette().findColor((byte) this.foreground.getRed(), (byte) this.foreground.getGreen(), (byte) this.foreground.getBlue());
        if (hSSFColorFindColor == null) {
            hSSFColorFindColor = this.workbook.getCustomPalette().findSimilarColor((byte) this.foreground.getRed(), (byte) this.foreground.getGreen(), (byte) this.foreground.getBlue());
        }
        boolean z4 = (font.getStyle() & 1) != 0;
        boolean z7 = (font.getStyle() & 2) != 0;
        HSSFFont hSSFFontFindFont = this.workbook.findFont(z4 ? (short) 700 : (short) 0, hSSFColorFindColor.getIndex(), (short) (font.getSize() * 20), font.getName(), z7, false, (short) 0, (byte) 0);
        if (hSSFFontFindFont == null) {
            hSSFFontFindFont = this.workbook.createFont();
            hSSFFontFindFont.setBoldweight(z4 ? (short) 700 : (short) 0);
            hSSFFontFindFont.setColor(hSSFColorFindColor.getIndex());
            hSSFFontFindFont.setFontHeight((short) (font.getSize() * 20));
            hSSFFontFindFont.setFontName(font.getName());
            hSSFFontFindFont.setItalic(z7);
            hSSFFontFindFont.setStrikeout(false);
            hSSFFontFindFont.setTypeOffset((short) 0);
            hSSFFontFindFont.setUnderline((byte) 0);
        }
        return hSSFFontFindFont;
    }

    public void clearRect(int i10, int i11, int i12, int i13) {
        Color color = this.foreground;
        setColor(this.background);
        fillRect(i10, i11, i12, i13);
        setColor(color);
    }

    public void clipRect(int i10, int i11, int i12, int i13) {
        if (logger.check(5)) {
            logger.log(5, "clipRect not supported");
        }
    }

    public void copyArea(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (logger.check(5)) {
            logger.log(5, "copyArea not supported");
        }
    }

    public Graphics create() {
        return new EscherGraphics(this.escherGroup, this.workbook, this.foreground, this.font, this.verticalPointsPerPixel);
    }

    public void dispose() {
    }

    public void drawArc(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (logger.check(5)) {
            logger.log(5, "drawArc not supported");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean drawImage(Image image, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Color color, ImageObserver imageObserver) {
        if (!logger.check(5)) {
            return true;
        }
        logger.log(5, "drawImage not supported");
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void drawLine(int i10, int i11, int i12, int i13) {
        drawLine(i10, i11, i12, i13, 0);
    }

    public void drawOval(int i10, int i11, int i12, int i13) {
        HSSFSimpleShape hSSFSimpleShapeCreateShape = this.escherGroup.createShape(new HSSFChildAnchor(i10, i11, i12 + i10, i13 + i11));
        hSSFSimpleShapeCreateShape.setShapeType(3);
        hSSFSimpleShapeCreateShape.setLineWidth(0);
        hSSFSimpleShapeCreateShape.setLineStyleColor(this.foreground.getRed(), this.foreground.getGreen(), this.foreground.getBlue());
        hSSFSimpleShapeCreateShape.setNoFill(true);
    }

    public void drawPolygon(int[] iArr, int[] iArr2, int i10) {
        int iFindBiggest = findBiggest(iArr);
        int iFindBiggest2 = findBiggest(iArr2);
        int iFindSmallest = findSmallest(iArr);
        int iFindSmallest2 = findSmallest(iArr2);
        HSSFPolygon hSSFPolygonCreatePolygon = this.escherGroup.createPolygon(new HSSFChildAnchor(iFindSmallest, iFindSmallest2, iFindBiggest, iFindBiggest2));
        hSSFPolygonCreatePolygon.setPolygonDrawArea(iFindBiggest - iFindSmallest, iFindBiggest2 - iFindSmallest2);
        hSSFPolygonCreatePolygon.setPoints(addToAll(iArr, -iFindSmallest), addToAll(iArr2, -iFindSmallest2));
        hSSFPolygonCreatePolygon.setLineStyleColor(this.foreground.getRed(), this.foreground.getGreen(), this.foreground.getBlue());
        hSSFPolygonCreatePolygon.setLineWidth(0);
        hSSFPolygonCreatePolygon.setNoFill(true);
    }

    public void drawPolyline(int[] iArr, int[] iArr2, int i10) {
        if (logger.check(5)) {
            logger.log(5, "drawPolyline not supported");
        }
    }

    public void drawRect(int i10, int i11, int i12, int i13) {
        if (logger.check(5)) {
            logger.log(5, "drawRect not supported");
        }
    }

    public void drawRoundRect(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (logger.check(5)) {
            logger.log(5, "drawRoundRect not supported");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void drawString(String str, int i10, int i11) {
        if (str == null || str.equals("")) {
            return;
        }
        Font font = this.font.getName().equals("SansSerif") ? new Font(HSSFFont.FONT_ARIAL, this.font.getStyle(), (int) (this.font.getSize() / this.verticalPixelsPerPoint)) : new Font(this.font.getName(), this.font.getStyle(), (int) (this.font.getSize() / this.verticalPixelsPerPoint));
        int stringWidth = (StaticFontMetrics.getFontDetails(font).getStringWidth(str) * 8) + 12;
        int size = ((int) ((this.font.getSize() / this.verticalPixelsPerPoint) + 6.0f)) * 2;
        float size2 = this.font.getSize();
        float f10 = this.verticalPixelsPerPoint;
        int i12 = (int) (i11 - ((f10 * 2.0f) + (size2 / f10)));
        HSSFTextbox hSSFTextboxCreateTextbox = this.escherGroup.createTextbox(new HSSFChildAnchor(i10, i12, stringWidth + i10, size + i12));
        hSSFTextboxCreateTextbox.setNoFill(true);
        hSSFTextboxCreateTextbox.setLineStyle(-1);
        HSSFRichTextString hSSFRichTextString = new HSSFRichTextString(str);
        hSSFRichTextString.applyFont(matchFont(font));
        hSSFTextboxCreateTextbox.setString(hSSFRichTextString);
    }

    public void fillArc(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (logger.check(5)) {
            logger.log(5, "fillArc not supported");
        }
    }

    public void fillOval(int i10, int i11, int i12, int i13) {
        HSSFSimpleShape hSSFSimpleShapeCreateShape = this.escherGroup.createShape(new HSSFChildAnchor(i10, i11, i12 + i10, i13 + i11));
        hSSFSimpleShapeCreateShape.setShapeType(3);
        hSSFSimpleShapeCreateShape.setLineStyle(-1);
        hSSFSimpleShapeCreateShape.setFillColor(this.foreground.getRed(), this.foreground.getGreen(), this.foreground.getBlue());
        hSSFSimpleShapeCreateShape.setLineStyleColor(this.foreground.getRed(), this.foreground.getGreen(), this.foreground.getBlue());
        hSSFSimpleShapeCreateShape.setNoFill(false);
    }

    public void fillPolygon(int[] iArr, int[] iArr2, int i10) {
        int iFindBiggest = findBiggest(iArr);
        int iFindBiggest2 = findBiggest(iArr2);
        int iFindSmallest = findSmallest(iArr);
        int iFindSmallest2 = findSmallest(iArr2);
        HSSFPolygon hSSFPolygonCreatePolygon = this.escherGroup.createPolygon(new HSSFChildAnchor(iFindSmallest, iFindSmallest2, iFindBiggest, iFindBiggest2));
        hSSFPolygonCreatePolygon.setPolygonDrawArea(iFindBiggest - iFindSmallest, iFindBiggest2 - iFindSmallest2);
        hSSFPolygonCreatePolygon.setPoints(addToAll(iArr, -iFindSmallest), addToAll(iArr2, -iFindSmallest2));
        hSSFPolygonCreatePolygon.setLineStyleColor(this.foreground.getRed(), this.foreground.getGreen(), this.foreground.getBlue());
        hSSFPolygonCreatePolygon.setFillColor(this.foreground.getRed(), this.foreground.getGreen(), this.foreground.getBlue());
    }

    public void fillRect(int i10, int i11, int i12, int i13) {
        HSSFSimpleShape hSSFSimpleShapeCreateShape = this.escherGroup.createShape(new HSSFChildAnchor(i10, i11, i12 + i10, i13 + i11));
        hSSFSimpleShapeCreateShape.setShapeType(1);
        hSSFSimpleShapeCreateShape.setLineStyle(-1);
        hSSFSimpleShapeCreateShape.setFillColor(this.foreground.getRed(), this.foreground.getGreen(), this.foreground.getBlue());
        hSSFSimpleShapeCreateShape.setLineStyleColor(this.foreground.getRed(), this.foreground.getGreen(), this.foreground.getBlue());
    }

    public void fillRoundRect(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (logger.check(5)) {
            logger.log(5, "fillRoundRect not supported");
        }
    }

    public Color getBackground() {
        return this.background;
    }

    public Shape getClip() {
        return getClipBounds();
    }

    public Rectangle getClipBounds() {
        return null;
    }

    public Rectangle getClipRect() {
        return getClipBounds();
    }

    public Color getColor() {
        return this.foreground;
    }

    public HSSFShapeGroup getEscherGraphics() {
        return this.escherGroup;
    }

    public Font getFont() {
        return this.font;
    }

    public FontMetrics getFontMetrics(Font font) {
        return Toolkit.getDefaultToolkit().getFontMetrics(font);
    }

    public void setBackground(Color color) {
        this.background = color;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setClip(Shape shape) {
    }

    public void setColor(Color color) {
        this.foreground = color;
    }

    public void setFont(Font font) {
        this.font = font;
    }

    public void setPaintMode() {
        if (logger.check(5)) {
            logger.log(5, "setPaintMode not supported");
        }
    }

    public void setXORMode(Color color) {
        if (logger.check(5)) {
            logger.log(5, "setXORMode not supported");
        }
    }

    public void translate(int i10, int i11) {
        if (logger.check(5)) {
            logger.log(5, "translate not supported");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void drawLine(int i10, int i11, int i12, int i13, int i14) {
        HSSFSimpleShape hSSFSimpleShapeCreateShape = this.escherGroup.createShape(new HSSFChildAnchor(i10, i11, i12, i13));
        hSSFSimpleShapeCreateShape.setShapeType(20);
        hSSFSimpleShapeCreateShape.setLineWidth(i14);
        hSSFSimpleShapeCreateShape.setLineStyleColor(this.foreground.getRed(), this.foreground.getGreen(), this.foreground.getBlue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setClip(int i10, int i11, int i12, int i13) {
        setClip(new Rectangle(i10, i11, i12, i13));
    }

    public boolean drawImage(Image image, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, ImageObserver imageObserver) {
        if (!logger.check(5)) {
            return true;
        }
        logger.log(5, "drawImage not supported");
        return true;
    }

    public boolean drawImage(Image image, int i10, int i11, int i12, int i13, Color color, ImageObserver imageObserver) {
        return drawImage(image, i10, i11, i10 + i12, i11 + i13, 0, 0, image.getWidth(imageObserver), image.getHeight(imageObserver), color, imageObserver);
    }

    public boolean drawImage(Image image, int i10, int i11, int i12, int i13, ImageObserver imageObserver) {
        return drawImage(image, i10, i11, i10 + i12, i11 + i13, 0, 0, image.getWidth(imageObserver), image.getHeight(imageObserver), imageObserver);
    }

    public boolean drawImage(Image image, int i10, int i11, Color color, ImageObserver imageObserver) {
        return drawImage(image, i10, i11, image.getWidth(imageObserver), image.getHeight(imageObserver), color, imageObserver);
    }

    public boolean drawImage(Image image, int i10, int i11, ImageObserver imageObserver) {
        return drawImage(image, i10, i11, image.getWidth(imageObserver), image.getHeight(imageObserver), imageObserver);
    }

    public EscherGraphics(HSSFShapeGroup hSSFShapeGroup, HSSFWorkbook hSSFWorkbook, Color color, Font font, float f10) {
        this.verticalPointsPerPixel = 1.0f;
        this.background = Color.white;
        this.escherGroup = hSSFShapeGroup;
        this.workbook = hSSFWorkbook;
        this.foreground = color;
        this.font = font;
        this.verticalPointsPerPixel = f10;
        this.verticalPixelsPerPoint = 1.0f / f10;
    }

    public void drawString(AttributedCharacterIterator attributedCharacterIterator, int i10, int i11) {
        if (logger.check(5)) {
            logger.log(5, "drawString not supported");
        }
    }
}
