package org.apache.poi.hwpf.model.types;

import org.apache.poi.hwpf.model.Colorref;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public abstract class SHDAbstractType {
    protected Colorref field_1_cvFore = new Colorref();
    protected Colorref field_2_cvBack = new Colorref();
    protected int field_3_ipat;

    public static int getSize() {
        return 10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SHDAbstractType sHDAbstractType = (SHDAbstractType) obj;
        return this.field_1_cvFore == sHDAbstractType.field_1_cvFore && this.field_2_cvBack == sHDAbstractType.field_2_cvBack && this.field_3_ipat == sHDAbstractType.field_3_ipat;
    }

    public void fillFields(byte[] bArr, int i10) {
        this.field_1_cvFore = new Colorref(bArr, i10);
        this.field_2_cvBack = new Colorref(bArr, i10 + 4);
        this.field_3_ipat = LittleEndian.getShort(bArr, i10 + 8);
    }

    @Internal
    public Colorref getCvBack() {
        return this.field_2_cvBack;
    }

    @Internal
    public Colorref getCvFore() {
        return this.field_1_cvFore;
    }

    @Internal
    public int getIpat() {
        return this.field_3_ipat;
    }

    public int hashCode() {
        return ((this.field_2_cvBack.hashCode() + ((this.field_1_cvFore.hashCode() + 31) * 31)) * 31) + this.field_3_ipat;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void serialize(byte[] bArr, int i10) {
        this.field_1_cvFore.serialize(bArr, i10);
        this.field_2_cvBack.serialize(bArr, i10 + 4);
        LittleEndian.putUShort(bArr, i10 + 8, this.field_3_ipat);
    }

    @Internal
    public void setCvBack(Colorref colorref) {
        this.field_2_cvBack = colorref;
    }

    @Internal
    public void setCvFore(Colorref colorref) {
        this.field_1_cvFore = colorref;
    }

    @Internal
    public void setIpat(int i10) {
        this.field_3_ipat = i10;
    }

    public String toString() {
        return "[SHD]\n    .cvFore               =  (" + getCvFore() + " )\n    .cvBack               =  (" + getCvBack() + " )\n    .ipat                 =  (" + getIpat() + " )\n[/SHD]\n";
    }

    public byte[] serialize() {
        byte[] bArr = new byte[getSize()];
        serialize(bArr, 0);
        return bArr;
    }
}
