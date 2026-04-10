package org.apache.poi.hpsf;

import K2.j;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.util.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class UnicodeString {
    private static final POILogger logger = POILogFactory.getLogger(UnicodeString.class);
    private byte[] _value;

    public UnicodeString(byte[] bArr, int i10) {
        int i11 = LittleEndian.getInt(bArr, i10);
        if (i11 == 0) {
            this._value = new byte[0];
            return;
        }
        int i12 = i11 * 2;
        byte[] byteArray = LittleEndian.getByteArray(bArr, i10 + 4, i12);
        this._value = byteArray;
        if (byteArray[i12 - 1] != 0 || byteArray[i12 - 2] != 0) {
            throw new IllegalPropertySetDataException(j.g(i10, "UnicodeString started at offset #", " is not NULL-terminated"));
        }
    }

    public int getSize() {
        return this._value.length + 4;
    }

    public byte[] getValue() {
        return this._value;
    }

    public String toJavaString() {
        byte[] bArr = this._value;
        if (bArr.length == 0) {
            return null;
        }
        String fromUnicodeLE = StringUtil.getFromUnicodeLE(bArr, 0, bArr.length >> 1);
        int iIndexOf = fromUnicodeLE.indexOf(0);
        if (iIndexOf == -1) {
            logger.log(5, "String terminator (\\0) for UnicodeString property value not found.Continue without trimming and hope for the best.");
            return fromUnicodeLE;
        }
        if (iIndexOf != fromUnicodeLE.length() - 1) {
            logger.log(5, "String terminator (\\0) for UnicodeString property value occured before the end of string. Trimming and hope for the best.");
        }
        return fromUnicodeLE.substring(0, iIndexOf);
    }
}
