package org.apache.poi.hslf.model;

import java.util.Iterator;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherPropertyFactory;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.ddf.EscherSimpleProperty;
import org.apache.poi.ddf.EscherSpRecord;
import org.apache.poi.hslf.record.InteractiveInfo;
import org.apache.poi.hslf.record.OEShapeAtom;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.record.RecordTypes;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class ShapeFactory {
    protected static POILogger logger = POILogFactory.getLogger(ShapeFactory.class);

    public static Shape createShape(EscherContainerRecord escherContainerRecord, Shape shape) {
        return escherContainerRecord.getRecordId() == -4093 ? createShapeGroup(escherContainerRecord, shape) : createSimpeShape(escherContainerRecord, shape);
    }

    public static ShapeGroup createShapeGroup(EscherContainerRecord escherContainerRecord, Shape shape) {
        EscherRecord escherChild = Shape.getEscherChild((EscherContainerRecord) escherContainerRecord.getChild(0), -3806);
        if (escherChild == null) {
            return new ShapeGroup(escherContainerRecord, shape);
        }
        try {
            EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) new EscherPropertyFactory().createProperties(escherChild.serialize(), 8, escherChild.getInstance()).get(0);
            return (escherSimpleProperty.getPropertyNumber() == 927 && escherSimpleProperty.getPropertyValue() == 1) ? new Table(escherContainerRecord, shape) : new ShapeGroup(escherContainerRecord, shape);
        } catch (Exception e) {
            logger.log(5, e.getMessage());
            return new ShapeGroup(escherContainerRecord, shape);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Shape createSimpeShape(EscherContainerRecord escherContainerRecord, Shape shape) {
        Shape oLEShape;
        short shapeType = ((EscherSpRecord) escherContainerRecord.getChildById(EscherSpRecord.RECORD_ID)).getShapeType();
        if (shapeType == 0) {
            if (Shape.getEscherProperty((EscherOptRecord) Shape.getEscherChild(escherContainerRecord, -4085), 325) != null) {
                return new Freeform(escherContainerRecord, shape);
            }
            logger.log(5, "Creating AutoShape for a NotPrimitive shape");
            return new AutoShape(escherContainerRecord, shape);
        }
        if (shapeType == 20) {
            return new Line(escherContainerRecord, shape);
        }
        if (shapeType != 75 && shapeType != 201) {
            return shapeType != 202 ? new AutoShape(escherContainerRecord, shape) : new TextBox(escherContainerRecord, shape);
        }
        InteractiveInfo interactiveInfo = (InteractiveInfo) getClientDataRecord(escherContainerRecord, RecordTypes.InteractiveInfo.typeID);
        OEShapeAtom oEShapeAtom = (OEShapeAtom) getClientDataRecord(escherContainerRecord, RecordTypes.OEShapeAtom.typeID);
        if (interactiveInfo == null || interactiveInfo.getInteractiveInfoAtom() == null) {
            oLEShape = oEShapeAtom != null ? new OLEShape(escherContainerRecord, shape) : null;
        } else {
            byte action = interactiveInfo.getInteractiveInfoAtom().getAction();
            if (action == 5) {
                oLEShape = new OLEShape(escherContainerRecord, shape);
            } else if (action == 6) {
                oLEShape = new MovieShape(escherContainerRecord, shape);
            }
        }
        return oLEShape == null ? new Picture(escherContainerRecord, shape) : oLEShape;
    }

    public static Record getClientDataRecord(EscherContainerRecord escherContainerRecord, int i10) {
        Iterator<EscherRecord> childIterator = escherContainerRecord.getChildIterator();
        while (childIterator.hasNext()) {
            EscherRecord next = childIterator.next();
            if (next.getRecordId() == -4079) {
                byte[] bArrSerialize = next.serialize();
                Record[] recordArrFindChildRecords = Record.findChildRecords(bArrSerialize, 8, bArrSerialize.length - 8);
                for (int i11 = 0; i11 < recordArrFindChildRecords.length; i11++) {
                    if (recordArrFindChildRecords[i11].getRecordType() == i10) {
                        return recordArrFindChildRecords[i11];
                    }
                }
            }
        }
        return null;
    }
}
