package org.apache.poi.hpsf;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class MutableProperty extends Property {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MutableProperty() {
    }

    public void setID(long j10) {
        this.f27274id = j10;
    }

    public void setType(long j10) {
        this.type = j10;
    }

    public void setValue(Object obj) {
        this.value = obj;
    }

    public int write(OutputStream outputStream, int i10) throws IOException, WritingNotSupportedException {
        long type = getType();
        if (i10 == 1200 && type == 30) {
            type = 31;
        }
        return VariantSupport.write(outputStream, type, getValue(), i10) + TypeWriter.writeUIntToStream(outputStream, type);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public MutableProperty(Property property) {
        setID(property.getID());
        setType(property.getType());
        setValue(property.getValue());
    }
}
