package org.apache.poi.hslf.model;

import Mf.f;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.font.FontRenderContext;
import java.awt.font.LineBreakMeasurer;
import java.awt.font.TextAttribute;
import java.awt.font.TextLayout;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;
import java.util.ArrayList;
import org.apache.poi.hslf.record.TextRulerAtom;
import org.apache.poi.hslf.usermodel.RichTextRun;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class TextPainter {
    protected static final char DEFAULT_BULLET_CHAR = 9632;
    protected TextShape _shape;
    protected POILogger logger = POILogFactory.getLogger(TextPainter.class);

    public static class TextElement {
        public int _align;
        public AttributedString _bullet;
        public int _bulletOffset;
        public AttributedString _text;
        public int _textOffset;
        public float advance;
        public float ascent;
        public float descent;
        public int textEndIndex;
        public int textStartIndex;
    }

    public TextPainter(TextShape textShape) {
        this._shape = textShape;
    }

    public AttributedString getAttributedString(TextRun textRun) {
        AttributedString attributedString = new AttributedString(textRun.getText().replace('\t', ' ').replace((char) 160, ' '));
        RichTextRun[] richTextRuns = textRun.getRichTextRuns();
        for (int i10 = 0; i10 < richTextRuns.length; i10++) {
            int startIndex = richTextRuns[i10].getStartIndex();
            int endIndex = richTextRuns[i10].getEndIndex();
            if (startIndex == endIndex) {
                this.logger.log(3, "Skipping RichTextRun with zero length");
            } else {
                attributedString.addAttribute(TextAttribute.FAMILY, richTextRuns[i10].getFontName(), startIndex, endIndex);
                attributedString.addAttribute(TextAttribute.SIZE, new Float(richTextRuns[i10].getFontSize()), startIndex, endIndex);
                attributedString.addAttribute(TextAttribute.FOREGROUND, richTextRuns[i10].getFontColor(), startIndex, endIndex);
                if (richTextRuns[i10].isBold()) {
                    attributedString.addAttribute(TextAttribute.WEIGHT, TextAttribute.WEIGHT_BOLD, startIndex, endIndex);
                }
                if (richTextRuns[i10].isItalic()) {
                    attributedString.addAttribute(TextAttribute.POSTURE, TextAttribute.POSTURE_OBLIQUE, startIndex, endIndex);
                }
                if (richTextRuns[i10].isUnderlined()) {
                    attributedString.addAttribute(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON, startIndex, endIndex);
                    attributedString.addAttribute(TextAttribute.INPUT_METHOD_UNDERLINE, TextAttribute.UNDERLINE_LOW_TWO_PIXEL, startIndex, endIndex);
                }
                if (richTextRuns[i10].isStrikethrough()) {
                    attributedString.addAttribute(TextAttribute.STRIKETHROUGH, TextAttribute.STRIKETHROUGH_ON, startIndex, endIndex);
                }
                int superscript = richTextRuns[i10].getSuperscript();
                if (superscript != 0) {
                    attributedString.addAttribute(TextAttribute.SUPERSCRIPT, superscript > 0 ? TextAttribute.SUPERSCRIPT_SUPER : TextAttribute.SUPERSCRIPT_SUB, startIndex, endIndex);
                }
            }
        }
        return attributedString;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d1 A[PHI: r14
      0x00d1: PHI (r14v4 int) = (r14v3 int), (r14v6 int) binds: [B:27:0x00ae, B:33:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextElement[] getTextElements(float f10, FontRenderContext fontRenderContext) {
        String text;
        int i10;
        float f11 = f10;
        TextRun textRun = this._shape.getTextRun();
        if (textRun == null || (text = textRun.getText()) == null || text.equals("")) {
            return null;
        }
        AttributedCharacterIterator iterator = getAttributedString(textRun).getIterator();
        int beginIndex = iterator.getBeginIndex();
        int endIndex = iterator.getEndIndex();
        ArrayList arrayList = new ArrayList();
        LineBreakMeasurer lineBreakMeasurer = new LineBreakMeasurer(iterator, fontRenderContext);
        lineBreakMeasurer.setPosition(beginIndex);
        while (true) {
            if (lineBreakMeasurer.getPosition() >= endIndex) {
                break;
            }
            int position = lineBreakMeasurer.getPosition();
            int iIndexOf = text.indexOf(10, lineBreakMeasurer.getPosition() + 1);
            boolean z4 = text.charAt(position) == '\n';
            if (z4) {
                lineBreakMeasurer.setPosition(position);
                position++;
            }
            RichTextRun richTextRunAt = textRun.getRichTextRunAt(position == text.length() ? position - 1 : position);
            if (richTextRunAt == null) {
                POILogger pOILogger = this.logger;
                StringBuilder sbG = f.g(position, "RichTextRun not found at pos", "; text.length: ");
                sbG.append(text.length());
                pOILogger.log(5, sbG.toString());
                break;
            }
            float marginLeft = (f11 - this._shape.getMarginLeft()) - this._shape.getMarginRight();
            int bulletOffset = richTextRunAt.getBulletOffset();
            int textOffset = richTextRunAt.getTextOffset();
            int indentLevel = richTextRunAt.getIndentLevel();
            TextRulerAtom textRuler = textRun.getTextRuler();
            if (textRuler == null) {
                i10 = textOffset;
            } else {
                int i11 = (textRuler.getBulletOffsets()[indentLevel] * 72) / Shape.MASTER_DPI;
                i10 = (textRuler.getTextOffsets()[indentLevel] * 72) / Shape.MASTER_DPI;
                if (i11 > i10) {
                    i11 = i10;
                    i10 = i11;
                }
                if (i11 != 0) {
                    bulletOffset = i11;
                }
                if (i10 == 0) {
                }
            }
            if (bulletOffset > 0 || z4 || position == 0) {
                marginLeft -= i10;
            }
            TextRun textRun2 = textRun;
            if (this._shape.getWordWrap() == 2) {
                marginLeft = this._shape.getSheet().getSlideShow().getPageSize().width;
            }
            float f12 = 1.0f + marginLeft;
            int i12 = endIndex;
            if (iIndexOf != -1) {
                endIndex = iIndexOf;
            }
            TextLayout textLayoutNextLayout = lineBreakMeasurer.nextLayout(f12, endIndex, true);
            if (textLayoutNextLayout == null) {
                if (iIndexOf == -1) {
                    iIndexOf = i12;
                }
                textLayoutNextLayout = lineBreakMeasurer.nextLayout(f11, iIndexOf, false);
            }
            if (textLayoutNextLayout == null) {
                this.logger.log(5, "Failed to break text into lines: wrappingWidth: " + marginLeft + "; text: " + richTextRunAt.getText());
                lineBreakMeasurer.setPosition(richTextRunAt.getEndIndex());
            } else {
                int position2 = lineBreakMeasurer.getPosition();
                LineBreakMeasurer lineBreakMeasurer2 = lineBreakMeasurer;
                float height = (float) textLayoutNextLayout.getBounds().getHeight();
                int lineSpacing = richTextRunAt.getLineSpacing();
                if (lineSpacing == 0) {
                    lineSpacing = 100;
                }
                TextElement textElement = new TextElement();
                if (lineSpacing >= 0) {
                    textElement.ascent = (textLayoutNextLayout.getAscent() * lineSpacing) / 100.0f;
                } else {
                    textElement.ascent = ((-lineSpacing) * 72) / Shape.MASTER_DPI;
                }
                textElement._align = richTextRunAt.getAlignment();
                textElement.advance = textLayoutNextLayout.getAdvance();
                textElement._textOffset = i10;
                textElement._text = new AttributedString(iterator, position, position2);
                textElement.textStartIndex = position;
                textElement.textEndIndex = position2;
                if (z4) {
                    int spaceBefore = richTextRunAt.getSpaceBefore();
                    textElement.ascent += spaceBefore >= 0 ? (spaceBefore * height) / 100.0f : ((-spaceBefore) * 72) / Shape.MASTER_DPI;
                }
                float descent = lineSpacing >= 0 ? ((textLayoutNextLayout.getDescent() + textLayoutNextLayout.getLeading()) * lineSpacing) / 100.0f : ((-lineSpacing) * 72) / Shape.MASTER_DPI;
                if (z4) {
                    int spaceAfter = richTextRunAt.getSpaceAfter();
                    textElement.ascent += spaceAfter >= 0 ? (height * spaceAfter) / 100.0f : ((-spaceAfter) * 72) / Shape.MASTER_DPI;
                }
                textElement.descent = descent;
                if (richTextRunAt.isBullet() && (z4 || position == 0)) {
                    iterator.setIndex(position);
                    AttributedString attributedString = new AttributedString(Character.toString(richTextRunAt.getBulletChar()));
                    Color bulletColor = richTextRunAt.getBulletColor();
                    if (bulletColor != null) {
                        attributedString.addAttribute(TextAttribute.FOREGROUND, bulletColor);
                    } else {
                        TextAttribute textAttribute = TextAttribute.FOREGROUND;
                        attributedString.addAttribute(textAttribute, iterator.getAttribute(textAttribute));
                    }
                    int bulletFont = richTextRunAt.getBulletFont();
                    if (bulletFont == -1) {
                        bulletFont = richTextRunAt.getFontIndex();
                    }
                    PPFont font = this._shape.getSheet().getSlideShow().getFont(bulletFont);
                    TextAttribute textAttribute2 = TextAttribute.FAMILY;
                    attributedString.addAttribute(textAttribute2, font.getFontName());
                    int bulletSize = richTextRunAt.getBulletSize();
                    int fontSize = richTextRunAt.getFontSize();
                    if (bulletSize != -1) {
                        fontSize = Math.round(fontSize * bulletSize * 0.01f);
                    }
                    attributedString.addAttribute(TextAttribute.SIZE, new Float(fontSize));
                    if (!new Font(font.getFontName(), 0, 1).canDisplay(richTextRunAt.getBulletChar())) {
                        attributedString.addAttribute(textAttribute2, HSSFFont.FONT_ARIAL);
                        attributedString = new AttributedString("■", attributedString.getIterator().getAttributes());
                    }
                    if (text.substring(position, position2).length() > 1) {
                        textElement._bullet = attributedString;
                        textElement._bulletOffset = bulletOffset;
                    }
                }
                arrayList.add(textElement);
                f11 = f10;
                lineBreakMeasurer = lineBreakMeasurer2;
            }
            textRun = textRun2;
            endIndex = i12;
        }
        return (TextElement[]) arrayList.toArray(new TextElement[arrayList.size()]);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void paint(Graphics2D graphics2D) {
        double marginTop;
        double height;
        Rectangle2D logicalAnchor2D = this._shape.getLogicalAnchor2D();
        TextElement[] textElements = getTextElements((float) logicalAnchor2D.getWidth(), graphics2D.getFontRenderContext());
        if (textElements == null) {
            return;
        }
        float f10 = 0.0f;
        for (TextElement textElement : textElements) {
            f10 += textElement.ascent + textElement.descent;
        }
        int verticalAlignment = this._shape.getVerticalAlignment();
        double y10 = logicalAnchor2D.getY();
        if (verticalAlignment == 0) {
            marginTop = this._shape.getMarginTop();
            height = y10 + marginTop;
        } else if (verticalAlignment != 2) {
            if (verticalAlignment != 6) {
                marginTop = ((((((float) logicalAnchor2D.getHeight()) - f10) - this._shape.getMarginTop()) - this._shape.getMarginBottom()) / 2.0f) + this._shape.getMarginTop();
            }
            height = y10 + marginTop;
        } else {
            height = y10 + ((logicalAnchor2D.getHeight() - ((double) f10)) - ((double) this._shape.getMarginBottom()));
        }
        for (int i10 = 0; i10 < textElements.length; i10++) {
            double d = height + ((double) textElements[i10].ascent);
            Point2D.Double r32 = new Point2D.Double();
            r32.y = d;
            int i11 = textElements[i10]._align;
            if (i11 == 1) {
                r32.x = ((((logicalAnchor2D.getWidth() - ((double) textElements[i10].advance)) - ((double) this._shape.getMarginLeft())) - ((double) this._shape.getMarginRight())) / 2.0d) + logicalAnchor2D.getX() + ((double) this._shape.getMarginLeft());
            } else if (i11 != 2) {
                r32.x = logicalAnchor2D.getX() + ((double) this._shape.getMarginLeft());
            } else {
                r32.x = (((logicalAnchor2D.getWidth() - ((double) textElements[i10].advance)) - ((double) this._shape.getMarginLeft())) - ((double) this._shape.getMarginRight())) + logicalAnchor2D.getX() + ((double) this._shape.getMarginLeft());
            }
            AttributedString attributedString = textElements[i10]._bullet;
            if (attributedString != null) {
                graphics2D.drawString(attributedString.getIterator(), (float) (r32.x + ((double) textElements[i10]._bulletOffset)), (float) r32.y);
            }
            AttributedCharacterIterator iterator = textElements[i10]._text.getIterator();
            if (iterator.getEndIndex() > iterator.getBeginIndex()) {
                graphics2D.drawString(iterator, (float) (r32.x + ((double) textElements[i10]._textOffset)), (float) r32.y);
            }
            height = d + ((double) textElements[i10].descent);
        }
    }
}
