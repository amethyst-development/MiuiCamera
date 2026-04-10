package org.apache.poi.hwpf.usermodel;

import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.apache.poi.ddf.DefaultEscherRecordFactory;
import org.apache.poi.ddf.EscherBSERecord;
import org.apache.poi.ddf.EscherBlipRecord;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherRecordFactory;
import org.apache.poi.ddf.EscherSimpleProperty;
import org.apache.poi.ddf.EscherSpRecord;
import org.apache.poi.ddf.EscherTertiaryOptRecord;
import org.apache.poi.hwpf.model.EscherRecordHolder;
import org.apache.poi.hwpf.model.FSPA;
import org.apache.poi.hwpf.model.FSPATable;
import org.apache.poi.hwpf.usermodel.OfficeDrawing;

/* JADX INFO: loaded from: classes7.dex */
public class OfficeDrawingsImpl implements OfficeDrawings {
    private final EscherRecordHolder _escherRecordHolder;
    private final FSPATable _fspaTable;
    private final byte[] _mainStream;

    public OfficeDrawingsImpl(FSPATable fSPATable, EscherRecordHolder escherRecordHolder, byte[] bArr) {
        this._fspaTable = fSPATable;
        this._escherRecordHolder = escherRecordHolder;
        this._mainStream = bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EscherBlipRecord getBitmapRecord(int i10) {
        List<? extends EscherContainerRecord> bStoreContainers = this._escherRecordHolder.getBStoreContainers();
        if (bStoreContainers != null && bStoreContainers.size() == 1) {
            List<EscherRecord> childRecords = bStoreContainers.get(0).getChildRecords();
            if (childRecords.size() < i10) {
                return null;
            }
            EscherRecord escherRecord = childRecords.get(i10 - 1);
            if (escherRecord instanceof EscherBlipRecord) {
                return (EscherBlipRecord) escherRecord;
            }
            if (escherRecord instanceof EscherBSERecord) {
                EscherBSERecord escherBSERecord = (EscherBSERecord) escherRecord;
                EscherBlipRecord blipRecord = escherBSERecord.getBlipRecord();
                if (blipRecord != null) {
                    return blipRecord;
                }
                if (escherBSERecord.getOffset() > 0) {
                    EscherRecordFactory defaultEscherRecordFactory = new DefaultEscherRecordFactory();
                    EscherRecord escherRecordCreateRecord = defaultEscherRecordFactory.createRecord(this._mainStream, escherBSERecord.getOffset());
                    if (escherRecordCreateRecord instanceof EscherBlipRecord) {
                        escherRecordCreateRecord.fillFields(this._mainStream, escherBSERecord.getOffset(), defaultEscherRecordFactory);
                        return (EscherBlipRecord) escherRecordCreateRecord;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EscherContainerRecord getEscherShapeRecordContainer(int i10) {
        for (EscherContainerRecord escherContainerRecord : this._escherRecordHolder.getSpContainers()) {
            EscherSpRecord escherSpRecord = (EscherSpRecord) escherContainerRecord.getChildById(EscherSpRecord.RECORD_ID);
            if (escherSpRecord != null && escherSpRecord.getShapeId() == i10) {
                return escherContainerRecord;
            }
        }
        return null;
    }

    private OfficeDrawing getOfficeDrawing(final FSPA fspa) {
        return new OfficeDrawing() { // from class: org.apache.poi.hwpf.usermodel.OfficeDrawingsImpl.1
            private int getTertiaryPropertyValue(int i10, int i11) {
                EscherTertiaryOptRecord escherTertiaryOptRecord;
                EscherSimpleProperty escherSimpleProperty;
                EscherContainerRecord escherShapeRecordContainer = OfficeDrawingsImpl.this.getEscherShapeRecordContainer(getShapeId());
                return (escherShapeRecordContainer == null || (escherTertiaryOptRecord = (EscherTertiaryOptRecord) escherShapeRecordContainer.getChildById(EscherTertiaryOptRecord.RECORD_ID)) == null || (escherSimpleProperty = (EscherSimpleProperty) escherTertiaryOptRecord.lookup(i10)) == null) ? i11 : escherSimpleProperty.getPropertyValue();
            }

            @Override // org.apache.poi.hwpf.usermodel.OfficeDrawing
            public OfficeDrawing.HorizontalPositioning getHorizontalPositioning() {
                int tertiaryPropertyValue = getTertiaryPropertyValue(911, -1);
                return tertiaryPropertyValue != 0 ? tertiaryPropertyValue != 1 ? tertiaryPropertyValue != 2 ? tertiaryPropertyValue != 3 ? tertiaryPropertyValue != 4 ? tertiaryPropertyValue != 5 ? OfficeDrawing.HorizontalPositioning.ABSOLUTE : OfficeDrawing.HorizontalPositioning.OUTSIDE : OfficeDrawing.HorizontalPositioning.INSIDE : OfficeDrawing.HorizontalPositioning.RIGHT : OfficeDrawing.HorizontalPositioning.CENTER : OfficeDrawing.HorizontalPositioning.LEFT : OfficeDrawing.HorizontalPositioning.ABSOLUTE;
            }

            @Override // org.apache.poi.hwpf.usermodel.OfficeDrawing
            public OfficeDrawing.HorizontalRelativeElement getHorizontalRelative() {
                int tertiaryPropertyValue = getTertiaryPropertyValue(912, -1);
                if (tertiaryPropertyValue == 1) {
                    return OfficeDrawing.HorizontalRelativeElement.MARGIN;
                }
                if (tertiaryPropertyValue == 2) {
                    return OfficeDrawing.HorizontalRelativeElement.PAGE;
                }
                if (tertiaryPropertyValue != 3 && tertiaryPropertyValue == 4) {
                    return OfficeDrawing.HorizontalRelativeElement.CHAR;
                }
                return OfficeDrawing.HorizontalRelativeElement.TEXT;
            }

            @Override // org.apache.poi.hwpf.usermodel.OfficeDrawing
            public EscherContainerRecord getOfficeArtSpContainer() {
                return OfficeDrawingsImpl.this.getEscherShapeRecordContainer(getShapeId());
            }

            @Override // org.apache.poi.hwpf.usermodel.OfficeDrawing
            public byte[] getPictureData() {
                EscherOptRecord escherOptRecord;
                EscherSimpleProperty escherSimpleProperty;
                EscherContainerRecord escherShapeRecordContainer = OfficeDrawingsImpl.this.getEscherShapeRecordContainer(getShapeId());
                if (escherShapeRecordContainer == null || (escherOptRecord = (EscherOptRecord) escherShapeRecordContainer.getChildById(EscherOptRecord.RECORD_ID)) == null || (escherSimpleProperty = (EscherSimpleProperty) escherOptRecord.lookup(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_B5G5R5T)) == null) {
                    return null;
                }
                EscherBlipRecord bitmapRecord = OfficeDrawingsImpl.this.getBitmapRecord(escherSimpleProperty.getPropertyValue());
                if (bitmapRecord == null) {
                    return null;
                }
                return bitmapRecord.getPicturedata();
            }

            @Override // org.apache.poi.hwpf.usermodel.OfficeDrawing
            public int getRectangleBottom() {
                return fspa.getYaBottom();
            }

            @Override // org.apache.poi.hwpf.usermodel.OfficeDrawing
            public int getRectangleLeft() {
                return fspa.getXaLeft();
            }

            @Override // org.apache.poi.hwpf.usermodel.OfficeDrawing
            public int getRectangleRight() {
                return fspa.getXaRight();
            }

            @Override // org.apache.poi.hwpf.usermodel.OfficeDrawing
            public int getRectangleTop() {
                return fspa.getYaTop();
            }

            @Override // org.apache.poi.hwpf.usermodel.OfficeDrawing
            public int getShapeId() {
                return fspa.getSpid();
            }

            @Override // org.apache.poi.hwpf.usermodel.OfficeDrawing
            public OfficeDrawing.VerticalPositioning getVerticalPositioning() {
                int tertiaryPropertyValue = getTertiaryPropertyValue(913, -1);
                return tertiaryPropertyValue != 0 ? tertiaryPropertyValue != 1 ? tertiaryPropertyValue != 2 ? tertiaryPropertyValue != 3 ? tertiaryPropertyValue != 4 ? tertiaryPropertyValue != 5 ? OfficeDrawing.VerticalPositioning.ABSOLUTE : OfficeDrawing.VerticalPositioning.OUTSIDE : OfficeDrawing.VerticalPositioning.INSIDE : OfficeDrawing.VerticalPositioning.BOTTOM : OfficeDrawing.VerticalPositioning.CENTER : OfficeDrawing.VerticalPositioning.TOP : OfficeDrawing.VerticalPositioning.ABSOLUTE;
            }

            @Override // org.apache.poi.hwpf.usermodel.OfficeDrawing
            public OfficeDrawing.VerticalRelativeElement getVerticalRelativeElement() {
                int tertiaryPropertyValue = getTertiaryPropertyValue(913, -1);
                if (tertiaryPropertyValue == 1) {
                    return OfficeDrawing.VerticalRelativeElement.MARGIN;
                }
                if (tertiaryPropertyValue == 2) {
                    return OfficeDrawing.VerticalRelativeElement.PAGE;
                }
                if (tertiaryPropertyValue != 3 && tertiaryPropertyValue == 4) {
                    return OfficeDrawing.VerticalRelativeElement.LINE;
                }
                return OfficeDrawing.VerticalRelativeElement.TEXT;
            }

            public String toString() {
                return "OfficeDrawingImpl: " + fspa.toString();
            }
        };
    }

    @Override // org.apache.poi.hwpf.usermodel.OfficeDrawings
    public OfficeDrawing getOfficeDrawingAt(int i10) {
        FSPA fspaFromCp = this._fspaTable.getFspaFromCp(i10);
        if (fspaFromCp == null) {
            return null;
        }
        return getOfficeDrawing(fspaFromCp);
    }

    @Override // org.apache.poi.hwpf.usermodel.OfficeDrawings
    public Collection<OfficeDrawing> getOfficeDrawings() {
        ArrayList arrayList = new ArrayList();
        for (FSPA fspa : this._fspaTable.getShapes()) {
            arrayList.add(getOfficeDrawing(fspa));
        }
        return Collections.unmodifiableList(arrayList);
    }
}
