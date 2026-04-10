package org.apache.poi.hdf.model.hdftypes.definitions;

import org.apache.poi.hdf.model.hdftypes.HDFType;
import org.apache.poi.util.BitField;
import org.apache.poi.util.BitFieldFactory;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class CHPAbstractType implements HDFType {
    private byte field_10_kul;
    private byte field_11_ico;
    private int field_12_hpsPos;
    private int field_13_lidDefault;
    private int field_14_lidFE;
    private byte field_15_idctHint;
    private int field_16_wCharScale;
    private int field_17_fcPic;
    private int field_18_fcObj;
    private int field_19_lTagObj;
    private short field_1_chse;
    private int field_20_ibstRMark;
    private int field_21_ibstRMarkDel;
    private short[] field_22_dttmRMark;
    private short[] field_23_dttmRMarkDel;
    private int field_24_istd;
    private int field_25_baseIstd;
    private int field_26_ftcSym;
    private int field_27_xchSym;
    private int field_28_idslRMReason;
    private int field_29_idslReasonDel;
    private int field_2_format_flags;
    private byte field_30_ysr;
    private byte field_31_chYsr;
    private int field_32_hpsKern;
    private short field_33_Highlight;
    private short field_34_fPropMark;
    private int field_35_ibstPropRMark;
    private int field_36_dttmPropRMark;
    private byte field_37_sfxtText;
    private byte field_38_fDispFldRMark;
    private int field_39_ibstDispFldRMark;
    private int field_3_format_flags1;
    private int field_40_dttmDispFldRMark;
    private byte[] field_41_xstDispFldRMark;
    private int field_42_shd;
    private short[] field_43_brc;
    private int field_4_ftcAscii;
    private int field_5_ftcFE;
    private int field_6_ftcOther;
    private int field_7_hps;
    private int field_8_dxaSpace;
    private byte field_9_iss;
    private static BitField fBold = BitFieldFactory.getInstance(1);
    private static BitField fItalic = BitFieldFactory.getInstance(2);
    private static BitField fRMarkDel = BitFieldFactory.getInstance(4);
    private static BitField fOutline = BitFieldFactory.getInstance(8);
    private static BitField fFldVanish = BitFieldFactory.getInstance(16);
    private static BitField fSmallCaps = BitFieldFactory.getInstance(32);
    private static BitField fCaps = BitFieldFactory.getInstance(64);
    private static BitField fVanish = BitFieldFactory.getInstance(128);
    private static BitField fRMark = BitFieldFactory.getInstance(256);
    private static BitField fSpec = BitFieldFactory.getInstance(512);
    private static BitField fStrike = BitFieldFactory.getInstance(1024);
    private static BitField fObj = BitFieldFactory.getInstance(2048);
    private static BitField fShadow = BitFieldFactory.getInstance(4096);
    private static BitField fLowerCase = BitFieldFactory.getInstance(8192);
    private static BitField fData = BitFieldFactory.getInstance(16384);
    private static BitField fOle2 = BitFieldFactory.getInstance(32768);
    private static BitField fEmboss = BitFieldFactory.getInstance(1);
    private static BitField fImprint = BitFieldFactory.getInstance(2);
    private static BitField fDStrike = BitFieldFactory.getInstance(4);
    private static BitField fUsePgsuSettings = BitFieldFactory.getInstance(8);
    private static BitField icoHighlight = BitFieldFactory.getInstance(31);
    private static BitField fHighlight = BitFieldFactory.getInstance(32);
    private static BitField kcd = BitFieldFactory.getInstance(448);
    private static BitField fNavHighlight = BitFieldFactory.getInstance(512);
    private static BitField fChsDiff = BitFieldFactory.getInstance(1024);
    private static BitField fMacChs = BitFieldFactory.getInstance(2048);
    private static BitField fFtcAsciSym = BitFieldFactory.getInstance(4096);

    public int getBaseIstd() {
        return this.field_25_baseIstd;
    }

    public short[] getBrc() {
        return this.field_43_brc;
    }

    public byte getChYsr() {
        return this.field_31_chYsr;
    }

    public short getChse() {
        return this.field_1_chse;
    }

    public int getDttmDispFldRMark() {
        return this.field_40_dttmDispFldRMark;
    }

    public int getDttmPropRMark() {
        return this.field_36_dttmPropRMark;
    }

    public short[] getDttmRMark() {
        return this.field_22_dttmRMark;
    }

    public short[] getDttmRMarkDel() {
        return this.field_23_dttmRMarkDel;
    }

    public int getDxaSpace() {
        return this.field_8_dxaSpace;
    }

    public byte getFDispFldRMark() {
        return this.field_38_fDispFldRMark;
    }

    public short getFPropMark() {
        return this.field_34_fPropMark;
    }

    public int getFcObj() {
        return this.field_18_fcObj;
    }

    public int getFcPic() {
        return this.field_17_fcPic;
    }

    public int getFormat_flags() {
        return this.field_2_format_flags;
    }

    public int getFormat_flags1() {
        return this.field_3_format_flags1;
    }

    public int getFtcAscii() {
        return this.field_4_ftcAscii;
    }

    public int getFtcFE() {
        return this.field_5_ftcFE;
    }

    public int getFtcOther() {
        return this.field_6_ftcOther;
    }

    public int getFtcSym() {
        return this.field_26_ftcSym;
    }

    public short getHighlight() {
        return this.field_33_Highlight;
    }

    public int getHps() {
        return this.field_7_hps;
    }

    public int getHpsKern() {
        return this.field_32_hpsKern;
    }

    public int getHpsPos() {
        return this.field_12_hpsPos;
    }

    public int getIbstDispFldRMark() {
        return this.field_39_ibstDispFldRMark;
    }

    public int getIbstPropRMark() {
        return this.field_35_ibstPropRMark;
    }

    public int getIbstRMark() {
        return this.field_20_ibstRMark;
    }

    public int getIbstRMarkDel() {
        return this.field_21_ibstRMarkDel;
    }

    public byte getIco() {
        return this.field_11_ico;
    }

    public byte getIcoHighlight() {
        return (byte) icoHighlight.getValue(this.field_33_Highlight);
    }

    public byte getIdctHint() {
        return this.field_15_idctHint;
    }

    public int getIdslRMReason() {
        return this.field_28_idslRMReason;
    }

    public int getIdslReasonDel() {
        return this.field_29_idslReasonDel;
    }

    public byte getIss() {
        return this.field_9_iss;
    }

    public int getIstd() {
        return this.field_24_istd;
    }

    public byte getKcd() {
        return (byte) kcd.getValue(this.field_33_Highlight);
    }

    public byte getKul() {
        return this.field_10_kul;
    }

    public int getLTagObj() {
        return this.field_19_lTagObj;
    }

    public int getLidDefault() {
        return this.field_13_lidDefault;
    }

    public int getLidFE() {
        return this.field_14_lidFE;
    }

    public byte getSfxtText() {
        return this.field_37_sfxtText;
    }

    public int getShd() {
        return this.field_42_shd;
    }

    public int getSize() {
        return 130;
    }

    public int getWCharScale() {
        return this.field_16_wCharScale;
    }

    public int getXchSym() {
        return this.field_27_xchSym;
    }

    public byte[] getXstDispFldRMark() {
        return this.field_41_xstDispFldRMark;
    }

    public byte getYsr() {
        return this.field_30_ysr;
    }

    public boolean isFBold() {
        return fBold.isSet(this.field_2_format_flags);
    }

    public boolean isFCaps() {
        return fCaps.isSet(this.field_2_format_flags);
    }

    public boolean isFChsDiff() {
        return fChsDiff.isSet(this.field_33_Highlight);
    }

    public boolean isFDStrike() {
        return fDStrike.isSet(this.field_3_format_flags1);
    }

    public boolean isFData() {
        return fData.isSet(this.field_2_format_flags);
    }

    public boolean isFEmboss() {
        return fEmboss.isSet(this.field_3_format_flags1);
    }

    public boolean isFFldVanish() {
        return fFldVanish.isSet(this.field_2_format_flags);
    }

    public boolean isFFtcAsciSym() {
        return fFtcAsciSym.isSet(this.field_33_Highlight);
    }

    public boolean isFHighlight() {
        return fHighlight.isSet(this.field_33_Highlight);
    }

    public boolean isFImprint() {
        return fImprint.isSet(this.field_3_format_flags1);
    }

    public boolean isFItalic() {
        return fItalic.isSet(this.field_2_format_flags);
    }

    public boolean isFLowerCase() {
        return fLowerCase.isSet(this.field_2_format_flags);
    }

    public boolean isFMacChs() {
        return fMacChs.isSet(this.field_33_Highlight);
    }

    public boolean isFNavHighlight() {
        return fNavHighlight.isSet(this.field_33_Highlight);
    }

    public boolean isFObj() {
        return fObj.isSet(this.field_2_format_flags);
    }

    public boolean isFOle2() {
        return fOle2.isSet(this.field_2_format_flags);
    }

    public boolean isFOutline() {
        return fOutline.isSet(this.field_2_format_flags);
    }

    public boolean isFRMark() {
        return fRMark.isSet(this.field_2_format_flags);
    }

    public boolean isFRMarkDel() {
        return fRMarkDel.isSet(this.field_2_format_flags);
    }

    public boolean isFShadow() {
        return fShadow.isSet(this.field_2_format_flags);
    }

    public boolean isFSmallCaps() {
        return fSmallCaps.isSet(this.field_2_format_flags);
    }

    public boolean isFSpec() {
        return fSpec.isSet(this.field_2_format_flags);
    }

    public boolean isFStrike() {
        return fStrike.isSet(this.field_2_format_flags);
    }

    public boolean isFUsePgsuSettings() {
        return fUsePgsuSettings.isSet(this.field_3_format_flags1);
    }

    public boolean isFVanish() {
        return fVanish.isSet(this.field_2_format_flags);
    }

    public void setBaseIstd(int i10) {
        this.field_25_baseIstd = i10;
    }

    public void setBrc(short[] sArr) {
        this.field_43_brc = sArr;
    }

    public void setChYsr(byte b) {
        this.field_31_chYsr = b;
    }

    public void setChse(short s9) {
        this.field_1_chse = s9;
    }

    public void setDttmDispFldRMark(int i10) {
        this.field_40_dttmDispFldRMark = i10;
    }

    public void setDttmPropRMark(int i10) {
        this.field_36_dttmPropRMark = i10;
    }

    public void setDttmRMark(short[] sArr) {
        this.field_22_dttmRMark = sArr;
    }

    public void setDttmRMarkDel(short[] sArr) {
        this.field_23_dttmRMarkDel = sArr;
    }

    public void setDxaSpace(int i10) {
        this.field_8_dxaSpace = i10;
    }

    public void setFBold(boolean z4) {
        this.field_2_format_flags = fBold.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFCaps(boolean z4) {
        this.field_2_format_flags = fCaps.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFChsDiff(boolean z4) {
        this.field_33_Highlight = (short) fChsDiff.setBoolean(this.field_33_Highlight, z4);
    }

    public void setFDStrike(boolean z4) {
        this.field_3_format_flags1 = fDStrike.setBoolean(this.field_3_format_flags1, z4);
    }

    public void setFData(boolean z4) {
        this.field_2_format_flags = fData.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFDispFldRMark(byte b) {
        this.field_38_fDispFldRMark = b;
    }

    public void setFEmboss(boolean z4) {
        this.field_3_format_flags1 = fEmboss.setBoolean(this.field_3_format_flags1, z4);
    }

    public void setFFldVanish(boolean z4) {
        this.field_2_format_flags = fFldVanish.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFFtcAsciSym(boolean z4) {
        this.field_33_Highlight = (short) fFtcAsciSym.setBoolean(this.field_33_Highlight, z4);
    }

    public void setFHighlight(boolean z4) {
        this.field_33_Highlight = (short) fHighlight.setBoolean(this.field_33_Highlight, z4);
    }

    public void setFImprint(boolean z4) {
        this.field_3_format_flags1 = fImprint.setBoolean(this.field_3_format_flags1, z4);
    }

    public void setFItalic(boolean z4) {
        this.field_2_format_flags = fItalic.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFLowerCase(boolean z4) {
        this.field_2_format_flags = fLowerCase.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFMacChs(boolean z4) {
        this.field_33_Highlight = (short) fMacChs.setBoolean(this.field_33_Highlight, z4);
    }

    public void setFNavHighlight(boolean z4) {
        this.field_33_Highlight = (short) fNavHighlight.setBoolean(this.field_33_Highlight, z4);
    }

    public void setFObj(boolean z4) {
        this.field_2_format_flags = fObj.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFOle2(boolean z4) {
        this.field_2_format_flags = fOle2.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFOutline(boolean z4) {
        this.field_2_format_flags = fOutline.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFPropMark(short s9) {
        this.field_34_fPropMark = s9;
    }

    public void setFRMark(boolean z4) {
        this.field_2_format_flags = fRMark.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFRMarkDel(boolean z4) {
        this.field_2_format_flags = fRMarkDel.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFShadow(boolean z4) {
        this.field_2_format_flags = fShadow.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFSmallCaps(boolean z4) {
        this.field_2_format_flags = fSmallCaps.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFSpec(boolean z4) {
        this.field_2_format_flags = fSpec.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFStrike(boolean z4) {
        this.field_2_format_flags = fStrike.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFUsePgsuSettings(boolean z4) {
        this.field_3_format_flags1 = fUsePgsuSettings.setBoolean(this.field_3_format_flags1, z4);
    }

    public void setFVanish(boolean z4) {
        this.field_2_format_flags = fVanish.setBoolean(this.field_2_format_flags, z4);
    }

    public void setFcObj(int i10) {
        this.field_18_fcObj = i10;
    }

    public void setFcPic(int i10) {
        this.field_17_fcPic = i10;
    }

    public void setFormat_flags(int i10) {
        this.field_2_format_flags = i10;
    }

    public void setFormat_flags1(int i10) {
        this.field_3_format_flags1 = i10;
    }

    public void setFtcAscii(int i10) {
        this.field_4_ftcAscii = i10;
    }

    public void setFtcFE(int i10) {
        this.field_5_ftcFE = i10;
    }

    public void setFtcOther(int i10) {
        this.field_6_ftcOther = i10;
    }

    public void setFtcSym(int i10) {
        this.field_26_ftcSym = i10;
    }

    public void setHighlight(short s9) {
        this.field_33_Highlight = s9;
    }

    public void setHps(int i10) {
        this.field_7_hps = i10;
    }

    public void setHpsKern(int i10) {
        this.field_32_hpsKern = i10;
    }

    public void setHpsPos(int i10) {
        this.field_12_hpsPos = i10;
    }

    public void setIbstDispFldRMark(int i10) {
        this.field_39_ibstDispFldRMark = i10;
    }

    public void setIbstPropRMark(int i10) {
        this.field_35_ibstPropRMark = i10;
    }

    public void setIbstRMark(int i10) {
        this.field_20_ibstRMark = i10;
    }

    public void setIbstRMarkDel(int i10) {
        this.field_21_ibstRMarkDel = i10;
    }

    public void setIco(byte b) {
        this.field_11_ico = b;
    }

    public void setIcoHighlight(byte b) {
        this.field_33_Highlight = (short) icoHighlight.setValue(this.field_33_Highlight, b);
    }

    public void setIdctHint(byte b) {
        this.field_15_idctHint = b;
    }

    public void setIdslRMReason(int i10) {
        this.field_28_idslRMReason = i10;
    }

    public void setIdslReasonDel(int i10) {
        this.field_29_idslReasonDel = i10;
    }

    public void setIss(byte b) {
        this.field_9_iss = b;
    }

    public void setIstd(int i10) {
        this.field_24_istd = i10;
    }

    public void setKcd(byte b) {
        this.field_33_Highlight = (short) kcd.setValue(this.field_33_Highlight, b);
    }

    public void setKul(byte b) {
        this.field_10_kul = b;
    }

    public void setLTagObj(int i10) {
        this.field_19_lTagObj = i10;
    }

    public void setLidDefault(int i10) {
        this.field_13_lidDefault = i10;
    }

    public void setLidFE(int i10) {
        this.field_14_lidFE = i10;
    }

    public void setSfxtText(byte b) {
        this.field_37_sfxtText = b;
    }

    public void setShd(int i10) {
        this.field_42_shd = i10;
    }

    public void setWCharScale(int i10) {
        this.field_16_wCharScale = i10;
    }

    public void setXchSym(int i10) {
        this.field_27_xchSym = i10;
    }

    public void setXstDispFldRMark(byte[] bArr) {
        this.field_41_xstDispFldRMark = bArr;
    }

    public void setYsr(byte b) {
        this.field_30_ysr = b;
    }
}
