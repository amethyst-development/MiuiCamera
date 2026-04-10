package org.apache.poi.hwpf.model.types;

import org.apache.poi.util.BitField;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public abstract class TBDAbstractType {
    protected byte field_1_value;

    /* JADX INFO: renamed from: jc, reason: collision with root package name */
    private static BitField f27286jc = new BitField(7);
    private static BitField tlc = new BitField(56);
    private static BitField reserved = new BitField(192);

    public static int getSize() {
        return 1;
    }

    public void fillFields(byte[] bArr, int i10) {
        this.field_1_value = bArr[i10];
    }

    @Internal
    public byte getJc() {
        return (byte) f27286jc.getValue(this.field_1_value);
    }

    @Internal
    public byte getReserved() {
        return (byte) reserved.getValue(this.field_1_value);
    }

    @Internal
    public byte getTlc() {
        return (byte) tlc.getValue(this.field_1_value);
    }

    @Internal
    public byte getValue() {
        return this.field_1_value;
    }

    public void serialize(byte[] bArr, int i10) {
        bArr[i10] = this.field_1_value;
    }

    @Internal
    public void setJc(byte b) {
        this.field_1_value = (byte) f27286jc.setValue(this.field_1_value, b);
    }

    @Internal
    public void setReserved(byte b) {
        this.field_1_value = (byte) reserved.setValue(this.field_1_value, b);
    }

    @Internal
    public void setTlc(byte b) {
        this.field_1_value = (byte) tlc.setValue(this.field_1_value, b);
    }

    @Internal
    public void setValue(byte b) {
        this.field_1_value = b;
    }

    public String toString() {
        return "[TBD]\n    .value                =  (" + ((int) getValue()) + " )\n         .jc                       = " + ((int) getJc()) + "\n         .tlc                      = " + ((int) getTlc()) + "\n         .reserved                 = " + ((int) getReserved()) + "\n[/TBD]\n";
    }
}
