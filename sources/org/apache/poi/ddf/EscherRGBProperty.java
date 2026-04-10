package org.apache.poi.ddf;

import A3.H2;
import org.apache.poi.util.HexDump;

/* JADX INFO: loaded from: classes7.dex */
public class EscherRGBProperty extends EscherSimpleProperty {
    public EscherRGBProperty(short s9, int i10) {
        super(s9, i10);
    }

    public byte getBlue() {
        return (byte) ((this.propertyValue >> 16) & 255);
    }

    public byte getGreen() {
        return (byte) ((this.propertyValue >> 8) & 255);
    }

    public byte getRed() {
        return (byte) (this.propertyValue & 255);
    }

    public int getRgbColor() {
        return this.propertyValue;
    }

    @Override // org.apache.poi.ddf.EscherSimpleProperty, org.apache.poi.ddf.EscherProperty
    public String toXml(String str) {
        StringBuilder sbI = H2.i(str, "<");
        sbI.append(getClass().getSimpleName());
        sbI.append(" id=\"0x");
        sbI.append(HexDump.toHex(getId()));
        sbI.append("\" name=\"");
        sbI.append(getName());
        sbI.append("\" blipId=\"");
        sbI.append(isBlipId());
        sbI.append("\" value=\"0x");
        sbI.append(HexDump.toHex(this.propertyValue));
        sbI.append("\"/>\n");
        return sbI.toString();
    }
}
