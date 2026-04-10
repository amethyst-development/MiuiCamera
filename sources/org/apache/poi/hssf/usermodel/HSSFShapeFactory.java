package org.apache.poi.hssf.usermodel;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.poi.ddf.EscherClientDataRecord;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherRecord;
import org.apache.poi.hssf.record.CommonObjectDataSubRecord;
import org.apache.poi.hssf.record.EmbeddedObjectRefSubRecord;
import org.apache.poi.hssf.record.EscherAggregate;
import org.apache.poi.hssf.record.ObjRecord;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.hssf.record.SubRecord;
import org.apache.poi.hssf.record.TextObjectRecord;
import org.apache.poi.poifs.filesystem.DirectoryNode;

/* JADX INFO: loaded from: classes7.dex */
public class HSSFShapeFactory {
    private static final short OBJECT_TYPE_ARC = 4;
    private static final short OBJECT_TYPE_LINE = 1;
    private static final short OBJECT_TYPE_OVAL = 3;
    private static final short OBJECT_TYPE_PICTURE = 8;
    private static final short OBJECT_TYPE_RECTANGLE = 2;

    public static void createShapeTree(EscherContainerRecord escherContainerRecord, EscherAggregate escherAggregate, HSSFShapeContainer hSSFShapeContainer, DirectoryNode directoryNode) {
        if (escherContainerRecord.getRecordId() == -4093) {
            EscherClientDataRecord escherClientDataRecord = (EscherClientDataRecord) ((EscherContainerRecord) escherContainerRecord.getChild(0)).getChildById(EscherClientDataRecord.RECORD_ID);
            HSSFShapeGroup hSSFShapeGroup = new HSSFShapeGroup(escherContainerRecord, escherClientDataRecord != null ? (ObjRecord) escherAggregate.getShapeToObjMapping().get(escherClientDataRecord) : null);
            List<EscherContainerRecord> childContainers = escherContainerRecord.getChildContainers();
            for (int i10 = 0; i10 < childContainers.size(); i10++) {
                EscherContainerRecord escherContainerRecord2 = childContainers.get(i10);
                if (i10 != 0) {
                    createShapeTree(escherContainerRecord2, escherAggregate, hSSFShapeGroup, directoryNode);
                }
            }
            hSSFShapeContainer.addShape(hSSFShapeGroup);
            return;
        }
        if (escherContainerRecord.getRecordId() == -4092) {
            Map<EscherRecord, Record> shapeToObjMapping = escherAggregate.getShapeToObjMapping();
            TextObjectRecord textObjectRecord = null;
            for (EscherRecord escherRecord : escherContainerRecord.getChildRecords()) {
                short recordId = escherRecord.getRecordId();
                if (recordId == -4083) {
                    textObjectRecord = (TextObjectRecord) shapeToObjMapping.get(escherRecord);
                } else if (recordId == -4079) {
                    objRecord = (ObjRecord) shapeToObjMapping.get(escherRecord);
                }
            }
            if (isEmbeddedObject(objRecord)) {
                hSSFShapeContainer.addShape(new HSSFObjectData(escherContainerRecord, objRecord, directoryNode));
                return;
            }
            short objectType = ((CommonObjectDataSubRecord) objRecord.getSubRecords().get(0)).getObjectType();
            HSSFShape hSSFPolygon = objectType != 1 ? objectType != 2 ? objectType != 6 ? objectType != 8 ? objectType != 20 ? objectType != 25 ? (objectType == 30 && ((EscherOptRecord) escherContainerRecord.getChildById(EscherOptRecord.RECORD_ID)).lookup(325) != null) ? new HSSFPolygon(escherContainerRecord, objRecord, textObjectRecord) : new HSSFSimpleShape(escherContainerRecord, objRecord, textObjectRecord) : new HSSFComment(escherContainerRecord, objRecord, textObjectRecord, escherAggregate.getNoteRecordByObj(objRecord)) : new HSSFCombobox(escherContainerRecord, objRecord) : new HSSFPicture(escherContainerRecord, objRecord) : new HSSFTextbox(escherContainerRecord, objRecord, textObjectRecord) : new HSSFSimpleShape(escherContainerRecord, objRecord, textObjectRecord) : new HSSFSimpleShape(escherContainerRecord, objRecord);
            hSSFShapeContainer.addShape(hSSFPolygon);
        }
    }

    private static boolean isEmbeddedObject(ObjRecord objRecord) {
        Iterator<SubRecord> it = objRecord.getSubRecords().iterator();
        while (it.hasNext()) {
            if (it.next() instanceof EmbeddedObjectRefSubRecord) {
                return true;
            }
        }
        return false;
    }
}
