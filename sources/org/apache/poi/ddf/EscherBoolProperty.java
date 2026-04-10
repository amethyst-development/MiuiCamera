package org.apache.poi.ddf;

import A3.H2;
import org.apache.poi.util.HexDump;

/* JADX INFO: loaded from: classes7.dex */
public class EscherBoolProperty extends EscherSimpleProperty {
    public EscherBoolProperty(short s9, int i10) {
        super(s9, i10);
    }

    public boolean isFalse() {
        return this.propertyValue == 0;
    }

    public boolean isTrue() {
        return this.propertyValue != 0;
    }

    @Override // org.apache.poi.ddf.EscherSimpleProperty, org.apache.poi.ddf.EscherProperty
    public String toXml(String str) {
        StringBuilder sbI = H2.i(str, "<");
        sbI.append(getClass().getSimpleName());
        sbI.append(" id=\"0x");
        sbI.append(HexDump.toHex(getId()));
        sbI.append("\" name=\"");
        sbI.append(getName());
        sbI.append("\" simpleValue=\"");
        sbI.append(getPropertyValue());
        sbI.append("\" blipId=\"");
        sbI.append(isBlipId());
        sbI.append("\" value=\"");
        sbI.append(isTrue());
        sbI.append("\"/>\n");
        return sbI.toString();
    }
}
