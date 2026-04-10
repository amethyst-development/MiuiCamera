package org.apache.poi.hslf.model;

import A.W;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.io.IOException;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherSimpleProperty;
import org.apache.poi.ddf.EscherSpRecord;
import org.apache.poi.ddf.EscherTextboxRecord;
import org.apache.poi.hslf.exceptions.HSLFException;
import org.apache.poi.hslf.record.EscherTextboxWrapper;
import org.apache.poi.hslf.record.InteractiveInfo;
import org.apache.poi.hslf.record.InteractiveInfoAtom;
import org.apache.poi.hslf.record.OEPlaceholderAtom;
import org.apache.poi.hslf.record.OutlineTextRefAtom;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.RecordTypes;
import org.apache.poi.hslf.record.StyleTextPropAtom;
import org.apache.poi.hslf.record.TextBytesAtom;
import org.apache.poi.hslf.record.TextCharsAtom;
import org.apache.poi.hslf.record.TextHeaderAtom;
import org.apache.poi.hslf.record.TxInteractiveInfoAtom;
import org.apache.poi.hslf.usermodel.RichTextRun;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TextShape extends SimpleShape {
    public static final int AlignCenter = 1;
    public static final int AlignJustify = 3;
    public static final int AlignLeft = 0;
    public static final int AlignRight = 2;
    public static final int AnchorBottom = 2;
    public static final int AnchorBottomBaseline = 7;
    public static final int AnchorBottomCentered = 5;
    public static final int AnchorBottomCenteredBaseline = 9;
    public static final int AnchorMiddle = 1;
    public static final int AnchorMiddleCentered = 4;
    public static final int AnchorTop = 0;
    public static final int AnchorTopBaseline = 6;
    public static final int AnchorTopCentered = 3;
    public static final int AnchorTopCenteredBaseline = 8;
    public static final int WrapByPoints = 1;
    public static final int WrapNone = 2;
    public static final int WrapSquare = 0;
    public static final int WrapThrough = 4;
    public static final int WrapTopBottom = 3;
    protected static final FontRenderContext _frc = new FontRenderContext((AffineTransform) null, true, true);
    protected EscherTextboxWrapper _txtbox;
    protected TextRun _txtrun;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TextShape(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }

    @Override // org.apache.poi.hslf.model.Shape
    public void afterInsert(Sheet sheet) {
        super.afterInsert(sheet);
        EscherTextboxWrapper escherTextboxWrapper = getEscherTextboxWrapper();
        if (escherTextboxWrapper != null) {
            sheet.getPPDrawing().addTextboxWrapper(escherTextboxWrapper);
            try {
                escherTextboxWrapper.writeOut(null);
                if (getAnchor().equals(new Rectangle()) && !"".equals(getText())) {
                    resizeToFitText();
                }
            } catch (IOException e) {
                throw new HSLFException(e);
            }
        }
        TextRun textRun = this._txtrun;
        if (textRun != null) {
            textRun.setShapeId(getShapeId());
            sheet.onAddTextShape(this);
        }
    }

    public TextRun createTextRun() {
        EscherTextboxWrapper escherTextboxWrapper = getEscherTextboxWrapper();
        this._txtbox = escherTextboxWrapper;
        if (escherTextboxWrapper == null) {
            this._txtbox = new EscherTextboxWrapper();
        }
        TextRun textRun = getTextRun();
        this._txtrun = textRun;
        if (textRun == null) {
            TextHeaderAtom textHeaderAtom = new TextHeaderAtom();
            textHeaderAtom.setParentRecord(this._txtbox);
            this._txtbox.appendChildRecord(textHeaderAtom);
            TextCharsAtom textCharsAtom = new TextCharsAtom();
            this._txtbox.appendChildRecord(textCharsAtom);
            StyleTextPropAtom styleTextPropAtom = new StyleTextPropAtom(0);
            this._txtbox.appendChildRecord(styleTextPropAtom);
            TextRun textRun2 = new TextRun(textHeaderAtom, textCharsAtom, styleTextPropAtom);
            this._txtrun = textRun2;
            textRun2._records = new Record[]{textHeaderAtom, textCharsAtom, styleTextPropAtom};
            textRun2.setText("");
            this._escherContainer.addChildRecord(this._txtbox.getEscherRecord());
            setDefaultTextProperties(this._txtrun);
        }
        return this._txtrun;
    }

    @Override // org.apache.poi.hslf.model.SimpleShape, org.apache.poi.hslf.model.Shape
    public void draw(Graphics2D graphics2D) {
        AffineTransform transform = graphics2D.getTransform();
        ShapePainter.paint(this, graphics2D);
        new TextPainter(this).paint(graphics2D);
        graphics2D.setTransform(transform);
    }

    public EscherTextboxWrapper getEscherTextboxWrapper() {
        EscherTextboxRecord escherTextboxRecord;
        if (this._txtbox == null && (escherTextboxRecord = (EscherTextboxRecord) Shape.getEscherChild(this._escherContainer, -4083)) != null) {
            this._txtbox = new EscherTextboxWrapper(escherTextboxRecord);
        }
        return this._txtbox;
    }

    public int getHorizontalAlignment() {
        TextRun textRun = getTextRun();
        if (textRun == null) {
            return -1;
        }
        return textRun.getRichTextRuns()[0].getAlignment();
    }

    public float getMarginBottom() {
        return (((EscherSimpleProperty) Shape.getEscherProperty((EscherOptRecord) Shape.getEscherChild(this._escherContainer, -4085), 132)) == null ? 45720 : r1.getPropertyValue()) / 12700.0f;
    }

    public float getMarginLeft() {
        return (((EscherSimpleProperty) Shape.getEscherProperty((EscherOptRecord) Shape.getEscherChild(this._escherContainer, -4085), 129)) == null ? 91440 : r1.getPropertyValue()) / 12700.0f;
    }

    public float getMarginRight() {
        return (((EscherSimpleProperty) Shape.getEscherProperty((EscherOptRecord) Shape.getEscherChild(this._escherContainer, -4085), 131)) == null ? 91440 : r1.getPropertyValue()) / 12700.0f;
    }

    public float getMarginTop() {
        return (((EscherSimpleProperty) Shape.getEscherProperty((EscherOptRecord) Shape.getEscherChild(this._escherContainer, -4085), 130)) == null ? 45720 : r1.getPropertyValue()) / 12700.0f;
    }

    public OEPlaceholderAtom getPlaceholderAtom() {
        return (OEPlaceholderAtom) getClientDataRecord(RecordTypes.OEPlaceholderAtom.typeID);
    }

    public String getText() {
        TextRun textRun = getTextRun();
        if (textRun == null) {
            return null;
        }
        return textRun.getText();
    }

    public int getTextId() {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) Shape.getEscherProperty((EscherOptRecord) Shape.getEscherChild(this._escherContainer, -4085), 128);
        if (escherSimpleProperty == null) {
            return 0;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public TextRun getTextRun() {
        EscherTextboxWrapper escherTextboxWrapper;
        if (this._txtrun == null) {
            initTextRun();
        }
        if (this._txtrun == null && (escherTextboxWrapper = this._txtbox) != null) {
            TextBytesAtom textBytesAtom = null;
            StyleTextPropAtom styleTextPropAtom = null;
            TextHeaderAtom textHeaderAtom = null;
            for (Record record : escherTextboxWrapper.getChildRecords()) {
                if (record instanceof TextHeaderAtom) {
                    textHeaderAtom = (TextHeaderAtom) record;
                } else if (record instanceof TextBytesAtom) {
                    textBytesAtom = (TextBytesAtom) record;
                } else if (record instanceof StyleTextPropAtom) {
                    styleTextPropAtom = (StyleTextPropAtom) record;
                }
            }
            if (textBytesAtom != null) {
                this._txtrun = new TextRun(textHeaderAtom, textBytesAtom, styleTextPropAtom);
            }
        }
        return this._txtrun;
    }

    public int getVerticalAlignment() {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) Shape.getEscherProperty((EscherOptRecord) Shape.getEscherChild(this._escherContainer, -4085), 135);
        if (escherSimpleProperty != null) {
            return escherSimpleProperty.getPropertyValue();
        }
        int runType = getTextRun().getRunType();
        MasterSheet masterSheet = getSheet().getMasterSheet();
        if (masterSheet == null) {
            return (runType == 0 || runType == 6) ? 1 : 0;
        }
        TextShape placeholderByTextType = masterSheet.getPlaceholderByTextType(runType);
        if (placeholderByTextType != null) {
            return placeholderByTextType.getVerticalAlignment();
        }
        return 0;
    }

    public int getWordWrap() {
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) Shape.getEscherProperty((EscherOptRecord) Shape.getEscherChild(this._escherContainer, -4085), 133);
        if (escherSimpleProperty == null) {
            return 0;
        }
        return escherSimpleProperty.getPropertyValue();
    }

    public void initTextRun() {
        OutlineTextRefAtom outlineTextRefAtom;
        EscherTextboxWrapper escherTextboxWrapper = getEscherTextboxWrapper();
        if (getSheet() == null || escherTextboxWrapper == null) {
            return;
        }
        Record[] childRecords = escherTextboxWrapper.getChildRecords();
        int i10 = 0;
        while (true) {
            if (i10 >= childRecords.length) {
                outlineTextRefAtom = null;
                break;
            }
            Record record = childRecords[i10];
            if (record instanceof OutlineTextRefAtom) {
                outlineTextRefAtom = (OutlineTextRefAtom) record;
                break;
            }
            i10++;
        }
        TextRun[] textRuns = this._sheet.getTextRuns();
        if (outlineTextRefAtom != null) {
            int textIndex = outlineTextRefAtom.getTextIndex();
            int i11 = 0;
            while (true) {
                if (i11 >= textRuns.length) {
                    break;
                }
                if (textRuns[i11].getIndex() == textIndex) {
                    this._txtrun = textRuns[i11];
                    break;
                }
                i11++;
            }
            if (this._txtrun == null) {
                W.k("text run not found for OutlineTextRefAtom.TextIndex=", textIndex, this.logger, 5);
            }
        } else {
            int shapeId = ((EscherSpRecord) this._escherContainer.getChildById(EscherSpRecord.RECORD_ID)).getShapeId();
            if (textRuns != null) {
                int i12 = 0;
                while (true) {
                    if (i12 >= textRuns.length) {
                        break;
                    }
                    if (textRuns[i12].getShapeId() == shapeId) {
                        this._txtrun = textRuns[i12];
                        break;
                    }
                    i12++;
                }
            }
        }
        if (this._txtrun != null) {
            for (int i13 = 0; i13 < childRecords.length; i13++) {
                for (Record record2 : this._txtrun.getRecords()) {
                    if (childRecords[i13].getRecordType() == record2.getRecordType()) {
                        childRecords[i13] = record2;
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r4v12, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r4v13, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    public Rectangle2D resizeToFitText() {
        String text = getText();
        if (text == null || text.length() == 0) {
            return new Rectangle2D.Float();
        }
        RichTextRun richTextRun = getTextRun().getRichTextRuns()[0];
        int fontSize = richTextRun.getFontSize();
        boolean zIsBold = richTextRun.isBold();
        int i10 = zIsBold;
        if (richTextRun.isItalic()) {
            i10 = (zIsBold ? 1 : 0) | 2;
        }
        Font font = new Font(richTextRun.getFontName(), i10, fontSize);
        String[] strArrSplit = text.split("\n");
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        float fMax3 = 0.0f;
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            if (strArrSplit[i11].length() != 0) {
                TextLayout textLayout = new TextLayout(strArrSplit[i11], font, _frc);
                fMax2 = Math.max(fMax2, textLayout.getLeading());
                fMax = Math.max(fMax, textLayout.getAdvance());
                fMax3 = Math.max(fMax3, textLayout.getDescent() + textLayout.getAscent() + fMax3);
            }
        }
        float marginRight = (float) (((double) (getMarginRight() + getMarginLeft())) + font.getMaxCharBounds(_frc).getWidth() + ((double) fMax));
        float marginBottom = getMarginBottom() + getMarginTop() + fMax2 + fMax3;
        Rectangle2D anchor2D = getAnchor2D();
        anchor2D.setRect(anchor2D.getX(), anchor2D.getY(), marginRight, marginBottom);
        setAnchor(anchor2D);
        return anchor2D;
    }

    public void setDefaultTextProperties(TextRun textRun) {
    }

    public void setHorizontalAlignment(int i10) {
        TextRun textRun = getTextRun();
        if (textRun != null) {
            textRun.getRichTextRuns()[0].setAlignment(i10);
        }
    }

    public void setHyperlink(int i10, int i11, int i12) {
        InteractiveInfo interactiveInfo = new InteractiveInfo();
        InteractiveInfoAtom interactiveInfoAtom = interactiveInfo.getInteractiveInfoAtom();
        interactiveInfoAtom.setAction((byte) 4);
        interactiveInfoAtom.setHyperlinkType((byte) 8);
        interactiveInfoAtom.setHyperlinkID(i10);
        this._txtbox.appendChildRecord(interactiveInfo);
        TxInteractiveInfoAtom txInteractiveInfoAtom = new TxInteractiveInfoAtom();
        txInteractiveInfoAtom.setStartIndex(i11);
        txInteractiveInfoAtom.setEndIndex(i12);
        this._txtbox.appendChildRecord(txInteractiveInfoAtom);
    }

    public void setMarginBottom(float f10) {
        setEscherProperty((short) 132, (int) (f10 * 12700.0f));
    }

    public void setMarginLeft(float f10) {
        setEscherProperty((short) 129, (int) (f10 * 12700.0f));
    }

    public void setMarginRight(float f10) {
        setEscherProperty((short) 131, (int) (f10 * 12700.0f));
    }

    public void setMarginTop(float f10) {
        setEscherProperty((short) 130, (int) (f10 * 12700.0f));
    }

    @Override // org.apache.poi.hslf.model.Shape
    public void setSheet(Sheet sheet) {
        this._sheet = sheet;
        TextRun textRun = getTextRun();
        if (textRun != null) {
            textRun.setSheet(this._sheet);
            for (RichTextRun richTextRun : textRun.getRichTextRuns()) {
                richTextRun.supplySlideShow(this._sheet.getSlideShow());
            }
        }
    }

    public void setText(String str) {
        TextRun textRun = getTextRun();
        if (textRun == null) {
            textRun = createTextRun();
        }
        textRun.setText(str);
        setTextId(str.hashCode());
    }

    public void setTextId(int i10) {
        setEscherProperty((short) 128, i10);
    }

    public void setVerticalAlignment(int i10) {
        setEscherProperty((short) 135, i10);
    }

    public void setWordWrap(int i10) {
        setEscherProperty((short) 133, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TextShape(Shape shape) {
        super(null, shape);
        this._escherContainer = createSpContainer(shape instanceof ShapeGroup);
    }

    public TextShape() {
        this(null);
    }
}
