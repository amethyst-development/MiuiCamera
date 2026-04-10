package org.apache.poi.ddf;

import A3.H2;
import com.google.common.primitives.Shorts;

/* JADX INFO: loaded from: classes7.dex */
public abstract class EscherProperty {
    private short _id;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EscherProperty(short s9) {
        this._id = s9;
    }

    public short getId() {
        return this._id;
    }

    public String getName() {
        return EscherProperties.getPropertyName(getPropertyNumber());
    }

    public short getPropertyNumber() {
        return (short) (this._id & 16383);
    }

    public int getPropertySize() {
        return 6;
    }

    public boolean isBlipId() {
        return (this._id & Shorts.MAX_POWER_OF_TWO) != 0;
    }

    public boolean isComplex() {
        return (this._id & Short.MIN_VALUE) != 0;
    }

    public abstract int serializeComplexPart(byte[] bArr, int i10);

    public abstract int serializeSimplePart(byte[] bArr, int i10);

    public String toXml(String str) {
        StringBuilder sbI = H2.i(str, "<");
        sbI.append(getClass().getSimpleName());
        sbI.append(" id=\"");
        sbI.append((int) getId());
        sbI.append("\" name=\"");
        sbI.append(getName());
        sbI.append("\" blipId=\"");
        sbI.append(isBlipId());
        sbI.append("\"/>\n");
        return sbI.toString();
    }

    public EscherProperty(short s9, boolean z4, boolean z7) {
        this._id = (short) (s9 + (z4 ? Short.MIN_VALUE : (short) 0) + (z7 ? 16384 : 0));
    }
}
