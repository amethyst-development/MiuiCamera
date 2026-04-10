package org.apache.poi.hslf.model;

import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.hslf.record.ExEmbed;
import org.apache.poi.hslf.record.ExObjList;
import org.apache.poi.hslf.record.Record;
import org.apache.poi.hslf.usermodel.ObjectData;

/* JADX INFO: loaded from: classes7.dex */
public final class OLEShape extends Picture {
    protected ExEmbed _exEmbed;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public OLEShape(int i10) {
        super(i10);
    }

    public ExEmbed getExEmbed() {
        if (this._exEmbed == null) {
            ExObjList exObjList = getSheet().getSlideShow().getDocumentRecord().getExObjList();
            if (exObjList == null) {
                this.logger.log(5, "ExObjList not found");
                return null;
            }
            int objectID = getObjectID();
            for (Record record : exObjList.getChildRecords()) {
                if (record instanceof ExEmbed) {
                    ExEmbed exEmbed = (ExEmbed) record;
                    if (exEmbed.getExOleObjAtom().getObjID() == objectID) {
                        this._exEmbed = exEmbed;
                    }
                }
            }
        }
        return this._exEmbed;
    }

    public String getFullName() {
        return getExEmbed().getClipboardName();
    }

    public String getInstanceName() {
        return getExEmbed().getMenuName();
    }

    public ObjectData getObjectData() {
        ObjectData[] embeddedObjects = getSheet().getSlideShow().getEmbeddedObjects();
        ExEmbed exEmbed = getExEmbed();
        ObjectData objectData = null;
        if (exEmbed != null) {
            int objStgDataRef = exEmbed.getExOleObjAtom().getObjStgDataRef();
            for (int i10 = 0; i10 < embeddedObjects.length; i10++) {
                if (embeddedObjects[i10].getExOleObjStg().getPersistId() == objStgDataRef) {
                    objectData = embeddedObjects[i10];
                }
            }
        }
        if (objectData == null) {
            this.logger.log(5, "OLE data not found");
        }
        return objectData;
    }

    public int getObjectID() {
        return getEscherProperty((short) 267);
    }

    public String getProgID() {
        return getExEmbed().getProgId();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public OLEShape(int i10, Shape shape) {
        super(i10, shape);
    }

    public OLEShape(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }
}
