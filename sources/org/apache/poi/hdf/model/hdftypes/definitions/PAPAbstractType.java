package org.apache.poi.hdf.model.hdftypes.definitions;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import org.apache.poi.hdf.model.hdftypes.HDFType;
import org.apache.poi.util.BitField;
import org.apache.poi.util.BitFieldFactory;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class PAPAbstractType implements HDFType {
    private byte field_10_brcp;
    private byte field_11_brcl;
    private byte field_12_ilvl;
    private byte field_13_fNoLnn;
    private int field_14_ilfo;
    private byte field_15_fSideBySide;
    private byte field_16_fNoAutoHyph;
    private byte field_17_fWidowControl;
    private int field_18_dxaRight;
    private int field_19_dxaLeft;
    private int field_1_istd;
    private int field_20_dxaLeft1;
    private short[] field_21_lspd;
    private int field_22_dyaBefore;
    private int field_23_dyaAfter;
    private byte[] field_24_phe;
    private byte field_25_fCrLf;
    private byte field_26_fUsePgsuSettings;
    private byte field_27_fAdjustRight;
    private byte field_28_fKinsoku;
    private byte field_29_fWordWrap;
    private byte field_2_jc;
    private byte field_30_fOverflowPunct;
    private byte field_31_fTopLinePunct;
    private byte field_32_fAutoSpaceDE;
    private byte field_33_fAutoSpaceDN;
    private int field_34_wAlignFont;
    private short field_35_fontAlign;
    private byte field_36_fBackward;
    private byte field_37_fRotateFont;
    private byte field_38_fInTable;
    private byte field_39_fTtp;
    private byte field_3_fKeep;
    private byte field_40_wr;
    private byte field_41_fLocked;
    private byte[] field_42_ptap;
    private int field_43_dxaAbs;
    private int field_44_dyaAbs;
    private int field_45_dxaWidth;
    private short[] field_46_brcTop;
    private short[] field_47_brcLeft;
    private short[] field_48_brcBottom;
    private short[] field_49_brcRight;
    private byte field_4_fKeepFollow;
    private short[] field_50_brcBetween;
    private short[] field_51_brcBar;
    private int field_52_dxaFromText;
    private int field_53_dyaFromText;
    private int field_54_dyaHeight;
    private byte field_55_fMinHeight;
    private short field_56_shd;
    private short field_57_dcs;
    private byte field_58_lvl;
    private byte field_59_fNumRMIns;
    private byte field_5_fPageBreakBefore;
    private byte[] field_60_anld;
    private int field_61_fPropRMark;
    private int field_62_ibstPropRMark;
    private byte[] field_63_dttmPropRMark;
    private byte[] field_64_numrm;
    private int field_65_itbdMac;
    private byte[] field_66_rgdxaTab;
    private byte[] field_67_rgtbd;
    private byte field_6_fBrLnAbove;
    private byte field_7_fBrLnBelow;
    private byte field_8_pcVert;
    private byte field_9_pcHorz;
    private static BitField fVertical = BitFieldFactory.getInstance(1);
    private static BitField fBackward = BitFieldFactory.getInstance(2);
    private static BitField fRotateFont = BitFieldFactory.getInstance(4);

    public byte[] getAnld() {
        return this.field_60_anld;
    }

    public short[] getBrcBar() {
        return this.field_51_brcBar;
    }

    public short[] getBrcBetween() {
        return this.field_50_brcBetween;
    }

    public short[] getBrcBottom() {
        return this.field_48_brcBottom;
    }

    public short[] getBrcLeft() {
        return this.field_47_brcLeft;
    }

    public short[] getBrcRight() {
        return this.field_49_brcRight;
    }

    public short[] getBrcTop() {
        return this.field_46_brcTop;
    }

    public byte getBrcl() {
        return this.field_11_brcl;
    }

    public byte getBrcp() {
        return this.field_10_brcp;
    }

    public short getDcs() {
        return this.field_57_dcs;
    }

    public byte[] getDttmPropRMark() {
        return this.field_63_dttmPropRMark;
    }

    public int getDxaAbs() {
        return this.field_43_dxaAbs;
    }

    public int getDxaFromText() {
        return this.field_52_dxaFromText;
    }

    public int getDxaLeft() {
        return this.field_19_dxaLeft;
    }

    public int getDxaLeft1() {
        return this.field_20_dxaLeft1;
    }

    public int getDxaRight() {
        return this.field_18_dxaRight;
    }

    public int getDxaWidth() {
        return this.field_45_dxaWidth;
    }

    public int getDyaAbs() {
        return this.field_44_dyaAbs;
    }

    public int getDyaAfter() {
        return this.field_23_dyaAfter;
    }

    public int getDyaBefore() {
        return this.field_22_dyaBefore;
    }

    public int getDyaFromText() {
        return this.field_53_dyaFromText;
    }

    public int getDyaHeight() {
        return this.field_54_dyaHeight;
    }

    public byte getFAdjustRight() {
        return this.field_27_fAdjustRight;
    }

    public byte getFAutoSpaceDE() {
        return this.field_32_fAutoSpaceDE;
    }

    public byte getFAutoSpaceDN() {
        return this.field_33_fAutoSpaceDN;
    }

    public byte getFBackward() {
        return this.field_36_fBackward;
    }

    public byte getFBrLnAbove() {
        return this.field_6_fBrLnAbove;
    }

    public byte getFBrLnBelow() {
        return this.field_7_fBrLnBelow;
    }

    public byte getFCrLf() {
        return this.field_25_fCrLf;
    }

    public byte getFInTable() {
        return this.field_38_fInTable;
    }

    public byte getFKeep() {
        return this.field_3_fKeep;
    }

    public byte getFKeepFollow() {
        return this.field_4_fKeepFollow;
    }

    public byte getFKinsoku() {
        return this.field_28_fKinsoku;
    }

    public byte getFLocked() {
        return this.field_41_fLocked;
    }

    public byte getFMinHeight() {
        return this.field_55_fMinHeight;
    }

    public byte getFNoAutoHyph() {
        return this.field_16_fNoAutoHyph;
    }

    public byte getFNoLnn() {
        return this.field_13_fNoLnn;
    }

    public byte getFNumRMIns() {
        return this.field_59_fNumRMIns;
    }

    public byte getFOverflowPunct() {
        return this.field_30_fOverflowPunct;
    }

    public byte getFPageBreakBefore() {
        return this.field_5_fPageBreakBefore;
    }

    public int getFPropRMark() {
        return this.field_61_fPropRMark;
    }

    public byte getFRotateFont() {
        return this.field_37_fRotateFont;
    }

    public byte getFSideBySide() {
        return this.field_15_fSideBySide;
    }

    public byte getFTopLinePunct() {
        return this.field_31_fTopLinePunct;
    }

    public byte getFTtp() {
        return this.field_39_fTtp;
    }

    public byte getFUsePgsuSettings() {
        return this.field_26_fUsePgsuSettings;
    }

    public byte getFWidowControl() {
        return this.field_17_fWidowControl;
    }

    public byte getFWordWrap() {
        return this.field_29_fWordWrap;
    }

    public short getFontAlign() {
        return this.field_35_fontAlign;
    }

    public int getIbstPropRMark() {
        return this.field_62_ibstPropRMark;
    }

    public int getIlfo() {
        return this.field_14_ilfo;
    }

    public byte getIlvl() {
        return this.field_12_ilvl;
    }

    public int getIstd() {
        return this.field_1_istd;
    }

    public int getItbdMac() {
        return this.field_65_itbdMac;
    }

    public byte getJc() {
        return this.field_2_jc;
    }

    public short[] getLspd() {
        return this.field_21_lspd;
    }

    public byte getLvl() {
        return this.field_58_lvl;
    }

    public byte[] getNumrm() {
        return this.field_64_numrm;
    }

    public byte getPcHorz() {
        return this.field_9_pcHorz;
    }

    public byte getPcVert() {
        return this.field_8_pcVert;
    }

    public byte[] getPhe() {
        return this.field_24_phe;
    }

    public byte[] getPtap() {
        return this.field_42_ptap;
    }

    public byte[] getRgdxaTab() {
        return this.field_66_rgdxaTab;
    }

    public byte[] getRgtbd() {
        return this.field_67_rgtbd;
    }

    public short getShd() {
        return this.field_56_shd;
    }

    public int getSize() {
        return TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_ID;
    }

    public int getWAlignFont() {
        return this.field_34_wAlignFont;
    }

    public byte getWr() {
        return this.field_40_wr;
    }

    public boolean isFBackward() {
        return fBackward.isSet(this.field_35_fontAlign);
    }

    public boolean isFRotateFont() {
        return fRotateFont.isSet(this.field_35_fontAlign);
    }

    public boolean isFVertical() {
        return fVertical.isSet(this.field_35_fontAlign);
    }

    public void setAnld(byte[] bArr) {
        this.field_60_anld = bArr;
    }

    public void setBrcBar(short[] sArr) {
        this.field_51_brcBar = sArr;
    }

    public void setBrcBetween(short[] sArr) {
        this.field_50_brcBetween = sArr;
    }

    public void setBrcBottom(short[] sArr) {
        this.field_48_brcBottom = sArr;
    }

    public void setBrcLeft(short[] sArr) {
        this.field_47_brcLeft = sArr;
    }

    public void setBrcRight(short[] sArr) {
        this.field_49_brcRight = sArr;
    }

    public void setBrcTop(short[] sArr) {
        this.field_46_brcTop = sArr;
    }

    public void setBrcl(byte b) {
        this.field_11_brcl = b;
    }

    public void setBrcp(byte b) {
        this.field_10_brcp = b;
    }

    public void setDcs(short s9) {
        this.field_57_dcs = s9;
    }

    public void setDttmPropRMark(byte[] bArr) {
        this.field_63_dttmPropRMark = bArr;
    }

    public void setDxaAbs(int i10) {
        this.field_43_dxaAbs = i10;
    }

    public void setDxaFromText(int i10) {
        this.field_52_dxaFromText = i10;
    }

    public void setDxaLeft(int i10) {
        this.field_19_dxaLeft = i10;
    }

    public void setDxaLeft1(int i10) {
        this.field_20_dxaLeft1 = i10;
    }

    public void setDxaRight(int i10) {
        this.field_18_dxaRight = i10;
    }

    public void setDxaWidth(int i10) {
        this.field_45_dxaWidth = i10;
    }

    public void setDyaAbs(int i10) {
        this.field_44_dyaAbs = i10;
    }

    public void setDyaAfter(int i10) {
        this.field_23_dyaAfter = i10;
    }

    public void setDyaBefore(int i10) {
        this.field_22_dyaBefore = i10;
    }

    public void setDyaFromText(int i10) {
        this.field_53_dyaFromText = i10;
    }

    public void setDyaHeight(int i10) {
        this.field_54_dyaHeight = i10;
    }

    public void setFAdjustRight(byte b) {
        this.field_27_fAdjustRight = b;
    }

    public void setFAutoSpaceDE(byte b) {
        this.field_32_fAutoSpaceDE = b;
    }

    public void setFAutoSpaceDN(byte b) {
        this.field_33_fAutoSpaceDN = b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setFBackward(byte b) {
        this.field_36_fBackward = b;
    }

    public void setFBrLnAbove(byte b) {
        this.field_6_fBrLnAbove = b;
    }

    public void setFBrLnBelow(byte b) {
        this.field_7_fBrLnBelow = b;
    }

    public void setFCrLf(byte b) {
        this.field_25_fCrLf = b;
    }

    public void setFInTable(byte b) {
        this.field_38_fInTable = b;
    }

    public void setFKeep(byte b) {
        this.field_3_fKeep = b;
    }

    public void setFKeepFollow(byte b) {
        this.field_4_fKeepFollow = b;
    }

    public void setFKinsoku(byte b) {
        this.field_28_fKinsoku = b;
    }

    public void setFLocked(byte b) {
        this.field_41_fLocked = b;
    }

    public void setFMinHeight(byte b) {
        this.field_55_fMinHeight = b;
    }

    public void setFNoAutoHyph(byte b) {
        this.field_16_fNoAutoHyph = b;
    }

    public void setFNoLnn(byte b) {
        this.field_13_fNoLnn = b;
    }

    public void setFNumRMIns(byte b) {
        this.field_59_fNumRMIns = b;
    }

    public void setFOverflowPunct(byte b) {
        this.field_30_fOverflowPunct = b;
    }

    public void setFPageBreakBefore(byte b) {
        this.field_5_fPageBreakBefore = b;
    }

    public void setFPropRMark(int i10) {
        this.field_61_fPropRMark = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setFRotateFont(byte b) {
        this.field_37_fRotateFont = b;
    }

    public void setFSideBySide(byte b) {
        this.field_15_fSideBySide = b;
    }

    public void setFTopLinePunct(byte b) {
        this.field_31_fTopLinePunct = b;
    }

    public void setFTtp(byte b) {
        this.field_39_fTtp = b;
    }

    public void setFUsePgsuSettings(byte b) {
        this.field_26_fUsePgsuSettings = b;
    }

    public void setFVertical(boolean z4) {
        this.field_35_fontAlign = (short) fVertical.setBoolean(this.field_35_fontAlign, z4);
    }

    public void setFWidowControl(byte b) {
        this.field_17_fWidowControl = b;
    }

    public void setFWordWrap(byte b) {
        this.field_29_fWordWrap = b;
    }

    public void setFontAlign(short s9) {
        this.field_35_fontAlign = s9;
    }

    public void setIbstPropRMark(int i10) {
        this.field_62_ibstPropRMark = i10;
    }

    public void setIlfo(int i10) {
        this.field_14_ilfo = i10;
    }

    public void setIlvl(byte b) {
        this.field_12_ilvl = b;
    }

    public void setIstd(int i10) {
        this.field_1_istd = i10;
    }

    public void setItbdMac(int i10) {
        this.field_65_itbdMac = i10;
    }

    public void setJc(byte b) {
        this.field_2_jc = b;
    }

    public void setLspd(short[] sArr) {
        this.field_21_lspd = sArr;
    }

    public void setLvl(byte b) {
        this.field_58_lvl = b;
    }

    public void setNumrm(byte[] bArr) {
        this.field_64_numrm = bArr;
    }

    public void setPcHorz(byte b) {
        this.field_9_pcHorz = b;
    }

    public void setPcVert(byte b) {
        this.field_8_pcVert = b;
    }

    public void setPhe(byte[] bArr) {
        this.field_24_phe = bArr;
    }

    public void setPtap(byte[] bArr) {
        this.field_42_ptap = bArr;
    }

    public void setRgdxaTab(byte[] bArr) {
        this.field_66_rgdxaTab = bArr;
    }

    public void setRgtbd(byte[] bArr) {
        this.field_67_rgtbd = bArr;
    }

    public void setShd(short s9) {
        this.field_56_shd = s9;
    }

    public void setWAlignFont(int i10) {
        this.field_34_wAlignFont = i10;
    }

    public void setWr(byte b) {
        this.field_40_wr = b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setFBackward(boolean z4) {
        this.field_35_fontAlign = (short) fBackward.setBoolean(this.field_35_fontAlign, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setFRotateFont(boolean z4) {
        this.field_35_fontAlign = (short) fRotateFont.setBoolean(this.field_35_fontAlign, z4);
    }
}
