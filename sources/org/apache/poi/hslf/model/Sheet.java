package org.apache.poi.hslf.model;

import A3.H2;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherDgRecord;
import org.apache.poi.ddf.EscherDggRecord;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.hslf.record.CString;
import org.apache.poi.hslf.record.ColorSchemeAtom;
import org.apache.poi.hslf.record.EscherTextboxWrapper;
import org.apache.poi.hslf.record.OEPlaceholderAtom;
import org.apache.poi.hslf.record.PPDrawing;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.RecordContainer;
import org.apache.poi.hslf.record.RecordTypes;
import org.apache.poi.hslf.record.RoundTripHFPlaceholder12;
import org.apache.poi.hslf.record.SheetContainer;
import org.apache.poi.hslf.record.StyleTextProp9Atom;
import org.apache.poi.hslf.record.StyleTextPropAtom;
import org.apache.poi.hslf.record.TextBytesAtom;
import org.apache.poi.hslf.record.TextCharsAtom;
import org.apache.poi.hslf.record.TextHeaderAtom;
import org.apache.poi.hslf.usermodel.SlideShow;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Sheet {
    private static POILogger logger = POILogFactory.getLogger(Sheet.class);
    private Background _background;
    private SheetContainer _container;
    private int _sheetNo;
    private SlideShow _slideShow;

    public Sheet(SheetContainer sheetContainer, int i10) {
        this._container = sheetContainer;
        this._sheetNo = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static TextRun[] findTextRuns(PPDrawing pPDrawing) {
        ArrayList arrayList = new ArrayList();
        EscherTextboxWrapper[] textboxWrappers = pPDrawing.getTextboxWrappers();
        for (int i10 = 0; i10 < textboxWrappers.length; i10++) {
            int size = arrayList.size();
            RecordContainer.handleParentAwareRecords(textboxWrappers[i10]);
            findTextRuns(textboxWrappers[i10], arrayList);
            if (arrayList.size() != size) {
                ((TextRun) H2.f(1, arrayList)).setShapeId(textboxWrappers[i10].getShapeId());
            }
        }
        return (TextRun[]) arrayList.toArray(new TextRun[arrayList.size()]);
    }

    public int _getSheetNumber() {
        return this._sheetNo;
    }

    public int _getSheetRefId() {
        return this._container.getSheetId();
    }

    public void addShape(Shape shape) {
        ((EscherContainerRecord) Shape.getEscherChild((EscherContainerRecord) getPPDrawing().getEscherRecords()[0], -4093)).addChildRecord(shape.getSpContainer());
        shape.setSheet(this);
        shape.setShapeId(allocateShapeId());
        shape.afterInsert(this);
    }

    public int allocateShapeId() {
        EscherDggRecord escherDggRecord = this._slideShow.getDocumentRecord().getPPDrawingGroup().getEscherDggRecord();
        EscherDgRecord escherDgRecord = this._container.getPPDrawing().getEscherDgRecord();
        escherDggRecord.setNumShapesSaved(escherDggRecord.getNumShapesSaved() + 1);
        for (int i10 = 0; i10 < escherDggRecord.getFileIdClusters().length; i10++) {
            EscherDggRecord.FileIdCluster fileIdCluster = escherDggRecord.getFileIdClusters()[i10];
            if (fileIdCluster.getDrawingGroupId() == escherDgRecord.getDrawingGroupId() && fileIdCluster.getNumShapeIdsUsed() != 1024) {
                int numShapeIdsUsed = ((i10 + 1) * 1024) + fileIdCluster.getNumShapeIdsUsed();
                fileIdCluster.incrementShapeId();
                escherDgRecord.setNumShapes(escherDgRecord.getNumShapes() + 1);
                escherDgRecord.setLastMSOSPID(numShapeIdsUsed);
                if (numShapeIdsUsed >= escherDggRecord.getShapeIdMax()) {
                    escherDggRecord.setShapeIdMax(numShapeIdsUsed + 1);
                }
                return numShapeIdsUsed;
            }
        }
        escherDggRecord.addCluster(escherDgRecord.getDrawingGroupId(), 0, false);
        escherDggRecord.getFileIdClusters()[escherDggRecord.getFileIdClusters().length - 1].incrementShapeId();
        escherDgRecord.setNumShapes(escherDgRecord.getNumShapes() + 1);
        int length = escherDggRecord.getFileIdClusters().length * 1024;
        escherDgRecord.setLastMSOSPID(length);
        if (length >= escherDggRecord.getShapeIdMax()) {
            escherDggRecord.setShapeIdMax(length + 1);
        }
        return length;
    }

    public void draw(Graphics2D graphics2D) {
    }

    public Background getBackground() {
        EscherContainerRecord escherContainerRecord;
        if (this._background == null) {
            Iterator<EscherRecord> childIterator = ((EscherContainerRecord) getPPDrawing().getEscherRecords()[0]).getChildIterator();
            while (true) {
                if (!childIterator.hasNext()) {
                    escherContainerRecord = null;
                    break;
                }
                EscherRecord next = childIterator.next();
                if (next.getRecordId() == -4092) {
                    escherContainerRecord = (EscherContainerRecord) next;
                    break;
                }
            }
            Background background = new Background(escherContainerRecord, null);
            this._background = background;
            background.setSheet(this);
        }
        return this._background;
    }

    public ColorSchemeAtom getColorScheme() {
        return this._container.getColorScheme();
    }

    public abstract MasterSheet getMasterSheet();

    public PPDrawing getPPDrawing() {
        return this._container.getPPDrawing();
    }

    public TextShape getPlaceholder(int i10) {
        int placeholderId;
        for (Shape shape : getShapes()) {
            if (shape instanceof TextShape) {
                TextShape textShape = (TextShape) shape;
                OEPlaceholderAtom placeholderAtom = textShape.getPlaceholderAtom();
                if (placeholderAtom != null) {
                    placeholderId = placeholderAtom.getPlaceholderId();
                } else {
                    RoundTripHFPlaceholder12 roundTripHFPlaceholder12 = (RoundTripHFPlaceholder12) textShape.getClientDataRecord(RecordTypes.RoundTripHFPlaceholder12.typeID);
                    placeholderId = roundTripHFPlaceholder12 != null ? roundTripHFPlaceholder12.getPlaceholderId() : 0;
                }
                if (placeholderId == i10) {
                    return textShape;
                }
            }
        }
        return null;
    }

    public TextShape getPlaceholderByTextType(int i10) {
        TextShape textShape;
        TextRun textRun;
        for (Shape shape : getShapes()) {
            if ((shape instanceof TextShape) && (textRun = (textShape = (TextShape) shape).getTextRun()) != null && textRun.getRunType() == i10) {
                return textShape;
            }
        }
        return null;
    }

    public String getProgrammableTag() {
        RecordContainer recordContainer;
        CString cString;
        RecordContainer recordContainer2 = (RecordContainer) getSheetContainer().findFirstOfType(RecordTypes.ProgTags.typeID);
        if (recordContainer2 == null || (recordContainer = (RecordContainer) recordContainer2.findFirstOfType(RecordTypes.ProgBinaryTag.typeID)) == null || (cString = (CString) recordContainer.findFirstOfType(RecordTypes.CString.typeID)) == null) {
            return null;
        }
        return cString.getText();
    }

    public Shape[] getShapes() {
        EscherContainerRecord escherContainerRecord;
        Iterator<EscherRecord> childIterator = ((EscherContainerRecord) getPPDrawing().getEscherRecords()[0]).getChildIterator();
        while (true) {
            if (!childIterator.hasNext()) {
                escherContainerRecord = null;
                break;
            }
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == -4093) {
                escherContainerRecord = (EscherContainerRecord) next;
                break;
            }
        }
        if (escherContainerRecord == null) {
            throw new IllegalStateException("spgr not found");
        }
        ArrayList arrayList = new ArrayList();
        Iterator<EscherRecord> childIterator2 = escherContainerRecord.getChildIterator();
        if (childIterator2.hasNext()) {
            childIterator2.next();
        }
        while (childIterator2.hasNext()) {
            Shape shapeCreateShape = ShapeFactory.createShape((EscherContainerRecord) childIterator2.next(), null);
            shapeCreateShape.setSheet(this);
            arrayList.add(shapeCreateShape);
        }
        return (Shape[]) arrayList.toArray(new Shape[arrayList.size()]);
    }

    public SheetContainer getSheetContainer() {
        return this._container;
    }

    public SlideShow getSlideShow() {
        return this._slideShow;
    }

    public abstract TextRun[] getTextRuns();

    public void onAddTextShape(TextShape textShape) {
    }

    public void onCreate() {
    }

    public boolean removeShape(Shape shape) {
        EscherContainerRecord escherContainerRecord;
        Iterator<EscherRecord> childIterator = ((EscherContainerRecord) getPPDrawing().getEscherRecords()[0]).getChildIterator();
        while (true) {
            if (!childIterator.hasNext()) {
                escherContainerRecord = null;
                break;
            }
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == -4093) {
                escherContainerRecord = (EscherContainerRecord) next;
                break;
            }
        }
        if (escherContainerRecord == null) {
            return false;
        }
        List<EscherRecord> childRecords = escherContainerRecord.getChildRecords();
        boolean zRemove = childRecords.remove(shape.getSpContainer());
        escherContainerRecord.setChildRecords(childRecords);
        return zRemove;
    }

    public void setSlideShow(SlideShow slideShow) {
        this._slideShow = slideShow;
        TextRun[] textRuns = getTextRuns();
        if (textRuns != null) {
            for (TextRun textRun : textRuns) {
                textRun.supplySlideShow(this._slideShow);
            }
        }
    }

    public static void findTextRuns(Record[] recordArr, List<TextRun> list) {
        findTextRuns(recordArr, list, null);
    }

    public static void findTextRuns(EscherTextboxWrapper escherTextboxWrapper, List<TextRun> list) {
        findTextRuns(escherTextboxWrapper.getChildRecords(), list, escherTextboxWrapper.getStyleTextProp9Atom());
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void findTextRuns(Record[] recordArr, List<TextRun> list, StyleTextProp9Atom styleTextProp9Atom) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < recordArr.length - 1) {
            Record record = recordArr[i10];
            if (record instanceof TextHeaderAtom) {
                TextHeaderAtom textHeaderAtom = (TextHeaderAtom) record;
                TextRun textRun = null;
                if (i10 < recordArr.length - 2) {
                    Record record2 = recordArr[i10 + 2];
                    StyleTextPropAtom styleTextPropAtom = record2 instanceof StyleTextPropAtom ? (StyleTextPropAtom) record2 : null;
                    int i12 = i10 + 1;
                    Record record3 = recordArr[i12];
                    if (record3 instanceof TextCharsAtom) {
                        textRun = new TextRun(textHeaderAtom, (TextCharsAtom) record3, styleTextPropAtom);
                    } else if (record3 instanceof TextBytesAtom) {
                        textRun = new TextRun(textHeaderAtom, (TextBytesAtom) record3, styleTextPropAtom);
                    } else if (record3.getRecordType() == 4001) {
                    } else if (recordArr[i12].getRecordType() != 4010) {
                        logger.log(7, "Found a TextHeaderAtom not followed by a TextBytesAtom or TextCharsAtom: Followed by " + recordArr[i12].getRecordType());
                    }
                    if (textRun != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i13 = i10; i13 < recordArr.length && (i13 <= i10 || !(recordArr[i13] instanceof TextHeaderAtom)); i13++) {
                            arrayList.add(recordArr[i13]);
                        }
                        Record[] recordArr2 = new Record[arrayList.size()];
                        arrayList.toArray(recordArr2);
                        textRun._records = recordArr2;
                        textRun.setIndex(i11);
                        textRun.setStyleTextProp9Atom(styleTextProp9Atom);
                        list.add(textRun);
                        i10 = i12;
                    }
                    i11++;
                }
            }
            i10++;
        }
    }
}
