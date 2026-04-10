package org.apache.poi.xslf.usermodel;

import A.N;
import A3.H2;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.font.LineBreakMeasurer;
import java.awt.font.TextAttribute;
import java.awt.font.TextLayout;
import java.awt.geom.Rectangle2D;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.util.Internal;
import org.apache.poi.util.Units;
import org.apache.poi.xslf.model.ParagraphPropertyFetcher;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColor;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRegularTextRun;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextAutonumberBullet;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextField;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextLineBreak;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextNormalAutofit;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraph;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextSpacing;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextAlignType;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextAutonumberScheme;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPlaceholder;

/* JADX INFO: loaded from: classes7.dex */
public class XSLFTextParagraph implements Iterable<XSLFTextRun> {
    private TextFragment _bullet;
    private List<TextFragment> _lines;
    private double _maxLineHeight;
    private final CTTextParagraph _p;
    private final List<XSLFTextRun> _runs = new ArrayList();
    private final XSLFTextShape _shape;

    /* JADX INFO: renamed from: org.apache.poi.xslf.usermodel.XSLFTextParagraph$14, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass14 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$poi$xslf$usermodel$TextAlign;

        static {
            int[] iArr = new int[TextAlign.values().length];
            $SwitchMap$org$apache$poi$xslf$usermodel$TextAlign = iArr;
            try {
                iArr[TextAlign.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$poi$xslf$usermodel$TextAlign[TextAlign.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public XSLFTextParagraph(CTTextParagraph cTTextParagraph, XSLFTextShape xSLFTextShape) {
        this._p = cTTextParagraph;
        this._shape = xSLFTextShape;
        for (XmlObject xmlObject : cTTextParagraph.selectPath(CloudFilterItem.FILTER_TYPE_ALL)) {
            if (xmlObject instanceof CTRegularTextRun) {
                this._runs.add(new XSLFTextRun((CTRegularTextRun) xmlObject, this));
            } else if (xmlObject instanceof CTTextLineBreak) {
                CTRegularTextRun cTRegularTextRunNewInstance = CTRegularTextRun.Factory.newInstance();
                cTRegularTextRunNewInstance.setRPr(((CTTextLineBreak) xmlObject).getRPr());
                cTRegularTextRunNewInstance.setT("\n");
                this._runs.add(new XSLFTextRun(cTRegularTextRunNewInstance, this));
            } else if (xmlObject instanceof CTTextField) {
                CTTextField cTTextField = (CTTextField) xmlObject;
                CTRegularTextRun cTRegularTextRunNewInstance2 = CTRegularTextRun.Factory.newInstance();
                cTRegularTextRunNewInstance2.setRPr(cTTextField.getRPr());
                cTRegularTextRunNewInstance2.setT(cTTextField.getT());
                this._runs.add(new XSLFTextRun(cTRegularTextRunNewInstance2, this));
            }
        }
    }

    private void ensureNotEmpty() {
        XSLFTextRun xSLFTextRunAddNewTextRun = addNewTextRun();
        xSLFTextRunAddNewTextRun.setText(" ");
        CTTextCharacterProperties endParaRPr = this._p.getEndParaRPr();
        if (endParaRPr == null || !endParaRPr.isSetSz()) {
            return;
        }
        xSLFTextRunAddNewTextRun.setFontSize(endParaRPr.getSz() / 100);
    }

    private boolean fetchParagraphProperty(ParagraphPropertyFetcher paragraphPropertyFetcher) {
        CTTextParagraphProperties defaultMasterStyle;
        CTTextParagraphProperties defaultParagraphStyle;
        boolean zFetch = this._p.isSetPPr() ? paragraphPropertyFetcher.fetch(this._p.getPPr()) : false;
        if (zFetch) {
            return zFetch;
        }
        XSLFTextShape parentShape = getParentShape();
        boolean zFetchShapeProperty = parentShape.fetchShapeProperty(paragraphPropertyFetcher);
        if (zFetchShapeProperty) {
            return zFetchShapeProperty;
        }
        boolean zFetch2 = (parentShape.getCTPlaceholder() != null || (defaultParagraphStyle = getParentShape().getSheet().getSlideShow().getDefaultParagraphStyle(getLevel())) == null) ? zFetchShapeProperty : paragraphPropertyFetcher.fetch(defaultParagraphStyle);
        return (zFetch2 || (defaultMasterStyle = getDefaultMasterStyle()) == null) ? zFetch2 : paragraphPropertyFetcher.fetch(defaultMasterStyle);
    }

    public XSLFTextRun addLineBreak() {
        CTTextCharacterProperties cTTextCharacterPropertiesAddNewRPr = this._p.addNewBr().addNewRPr();
        if (this._runs.size() > 0) {
            cTTextCharacterPropertiesAddNewRPr.set(((XSLFTextRun) H2.g(1, this._runs)).getRPr());
        }
        CTRegularTextRun cTRegularTextRunNewInstance = CTRegularTextRun.Factory.newInstance();
        cTRegularTextRunNewInstance.setRPr(cTTextCharacterPropertiesAddNewRPr);
        cTRegularTextRunNewInstance.setT("\n");
        XSLFLineBreak xSLFLineBreak = new XSLFLineBreak(cTRegularTextRunNewInstance, this, cTTextCharacterPropertiesAddNewRPr);
        this._runs.add(xSLFLineBreak);
        return xSLFLineBreak;
    }

    public XSLFTextRun addNewTextRun() {
        CTRegularTextRun cTRegularTextRunAddNewR = this._p.addNewR();
        cTRegularTextRunAddNewR.addNewRPr().setLang("en-US");
        XSLFTextRun xSLFTextRun = new XSLFTextRun(cTRegularTextRunAddNewR, this);
        this._runs.add(xSLFTextRun);
        return xSLFTextRun;
    }

    public void addTabStop(double d) {
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        (pPr.isSetTabLst() ? pPr.getTabLst() : pPr.addNewTabLst()).addNewTab().setPos(Units.toEMU(d));
    }

    public List<TextFragment> breakText(Graphics2D graphics2D) {
        int position;
        this._lines = new ArrayList();
        boolean z4 = this._runs.size() == 0;
        if (this._runs.size() == 0) {
            ensureNotEmpty();
        }
        String renderableText = getRenderableText();
        if (renderableText.length() == 0) {
            return this._lines;
        }
        AttributedCharacterIterator iterator = getAttributedString(graphics2D).getIterator();
        LineBreakMeasurer lineBreakMeasurer = new LineBreakMeasurer(iterator, graphics2D.getFontRenderContext());
        do {
            int position2 = lineBreakMeasurer.getPosition();
            double wrappingWidth = getWrappingWidth(this._lines.size() == 0, graphics2D) + 1.0d;
            double d = wrappingWidth >= 0.0d ? wrappingWidth : 1.0d;
            int iIndexOf = renderableText.indexOf(10, position2 + 1);
            if (iIndexOf == -1) {
                iIndexOf = iterator.getEndIndex();
            }
            float f10 = (float) d;
            TextLayout textLayoutNextLayout = lineBreakMeasurer.nextLayout(f10, iIndexOf, true);
            if (textLayoutNextLayout == null) {
                textLayoutNextLayout = lineBreakMeasurer.nextLayout(f10, iIndexOf, false);
            }
            if (textLayoutNextLayout == null) {
                break;
            }
            position = lineBreakMeasurer.getPosition();
            if (position < iterator.getEndIndex() && renderableText.charAt(position) == '\n') {
                lineBreakMeasurer.setPosition(position + 1);
            }
            TextAlign textAlign = getTextAlign();
            if (textAlign == TextAlign.JUSTIFY || textAlign == TextAlign.JUSTIFY_LOW) {
                textLayoutNextLayout = textLayoutNextLayout.getJustifiedLayout(f10);
            }
            AttributedString attributedString = new AttributedString(iterator, position2, position);
            if (z4) {
                attributedString = null;
            }
            this._lines.add(new TextFragment(textLayoutNextLayout, attributedString));
            this._maxLineHeight = Math.max(this._maxLineHeight, r6.getHeight());
        } while (position != iterator.getEndIndex());
        if (isBullet() && !z4) {
            String bulletCharacter = getBulletCharacter();
            String bulletFont = getBulletFont();
            if (bulletFont == null) {
                bulletFont = getTextRuns().get(0).getFontFamily();
            }
            if (bulletCharacter != null && bulletFont != null && this._lines.size() > 0) {
                AttributedString attributedString2 = new AttributedString(bulletCharacter);
                AttributedCharacterIterator iterator2 = this._lines.get(0)._str.getIterator();
                Object bulletFontColor = getBulletFontColor();
                TextAttribute textAttribute = TextAttribute.FOREGROUND;
                if (bulletFontColor == null) {
                    bulletFontColor = iterator2.getAttribute(textAttribute);
                }
                attributedString2.addAttribute(textAttribute, bulletFontColor);
                attributedString2.addAttribute(TextAttribute.FAMILY, bulletFont);
                TextAttribute textAttribute2 = TextAttribute.SIZE;
                float fFloatValue = ((Float) iterator2.getAttribute(textAttribute2)).floatValue();
                float bulletFontSize = (float) getBulletFontSize();
                attributedString2.addAttribute(textAttribute2, Float.valueOf(bulletFontSize > 0.0f ? (float) (((double) bulletFontSize) * 0.01d * ((double) fFloatValue)) : -bulletFontSize));
                this._bullet = new TextFragment(new TextLayout(attributedString2.getIterator(), graphics2D.getFontRenderContext()), attributedString2);
            }
        }
        return this._lines;
    }

    public void copy(XSLFTextParagraph xSLFTextParagraph) {
        TextAlign textAlign = xSLFTextParagraph.getTextAlign();
        if (textAlign != getTextAlign()) {
            setTextAlign(textAlign);
        }
        boolean zIsBullet = xSLFTextParagraph.isBullet();
        if (zIsBullet != isBullet()) {
            setBullet(zIsBullet);
            if (zIsBullet) {
                String bulletFont = xSLFTextParagraph.getBulletFont();
                if (bulletFont != null && !bulletFont.equals(getBulletFont())) {
                    setBulletFont(bulletFont);
                }
                String bulletCharacter = xSLFTextParagraph.getBulletCharacter();
                if (bulletCharacter != null && !bulletCharacter.equals(getBulletCharacter())) {
                    setBulletCharacter(bulletCharacter);
                }
                Color bulletFontColor = xSLFTextParagraph.getBulletFontColor();
                if (bulletFontColor != null && !bulletFontColor.equals(getBulletFontColor())) {
                    setBulletFontColor(bulletFontColor);
                }
                double bulletFontSize = xSLFTextParagraph.getBulletFontSize();
                if (bulletFontSize != getBulletFontSize()) {
                    setBulletFontSize(bulletFontSize);
                }
            }
        }
        double leftMargin = xSLFTextParagraph.getLeftMargin();
        if (leftMargin != getLeftMargin()) {
            setLeftMargin(leftMargin);
        }
        double indent = xSLFTextParagraph.getIndent();
        if (indent != getIndent()) {
            setIndent(indent);
        }
        double spaceAfter = xSLFTextParagraph.getSpaceAfter();
        if (spaceAfter != getSpaceAfter()) {
            setSpaceAfter(spaceAfter);
        }
        double spaceBefore = xSLFTextParagraph.getSpaceBefore();
        if (spaceBefore != getSpaceBefore()) {
            setSpaceBefore(spaceBefore);
        }
        double lineSpacing = xSLFTextParagraph.getLineSpacing();
        if (lineSpacing != getLineSpacing()) {
            setLineSpacing(lineSpacing);
        }
        List<XSLFTextRun> textRuns = xSLFTextParagraph.getTextRuns();
        List<XSLFTextRun> textRuns2 = getTextRuns();
        for (int i10 = 0; i10 < textRuns.size(); i10++) {
            textRuns2.get(i10).copy(textRuns.get(i10));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double draw(Graphics2D graphics2D, double d, double d10) {
        int i10;
        double d11;
        double width;
        double d12;
        double leftInset = this._shape.getLeftInset();
        double rightInset = this._shape.getRightInset();
        Rectangle2D anchor = new RenderableShape(this._shape).getAnchor(graphics2D);
        double leftMargin = getLeftMargin();
        double indent = getIndent();
        double lineSpacing = getLineSpacing();
        int i11 = 1;
        double height = d10;
        boolean z4 = true;
        for (TextFragment textFragment : this._lines) {
            double advance = d + leftMargin;
            if (z4) {
                TextFragment textFragment2 = this._bullet;
                if (textFragment2 == null) {
                    i10 = i11;
                    d11 = lineSpacing;
                } else if (indent < 0.0d) {
                    i10 = i11;
                    d11 = lineSpacing;
                    textFragment2.draw(graphics2D, advance + indent, height);
                } else {
                    i10 = i11;
                    d11 = lineSpacing;
                    if (indent > 0.0d) {
                        textFragment2.draw(graphics2D, advance, height);
                    } else {
                        textFragment2.draw(graphics2D, advance, height);
                        advance += (double) (this._bullet._layout.getAdvance() + 1.0f);
                    }
                }
                advance += indent;
            } else {
                i10 = i11;
                d11 = lineSpacing;
            }
            int i12 = AnonymousClass14.$SwitchMap$org$apache$poi$xslf$usermodel$TextAlign[getTextAlign().ordinal()];
            if (i12 == i10) {
                width = ((((anchor.getWidth() - leftMargin) - ((double) textFragment.getWidth())) - leftInset) - rightInset) / 2.0d;
            } else if (i12 != 2) {
                d12 = advance;
                textFragment.draw(graphics2D, d12, height);
                double d13 = d11;
                height = d13 <= 0.0d ? (d13 * 0.01d * ((double) textFragment.getHeight())) + height : height + (-d13);
                lineSpacing = d13;
                z4 = false;
                i11 = i10;
            } else {
                width = ((anchor.getWidth() - ((double) textFragment.getWidth())) - leftInset) - rightInset;
            }
            d12 = width + advance;
            textFragment.draw(graphics2D, d12, height);
            double d132 = d11;
            if (d132 <= 0.0d) {
            }
            lineSpacing = d132;
            z4 = false;
            i11 = i10;
        }
        return height - d10;
    }

    public AttributedString getAttributedString(Graphics2D graphics2D) {
        AttributedString attributedString = new AttributedString(getRenderableText());
        XSLFFontManager xSLFFontManager = (XSLFFontManager) graphics2D.getRenderingHint(XSLFRenderingHint.FONT_HANDLER);
        int i10 = 0;
        for (XSLFTextRun xSLFTextRun : this._runs) {
            int length = xSLFTextRun.getRenderableText().length();
            if (length != 0) {
                int i11 = length + i10;
                attributedString.addAttribute(TextAttribute.FOREGROUND, xSLFTextRun.getFontColor(), i10, i11);
                String fontFamily = xSLFTextRun.getFontFamily();
                if (xSLFFontManager != null) {
                    fontFamily = xSLFFontManager.getRendererableFont(fontFamily, xSLFTextRun.getPitchAndFamily());
                }
                attributedString.addAttribute(TextAttribute.FAMILY, fontFamily, i10, i11);
                attributedString.addAttribute(TextAttribute.SIZE, Float.valueOf((float) xSLFTextRun.getFontSize()), i10, i11);
                if (xSLFTextRun.isBold()) {
                    attributedString.addAttribute(TextAttribute.WEIGHT, TextAttribute.WEIGHT_BOLD, i10, i11);
                }
                if (xSLFTextRun.isItalic()) {
                    attributedString.addAttribute(TextAttribute.POSTURE, TextAttribute.POSTURE_OBLIQUE, i10, i11);
                }
                if (xSLFTextRun.isUnderline()) {
                    attributedString.addAttribute(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON, i10, i11);
                    attributedString.addAttribute(TextAttribute.INPUT_METHOD_UNDERLINE, TextAttribute.UNDERLINE_LOW_TWO_PIXEL, i10, i11);
                }
                if (xSLFTextRun.isStrikethrough()) {
                    attributedString.addAttribute(TextAttribute.STRIKETHROUGH, TextAttribute.STRIKETHROUGH_ON, i10, i11);
                }
                if (xSLFTextRun.isSubscript()) {
                    attributedString.addAttribute(TextAttribute.SUPERSCRIPT, TextAttribute.SUPERSCRIPT_SUB, i10, i11);
                }
                if (xSLFTextRun.isSuperscript()) {
                    attributedString.addAttribute(TextAttribute.SUPERSCRIPT, TextAttribute.SUPERSCRIPT_SUPER, i10, i11);
                }
                i10 = i11;
            }
        }
        return attributedString;
    }

    public String getBulletCharacter() {
        ParagraphPropertyFetcher<String> paragraphPropertyFetcher = new ParagraphPropertyFetcher<String>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.3
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (!cTTextParagraphProperties.isSetBuChar()) {
                    return false;
                }
                setValue(cTTextParagraphProperties.getBuChar().getChar());
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        return paragraphPropertyFetcher.getValue();
    }

    public String getBulletFont() {
        ParagraphPropertyFetcher<String> paragraphPropertyFetcher = new ParagraphPropertyFetcher<String>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.2
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (!cTTextParagraphProperties.isSetBuFont()) {
                    return false;
                }
                setValue(cTTextParagraphProperties.getBuFont().getTypeface());
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        return paragraphPropertyFetcher.getValue();
    }

    public Color getBulletFontColor() {
        final XSLFTheme theme = getParentShape().getSheet().getTheme();
        ParagraphPropertyFetcher<Color> paragraphPropertyFetcher = new ParagraphPropertyFetcher<Color>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.4
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (!cTTextParagraphProperties.isSetBuClr()) {
                    return false;
                }
                setValue(new XSLFColor(cTTextParagraphProperties.getBuClr(), theme, null).getColor());
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        return paragraphPropertyFetcher.getValue();
    }

    public double getBulletFontSize() {
        ParagraphPropertyFetcher<Double> paragraphPropertyFetcher = new ParagraphPropertyFetcher<Double>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.5
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (cTTextParagraphProperties.isSetBuSzPct()) {
                    setValue(Double.valueOf(((double) cTTextParagraphProperties.getBuSzPct().getVal()) * 0.001d));
                    return true;
                }
                if (!cTTextParagraphProperties.isSetBuSzPts()) {
                    return false;
                }
                setValue(Double.valueOf(((double) (-cTTextParagraphProperties.getBuSzPts().getVal())) * 0.01d));
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        if (paragraphPropertyFetcher.getValue() == null) {
            return 100.0d;
        }
        return paragraphPropertyFetcher.getValue().doubleValue();
    }

    public CTTextParagraphProperties getDefaultMasterStyle() {
        CTPlaceholder cTPlaceholder = this._shape.getCTPlaceholder();
        String str = "otherStyle";
        if (cTPlaceholder != null) {
            int iIntValue = cTPlaceholder.getType().intValue();
            if (iIntValue == 1 || iIntValue == 3) {
                str = "titleStyle";
            } else if (iIntValue != 5 && iIntValue != 6 && iIntValue != 7) {
                str = "bodyStyle";
            }
        }
        int level = getLevel();
        XSLFSheet sheet = this._shape.getSheet();
        while (sheet.getMasterSheet() != null) {
            sheet = sheet.getMasterSheet();
        }
        XmlObject xmlObject = sheet.getXmlObject();
        StringBuilder sbI = N.i("declare namespace p='http://schemas.openxmlformats.org/presentationml/2006/main' declare namespace a='http://schemas.openxmlformats.org/drawingml/2006/main' .//p:txStyles/p:", str, "/a:lvl");
        sbI.append(level + 1);
        sbI.append("pPr");
        XmlObject[] xmlObjectArrSelectPath = xmlObject.selectPath(sbI.toString());
        if (xmlObjectArrSelectPath.length == 1) {
            return (CTTextParagraphProperties) xmlObjectArrSelectPath[0];
        }
        throw new IllegalArgumentException("Failed to fetch default style for " + str + " and level=" + level);
    }

    public double getDefaultTabSize() {
        ParagraphPropertyFetcher<Double> paragraphPropertyFetcher = new ParagraphPropertyFetcher<Double>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.8
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (!cTTextParagraphProperties.isSetDefTabSz()) {
                    return false;
                }
                setValue(Double.valueOf(Units.toPoints(cTTextParagraphProperties.getDefTabSz())));
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        if (paragraphPropertyFetcher.getValue() == null) {
            return 0.0d;
        }
        return paragraphPropertyFetcher.getValue().doubleValue();
    }

    public double getIndent() {
        ParagraphPropertyFetcher<Double> paragraphPropertyFetcher = new ParagraphPropertyFetcher<Double>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.6
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (!cTTextParagraphProperties.isSetIndent()) {
                    return false;
                }
                setValue(Double.valueOf(Units.toPoints(cTTextParagraphProperties.getIndent())));
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        if (paragraphPropertyFetcher.getValue() == null) {
            return 0.0d;
        }
        return paragraphPropertyFetcher.getValue().doubleValue();
    }

    public double getLeftMargin() {
        ParagraphPropertyFetcher<Double> paragraphPropertyFetcher = new ParagraphPropertyFetcher<Double>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.7
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (!cTTextParagraphProperties.isSetMarL()) {
                    return false;
                }
                setValue(Double.valueOf(Units.toPoints(cTTextParagraphProperties.getMarL())));
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        if (paragraphPropertyFetcher.getValue() == null) {
            return 0.0d;
        }
        return paragraphPropertyFetcher.getValue().doubleValue();
    }

    public int getLevel() {
        CTTextParagraphProperties pPr = this._p.getPPr();
        if (pPr == null) {
            return 0;
        }
        return pPr.getLvl();
    }

    public double getLineSpacing() {
        CTTextNormalAutofit normAutofit;
        ParagraphPropertyFetcher<Double> paragraphPropertyFetcher = new ParagraphPropertyFetcher<Double>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.10
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (!cTTextParagraphProperties.isSetLnSpc()) {
                    return false;
                }
                CTTextSpacing lnSpc = cTTextParagraphProperties.getLnSpc();
                if (lnSpc.isSetSpcPct()) {
                    setValue(Double.valueOf(((double) lnSpc.getSpcPct().getVal()) * 0.001d));
                    return true;
                }
                if (!lnSpc.isSetSpcPts()) {
                    return true;
                }
                setValue(Double.valueOf(((double) (-lnSpc.getSpcPts().getVal())) * 0.01d));
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        double dDoubleValue = paragraphPropertyFetcher.getValue() == null ? 100.0d : paragraphPropertyFetcher.getValue().doubleValue();
        return (dDoubleValue <= 0.0d || (normAutofit = getParentShape().getTextBodyPr().getNormAutofit()) == null) ? dDoubleValue : dDoubleValue * (1.0d - (((double) normAutofit.getLnSpcReduction()) / 100000.0d));
    }

    public XSLFTextShape getParentShape() {
        return this._shape;
    }

    public String getRenderableText() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<XSLFTextRun> it = this._runs.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getRenderableText());
        }
        return sb2.toString();
    }

    public double getSpaceAfter() {
        ParagraphPropertyFetcher<Double> paragraphPropertyFetcher = new ParagraphPropertyFetcher<Double>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.12
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (!cTTextParagraphProperties.isSetSpcAft()) {
                    return false;
                }
                CTTextSpacing spcAft = cTTextParagraphProperties.getSpcAft();
                if (spcAft.isSetSpcPct()) {
                    setValue(Double.valueOf(((double) spcAft.getSpcPct().getVal()) * 0.001d));
                    return true;
                }
                if (!spcAft.isSetSpcPts()) {
                    return true;
                }
                setValue(Double.valueOf(((double) (-spcAft.getSpcPts().getVal())) * 0.01d));
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        if (paragraphPropertyFetcher.getValue() == null) {
            return 0.0d;
        }
        return paragraphPropertyFetcher.getValue().doubleValue();
    }

    public double getSpaceBefore() {
        ParagraphPropertyFetcher<Double> paragraphPropertyFetcher = new ParagraphPropertyFetcher<Double>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.11
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (!cTTextParagraphProperties.isSetSpcBef()) {
                    return false;
                }
                CTTextSpacing spcBef = cTTextParagraphProperties.getSpcBef();
                if (spcBef.isSetSpcPct()) {
                    setValue(Double.valueOf(((double) spcBef.getSpcPct().getVal()) * 0.001d));
                    return true;
                }
                if (!spcBef.isSetSpcPts()) {
                    return true;
                }
                setValue(Double.valueOf(((double) (-spcBef.getSpcPts().getVal())) * 0.01d));
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        if (paragraphPropertyFetcher.getValue() == null) {
            return 0.0d;
        }
        return paragraphPropertyFetcher.getValue().doubleValue();
    }

    public double getTabStop(final int i10) {
        ParagraphPropertyFetcher<Double> paragraphPropertyFetcher = new ParagraphPropertyFetcher<Double>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.9
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (!cTTextParagraphProperties.isSetTabLst()) {
                    return false;
                }
                if (i10 >= cTTextParagraphProperties.getTabLst().sizeOfTabArray()) {
                    return false;
                }
                setValue(Double.valueOf(Units.toPoints(r3.getTabArray(i10).getPos())));
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        if (paragraphPropertyFetcher.getValue() == null) {
            return 0.0d;
        }
        return paragraphPropertyFetcher.getValue().doubleValue();
    }

    public String getText() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<XSLFTextRun> it = this._runs.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().getText());
        }
        return sb2.toString();
    }

    public TextAlign getTextAlign() {
        ParagraphPropertyFetcher<TextAlign> paragraphPropertyFetcher = new ParagraphPropertyFetcher<TextAlign>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.1
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (!cTTextParagraphProperties.isSetAlgn()) {
                    return false;
                }
                setValue(TextAlign.values()[cTTextParagraphProperties.getAlgn().intValue() - 1]);
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        return paragraphPropertyFetcher.getValue() == null ? TextAlign.LEFT : paragraphPropertyFetcher.getValue();
    }

    public List<TextFragment> getTextLines() {
        return this._lines;
    }

    public List<XSLFTextRun> getTextRuns() {
        return this._runs;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0053, code lost:
    
        if (r6 > 0.0d) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double getWrappingWidth(boolean z4, Graphics2D graphics2D) {
        double leftInset = this._shape.getLeftInset();
        double rightInset = this._shape.getRightInset();
        Rectangle2D anchor = new RenderableShape(this._shape).getAnchor(graphics2D);
        double leftMargin = getLeftMargin();
        double indent = getIndent();
        if (!this._shape.getWordWrap()) {
            return this._shape.getSheet().getSlideShow().getPageSize().getWidth() - anchor.getX();
        }
        double width = ((anchor.getWidth() - leftInset) - rightInset) - leftMargin;
        if (z4) {
            if (!isBullet()) {
                if (indent <= 0.0d) {
                    if (indent < 0.0d) {
                        return width + leftMargin;
                    }
                }
                return width - indent;
            }
        }
        return width;
    }

    @Internal
    public CTTextParagraph getXmlObject() {
        return this._p;
    }

    public boolean isBullet() {
        ParagraphPropertyFetcher<Boolean> paragraphPropertyFetcher = new ParagraphPropertyFetcher<Boolean>(getLevel()) { // from class: org.apache.poi.xslf.usermodel.XSLFTextParagraph.13
            @Override // org.apache.poi.xslf.model.ParagraphPropertyFetcher
            public boolean fetch(CTTextParagraphProperties cTTextParagraphProperties) {
                if (cTTextParagraphProperties.isSetBuNone()) {
                    setValue(Boolean.FALSE);
                    return true;
                }
                if (!cTTextParagraphProperties.isSetBuFont() && !cTTextParagraphProperties.isSetBuChar()) {
                    return false;
                }
                setValue(Boolean.TRUE);
                return true;
            }
        };
        fetchParagraphProperty(paragraphPropertyFetcher);
        if (paragraphPropertyFetcher.getValue() == null) {
            return false;
        }
        return paragraphPropertyFetcher.getValue().booleanValue();
    }

    @Override // java.lang.Iterable
    public Iterator<XSLFTextRun> iterator() {
        return this._runs.iterator();
    }

    public void setBullet(boolean z4) {
        if (isBullet() == z4) {
            return;
        }
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        if (!z4) {
            pPr.addNewBuNone();
        } else {
            pPr.addNewBuFont().setTypeface(HSSFFont.FONT_ARIAL);
            pPr.addNewBuChar().setChar("•");
        }
    }

    public void setBulletAutoNumber(ListAutoNumber listAutoNumber, int i10) {
        if (i10 < 1) {
            throw new IllegalArgumentException("Start Number must be greater or equal that 1");
        }
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        CTTextAutonumberBullet buAutoNum = pPr.isSetBuAutoNum() ? pPr.getBuAutoNum() : pPr.addNewBuAutoNum();
        buAutoNum.setType(STTextAutonumberScheme.Enum.forInt(listAutoNumber.ordinal() + 1));
        buAutoNum.setStartAt(i10);
    }

    public void setBulletCharacter(String str) {
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        (pPr.isSetBuChar() ? pPr.getBuChar() : pPr.addNewBuChar()).setChar(str);
    }

    public void setBulletFont(String str) {
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        (pPr.isSetBuFont() ? pPr.getBuFont() : pPr.addNewBuFont()).setTypeface(str);
    }

    public void setBulletFontColor(Color color) {
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        CTColor buClr = pPr.isSetBuClr() ? pPr.getBuClr() : pPr.addNewBuClr();
        (buClr.isSetSrgbClr() ? buClr.getSrgbClr() : buClr.addNewSrgbClr()).setVal(new byte[]{(byte) color.getRed(), (byte) color.getGreen(), (byte) color.getBlue()});
    }

    public void setBulletFontSize(double d) {
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        if (d >= 0.0d) {
            (pPr.isSetBuSzPct() ? pPr.getBuSzPct() : pPr.addNewBuSzPct()).setVal((int) (d * 1000.0d));
            if (pPr.isSetBuSzPts()) {
                pPr.unsetBuSzPts();
                return;
            }
            return;
        }
        (pPr.isSetBuSzPts() ? pPr.getBuSzPts() : pPr.addNewBuSzPts()).setVal((int) ((-d) * 100.0d));
        if (pPr.isSetBuSzPct()) {
            pPr.unsetBuSzPct();
        }
    }

    public void setIndent(double d) {
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        if (d != -1.0d) {
            pPr.setIndent(Units.toEMU(d));
        } else if (pPr.isSetIndent()) {
            pPr.unsetIndent();
        }
    }

    public void setLeftMargin(double d) {
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        if (d != -1.0d) {
            pPr.setMarL(Units.toEMU(d));
        } else if (pPr.isSetMarL()) {
            pPr.unsetMarL();
        }
    }

    public void setLevel(int i10) {
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        (zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr()).setLvl(i10);
    }

    public void setLineSpacing(double d) {
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        CTTextSpacing cTTextSpacingNewInstance = CTTextSpacing.Factory.newInstance();
        if (d >= 0.0d) {
            cTTextSpacingNewInstance.addNewSpcPct().setVal((int) (d * 1000.0d));
        } else {
            cTTextSpacingNewInstance.addNewSpcPts().setVal((int) ((-d) * 100.0d));
        }
        pPr.setLnSpc(cTTextSpacingNewInstance);
    }

    public void setSpaceAfter(double d) {
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        CTTextSpacing cTTextSpacingNewInstance = CTTextSpacing.Factory.newInstance();
        if (d >= 0.0d) {
            cTTextSpacingNewInstance.addNewSpcPct().setVal((int) (d * 1000.0d));
        } else {
            cTTextSpacingNewInstance.addNewSpcPts().setVal((int) ((-d) * 100.0d));
        }
        pPr.setSpcAft(cTTextSpacingNewInstance);
    }

    public void setSpaceBefore(double d) {
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        CTTextSpacing cTTextSpacingNewInstance = CTTextSpacing.Factory.newInstance();
        if (d >= 0.0d) {
            cTTextSpacingNewInstance.addNewSpcPct().setVal((int) (d * 1000.0d));
        } else {
            cTTextSpacingNewInstance.addNewSpcPts().setVal((int) ((-d) * 100.0d));
        }
        pPr.setSpcBef(cTTextSpacingNewInstance);
    }

    public void setTextAlign(TextAlign textAlign) {
        boolean zIsSetPPr = this._p.isSetPPr();
        CTTextParagraph cTTextParagraph = this._p;
        CTTextParagraphProperties pPr = zIsSetPPr ? cTTextParagraph.getPPr() : cTTextParagraph.addNewPPr();
        if (textAlign != null) {
            pPr.setAlgn(STTextAlignType.Enum.forInt(textAlign.ordinal() + 1));
        } else if (pPr.isSetAlgn()) {
            pPr.unsetAlgn();
        }
    }

    public String toString() {
        return "[" + getClass() + "]" + getText();
    }
}
