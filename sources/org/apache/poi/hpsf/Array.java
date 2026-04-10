package org.apache.poi.hpsf;

import V1.A;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
class Array {
    private ArrayHeader _header;
    private TypedPropertyValue[] _values;

    public static class ArrayDimension {
        static final int SIZE = 8;
        private int _indexOffset;
        private long _size;

        public ArrayDimension(byte[] bArr, int i10) {
            this._size = LittleEndian.getUInt(bArr, i10);
            this._indexOffset = LittleEndian.getInt(bArr, i10 + 4);
        }
    }

    public static class ArrayHeader {
        private ArrayDimension[] _dimensions;
        private int _type;

        public ArrayHeader(byte[] bArr, int i10) {
            this._type = LittleEndian.getInt(bArr, i10);
            long uInt = LittleEndian.getUInt(bArr, i10 + 4);
            int i11 = i10 + 8;
            if (1 > uInt || uInt > 31) {
                throw new IllegalPropertySetDataException(A.d(uInt, "Array dimension number ", " is not in [1; 31] range"));
            }
            int i12 = (int) uInt;
            this._dimensions = new ArrayDimension[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                this._dimensions[i13] = new ArrayDimension(bArr, i11);
                i11 += 8;
            }
        }

        public long getNumberOfScalarValues() {
            long j10 = 1;
            for (ArrayDimension arrayDimension : this._dimensions) {
                j10 *= arrayDimension._size;
            }
            return j10;
        }

        public int getSize() {
            return (this._dimensions.length * 8) + 8;
        }

        public int getType() {
            return this._type;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Array() {
    }

    public int read(byte[] bArr, int i10) {
        ArrayHeader arrayHeader = new ArrayHeader(bArr, i10);
        this._header = arrayHeader;
        int size = arrayHeader.getSize() + i10;
        long numberOfScalarValues = this._header.getNumberOfScalarValues();
        if (numberOfScalarValues > 2147483647L) {
            throw new UnsupportedOperationException(A.d(numberOfScalarValues, "Sorry, but POI can't store array of properties with size of ", " in memory"));
        }
        int i11 = (int) numberOfScalarValues;
        this._values = new TypedPropertyValue[i11];
        int i12 = this._header._type;
        int i13 = 0;
        if (i12 == 12) {
            while (i13 < i11) {
                size += new TypedPropertyValue().read(bArr, size);
                i13++;
            }
        } else {
            while (i13 < i11) {
                size += new TypedPropertyValue(i12, (Object) null).readValuePadded(bArr, size);
                i13++;
            }
        }
        return size - i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Array(byte[] bArr, int i10) {
        read(bArr, i10);
    }
}
