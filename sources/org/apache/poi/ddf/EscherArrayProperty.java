package org.apache.poi.ddf;

import A.W;
import A.X;
import A3.H2;
import Mf.f;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class EscherArrayProperty extends EscherComplexProperty {
    private static final int FIXED_SIZE = 6;
    private boolean emptyComplexPart;
    private boolean sizeIncludesHeaderSize;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EscherArrayProperty(short s9, byte[] bArr) {
        super(s9, checkComplexData(bArr));
        this.sizeIncludesHeaderSize = true;
        this.emptyComplexPart = false;
        this.emptyComplexPart = bArr.length == 0;
    }

    private static byte[] checkComplexData(byte[] bArr) {
        return (bArr == null || bArr.length == 0) ? new byte[6] : bArr;
    }

    public static int getActualSizeOfElements(short s9) {
        return s9 < 0 ? (short) ((-s9) >> 2) : s9;
    }

    public byte[] getElement(int i10) {
        int actualSizeOfElements = getActualSizeOfElements(getSizeOfElements());
        byte[] bArr = new byte[actualSizeOfElements];
        System.arraycopy(this._complexData, (i10 * actualSizeOfElements) + 6, bArr, 0, actualSizeOfElements);
        return bArr;
    }

    public int getNumberOfElementsInArray() {
        if (this.emptyComplexPart) {
            return 0;
        }
        return LittleEndian.getUShort(this._complexData, 0);
    }

    public int getNumberOfElementsInMemory() {
        return LittleEndian.getUShort(this._complexData, 2);
    }

    public short getSizeOfElements() {
        return LittleEndian.getShort(this._complexData, 4);
    }

    @Override // org.apache.poi.ddf.EscherComplexProperty, org.apache.poi.ddf.EscherProperty
    public int serializeSimplePart(byte[] bArr, int i10) {
        LittleEndian.putShort(bArr, i10, getId());
        int length = this._complexData.length;
        if (!this.sizeIncludesHeaderSize) {
            length -= 6;
        }
        LittleEndian.putInt(bArr, i10 + 2, length);
        return 6;
    }

    public int setArrayData(byte[] bArr, int i10) {
        if (this.emptyComplexPart) {
            this._complexData = new byte[0];
        } else {
            short s9 = LittleEndian.getShort(bArr, i10);
            LittleEndian.getShort(bArr, i10 + 2);
            int actualSizeOfElements = getActualSizeOfElements(LittleEndian.getShort(bArr, i10 + 4)) * s9;
            if (actualSizeOfElements == this._complexData.length) {
                this._complexData = new byte[actualSizeOfElements + 6];
                this.sizeIncludesHeaderSize = false;
            }
            byte[] bArr2 = this._complexData;
            System.arraycopy(bArr, i10, bArr2, 0, bArr2.length);
        }
        return this._complexData.length;
    }

    public void setElement(int i10, byte[] bArr) {
        int actualSizeOfElements = getActualSizeOfElements(getSizeOfElements());
        System.arraycopy(bArr, 0, this._complexData, (i10 * actualSizeOfElements) + 6, actualSizeOfElements);
    }

    public void setNumberOfElementsInArray(int i10) {
        int actualSizeOfElements = (getActualSizeOfElements(getSizeOfElements()) * i10) + 6;
        byte[] bArr = this._complexData;
        if (actualSizeOfElements != bArr.length) {
            byte[] bArr2 = new byte[actualSizeOfElements];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this._complexData = bArr2;
        }
        LittleEndian.putShort(this._complexData, 0, (short) i10);
    }

    public void setNumberOfElementsInMemory(int i10) {
        int actualSizeOfElements = (getActualSizeOfElements(getSizeOfElements()) * i10) + 6;
        byte[] bArr = this._complexData;
        if (actualSizeOfElements != bArr.length) {
            byte[] bArr2 = new byte[actualSizeOfElements];
            System.arraycopy(bArr, 0, bArr2, 0, actualSizeOfElements);
            this._complexData = bArr2;
        }
        LittleEndian.putShort(this._complexData, 2, (short) i10);
    }

    public void setSizeOfElements(int i10) {
        LittleEndian.putShort(this._complexData, 4, (short) i10);
        int actualSizeOfElements = (getActualSizeOfElements(getSizeOfElements()) * getNumberOfElementsInArray()) + 6;
        byte[] bArr = this._complexData;
        if (actualSizeOfElements != bArr.length) {
            byte[] bArr2 = new byte[actualSizeOfElements];
            System.arraycopy(bArr, 0, bArr2, 0, 6);
            this._complexData = bArr2;
        }
    }

    @Override // org.apache.poi.ddf.EscherComplexProperty
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("    {EscherArrayProperty:\n");
        stringBuffer.append("     Num Elements: " + getNumberOfElementsInArray() + '\n');
        stringBuffer.append("     Num Elements In Memory: " + getNumberOfElementsInMemory() + '\n');
        stringBuffer.append("     Size of elements: " + ((int) getSizeOfElements()) + '\n');
        for (int i10 = 0; i10 < getNumberOfElementsInArray(); i10++) {
            StringBuilder sbG = f.g(i10, "     Element ", ": ");
            sbG.append(HexDump.toHex(getElement(i10)));
            sbG.append('\n');
            stringBuffer.append(sbG.toString());
        }
        stringBuffer.append("}\n");
        return "propNum: " + ((int) getPropertyNumber()) + ", propName: " + EscherProperties.getPropertyName(getPropertyNumber()) + ", complex: " + isComplex() + ", blipId: " + isBlipId() + ", data: \n" + stringBuffer.toString();
    }

    @Override // org.apache.poi.ddf.EscherComplexProperty, org.apache.poi.ddf.EscherProperty
    public String toXml(String str) {
        StringBuilder sbI = H2.i(str, "<EscherArrayProperty id=\"0x");
        sbI.append(HexDump.toHex(getId()));
        sbI.append("\" name=\"");
        sbI.append(getName());
        sbI.append("\" blipId=\"");
        sbI.append(isBlipId());
        sbI.append("\">\n");
        for (int i10 = 0; i10 < getNumberOfElementsInArray(); i10++) {
            X.n(sbI, "\t", str, "<Element>");
            sbI.append(HexDump.toHex(getElement(i10)));
            sbI.append("</Element>\n");
        }
        return W.h(sbI, str, "</EscherArrayProperty>\n");
    }

    public EscherArrayProperty(short s9, boolean z4, byte[] bArr) {
        super(s9, z4, checkComplexData(bArr));
        this.sizeIncludesHeaderSize = true;
        this.emptyComplexPart = false;
    }
}
