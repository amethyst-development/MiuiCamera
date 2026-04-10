package org.apache.poi.hpsf;

import V1.A;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class Vector {
    private final short _type;
    private TypedPropertyValue[] _values;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Vector(byte[] bArr, int i10, short s9) {
        this._type = s9;
        read(bArr, i10);
    }

    public TypedPropertyValue[] getValues() {
        return this._values;
    }

    public int read(byte[] bArr, int i10) {
        long uInt = LittleEndian.getUInt(bArr, i10);
        int value = i10 + 4;
        if (uInt > 2147483647L) {
            throw new UnsupportedOperationException(A.c(uInt, "Vector is too long -- "));
        }
        int i11 = (int) uInt;
        this._values = new TypedPropertyValue[i11];
        int i12 = 0;
        if (this._type == 12) {
            while (i12 < i11) {
                TypedPropertyValue typedPropertyValue = new TypedPropertyValue();
                value += typedPropertyValue.read(bArr, value);
                this._values[i12] = typedPropertyValue;
                i12++;
            }
        } else {
            while (i12 < i11) {
                TypedPropertyValue typedPropertyValue2 = new TypedPropertyValue(this._type, (Object) null);
                value += typedPropertyValue2.readValue(bArr, value);
                this._values[i12] = typedPropertyValue2;
                i12++;
            }
        }
        return value - i10;
    }

    public Vector(short s9) {
        this._type = s9;
    }
}
