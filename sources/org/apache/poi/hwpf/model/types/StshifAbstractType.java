package org.apache.poi.hwpf.model.types;

import com.google.android.exoplayer2.audio.WavUtil;
import org.apache.poi.util.BitField;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public abstract class StshifAbstractType {
    private static final BitField fHasOriginalStyle = new BitField(1);
    private static final BitField fReserved = new BitField(WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
    protected int field_1_cstd;
    protected int field_2_cbSTDBaseInFile;
    protected int field_3_info3;
    protected int field_4_stiMaxWhenSaved;
    protected int field_5_istdMaxFixedWhenSaved;
    protected int field_6_nVerBuiltInNamesWhenSaved;
    protected short field_7_ftcAsci;
    protected short field_8_ftcFE;
    protected short field_9_ftcOther;

    public static int getSize() {
        return 18;
    }

    public void fillFields(byte[] bArr, int i10) {
        this.field_1_cstd = LittleEndian.getShort(bArr, i10);
        this.field_2_cbSTDBaseInFile = LittleEndian.getShort(bArr, i10 + 2);
        this.field_3_info3 = LittleEndian.getShort(bArr, i10 + 4);
        this.field_4_stiMaxWhenSaved = LittleEndian.getShort(bArr, i10 + 6);
        this.field_5_istdMaxFixedWhenSaved = LittleEndian.getShort(bArr, i10 + 8);
        this.field_6_nVerBuiltInNamesWhenSaved = LittleEndian.getShort(bArr, i10 + 10);
        this.field_7_ftcAsci = LittleEndian.getShort(bArr, i10 + 12);
        this.field_8_ftcFE = LittleEndian.getShort(bArr, i10 + 14);
        this.field_9_ftcOther = LittleEndian.getShort(bArr, i10 + 16);
    }

    @Internal
    public int getCbSTDBaseInFile() {
        return this.field_2_cbSTDBaseInFile;
    }

    @Internal
    public int getCstd() {
        return this.field_1_cstd;
    }

    @Internal
    public short getFReserved() {
        return (short) fReserved.getValue(this.field_3_info3);
    }

    @Internal
    public short getFtcAsci() {
        return this.field_7_ftcAsci;
    }

    @Internal
    public short getFtcFE() {
        return this.field_8_ftcFE;
    }

    @Internal
    public short getFtcOther() {
        return this.field_9_ftcOther;
    }

    @Internal
    public int getInfo3() {
        return this.field_3_info3;
    }

    @Internal
    public int getIstdMaxFixedWhenSaved() {
        return this.field_5_istdMaxFixedWhenSaved;
    }

    @Internal
    public int getNVerBuiltInNamesWhenSaved() {
        return this.field_6_nVerBuiltInNamesWhenSaved;
    }

    @Internal
    public int getStiMaxWhenSaved() {
        return this.field_4_stiMaxWhenSaved;
    }

    @Internal
    public boolean isFHasOriginalStyle() {
        return fHasOriginalStyle.isSet(this.field_3_info3);
    }

    public void serialize(byte[] bArr, int i10) {
        LittleEndian.putUShort(bArr, i10, this.field_1_cstd);
        LittleEndian.putUShort(bArr, i10 + 2, this.field_2_cbSTDBaseInFile);
        LittleEndian.putUShort(bArr, i10 + 4, this.field_3_info3);
        LittleEndian.putUShort(bArr, i10 + 6, this.field_4_stiMaxWhenSaved);
        LittleEndian.putUShort(bArr, i10 + 8, this.field_5_istdMaxFixedWhenSaved);
        LittleEndian.putUShort(bArr, i10 + 10, this.field_6_nVerBuiltInNamesWhenSaved);
        LittleEndian.putShort(bArr, i10 + 12, this.field_7_ftcAsci);
        LittleEndian.putShort(bArr, i10 + 14, this.field_8_ftcFE);
        LittleEndian.putShort(bArr, i10 + 16, this.field_9_ftcOther);
    }

    @Internal
    public void setCbSTDBaseInFile(int i10) {
        this.field_2_cbSTDBaseInFile = i10;
    }

    @Internal
    public void setCstd(int i10) {
        this.field_1_cstd = i10;
    }

    @Internal
    public void setFHasOriginalStyle(boolean z4) {
        this.field_3_info3 = fHasOriginalStyle.setBoolean(this.field_3_info3, z4);
    }

    @Internal
    public void setFReserved(short s9) {
        this.field_3_info3 = fReserved.setValue(this.field_3_info3, s9);
    }

    @Internal
    public void setFtcAsci(short s9) {
        this.field_7_ftcAsci = s9;
    }

    @Internal
    public void setFtcFE(short s9) {
        this.field_8_ftcFE = s9;
    }

    @Internal
    public void setFtcOther(short s9) {
        this.field_9_ftcOther = s9;
    }

    @Internal
    public void setInfo3(int i10) {
        this.field_3_info3 = i10;
    }

    @Internal
    public void setIstdMaxFixedWhenSaved(int i10) {
        this.field_5_istdMaxFixedWhenSaved = i10;
    }

    @Internal
    public void setNVerBuiltInNamesWhenSaved(int i10) {
        this.field_6_nVerBuiltInNamesWhenSaved = i10;
    }

    @Internal
    public void setStiMaxWhenSaved(int i10) {
        this.field_4_stiMaxWhenSaved = i10;
    }

    public String toString() {
        return "[Stshif]\n    .cstd                 =  (" + getCstd() + " )\n    .cbSTDBaseInFile      =  (" + getCbSTDBaseInFile() + " )\n    .info3                =  (" + getInfo3() + " )\n         .fHasOriginalStyle        = " + isFHasOriginalStyle() + "\n         .fReserved                = " + ((int) getFReserved()) + "\n    .stiMaxWhenSaved      =  (" + getStiMaxWhenSaved() + " )\n    .istdMaxFixedWhenSaved =  (" + getIstdMaxFixedWhenSaved() + " )\n    .nVerBuiltInNamesWhenSaved =  (" + getNVerBuiltInNamesWhenSaved() + " )\n    .ftcAsci              =  (" + ((int) getFtcAsci()) + " )\n    .ftcFE                =  (" + ((int) getFtcFE()) + " )\n    .ftcOther             =  (" + ((int) getFtcOther()) + " )\n[/Stshif]\n";
    }
}
