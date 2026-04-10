package org.apache.poi.hslf.usermodel;

import java.awt.Color;
import org.apache.poi.hslf.model.MasterSheet;
import org.apache.poi.hslf.model.Shape;
import org.apache.poi.hslf.model.Sheet;
import org.apache.poi.hslf.model.TextRun;
import org.apache.poi.hslf.model.textproperties.BitMaskTextProp;
import org.apache.poi.hslf.model.textproperties.CharFlagsTextProp;
import org.apache.poi.hslf.model.textproperties.ParagraphFlagsTextProp;
import org.apache.poi.hslf.model.textproperties.TextProp;
import org.apache.poi.hslf.model.textproperties.TextPropCollection;
import org.apache.poi.hslf.record.ColorSchemeAtom;
import org.apache.poi.ss.util.CellUtil;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class RichTextRun {
    private String _fontname;
    private TextPropCollection characterStyle;
    private int length;
    protected POILogger logger;
    private TextPropCollection paragraphStyle;
    private TextRun parentRun;
    private boolean sharingCharacterStyle;
    private boolean sharingParagraphStyle;
    private SlideShow slideShow;
    private int startPos;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RichTextRun(TextRun textRun, int i10, int i11) {
        this(textRun, i10, i11, null, null, false, false);
    }

    private TextProp fetchOrAddTextProp(TextPropCollection textPropCollection, String str) {
        TextProp textPropFindByName = textPropCollection.findByName(str);
        return textPropFindByName == null ? textPropCollection.addWithName(str) : textPropFindByName;
    }

    private int getCharTextPropVal(String str) {
        TextPropCollection textPropCollection = this.characterStyle;
        TextProp textPropFindByName = textPropCollection != null ? textPropCollection.findByName(str) : null;
        if (textPropFindByName == null) {
            Sheet sheet = this.parentRun.getSheet();
            int runType = this.parentRun.getRunType();
            MasterSheet masterSheet = sheet.getMasterSheet();
            if (masterSheet != null) {
                textPropFindByName = masterSheet.getStyleAttribute(runType, getIndentLevel(), str, true);
            }
        }
        if (textPropFindByName == null) {
            return -1;
        }
        return textPropFindByName.getValue();
    }

    private boolean getFlag(boolean z4, int i10) {
        TextPropCollection textPropCollection;
        String str;
        if (z4) {
            textPropCollection = this.characterStyle;
            str = CharFlagsTextProp.NAME;
        } else {
            textPropCollection = this.paragraphStyle;
            str = ParagraphFlagsTextProp.NAME;
        }
        BitMaskTextProp bitMaskTextProp = textPropCollection != null ? (BitMaskTextProp) textPropCollection.findByName(str) : null;
        if (bitMaskTextProp == null) {
            Sheet sheet = this.parentRun.getSheet();
            if (sheet != null) {
                int runType = this.parentRun.getRunType();
                MasterSheet masterSheet = sheet.getMasterSheet();
                if (masterSheet != null) {
                    bitMaskTextProp = (BitMaskTextProp) masterSheet.getStyleAttribute(runType, getIndentLevel(), str, z4);
                }
            } else {
                this.logger.log(5, "MasterSheet is not available");
            }
        }
        if (bitMaskTextProp == null) {
            return false;
        }
        return bitMaskTextProp.getSubValue(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int getParaTextPropVal(String str) {
        TextProp styleAttribute;
        boolean z4;
        MasterSheet masterSheet;
        TextPropCollection textPropCollection = this.paragraphStyle;
        if (textPropCollection != null) {
            styleAttribute = textPropCollection.findByName(str);
            BitMaskTextProp bitMaskTextProp = (BitMaskTextProp) this.paragraphStyle.findByName(ParagraphFlagsTextProp.NAME);
            if (bitMaskTextProp != null && bitMaskTextProp.getValue() == 0) {
                z4 = true;
            }
            if (styleAttribute == null && !z4) {
                Sheet sheet = this.parentRun.getSheet();
                int runType = this.parentRun.getRunType();
                masterSheet = sheet.getMasterSheet();
                if (masterSheet != null) {
                    styleAttribute = masterSheet.getStyleAttribute(runType, getIndentLevel(), str, false);
                }
            }
            if (styleAttribute != null) {
                return -1;
            }
            return styleAttribute.getValue();
        }
        styleAttribute = null;
        z4 = false;
        if (styleAttribute == null) {
            Sheet sheet2 = this.parentRun.getSheet();
            int runType2 = this.parentRun.getRunType();
            masterSheet = sheet2.getMasterSheet();
            if (masterSheet != null) {
            }
        }
        if (styleAttribute != null) {
        }
    }

    private boolean isCharFlagsTextPropVal(int i10) {
        return getFlag(true, i10);
    }

    private void setCharFlagsTextPropVal(int i10, boolean z4) {
        if (getFlag(true, i10) != z4) {
            setFlag(true, i10, z4);
        }
    }

    public TextPropCollection _getRawCharacterStyle() {
        return this.characterStyle;
    }

    public TextPropCollection _getRawParagraphStyle() {
        return this.paragraphStyle;
    }

    public boolean _isCharacterStyleShared() {
        return this.sharingCharacterStyle;
    }

    public boolean _isParagraphStyleShared() {
        return this.sharingParagraphStyle;
    }

    public int getAlignment() {
        return getParaTextPropVal(CellUtil.ALIGNMENT);
    }

    public char getBulletChar() {
        return (char) getParaTextPropVal("bullet.char");
    }

    public Color getBulletColor() {
        int paraTextPropVal = getParaTextPropVal("bullet.color");
        if (paraTextPropVal == -1) {
            return getFontColor();
        }
        int i10 = paraTextPropVal >> 24;
        if (paraTextPropVal % 16777216 == 0) {
            ColorSchemeAtom colorScheme = this.parentRun.getSheet().getColorScheme();
            if (i10 >= 0 && i10 <= 7) {
                paraTextPropVal = colorScheme.getColor(i10);
            }
        }
        Color color = new Color(paraTextPropVal, true);
        return new Color(color.getBlue(), color.getGreen(), color.getRed());
    }

    public int getBulletFont() {
        return getParaTextPropVal("bullet.font");
    }

    public int getBulletOffset() {
        return (getParaTextPropVal("bullet.offset") * 72) / Shape.MASTER_DPI;
    }

    public int getBulletSize() {
        return getParaTextPropVal("bullet.size");
    }

    public int getEndIndex() {
        return this.startPos + this.length;
    }

    public Color getFontColor() {
        int charTextPropVal = getCharTextPropVal("font.color");
        int i10 = charTextPropVal >> 24;
        if (charTextPropVal % 16777216 == 0) {
            ColorSchemeAtom colorScheme = this.parentRun.getSheet().getColorScheme();
            if (i10 >= 0 && i10 <= 7) {
                charTextPropVal = colorScheme.getColor(i10);
            }
        }
        Color color = new Color(charTextPropVal, true);
        return new Color(color.getBlue(), color.getGreen(), color.getRed());
    }

    public int getFontIndex() {
        return getCharTextPropVal("font.index");
    }

    public String getFontName() {
        if (this.slideShow == null) {
            return this._fontname;
        }
        int charTextPropVal = getCharTextPropVal("font.index");
        if (charTextPropVal == -1) {
            return null;
        }
        return this.slideShow.getFontCollection().getFontWithId(charTextPropVal);
    }

    public int getFontSize() {
        return getCharTextPropVal("font.size");
    }

    public int getIndentLevel() {
        TextPropCollection textPropCollection = this.paragraphStyle;
        if (textPropCollection == null) {
            return 0;
        }
        return textPropCollection.getReservedField();
    }

    public int getLength() {
        return this.length;
    }

    public int getLineSpacing() {
        int paraTextPropVal = getParaTextPropVal("linespacing");
        if (paraTextPropVal == -1) {
            return 0;
        }
        return paraTextPropVal;
    }

    public String getRawText() {
        String rawText = this.parentRun.getRawText();
        int i10 = this.startPos;
        return rawText.substring(i10, this.length + i10);
    }

    public int getSpaceAfter() {
        int paraTextPropVal = getParaTextPropVal("spaceafter");
        if (paraTextPropVal == -1) {
            return 0;
        }
        return paraTextPropVal;
    }

    public int getSpaceBefore() {
        int paraTextPropVal = getParaTextPropVal("spacebefore");
        if (paraTextPropVal == -1) {
            return 0;
        }
        return paraTextPropVal;
    }

    public int getStartIndex() {
        return this.startPos;
    }

    public int getSuperscript() {
        int charTextPropVal = getCharTextPropVal("superscript");
        if (charTextPropVal == -1) {
            return 0;
        }
        return charTextPropVal;
    }

    public String getText() {
        String text = this.parentRun.getText();
        int i10 = this.startPos;
        return text.substring(i10, this.length + i10);
    }

    public int getTextOffset() {
        return (getParaTextPropVal("text.offset") * 72) / Shape.MASTER_DPI;
    }

    public boolean isBold() {
        return isCharFlagsTextPropVal(0);
    }

    public boolean isBullet() {
        return getFlag(false, 0);
    }

    public boolean isBulletHard() {
        return getFlag(false, 0);
    }

    public boolean isEmbossed() {
        return isCharFlagsTextPropVal(9);
    }

    public boolean isItalic() {
        return isCharFlagsTextPropVal(1);
    }

    public boolean isShadowed() {
        return isCharFlagsTextPropVal(4);
    }

    public boolean isStrikethrough() {
        return isCharFlagsTextPropVal(8);
    }

    public boolean isUnderlined() {
        return isCharFlagsTextPropVal(2);
    }

    public void setAlignment(int i10) {
        setParaTextPropVal(CellUtil.ALIGNMENT, i10);
    }

    public void setBold(boolean z4) {
        setCharFlagsTextPropVal(0, z4);
    }

    public void setBullet(boolean z4) {
        setFlag(false, 0, z4);
    }

    public void setBulletChar(char c6) {
        setParaTextPropVal("bullet.char", c6);
    }

    public void setBulletColor(Color color) {
        setParaTextPropVal("bullet.color", new Color(color.getBlue(), color.getGreen(), color.getRed(), 254).getRGB());
    }

    public void setBulletFont(int i10) {
        setParaTextPropVal("bullet.font", i10);
        setFlag(false, 1, true);
    }

    public void setBulletOffset(int i10) {
        setParaTextPropVal("bullet.offset", (i10 * Shape.MASTER_DPI) / 72);
    }

    public void setBulletSize(int i10) {
        setParaTextPropVal("bullet.size", i10);
    }

    public void setCharTextPropVal(String str, int i10) {
        if (this.characterStyle == null) {
            this.parentRun.ensureStyleAtomPresent();
        }
        fetchOrAddTextProp(this.characterStyle, str).setValue(i10);
    }

    public void setEmbossed(boolean z4) {
        setCharFlagsTextPropVal(9, z4);
    }

    public void setFlag(boolean z4, int i10, boolean z7) {
        TextPropCollection textPropCollection;
        String str;
        if (z4) {
            textPropCollection = this.characterStyle;
            str = CharFlagsTextProp.NAME;
        } else {
            textPropCollection = this.paragraphStyle;
            str = ParagraphFlagsTextProp.NAME;
        }
        if (textPropCollection == null) {
            this.parentRun.ensureStyleAtomPresent();
            textPropCollection = z4 ? this.characterStyle : this.paragraphStyle;
        }
        ((BitMaskTextProp) fetchOrAddTextProp(textPropCollection, str)).setSubValue(z7, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setFontColor(int i10) {
        setCharTextPropVal("font.color", i10);
    }

    public void setFontIndex(int i10) {
        setCharTextPropVal("font.index", i10);
    }

    public void setFontName(String str) {
        SlideShow slideShow = this.slideShow;
        if (slideShow == null) {
            this._fontname = str;
        } else {
            setCharTextPropVal("font.index", slideShow.getFontCollection().addFont(str));
        }
    }

    public void setFontSize(int i10) {
        setCharTextPropVal("font.size", i10);
    }

    public void setIndentLevel(int i10) {
        TextPropCollection textPropCollection = this.paragraphStyle;
        if (textPropCollection != null) {
            textPropCollection.setReservedField((short) i10);
        }
    }

    public void setItalic(boolean z4) {
        setCharFlagsTextPropVal(1, z4);
    }

    public void setLineSpacing(int i10) {
        setParaTextPropVal("linespacing", i10);
    }

    public void setParaTextPropVal(String str, int i10) {
        if (this.paragraphStyle == null) {
            this.parentRun.ensureStyleAtomPresent();
        }
        fetchOrAddTextProp(this.paragraphStyle, str).setValue(i10);
    }

    public void setRawText(String str) {
        this.length = str.length();
        this.parentRun.changeTextInRichTextRun(this, str);
    }

    public void setShadowed(boolean z4) {
        setCharFlagsTextPropVal(4, z4);
    }

    public void setSpaceAfter(int i10) {
        setParaTextPropVal("spaceafter", i10);
    }

    public void setSpaceBefore(int i10) {
        setParaTextPropVal("spacebefore", i10);
    }

    public void setStrikethrough(boolean z4) {
        setCharFlagsTextPropVal(8, z4);
    }

    public void setSuperscript(int i10) {
        setCharTextPropVal("superscript", i10);
    }

    public void setText(String str) {
        setRawText(this.parentRun.normalize(str));
    }

    public void setTextOffset(int i10) {
        setParaTextPropVal("text.offset", (i10 * Shape.MASTER_DPI) / 72);
    }

    public void setUnderlined(boolean z4) {
        setCharFlagsTextPropVal(2, z4);
    }

    public void supplySlideShow(SlideShow slideShow) {
        this.slideShow = slideShow;
        String str = this._fontname;
        if (str != null) {
            setFontName(str);
            this._fontname = null;
        }
    }

    public void supplyTextProps(TextPropCollection textPropCollection, TextPropCollection textPropCollection2, boolean z4, boolean z7) {
        if (this.paragraphStyle != null || this.characterStyle != null) {
            throw new IllegalStateException("Can't call supplyTextProps if run already has some");
        }
        this.paragraphStyle = textPropCollection;
        this.characterStyle = textPropCollection2;
        this.sharingParagraphStyle = z4;
        this.sharingCharacterStyle = z7;
    }

    public void updateStartPosition(int i10) {
        this.startPos = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public RichTextRun(TextRun textRun, int i10, int i11, TextPropCollection textPropCollection, TextPropCollection textPropCollection2, boolean z4, boolean z7) {
        this.logger = POILogFactory.getLogger(RichTextRun.class);
        this.parentRun = textRun;
        this.startPos = i10;
        this.length = i11;
        this.paragraphStyle = textPropCollection;
        this.characterStyle = textPropCollection2;
        this.sharingParagraphStyle = z4;
        this.sharingCharacterStyle = z7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setFontColor(Color color) {
        setFontColor(new Color(color.getBlue(), color.getGreen(), color.getRed(), 254).getRGB());
    }
}
