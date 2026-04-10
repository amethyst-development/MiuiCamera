package org.apache.poi.hslf.model;

import java.util.LinkedList;
import java.util.Vector;
import org.apache.poi.hslf.model.textproperties.TextPropCollection;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.RecordContainer;
import org.apache.poi.hslf.record.StyleTextProp9Atom;
import org.apache.poi.hslf.record.StyleTextPropAtom;
import org.apache.poi.hslf.record.TextBytesAtom;
import org.apache.poi.hslf.record.TextCharsAtom;
import org.apache.poi.hslf.record.TextHeaderAtom;
import org.apache.poi.hslf.record.TextRulerAtom;
import org.apache.poi.hslf.record.TextSpecInfoAtom;
import org.apache.poi.hslf.usermodel.RichTextRun;
import org.apache.poi.hslf.usermodel.SlideShow;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class TextRun {
    protected TextBytesAtom _byteAtom;
    protected TextCharsAtom _charAtom;
    protected TextHeaderAtom _headerAtom;
    protected boolean _isUnicode;
    protected Record[] _records;
    protected RichTextRun[] _rtRuns;
    protected TextRulerAtom _ruler;
    private Sheet _sheet;
    protected StyleTextPropAtom _styleAtom;
    private int shapeId;
    private SlideShow slideShow;
    private int slwtIndex;
    private StyleTextProp9Atom styleTextProp9Atom;
    private StyleTextPropAtom styleTextPropAtom;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TextRun(TextHeaderAtom textHeaderAtom, TextCharsAtom textCharsAtom, StyleTextPropAtom styleTextPropAtom) {
        this(textHeaderAtom, null, textCharsAtom, styleTextPropAtom);
    }

    private void storeText(String str) {
        int i10 = 0;
        if (this._isUnicode) {
            this._charAtom.setText(str);
        } else if (StringUtil.hasMultibyte(str)) {
            TextCharsAtom textCharsAtom = new TextCharsAtom();
            this._charAtom = textCharsAtom;
            textCharsAtom.setText(str);
            Record[] childRecords = this._headerAtom.getParentRecord().getChildRecords();
            int i11 = 0;
            while (true) {
                if (i11 >= childRecords.length) {
                    break;
                }
                if (childRecords[i11].equals(this._byteAtom)) {
                    childRecords[i11] = this._charAtom;
                    break;
                }
                i11++;
            }
            this._byteAtom = null;
            this._isUnicode = true;
        } else {
            byte[] bArr = new byte[str.length()];
            StringUtil.putCompressedUnicode(str, bArr, 0);
            this._byteAtom.setText(bArr);
        }
        if (this._records == null) {
            return;
        }
        while (true) {
            Record[] recordArr = this._records;
            if (i10 >= recordArr.length) {
                return;
            }
            Record record = recordArr[i10];
            if (record instanceof TextSpecInfoAtom) {
                TextSpecInfoAtom textSpecInfoAtom = (TextSpecInfoAtom) record;
                if (str.length() + 1 != textSpecInfoAtom.getCharactersCovered()) {
                    textSpecInfoAtom.reset(str.length() + 1);
                }
            }
            i10++;
        }
    }

    public RichTextRun appendText(String str) {
        ensureStyleAtomPresent();
        int length = getRawText().length();
        storeText(getRawText() + str);
        int paragraphTextLengthCovered = this._styleAtom.getParagraphTextLengthCovered() - length;
        int characterTextLengthCovered = this._styleAtom.getCharacterTextLengthCovered() - length;
        if (paragraphTextLengthCovered > 0) {
            TextPropCollection last = this._styleAtom.getParagraphStyles().getLast();
            last.updateTextSize(last.getCharactersCovered() - paragraphTextLengthCovered);
        }
        if (characterTextLengthCovered > 0) {
            TextPropCollection last2 = this._styleAtom.getCharacterStyles().getLast();
            last2.updateTextSize(last2.getCharactersCovered() - characterTextLengthCovered);
        }
        RichTextRun richTextRun = new RichTextRun(this, length, str.length(), this._styleAtom.addParagraphTextPropCollection(str.length() + paragraphTextLengthCovered), this._styleAtom.addCharacterTextPropCollection(str.length() + characterTextLengthCovered), false, false);
        RichTextRun[] richTextRunArr = this._rtRuns;
        int length2 = richTextRunArr.length;
        RichTextRun[] richTextRunArr2 = new RichTextRun[length2 + 1];
        System.arraycopy(richTextRunArr, 0, richTextRunArr2, 0, richTextRunArr.length);
        richTextRunArr2[length2] = richTextRun;
        this._rtRuns = richTextRunArr2;
        return richTextRun;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c9, code lost:
    
        if (r3 < r4) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void buildRichTextRuns(LinkedList linkedList, LinkedList linkedList2, String str) {
        int i10;
        int i11;
        int i12;
        boolean z4;
        boolean z7;
        int i13;
        if (linkedList.size() == 0 || linkedList2.size() == 0) {
            this._rtRuns = new RichTextRun[]{new RichTextRun(this, 0, str.length())};
            return;
        }
        Vector vector = new Vector();
        int i14 = -1;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = -1;
        int i19 = -1;
        while (i17 <= str.length() && i15 < linkedList.size() && i16 < linkedList2.size()) {
            TextPropCollection textPropCollection = (TextPropCollection) linkedList.get(i15);
            TextPropCollection textPropCollection2 = (TextPropCollection) linkedList2.get(i16);
            int charactersCovered = textPropCollection.getCharactersCovered();
            int charactersCovered2 = textPropCollection2.getCharactersCovered();
            boolean z10 = i18 == i14 && i19 == i14;
            if (i18 == i14) {
                i18 = charactersCovered;
            }
            if (i19 == i14) {
                i19 = charactersCovered2;
            }
            if (charactersCovered == charactersCovered2 && z10) {
                i11 = i16 + 1;
                z4 = false;
                z7 = false;
                i13 = i14;
                i12 = i13;
                i18 = charactersCovered2;
                i10 = i15 + 1;
            } else if (i18 >= charactersCovered) {
                if (i19 < charactersCovered2) {
                    if (i18 == i19) {
                        i10 = i15 + 1;
                        i11 = i16 + 1;
                        i18 = i19;
                        z4 = false;
                        z7 = true;
                        i13 = i14;
                        i12 = i13;
                    } else if (i19 < i18) {
                        i10 = i15;
                        i11 = i16 + 1;
                        i13 = i18 - i19;
                        i18 = i19;
                        z4 = true;
                        z7 = true;
                        i12 = i14;
                    }
                }
                i10 = i15 + 1;
                i11 = i16;
                i12 = i19 - i18;
                z4 = false;
                z7 = true;
                i13 = i14;
            } else if (i18 == i19) {
                i10 = i15 + 1;
                i11 = i16 + 1;
                z7 = false;
                z4 = true;
                i13 = i14;
                i12 = i13;
            } else {
                if (i18 < i19) {
                    i10 = i15 + 1;
                    i11 = i16;
                    i12 = i19 - i18;
                    z4 = true;
                    z7 = true;
                    i13 = i14;
                }
                i10 = i15;
                i11 = i16 + 1;
                i13 = i18 - i19;
                i18 = i19;
                z7 = false;
                z4 = true;
                i12 = i14;
            }
            int i20 = i17 + i18;
            if (i20 > str.length()) {
                i18--;
            }
            vector.add(new RichTextRun(this, i17, i18, textPropCollection, textPropCollection2, z4, z7));
            i15 = i10;
            i16 = i11;
            i18 = i13;
            i19 = i12;
            i17 = i20;
            i14 = -1;
        }
        RichTextRun[] richTextRunArr = new RichTextRun[vector.size()];
        this._rtRuns = richTextRunArr;
        vector.copyInto(richTextRunArr);
    }

    public void changeTextInRichTextRun(RichTextRun richTextRun, String str) {
        int i10 = -1;
        int i11 = 0;
        while (true) {
            RichTextRun[] richTextRunArr = this._rtRuns;
            if (i11 >= richTextRunArr.length) {
                break;
            }
            if (richTextRun.equals(richTextRunArr[i11])) {
                i10 = i11;
            }
            i11++;
        }
        if (i10 == -1) {
            throw new IllegalArgumentException("Supplied RichTextRun wasn't from this TextRun");
        }
        ensureStyleAtomPresent();
        TextPropCollection textPropCollection_getRawParagraphStyle = richTextRun._getRawParagraphStyle();
        TextPropCollection textPropCollection_getRawCharacterStyle = richTextRun._getRawCharacterStyle();
        int length = str.length();
        if (i10 == this._rtRuns.length - 1) {
            length++;
        }
        if (richTextRun._isParagraphStyleShared()) {
            textPropCollection_getRawParagraphStyle.updateTextSize(str.length() + (textPropCollection_getRawParagraphStyle.getCharactersCovered() - richTextRun.getLength()));
        } else {
            textPropCollection_getRawParagraphStyle.updateTextSize(length);
        }
        if (richTextRun._isCharacterStyleShared()) {
            textPropCollection_getRawCharacterStyle.updateTextSize(str.length() + (textPropCollection_getRawCharacterStyle.getCharactersCovered() - richTextRun.getLength()));
        } else {
            textPropCollection_getRawCharacterStyle.updateTextSize(length);
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < this._rtRuns.length; i12++) {
            int length2 = stringBuffer.length();
            if (i12 != i10) {
                stringBuffer.append(this._rtRuns[i12].getRawText());
            } else {
                stringBuffer.append(str);
            }
            if (i12 > i10) {
                this._rtRuns[i12].updateStartPosition(length2);
            }
        }
        storeText(stringBuffer.toString());
    }

    public TextRulerAtom createTextRuler() {
        TextRulerAtom textRuler = getTextRuler();
        this._ruler = textRuler;
        if (textRuler == null) {
            this._ruler = TextRulerAtom.getParagraphInstance();
            this._headerAtom.getParentRecord().appendChildRecord(this._ruler);
        }
        return this._ruler;
    }

    public void ensureStyleAtomPresent() {
        if (this._styleAtom != null) {
            return;
        }
        this._styleAtom = new StyleTextPropAtom(getRawText().length() + 1);
        RecordContainer parentRecord = this._headerAtom.getParentRecord();
        Record record = this._byteAtom;
        if (record == null) {
            record = this._charAtom;
        }
        parentRecord.addChildAfter(this._styleAtom, record);
        RichTextRun[] richTextRunArr = this._rtRuns;
        if (richTextRunArr.length != 1) {
            throw new IllegalStateException("Needed to add StyleTextPropAtom when had many rich text runs");
        }
        richTextRunArr[0].supplyTextProps(this._styleAtom.getParagraphStyles().get(0), this._styleAtom.getCharacterStyles().get(0), false, false);
    }

    public Hyperlink[] getHyperlinks() {
        return Hyperlink.find(this);
    }

    public int getIndex() {
        return this.slwtIndex;
    }

    public String getRawText() {
        return this._isUnicode ? this._charAtom.getText() : this._byteAtom.getText();
    }

    public Record[] getRecords() {
        return this._records;
    }

    public RichTextRun getRichTextRunAt(int i10) {
        int i11 = 0;
        while (true) {
            RichTextRun[] richTextRunArr = this._rtRuns;
            if (i11 >= richTextRunArr.length) {
                return null;
            }
            int startIndex = richTextRunArr[i11].getStartIndex();
            int endIndex = this._rtRuns[i11].getEndIndex();
            if (i10 >= startIndex && i10 < endIndex) {
                return this._rtRuns[i11];
            }
            i11++;
        }
    }

    public RichTextRun[] getRichTextRuns() {
        return this._rtRuns;
    }

    public int getRunType() {
        return this._headerAtom.getTextType();
    }

    public int getShapeId() {
        return this.shapeId;
    }

    public Sheet getSheet() {
        return this._sheet;
    }

    public StyleTextProp9Atom getStyleTextProp9Atom() {
        return this.styleTextProp9Atom;
    }

    public StyleTextPropAtom getStyleTextPropAtom() {
        return this._styleAtom;
    }

    public String getText() {
        String strReplace = getRawText().replace('\r', '\n');
        TextHeaderAtom textHeaderAtom = this._headerAtom;
        int textType = textHeaderAtom == null ? 0 : textHeaderAtom.getTextType();
        return (textType == 0 || textType == 6) ? strReplace.replace((char) 11, '\n') : strReplace.replace((char) 11, ' ');
    }

    public TextRulerAtom getTextRuler() {
        if (this._ruler == null && this._records != null) {
            int i10 = 0;
            while (true) {
                Record[] recordArr = this._records;
                if (i10 >= recordArr.length) {
                    break;
                }
                Record record = recordArr[i10];
                if (record instanceof TextRulerAtom) {
                    this._ruler = (TextRulerAtom) record;
                    break;
                }
                i10++;
            }
        }
        return this._ruler;
    }

    public String normalize(String str) {
        return str.replaceAll("\\r?\\n", "\r");
    }

    public void setIndex(int i10) {
        this.slwtIndex = i10;
    }

    public void setRawText(String str) {
        storeText(str);
        RichTextRun richTextRun = this._rtRuns[0];
        int i10 = 0;
        while (true) {
            RichTextRun[] richTextRunArr = this._rtRuns;
            if (i10 >= richTextRunArr.length) {
                break;
            }
            richTextRunArr[i10] = null;
            i10++;
        }
        RichTextRun[] richTextRunArr2 = {richTextRun};
        this._rtRuns = richTextRunArr2;
        StyleTextPropAtom styleTextPropAtom = this._styleAtom;
        if (styleTextPropAtom == null) {
            richTextRunArr2[0] = new RichTextRun(this, 0, str.length());
            return;
        }
        LinkedList<TextPropCollection> paragraphStyles = styleTextPropAtom.getParagraphStyles();
        while (paragraphStyles.size() > 1) {
            paragraphStyles.removeLast();
        }
        LinkedList<TextPropCollection> characterStyles = this._styleAtom.getCharacterStyles();
        while (characterStyles.size() > 1) {
            characterStyles.removeLast();
        }
        this._rtRuns[0].setText(str);
    }

    public void setRunType(int i10) {
        this._headerAtom.setTextType(i10);
    }

    public void setShapeId(int i10) {
        this.shapeId = i10;
    }

    public void setSheet(Sheet sheet) {
        this._sheet = sheet;
    }

    public void setStyleTextProp9Atom(StyleTextProp9Atom styleTextProp9Atom) {
        this.styleTextProp9Atom = styleTextProp9Atom;
    }

    public void setText(String str) {
        setRawText(normalize(str));
    }

    public void supplySlideShow(SlideShow slideShow) {
        this.slideShow = slideShow;
        if (this._rtRuns == null) {
            return;
        }
        int i10 = 0;
        while (true) {
            RichTextRun[] richTextRunArr = this._rtRuns;
            if (i10 >= richTextRunArr.length) {
                return;
            }
            richTextRunArr[i10].supplySlideShow(this.slideShow);
            i10++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TextRun(TextHeaderAtom textHeaderAtom, TextBytesAtom textBytesAtom, StyleTextPropAtom styleTextPropAtom) {
        this(textHeaderAtom, textBytesAtom, null, styleTextPropAtom);
    }

    private TextRun(TextHeaderAtom textHeaderAtom, TextBytesAtom textBytesAtom, TextCharsAtom textCharsAtom, StyleTextPropAtom styleTextPropAtom) {
        this.slwtIndex = -1;
        this._headerAtom = textHeaderAtom;
        this._styleAtom = styleTextPropAtom;
        if (textBytesAtom != null) {
            this._byteAtom = textBytesAtom;
            this._isUnicode = false;
        } else {
            this._charAtom = textCharsAtom;
            this._isUnicode = true;
        }
        String text = getText();
        LinkedList<TextPropCollection> linkedList = new LinkedList<>();
        LinkedList<TextPropCollection> linkedList2 = new LinkedList<>();
        StyleTextPropAtom styleTextPropAtom2 = this._styleAtom;
        if (styleTextPropAtom2 != null) {
            styleTextPropAtom2.setParentTextSize(text.length());
            linkedList = this._styleAtom.getParagraphStyles();
            linkedList2 = this._styleAtom.getCharacterStyles();
        }
        buildRichTextRuns(linkedList, linkedList2, text);
    }
}
