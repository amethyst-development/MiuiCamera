package org.apache.poi.hdf.model.hdftypes.definitions;

import org.apache.poi.hdf.model.hdftypes.HDFType;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class TAPAbstractType implements HDFType {
    private byte[] field_10_rgshd;
    private short[] field_11_brcBottom;
    private short[] field_12_brcTop;
    private short[] field_13_brcLeft;
    private short[] field_14_brcRight;
    private short[] field_15_brcVertical;
    private short[] field_16_brcHorizontal;
    private int field_1_jc;
    private int field_2_dxaGapHalf;
    private int field_3_dyaRowHeight;
    private boolean field_4_fCantSplit;
    private boolean field_5_fTableHeader;
    private int field_6_tlp;
    private short field_7_itcMac;
    private short[] field_8_rgdxaCenter;
    private TCAbstractType[] field_9_rgtc;

    public short[] getBrcBottom() {
        return this.field_11_brcBottom;
    }

    public short[] getBrcHorizontal() {
        return this.field_16_brcHorizontal;
    }

    public short[] getBrcLeft() {
        return this.field_13_brcLeft;
    }

    public short[] getBrcRight() {
        return this.field_14_brcRight;
    }

    public short[] getBrcTop() {
        return this.field_12_brcTop;
    }

    public short[] getBrcVertical() {
        return this.field_15_brcVertical;
    }

    public int getDxaGapHalf() {
        return this.field_2_dxaGapHalf;
    }

    public int getDyaRowHeight() {
        return this.field_3_dyaRowHeight;
    }

    public boolean getFCantSplit() {
        return this.field_4_fCantSplit;
    }

    public boolean getFTableHeader() {
        return this.field_5_fTableHeader;
    }

    public short getItcMac() {
        return this.field_7_itcMac;
    }

    public int getJc() {
        return this.field_1_jc;
    }

    public short[] getRgdxaCenter() {
        return this.field_8_rgdxaCenter;
    }

    public byte[] getRgshd() {
        return this.field_10_rgshd;
    }

    public TCAbstractType[] getRgtc() {
        return this.field_9_rgtc;
    }

    public int getSize() {
        return 174;
    }

    public int getTlp() {
        return this.field_6_tlp;
    }

    public void setBrcBottom(short[] sArr) {
        this.field_11_brcBottom = sArr;
    }

    public void setBrcHorizontal(short[] sArr) {
        this.field_16_brcHorizontal = sArr;
    }

    public void setBrcLeft(short[] sArr) {
        this.field_13_brcLeft = sArr;
    }

    public void setBrcRight(short[] sArr) {
        this.field_14_brcRight = sArr;
    }

    public void setBrcTop(short[] sArr) {
        this.field_12_brcTop = sArr;
    }

    public void setBrcVertical(short[] sArr) {
        this.field_15_brcVertical = sArr;
    }

    public void setDxaGapHalf(int i10) {
        this.field_2_dxaGapHalf = i10;
    }

    public void setDyaRowHeight(int i10) {
        this.field_3_dyaRowHeight = i10;
    }

    public void setFCantSplit(boolean z4) {
        this.field_4_fCantSplit = z4;
    }

    public void setFTableHeader(boolean z4) {
        this.field_5_fTableHeader = z4;
    }

    public void setItcMac(short s9) {
        this.field_7_itcMac = s9;
    }

    public void setJc(int i10) {
        this.field_1_jc = i10;
    }

    public void setRgdxaCenter(short[] sArr) {
        this.field_8_rgdxaCenter = sArr;
    }

    public void setRgshd(byte[] bArr) {
        this.field_10_rgshd = bArr;
    }

    public void setRgtc(TCAbstractType[] tCAbstractTypeArr) {
        this.field_9_rgtc = tCAbstractTypeArr;
    }

    public void setTlp(int i10) {
        this.field_6_tlp = i10;
    }
}
