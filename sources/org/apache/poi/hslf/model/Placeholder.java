package org.apache.poi.hslf.model;

import java.io.ByteArrayOutputStream;
import org.apache.poi.ddf.EscherClientDataRecord;
import org.apache.poi.ddf.EscherContainerRecord;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherSpRecord;
import org.apache.poi.hslf.exceptions.HSLFException;
import org.apache.poi.hslf.record.OEPlaceholderAtom;

/* JADX INFO: loaded from: classes7.dex */
public final class Placeholder extends TextBox {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Placeholder(EscherContainerRecord escherContainerRecord, Shape shape) {
        super(escherContainerRecord, shape);
    }

    @Override // org.apache.poi.hslf.model.TextBox, org.apache.poi.hslf.model.SimpleShape, org.apache.poi.hslf.model.Shape
    public EscherContainerRecord createSpContainer(boolean z4) {
        EscherContainerRecord escherContainerRecordCreateSpContainer = super.createSpContainer(z4);
        this._escherContainer = escherContainerRecordCreateSpContainer;
        ((EscherSpRecord) escherContainerRecordCreateSpContainer.getChildById(EscherSpRecord.RECORD_ID)).setFlags(544);
        EscherClientDataRecord escherClientDataRecord = new EscherClientDataRecord();
        escherClientDataRecord.setOptions((short) 15);
        Shape.setEscherProperty((EscherOptRecord) Shape.getEscherChild(this._escherContainer, -4085), (short) 127, 262144);
        OEPlaceholderAtom oEPlaceholderAtom = new OEPlaceholderAtom();
        oEPlaceholderAtom.setPlacementId(-1);
        oEPlaceholderAtom.setPlaceholderId((byte) 14);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            oEPlaceholderAtom.writeOut(byteArrayOutputStream);
            escherClientDataRecord.setRemainingData(byteArrayOutputStream.toByteArray());
            this._escherContainer.addChildBefore(escherClientDataRecord, -4083);
            return this._escherContainer;
        } catch (Exception e) {
            throw new HSLFException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Placeholder(Shape shape) {
        super(shape);
    }

    public Placeholder() {
    }
}
