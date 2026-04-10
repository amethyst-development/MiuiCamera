package org.apache.poi.hdf.model.hdftypes.definitions;

import org.apache.poi.hdf.model.hdftypes.HDFType;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class SEPAbstractType implements HDFType {
    private byte field_10_grpfIhdt;
    private int field_11_nLnnMod;
    private int field_12_dxaLnn;
    private int field_13_dxaPgn;
    private int field_14_dyaPgn;
    private boolean field_15_fLBetween;
    private byte field_16_vjc;
    private int field_17_dmBinFirst;
    private int field_18_dmBinOther;
    private int field_19_dmPaperReq;
    private byte field_1_bkc;
    private short[] field_20_brcTop;
    private short[] field_21_brcLeft;
    private short[] field_22_brcBottom;
    private short[] field_23_brcRight;
    private boolean field_24_fPropMark;
    private int field_25_ibstPropRMark;
    private int field_26_dttmPropRMark;
    private int field_27_dxtCharSpace;
    private int field_28_dyaLinePitch;
    private int field_29_clm;
    private boolean field_2_fTitlePage;
    private int field_30_unused2;
    private byte field_31_dmOrientPage;
    private byte field_32_iHeadingPgn;
    private int field_33_pgnStart;
    private int field_34_lnnMin;
    private int field_35_wTextFlow;
    private short field_36_unused3;
    private int field_37_pgbProp;
    private short field_38_unused4;
    private int field_39_xaPage;
    private boolean field_3_fAutoPgn;
    private int field_40_yaPage;
    private int field_41_xaPageNUp;
    private int field_42_yaPageNUp;
    private int field_43_dxaLeft;
    private int field_44_dxaRight;
    private int field_45_dyaTop;
    private int field_46_dyaBottom;
    private int field_47_dzaGutter;
    private int field_48_dyaHdrTop;
    private int field_49_dyaHdrBottom;
    private byte field_4_nfcPgn;
    private int field_50_ccolM1;
    private boolean field_51_fEvenlySpaced;
    private byte field_52_unused5;
    private int field_53_dxaColumns;
    private int[] field_54_rgdxaColumn;
    private int field_55_dxaColumnWidth;
    private byte field_56_dmOrientFirst;
    private byte field_57_fLayout;
    private short field_58_unused6;
    private byte[] field_59_olstAnm;
    private boolean field_5_fUnlocked;
    private byte field_6_cnsPgn;
    private boolean field_7_fPgnRestart;
    private boolean field_8_fEndNote;
    private byte field_9_lnc;

    public byte getBkc() {
        return this.field_1_bkc;
    }

    public short[] getBrcBottom() {
        return this.field_22_brcBottom;
    }

    public short[] getBrcLeft() {
        return this.field_21_brcLeft;
    }

    public short[] getBrcRight() {
        return this.field_23_brcRight;
    }

    public short[] getBrcTop() {
        return this.field_20_brcTop;
    }

    public int getCcolM1() {
        return this.field_50_ccolM1;
    }

    public int getClm() {
        return this.field_29_clm;
    }

    public byte getCnsPgn() {
        return this.field_6_cnsPgn;
    }

    public int getDmBinFirst() {
        return this.field_17_dmBinFirst;
    }

    public int getDmBinOther() {
        return this.field_18_dmBinOther;
    }

    public byte getDmOrientFirst() {
        return this.field_56_dmOrientFirst;
    }

    public byte getDmOrientPage() {
        return this.field_31_dmOrientPage;
    }

    public int getDmPaperReq() {
        return this.field_19_dmPaperReq;
    }

    public int getDttmPropRMark() {
        return this.field_26_dttmPropRMark;
    }

    public int getDxaColumnWidth() {
        return this.field_55_dxaColumnWidth;
    }

    public int getDxaColumns() {
        return this.field_53_dxaColumns;
    }

    public int getDxaLeft() {
        return this.field_43_dxaLeft;
    }

    public int getDxaLnn() {
        return this.field_12_dxaLnn;
    }

    public int getDxaPgn() {
        return this.field_13_dxaPgn;
    }

    public int getDxaRight() {
        return this.field_44_dxaRight;
    }

    public int getDxtCharSpace() {
        return this.field_27_dxtCharSpace;
    }

    public int getDyaBottom() {
        return this.field_46_dyaBottom;
    }

    public int getDyaHdrBottom() {
        return this.field_49_dyaHdrBottom;
    }

    public int getDyaHdrTop() {
        return this.field_48_dyaHdrTop;
    }

    public int getDyaLinePitch() {
        return this.field_28_dyaLinePitch;
    }

    public int getDyaPgn() {
        return this.field_14_dyaPgn;
    }

    public int getDyaTop() {
        return this.field_45_dyaTop;
    }

    public int getDzaGutter() {
        return this.field_47_dzaGutter;
    }

    public boolean getFAutoPgn() {
        return this.field_3_fAutoPgn;
    }

    public boolean getFEndNote() {
        return this.field_8_fEndNote;
    }

    public boolean getFEvenlySpaced() {
        return this.field_51_fEvenlySpaced;
    }

    public boolean getFLBetween() {
        return this.field_15_fLBetween;
    }

    public byte getFLayout() {
        return this.field_57_fLayout;
    }

    public boolean getFPgnRestart() {
        return this.field_7_fPgnRestart;
    }

    public boolean getFPropMark() {
        return this.field_24_fPropMark;
    }

    public boolean getFTitlePage() {
        return this.field_2_fTitlePage;
    }

    public boolean getFUnlocked() {
        return this.field_5_fUnlocked;
    }

    public byte getGrpfIhdt() {
        return this.field_10_grpfIhdt;
    }

    public byte getIHeadingPgn() {
        return this.field_32_iHeadingPgn;
    }

    public int getIbstPropRMark() {
        return this.field_25_ibstPropRMark;
    }

    public byte getLnc() {
        return this.field_9_lnc;
    }

    public int getLnnMin() {
        return this.field_34_lnnMin;
    }

    public int getNLnnMod() {
        return this.field_11_nLnnMod;
    }

    public byte getNfcPgn() {
        return this.field_4_nfcPgn;
    }

    public byte[] getOlstAnm() {
        return this.field_59_olstAnm;
    }

    public int getPgbProp() {
        return this.field_37_pgbProp;
    }

    public int getPgnStart() {
        return this.field_33_pgnStart;
    }

    public int[] getRgdxaColumn() {
        return this.field_54_rgdxaColumn;
    }

    public int getSize() {
        return 701;
    }

    public int getUnused2() {
        return this.field_30_unused2;
    }

    public short getUnused3() {
        return this.field_36_unused3;
    }

    public short getUnused4() {
        return this.field_38_unused4;
    }

    public byte getUnused5() {
        return this.field_52_unused5;
    }

    public short getUnused6() {
        return this.field_58_unused6;
    }

    public byte getVjc() {
        return this.field_16_vjc;
    }

    public int getWTextFlow() {
        return this.field_35_wTextFlow;
    }

    public int getXaPage() {
        return this.field_39_xaPage;
    }

    public int getXaPageNUp() {
        return this.field_41_xaPageNUp;
    }

    public int getYaPage() {
        return this.field_40_yaPage;
    }

    public int getYaPageNUp() {
        return this.field_42_yaPageNUp;
    }

    public void setBkc(byte b) {
        this.field_1_bkc = b;
    }

    public void setBrcBottom(short[] sArr) {
        this.field_22_brcBottom = sArr;
    }

    public void setBrcLeft(short[] sArr) {
        this.field_21_brcLeft = sArr;
    }

    public void setBrcRight(short[] sArr) {
        this.field_23_brcRight = sArr;
    }

    public void setBrcTop(short[] sArr) {
        this.field_20_brcTop = sArr;
    }

    public void setCcolM1(int i10) {
        this.field_50_ccolM1 = i10;
    }

    public void setClm(int i10) {
        this.field_29_clm = i10;
    }

    public void setCnsPgn(byte b) {
        this.field_6_cnsPgn = b;
    }

    public void setDmBinFirst(int i10) {
        this.field_17_dmBinFirst = i10;
    }

    public void setDmBinOther(int i10) {
        this.field_18_dmBinOther = i10;
    }

    public void setDmOrientFirst(byte b) {
        this.field_56_dmOrientFirst = b;
    }

    public void setDmOrientPage(byte b) {
        this.field_31_dmOrientPage = b;
    }

    public void setDmPaperReq(int i10) {
        this.field_19_dmPaperReq = i10;
    }

    public void setDttmPropRMark(int i10) {
        this.field_26_dttmPropRMark = i10;
    }

    public void setDxaColumnWidth(int i10) {
        this.field_55_dxaColumnWidth = i10;
    }

    public void setDxaColumns(int i10) {
        this.field_53_dxaColumns = i10;
    }

    public void setDxaLeft(int i10) {
        this.field_43_dxaLeft = i10;
    }

    public void setDxaLnn(int i10) {
        this.field_12_dxaLnn = i10;
    }

    public void setDxaPgn(int i10) {
        this.field_13_dxaPgn = i10;
    }

    public void setDxaRight(int i10) {
        this.field_44_dxaRight = i10;
    }

    public void setDxtCharSpace(int i10) {
        this.field_27_dxtCharSpace = i10;
    }

    public void setDyaBottom(int i10) {
        this.field_46_dyaBottom = i10;
    }

    public void setDyaHdrBottom(int i10) {
        this.field_49_dyaHdrBottom = i10;
    }

    public void setDyaHdrTop(int i10) {
        this.field_48_dyaHdrTop = i10;
    }

    public void setDyaLinePitch(int i10) {
        this.field_28_dyaLinePitch = i10;
    }

    public void setDyaPgn(int i10) {
        this.field_14_dyaPgn = i10;
    }

    public void setDyaTop(int i10) {
        this.field_45_dyaTop = i10;
    }

    public void setDzaGutter(int i10) {
        this.field_47_dzaGutter = i10;
    }

    public void setFAutoPgn(boolean z4) {
        this.field_3_fAutoPgn = z4;
    }

    public void setFEndNote(boolean z4) {
        this.field_8_fEndNote = z4;
    }

    public void setFEvenlySpaced(boolean z4) {
        this.field_51_fEvenlySpaced = z4;
    }

    public void setFLBetween(boolean z4) {
        this.field_15_fLBetween = z4;
    }

    public void setFLayout(byte b) {
        this.field_57_fLayout = b;
    }

    public void setFPgnRestart(boolean z4) {
        this.field_7_fPgnRestart = z4;
    }

    public void setFPropMark(boolean z4) {
        this.field_24_fPropMark = z4;
    }

    public void setFTitlePage(boolean z4) {
        this.field_2_fTitlePage = z4;
    }

    public void setFUnlocked(boolean z4) {
        this.field_5_fUnlocked = z4;
    }

    public void setGrpfIhdt(byte b) {
        this.field_10_grpfIhdt = b;
    }

    public void setIHeadingPgn(byte b) {
        this.field_32_iHeadingPgn = b;
    }

    public void setIbstPropRMark(int i10) {
        this.field_25_ibstPropRMark = i10;
    }

    public void setLnc(byte b) {
        this.field_9_lnc = b;
    }

    public void setLnnMin(int i10) {
        this.field_34_lnnMin = i10;
    }

    public void setNLnnMod(int i10) {
        this.field_11_nLnnMod = i10;
    }

    public void setNfcPgn(byte b) {
        this.field_4_nfcPgn = b;
    }

    public void setOlstAnm(byte[] bArr) {
        this.field_59_olstAnm = bArr;
    }

    public void setPgbProp(int i10) {
        this.field_37_pgbProp = i10;
    }

    public void setPgnStart(int i10) {
        this.field_33_pgnStart = i10;
    }

    public void setRgdxaColumn(int[] iArr) {
        this.field_54_rgdxaColumn = iArr;
    }

    public void setUnused2(int i10) {
        this.field_30_unused2 = i10;
    }

    public void setUnused3(short s9) {
        this.field_36_unused3 = s9;
    }

    public void setUnused4(short s9) {
        this.field_38_unused4 = s9;
    }

    public void setUnused5(byte b) {
        this.field_52_unused5 = b;
    }

    public void setUnused6(short s9) {
        this.field_58_unused6 = s9;
    }

    public void setVjc(byte b) {
        this.field_16_vjc = b;
    }

    public void setWTextFlow(int i10) {
        this.field_35_wTextFlow = i10;
    }

    public void setXaPage(int i10) {
        this.field_39_xaPage = i10;
    }

    public void setXaPageNUp(int i10) {
        this.field_41_xaPageNUp = i10;
    }

    public void setYaPage(int i10) {
        this.field_40_yaPage = i10;
    }

    public void setYaPageNUp(int i10) {
        this.field_42_yaPageNUp = i10;
    }
}
