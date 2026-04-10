package org.apache.poi.hmef.attribute;

import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.util.IOUtils;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class TNEFAttribute {
    private final int checksum;
    private final byte[] data;
    private final TNEFProperty property;
    private final int type;

    public TNEFAttribute(int i10, int i11, InputStream inputStream) throws IOException {
        this.type = i11;
        int i12 = LittleEndian.readInt(inputStream);
        this.property = TNEFProperty.getBest(i10, i11);
        byte[] bArr = new byte[i12];
        this.data = bArr;
        IOUtils.readFully(inputStream, bArr);
        this.checksum = LittleEndian.readUShort(inputStream);
    }

    public static TNEFAttribute create(InputStream inputStream) throws IOException {
        int uShort = LittleEndian.readUShort(inputStream);
        int uShort2 = LittleEndian.readUShort(inputStream);
        return (uShort == TNEFProperty.ID_MAPIPROPERTIES.f27272id || uShort == TNEFProperty.ID_ATTACHMENT.f27272id) ? new TNEFMAPIAttribute(uShort, uShort2, inputStream) : (uShort2 == 1 || uShort2 == 2) ? new TNEFStringAttribute(uShort, uShort2, inputStream) : uShort2 == 3 ? new TNEFDateAttribute(uShort, uShort2, inputStream) : new TNEFAttribute(uShort, uShort2, inputStream);
    }

    public byte[] getData() {
        return this.data;
    }

    public TNEFProperty getProperty() {
        return this.property;
    }

    public int getType() {
        return this.type;
    }

    public String toString() {
        return "Attribute " + this.property.toString() + ", type=" + this.type + ", data length=" + this.data.length;
    }
}
