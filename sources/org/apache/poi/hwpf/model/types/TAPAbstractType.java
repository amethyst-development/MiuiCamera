package org.apache.poi.hwpf.model.types;

import androidx.core.view.ViewCompat;
import org.apache.poi.hwpf.usermodel.BorderCode;
import org.apache.poi.hwpf.usermodel.ShadingDescriptor;
import org.apache.poi.hwpf.usermodel.TableAutoformatLookSpecifier;
import org.apache.poi.hwpf.usermodel.TableCellDescriptor;
import org.apache.poi.util.BitField;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public abstract class TAPAbstractType {
    protected short field_10_wWidthIndent;
    protected short field_11_wWidthBefore;
    protected short field_12_wWidthAfter;
    protected int field_13_widthAndFitsFlags;
    protected int field_14_dxaAbs;
    protected int field_15_dyaAbs;
    protected int field_16_dxaFromText;
    protected int field_17_dyaFromText;
    protected int field_18_dxaFromTextRight;
    protected int field_19_dyaFromTextBottom;
    protected short field_1_istd;
    protected byte field_20_fBiDi;
    protected byte field_21_fRTL;
    protected byte field_22_fNoAllowOverlap;
    protected byte field_23_fSpare;
    protected int field_24_grpfTap;
    protected int field_25_internalFlags;
    protected short field_26_itcMac;
    protected int field_27_dxaAdjust;
    protected int field_28_dxaWebView;
    protected int field_29_dxaRTEWrapWidth;
    protected short field_2_jc;
    protected int field_30_dxaColWidthWwd;
    protected short field_31_pctWwd;
    protected int field_32_viewFlags;
    protected int field_3_dxaGapHalf;
    protected short field_42_wCellPaddingDefaultTop;
    protected short field_43_wCellPaddingDefaultLeft;
    protected short field_44_wCellPaddingDefaultBottom;
    protected short field_45_wCellPaddingDefaultRight;
    protected byte field_46_ftsCellPaddingDefaultTop;
    protected byte field_47_ftsCellPaddingDefaultLeft;
    protected byte field_48_ftsCellPaddingDefaultBottom;
    protected byte field_49_ftsCellPaddingDefaultRight;
    protected int field_4_dyaRowHeight;
    protected short field_50_wCellSpacingDefaultTop;
    protected short field_51_wCellSpacingDefaultLeft;
    protected short field_52_wCellSpacingDefaultBottom;
    protected short field_53_wCellSpacingDefaultRight;
    protected byte field_54_ftsCellSpacingDefaultTop;
    protected byte field_55_ftsCellSpacingDefaultLeft;
    protected byte field_56_ftsCellSpacingDefaultBottom;
    protected byte field_57_ftsCellSpacingDefaultRight;
    protected short field_58_wCellPaddingOuterTop;
    protected short field_59_wCellPaddingOuterLeft;
    protected boolean field_5_fCantSplit;
    protected short field_60_wCellPaddingOuterBottom;
    protected short field_61_wCellPaddingOuterRight;
    protected byte field_62_ftsCellPaddingOuterTop;
    protected byte field_63_ftsCellPaddingOuterLeft;
    protected byte field_64_ftsCellPaddingOuterBottom;
    protected byte field_65_ftsCellPaddingOuterRight;
    protected short field_66_wCellSpacingOuterTop;
    protected short field_67_wCellSpacingOuterLeft;
    protected short field_68_wCellSpacingOuterBottom;
    protected short field_69_wCellSpacingOuterRight;
    protected boolean field_6_fCantSplit90;
    protected byte field_70_ftsCellSpacingOuterTop;
    protected byte field_71_ftsCellSpacingOuterLeft;
    protected byte field_72_ftsCellSpacingOuterBottom;
    protected byte field_73_ftsCellSpacingOuterRight;
    protected byte field_76_fPropRMark;
    protected byte field_77_fHasOldProps;
    protected short field_78_cHorzBands;
    protected short field_79_cVertBands;
    protected boolean field_7_fTableHeader;
    protected short field_9_wWidth;
    private static BitField fAutofit = new BitField(1);
    private static BitField fKeepFollow = new BitField(2);
    private static BitField ftsWidth = new BitField(28);
    private static BitField ftsWidthIndent = new BitField(224);
    private static BitField ftsWidthBefore = new BitField(1792);
    private static BitField ftsWidthAfter = new BitField(14336);
    private static BitField fNeverBeenAutofit = new BitField(16384);
    private static BitField fInvalAutofit = new BitField(32768);
    private static BitField widthAndFitsFlags_empty1 = new BitField(458752);
    private static BitField fVert = new BitField(524288);
    private static BitField pcVert = new BitField(3145728);
    private static BitField pcHorz = new BitField(12582912);
    private static BitField widthAndFitsFlags_empty2 = new BitField(ViewCompat.MEASURED_STATE_MASK);
    private static BitField fFirstRow = new BitField(1);
    private static BitField fLastRow = new BitField(2);
    private static BitField fOutline = new BitField(4);
    private static BitField fOrigWordTableRules = new BitField(8);
    private static BitField fCellSpacing = new BitField(16);
    private static BitField grpfTap_unused = new BitField(65504);
    private static BitField fWrapToWwd = new BitField(1);
    private static BitField fNotPageView = new BitField(2);
    private static BitField viewFlags_unused1 = new BitField(4);
    private static BitField fWebView = new BitField(8);
    private static BitField fAdjusted = new BitField(16);
    private static BitField viewFlags_unused2 = new BitField(65504);
    protected TableAutoformatLookSpecifier field_8_tlp = new TableAutoformatLookSpecifier();
    protected short[] field_33_rgdxaCenter = new short[0];
    protected short[] field_34_rgdxaCenterPrint = new short[0];
    protected ShadingDescriptor field_35_shdTable = new ShadingDescriptor();
    protected BorderCode field_36_brcBottom = new BorderCode();
    protected BorderCode field_37_brcTop = new BorderCode();
    protected BorderCode field_38_brcLeft = new BorderCode();
    protected BorderCode field_39_brcRight = new BorderCode();
    protected BorderCode field_40_brcVertical = new BorderCode();
    protected BorderCode field_41_brcHorizontal = new BorderCode();
    protected TableCellDescriptor[] field_74_rgtc = new TableCellDescriptor[0];
    protected ShadingDescriptor[] field_75_rgshd = new ShadingDescriptor[0];
    protected BorderCode field_80_rgbrcInsideDefault_0 = new BorderCode();
    protected BorderCode field_81_rgbrcInsideDefault_1 = new BorderCode();

    @Internal
    public BorderCode getBrcBottom() {
        return this.field_36_brcBottom;
    }

    @Internal
    public BorderCode getBrcHorizontal() {
        return this.field_41_brcHorizontal;
    }

    @Internal
    public BorderCode getBrcLeft() {
        return this.field_38_brcLeft;
    }

    @Internal
    public BorderCode getBrcRight() {
        return this.field_39_brcRight;
    }

    @Internal
    public BorderCode getBrcTop() {
        return this.field_37_brcTop;
    }

    @Internal
    public BorderCode getBrcVertical() {
        return this.field_40_brcVertical;
    }

    @Internal
    public short getCHorzBands() {
        return this.field_78_cHorzBands;
    }

    @Internal
    public short getCVertBands() {
        return this.field_79_cVertBands;
    }

    @Internal
    public int getDxaAbs() {
        return this.field_14_dxaAbs;
    }

    @Internal
    public int getDxaAdjust() {
        return this.field_27_dxaAdjust;
    }

    @Internal
    public int getDxaColWidthWwd() {
        return this.field_30_dxaColWidthWwd;
    }

    @Internal
    public int getDxaFromText() {
        return this.field_16_dxaFromText;
    }

    @Internal
    public int getDxaFromTextRight() {
        return this.field_18_dxaFromTextRight;
    }

    @Internal
    public int getDxaGapHalf() {
        return this.field_3_dxaGapHalf;
    }

    @Internal
    public int getDxaRTEWrapWidth() {
        return this.field_29_dxaRTEWrapWidth;
    }

    @Internal
    public int getDxaWebView() {
        return this.field_28_dxaWebView;
    }

    @Internal
    public int getDyaAbs() {
        return this.field_15_dyaAbs;
    }

    @Internal
    public int getDyaFromText() {
        return this.field_17_dyaFromText;
    }

    @Internal
    public int getDyaFromTextBottom() {
        return this.field_19_dyaFromTextBottom;
    }

    @Internal
    public int getDyaRowHeight() {
        return this.field_4_dyaRowHeight;
    }

    @Internal
    public byte getFBiDi() {
        return this.field_20_fBiDi;
    }

    @Internal
    public boolean getFCantSplit() {
        return this.field_5_fCantSplit;
    }

    @Internal
    public boolean getFCantSplit90() {
        return this.field_6_fCantSplit90;
    }

    @Internal
    public byte getFHasOldProps() {
        return this.field_77_fHasOldProps;
    }

    @Internal
    public byte getFNoAllowOverlap() {
        return this.field_22_fNoAllowOverlap;
    }

    @Internal
    public byte getFPropRMark() {
        return this.field_76_fPropRMark;
    }

    @Internal
    public byte getFRTL() {
        return this.field_21_fRTL;
    }

    @Internal
    public byte getFSpare() {
        return this.field_23_fSpare;
    }

    @Internal
    public boolean getFTableHeader() {
        return this.field_7_fTableHeader;
    }

    @Internal
    public byte getFtsCellPaddingDefaultBottom() {
        return this.field_48_ftsCellPaddingDefaultBottom;
    }

    @Internal
    public byte getFtsCellPaddingDefaultLeft() {
        return this.field_47_ftsCellPaddingDefaultLeft;
    }

    @Internal
    public byte getFtsCellPaddingDefaultRight() {
        return this.field_49_ftsCellPaddingDefaultRight;
    }

    @Internal
    public byte getFtsCellPaddingDefaultTop() {
        return this.field_46_ftsCellPaddingDefaultTop;
    }

    @Internal
    public byte getFtsCellPaddingOuterBottom() {
        return this.field_64_ftsCellPaddingOuterBottom;
    }

    @Internal
    public byte getFtsCellPaddingOuterLeft() {
        return this.field_63_ftsCellPaddingOuterLeft;
    }

    @Internal
    public byte getFtsCellPaddingOuterRight() {
        return this.field_65_ftsCellPaddingOuterRight;
    }

    @Internal
    public byte getFtsCellPaddingOuterTop() {
        return this.field_62_ftsCellPaddingOuterTop;
    }

    @Internal
    public byte getFtsCellSpacingDefaultBottom() {
        return this.field_56_ftsCellSpacingDefaultBottom;
    }

    @Internal
    public byte getFtsCellSpacingDefaultLeft() {
        return this.field_55_ftsCellSpacingDefaultLeft;
    }

    @Internal
    public byte getFtsCellSpacingDefaultRight() {
        return this.field_57_ftsCellSpacingDefaultRight;
    }

    @Internal
    public byte getFtsCellSpacingDefaultTop() {
        return this.field_54_ftsCellSpacingDefaultTop;
    }

    @Internal
    public byte getFtsCellSpacingOuterBottom() {
        return this.field_72_ftsCellSpacingOuterBottom;
    }

    @Internal
    public byte getFtsCellSpacingOuterLeft() {
        return this.field_71_ftsCellSpacingOuterLeft;
    }

    @Internal
    public byte getFtsCellSpacingOuterRight() {
        return this.field_73_ftsCellSpacingOuterRight;
    }

    @Internal
    public byte getFtsCellSpacingOuterTop() {
        return this.field_70_ftsCellSpacingOuterTop;
    }

    @Internal
    public byte getFtsWidth() {
        return (byte) ftsWidth.getValue(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public byte getFtsWidthAfter() {
        return (byte) ftsWidthAfter.getValue(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public byte getFtsWidthBefore() {
        return (byte) ftsWidthBefore.getValue(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public byte getFtsWidthIndent() {
        return (byte) ftsWidthIndent.getValue(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public int getGrpfTap() {
        return this.field_24_grpfTap;
    }

    @Internal
    public short getGrpfTap_unused() {
        return (short) grpfTap_unused.getValue(this.field_25_internalFlags);
    }

    @Internal
    public int getInternalFlags() {
        return this.field_25_internalFlags;
    }

    @Internal
    public short getIstd() {
        return this.field_1_istd;
    }

    @Internal
    public short getItcMac() {
        return this.field_26_itcMac;
    }

    @Internal
    public short getJc() {
        return this.field_2_jc;
    }

    @Internal
    public byte getPcHorz() {
        return (byte) pcHorz.getValue(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public byte getPcVert() {
        return (byte) pcVert.getValue(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public short getPctWwd() {
        return this.field_31_pctWwd;
    }

    @Internal
    public BorderCode getRgbrcInsideDefault_0() {
        return this.field_80_rgbrcInsideDefault_0;
    }

    @Internal
    public BorderCode getRgbrcInsideDefault_1() {
        return this.field_81_rgbrcInsideDefault_1;
    }

    @Internal
    public short[] getRgdxaCenter() {
        return this.field_33_rgdxaCenter;
    }

    @Internal
    public short[] getRgdxaCenterPrint() {
        return this.field_34_rgdxaCenterPrint;
    }

    @Internal
    public ShadingDescriptor[] getRgshd() {
        return this.field_75_rgshd;
    }

    @Internal
    public TableCellDescriptor[] getRgtc() {
        return this.field_74_rgtc;
    }

    @Internal
    public ShadingDescriptor getShdTable() {
        return this.field_35_shdTable;
    }

    @Internal
    public TableAutoformatLookSpecifier getTlp() {
        return this.field_8_tlp;
    }

    @Internal
    public int getViewFlags() {
        return this.field_32_viewFlags;
    }

    @Internal
    public short getViewFlags_unused2() {
        return (short) viewFlags_unused2.getValue(this.field_32_viewFlags);
    }

    @Internal
    public short getWCellPaddingDefaultBottom() {
        return this.field_44_wCellPaddingDefaultBottom;
    }

    @Internal
    public short getWCellPaddingDefaultLeft() {
        return this.field_43_wCellPaddingDefaultLeft;
    }

    @Internal
    public short getWCellPaddingDefaultRight() {
        return this.field_45_wCellPaddingDefaultRight;
    }

    @Internal
    public short getWCellPaddingDefaultTop() {
        return this.field_42_wCellPaddingDefaultTop;
    }

    @Internal
    public short getWCellPaddingOuterBottom() {
        return this.field_60_wCellPaddingOuterBottom;
    }

    @Internal
    public short getWCellPaddingOuterLeft() {
        return this.field_59_wCellPaddingOuterLeft;
    }

    @Internal
    public short getWCellPaddingOuterRight() {
        return this.field_61_wCellPaddingOuterRight;
    }

    @Internal
    public short getWCellPaddingOuterTop() {
        return this.field_58_wCellPaddingOuterTop;
    }

    @Internal
    public short getWCellSpacingDefaultBottom() {
        return this.field_52_wCellSpacingDefaultBottom;
    }

    @Internal
    public short getWCellSpacingDefaultLeft() {
        return this.field_51_wCellSpacingDefaultLeft;
    }

    @Internal
    public short getWCellSpacingDefaultRight() {
        return this.field_53_wCellSpacingDefaultRight;
    }

    @Internal
    public short getWCellSpacingDefaultTop() {
        return this.field_50_wCellSpacingDefaultTop;
    }

    @Internal
    public short getWCellSpacingOuterBottom() {
        return this.field_68_wCellSpacingOuterBottom;
    }

    @Internal
    public short getWCellSpacingOuterLeft() {
        return this.field_67_wCellSpacingOuterLeft;
    }

    @Internal
    public short getWCellSpacingOuterRight() {
        return this.field_69_wCellSpacingOuterRight;
    }

    @Internal
    public short getWCellSpacingOuterTop() {
        return this.field_66_wCellSpacingOuterTop;
    }

    @Internal
    public short getWWidth() {
        return this.field_9_wWidth;
    }

    @Internal
    public short getWWidthAfter() {
        return this.field_12_wWidthAfter;
    }

    @Internal
    public short getWWidthBefore() {
        return this.field_11_wWidthBefore;
    }

    @Internal
    public short getWWidthIndent() {
        return this.field_10_wWidthIndent;
    }

    @Internal
    public int getWidthAndFitsFlags() {
        return this.field_13_widthAndFitsFlags;
    }

    @Internal
    public byte getWidthAndFitsFlags_empty1() {
        return (byte) widthAndFitsFlags_empty1.getValue(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public short getWidthAndFitsFlags_empty2() {
        return (short) widthAndFitsFlags_empty2.getValue(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public boolean isFAdjusted() {
        return fAdjusted.isSet(this.field_32_viewFlags);
    }

    @Internal
    public boolean isFAutofit() {
        return fAutofit.isSet(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public boolean isFCellSpacing() {
        return fCellSpacing.isSet(this.field_25_internalFlags);
    }

    @Internal
    public boolean isFFirstRow() {
        return fFirstRow.isSet(this.field_25_internalFlags);
    }

    @Internal
    public boolean isFInvalAutofit() {
        return fInvalAutofit.isSet(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public boolean isFKeepFollow() {
        return fKeepFollow.isSet(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public boolean isFLastRow() {
        return fLastRow.isSet(this.field_25_internalFlags);
    }

    @Internal
    public boolean isFNeverBeenAutofit() {
        return fNeverBeenAutofit.isSet(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public boolean isFNotPageView() {
        return fNotPageView.isSet(this.field_32_viewFlags);
    }

    @Internal
    public boolean isFOrigWordTableRules() {
        return fOrigWordTableRules.isSet(this.field_25_internalFlags);
    }

    @Internal
    public boolean isFOutline() {
        return fOutline.isSet(this.field_25_internalFlags);
    }

    @Internal
    public boolean isFVert() {
        return fVert.isSet(this.field_13_widthAndFitsFlags);
    }

    @Internal
    public boolean isFWebView() {
        return fWebView.isSet(this.field_32_viewFlags);
    }

    @Internal
    public boolean isFWrapToWwd() {
        return fWrapToWwd.isSet(this.field_32_viewFlags);
    }

    @Internal
    public boolean isViewFlags_unused1() {
        return viewFlags_unused1.isSet(this.field_32_viewFlags);
    }

    @Internal
    public void setBrcBottom(BorderCode borderCode) {
        this.field_36_brcBottom = borderCode;
    }

    @Internal
    public void setBrcHorizontal(BorderCode borderCode) {
        this.field_41_brcHorizontal = borderCode;
    }

    @Internal
    public void setBrcLeft(BorderCode borderCode) {
        this.field_38_brcLeft = borderCode;
    }

    @Internal
    public void setBrcRight(BorderCode borderCode) {
        this.field_39_brcRight = borderCode;
    }

    @Internal
    public void setBrcTop(BorderCode borderCode) {
        this.field_37_brcTop = borderCode;
    }

    @Internal
    public void setBrcVertical(BorderCode borderCode) {
        this.field_40_brcVertical = borderCode;
    }

    @Internal
    public void setCHorzBands(short s9) {
        this.field_78_cHorzBands = s9;
    }

    @Internal
    public void setCVertBands(short s9) {
        this.field_79_cVertBands = s9;
    }

    @Internal
    public void setDxaAbs(int i10) {
        this.field_14_dxaAbs = i10;
    }

    @Internal
    public void setDxaAdjust(int i10) {
        this.field_27_dxaAdjust = i10;
    }

    @Internal
    public void setDxaColWidthWwd(int i10) {
        this.field_30_dxaColWidthWwd = i10;
    }

    @Internal
    public void setDxaFromText(int i10) {
        this.field_16_dxaFromText = i10;
    }

    @Internal
    public void setDxaFromTextRight(int i10) {
        this.field_18_dxaFromTextRight = i10;
    }

    @Internal
    public void setDxaGapHalf(int i10) {
        this.field_3_dxaGapHalf = i10;
    }

    @Internal
    public void setDxaRTEWrapWidth(int i10) {
        this.field_29_dxaRTEWrapWidth = i10;
    }

    @Internal
    public void setDxaWebView(int i10) {
        this.field_28_dxaWebView = i10;
    }

    @Internal
    public void setDyaAbs(int i10) {
        this.field_15_dyaAbs = i10;
    }

    @Internal
    public void setDyaFromText(int i10) {
        this.field_17_dyaFromText = i10;
    }

    @Internal
    public void setDyaFromTextBottom(int i10) {
        this.field_19_dyaFromTextBottom = i10;
    }

    @Internal
    public void setDyaRowHeight(int i10) {
        this.field_4_dyaRowHeight = i10;
    }

    @Internal
    public void setFAdjusted(boolean z4) {
        this.field_32_viewFlags = fAdjusted.setBoolean(this.field_32_viewFlags, z4);
    }

    @Internal
    public void setFAutofit(boolean z4) {
        this.field_13_widthAndFitsFlags = fAutofit.setBoolean(this.field_13_widthAndFitsFlags, z4);
    }

    @Internal
    public void setFBiDi(byte b) {
        this.field_20_fBiDi = b;
    }

    @Internal
    public void setFCantSplit(boolean z4) {
        this.field_5_fCantSplit = z4;
    }

    @Internal
    public void setFCantSplit90(boolean z4) {
        this.field_6_fCantSplit90 = z4;
    }

    @Internal
    public void setFCellSpacing(boolean z4) {
        this.field_25_internalFlags = fCellSpacing.setBoolean(this.field_25_internalFlags, z4);
    }

    @Internal
    public void setFFirstRow(boolean z4) {
        this.field_25_internalFlags = fFirstRow.setBoolean(this.field_25_internalFlags, z4);
    }

    @Internal
    public void setFHasOldProps(byte b) {
        this.field_77_fHasOldProps = b;
    }

    @Internal
    public void setFInvalAutofit(boolean z4) {
        this.field_13_widthAndFitsFlags = fInvalAutofit.setBoolean(this.field_13_widthAndFitsFlags, z4);
    }

    @Internal
    public void setFKeepFollow(boolean z4) {
        this.field_13_widthAndFitsFlags = fKeepFollow.setBoolean(this.field_13_widthAndFitsFlags, z4);
    }

    @Internal
    public void setFLastRow(boolean z4) {
        this.field_25_internalFlags = fLastRow.setBoolean(this.field_25_internalFlags, z4);
    }

    @Internal
    public void setFNeverBeenAutofit(boolean z4) {
        this.field_13_widthAndFitsFlags = fNeverBeenAutofit.setBoolean(this.field_13_widthAndFitsFlags, z4);
    }

    @Internal
    public void setFNoAllowOverlap(byte b) {
        this.field_22_fNoAllowOverlap = b;
    }

    @Internal
    public void setFNotPageView(boolean z4) {
        this.field_32_viewFlags = fNotPageView.setBoolean(this.field_32_viewFlags, z4);
    }

    @Internal
    public void setFOrigWordTableRules(boolean z4) {
        this.field_25_internalFlags = fOrigWordTableRules.setBoolean(this.field_25_internalFlags, z4);
    }

    @Internal
    public void setFOutline(boolean z4) {
        this.field_25_internalFlags = fOutline.setBoolean(this.field_25_internalFlags, z4);
    }

    @Internal
    public void setFPropRMark(byte b) {
        this.field_76_fPropRMark = b;
    }

    @Internal
    public void setFRTL(byte b) {
        this.field_21_fRTL = b;
    }

    @Internal
    public void setFSpare(byte b) {
        this.field_23_fSpare = b;
    }

    @Internal
    public void setFTableHeader(boolean z4) {
        this.field_7_fTableHeader = z4;
    }

    @Internal
    public void setFVert(boolean z4) {
        this.field_13_widthAndFitsFlags = fVert.setBoolean(this.field_13_widthAndFitsFlags, z4);
    }

    @Internal
    public void setFWebView(boolean z4) {
        this.field_32_viewFlags = fWebView.setBoolean(this.field_32_viewFlags, z4);
    }

    @Internal
    public void setFWrapToWwd(boolean z4) {
        this.field_32_viewFlags = fWrapToWwd.setBoolean(this.field_32_viewFlags, z4);
    }

    @Internal
    public void setFtsCellPaddingDefaultBottom(byte b) {
        this.field_48_ftsCellPaddingDefaultBottom = b;
    }

    @Internal
    public void setFtsCellPaddingDefaultLeft(byte b) {
        this.field_47_ftsCellPaddingDefaultLeft = b;
    }

    @Internal
    public void setFtsCellPaddingDefaultRight(byte b) {
        this.field_49_ftsCellPaddingDefaultRight = b;
    }

    @Internal
    public void setFtsCellPaddingDefaultTop(byte b) {
        this.field_46_ftsCellPaddingDefaultTop = b;
    }

    @Internal
    public void setFtsCellPaddingOuterBottom(byte b) {
        this.field_64_ftsCellPaddingOuterBottom = b;
    }

    @Internal
    public void setFtsCellPaddingOuterLeft(byte b) {
        this.field_63_ftsCellPaddingOuterLeft = b;
    }

    @Internal
    public void setFtsCellPaddingOuterRight(byte b) {
        this.field_65_ftsCellPaddingOuterRight = b;
    }

    @Internal
    public void setFtsCellPaddingOuterTop(byte b) {
        this.field_62_ftsCellPaddingOuterTop = b;
    }

    @Internal
    public void setFtsCellSpacingDefaultBottom(byte b) {
        this.field_56_ftsCellSpacingDefaultBottom = b;
    }

    @Internal
    public void setFtsCellSpacingDefaultLeft(byte b) {
        this.field_55_ftsCellSpacingDefaultLeft = b;
    }

    @Internal
    public void setFtsCellSpacingDefaultRight(byte b) {
        this.field_57_ftsCellSpacingDefaultRight = b;
    }

    @Internal
    public void setFtsCellSpacingDefaultTop(byte b) {
        this.field_54_ftsCellSpacingDefaultTop = b;
    }

    @Internal
    public void setFtsCellSpacingOuterBottom(byte b) {
        this.field_72_ftsCellSpacingOuterBottom = b;
    }

    @Internal
    public void setFtsCellSpacingOuterLeft(byte b) {
        this.field_71_ftsCellSpacingOuterLeft = b;
    }

    @Internal
    public void setFtsCellSpacingOuterRight(byte b) {
        this.field_73_ftsCellSpacingOuterRight = b;
    }

    @Internal
    public void setFtsCellSpacingOuterTop(byte b) {
        this.field_70_ftsCellSpacingOuterTop = b;
    }

    @Internal
    public void setFtsWidth(byte b) {
        this.field_13_widthAndFitsFlags = ftsWidth.setValue(this.field_13_widthAndFitsFlags, b);
    }

    @Internal
    public void setFtsWidthAfter(byte b) {
        this.field_13_widthAndFitsFlags = ftsWidthAfter.setValue(this.field_13_widthAndFitsFlags, b);
    }

    @Internal
    public void setFtsWidthBefore(byte b) {
        this.field_13_widthAndFitsFlags = ftsWidthBefore.setValue(this.field_13_widthAndFitsFlags, b);
    }

    @Internal
    public void setFtsWidthIndent(byte b) {
        this.field_13_widthAndFitsFlags = ftsWidthIndent.setValue(this.field_13_widthAndFitsFlags, b);
    }

    @Internal
    public void setGrpfTap(int i10) {
        this.field_24_grpfTap = i10;
    }

    @Internal
    public void setGrpfTap_unused(short s9) {
        this.field_25_internalFlags = grpfTap_unused.setValue(this.field_25_internalFlags, s9);
    }

    @Internal
    public void setInternalFlags(int i10) {
        this.field_25_internalFlags = i10;
    }

    @Internal
    public void setIstd(short s9) {
        this.field_1_istd = s9;
    }

    @Internal
    public void setItcMac(short s9) {
        this.field_26_itcMac = s9;
    }

    @Internal
    public void setJc(short s9) {
        this.field_2_jc = s9;
    }

    @Internal
    public void setPcHorz(byte b) {
        this.field_13_widthAndFitsFlags = pcHorz.setValue(this.field_13_widthAndFitsFlags, b);
    }

    @Internal
    public void setPcVert(byte b) {
        this.field_13_widthAndFitsFlags = pcVert.setValue(this.field_13_widthAndFitsFlags, b);
    }

    @Internal
    public void setPctWwd(short s9) {
        this.field_31_pctWwd = s9;
    }

    @Internal
    public void setRgbrcInsideDefault_0(BorderCode borderCode) {
        this.field_80_rgbrcInsideDefault_0 = borderCode;
    }

    @Internal
    public void setRgbrcInsideDefault_1(BorderCode borderCode) {
        this.field_81_rgbrcInsideDefault_1 = borderCode;
    }

    @Internal
    public void setRgdxaCenter(short[] sArr) {
        this.field_33_rgdxaCenter = sArr;
    }

    @Internal
    public void setRgdxaCenterPrint(short[] sArr) {
        this.field_34_rgdxaCenterPrint = sArr;
    }

    @Internal
    public void setRgshd(ShadingDescriptor[] shadingDescriptorArr) {
        this.field_75_rgshd = shadingDescriptorArr;
    }

    @Internal
    public void setRgtc(TableCellDescriptor[] tableCellDescriptorArr) {
        this.field_74_rgtc = tableCellDescriptorArr;
    }

    @Internal
    public void setShdTable(ShadingDescriptor shadingDescriptor) {
        this.field_35_shdTable = shadingDescriptor;
    }

    @Internal
    public void setTlp(TableAutoformatLookSpecifier tableAutoformatLookSpecifier) {
        this.field_8_tlp = tableAutoformatLookSpecifier;
    }

    @Internal
    public void setViewFlags(int i10) {
        this.field_32_viewFlags = i10;
    }

    @Internal
    public void setViewFlags_unused1(boolean z4) {
        this.field_32_viewFlags = viewFlags_unused1.setBoolean(this.field_32_viewFlags, z4);
    }

    @Internal
    public void setViewFlags_unused2(short s9) {
        this.field_32_viewFlags = viewFlags_unused2.setValue(this.field_32_viewFlags, s9);
    }

    @Internal
    public void setWCellPaddingDefaultBottom(short s9) {
        this.field_44_wCellPaddingDefaultBottom = s9;
    }

    @Internal
    public void setWCellPaddingDefaultLeft(short s9) {
        this.field_43_wCellPaddingDefaultLeft = s9;
    }

    @Internal
    public void setWCellPaddingDefaultRight(short s9) {
        this.field_45_wCellPaddingDefaultRight = s9;
    }

    @Internal
    public void setWCellPaddingDefaultTop(short s9) {
        this.field_42_wCellPaddingDefaultTop = s9;
    }

    @Internal
    public void setWCellPaddingOuterBottom(short s9) {
        this.field_60_wCellPaddingOuterBottom = s9;
    }

    @Internal
    public void setWCellPaddingOuterLeft(short s9) {
        this.field_59_wCellPaddingOuterLeft = s9;
    }

    @Internal
    public void setWCellPaddingOuterRight(short s9) {
        this.field_61_wCellPaddingOuterRight = s9;
    }

    @Internal
    public void setWCellPaddingOuterTop(short s9) {
        this.field_58_wCellPaddingOuterTop = s9;
    }

    @Internal
    public void setWCellSpacingDefaultBottom(short s9) {
        this.field_52_wCellSpacingDefaultBottom = s9;
    }

    @Internal
    public void setWCellSpacingDefaultLeft(short s9) {
        this.field_51_wCellSpacingDefaultLeft = s9;
    }

    @Internal
    public void setWCellSpacingDefaultRight(short s9) {
        this.field_53_wCellSpacingDefaultRight = s9;
    }

    @Internal
    public void setWCellSpacingDefaultTop(short s9) {
        this.field_50_wCellSpacingDefaultTop = s9;
    }

    @Internal
    public void setWCellSpacingOuterBottom(short s9) {
        this.field_68_wCellSpacingOuterBottom = s9;
    }

    @Internal
    public void setWCellSpacingOuterLeft(short s9) {
        this.field_67_wCellSpacingOuterLeft = s9;
    }

    @Internal
    public void setWCellSpacingOuterRight(short s9) {
        this.field_69_wCellSpacingOuterRight = s9;
    }

    @Internal
    public void setWCellSpacingOuterTop(short s9) {
        this.field_66_wCellSpacingOuterTop = s9;
    }

    @Internal
    public void setWWidth(short s9) {
        this.field_9_wWidth = s9;
    }

    @Internal
    public void setWWidthAfter(short s9) {
        this.field_12_wWidthAfter = s9;
    }

    @Internal
    public void setWWidthBefore(short s9) {
        this.field_11_wWidthBefore = s9;
    }

    @Internal
    public void setWWidthIndent(short s9) {
        this.field_10_wWidthIndent = s9;
    }

    @Internal
    public void setWidthAndFitsFlags(int i10) {
        this.field_13_widthAndFitsFlags = i10;
    }

    @Internal
    public void setWidthAndFitsFlags_empty1(byte b) {
        this.field_13_widthAndFitsFlags = widthAndFitsFlags_empty1.setValue(this.field_13_widthAndFitsFlags, b);
    }

    @Internal
    public void setWidthAndFitsFlags_empty2(short s9) {
        this.field_13_widthAndFitsFlags = widthAndFitsFlags_empty2.setValue(this.field_13_widthAndFitsFlags, s9);
    }

    public String toString() {
        return "[TAP]\n    .istd                 =  (" + ((int) getIstd()) + " )\n    .jc                   =  (" + ((int) getJc()) + " )\n    .dxaGapHalf           =  (" + getDxaGapHalf() + " )\n    .dyaRowHeight         =  (" + getDyaRowHeight() + " )\n    .fCantSplit           =  (" + getFCantSplit() + " )\n    .fCantSplit90         =  (" + getFCantSplit90() + " )\n    .fTableHeader         =  (" + getFTableHeader() + " )\n    .tlp                  =  (" + getTlp() + " )\n    .wWidth               =  (" + ((int) getWWidth()) + " )\n    .wWidthIndent         =  (" + ((int) getWWidthIndent()) + " )\n    .wWidthBefore         =  (" + ((int) getWWidthBefore()) + " )\n    .wWidthAfter          =  (" + ((int) getWWidthAfter()) + " )\n    .widthAndFitsFlags    =  (" + getWidthAndFitsFlags() + " )\n         .fAutofit                 = " + isFAutofit() + "\n         .fKeepFollow              = " + isFKeepFollow() + "\n         .ftsWidth                 = " + ((int) getFtsWidth()) + "\n         .ftsWidthIndent           = " + ((int) getFtsWidthIndent()) + "\n         .ftsWidthBefore           = " + ((int) getFtsWidthBefore()) + "\n         .ftsWidthAfter            = " + ((int) getFtsWidthAfter()) + "\n         .fNeverBeenAutofit        = " + isFNeverBeenAutofit() + "\n         .fInvalAutofit            = " + isFInvalAutofit() + "\n         .widthAndFitsFlags_empty1     = " + ((int) getWidthAndFitsFlags_empty1()) + "\n         .fVert                    = " + isFVert() + "\n         .pcVert                   = " + ((int) getPcVert()) + "\n         .pcHorz                   = " + ((int) getPcHorz()) + "\n         .widthAndFitsFlags_empty2     = " + ((int) getWidthAndFitsFlags_empty2()) + "\n    .dxaAbs               =  (" + getDxaAbs() + " )\n    .dyaAbs               =  (" + getDyaAbs() + " )\n    .dxaFromText          =  (" + getDxaFromText() + " )\n    .dyaFromText          =  (" + getDyaFromText() + " )\n    .dxaFromTextRight     =  (" + getDxaFromTextRight() + " )\n    .dyaFromTextBottom    =  (" + getDyaFromTextBottom() + " )\n    .fBiDi                =  (" + ((int) getFBiDi()) + " )\n    .fRTL                 =  (" + ((int) getFRTL()) + " )\n    .fNoAllowOverlap      =  (" + ((int) getFNoAllowOverlap()) + " )\n    .fSpare               =  (" + ((int) getFSpare()) + " )\n    .grpfTap              =  (" + getGrpfTap() + " )\n    .internalFlags        =  (" + getInternalFlags() + " )\n         .fFirstRow                = " + isFFirstRow() + "\n         .fLastRow                 = " + isFLastRow() + "\n         .fOutline                 = " + isFOutline() + "\n         .fOrigWordTableRules      = " + isFOrigWordTableRules() + "\n         .fCellSpacing             = " + isFCellSpacing() + "\n         .grpfTap_unused           = " + ((int) getGrpfTap_unused()) + "\n    .itcMac               =  (" + ((int) getItcMac()) + " )\n    .dxaAdjust            =  (" + getDxaAdjust() + " )\n    .dxaWebView           =  (" + getDxaWebView() + " )\n    .dxaRTEWrapWidth      =  (" + getDxaRTEWrapWidth() + " )\n    .dxaColWidthWwd       =  (" + getDxaColWidthWwd() + " )\n    .pctWwd               =  (" + ((int) getPctWwd()) + " )\n    .viewFlags            =  (" + getViewFlags() + " )\n         .fWrapToWwd               = " + isFWrapToWwd() + "\n         .fNotPageView             = " + isFNotPageView() + "\n         .viewFlags_unused1        = " + isViewFlags_unused1() + "\n         .fWebView                 = " + isFWebView() + "\n         .fAdjusted                = " + isFAdjusted() + "\n         .viewFlags_unused2        = " + ((int) getViewFlags_unused2()) + "\n    .rgdxaCenter          =  (" + getRgdxaCenter() + " )\n    .rgdxaCenterPrint     =  (" + getRgdxaCenterPrint() + " )\n    .shdTable             =  (" + getShdTable() + " )\n    .brcBottom            =  (" + getBrcBottom() + " )\n    .brcTop               =  (" + getBrcTop() + " )\n    .brcLeft              =  (" + getBrcLeft() + " )\n    .brcRight             =  (" + getBrcRight() + " )\n    .brcVertical          =  (" + getBrcVertical() + " )\n    .brcHorizontal        =  (" + getBrcHorizontal() + " )\n    .wCellPaddingDefaultTop =  (" + ((int) getWCellPaddingDefaultTop()) + " )\n    .wCellPaddingDefaultLeft =  (" + ((int) getWCellPaddingDefaultLeft()) + " )\n    .wCellPaddingDefaultBottom =  (" + ((int) getWCellPaddingDefaultBottom()) + " )\n    .wCellPaddingDefaultRight =  (" + ((int) getWCellPaddingDefaultRight()) + " )\n    .ftsCellPaddingDefaultTop =  (" + ((int) getFtsCellPaddingDefaultTop()) + " )\n    .ftsCellPaddingDefaultLeft =  (" + ((int) getFtsCellPaddingDefaultLeft()) + " )\n    .ftsCellPaddingDefaultBottom =  (" + ((int) getFtsCellPaddingDefaultBottom()) + " )\n    .ftsCellPaddingDefaultRight =  (" + ((int) getFtsCellPaddingDefaultRight()) + " )\n    .wCellSpacingDefaultTop =  (" + ((int) getWCellSpacingDefaultTop()) + " )\n    .wCellSpacingDefaultLeft =  (" + ((int) getWCellSpacingDefaultLeft()) + " )\n    .wCellSpacingDefaultBottom =  (" + ((int) getWCellSpacingDefaultBottom()) + " )\n    .wCellSpacingDefaultRight =  (" + ((int) getWCellSpacingDefaultRight()) + " )\n    .ftsCellSpacingDefaultTop =  (" + ((int) getFtsCellSpacingDefaultTop()) + " )\n    .ftsCellSpacingDefaultLeft =  (" + ((int) getFtsCellSpacingDefaultLeft()) + " )\n    .ftsCellSpacingDefaultBottom =  (" + ((int) getFtsCellSpacingDefaultBottom()) + " )\n    .ftsCellSpacingDefaultRight =  (" + ((int) getFtsCellSpacingDefaultRight()) + " )\n    .wCellPaddingOuterTop =  (" + ((int) getWCellPaddingOuterTop()) + " )\n    .wCellPaddingOuterLeft =  (" + ((int) getWCellPaddingOuterLeft()) + " )\n    .wCellPaddingOuterBottom =  (" + ((int) getWCellPaddingOuterBottom()) + " )\n    .wCellPaddingOuterRight =  (" + ((int) getWCellPaddingOuterRight()) + " )\n    .ftsCellPaddingOuterTop =  (" + ((int) getFtsCellPaddingOuterTop()) + " )\n    .ftsCellPaddingOuterLeft =  (" + ((int) getFtsCellPaddingOuterLeft()) + " )\n    .ftsCellPaddingOuterBottom =  (" + ((int) getFtsCellPaddingOuterBottom()) + " )\n    .ftsCellPaddingOuterRight =  (" + ((int) getFtsCellPaddingOuterRight()) + " )\n    .wCellSpacingOuterTop =  (" + ((int) getWCellSpacingOuterTop()) + " )\n    .wCellSpacingOuterLeft =  (" + ((int) getWCellSpacingOuterLeft()) + " )\n    .wCellSpacingOuterBottom =  (" + ((int) getWCellSpacingOuterBottom()) + " )\n    .wCellSpacingOuterRight =  (" + ((int) getWCellSpacingOuterRight()) + " )\n    .ftsCellSpacingOuterTop =  (" + ((int) getFtsCellSpacingOuterTop()) + " )\n    .ftsCellSpacingOuterLeft =  (" + ((int) getFtsCellSpacingOuterLeft()) + " )\n    .ftsCellSpacingOuterBottom =  (" + ((int) getFtsCellSpacingOuterBottom()) + " )\n    .ftsCellSpacingOuterRight =  (" + ((int) getFtsCellSpacingOuterRight()) + " )\n    .rgtc                 =  (" + getRgtc() + " )\n    .rgshd                =  (" + getRgshd() + " )\n    .fPropRMark           =  (" + ((int) getFPropRMark()) + " )\n    .fHasOldProps         =  (" + ((int) getFHasOldProps()) + " )\n    .cHorzBands           =  (" + ((int) getCHorzBands()) + " )\n    .cVertBands           =  (" + ((int) getCVertBands()) + " )\n    .rgbrcInsideDefault_0 =  (" + getRgbrcInsideDefault_0() + " )\n    .rgbrcInsideDefault_1 =  (" + getRgbrcInsideDefault_1() + " )\n[/TAP]\n";
    }
}
