package org.apache.poi.hslf.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.LinkedList;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherDgRecord;
import org.apache.poi.ddf.EscherDggRecord;
import org.apache.poi.ddf.EscherSpRecord;
import org.apache.poi.hslf.record.ColorSchemeAtom;
import org.apache.poi.hslf.record.Comment2000;
import org.apache.poi.hslf.record.EscherTextboxWrapper;
import org.apache.poi.hslf.record.HeadersFootersContainer;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.RecordContainer;
import org.apache.poi.hslf.record.RecordTypes;
import org.apache.poi.hslf.record.SlideAtom;
import org.apache.poi.hslf.record.SlideListWithText;
import org.apache.poi.hslf.record.StyleTextProp9Atom;

/* JADX INFO: loaded from: classes7.dex */
public final class Slide extends Sheet {
    private SlideListWithText.SlideAtomsSet _atomSet;
    private Notes _notes;
    private TextRun[] _runs;
    private int _slideNo;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Slide(org.apache.poi.hslf.record.Slide slide, Notes notes, SlideListWithText.SlideAtomsSet slideAtomsSet, int i10, int i11) {
        super(slide, i10);
        this._notes = notes;
        this._atomSet = slideAtomsSet;
        this._slideNo = i11;
        TextRun[] textRunArrFindTextRuns = Sheet.findTextRuns(getPPDrawing());
        LinkedList linkedList = new LinkedList();
        SlideListWithText.SlideAtomsSet slideAtomsSet2 = this._atomSet;
        if (slideAtomsSet2 != null) {
            Sheet.findTextRuns(slideAtomsSet2.getSlideRecords(), linkedList);
        }
        this._runs = new TextRun[linkedList.size() + textRunArrFindTextRuns.length];
        int i12 = 0;
        while (i12 < linkedList.size()) {
            this._runs[i12] = (TextRun) linkedList.get(i12);
            this._runs[i12].setSheet(this);
            i12++;
        }
        for (TextRun textRun : textRunArrFindTextRuns) {
            this._runs[i12] = textRun;
            textRun.setSheet(this);
            this._runs[i12].setIndex(-1);
            i12++;
        }
    }

    public TextBox addTitle() {
        Placeholder placeholder = new Placeholder();
        placeholder.setShapeType(1);
        placeholder.getTextRun().setRunType(0);
        placeholder.setText("Click to edit title");
        placeholder.setAnchor(new Rectangle(54, 48, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_ID, 90));
        addShape(placeholder);
        return placeholder;
    }

    @Override // org.apache.poi.hslf.model.Sheet
    public void draw(Graphics2D graphics2D) {
        MasterSheet masterSheet = getMasterSheet();
        Background background = getBackground();
        if (background != null) {
            background.draw(graphics2D);
        }
        if (getFollowMasterObjects()) {
            Shape[] shapes = masterSheet.getShapes();
            for (int i10 = 0; i10 < shapes.length; i10++) {
                if (!MasterSheet.isPlaceholder(shapes[i10])) {
                    shapes[i10].draw(graphics2D);
                }
            }
        }
        for (Shape shape : getShapes()) {
            shape.draw(graphics2D);
        }
    }

    @Override // org.apache.poi.hslf.model.Sheet
    public Background getBackground() {
        return getFollowMasterBackground() ? getMasterSheet().getBackground() : super.getBackground();
    }

    @Override // org.apache.poi.hslf.model.Sheet
    public ColorSchemeAtom getColorScheme() {
        return getFollowMasterScheme() ? getMasterSheet().getColorScheme() : super.getColorScheme();
    }

    public Comment[] getComments() {
        RecordContainer recordContainer;
        RecordContainer recordContainer2;
        RecordContainer recordContainer3 = (RecordContainer) getSheetContainer().findFirstOfType(RecordTypes.ProgTags.typeID);
        if (recordContainer3 == null || (recordContainer = (RecordContainer) recordContainer3.findFirstOfType(RecordTypes.ProgBinaryTag.typeID)) == null || (recordContainer2 = (RecordContainer) recordContainer.findFirstOfType(RecordTypes.BinaryTagData.typeID)) == null) {
            return new Comment[0];
        }
        int i10 = 0;
        for (int i11 = 0; i11 < recordContainer2.getChildRecords().length; i11++) {
            if (recordContainer2.getChildRecords()[i11] instanceof Comment2000) {
                i10++;
            }
        }
        Comment[] commentArr = new Comment[i10];
        for (int i12 = 0; i12 < recordContainer2.getChildRecords().length; i12++) {
            if (recordContainer2.getChildRecords()[i12] instanceof Comment2000) {
                commentArr[i12] = new Comment((Comment2000) recordContainer2.getChildRecords()[i12]);
            }
        }
        return commentArr;
    }

    public boolean getFollowMasterBackground() {
        return getSlideRecord().getSlideAtom().getFollowMasterBackground();
    }

    public boolean getFollowMasterObjects() {
        return getSlideRecord().getSlideAtom().getFollowMasterObjects();
    }

    public boolean getFollowMasterScheme() {
        return getSlideRecord().getSlideAtom().getFollowMasterScheme();
    }

    public HeadersFooters getHeadersFooters() {
        HeadersFootersContainer headersFootersContainer = null;
        boolean z4 = false;
        boolean z7 = false;
        for (Record record : getSheetContainer().getChildRecords()) {
            if (record instanceof HeadersFootersContainer) {
                headersFootersContainer = (HeadersFootersContainer) record;
            } else if (record.getRecordType() == RecordTypes.RoundTripContentMasterId.typeID) {
                z7 = true;
            }
        }
        if (headersFootersContainer == null && !z7) {
            return getSlideShow().getSlideHeadersFooters();
        }
        if (headersFootersContainer == null) {
            headersFootersContainer = new HeadersFootersContainer((short) 63);
            z4 = true;
        }
        return new HeadersFooters(headersFootersContainer, this, z4, z7);
    }

    @Override // org.apache.poi.hslf.model.Sheet
    public MasterSheet getMasterSheet() {
        SlideMaster slideMaster;
        TitleMaster[] titleMasters;
        SlideMaster[] slidesMasters = getSlideShow().getSlidesMasters();
        int masterID = getSlideRecord().getSlideAtom().getMasterID();
        int i10 = 0;
        while (true) {
            if (i10 >= slidesMasters.length) {
                slideMaster = null;
                break;
            }
            if (masterID == slidesMasters[i10]._getSheetNumber()) {
                slideMaster = slidesMasters[i10];
                break;
            }
            i10++;
        }
        if (slideMaster != null || (titleMasters = getSlideShow().getTitleMasters()) == null) {
            return slideMaster;
        }
        for (int i11 = 0; i11 < titleMasters.length; i11++) {
            if (masterID == titleMasters[i11]._getSheetNumber()) {
                return titleMasters[i11];
            }
        }
        return slideMaster;
    }

    public Notes getNotesSheet() {
        return this._notes;
    }

    public StyleTextProp9Atom[] getNumberedListInfo() {
        return getPPDrawing().getNumberedListInfo();
    }

    public SlideListWithText.SlideAtomsSet getSlideAtomsSet() {
        return this._atomSet;
    }

    public int getSlideNumber() {
        return this._slideNo;
    }

    public org.apache.poi.hslf.record.Slide getSlideRecord() {
        return (org.apache.poi.hslf.record.Slide) getSheetContainer();
    }

    @Override // org.apache.poi.hslf.model.Sheet
    public TextRun[] getTextRuns() {
        return this._runs;
    }

    public EscherTextboxWrapper[] getTextboxWrappers() {
        return getPPDrawing().getTextboxWrappers();
    }

    public String getTitle() {
        TextRun[] textRuns = getTextRuns();
        for (int i10 = 0; i10 < textRuns.length; i10++) {
            int runType = textRuns[i10].getRunType();
            if (runType == 6 || runType == 0) {
                return textRuns[i10].getText();
            }
        }
        return null;
    }

    @Override // org.apache.poi.hslf.model.Sheet
    public void onAddTextShape(TextShape textShape) {
        TextRun textRun = textShape.getTextRun();
        TextRun[] textRunArr = this._runs;
        if (textRunArr == null) {
            this._runs = new TextRun[]{textRun};
            return;
        }
        int length = textRunArr.length;
        TextRun[] textRunArr2 = new TextRun[length + 1];
        System.arraycopy(textRunArr, 0, textRunArr2, 0, textRunArr.length);
        textRunArr2[length] = textRun;
        this._runs = textRunArr2;
    }

    @Override // org.apache.poi.hslf.model.Sheet
    public void onCreate() {
        EscherDggRecord escherDggRecord = getSlideShow().getDocumentRecord().getPPDrawingGroup().getEscherDggRecord();
        EscherContainerRecord escherContainerRecord = (EscherContainerRecord) getSheetContainer().getPPDrawing().getEscherRecords()[0];
        EscherDgRecord escherDgRecord = (EscherDgRecord) Shape.getEscherChild(escherContainerRecord, -4088);
        int maxDrawingGroupId = escherDggRecord.getMaxDrawingGroupId() + 1;
        escherDgRecord.setOptions((short) (maxDrawingGroupId << 4));
        escherDggRecord.setDrawingsSaved(escherDggRecord.getDrawingsSaved() + 1);
        escherDggRecord.setMaxDrawingGroupId(maxDrawingGroupId);
        for (EscherContainerRecord escherContainerRecord2 : escherContainerRecord.getChildContainers()) {
            short recordId = escherContainerRecord2.getRecordId();
            EscherSpRecord escherSpRecord = recordId != -4093 ? recordId != -4092 ? null : (EscherSpRecord) escherContainerRecord2.getChildById(EscherSpRecord.RECORD_ID) : (EscherSpRecord) ((EscherContainerRecord) escherContainerRecord2.getChild(0)).getChildById(EscherSpRecord.RECORD_ID);
            if (escherSpRecord != null) {
                escherSpRecord.setShapeId(allocateShapeId());
            }
        }
        escherDgRecord.setNumShapes(1);
    }

    public void setFollowMasterBackground(boolean z4) {
        getSlideRecord().getSlideAtom().setFollowMasterBackground(z4);
    }

    public void setFollowMasterObjects(boolean z4) {
        getSlideRecord().getSlideAtom().setFollowMasterObjects(z4);
    }

    public void setFollowMasterScheme(boolean z4) {
        getSlideRecord().getSlideAtom().setFollowMasterScheme(z4);
    }

    public void setMasterSheet(MasterSheet masterSheet) {
        getSlideRecord().getSlideAtom().setMasterID(masterSheet._getSheetNumber());
    }

    public void setNotes(Notes notes) {
        this._notes = notes;
        SlideAtom slideAtom = getSlideRecord().getSlideAtom();
        if (notes == null) {
            slideAtom.setNotesID(0);
        } else {
            slideAtom.setNotesID(notes._getSheetNumber());
        }
    }

    public void setSlideNumber(int i10) {
        this._slideNo = i10;
    }

    public Slide(int i10, int i11, int i12) {
        super(new org.apache.poi.hslf.record.Slide(), i10);
        this._slideNo = i12;
        getSheetContainer().setSheetId(i11);
    }
}
