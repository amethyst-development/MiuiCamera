package org.apache.poi.ddf;

import A3.H2;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class EscherSimpleProperty extends EscherProperty {
    protected int propertyValue;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EscherSimpleProperty(short s9, int i10) {
        super(s9);
        this.propertyValue = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EscherSimpleProperty)) {
            return false;
        }
        EscherSimpleProperty escherSimpleProperty = (EscherSimpleProperty) obj;
        return this.propertyValue == escherSimpleProperty.propertyValue && getId() == escherSimpleProperty.getId();
    }

    public int getPropertyValue() {
        return this.propertyValue;
    }

    public int hashCode() {
        return this.propertyValue;
    }

    @Override // org.apache.poi.ddf.EscherProperty
    public int serializeComplexPart(byte[] bArr, int i10) {
        return 0;
    }

    @Override // org.apache.poi.ddf.EscherProperty
    public int serializeSimplePart(byte[] bArr, int i10) {
        LittleEndian.putShort(bArr, i10, getId());
        LittleEndian.putInt(bArr, i10 + 2, this.propertyValue);
        return 6;
    }

    public String toString() {
        return "propNum: " + ((int) getPropertyNumber()) + ", RAW: 0x" + HexDump.toHex(getId()) + ", propName: " + EscherProperties.getPropertyName(getPropertyNumber()) + ", complex: " + isComplex() + ", blipId: " + isBlipId() + ", value: " + this.propertyValue + " (0x" + HexDump.toHex(this.propertyValue) + ")";
    }

    @Override // org.apache.poi.ddf.EscherProperty
    public String toXml(String str) {
        StringBuilder sbI = H2.i(str, "<");
        sbI.append(getClass().getSimpleName());
        sbI.append(" id=\"0x");
        sbI.append(HexDump.toHex(getId()));
        sbI.append("\" name=\"");
        sbI.append(getName());
        sbI.append("\" blipId=\"");
        sbI.append(isBlipId());
        sbI.append("\" complex=\"");
        sbI.append(isComplex());
        sbI.append("\" value=\"0x");
        sbI.append(HexDump.toHex(this.propertyValue));
        sbI.append("\"/>\n");
        return sbI.toString();
    }

    public EscherSimpleProperty(short s9, boolean z4, boolean z7, int i10) {
        super(s9, z4, z7);
        this.propertyValue = i10;
    }
}
