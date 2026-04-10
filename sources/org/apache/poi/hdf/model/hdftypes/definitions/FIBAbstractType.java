package org.apache.poi.hdf.model.hdftypes.definitions;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.faceunity.core.camera.FUCameraConstants;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.source.rtsp.RtspMessageChannel;
import org.apache.poi.hdf.model.hdftypes.HDFType;
import org.apache.poi.hssf.record.UnknownRecord;
import org.apache.poi.util.BitField;
import org.apache.poi.util.BitFieldFactory;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class FIBAbstractType implements HDFType {
    private int field_100_fcPlcfbkl;
    private int field_101_lcbPlcfbkl;
    private int field_102_fcCmds;
    private int field_103_lcbCmds;
    private int field_104_fcPlcmcr;
    private int field_105_lcbPlcmcr;
    private int field_106_fcSttbfmcr;
    private int field_107_lcbSttbfmcr;
    private int field_108_fcPrDrvr;
    private int field_109_lcbPrDrvr;
    private short field_10_history;
    private int field_110_fcPrEnvPort;
    private int field_111_lcbPrEnvPort;
    private int field_112_fcPrEnvLand;
    private int field_113_lcbPrEnvLand;
    private int field_114_fcWss;
    private int field_115_lcbWss;
    private int field_116_fcDop;
    private int field_117_lcbDop;
    private int field_118_fcSttbfAssoc;
    private int field_119_lcbSttbfAssoc;
    private int field_11_chs;
    private int field_120_fcClx;
    private int field_121_lcbClx;
    private int field_122_fcPlcfpgdFtn;
    private int field_123_lcbPlcfpgdFtn;
    private int field_124_fcAutosaveSource;
    private int field_125_lcbAutosaveSource;
    private int field_126_fcGrpXstAtnOwners;
    private int field_127_lcbGrpXstAtnOwners;
    private int field_128_fcSttbfAtnbkmk;
    private int field_129_lcbSttbfAtnbkmk;
    private int field_12_chsTables;
    private int field_130_fcPlcdoaMom;
    private int field_131_lcbPlcdoaMom;
    private int field_132_fcPlcdoaHdr;
    private int field_133_lcbPlcdoaHdr;
    private int field_134_fcPlcspaMom;
    private int field_135_lcbPlcspaMom;
    private int field_136_fcPlcspaHdr;
    private int field_137_lcbPlcspaHdr;
    private int field_138_fcPlcfAtnbkf;
    private int field_139_lcbPlcfAtnbkf;
    private int field_13_fcMin;
    private int field_140_fcPlcfAtnbkl;
    private int field_141_lcbPlcfAtnbkl;
    private int field_142_fcPms;
    private int field_143_lcbPms;
    private int field_144_fcFormFldSttbs;
    private int field_145_lcbFormFldSttbs;
    private int field_146_fcPlcfendRef;
    private int field_147_lcbPlcfendRef;
    private int field_148_fcPlcfendTxt;
    private int field_149_lcbPlcfendTxt;
    private int field_14_fcMac;
    private int field_150_fcPlcffldEdn;
    private int field_151_lcbPlcffldEdn;
    private int field_152_fcPlcfpgdEdn;
    private int field_153_lcbPlcfpgdEdn;
    private int field_154_fcDggInfo;
    private int field_155_lcbDggInfo;
    private int field_156_fcSttbfRMark;
    private int field_157_lcbSttbfRMark;
    private int field_158_fcSttbCaption;
    private int field_159_lcbSttbCaption;
    private int field_15_csw;
    private int field_160_fcSttbAutoCaption;
    private int field_161_lcbSttbAutoCaption;
    private int field_162_fcPlcfwkb;
    private int field_163_lcbPlcfwkb;
    private int field_164_fcPlcfspl;
    private int field_165_lcbPlcfspl;
    private int field_166_fcPlcftxbxTxt;
    private int field_167_lcbPlcftxbxTxt;
    private int field_168_fcPlcffldTxbx;
    private int field_169_lcbPlcffldTxbx;
    private int field_16_wMagicCreated;
    private int field_170_fcPlcfhdrtxbxTxt;
    private int field_171_lcbPlcfhdrtxbxTxt;
    private int field_172_fcPlcffldHdrTxbx;
    private int field_173_lcbPlcffldHdrTxbx;
    private int field_174_fcStwUser;
    private int field_175_lcbStwUser;
    private int field_176_fcSttbttmbd;
    private int field_177_cbSttbttmbd;
    private int field_178_fcUnused;
    private int field_179_lcbUnused;
    private int field_17_wMagicRevised;
    private int field_180_fcPgdMother;
    private int field_181_lcbPgdMother;
    private int field_182_fcBkdMother;
    private int field_183_lcbBkdMother;
    private int field_184_fcPgdFtn;
    private int field_185_lcbPgdFtn;
    private int field_186_fcBkdFtn;
    private int field_187_lcbBkdFtn;
    private int field_188_fcPgdEdn;
    private int field_189_lcbPgdEdn;
    private int field_18_wMagicCreatedPrivate;
    private int field_190_fcBkdEdn;
    private int field_191_lcbBkdEdn;
    private int field_192_fcSttbfIntlFld;
    private int field_193_lcbSttbfIntlFld;
    private int field_194_fcRouteSlip;
    private int field_195_lcbRouteSlip;
    private int field_196_fcSttbSavedBy;
    private int field_197_lcbSttbSavedBy;
    private int field_198_fcSttbFnm;
    private int field_199_lcbSttbFnm;
    private int field_19_wMagicRevisedPrivate;
    private int field_1_wIdent;
    private int field_200_fcPlcfLst;
    private int field_201_lcbPlcfLst;
    private int field_202_fcPlfLfo;
    private int field_203_lcbPlfLfo;
    private int field_204_fcPlcftxbxBkd;
    private int field_205_lcbPlcftxbxBkd;
    private int field_206_fcPlcftxbxHdrBkd;
    private int field_207_lcbPlcftxbxHdrBkd;
    private int field_208_fcDocUndo;
    private int field_209_lcbDocUndo;
    private int field_20_pnFbpChpFirst_W6;
    private int field_210_fcRgbuse;
    private int field_211_lcbRgbuse;
    private int field_212_fcUsp;
    private int field_213_lcbUsp;
    private int field_214_fcUskf;
    private int field_215_lcbUskf;
    private int field_216_fcPlcupcRgbuse;
    private int field_217_lcbPlcupcRgbuse;
    private int field_218_fcPlcupcUsp;
    private int field_219_lcbPlcupcUsp;
    private int field_21_pnChpFirst_W6;
    private int field_220_fcSttbGlsyStyle;
    private int field_221_lcbSttbGlsyStyle;
    private int field_222_fcPlgosl;
    private int field_223_lcbPlgosl;
    private int field_224_fcPlcocx;
    private int field_225_lcbPlcocx;
    private int field_226_fcPlcfbteLvc;
    private int field_227_lcbPlcfbteLvc;
    private int field_228_dwLowDateTime;
    private int field_229_dwHighDateTime;
    private int field_22_cpnBteChp_W6;
    private int field_230_fcPlcflvc;
    private int field_231_lcbPlcflvc;
    private int field_232_fcPlcasumy;
    private int field_233_lcbPlcasumy;
    private int field_234_fcPlcfgram;
    private int field_235_lcbPlcfgram;
    private int field_236_fcSttbListNames;
    private int field_237_lcbSttbListNames;
    private int field_238_fcSttbfUssr;
    private int field_239_lcbSttbfUssr;
    private int field_23_pnFbpPapFirst_W6;
    private int field_24_pnPapFirst_W6;
    private int field_25_cpnBtePap_W6;
    private int field_26_pnFbpLvcFirst_W6;
    private int field_27_pnLvcFirst_W6;
    private int field_28_cpnBteLvc_W6;
    private int field_29_lidFE;
    private int field_2_nFib;
    private int field_30_clw;
    private int field_31_cbMac;
    private int field_32_lProductCreated;
    private int field_33_lProductRevised;
    private int field_34_ccpText;
    private int field_35_ccpFtn;
    private int field_36_ccpHdd;
    private int field_37_ccpMcr;
    private int field_38_ccpAtn;
    private int field_39_ccpEdn;
    private int field_3_nProduct;
    private int field_40_ccpTxbx;
    private int field_41_ccpHdrTxbx;
    private int field_42_pnFbpChpFirst;
    private int field_43_pnChpFirst;
    private int field_44_cpnBteChp;
    private int field_45_pnFbpPapFirst;
    private int field_46_pnPapFirst;
    private int field_47_cpnBtePap;
    private int field_48_pnFbpLvcFirst;
    private int field_49_pnLvcFirst;
    private int field_4_lid;
    private int field_50_cpnBteLvc;
    private int field_51_fcIslandFirst;
    private int field_52_fcIslandLim;
    private int field_53_cfclcb;
    private int field_54_fcStshfOrig;
    private int field_55_lcbStshfOrig;
    private int field_56_fcStshf;
    private int field_57_lcbStshf;
    private int field_58_fcPlcffndRef;
    private int field_59_lcbPlcffndRef;
    private int field_5_pnNext;
    private int field_60_fcPlcffndTxt;
    private int field_61_lcbPlcffndTxt;
    private int field_62_fcPlcfandRef;
    private int field_63_lcbPlcfandRef;
    private int field_64_fcPlcfandTxt;
    private int field_65_lcbPlcfandTxt;
    private int field_66_fcPlcfsed;
    private int field_67_lcbPlcfsed;
    private int field_68_fcPlcpad;
    private int field_69_lcbPlcpad;
    private short field_6_options;
    private int field_70_fcPlcfphe;
    private int field_71_lcbPlcfphe;
    private int field_72_fcSttbfglsy;
    private int field_73_lcbSttbfglsy;
    private int field_74_fcPlcfglsy;
    private int field_75_lcbPlcfglsy;
    private int field_76_fcPlcfhdd;
    private int field_77_lcbPlcfhdd;
    private int field_78_fcPlcfbteChpx;
    private int field_79_lcbPlcfbteChpx;
    private int field_7_nFibBack;
    private int field_80_fcPlcfbtePapx;
    private int field_81_lcbPlcfbtePapx;
    private int field_82_fcPlcfsea;
    private int field_83_lcbPlcfsea;
    private int field_84_fcSttbfffn;
    private int field_85_lcbSttbfffn;
    private int field_86_fcPlcffldMom;
    private int field_87_lcbPlcffldMom;
    private int field_88_fcPlcffldHdr;
    private int field_89_lcbPlcffldHdr;
    private int field_8_lKey;
    private int field_90_fcPlcffldFtn;
    private int field_91_lcbPlcffldFtn;
    private int field_92_fcPlcffldAtn;
    private int field_93_lcbPlcffldAtn;
    private int field_94_fcPlcffldMcr;
    private int field_95_lcbPlcffldMcr;
    private int field_96_fcSttbfbkmk;
    private int field_97_lcbSttbfbkmk;
    private int field_98_fcPlcfbkf;
    private int field_99_lcbPlcfbkf;
    private int field_9_envr;
    private static BitField fDot = BitFieldFactory.getInstance(1);
    private static BitField fGlsy = BitFieldFactory.getInstance(2);
    private static BitField fComplex = BitFieldFactory.getInstance(4);
    private static BitField fHasPic = BitFieldFactory.getInstance(8);
    private static BitField cQuickSaves = BitFieldFactory.getInstance(PsExtractor.VIDEO_STREAM_MASK);
    private static BitField fEncrypted = BitFieldFactory.getInstance(256);
    private static BitField fWhichTblStm = BitFieldFactory.getInstance(512);
    private static BitField fReadOnlyRecommended = BitFieldFactory.getInstance(1024);
    private static BitField fWriteReservation = BitFieldFactory.getInstance(2048);
    private static BitField fExtChar = BitFieldFactory.getInstance(4096);
    private static BitField fLoadOverride = BitFieldFactory.getInstance(8192);
    private static BitField fFarEast = BitFieldFactory.getInstance(16384);
    private static BitField fCrypto = BitFieldFactory.getInstance(32768);
    private static BitField fMac = BitFieldFactory.getInstance(1);
    private static BitField fEmptySpecial = BitFieldFactory.getInstance(2);
    private static BitField fLoadOverridePage = BitFieldFactory.getInstance(4);
    private static BitField fFutureSavedUndo = BitFieldFactory.getInstance(8);
    private static BitField fWord97Saved = BitFieldFactory.getInstance(16);
    private static BitField fSpare0 = BitFieldFactory.getInstance(254);

    public void fillFields(byte[] bArr, short s9, int i10) {
        this.field_1_wIdent = LittleEndian.getShort(bArr, i10);
        this.field_2_nFib = LittleEndian.getShort(bArr, i10 + 2);
        this.field_3_nProduct = LittleEndian.getShort(bArr, i10 + 4);
        this.field_4_lid = LittleEndian.getShort(bArr, i10 + 6);
        this.field_5_pnNext = LittleEndian.getShort(bArr, i10 + 8);
        this.field_6_options = LittleEndian.getShort(bArr, i10 + 10);
        this.field_7_nFibBack = LittleEndian.getShort(bArr, i10 + 12);
        this.field_8_lKey = LittleEndian.getShort(bArr, i10 + 14);
        this.field_9_envr = LittleEndian.getShort(bArr, i10 + 16);
        this.field_10_history = LittleEndian.getShort(bArr, i10 + 18);
        this.field_11_chs = LittleEndian.getShort(bArr, i10 + 20);
        this.field_12_chsTables = LittleEndian.getShort(bArr, i10 + 22);
        this.field_13_fcMin = LittleEndian.getInt(bArr, i10 + 24);
        this.field_14_fcMac = LittleEndian.getInt(bArr, i10 + 28);
        this.field_15_csw = LittleEndian.getShort(bArr, i10 + 32);
        this.field_16_wMagicCreated = LittleEndian.getShort(bArr, i10 + 34);
        this.field_17_wMagicRevised = LittleEndian.getShort(bArr, i10 + 36);
        this.field_18_wMagicCreatedPrivate = LittleEndian.getShort(bArr, i10 + 38);
        this.field_19_wMagicRevisedPrivate = LittleEndian.getShort(bArr, i10 + 40);
        this.field_20_pnFbpChpFirst_W6 = LittleEndian.getShort(bArr, i10 + 42);
        this.field_21_pnChpFirst_W6 = LittleEndian.getShort(bArr, i10 + 44);
        this.field_22_cpnBteChp_W6 = LittleEndian.getShort(bArr, i10 + 46);
        this.field_23_pnFbpPapFirst_W6 = LittleEndian.getShort(bArr, i10 + 48);
        this.field_24_pnPapFirst_W6 = LittleEndian.getShort(bArr, i10 + 50);
        this.field_25_cpnBtePap_W6 = LittleEndian.getShort(bArr, i10 + 52);
        this.field_26_pnFbpLvcFirst_W6 = LittleEndian.getShort(bArr, i10 + 54);
        this.field_27_pnLvcFirst_W6 = LittleEndian.getShort(bArr, i10 + 56);
        this.field_28_cpnBteLvc_W6 = LittleEndian.getShort(bArr, i10 + 58);
        this.field_29_lidFE = LittleEndian.getShort(bArr, i10 + 60);
        this.field_30_clw = LittleEndian.getShort(bArr, i10 + 62);
        this.field_31_cbMac = LittleEndian.getInt(bArr, i10 + 64);
        this.field_32_lProductCreated = LittleEndian.getInt(bArr, i10 + 68);
        this.field_33_lProductRevised = LittleEndian.getInt(bArr, i10 + 72);
        this.field_34_ccpText = LittleEndian.getInt(bArr, i10 + 76);
        this.field_35_ccpFtn = LittleEndian.getInt(bArr, i10 + 80);
        this.field_36_ccpHdd = LittleEndian.getInt(bArr, i10 + 84);
        this.field_37_ccpMcr = LittleEndian.getInt(bArr, i10 + 88);
        this.field_38_ccpAtn = LittleEndian.getInt(bArr, i10 + 92);
        this.field_39_ccpEdn = LittleEndian.getInt(bArr, i10 + 96);
        this.field_40_ccpTxbx = LittleEndian.getInt(bArr, i10 + 100);
        this.field_41_ccpHdrTxbx = LittleEndian.getInt(bArr, i10 + 104);
        this.field_42_pnFbpChpFirst = LittleEndian.getInt(bArr, i10 + 108);
        this.field_43_pnChpFirst = LittleEndian.getInt(bArr, i10 + 112);
        this.field_44_cpnBteChp = LittleEndian.getInt(bArr, i10 + 116);
        this.field_45_pnFbpPapFirst = LittleEndian.getInt(bArr, i10 + 120);
        this.field_46_pnPapFirst = LittleEndian.getInt(bArr, i10 + 124);
        this.field_47_cpnBtePap = LittleEndian.getInt(bArr, i10 + 128);
        this.field_48_pnFbpLvcFirst = LittleEndian.getInt(bArr, i10 + 132);
        this.field_49_pnLvcFirst = LittleEndian.getInt(bArr, i10 + 136);
        this.field_50_cpnBteLvc = LittleEndian.getInt(bArr, i10 + 140);
        this.field_51_fcIslandFirst = LittleEndian.getInt(bArr, i10 + 144);
        this.field_52_fcIslandLim = LittleEndian.getInt(bArr, i10 + 148);
        this.field_53_cfclcb = LittleEndian.getShort(bArr, i10 + 152);
        this.field_54_fcStshfOrig = LittleEndian.getInt(bArr, i10 + 154);
        this.field_55_lcbStshfOrig = LittleEndian.getInt(bArr, i10 + 158);
        this.field_56_fcStshf = LittleEndian.getInt(bArr, i10 + 162);
        this.field_57_lcbStshf = LittleEndian.getInt(bArr, i10 + 166);
        this.field_58_fcPlcffndRef = LittleEndian.getInt(bArr, i10 + 170);
        this.field_59_lcbPlcffndRef = LittleEndian.getInt(bArr, i10 + 174);
        this.field_60_fcPlcffndTxt = LittleEndian.getInt(bArr, i10 + 178);
        this.field_61_lcbPlcffndTxt = LittleEndian.getInt(bArr, i10 + 182);
        this.field_62_fcPlcfandRef = LittleEndian.getInt(bArr, i10 + 186);
        this.field_63_lcbPlcfandRef = LittleEndian.getInt(bArr, i10 + 190);
        this.field_64_fcPlcfandTxt = LittleEndian.getInt(bArr, i10 + 194);
        this.field_65_lcbPlcfandTxt = LittleEndian.getInt(bArr, i10 + 198);
        this.field_66_fcPlcfsed = LittleEndian.getInt(bArr, i10 + 202);
        this.field_67_lcbPlcfsed = LittleEndian.getInt(bArr, i10 + 206);
        this.field_68_fcPlcpad = LittleEndian.getInt(bArr, i10 + 210);
        this.field_69_lcbPlcpad = LittleEndian.getInt(bArr, i10 + 214);
        this.field_70_fcPlcfphe = LittleEndian.getInt(bArr, i10 + 218);
        this.field_71_lcbPlcfphe = LittleEndian.getInt(bArr, i10 + 222);
        this.field_72_fcSttbfglsy = LittleEndian.getInt(bArr, i10 + 226);
        this.field_73_lcbSttbfglsy = LittleEndian.getInt(bArr, i10 + 230);
        this.field_74_fcPlcfglsy = LittleEndian.getInt(bArr, i10 + 234);
        this.field_75_lcbPlcfglsy = LittleEndian.getInt(bArr, i10 + 238);
        this.field_76_fcPlcfhdd = LittleEndian.getInt(bArr, i10 + 242);
        this.field_77_lcbPlcfhdd = LittleEndian.getInt(bArr, i10 + 246);
        this.field_78_fcPlcfbteChpx = LittleEndian.getInt(bArr, i10 + ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        this.field_79_lcbPlcfbteChpx = LittleEndian.getInt(bArr, i10 + 254);
        this.field_80_fcPlcfbtePapx = LittleEndian.getInt(bArr, i10 + 258);
        this.field_81_lcbPlcfbtePapx = LittleEndian.getInt(bArr, i10 + ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G5B5);
        this.field_82_fcPlcfsea = LittleEndian.getInt(bArr, i10 + 266);
        this.field_83_lcbPlcfsea = LittleEndian.getInt(bArr, i10 + FUCameraConstants.FRONT_CAMERA_ORIENTATION);
        this.field_84_fcSttbfffn = LittleEndian.getInt(bArr, i10 + 274);
        this.field_85_lcbSttbfffn = LittleEndian.getInt(bArr, i10 + 278);
        this.field_86_fcPlcffldMom = LittleEndian.getInt(bArr, i10 + 282);
        this.field_87_lcbPlcffldMom = LittleEndian.getInt(bArr, i10 + 286);
        this.field_88_fcPlcffldHdr = LittleEndian.getInt(bArr, i10 + 290);
        this.field_89_lcbPlcffldHdr = LittleEndian.getInt(bArr, i10 + 294);
        this.field_90_fcPlcffldFtn = LittleEndian.getInt(bArr, i10 + 298);
        this.field_91_lcbPlcffldFtn = LittleEndian.getInt(bArr, i10 + 302);
        this.field_92_fcPlcffldAtn = LittleEndian.getInt(bArr, i10 + 306);
        this.field_93_lcbPlcffldAtn = LittleEndian.getInt(bArr, i10 + 310);
        this.field_94_fcPlcffldMcr = LittleEndian.getInt(bArr, i10 + 314);
        this.field_95_lcbPlcffldMcr = LittleEndian.getInt(bArr, i10 + TypedValues.AttributesType.TYPE_PIVOT_TARGET);
        this.field_96_fcSttbfbkmk = LittleEndian.getInt(bArr, i10 + 322);
        this.field_97_lcbSttbfbkmk = LittleEndian.getInt(bArr, i10 + 326);
        this.field_98_fcPlcfbkf = LittleEndian.getInt(bArr, i10 + 330);
        this.field_99_lcbPlcfbkf = LittleEndian.getInt(bArr, i10 + 334);
        this.field_100_fcPlcfbkl = LittleEndian.getInt(bArr, i10 + 338);
        this.field_101_lcbPlcfbkl = LittleEndian.getInt(bArr, i10 + 342);
        this.field_102_fcCmds = LittleEndian.getInt(bArr, i10 + 346);
        this.field_103_lcbCmds = LittleEndian.getInt(bArr, i10 + 350);
        this.field_104_fcPlcmcr = LittleEndian.getInt(bArr, i10 + 354);
        this.field_105_lcbPlcmcr = LittleEndian.getInt(bArr, i10 + 358);
        this.field_106_fcSttbfmcr = LittleEndian.getInt(bArr, i10 + 362);
        this.field_107_lcbSttbfmcr = LittleEndian.getInt(bArr, i10 + 366);
        this.field_108_fcPrDrvr = LittleEndian.getInt(bArr, i10 + 370);
        this.field_109_lcbPrDrvr = LittleEndian.getInt(bArr, i10 + 374);
        this.field_110_fcPrEnvPort = LittleEndian.getInt(bArr, i10 + 378);
        this.field_111_lcbPrEnvPort = LittleEndian.getInt(bArr, i10 + 382);
        this.field_112_fcPrEnvLand = LittleEndian.getInt(bArr, i10 + 386);
        this.field_113_lcbPrEnvLand = LittleEndian.getInt(bArr, i10 + 390);
        this.field_114_fcWss = LittleEndian.getInt(bArr, i10 + 394);
        this.field_115_lcbWss = LittleEndian.getInt(bArr, i10 + 398);
        this.field_116_fcDop = LittleEndian.getInt(bArr, i10 + 402);
        this.field_117_lcbDop = LittleEndian.getInt(bArr, i10 + 406);
        this.field_118_fcSttbfAssoc = LittleEndian.getInt(bArr, i10 + 410);
        this.field_119_lcbSttbfAssoc = LittleEndian.getInt(bArr, i10 + 414);
        this.field_120_fcClx = LittleEndian.getInt(bArr, i10 + 418);
        this.field_121_lcbClx = LittleEndian.getInt(bArr, i10 + TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE);
        this.field_122_fcPlcfpgdFtn = LittleEndian.getInt(bArr, i10 + 426);
        this.field_123_lcbPlcfpgdFtn = LittleEndian.getInt(bArr, i10 + 430);
        this.field_124_fcAutosaveSource = LittleEndian.getInt(bArr, i10 + 434);
        this.field_125_lcbAutosaveSource = LittleEndian.getInt(bArr, i10 + 438);
        this.field_126_fcGrpXstAtnOwners = LittleEndian.getInt(bArr, i10 + UnknownRecord.CODENAME_1BA);
        this.field_127_lcbGrpXstAtnOwners = LittleEndian.getInt(bArr, i10 + 446);
        this.field_128_fcSttbfAtnbkmk = LittleEndian.getInt(bArr, i10 + 450);
        this.field_129_lcbSttbfAtnbkmk = LittleEndian.getInt(bArr, i10 + 454);
        this.field_130_fcPlcdoaMom = LittleEndian.getInt(bArr, i10 + 458);
        this.field_131_lcbPlcdoaMom = LittleEndian.getInt(bArr, i10 + 462);
        this.field_132_fcPlcdoaHdr = LittleEndian.getInt(bArr, i10 + 466);
        this.field_133_lcbPlcdoaHdr = LittleEndian.getInt(bArr, i10 + 470);
        this.field_134_fcPlcspaMom = LittleEndian.getInt(bArr, i10 + 474);
        this.field_135_lcbPlcspaMom = LittleEndian.getInt(bArr, i10 + 478);
        this.field_136_fcPlcspaHdr = LittleEndian.getInt(bArr, i10 + 482);
        this.field_137_lcbPlcspaHdr = LittleEndian.getInt(bArr, i10 + 486);
        this.field_138_fcPlcfAtnbkf = LittleEndian.getInt(bArr, i10 + 490);
        this.field_139_lcbPlcfAtnbkf = LittleEndian.getInt(bArr, i10 + 494);
        this.field_140_fcPlcfAtnbkl = LittleEndian.getInt(bArr, i10 + 498);
        this.field_141_lcbPlcfAtnbkl = LittleEndian.getInt(bArr, i10 + TypedValues.PositionType.TYPE_DRAWPATH);
        this.field_142_fcPms = LittleEndian.getInt(bArr, i10 + TypedValues.PositionType.TYPE_PERCENT_X);
        this.field_143_lcbPms = LittleEndian.getInt(bArr, i10 + TypedValues.PositionType.TYPE_POSITION_TYPE);
        this.field_144_fcFormFldSttbs = LittleEndian.getInt(bArr, i10 + 514);
        this.field_145_lcbFormFldSttbs = LittleEndian.getInt(bArr, i10 + 518);
        this.field_146_fcPlcfendRef = LittleEndian.getInt(bArr, i10 + 522);
        this.field_147_lcbPlcfendRef = LittleEndian.getInt(bArr, i10 + 526);
        this.field_148_fcPlcfendTxt = LittleEndian.getInt(bArr, i10 + 530);
        this.field_149_lcbPlcfendTxt = LittleEndian.getInt(bArr, i10 + 534);
        this.field_150_fcPlcffldEdn = LittleEndian.getInt(bArr, i10 + 538);
        this.field_151_lcbPlcffldEdn = LittleEndian.getInt(bArr, i10 + 542);
        this.field_152_fcPlcfpgdEdn = LittleEndian.getInt(bArr, i10 + 546);
        this.field_153_lcbPlcfpgdEdn = LittleEndian.getInt(bArr, i10 + 550);
        this.field_154_fcDggInfo = LittleEndian.getInt(bArr, i10 + RtspMessageChannel.DEFAULT_RTSP_PORT);
        this.field_155_lcbDggInfo = LittleEndian.getInt(bArr, i10 + 558);
        this.field_156_fcSttbfRMark = LittleEndian.getInt(bArr, i10 + 562);
        this.field_157_lcbSttbfRMark = LittleEndian.getInt(bArr, i10 + 566);
        this.field_158_fcSttbCaption = LittleEndian.getInt(bArr, i10 + 570);
        this.field_159_lcbSttbCaption = LittleEndian.getInt(bArr, i10 + 574);
        this.field_160_fcSttbAutoCaption = LittleEndian.getInt(bArr, i10 + IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE);
        this.field_161_lcbSttbAutoCaption = LittleEndian.getInt(bArr, i10 + 582);
        this.field_162_fcPlcfwkb = LittleEndian.getInt(bArr, i10 + 586);
        this.field_163_lcbPlcfwkb = LittleEndian.getInt(bArr, i10 + 590);
        this.field_164_fcPlcfspl = LittleEndian.getInt(bArr, i10 + 594);
        this.field_165_lcbPlcfspl = LittleEndian.getInt(bArr, i10 + 598);
        this.field_166_fcPlcftxbxTxt = LittleEndian.getInt(bArr, i10 + 602);
        this.field_167_lcbPlcftxbxTxt = LittleEndian.getInt(bArr, i10 + TypedValues.MotionType.TYPE_ANIMATE_CIRCLEANGLE_TO);
        this.field_168_fcPlcffldTxbx = LittleEndian.getInt(bArr, i10 + TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS);
        this.field_169_lcbPlcffldTxbx = LittleEndian.getInt(bArr, i10 + 614);
        this.field_170_fcPlcfhdrtxbxTxt = LittleEndian.getInt(bArr, i10 + 618);
        this.field_171_lcbPlcfhdrtxbxTxt = LittleEndian.getInt(bArr, i10 + 622);
        this.field_172_fcPlcffldHdrTxbx = LittleEndian.getInt(bArr, i10 + 626);
        this.field_173_lcbPlcffldHdrTxbx = LittleEndian.getInt(bArr, i10 + 630);
        this.field_174_fcStwUser = LittleEndian.getInt(bArr, i10 + 634);
        this.field_175_lcbStwUser = LittleEndian.getInt(bArr, i10 + 638);
        this.field_176_fcSttbttmbd = LittleEndian.getInt(bArr, i10 + 642);
        this.field_177_cbSttbttmbd = LittleEndian.getInt(bArr, i10 + 646);
        this.field_178_fcUnused = LittleEndian.getInt(bArr, i10 + 650);
        this.field_179_lcbUnused = LittleEndian.getInt(bArr, i10 + 654);
        this.field_180_fcPgdMother = LittleEndian.getInt(bArr, i10 + 658);
        this.field_181_lcbPgdMother = LittleEndian.getInt(bArr, i10 + 662);
        this.field_182_fcBkdMother = LittleEndian.getInt(bArr, i10 + 666);
        this.field_183_lcbBkdMother = LittleEndian.getInt(bArr, i10 + 670);
        this.field_184_fcPgdFtn = LittleEndian.getInt(bArr, i10 + 674);
        this.field_185_lcbPgdFtn = LittleEndian.getInt(bArr, i10 + 678);
        this.field_186_fcBkdFtn = LittleEndian.getInt(bArr, i10 + 682);
        this.field_187_lcbBkdFtn = LittleEndian.getInt(bArr, i10 + 686);
        this.field_188_fcPgdEdn = LittleEndian.getInt(bArr, i10 + 690);
        this.field_189_lcbPgdEdn = LittleEndian.getInt(bArr, i10 + 694);
        this.field_190_fcBkdEdn = LittleEndian.getInt(bArr, i10 + 698);
        this.field_191_lcbBkdEdn = LittleEndian.getInt(bArr, i10 + 702);
        this.field_192_fcSttbfIntlFld = LittleEndian.getInt(bArr, i10 + TypedValues.TransitionType.TYPE_STAGGERED);
        this.field_193_lcbSttbfIntlFld = LittleEndian.getInt(bArr, i10 + 710);
        this.field_194_fcRouteSlip = LittleEndian.getInt(bArr, i10 + 714);
        this.field_195_lcbRouteSlip = LittleEndian.getInt(bArr, i10 + 718);
        this.field_196_fcSttbSavedBy = LittleEndian.getInt(bArr, i10 + 722);
        this.field_197_lcbSttbSavedBy = LittleEndian.getInt(bArr, i10 + 726);
        this.field_198_fcSttbFnm = LittleEndian.getInt(bArr, i10 + 730);
        this.field_199_lcbSttbFnm = LittleEndian.getInt(bArr, i10 + 734);
        this.field_200_fcPlcfLst = LittleEndian.getInt(bArr, i10 + 738);
        this.field_201_lcbPlcfLst = LittleEndian.getInt(bArr, i10 + 742);
        this.field_202_fcPlfLfo = LittleEndian.getInt(bArr, i10 + 746);
        this.field_203_lcbPlfLfo = LittleEndian.getInt(bArr, i10 + 750);
        this.field_204_fcPlcftxbxBkd = LittleEndian.getInt(bArr, i10 + 754);
        this.field_205_lcbPlcftxbxBkd = LittleEndian.getInt(bArr, i10 + 758);
        this.field_206_fcPlcftxbxHdrBkd = LittleEndian.getInt(bArr, i10 + 762);
        this.field_207_lcbPlcftxbxHdrBkd = LittleEndian.getInt(bArr, i10 + 766);
        this.field_208_fcDocUndo = LittleEndian.getInt(bArr, i10 + 770);
        this.field_209_lcbDocUndo = LittleEndian.getInt(bArr, i10 + 774);
        this.field_210_fcRgbuse = LittleEndian.getInt(bArr, i10 + 778);
        this.field_211_lcbRgbuse = LittleEndian.getInt(bArr, i10 + 782);
        this.field_212_fcUsp = LittleEndian.getInt(bArr, i10 + 786);
        this.field_213_lcbUsp = LittleEndian.getInt(bArr, i10 + 790);
        this.field_214_fcUskf = LittleEndian.getInt(bArr, i10 + 794);
        this.field_215_lcbUskf = LittleEndian.getInt(bArr, i10 + 798);
        this.field_216_fcPlcupcRgbuse = LittleEndian.getInt(bArr, i10 + IMediaPlayer.MEDIA_INFO_METADATA_UPDATE);
        this.field_217_lcbPlcupcRgbuse = LittleEndian.getInt(bArr, i10 + 806);
        this.field_218_fcPlcupcUsp = LittleEndian.getInt(bArr, i10 + 810);
        this.field_219_lcbPlcupcUsp = LittleEndian.getInt(bArr, i10 + 814);
        this.field_220_fcSttbGlsyStyle = LittleEndian.getInt(bArr, i10 + 818);
        this.field_221_lcbSttbGlsyStyle = LittleEndian.getInt(bArr, i10 + 822);
        this.field_222_fcPlgosl = LittleEndian.getInt(bArr, i10 + 826);
        this.field_223_lcbPlgosl = LittleEndian.getInt(bArr, i10 + 830);
        this.field_224_fcPlcocx = LittleEndian.getInt(bArr, i10 + 834);
        this.field_225_lcbPlcocx = LittleEndian.getInt(bArr, i10 + 838);
        this.field_226_fcPlcfbteLvc = LittleEndian.getInt(bArr, i10 + 842);
        this.field_227_lcbPlcfbteLvc = LittleEndian.getInt(bArr, i10 + 846);
        this.field_228_dwLowDateTime = LittleEndian.getInt(bArr, i10 + 850);
        this.field_229_dwHighDateTime = LittleEndian.getInt(bArr, i10 + 854);
        this.field_230_fcPlcflvc = LittleEndian.getInt(bArr, i10 + 858);
        this.field_231_lcbPlcflvc = LittleEndian.getInt(bArr, i10 + 862);
        this.field_232_fcPlcasumy = LittleEndian.getInt(bArr, i10 + 866);
        this.field_233_lcbPlcasumy = LittleEndian.getInt(bArr, i10 + 870);
        this.field_234_fcPlcfgram = LittleEndian.getInt(bArr, i10 + 874);
        this.field_235_lcbPlcfgram = LittleEndian.getInt(bArr, i10 + 878);
        this.field_236_fcSttbListNames = LittleEndian.getInt(bArr, i10 + 882);
        this.field_237_lcbSttbListNames = LittleEndian.getInt(bArr, i10 + 886);
        this.field_238_fcSttbfUssr = LittleEndian.getInt(bArr, i10 + 890);
        this.field_239_lcbSttbfUssr = LittleEndian.getInt(bArr, i10 + 894);
    }

    public byte getCQuickSaves() {
        return (byte) cQuickSaves.getValue(this.field_6_options);
    }

    public int getCbMac() {
        return this.field_31_cbMac;
    }

    public int getCbSttbttmbd() {
        return this.field_177_cbSttbttmbd;
    }

    public int getCcpAtn() {
        return this.field_38_ccpAtn;
    }

    public int getCcpEdn() {
        return this.field_39_ccpEdn;
    }

    public int getCcpFtn() {
        return this.field_35_ccpFtn;
    }

    public int getCcpHdd() {
        return this.field_36_ccpHdd;
    }

    public int getCcpHdrTxbx() {
        return this.field_41_ccpHdrTxbx;
    }

    public int getCcpMcr() {
        return this.field_37_ccpMcr;
    }

    public int getCcpText() {
        return this.field_34_ccpText;
    }

    public int getCcpTxbx() {
        return this.field_40_ccpTxbx;
    }

    public int getCfclcb() {
        return this.field_53_cfclcb;
    }

    public int getChs() {
        return this.field_11_chs;
    }

    public int getChsTables() {
        return this.field_12_chsTables;
    }

    public int getClw() {
        return this.field_30_clw;
    }

    public int getCpnBteChp() {
        return this.field_44_cpnBteChp;
    }

    public int getCpnBteChp_W6() {
        return this.field_22_cpnBteChp_W6;
    }

    public int getCpnBteLvc() {
        return this.field_50_cpnBteLvc;
    }

    public int getCpnBteLvc_W6() {
        return this.field_28_cpnBteLvc_W6;
    }

    public int getCpnBtePap() {
        return this.field_47_cpnBtePap;
    }

    public int getCpnBtePap_W6() {
        return this.field_25_cpnBtePap_W6;
    }

    public int getCsw() {
        return this.field_15_csw;
    }

    public int getDwHighDateTime() {
        return this.field_229_dwHighDateTime;
    }

    public int getDwLowDateTime() {
        return this.field_228_dwLowDateTime;
    }

    public int getEnvr() {
        return this.field_9_envr;
    }

    public byte getFSpare0() {
        return (byte) fSpare0.getValue(this.field_10_history);
    }

    public int getFcAutosaveSource() {
        return this.field_124_fcAutosaveSource;
    }

    public int getFcBkdEdn() {
        return this.field_190_fcBkdEdn;
    }

    public int getFcBkdFtn() {
        return this.field_186_fcBkdFtn;
    }

    public int getFcBkdMother() {
        return this.field_182_fcBkdMother;
    }

    public int getFcClx() {
        return this.field_120_fcClx;
    }

    public int getFcCmds() {
        return this.field_102_fcCmds;
    }

    public int getFcDggInfo() {
        return this.field_154_fcDggInfo;
    }

    public int getFcDocUndo() {
        return this.field_208_fcDocUndo;
    }

    public int getFcDop() {
        return this.field_116_fcDop;
    }

    public int getFcFormFldSttbs() {
        return this.field_144_fcFormFldSttbs;
    }

    public int getFcGrpXstAtnOwners() {
        return this.field_126_fcGrpXstAtnOwners;
    }

    public int getFcIslandFirst() {
        return this.field_51_fcIslandFirst;
    }

    public int getFcIslandLim() {
        return this.field_52_fcIslandLim;
    }

    public int getFcMac() {
        return this.field_14_fcMac;
    }

    public int getFcMin() {
        return this.field_13_fcMin;
    }

    public int getFcPgdEdn() {
        return this.field_188_fcPgdEdn;
    }

    public int getFcPgdFtn() {
        return this.field_184_fcPgdFtn;
    }

    public int getFcPgdMother() {
        return this.field_180_fcPgdMother;
    }

    public int getFcPlcasumy() {
        return this.field_232_fcPlcasumy;
    }

    public int getFcPlcdoaHdr() {
        return this.field_132_fcPlcdoaHdr;
    }

    public int getFcPlcdoaMom() {
        return this.field_130_fcPlcdoaMom;
    }

    public int getFcPlcfAtnbkf() {
        return this.field_138_fcPlcfAtnbkf;
    }

    public int getFcPlcfAtnbkl() {
        return this.field_140_fcPlcfAtnbkl;
    }

    public int getFcPlcfLst() {
        return this.field_200_fcPlcfLst;
    }

    public int getFcPlcfandRef() {
        return this.field_62_fcPlcfandRef;
    }

    public int getFcPlcfandTxt() {
        return this.field_64_fcPlcfandTxt;
    }

    public int getFcPlcfbkf() {
        return this.field_98_fcPlcfbkf;
    }

    public int getFcPlcfbkl() {
        return this.field_100_fcPlcfbkl;
    }

    public int getFcPlcfbteChpx() {
        return this.field_78_fcPlcfbteChpx;
    }

    public int getFcPlcfbteLvc() {
        return this.field_226_fcPlcfbteLvc;
    }

    public int getFcPlcfbtePapx() {
        return this.field_80_fcPlcfbtePapx;
    }

    public int getFcPlcfendRef() {
        return this.field_146_fcPlcfendRef;
    }

    public int getFcPlcfendTxt() {
        return this.field_148_fcPlcfendTxt;
    }

    public int getFcPlcffldAtn() {
        return this.field_92_fcPlcffldAtn;
    }

    public int getFcPlcffldEdn() {
        return this.field_150_fcPlcffldEdn;
    }

    public int getFcPlcffldFtn() {
        return this.field_90_fcPlcffldFtn;
    }

    public int getFcPlcffldHdr() {
        return this.field_88_fcPlcffldHdr;
    }

    public int getFcPlcffldHdrTxbx() {
        return this.field_172_fcPlcffldHdrTxbx;
    }

    public int getFcPlcffldMcr() {
        return this.field_94_fcPlcffldMcr;
    }

    public int getFcPlcffldMom() {
        return this.field_86_fcPlcffldMom;
    }

    public int getFcPlcffldTxbx() {
        return this.field_168_fcPlcffldTxbx;
    }

    public int getFcPlcffndRef() {
        return this.field_58_fcPlcffndRef;
    }

    public int getFcPlcffndTxt() {
        return this.field_60_fcPlcffndTxt;
    }

    public int getFcPlcfglsy() {
        return this.field_74_fcPlcfglsy;
    }

    public int getFcPlcfgram() {
        return this.field_234_fcPlcfgram;
    }

    public int getFcPlcfhdd() {
        return this.field_76_fcPlcfhdd;
    }

    public int getFcPlcfhdrtxbxTxt() {
        return this.field_170_fcPlcfhdrtxbxTxt;
    }

    public int getFcPlcflvc() {
        return this.field_230_fcPlcflvc;
    }

    public int getFcPlcfpgdEdn() {
        return this.field_152_fcPlcfpgdEdn;
    }

    public int getFcPlcfpgdFtn() {
        return this.field_122_fcPlcfpgdFtn;
    }

    public int getFcPlcfphe() {
        return this.field_70_fcPlcfphe;
    }

    public int getFcPlcfsea() {
        return this.field_82_fcPlcfsea;
    }

    public int getFcPlcfsed() {
        return this.field_66_fcPlcfsed;
    }

    public int getFcPlcfspl() {
        return this.field_164_fcPlcfspl;
    }

    public int getFcPlcftxbxBkd() {
        return this.field_204_fcPlcftxbxBkd;
    }

    public int getFcPlcftxbxHdrBkd() {
        return this.field_206_fcPlcftxbxHdrBkd;
    }

    public int getFcPlcftxbxTxt() {
        return this.field_166_fcPlcftxbxTxt;
    }

    public int getFcPlcfwkb() {
        return this.field_162_fcPlcfwkb;
    }

    public int getFcPlcmcr() {
        return this.field_104_fcPlcmcr;
    }

    public int getFcPlcocx() {
        return this.field_224_fcPlcocx;
    }

    public int getFcPlcpad() {
        return this.field_68_fcPlcpad;
    }

    public int getFcPlcspaHdr() {
        return this.field_136_fcPlcspaHdr;
    }

    public int getFcPlcspaMom() {
        return this.field_134_fcPlcspaMom;
    }

    public int getFcPlcupcRgbuse() {
        return this.field_216_fcPlcupcRgbuse;
    }

    public int getFcPlcupcUsp() {
        return this.field_218_fcPlcupcUsp;
    }

    public int getFcPlfLfo() {
        return this.field_202_fcPlfLfo;
    }

    public int getFcPlgosl() {
        return this.field_222_fcPlgosl;
    }

    public int getFcPms() {
        return this.field_142_fcPms;
    }

    public int getFcPrDrvr() {
        return this.field_108_fcPrDrvr;
    }

    public int getFcPrEnvLand() {
        return this.field_112_fcPrEnvLand;
    }

    public int getFcPrEnvPort() {
        return this.field_110_fcPrEnvPort;
    }

    public int getFcRgbuse() {
        return this.field_210_fcRgbuse;
    }

    public int getFcRouteSlip() {
        return this.field_194_fcRouteSlip;
    }

    public int getFcStshf() {
        return this.field_56_fcStshf;
    }

    public int getFcStshfOrig() {
        return this.field_54_fcStshfOrig;
    }

    public int getFcSttbAutoCaption() {
        return this.field_160_fcSttbAutoCaption;
    }

    public int getFcSttbCaption() {
        return this.field_158_fcSttbCaption;
    }

    public int getFcSttbFnm() {
        return this.field_198_fcSttbFnm;
    }

    public int getFcSttbGlsyStyle() {
        return this.field_220_fcSttbGlsyStyle;
    }

    public int getFcSttbListNames() {
        return this.field_236_fcSttbListNames;
    }

    public int getFcSttbSavedBy() {
        return this.field_196_fcSttbSavedBy;
    }

    public int getFcSttbfAssoc() {
        return this.field_118_fcSttbfAssoc;
    }

    public int getFcSttbfAtnbkmk() {
        return this.field_128_fcSttbfAtnbkmk;
    }

    public int getFcSttbfIntlFld() {
        return this.field_192_fcSttbfIntlFld;
    }

    public int getFcSttbfRMark() {
        return this.field_156_fcSttbfRMark;
    }

    public int getFcSttbfUssr() {
        return this.field_238_fcSttbfUssr;
    }

    public int getFcSttbfbkmk() {
        return this.field_96_fcSttbfbkmk;
    }

    public int getFcSttbfffn() {
        return this.field_84_fcSttbfffn;
    }

    public int getFcSttbfglsy() {
        return this.field_72_fcSttbfglsy;
    }

    public int getFcSttbfmcr() {
        return this.field_106_fcSttbfmcr;
    }

    public int getFcSttbttmbd() {
        return this.field_176_fcSttbttmbd;
    }

    public int getFcStwUser() {
        return this.field_174_fcStwUser;
    }

    public int getFcUnused() {
        return this.field_178_fcUnused;
    }

    public int getFcUskf() {
        return this.field_214_fcUskf;
    }

    public int getFcUsp() {
        return this.field_212_fcUsp;
    }

    public int getFcWss() {
        return this.field_114_fcWss;
    }

    public short getHistory() {
        return this.field_10_history;
    }

    public int getLKey() {
        return this.field_8_lKey;
    }

    public int getLProductCreated() {
        return this.field_32_lProductCreated;
    }

    public int getLProductRevised() {
        return this.field_33_lProductRevised;
    }

    public int getLcbAutosaveSource() {
        return this.field_125_lcbAutosaveSource;
    }

    public int getLcbBkdEdn() {
        return this.field_191_lcbBkdEdn;
    }

    public int getLcbBkdFtn() {
        return this.field_187_lcbBkdFtn;
    }

    public int getLcbBkdMother() {
        return this.field_183_lcbBkdMother;
    }

    public int getLcbClx() {
        return this.field_121_lcbClx;
    }

    public int getLcbCmds() {
        return this.field_103_lcbCmds;
    }

    public int getLcbDggInfo() {
        return this.field_155_lcbDggInfo;
    }

    public int getLcbDocUndo() {
        return this.field_209_lcbDocUndo;
    }

    public int getLcbDop() {
        return this.field_117_lcbDop;
    }

    public int getLcbFormFldSttbs() {
        return this.field_145_lcbFormFldSttbs;
    }

    public int getLcbGrpXstAtnOwners() {
        return this.field_127_lcbGrpXstAtnOwners;
    }

    public int getLcbPgdEdn() {
        return this.field_189_lcbPgdEdn;
    }

    public int getLcbPgdFtn() {
        return this.field_185_lcbPgdFtn;
    }

    public int getLcbPgdMother() {
        return this.field_181_lcbPgdMother;
    }

    public int getLcbPlcasumy() {
        return this.field_233_lcbPlcasumy;
    }

    public int getLcbPlcdoaHdr() {
        return this.field_133_lcbPlcdoaHdr;
    }

    public int getLcbPlcdoaMom() {
        return this.field_131_lcbPlcdoaMom;
    }

    public int getLcbPlcfAtnbkf() {
        return this.field_139_lcbPlcfAtnbkf;
    }

    public int getLcbPlcfAtnbkl() {
        return this.field_141_lcbPlcfAtnbkl;
    }

    public int getLcbPlcfLst() {
        return this.field_201_lcbPlcfLst;
    }

    public int getLcbPlcfandRef() {
        return this.field_63_lcbPlcfandRef;
    }

    public int getLcbPlcfandTxt() {
        return this.field_65_lcbPlcfandTxt;
    }

    public int getLcbPlcfbkf() {
        return this.field_99_lcbPlcfbkf;
    }

    public int getLcbPlcfbkl() {
        return this.field_101_lcbPlcfbkl;
    }

    public int getLcbPlcfbteChpx() {
        return this.field_79_lcbPlcfbteChpx;
    }

    public int getLcbPlcfbteLvc() {
        return this.field_227_lcbPlcfbteLvc;
    }

    public int getLcbPlcfbtePapx() {
        return this.field_81_lcbPlcfbtePapx;
    }

    public int getLcbPlcfendRef() {
        return this.field_147_lcbPlcfendRef;
    }

    public int getLcbPlcfendTxt() {
        return this.field_149_lcbPlcfendTxt;
    }

    public int getLcbPlcffldAtn() {
        return this.field_93_lcbPlcffldAtn;
    }

    public int getLcbPlcffldEdn() {
        return this.field_151_lcbPlcffldEdn;
    }

    public int getLcbPlcffldFtn() {
        return this.field_91_lcbPlcffldFtn;
    }

    public int getLcbPlcffldHdr() {
        return this.field_89_lcbPlcffldHdr;
    }

    public int getLcbPlcffldHdrTxbx() {
        return this.field_173_lcbPlcffldHdrTxbx;
    }

    public int getLcbPlcffldMcr() {
        return this.field_95_lcbPlcffldMcr;
    }

    public int getLcbPlcffldMom() {
        return this.field_87_lcbPlcffldMom;
    }

    public int getLcbPlcffldTxbx() {
        return this.field_169_lcbPlcffldTxbx;
    }

    public int getLcbPlcffndRef() {
        return this.field_59_lcbPlcffndRef;
    }

    public int getLcbPlcffndTxt() {
        return this.field_61_lcbPlcffndTxt;
    }

    public int getLcbPlcfglsy() {
        return this.field_75_lcbPlcfglsy;
    }

    public int getLcbPlcfgram() {
        return this.field_235_lcbPlcfgram;
    }

    public int getLcbPlcfhdd() {
        return this.field_77_lcbPlcfhdd;
    }

    public int getLcbPlcfhdrtxbxTxt() {
        return this.field_171_lcbPlcfhdrtxbxTxt;
    }

    public int getLcbPlcflvc() {
        return this.field_231_lcbPlcflvc;
    }

    public int getLcbPlcfpgdEdn() {
        return this.field_153_lcbPlcfpgdEdn;
    }

    public int getLcbPlcfpgdFtn() {
        return this.field_123_lcbPlcfpgdFtn;
    }

    public int getLcbPlcfphe() {
        return this.field_71_lcbPlcfphe;
    }

    public int getLcbPlcfsea() {
        return this.field_83_lcbPlcfsea;
    }

    public int getLcbPlcfsed() {
        return this.field_67_lcbPlcfsed;
    }

    public int getLcbPlcfspl() {
        return this.field_165_lcbPlcfspl;
    }

    public int getLcbPlcftxbxBkd() {
        return this.field_205_lcbPlcftxbxBkd;
    }

    public int getLcbPlcftxbxHdrBkd() {
        return this.field_207_lcbPlcftxbxHdrBkd;
    }

    public int getLcbPlcftxbxTxt() {
        return this.field_167_lcbPlcftxbxTxt;
    }

    public int getLcbPlcfwkb() {
        return this.field_163_lcbPlcfwkb;
    }

    public int getLcbPlcmcr() {
        return this.field_105_lcbPlcmcr;
    }

    public int getLcbPlcocx() {
        return this.field_225_lcbPlcocx;
    }

    public int getLcbPlcpad() {
        return this.field_69_lcbPlcpad;
    }

    public int getLcbPlcspaHdr() {
        return this.field_137_lcbPlcspaHdr;
    }

    public int getLcbPlcspaMom() {
        return this.field_135_lcbPlcspaMom;
    }

    public int getLcbPlcupcRgbuse() {
        return this.field_217_lcbPlcupcRgbuse;
    }

    public int getLcbPlcupcUsp() {
        return this.field_219_lcbPlcupcUsp;
    }

    public int getLcbPlfLfo() {
        return this.field_203_lcbPlfLfo;
    }

    public int getLcbPlgosl() {
        return this.field_223_lcbPlgosl;
    }

    public int getLcbPms() {
        return this.field_143_lcbPms;
    }

    public int getLcbPrDrvr() {
        return this.field_109_lcbPrDrvr;
    }

    public int getLcbPrEnvLand() {
        return this.field_113_lcbPrEnvLand;
    }

    public int getLcbPrEnvPort() {
        return this.field_111_lcbPrEnvPort;
    }

    public int getLcbRgbuse() {
        return this.field_211_lcbRgbuse;
    }

    public int getLcbRouteSlip() {
        return this.field_195_lcbRouteSlip;
    }

    public int getLcbStshf() {
        return this.field_57_lcbStshf;
    }

    public int getLcbStshfOrig() {
        return this.field_55_lcbStshfOrig;
    }

    public int getLcbSttbAutoCaption() {
        return this.field_161_lcbSttbAutoCaption;
    }

    public int getLcbSttbCaption() {
        return this.field_159_lcbSttbCaption;
    }

    public int getLcbSttbFnm() {
        return this.field_199_lcbSttbFnm;
    }

    public int getLcbSttbGlsyStyle() {
        return this.field_221_lcbSttbGlsyStyle;
    }

    public int getLcbSttbListNames() {
        return this.field_237_lcbSttbListNames;
    }

    public int getLcbSttbSavedBy() {
        return this.field_197_lcbSttbSavedBy;
    }

    public int getLcbSttbfAssoc() {
        return this.field_119_lcbSttbfAssoc;
    }

    public int getLcbSttbfAtnbkmk() {
        return this.field_129_lcbSttbfAtnbkmk;
    }

    public int getLcbSttbfIntlFld() {
        return this.field_193_lcbSttbfIntlFld;
    }

    public int getLcbSttbfRMark() {
        return this.field_157_lcbSttbfRMark;
    }

    public int getLcbSttbfUssr() {
        return this.field_239_lcbSttbfUssr;
    }

    public int getLcbSttbfbkmk() {
        return this.field_97_lcbSttbfbkmk;
    }

    public int getLcbSttbfffn() {
        return this.field_85_lcbSttbfffn;
    }

    public int getLcbSttbfglsy() {
        return this.field_73_lcbSttbfglsy;
    }

    public int getLcbSttbfmcr() {
        return this.field_107_lcbSttbfmcr;
    }

    public int getLcbStwUser() {
        return this.field_175_lcbStwUser;
    }

    public int getLcbUnused() {
        return this.field_179_lcbUnused;
    }

    public int getLcbUskf() {
        return this.field_215_lcbUskf;
    }

    public int getLcbUsp() {
        return this.field_213_lcbUsp;
    }

    public int getLcbWss() {
        return this.field_115_lcbWss;
    }

    public int getLid() {
        return this.field_4_lid;
    }

    public int getLidFE() {
        return this.field_29_lidFE;
    }

    public int getNFib() {
        return this.field_2_nFib;
    }

    public int getNFibBack() {
        return this.field_7_nFibBack;
    }

    public int getNProduct() {
        return this.field_3_nProduct;
    }

    public short getOptions() {
        return this.field_6_options;
    }

    public int getPnChpFirst() {
        return this.field_43_pnChpFirst;
    }

    public int getPnChpFirst_W6() {
        return this.field_21_pnChpFirst_W6;
    }

    public int getPnFbpChpFirst() {
        return this.field_42_pnFbpChpFirst;
    }

    public int getPnFbpChpFirst_W6() {
        return this.field_20_pnFbpChpFirst_W6;
    }

    public int getPnFbpLvcFirst() {
        return this.field_48_pnFbpLvcFirst;
    }

    public int getPnFbpLvcFirst_W6() {
        return this.field_26_pnFbpLvcFirst_W6;
    }

    public int getPnFbpPapFirst() {
        return this.field_45_pnFbpPapFirst;
    }

    public int getPnFbpPapFirst_W6() {
        return this.field_23_pnFbpPapFirst_W6;
    }

    public int getPnLvcFirst() {
        return this.field_49_pnLvcFirst;
    }

    public int getPnLvcFirst_W6() {
        return this.field_27_pnLvcFirst_W6;
    }

    public int getPnNext() {
        return this.field_5_pnNext;
    }

    public int getPnPapFirst() {
        return this.field_46_pnPapFirst;
    }

    public int getPnPapFirst_W6() {
        return this.field_24_pnPapFirst_W6;
    }

    public int getSize() {
        return 902;
    }

    public int getWIdent() {
        return this.field_1_wIdent;
    }

    public int getWMagicCreated() {
        return this.field_16_wMagicCreated;
    }

    public int getWMagicCreatedPrivate() {
        return this.field_18_wMagicCreatedPrivate;
    }

    public int getWMagicRevised() {
        return this.field_17_wMagicRevised;
    }

    public int getWMagicRevisedPrivate() {
        return this.field_19_wMagicRevisedPrivate;
    }

    public boolean isFComplex() {
        return fComplex.isSet(this.field_6_options);
    }

    public boolean isFCrypto() {
        return fCrypto.isSet(this.field_6_options);
    }

    public boolean isFDot() {
        return fDot.isSet(this.field_6_options);
    }

    public boolean isFEmptySpecial() {
        return fEmptySpecial.isSet(this.field_10_history);
    }

    public boolean isFEncrypted() {
        return fEncrypted.isSet(this.field_6_options);
    }

    public boolean isFExtChar() {
        return fExtChar.isSet(this.field_6_options);
    }

    public boolean isFFarEast() {
        return fFarEast.isSet(this.field_6_options);
    }

    public boolean isFFutureSavedUndo() {
        return fFutureSavedUndo.isSet(this.field_10_history);
    }

    public boolean isFGlsy() {
        return fGlsy.isSet(this.field_6_options);
    }

    public boolean isFHasPic() {
        return fHasPic.isSet(this.field_6_options);
    }

    public boolean isFLoadOverride() {
        return fLoadOverride.isSet(this.field_6_options);
    }

    public boolean isFLoadOverridePage() {
        return fLoadOverridePage.isSet(this.field_10_history);
    }

    public boolean isFMac() {
        return fMac.isSet(this.field_10_history);
    }

    public boolean isFReadOnlyRecommended() {
        return fReadOnlyRecommended.isSet(this.field_6_options);
    }

    public boolean isFWhichTblStm() {
        return fWhichTblStm.isSet(this.field_6_options);
    }

    public boolean isFWord97Saved() {
        return fWord97Saved.isSet(this.field_10_history);
    }

    public boolean isFWriteReservation() {
        return fWriteReservation.isSet(this.field_6_options);
    }

    public void serialize(byte[] bArr, int i10) {
        LittleEndian.putShort(bArr, i10, (short) this.field_1_wIdent);
        LittleEndian.putShort(bArr, i10 + 2, (short) this.field_2_nFib);
        LittleEndian.putShort(bArr, i10 + 4, (short) this.field_3_nProduct);
        LittleEndian.putShort(bArr, i10 + 6, (short) this.field_4_lid);
        LittleEndian.putShort(bArr, i10 + 8, (short) this.field_5_pnNext);
        LittleEndian.putShort(bArr, i10 + 10, this.field_6_options);
        LittleEndian.putShort(bArr, i10 + 12, (short) this.field_7_nFibBack);
        LittleEndian.putShort(bArr, i10 + 14, (short) this.field_8_lKey);
        LittleEndian.putShort(bArr, i10 + 16, (short) this.field_9_envr);
        LittleEndian.putShort(bArr, i10 + 18, this.field_10_history);
        LittleEndian.putShort(bArr, i10 + 20, (short) this.field_11_chs);
        LittleEndian.putShort(bArr, i10 + 22, (short) this.field_12_chsTables);
        LittleEndian.putInt(bArr, i10 + 24, this.field_13_fcMin);
        LittleEndian.putInt(bArr, i10 + 28, this.field_14_fcMac);
        LittleEndian.putShort(bArr, i10 + 32, (short) this.field_15_csw);
        LittleEndian.putShort(bArr, i10 + 34, (short) this.field_16_wMagicCreated);
        LittleEndian.putShort(bArr, i10 + 36, (short) this.field_17_wMagicRevised);
        LittleEndian.putShort(bArr, i10 + 38, (short) this.field_18_wMagicCreatedPrivate);
        LittleEndian.putShort(bArr, i10 + 40, (short) this.field_19_wMagicRevisedPrivate);
        LittleEndian.putShort(bArr, i10 + 42, (short) this.field_20_pnFbpChpFirst_W6);
        LittleEndian.putShort(bArr, i10 + 44, (short) this.field_21_pnChpFirst_W6);
        LittleEndian.putShort(bArr, i10 + 46, (short) this.field_22_cpnBteChp_W6);
        LittleEndian.putShort(bArr, i10 + 48, (short) this.field_23_pnFbpPapFirst_W6);
        LittleEndian.putShort(bArr, i10 + 50, (short) this.field_24_pnPapFirst_W6);
        LittleEndian.putShort(bArr, i10 + 52, (short) this.field_25_cpnBtePap_W6);
        LittleEndian.putShort(bArr, i10 + 54, (short) this.field_26_pnFbpLvcFirst_W6);
        LittleEndian.putShort(bArr, i10 + 56, (short) this.field_27_pnLvcFirst_W6);
        LittleEndian.putShort(bArr, i10 + 58, (short) this.field_28_cpnBteLvc_W6);
        LittleEndian.putShort(bArr, i10 + 60, (short) this.field_29_lidFE);
        LittleEndian.putShort(bArr, i10 + 62, (short) this.field_30_clw);
        LittleEndian.putInt(bArr, i10 + 64, this.field_31_cbMac);
        LittleEndian.putInt(bArr, i10 + 68, this.field_32_lProductCreated);
        LittleEndian.putInt(bArr, i10 + 72, this.field_33_lProductRevised);
        LittleEndian.putInt(bArr, i10 + 76, this.field_34_ccpText);
        LittleEndian.putInt(bArr, i10 + 80, this.field_35_ccpFtn);
        LittleEndian.putInt(bArr, i10 + 84, this.field_36_ccpHdd);
        LittleEndian.putInt(bArr, i10 + 88, this.field_37_ccpMcr);
        LittleEndian.putInt(bArr, i10 + 92, this.field_38_ccpAtn);
        LittleEndian.putInt(bArr, i10 + 96, this.field_39_ccpEdn);
        LittleEndian.putInt(bArr, i10 + 100, this.field_40_ccpTxbx);
        LittleEndian.putInt(bArr, i10 + 104, this.field_41_ccpHdrTxbx);
        LittleEndian.putInt(bArr, i10 + 108, this.field_42_pnFbpChpFirst);
        LittleEndian.putInt(bArr, i10 + 112, this.field_43_pnChpFirst);
        LittleEndian.putInt(bArr, i10 + 116, this.field_44_cpnBteChp);
        LittleEndian.putInt(bArr, i10 + 120, this.field_45_pnFbpPapFirst);
        LittleEndian.putInt(bArr, i10 + 124, this.field_46_pnPapFirst);
        LittleEndian.putInt(bArr, i10 + 128, this.field_47_cpnBtePap);
        LittleEndian.putInt(bArr, i10 + 132, this.field_48_pnFbpLvcFirst);
        LittleEndian.putInt(bArr, i10 + 136, this.field_49_pnLvcFirst);
        LittleEndian.putInt(bArr, i10 + 140, this.field_50_cpnBteLvc);
        LittleEndian.putInt(bArr, i10 + 144, this.field_51_fcIslandFirst);
        LittleEndian.putInt(bArr, i10 + 148, this.field_52_fcIslandLim);
        LittleEndian.putShort(bArr, i10 + 152, (short) this.field_53_cfclcb);
        LittleEndian.putInt(bArr, i10 + 154, this.field_54_fcStshfOrig);
        LittleEndian.putInt(bArr, i10 + 158, this.field_55_lcbStshfOrig);
        LittleEndian.putInt(bArr, i10 + 162, this.field_56_fcStshf);
        LittleEndian.putInt(bArr, i10 + 166, this.field_57_lcbStshf);
        LittleEndian.putInt(bArr, i10 + 170, this.field_58_fcPlcffndRef);
        LittleEndian.putInt(bArr, i10 + 174, this.field_59_lcbPlcffndRef);
        LittleEndian.putInt(bArr, i10 + 178, this.field_60_fcPlcffndTxt);
        LittleEndian.putInt(bArr, i10 + 182, this.field_61_lcbPlcffndTxt);
        LittleEndian.putInt(bArr, i10 + 186, this.field_62_fcPlcfandRef);
        LittleEndian.putInt(bArr, i10 + 190, this.field_63_lcbPlcfandRef);
        LittleEndian.putInt(bArr, i10 + 194, this.field_64_fcPlcfandTxt);
        LittleEndian.putInt(bArr, i10 + 198, this.field_65_lcbPlcfandTxt);
        LittleEndian.putInt(bArr, i10 + 202, this.field_66_fcPlcfsed);
        LittleEndian.putInt(bArr, i10 + 206, this.field_67_lcbPlcfsed);
        LittleEndian.putInt(bArr, i10 + 210, this.field_68_fcPlcpad);
        LittleEndian.putInt(bArr, i10 + 214, this.field_69_lcbPlcpad);
        LittleEndian.putInt(bArr, i10 + 218, this.field_70_fcPlcfphe);
        LittleEndian.putInt(bArr, i10 + 222, this.field_71_lcbPlcfphe);
        LittleEndian.putInt(bArr, i10 + 226, this.field_72_fcSttbfglsy);
        LittleEndian.putInt(bArr, i10 + 230, this.field_73_lcbSttbfglsy);
        LittleEndian.putInt(bArr, i10 + 234, this.field_74_fcPlcfglsy);
        LittleEndian.putInt(bArr, i10 + 238, this.field_75_lcbPlcfglsy);
        LittleEndian.putInt(bArr, i10 + 242, this.field_76_fcPlcfhdd);
        LittleEndian.putInt(bArr, i10 + 246, this.field_77_lcbPlcfhdd);
        LittleEndian.putInt(bArr, i10 + ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, this.field_78_fcPlcfbteChpx);
        LittleEndian.putInt(bArr, i10 + 254, this.field_79_lcbPlcfbteChpx);
        LittleEndian.putInt(bArr, i10 + 258, this.field_80_fcPlcfbtePapx);
        LittleEndian.putInt(bArr, i10 + ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_RGB16_R5G5B5, this.field_81_lcbPlcfbtePapx);
        LittleEndian.putInt(bArr, i10 + 266, this.field_82_fcPlcfsea);
        LittleEndian.putInt(bArr, i10 + FUCameraConstants.FRONT_CAMERA_ORIENTATION, this.field_83_lcbPlcfsea);
        LittleEndian.putInt(bArr, i10 + 274, this.field_84_fcSttbfffn);
        LittleEndian.putInt(bArr, i10 + 278, this.field_85_lcbSttbfffn);
        LittleEndian.putInt(bArr, i10 + 282, this.field_86_fcPlcffldMom);
        LittleEndian.putInt(bArr, i10 + 286, this.field_87_lcbPlcffldMom);
        LittleEndian.putInt(bArr, i10 + 290, this.field_88_fcPlcffldHdr);
        LittleEndian.putInt(bArr, i10 + 294, this.field_89_lcbPlcffldHdr);
        LittleEndian.putInt(bArr, i10 + 298, this.field_90_fcPlcffldFtn);
        LittleEndian.putInt(bArr, i10 + 302, this.field_91_lcbPlcffldFtn);
        LittleEndian.putInt(bArr, i10 + 306, this.field_92_fcPlcffldAtn);
        LittleEndian.putInt(bArr, i10 + 310, this.field_93_lcbPlcffldAtn);
        LittleEndian.putInt(bArr, i10 + 314, this.field_94_fcPlcffldMcr);
        LittleEndian.putInt(bArr, i10 + TypedValues.AttributesType.TYPE_PIVOT_TARGET, this.field_95_lcbPlcffldMcr);
        LittleEndian.putInt(bArr, i10 + 322, this.field_96_fcSttbfbkmk);
        LittleEndian.putInt(bArr, i10 + 326, this.field_97_lcbSttbfbkmk);
        LittleEndian.putInt(bArr, i10 + 330, this.field_98_fcPlcfbkf);
        LittleEndian.putInt(bArr, i10 + 334, this.field_99_lcbPlcfbkf);
        LittleEndian.putInt(bArr, i10 + 338, this.field_100_fcPlcfbkl);
        LittleEndian.putInt(bArr, i10 + 342, this.field_101_lcbPlcfbkl);
        LittleEndian.putInt(bArr, i10 + 346, this.field_102_fcCmds);
        LittleEndian.putInt(bArr, i10 + 350, this.field_103_lcbCmds);
        LittleEndian.putInt(bArr, i10 + 354, this.field_104_fcPlcmcr);
        LittleEndian.putInt(bArr, i10 + 358, this.field_105_lcbPlcmcr);
        LittleEndian.putInt(bArr, i10 + 362, this.field_106_fcSttbfmcr);
        LittleEndian.putInt(bArr, i10 + 366, this.field_107_lcbSttbfmcr);
        LittleEndian.putInt(bArr, i10 + 370, this.field_108_fcPrDrvr);
        LittleEndian.putInt(bArr, i10 + 374, this.field_109_lcbPrDrvr);
        LittleEndian.putInt(bArr, i10 + 378, this.field_110_fcPrEnvPort);
        LittleEndian.putInt(bArr, i10 + 382, this.field_111_lcbPrEnvPort);
        LittleEndian.putInt(bArr, i10 + 386, this.field_112_fcPrEnvLand);
        LittleEndian.putInt(bArr, i10 + 390, this.field_113_lcbPrEnvLand);
        LittleEndian.putInt(bArr, i10 + 394, this.field_114_fcWss);
        LittleEndian.putInt(bArr, i10 + 398, this.field_115_lcbWss);
        LittleEndian.putInt(bArr, i10 + 402, this.field_116_fcDop);
        LittleEndian.putInt(bArr, i10 + 406, this.field_117_lcbDop);
        LittleEndian.putInt(bArr, i10 + 410, this.field_118_fcSttbfAssoc);
        LittleEndian.putInt(bArr, i10 + 414, this.field_119_lcbSttbfAssoc);
        LittleEndian.putInt(bArr, i10 + 418, this.field_120_fcClx);
        LittleEndian.putInt(bArr, i10 + TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE, this.field_121_lcbClx);
        LittleEndian.putInt(bArr, i10 + 426, this.field_122_fcPlcfpgdFtn);
        LittleEndian.putInt(bArr, i10 + 430, this.field_123_lcbPlcfpgdFtn);
        LittleEndian.putInt(bArr, i10 + 434, this.field_124_fcAutosaveSource);
        LittleEndian.putInt(bArr, i10 + 438, this.field_125_lcbAutosaveSource);
        LittleEndian.putInt(bArr, i10 + UnknownRecord.CODENAME_1BA, this.field_126_fcGrpXstAtnOwners);
        LittleEndian.putInt(bArr, i10 + 446, this.field_127_lcbGrpXstAtnOwners);
        LittleEndian.putInt(bArr, i10 + 450, this.field_128_fcSttbfAtnbkmk);
        LittleEndian.putInt(bArr, i10 + 454, this.field_129_lcbSttbfAtnbkmk);
        LittleEndian.putInt(bArr, i10 + 458, this.field_130_fcPlcdoaMom);
        LittleEndian.putInt(bArr, i10 + 462, this.field_131_lcbPlcdoaMom);
        LittleEndian.putInt(bArr, i10 + 466, this.field_132_fcPlcdoaHdr);
        LittleEndian.putInt(bArr, i10 + 470, this.field_133_lcbPlcdoaHdr);
        LittleEndian.putInt(bArr, i10 + 474, this.field_134_fcPlcspaMom);
        LittleEndian.putInt(bArr, i10 + 478, this.field_135_lcbPlcspaMom);
        LittleEndian.putInt(bArr, i10 + 482, this.field_136_fcPlcspaHdr);
        LittleEndian.putInt(bArr, i10 + 486, this.field_137_lcbPlcspaHdr);
        LittleEndian.putInt(bArr, i10 + 490, this.field_138_fcPlcfAtnbkf);
        LittleEndian.putInt(bArr, i10 + 494, this.field_139_lcbPlcfAtnbkf);
        LittleEndian.putInt(bArr, i10 + 498, this.field_140_fcPlcfAtnbkl);
        LittleEndian.putInt(bArr, i10 + TypedValues.PositionType.TYPE_DRAWPATH, this.field_141_lcbPlcfAtnbkl);
        LittleEndian.putInt(bArr, i10 + TypedValues.PositionType.TYPE_PERCENT_X, this.field_142_fcPms);
        LittleEndian.putInt(bArr, i10 + TypedValues.PositionType.TYPE_POSITION_TYPE, this.field_143_lcbPms);
        LittleEndian.putInt(bArr, i10 + 514, this.field_144_fcFormFldSttbs);
        LittleEndian.putInt(bArr, i10 + 518, this.field_145_lcbFormFldSttbs);
        LittleEndian.putInt(bArr, i10 + 522, this.field_146_fcPlcfendRef);
        LittleEndian.putInt(bArr, i10 + 526, this.field_147_lcbPlcfendRef);
        LittleEndian.putInt(bArr, i10 + 530, this.field_148_fcPlcfendTxt);
        LittleEndian.putInt(bArr, i10 + 534, this.field_149_lcbPlcfendTxt);
        LittleEndian.putInt(bArr, i10 + 538, this.field_150_fcPlcffldEdn);
        LittleEndian.putInt(bArr, i10 + 542, this.field_151_lcbPlcffldEdn);
        LittleEndian.putInt(bArr, i10 + 546, this.field_152_fcPlcfpgdEdn);
        LittleEndian.putInt(bArr, i10 + 550, this.field_153_lcbPlcfpgdEdn);
        LittleEndian.putInt(bArr, i10 + RtspMessageChannel.DEFAULT_RTSP_PORT, this.field_154_fcDggInfo);
        LittleEndian.putInt(bArr, i10 + 558, this.field_155_lcbDggInfo);
        LittleEndian.putInt(bArr, i10 + 562, this.field_156_fcSttbfRMark);
        LittleEndian.putInt(bArr, i10 + 566, this.field_157_lcbSttbfRMark);
        LittleEndian.putInt(bArr, i10 + 570, this.field_158_fcSttbCaption);
        LittleEndian.putInt(bArr, i10 + 574, this.field_159_lcbSttbCaption);
        LittleEndian.putInt(bArr, i10 + IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE, this.field_160_fcSttbAutoCaption);
        LittleEndian.putInt(bArr, i10 + 582, this.field_161_lcbSttbAutoCaption);
        LittleEndian.putInt(bArr, i10 + 586, this.field_162_fcPlcfwkb);
        LittleEndian.putInt(bArr, i10 + 590, this.field_163_lcbPlcfwkb);
        LittleEndian.putInt(bArr, i10 + 594, this.field_164_fcPlcfspl);
        LittleEndian.putInt(bArr, i10 + 598, this.field_165_lcbPlcfspl);
        LittleEndian.putInt(bArr, i10 + 602, this.field_166_fcPlcftxbxTxt);
        LittleEndian.putInt(bArr, i10 + TypedValues.MotionType.TYPE_ANIMATE_CIRCLEANGLE_TO, this.field_167_lcbPlcftxbxTxt);
        LittleEndian.putInt(bArr, i10 + TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, this.field_168_fcPlcffldTxbx);
        LittleEndian.putInt(bArr, i10 + 614, this.field_169_lcbPlcffldTxbx);
        LittleEndian.putInt(bArr, i10 + 618, this.field_170_fcPlcfhdrtxbxTxt);
        LittleEndian.putInt(bArr, i10 + 622, this.field_171_lcbPlcfhdrtxbxTxt);
        LittleEndian.putInt(bArr, i10 + 626, this.field_172_fcPlcffldHdrTxbx);
        LittleEndian.putInt(bArr, i10 + 630, this.field_173_lcbPlcffldHdrTxbx);
        LittleEndian.putInt(bArr, i10 + 634, this.field_174_fcStwUser);
        LittleEndian.putInt(bArr, i10 + 638, this.field_175_lcbStwUser);
        LittleEndian.putInt(bArr, i10 + 642, this.field_176_fcSttbttmbd);
        LittleEndian.putInt(bArr, i10 + 646, this.field_177_cbSttbttmbd);
        LittleEndian.putInt(bArr, i10 + 650, this.field_178_fcUnused);
        LittleEndian.putInt(bArr, i10 + 654, this.field_179_lcbUnused);
        LittleEndian.putInt(bArr, i10 + 658, this.field_180_fcPgdMother);
        LittleEndian.putInt(bArr, i10 + 662, this.field_181_lcbPgdMother);
        LittleEndian.putInt(bArr, i10 + 666, this.field_182_fcBkdMother);
        LittleEndian.putInt(bArr, i10 + 670, this.field_183_lcbBkdMother);
        LittleEndian.putInt(bArr, i10 + 674, this.field_184_fcPgdFtn);
        LittleEndian.putInt(bArr, i10 + 678, this.field_185_lcbPgdFtn);
        LittleEndian.putInt(bArr, i10 + 682, this.field_186_fcBkdFtn);
        LittleEndian.putInt(bArr, i10 + 686, this.field_187_lcbBkdFtn);
        LittleEndian.putInt(bArr, i10 + 690, this.field_188_fcPgdEdn);
        LittleEndian.putInt(bArr, i10 + 694, this.field_189_lcbPgdEdn);
        LittleEndian.putInt(bArr, i10 + 698, this.field_190_fcBkdEdn);
        LittleEndian.putInt(bArr, i10 + 702, this.field_191_lcbBkdEdn);
        LittleEndian.putInt(bArr, i10 + TypedValues.TransitionType.TYPE_STAGGERED, this.field_192_fcSttbfIntlFld);
        LittleEndian.putInt(bArr, i10 + 710, this.field_193_lcbSttbfIntlFld);
        LittleEndian.putInt(bArr, i10 + 714, this.field_194_fcRouteSlip);
        LittleEndian.putInt(bArr, i10 + 718, this.field_195_lcbRouteSlip);
        LittleEndian.putInt(bArr, i10 + 722, this.field_196_fcSttbSavedBy);
        LittleEndian.putInt(bArr, i10 + 726, this.field_197_lcbSttbSavedBy);
        LittleEndian.putInt(bArr, i10 + 730, this.field_198_fcSttbFnm);
        LittleEndian.putInt(bArr, i10 + 734, this.field_199_lcbSttbFnm);
        LittleEndian.putInt(bArr, i10 + 738, this.field_200_fcPlcfLst);
        LittleEndian.putInt(bArr, i10 + 742, this.field_201_lcbPlcfLst);
        LittleEndian.putInt(bArr, i10 + 746, this.field_202_fcPlfLfo);
        LittleEndian.putInt(bArr, i10 + 750, this.field_203_lcbPlfLfo);
        LittleEndian.putInt(bArr, i10 + 754, this.field_204_fcPlcftxbxBkd);
        LittleEndian.putInt(bArr, i10 + 758, this.field_205_lcbPlcftxbxBkd);
        LittleEndian.putInt(bArr, i10 + 762, this.field_206_fcPlcftxbxHdrBkd);
        LittleEndian.putInt(bArr, i10 + 766, this.field_207_lcbPlcftxbxHdrBkd);
        LittleEndian.putInt(bArr, i10 + 770, this.field_208_fcDocUndo);
        LittleEndian.putInt(bArr, i10 + 774, this.field_209_lcbDocUndo);
        LittleEndian.putInt(bArr, i10 + 778, this.field_210_fcRgbuse);
        LittleEndian.putInt(bArr, i10 + 782, this.field_211_lcbRgbuse);
        LittleEndian.putInt(bArr, i10 + 786, this.field_212_fcUsp);
        LittleEndian.putInt(bArr, i10 + 790, this.field_213_lcbUsp);
        LittleEndian.putInt(bArr, i10 + 794, this.field_214_fcUskf);
        LittleEndian.putInt(bArr, i10 + 798, this.field_215_lcbUskf);
        LittleEndian.putInt(bArr, i10 + IMediaPlayer.MEDIA_INFO_METADATA_UPDATE, this.field_216_fcPlcupcRgbuse);
        LittleEndian.putInt(bArr, i10 + 806, this.field_217_lcbPlcupcRgbuse);
        LittleEndian.putInt(bArr, i10 + 810, this.field_218_fcPlcupcUsp);
        LittleEndian.putInt(bArr, i10 + 814, this.field_219_lcbPlcupcUsp);
        LittleEndian.putInt(bArr, i10 + 818, this.field_220_fcSttbGlsyStyle);
        LittleEndian.putInt(bArr, i10 + 822, this.field_221_lcbSttbGlsyStyle);
        LittleEndian.putInt(bArr, i10 + 826, this.field_222_fcPlgosl);
        LittleEndian.putInt(bArr, i10 + 830, this.field_223_lcbPlgosl);
        LittleEndian.putInt(bArr, i10 + 834, this.field_224_fcPlcocx);
        LittleEndian.putInt(bArr, i10 + 838, this.field_225_lcbPlcocx);
        LittleEndian.putInt(bArr, i10 + 842, this.field_226_fcPlcfbteLvc);
        LittleEndian.putInt(bArr, i10 + 846, this.field_227_lcbPlcfbteLvc);
        LittleEndian.putInt(bArr, i10 + 850, this.field_228_dwLowDateTime);
        LittleEndian.putInt(bArr, i10 + 854, this.field_229_dwHighDateTime);
        LittleEndian.putInt(bArr, i10 + 858, this.field_230_fcPlcflvc);
        LittleEndian.putInt(bArr, i10 + 862, this.field_231_lcbPlcflvc);
        LittleEndian.putInt(bArr, i10 + 866, this.field_232_fcPlcasumy);
        LittleEndian.putInt(bArr, i10 + 870, this.field_233_lcbPlcasumy);
        LittleEndian.putInt(bArr, i10 + 874, this.field_234_fcPlcfgram);
        LittleEndian.putInt(bArr, i10 + 878, this.field_235_lcbPlcfgram);
        LittleEndian.putInt(bArr, i10 + 882, this.field_236_fcSttbListNames);
        LittleEndian.putInt(bArr, i10 + 886, this.field_237_lcbSttbListNames);
        LittleEndian.putInt(bArr, i10 + 890, this.field_238_fcSttbfUssr);
        LittleEndian.putInt(bArr, i10 + 894, this.field_239_lcbSttbfUssr);
    }

    public void setCQuickSaves(byte b) {
        this.field_6_options = (short) cQuickSaves.setValue(this.field_6_options, b);
    }

    public void setCbMac(int i10) {
        this.field_31_cbMac = i10;
    }

    public void setCbSttbttmbd(int i10) {
        this.field_177_cbSttbttmbd = i10;
    }

    public void setCcpAtn(int i10) {
        this.field_38_ccpAtn = i10;
    }

    public void setCcpEdn(int i10) {
        this.field_39_ccpEdn = i10;
    }

    public void setCcpFtn(int i10) {
        this.field_35_ccpFtn = i10;
    }

    public void setCcpHdd(int i10) {
        this.field_36_ccpHdd = i10;
    }

    public void setCcpHdrTxbx(int i10) {
        this.field_41_ccpHdrTxbx = i10;
    }

    public void setCcpMcr(int i10) {
        this.field_37_ccpMcr = i10;
    }

    public void setCcpText(int i10) {
        this.field_34_ccpText = i10;
    }

    public void setCcpTxbx(int i10) {
        this.field_40_ccpTxbx = i10;
    }

    public void setCfclcb(int i10) {
        this.field_53_cfclcb = i10;
    }

    public void setChs(int i10) {
        this.field_11_chs = i10;
    }

    public void setChsTables(int i10) {
        this.field_12_chsTables = i10;
    }

    public void setClw(int i10) {
        this.field_30_clw = i10;
    }

    public void setCpnBteChp(int i10) {
        this.field_44_cpnBteChp = i10;
    }

    public void setCpnBteChp_W6(int i10) {
        this.field_22_cpnBteChp_W6 = i10;
    }

    public void setCpnBteLvc(int i10) {
        this.field_50_cpnBteLvc = i10;
    }

    public void setCpnBteLvc_W6(int i10) {
        this.field_28_cpnBteLvc_W6 = i10;
    }

    public void setCpnBtePap(int i10) {
        this.field_47_cpnBtePap = i10;
    }

    public void setCpnBtePap_W6(int i10) {
        this.field_25_cpnBtePap_W6 = i10;
    }

    public void setCsw(int i10) {
        this.field_15_csw = i10;
    }

    public void setDwHighDateTime(int i10) {
        this.field_229_dwHighDateTime = i10;
    }

    public void setDwLowDateTime(int i10) {
        this.field_228_dwLowDateTime = i10;
    }

    public void setEnvr(int i10) {
        this.field_9_envr = i10;
    }

    public void setFComplex(boolean z4) {
        this.field_6_options = (short) fComplex.setBoolean(this.field_6_options, z4);
    }

    public void setFCrypto(boolean z4) {
        this.field_6_options = (short) fCrypto.setBoolean(this.field_6_options, z4);
    }

    public void setFDot(boolean z4) {
        this.field_6_options = (short) fDot.setBoolean(this.field_6_options, z4);
    }

    public void setFEmptySpecial(boolean z4) {
        this.field_10_history = (short) fEmptySpecial.setBoolean(this.field_10_history, z4);
    }

    public void setFEncrypted(boolean z4) {
        this.field_6_options = (short) fEncrypted.setBoolean(this.field_6_options, z4);
    }

    public void setFExtChar(boolean z4) {
        this.field_6_options = (short) fExtChar.setBoolean(this.field_6_options, z4);
    }

    public void setFFarEast(boolean z4) {
        this.field_6_options = (short) fFarEast.setBoolean(this.field_6_options, z4);
    }

    public void setFFutureSavedUndo(boolean z4) {
        this.field_10_history = (short) fFutureSavedUndo.setBoolean(this.field_10_history, z4);
    }

    public void setFGlsy(boolean z4) {
        this.field_6_options = (short) fGlsy.setBoolean(this.field_6_options, z4);
    }

    public void setFHasPic(boolean z4) {
        this.field_6_options = (short) fHasPic.setBoolean(this.field_6_options, z4);
    }

    public void setFLoadOverride(boolean z4) {
        this.field_6_options = (short) fLoadOverride.setBoolean(this.field_6_options, z4);
    }

    public void setFLoadOverridePage(boolean z4) {
        this.field_10_history = (short) fLoadOverridePage.setBoolean(this.field_10_history, z4);
    }

    public void setFMac(boolean z4) {
        this.field_10_history = (short) fMac.setBoolean(this.field_10_history, z4);
    }

    public void setFReadOnlyRecommended(boolean z4) {
        this.field_6_options = (short) fReadOnlyRecommended.setBoolean(this.field_6_options, z4);
    }

    public void setFSpare0(byte b) {
        this.field_10_history = (short) fSpare0.setValue(this.field_10_history, b);
    }

    public void setFWhichTblStm(boolean z4) {
        this.field_6_options = (short) fWhichTblStm.setBoolean(this.field_6_options, z4);
    }

    public void setFWord97Saved(boolean z4) {
        this.field_10_history = (short) fWord97Saved.setBoolean(this.field_10_history, z4);
    }

    public void setFWriteReservation(boolean z4) {
        this.field_6_options = (short) fWriteReservation.setBoolean(this.field_6_options, z4);
    }

    public void setFcAutosaveSource(int i10) {
        this.field_124_fcAutosaveSource = i10;
    }

    public void setFcBkdEdn(int i10) {
        this.field_190_fcBkdEdn = i10;
    }

    public void setFcBkdFtn(int i10) {
        this.field_186_fcBkdFtn = i10;
    }

    public void setFcBkdMother(int i10) {
        this.field_182_fcBkdMother = i10;
    }

    public void setFcClx(int i10) {
        this.field_120_fcClx = i10;
    }

    public void setFcCmds(int i10) {
        this.field_102_fcCmds = i10;
    }

    public void setFcDggInfo(int i10) {
        this.field_154_fcDggInfo = i10;
    }

    public void setFcDocUndo(int i10) {
        this.field_208_fcDocUndo = i10;
    }

    public void setFcDop(int i10) {
        this.field_116_fcDop = i10;
    }

    public void setFcFormFldSttbs(int i10) {
        this.field_144_fcFormFldSttbs = i10;
    }

    public void setFcGrpXstAtnOwners(int i10) {
        this.field_126_fcGrpXstAtnOwners = i10;
    }

    public void setFcIslandFirst(int i10) {
        this.field_51_fcIslandFirst = i10;
    }

    public void setFcIslandLim(int i10) {
        this.field_52_fcIslandLim = i10;
    }

    public void setFcMac(int i10) {
        this.field_14_fcMac = i10;
    }

    public void setFcMin(int i10) {
        this.field_13_fcMin = i10;
    }

    public void setFcPgdEdn(int i10) {
        this.field_188_fcPgdEdn = i10;
    }

    public void setFcPgdFtn(int i10) {
        this.field_184_fcPgdFtn = i10;
    }

    public void setFcPgdMother(int i10) {
        this.field_180_fcPgdMother = i10;
    }

    public void setFcPlcasumy(int i10) {
        this.field_232_fcPlcasumy = i10;
    }

    public void setFcPlcdoaHdr(int i10) {
        this.field_132_fcPlcdoaHdr = i10;
    }

    public void setFcPlcdoaMom(int i10) {
        this.field_130_fcPlcdoaMom = i10;
    }

    public void setFcPlcfAtnbkf(int i10) {
        this.field_138_fcPlcfAtnbkf = i10;
    }

    public void setFcPlcfAtnbkl(int i10) {
        this.field_140_fcPlcfAtnbkl = i10;
    }

    public void setFcPlcfLst(int i10) {
        this.field_200_fcPlcfLst = i10;
    }

    public void setFcPlcfandRef(int i10) {
        this.field_62_fcPlcfandRef = i10;
    }

    public void setFcPlcfandTxt(int i10) {
        this.field_64_fcPlcfandTxt = i10;
    }

    public void setFcPlcfbkf(int i10) {
        this.field_98_fcPlcfbkf = i10;
    }

    public void setFcPlcfbkl(int i10) {
        this.field_100_fcPlcfbkl = i10;
    }

    public void setFcPlcfbteChpx(int i10) {
        this.field_78_fcPlcfbteChpx = i10;
    }

    public void setFcPlcfbteLvc(int i10) {
        this.field_226_fcPlcfbteLvc = i10;
    }

    public void setFcPlcfbtePapx(int i10) {
        this.field_80_fcPlcfbtePapx = i10;
    }

    public void setFcPlcfendRef(int i10) {
        this.field_146_fcPlcfendRef = i10;
    }

    public void setFcPlcfendTxt(int i10) {
        this.field_148_fcPlcfendTxt = i10;
    }

    public void setFcPlcffldAtn(int i10) {
        this.field_92_fcPlcffldAtn = i10;
    }

    public void setFcPlcffldEdn(int i10) {
        this.field_150_fcPlcffldEdn = i10;
    }

    public void setFcPlcffldFtn(int i10) {
        this.field_90_fcPlcffldFtn = i10;
    }

    public void setFcPlcffldHdr(int i10) {
        this.field_88_fcPlcffldHdr = i10;
    }

    public void setFcPlcffldHdrTxbx(int i10) {
        this.field_172_fcPlcffldHdrTxbx = i10;
    }

    public void setFcPlcffldMcr(int i10) {
        this.field_94_fcPlcffldMcr = i10;
    }

    public void setFcPlcffldMom(int i10) {
        this.field_86_fcPlcffldMom = i10;
    }

    public void setFcPlcffldTxbx(int i10) {
        this.field_168_fcPlcffldTxbx = i10;
    }

    public void setFcPlcffndRef(int i10) {
        this.field_58_fcPlcffndRef = i10;
    }

    public void setFcPlcffndTxt(int i10) {
        this.field_60_fcPlcffndTxt = i10;
    }

    public void setFcPlcfglsy(int i10) {
        this.field_74_fcPlcfglsy = i10;
    }

    public void setFcPlcfgram(int i10) {
        this.field_234_fcPlcfgram = i10;
    }

    public void setFcPlcfhdd(int i10) {
        this.field_76_fcPlcfhdd = i10;
    }

    public void setFcPlcfhdrtxbxTxt(int i10) {
        this.field_170_fcPlcfhdrtxbxTxt = i10;
    }

    public void setFcPlcflvc(int i10) {
        this.field_230_fcPlcflvc = i10;
    }

    public void setFcPlcfpgdEdn(int i10) {
        this.field_152_fcPlcfpgdEdn = i10;
    }

    public void setFcPlcfpgdFtn(int i10) {
        this.field_122_fcPlcfpgdFtn = i10;
    }

    public void setFcPlcfphe(int i10) {
        this.field_70_fcPlcfphe = i10;
    }

    public void setFcPlcfsea(int i10) {
        this.field_82_fcPlcfsea = i10;
    }

    public void setFcPlcfsed(int i10) {
        this.field_66_fcPlcfsed = i10;
    }

    public void setFcPlcfspl(int i10) {
        this.field_164_fcPlcfspl = i10;
    }

    public void setFcPlcftxbxBkd(int i10) {
        this.field_204_fcPlcftxbxBkd = i10;
    }

    public void setFcPlcftxbxHdrBkd(int i10) {
        this.field_206_fcPlcftxbxHdrBkd = i10;
    }

    public void setFcPlcftxbxTxt(int i10) {
        this.field_166_fcPlcftxbxTxt = i10;
    }

    public void setFcPlcfwkb(int i10) {
        this.field_162_fcPlcfwkb = i10;
    }

    public void setFcPlcmcr(int i10) {
        this.field_104_fcPlcmcr = i10;
    }

    public void setFcPlcocx(int i10) {
        this.field_224_fcPlcocx = i10;
    }

    public void setFcPlcpad(int i10) {
        this.field_68_fcPlcpad = i10;
    }

    public void setFcPlcspaHdr(int i10) {
        this.field_136_fcPlcspaHdr = i10;
    }

    public void setFcPlcspaMom(int i10) {
        this.field_134_fcPlcspaMom = i10;
    }

    public void setFcPlcupcRgbuse(int i10) {
        this.field_216_fcPlcupcRgbuse = i10;
    }

    public void setFcPlcupcUsp(int i10) {
        this.field_218_fcPlcupcUsp = i10;
    }

    public void setFcPlfLfo(int i10) {
        this.field_202_fcPlfLfo = i10;
    }

    public void setFcPlgosl(int i10) {
        this.field_222_fcPlgosl = i10;
    }

    public void setFcPms(int i10) {
        this.field_142_fcPms = i10;
    }

    public void setFcPrDrvr(int i10) {
        this.field_108_fcPrDrvr = i10;
    }

    public void setFcPrEnvLand(int i10) {
        this.field_112_fcPrEnvLand = i10;
    }

    public void setFcPrEnvPort(int i10) {
        this.field_110_fcPrEnvPort = i10;
    }

    public void setFcRgbuse(int i10) {
        this.field_210_fcRgbuse = i10;
    }

    public void setFcRouteSlip(int i10) {
        this.field_194_fcRouteSlip = i10;
    }

    public void setFcStshf(int i10) {
        this.field_56_fcStshf = i10;
    }

    public void setFcStshfOrig(int i10) {
        this.field_54_fcStshfOrig = i10;
    }

    public void setFcSttbAutoCaption(int i10) {
        this.field_160_fcSttbAutoCaption = i10;
    }

    public void setFcSttbCaption(int i10) {
        this.field_158_fcSttbCaption = i10;
    }

    public void setFcSttbFnm(int i10) {
        this.field_198_fcSttbFnm = i10;
    }

    public void setFcSttbGlsyStyle(int i10) {
        this.field_220_fcSttbGlsyStyle = i10;
    }

    public void setFcSttbListNames(int i10) {
        this.field_236_fcSttbListNames = i10;
    }

    public void setFcSttbSavedBy(int i10) {
        this.field_196_fcSttbSavedBy = i10;
    }

    public void setFcSttbfAssoc(int i10) {
        this.field_118_fcSttbfAssoc = i10;
    }

    public void setFcSttbfAtnbkmk(int i10) {
        this.field_128_fcSttbfAtnbkmk = i10;
    }

    public void setFcSttbfIntlFld(int i10) {
        this.field_192_fcSttbfIntlFld = i10;
    }

    public void setFcSttbfRMark(int i10) {
        this.field_156_fcSttbfRMark = i10;
    }

    public void setFcSttbfUssr(int i10) {
        this.field_238_fcSttbfUssr = i10;
    }

    public void setFcSttbfbkmk(int i10) {
        this.field_96_fcSttbfbkmk = i10;
    }

    public void setFcSttbfffn(int i10) {
        this.field_84_fcSttbfffn = i10;
    }

    public void setFcSttbfglsy(int i10) {
        this.field_72_fcSttbfglsy = i10;
    }

    public void setFcSttbfmcr(int i10) {
        this.field_106_fcSttbfmcr = i10;
    }

    public void setFcSttbttmbd(int i10) {
        this.field_176_fcSttbttmbd = i10;
    }

    public void setFcStwUser(int i10) {
        this.field_174_fcStwUser = i10;
    }

    public void setFcUnused(int i10) {
        this.field_178_fcUnused = i10;
    }

    public void setFcUskf(int i10) {
        this.field_214_fcUskf = i10;
    }

    public void setFcUsp(int i10) {
        this.field_212_fcUsp = i10;
    }

    public void setFcWss(int i10) {
        this.field_114_fcWss = i10;
    }

    public void setHistory(short s9) {
        this.field_10_history = s9;
    }

    public void setLKey(int i10) {
        this.field_8_lKey = i10;
    }

    public void setLProductCreated(int i10) {
        this.field_32_lProductCreated = i10;
    }

    public void setLProductRevised(int i10) {
        this.field_33_lProductRevised = i10;
    }

    public void setLcbAutosaveSource(int i10) {
        this.field_125_lcbAutosaveSource = i10;
    }

    public void setLcbBkdEdn(int i10) {
        this.field_191_lcbBkdEdn = i10;
    }

    public void setLcbBkdFtn(int i10) {
        this.field_187_lcbBkdFtn = i10;
    }

    public void setLcbBkdMother(int i10) {
        this.field_183_lcbBkdMother = i10;
    }

    public void setLcbClx(int i10) {
        this.field_121_lcbClx = i10;
    }

    public void setLcbCmds(int i10) {
        this.field_103_lcbCmds = i10;
    }

    public void setLcbDggInfo(int i10) {
        this.field_155_lcbDggInfo = i10;
    }

    public void setLcbDocUndo(int i10) {
        this.field_209_lcbDocUndo = i10;
    }

    public void setLcbDop(int i10) {
        this.field_117_lcbDop = i10;
    }

    public void setLcbFormFldSttbs(int i10) {
        this.field_145_lcbFormFldSttbs = i10;
    }

    public void setLcbGrpXstAtnOwners(int i10) {
        this.field_127_lcbGrpXstAtnOwners = i10;
    }

    public void setLcbPgdEdn(int i10) {
        this.field_189_lcbPgdEdn = i10;
    }

    public void setLcbPgdFtn(int i10) {
        this.field_185_lcbPgdFtn = i10;
    }

    public void setLcbPgdMother(int i10) {
        this.field_181_lcbPgdMother = i10;
    }

    public void setLcbPlcasumy(int i10) {
        this.field_233_lcbPlcasumy = i10;
    }

    public void setLcbPlcdoaHdr(int i10) {
        this.field_133_lcbPlcdoaHdr = i10;
    }

    public void setLcbPlcdoaMom(int i10) {
        this.field_131_lcbPlcdoaMom = i10;
    }

    public void setLcbPlcfAtnbkf(int i10) {
        this.field_139_lcbPlcfAtnbkf = i10;
    }

    public void setLcbPlcfAtnbkl(int i10) {
        this.field_141_lcbPlcfAtnbkl = i10;
    }

    public void setLcbPlcfLst(int i10) {
        this.field_201_lcbPlcfLst = i10;
    }

    public void setLcbPlcfandRef(int i10) {
        this.field_63_lcbPlcfandRef = i10;
    }

    public void setLcbPlcfandTxt(int i10) {
        this.field_65_lcbPlcfandTxt = i10;
    }

    public void setLcbPlcfbkf(int i10) {
        this.field_99_lcbPlcfbkf = i10;
    }

    public void setLcbPlcfbkl(int i10) {
        this.field_101_lcbPlcfbkl = i10;
    }

    public void setLcbPlcfbteChpx(int i10) {
        this.field_79_lcbPlcfbteChpx = i10;
    }

    public void setLcbPlcfbteLvc(int i10) {
        this.field_227_lcbPlcfbteLvc = i10;
    }

    public void setLcbPlcfbtePapx(int i10) {
        this.field_81_lcbPlcfbtePapx = i10;
    }

    public void setLcbPlcfendRef(int i10) {
        this.field_147_lcbPlcfendRef = i10;
    }

    public void setLcbPlcfendTxt(int i10) {
        this.field_149_lcbPlcfendTxt = i10;
    }

    public void setLcbPlcffldAtn(int i10) {
        this.field_93_lcbPlcffldAtn = i10;
    }

    public void setLcbPlcffldEdn(int i10) {
        this.field_151_lcbPlcffldEdn = i10;
    }

    public void setLcbPlcffldFtn(int i10) {
        this.field_91_lcbPlcffldFtn = i10;
    }

    public void setLcbPlcffldHdr(int i10) {
        this.field_89_lcbPlcffldHdr = i10;
    }

    public void setLcbPlcffldHdrTxbx(int i10) {
        this.field_173_lcbPlcffldHdrTxbx = i10;
    }

    public void setLcbPlcffldMcr(int i10) {
        this.field_95_lcbPlcffldMcr = i10;
    }

    public void setLcbPlcffldMom(int i10) {
        this.field_87_lcbPlcffldMom = i10;
    }

    public void setLcbPlcffldTxbx(int i10) {
        this.field_169_lcbPlcffldTxbx = i10;
    }

    public void setLcbPlcffndRef(int i10) {
        this.field_59_lcbPlcffndRef = i10;
    }

    public void setLcbPlcffndTxt(int i10) {
        this.field_61_lcbPlcffndTxt = i10;
    }

    public void setLcbPlcfglsy(int i10) {
        this.field_75_lcbPlcfglsy = i10;
    }

    public void setLcbPlcfgram(int i10) {
        this.field_235_lcbPlcfgram = i10;
    }

    public void setLcbPlcfhdd(int i10) {
        this.field_77_lcbPlcfhdd = i10;
    }

    public void setLcbPlcfhdrtxbxTxt(int i10) {
        this.field_171_lcbPlcfhdrtxbxTxt = i10;
    }

    public void setLcbPlcflvc(int i10) {
        this.field_231_lcbPlcflvc = i10;
    }

    public void setLcbPlcfpgdEdn(int i10) {
        this.field_153_lcbPlcfpgdEdn = i10;
    }

    public void setLcbPlcfpgdFtn(int i10) {
        this.field_123_lcbPlcfpgdFtn = i10;
    }

    public void setLcbPlcfphe(int i10) {
        this.field_71_lcbPlcfphe = i10;
    }

    public void setLcbPlcfsea(int i10) {
        this.field_83_lcbPlcfsea = i10;
    }

    public void setLcbPlcfsed(int i10) {
        this.field_67_lcbPlcfsed = i10;
    }

    public void setLcbPlcfspl(int i10) {
        this.field_165_lcbPlcfspl = i10;
    }

    public void setLcbPlcftxbxBkd(int i10) {
        this.field_205_lcbPlcftxbxBkd = i10;
    }

    public void setLcbPlcftxbxHdrBkd(int i10) {
        this.field_207_lcbPlcftxbxHdrBkd = i10;
    }

    public void setLcbPlcftxbxTxt(int i10) {
        this.field_167_lcbPlcftxbxTxt = i10;
    }

    public void setLcbPlcfwkb(int i10) {
        this.field_163_lcbPlcfwkb = i10;
    }

    public void setLcbPlcmcr(int i10) {
        this.field_105_lcbPlcmcr = i10;
    }

    public void setLcbPlcocx(int i10) {
        this.field_225_lcbPlcocx = i10;
    }

    public void setLcbPlcpad(int i10) {
        this.field_69_lcbPlcpad = i10;
    }

    public void setLcbPlcspaHdr(int i10) {
        this.field_137_lcbPlcspaHdr = i10;
    }

    public void setLcbPlcspaMom(int i10) {
        this.field_135_lcbPlcspaMom = i10;
    }

    public void setLcbPlcupcRgbuse(int i10) {
        this.field_217_lcbPlcupcRgbuse = i10;
    }

    public void setLcbPlcupcUsp(int i10) {
        this.field_219_lcbPlcupcUsp = i10;
    }

    public void setLcbPlfLfo(int i10) {
        this.field_203_lcbPlfLfo = i10;
    }

    public void setLcbPlgosl(int i10) {
        this.field_223_lcbPlgosl = i10;
    }

    public void setLcbPms(int i10) {
        this.field_143_lcbPms = i10;
    }

    public void setLcbPrDrvr(int i10) {
        this.field_109_lcbPrDrvr = i10;
    }

    public void setLcbPrEnvLand(int i10) {
        this.field_113_lcbPrEnvLand = i10;
    }

    public void setLcbPrEnvPort(int i10) {
        this.field_111_lcbPrEnvPort = i10;
    }

    public void setLcbRgbuse(int i10) {
        this.field_211_lcbRgbuse = i10;
    }

    public void setLcbRouteSlip(int i10) {
        this.field_195_lcbRouteSlip = i10;
    }

    public void setLcbStshf(int i10) {
        this.field_57_lcbStshf = i10;
    }

    public void setLcbStshfOrig(int i10) {
        this.field_55_lcbStshfOrig = i10;
    }

    public void setLcbSttbAutoCaption(int i10) {
        this.field_161_lcbSttbAutoCaption = i10;
    }

    public void setLcbSttbCaption(int i10) {
        this.field_159_lcbSttbCaption = i10;
    }

    public void setLcbSttbFnm(int i10) {
        this.field_199_lcbSttbFnm = i10;
    }

    public void setLcbSttbGlsyStyle(int i10) {
        this.field_221_lcbSttbGlsyStyle = i10;
    }

    public void setLcbSttbListNames(int i10) {
        this.field_237_lcbSttbListNames = i10;
    }

    public void setLcbSttbSavedBy(int i10) {
        this.field_197_lcbSttbSavedBy = i10;
    }

    public void setLcbSttbfAssoc(int i10) {
        this.field_119_lcbSttbfAssoc = i10;
    }

    public void setLcbSttbfAtnbkmk(int i10) {
        this.field_129_lcbSttbfAtnbkmk = i10;
    }

    public void setLcbSttbfIntlFld(int i10) {
        this.field_193_lcbSttbfIntlFld = i10;
    }

    public void setLcbSttbfRMark(int i10) {
        this.field_157_lcbSttbfRMark = i10;
    }

    public void setLcbSttbfUssr(int i10) {
        this.field_239_lcbSttbfUssr = i10;
    }

    public void setLcbSttbfbkmk(int i10) {
        this.field_97_lcbSttbfbkmk = i10;
    }

    public void setLcbSttbfffn(int i10) {
        this.field_85_lcbSttbfffn = i10;
    }

    public void setLcbSttbfglsy(int i10) {
        this.field_73_lcbSttbfglsy = i10;
    }

    public void setLcbSttbfmcr(int i10) {
        this.field_107_lcbSttbfmcr = i10;
    }

    public void setLcbStwUser(int i10) {
        this.field_175_lcbStwUser = i10;
    }

    public void setLcbUnused(int i10) {
        this.field_179_lcbUnused = i10;
    }

    public void setLcbUskf(int i10) {
        this.field_215_lcbUskf = i10;
    }

    public void setLcbUsp(int i10) {
        this.field_213_lcbUsp = i10;
    }

    public void setLcbWss(int i10) {
        this.field_115_lcbWss = i10;
    }

    public void setLid(int i10) {
        this.field_4_lid = i10;
    }

    public void setLidFE(int i10) {
        this.field_29_lidFE = i10;
    }

    public void setNFib(int i10) {
        this.field_2_nFib = i10;
    }

    public void setNFibBack(int i10) {
        this.field_7_nFibBack = i10;
    }

    public void setNProduct(int i10) {
        this.field_3_nProduct = i10;
    }

    public void setOptions(short s9) {
        this.field_6_options = s9;
    }

    public void setPnChpFirst(int i10) {
        this.field_43_pnChpFirst = i10;
    }

    public void setPnChpFirst_W6(int i10) {
        this.field_21_pnChpFirst_W6 = i10;
    }

    public void setPnFbpChpFirst(int i10) {
        this.field_42_pnFbpChpFirst = i10;
    }

    public void setPnFbpChpFirst_W6(int i10) {
        this.field_20_pnFbpChpFirst_W6 = i10;
    }

    public void setPnFbpLvcFirst(int i10) {
        this.field_48_pnFbpLvcFirst = i10;
    }

    public void setPnFbpLvcFirst_W6(int i10) {
        this.field_26_pnFbpLvcFirst_W6 = i10;
    }

    public void setPnFbpPapFirst(int i10) {
        this.field_45_pnFbpPapFirst = i10;
    }

    public void setPnFbpPapFirst_W6(int i10) {
        this.field_23_pnFbpPapFirst_W6 = i10;
    }

    public void setPnLvcFirst(int i10) {
        this.field_49_pnLvcFirst = i10;
    }

    public void setPnLvcFirst_W6(int i10) {
        this.field_27_pnLvcFirst_W6 = i10;
    }

    public void setPnNext(int i10) {
        this.field_5_pnNext = i10;
    }

    public void setPnPapFirst(int i10) {
        this.field_46_pnPapFirst = i10;
    }

    public void setPnPapFirst_W6(int i10) {
        this.field_24_pnPapFirst_W6 = i10;
    }

    public void setWIdent(int i10) {
        this.field_1_wIdent = i10;
    }

    public void setWMagicCreated(int i10) {
        this.field_16_wMagicCreated = i10;
    }

    public void setWMagicCreatedPrivate(int i10) {
        this.field_18_wMagicCreatedPrivate = i10;
    }

    public void setWMagicRevised(int i10) {
        this.field_17_wMagicRevised = i10;
    }

    public void setWMagicRevisedPrivate(int i10) {
        this.field_19_wMagicRevisedPrivate = i10;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[FIB]\n    .wIdent               = ");
        stringBuffer.append(HexDump.intToHex(getWIdent()));
        stringBuffer.append(" (");
        stringBuffer.append(getWIdent());
        stringBuffer.append(" )\n    .nFib                 = ");
        stringBuffer.append(HexDump.intToHex(getNFib()));
        stringBuffer.append(" (");
        stringBuffer.append(getNFib());
        stringBuffer.append(" )\n    .nProduct             = ");
        stringBuffer.append(HexDump.intToHex(getNProduct()));
        stringBuffer.append(" (");
        stringBuffer.append(getNProduct());
        stringBuffer.append(" )\n    .lid                  = ");
        stringBuffer.append(HexDump.intToHex(getLid()));
        stringBuffer.append(" (");
        stringBuffer.append(getLid());
        stringBuffer.append(" )\n    .pnNext               = ");
        stringBuffer.append(HexDump.intToHex(getPnNext()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnNext());
        stringBuffer.append(" )\n    .options              = ");
        stringBuffer.append(HexDump.shortToHex(getOptions()));
        stringBuffer.append(" (");
        stringBuffer.append((int) getOptions());
        stringBuffer.append(" )\n         .fDot                     = ");
        stringBuffer.append(isFDot());
        stringBuffer.append("\n         .fGlsy                    = ");
        stringBuffer.append(isFGlsy());
        stringBuffer.append("\n         .fComplex                 = ");
        stringBuffer.append(isFComplex());
        stringBuffer.append("\n         .fHasPic                  = ");
        stringBuffer.append(isFHasPic());
        stringBuffer.append("\n         .cQuickSaves              = ");
        stringBuffer.append((int) getCQuickSaves());
        stringBuffer.append("\n         .fEncrypted               = ");
        stringBuffer.append(isFEncrypted());
        stringBuffer.append("\n         .fWhichTblStm             = ");
        stringBuffer.append(isFWhichTblStm());
        stringBuffer.append("\n         .fReadOnlyRecommended     = ");
        stringBuffer.append(isFReadOnlyRecommended());
        stringBuffer.append("\n         .fWriteReservation        = ");
        stringBuffer.append(isFWriteReservation());
        stringBuffer.append("\n         .fExtChar                 = ");
        stringBuffer.append(isFExtChar());
        stringBuffer.append("\n         .fLoadOverride            = ");
        stringBuffer.append(isFLoadOverride());
        stringBuffer.append("\n         .fFarEast                 = ");
        stringBuffer.append(isFFarEast());
        stringBuffer.append("\n         .fCrypto                  = ");
        stringBuffer.append(isFCrypto());
        stringBuffer.append("\n    .nFibBack             = ");
        stringBuffer.append(HexDump.intToHex(getNFibBack()));
        stringBuffer.append(" (");
        stringBuffer.append(getNFibBack());
        stringBuffer.append(" )\n    .lKey                 = ");
        stringBuffer.append(HexDump.intToHex(getLKey()));
        stringBuffer.append(" (");
        stringBuffer.append(getLKey());
        stringBuffer.append(" )\n    .envr                 = ");
        stringBuffer.append(HexDump.intToHex(getEnvr()));
        stringBuffer.append(" (");
        stringBuffer.append(getEnvr());
        stringBuffer.append(" )\n    .history              = ");
        stringBuffer.append(HexDump.shortToHex(getHistory()));
        stringBuffer.append(" (");
        stringBuffer.append((int) getHistory());
        stringBuffer.append(" )\n         .fMac                     = ");
        stringBuffer.append(isFMac());
        stringBuffer.append("\n         .fEmptySpecial            = ");
        stringBuffer.append(isFEmptySpecial());
        stringBuffer.append("\n         .fLoadOverridePage        = ");
        stringBuffer.append(isFLoadOverridePage());
        stringBuffer.append("\n         .fFutureSavedUndo         = ");
        stringBuffer.append(isFFutureSavedUndo());
        stringBuffer.append("\n         .fWord97Saved             = ");
        stringBuffer.append(isFWord97Saved());
        stringBuffer.append("\n         .fSpare0                  = ");
        stringBuffer.append((int) getFSpare0());
        stringBuffer.append("\n    .chs                  = ");
        stringBuffer.append(HexDump.intToHex(getChs()));
        stringBuffer.append(" (");
        stringBuffer.append(getChs());
        stringBuffer.append(" )\n    .chsTables            = ");
        stringBuffer.append(HexDump.intToHex(getChsTables()));
        stringBuffer.append(" (");
        stringBuffer.append(getChsTables());
        stringBuffer.append(" )\n    .fcMin                = ");
        stringBuffer.append(HexDump.intToHex(getFcMin()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcMin());
        stringBuffer.append(" )\n    .fcMac                = ");
        stringBuffer.append(HexDump.intToHex(getFcMac()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcMac());
        stringBuffer.append(" )\n    .csw                  = ");
        stringBuffer.append(HexDump.intToHex(getCsw()));
        stringBuffer.append(" (");
        stringBuffer.append(getCsw());
        stringBuffer.append(" )\n    .wMagicCreated        = ");
        stringBuffer.append(HexDump.intToHex(getWMagicCreated()));
        stringBuffer.append(" (");
        stringBuffer.append(getWMagicCreated());
        stringBuffer.append(" )\n    .wMagicRevised        = ");
        stringBuffer.append(HexDump.intToHex(getWMagicRevised()));
        stringBuffer.append(" (");
        stringBuffer.append(getWMagicRevised());
        stringBuffer.append(" )\n    .wMagicCreatedPrivate = ");
        stringBuffer.append(HexDump.intToHex(getWMagicCreatedPrivate()));
        stringBuffer.append(" (");
        stringBuffer.append(getWMagicCreatedPrivate());
        stringBuffer.append(" )\n    .wMagicRevisedPrivate = ");
        stringBuffer.append(HexDump.intToHex(getWMagicRevisedPrivate()));
        stringBuffer.append(" (");
        stringBuffer.append(getWMagicRevisedPrivate());
        stringBuffer.append(" )\n    .pnFbpChpFirst_W6     = ");
        stringBuffer.append(HexDump.intToHex(getPnFbpChpFirst_W6()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnFbpChpFirst_W6());
        stringBuffer.append(" )\n    .pnChpFirst_W6        = ");
        stringBuffer.append(HexDump.intToHex(getPnChpFirst_W6()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnChpFirst_W6());
        stringBuffer.append(" )\n    .cpnBteChp_W6         = ");
        stringBuffer.append(HexDump.intToHex(getCpnBteChp_W6()));
        stringBuffer.append(" (");
        stringBuffer.append(getCpnBteChp_W6());
        stringBuffer.append(" )\n    .pnFbpPapFirst_W6     = ");
        stringBuffer.append(HexDump.intToHex(getPnFbpPapFirst_W6()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnFbpPapFirst_W6());
        stringBuffer.append(" )\n    .pnPapFirst_W6        = ");
        stringBuffer.append(HexDump.intToHex(getPnPapFirst_W6()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnPapFirst_W6());
        stringBuffer.append(" )\n    .cpnBtePap_W6         = ");
        stringBuffer.append(HexDump.intToHex(getCpnBtePap_W6()));
        stringBuffer.append(" (");
        stringBuffer.append(getCpnBtePap_W6());
        stringBuffer.append(" )\n    .pnFbpLvcFirst_W6     = ");
        stringBuffer.append(HexDump.intToHex(getPnFbpLvcFirst_W6()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnFbpLvcFirst_W6());
        stringBuffer.append(" )\n    .pnLvcFirst_W6        = ");
        stringBuffer.append(HexDump.intToHex(getPnLvcFirst_W6()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnLvcFirst_W6());
        stringBuffer.append(" )\n    .cpnBteLvc_W6         = ");
        stringBuffer.append(HexDump.intToHex(getCpnBteLvc_W6()));
        stringBuffer.append(" (");
        stringBuffer.append(getCpnBteLvc_W6());
        stringBuffer.append(" )\n    .lidFE                = ");
        stringBuffer.append(HexDump.intToHex(getLidFE()));
        stringBuffer.append(" (");
        stringBuffer.append(getLidFE());
        stringBuffer.append(" )\n    .clw                  = ");
        stringBuffer.append(HexDump.intToHex(getClw()));
        stringBuffer.append(" (");
        stringBuffer.append(getClw());
        stringBuffer.append(" )\n    .cbMac                = ");
        stringBuffer.append(HexDump.intToHex(getCbMac()));
        stringBuffer.append(" (");
        stringBuffer.append(getCbMac());
        stringBuffer.append(" )\n    .lProductCreated      = ");
        stringBuffer.append(HexDump.intToHex(getLProductCreated()));
        stringBuffer.append(" (");
        stringBuffer.append(getLProductCreated());
        stringBuffer.append(" )\n    .lProductRevised      = ");
        stringBuffer.append(HexDump.intToHex(getLProductRevised()));
        stringBuffer.append(" (");
        stringBuffer.append(getLProductRevised());
        stringBuffer.append(" )\n    .ccpText              = ");
        stringBuffer.append(HexDump.intToHex(getCcpText()));
        stringBuffer.append(" (");
        stringBuffer.append(getCcpText());
        stringBuffer.append(" )\n    .ccpFtn               = ");
        stringBuffer.append(HexDump.intToHex(getCcpFtn()));
        stringBuffer.append(" (");
        stringBuffer.append(getCcpFtn());
        stringBuffer.append(" )\n    .ccpHdd               = ");
        stringBuffer.append(HexDump.intToHex(getCcpHdd()));
        stringBuffer.append(" (");
        stringBuffer.append(getCcpHdd());
        stringBuffer.append(" )\n    .ccpMcr               = ");
        stringBuffer.append(HexDump.intToHex(getCcpMcr()));
        stringBuffer.append(" (");
        stringBuffer.append(getCcpMcr());
        stringBuffer.append(" )\n    .ccpAtn               = ");
        stringBuffer.append(HexDump.intToHex(getCcpAtn()));
        stringBuffer.append(" (");
        stringBuffer.append(getCcpAtn());
        stringBuffer.append(" )\n    .ccpEdn               = ");
        stringBuffer.append(HexDump.intToHex(getCcpEdn()));
        stringBuffer.append(" (");
        stringBuffer.append(getCcpEdn());
        stringBuffer.append(" )\n    .ccpTxbx              = ");
        stringBuffer.append(HexDump.intToHex(getCcpTxbx()));
        stringBuffer.append(" (");
        stringBuffer.append(getCcpTxbx());
        stringBuffer.append(" )\n    .ccpHdrTxbx           = ");
        stringBuffer.append(HexDump.intToHex(getCcpHdrTxbx()));
        stringBuffer.append(" (");
        stringBuffer.append(getCcpHdrTxbx());
        stringBuffer.append(" )\n    .pnFbpChpFirst        = ");
        stringBuffer.append(HexDump.intToHex(getPnFbpChpFirst()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnFbpChpFirst());
        stringBuffer.append(" )\n    .pnChpFirst           = ");
        stringBuffer.append(HexDump.intToHex(getPnChpFirst()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnChpFirst());
        stringBuffer.append(" )\n    .cpnBteChp            = ");
        stringBuffer.append(HexDump.intToHex(getCpnBteChp()));
        stringBuffer.append(" (");
        stringBuffer.append(getCpnBteChp());
        stringBuffer.append(" )\n    .pnFbpPapFirst        = ");
        stringBuffer.append(HexDump.intToHex(getPnFbpPapFirst()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnFbpPapFirst());
        stringBuffer.append(" )\n    .pnPapFirst           = ");
        stringBuffer.append(HexDump.intToHex(getPnPapFirst()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnPapFirst());
        stringBuffer.append(" )\n    .cpnBtePap            = ");
        stringBuffer.append(HexDump.intToHex(getCpnBtePap()));
        stringBuffer.append(" (");
        stringBuffer.append(getCpnBtePap());
        stringBuffer.append(" )\n    .pnFbpLvcFirst        = ");
        stringBuffer.append(HexDump.intToHex(getPnFbpLvcFirst()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnFbpLvcFirst());
        stringBuffer.append(" )\n    .pnLvcFirst           = ");
        stringBuffer.append(HexDump.intToHex(getPnLvcFirst()));
        stringBuffer.append(" (");
        stringBuffer.append(getPnLvcFirst());
        stringBuffer.append(" )\n    .cpnBteLvc            = ");
        stringBuffer.append(HexDump.intToHex(getCpnBteLvc()));
        stringBuffer.append(" (");
        stringBuffer.append(getCpnBteLvc());
        stringBuffer.append(" )\n    .fcIslandFirst        = ");
        stringBuffer.append(HexDump.intToHex(getFcIslandFirst()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcIslandFirst());
        stringBuffer.append(" )\n    .fcIslandLim          = ");
        stringBuffer.append(HexDump.intToHex(getFcIslandLim()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcIslandLim());
        stringBuffer.append(" )\n    .cfclcb               = ");
        stringBuffer.append(HexDump.intToHex(getCfclcb()));
        stringBuffer.append(" (");
        stringBuffer.append(getCfclcb());
        stringBuffer.append(" )\n    .fcStshfOrig          = ");
        stringBuffer.append(HexDump.intToHex(getFcStshfOrig()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcStshfOrig());
        stringBuffer.append(" )\n    .lcbStshfOrig         = ");
        stringBuffer.append(HexDump.intToHex(getLcbStshfOrig()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbStshfOrig());
        stringBuffer.append(" )\n    .fcStshf              = ");
        stringBuffer.append(HexDump.intToHex(getFcStshf()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcStshf());
        stringBuffer.append(" )\n    .lcbStshf             = ");
        stringBuffer.append(HexDump.intToHex(getLcbStshf()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbStshf());
        stringBuffer.append(" )\n    .fcPlcffndRef         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcffndRef()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcffndRef());
        stringBuffer.append(" )\n    .lcbPlcffndRef        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcffndRef()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcffndRef());
        stringBuffer.append(" )\n    .fcPlcffndTxt         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcffndTxt()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcffndTxt());
        stringBuffer.append(" )\n    .lcbPlcffndTxt        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcffndTxt()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcffndTxt());
        stringBuffer.append(" )\n    .fcPlcfandRef         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfandRef()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfandRef());
        stringBuffer.append(" )\n    .lcbPlcfandRef        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfandRef()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfandRef());
        stringBuffer.append(" )\n    .fcPlcfandTxt         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfandTxt()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfandTxt());
        stringBuffer.append(" )\n    .lcbPlcfandTxt        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfandTxt()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfandTxt());
        stringBuffer.append(" )\n    .fcPlcfsed            = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfsed()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfsed());
        stringBuffer.append(" )\n    .lcbPlcfsed           = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfsed()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfsed());
        stringBuffer.append(" )\n    .fcPlcpad             = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcpad()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcpad());
        stringBuffer.append(" )\n    .lcbPlcpad            = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcpad()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcpad());
        stringBuffer.append(" )\n    .fcPlcfphe            = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfphe()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfphe());
        stringBuffer.append(" )\n    .lcbPlcfphe           = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfphe()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfphe());
        stringBuffer.append(" )\n    .fcSttbfglsy          = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbfglsy()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbfglsy());
        stringBuffer.append(" )\n    .lcbSttbfglsy         = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbfglsy()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbfglsy());
        stringBuffer.append(" )\n    .fcPlcfglsy           = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfglsy()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfglsy());
        stringBuffer.append(" )\n    .lcbPlcfglsy          = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfglsy()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfglsy());
        stringBuffer.append(" )\n    .fcPlcfhdd            = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfhdd()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfhdd());
        stringBuffer.append(" )\n    .lcbPlcfhdd           = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfhdd()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfhdd());
        stringBuffer.append(" )\n    .fcPlcfbteChpx        = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfbteChpx()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfbteChpx());
        stringBuffer.append(" )\n    .lcbPlcfbteChpx       = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfbteChpx()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfbteChpx());
        stringBuffer.append(" )\n    .fcPlcfbtePapx        = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfbtePapx()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfbtePapx());
        stringBuffer.append(" )\n    .lcbPlcfbtePapx       = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfbtePapx()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfbtePapx());
        stringBuffer.append(" )\n    .fcPlcfsea            = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfsea()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfsea());
        stringBuffer.append(" )\n    .lcbPlcfsea           = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfsea()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfsea());
        stringBuffer.append(" )\n    .fcSttbfffn           = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbfffn()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbfffn());
        stringBuffer.append(" )\n    .lcbSttbfffn          = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbfffn()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbfffn());
        stringBuffer.append(" )\n    .fcPlcffldMom         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcffldMom()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcffldMom());
        stringBuffer.append(" )\n    .lcbPlcffldMom        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcffldMom()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcffldMom());
        stringBuffer.append(" )\n    .fcPlcffldHdr         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcffldHdr()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcffldHdr());
        stringBuffer.append(" )\n    .lcbPlcffldHdr        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcffldHdr()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcffldHdr());
        stringBuffer.append(" )\n    .fcPlcffldFtn         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcffldFtn()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcffldFtn());
        stringBuffer.append(" )\n    .lcbPlcffldFtn        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcffldFtn()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcffldFtn());
        stringBuffer.append(" )\n    .fcPlcffldAtn         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcffldAtn()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcffldAtn());
        stringBuffer.append(" )\n    .lcbPlcffldAtn        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcffldAtn()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcffldAtn());
        stringBuffer.append(" )\n    .fcPlcffldMcr         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcffldMcr()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcffldMcr());
        stringBuffer.append(" )\n    .lcbPlcffldMcr        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcffldMcr()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcffldMcr());
        stringBuffer.append(" )\n    .fcSttbfbkmk          = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbfbkmk()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbfbkmk());
        stringBuffer.append(" )\n    .lcbSttbfbkmk         = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbfbkmk()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbfbkmk());
        stringBuffer.append(" )\n    .fcPlcfbkf            = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfbkf()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfbkf());
        stringBuffer.append(" )\n    .lcbPlcfbkf           = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfbkf()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfbkf());
        stringBuffer.append(" )\n    .fcPlcfbkl            = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfbkl()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfbkl());
        stringBuffer.append(" )\n    .lcbPlcfbkl           = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfbkl()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfbkl());
        stringBuffer.append(" )\n    .fcCmds               = ");
        stringBuffer.append(HexDump.intToHex(getFcCmds()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcCmds());
        stringBuffer.append(" )\n    .lcbCmds              = ");
        stringBuffer.append(HexDump.intToHex(getLcbCmds()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbCmds());
        stringBuffer.append(" )\n    .fcPlcmcr             = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcmcr()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcmcr());
        stringBuffer.append(" )\n    .lcbPlcmcr            = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcmcr()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcmcr());
        stringBuffer.append(" )\n    .fcSttbfmcr           = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbfmcr()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbfmcr());
        stringBuffer.append(" )\n    .lcbSttbfmcr          = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbfmcr()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbfmcr());
        stringBuffer.append(" )\n    .fcPrDrvr             = ");
        stringBuffer.append(HexDump.intToHex(getFcPrDrvr()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPrDrvr());
        stringBuffer.append(" )\n    .lcbPrDrvr            = ");
        stringBuffer.append(HexDump.intToHex(getLcbPrDrvr()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPrDrvr());
        stringBuffer.append(" )\n    .fcPrEnvPort          = ");
        stringBuffer.append(HexDump.intToHex(getFcPrEnvPort()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPrEnvPort());
        stringBuffer.append(" )\n    .lcbPrEnvPort         = ");
        stringBuffer.append(HexDump.intToHex(getLcbPrEnvPort()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPrEnvPort());
        stringBuffer.append(" )\n    .fcPrEnvLand          = ");
        stringBuffer.append(HexDump.intToHex(getFcPrEnvLand()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPrEnvLand());
        stringBuffer.append(" )\n    .lcbPrEnvLand         = ");
        stringBuffer.append(HexDump.intToHex(getLcbPrEnvLand()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPrEnvLand());
        stringBuffer.append(" )\n    .fcWss                = ");
        stringBuffer.append(HexDump.intToHex(getFcWss()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcWss());
        stringBuffer.append(" )\n    .lcbWss               = ");
        stringBuffer.append(HexDump.intToHex(getLcbWss()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbWss());
        stringBuffer.append(" )\n    .fcDop                = ");
        stringBuffer.append(HexDump.intToHex(getFcDop()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcDop());
        stringBuffer.append(" )\n    .lcbDop               = ");
        stringBuffer.append(HexDump.intToHex(getLcbDop()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbDop());
        stringBuffer.append(" )\n    .fcSttbfAssoc         = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbfAssoc()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbfAssoc());
        stringBuffer.append(" )\n    .lcbSttbfAssoc        = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbfAssoc()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbfAssoc());
        stringBuffer.append(" )\n    .fcClx                = ");
        stringBuffer.append(HexDump.intToHex(getFcClx()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcClx());
        stringBuffer.append(" )\n    .lcbClx               = ");
        stringBuffer.append(HexDump.intToHex(getLcbClx()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbClx());
        stringBuffer.append(" )\n    .fcPlcfpgdFtn         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfpgdFtn()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfpgdFtn());
        stringBuffer.append(" )\n    .lcbPlcfpgdFtn        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfpgdFtn()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfpgdFtn());
        stringBuffer.append(" )\n    .fcAutosaveSource     = ");
        stringBuffer.append(HexDump.intToHex(getFcAutosaveSource()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcAutosaveSource());
        stringBuffer.append(" )\n    .lcbAutosaveSource    = ");
        stringBuffer.append(HexDump.intToHex(getLcbAutosaveSource()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbAutosaveSource());
        stringBuffer.append(" )\n    .fcGrpXstAtnOwners    = ");
        stringBuffer.append(HexDump.intToHex(getFcGrpXstAtnOwners()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcGrpXstAtnOwners());
        stringBuffer.append(" )\n    .lcbGrpXstAtnOwners   = ");
        stringBuffer.append(HexDump.intToHex(getLcbGrpXstAtnOwners()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbGrpXstAtnOwners());
        stringBuffer.append(" )\n    .fcSttbfAtnbkmk       = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbfAtnbkmk()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbfAtnbkmk());
        stringBuffer.append(" )\n    .lcbSttbfAtnbkmk      = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbfAtnbkmk()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbfAtnbkmk());
        stringBuffer.append(" )\n    .fcPlcdoaMom          = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcdoaMom()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcdoaMom());
        stringBuffer.append(" )\n    .lcbPlcdoaMom         = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcdoaMom()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcdoaMom());
        stringBuffer.append(" )\n    .fcPlcdoaHdr          = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcdoaHdr()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcdoaHdr());
        stringBuffer.append(" )\n    .lcbPlcdoaHdr         = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcdoaHdr()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcdoaHdr());
        stringBuffer.append(" )\n    .fcPlcspaMom          = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcspaMom()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcspaMom());
        stringBuffer.append(" )\n    .lcbPlcspaMom         = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcspaMom()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcspaMom());
        stringBuffer.append(" )\n    .fcPlcspaHdr          = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcspaHdr()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcspaHdr());
        stringBuffer.append(" )\n    .lcbPlcspaHdr         = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcspaHdr()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcspaHdr());
        stringBuffer.append(" )\n    .fcPlcfAtnbkf         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfAtnbkf()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfAtnbkf());
        stringBuffer.append(" )\n    .lcbPlcfAtnbkf        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfAtnbkf()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfAtnbkf());
        stringBuffer.append(" )\n    .fcPlcfAtnbkl         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfAtnbkl()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfAtnbkl());
        stringBuffer.append(" )\n    .lcbPlcfAtnbkl        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfAtnbkl()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfAtnbkl());
        stringBuffer.append(" )\n    .fcPms                = ");
        stringBuffer.append(HexDump.intToHex(getFcPms()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPms());
        stringBuffer.append(" )\n    .lcbPms               = ");
        stringBuffer.append(HexDump.intToHex(getLcbPms()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPms());
        stringBuffer.append(" )\n    .fcFormFldSttbs       = ");
        stringBuffer.append(HexDump.intToHex(getFcFormFldSttbs()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcFormFldSttbs());
        stringBuffer.append(" )\n    .lcbFormFldSttbs      = ");
        stringBuffer.append(HexDump.intToHex(getLcbFormFldSttbs()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbFormFldSttbs());
        stringBuffer.append(" )\n    .fcPlcfendRef         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfendRef()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfendRef());
        stringBuffer.append(" )\n    .lcbPlcfendRef        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfendRef()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfendRef());
        stringBuffer.append(" )\n    .fcPlcfendTxt         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfendTxt()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfendTxt());
        stringBuffer.append(" )\n    .lcbPlcfendTxt        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfendTxt()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfendTxt());
        stringBuffer.append(" )\n    .fcPlcffldEdn         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcffldEdn()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcffldEdn());
        stringBuffer.append(" )\n    .lcbPlcffldEdn        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcffldEdn()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcffldEdn());
        stringBuffer.append(" )\n    .fcPlcfpgdEdn         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfpgdEdn()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfpgdEdn());
        stringBuffer.append(" )\n    .lcbPlcfpgdEdn        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfpgdEdn()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfpgdEdn());
        stringBuffer.append(" )\n    .fcDggInfo            = ");
        stringBuffer.append(HexDump.intToHex(getFcDggInfo()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcDggInfo());
        stringBuffer.append(" )\n    .lcbDggInfo           = ");
        stringBuffer.append(HexDump.intToHex(getLcbDggInfo()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbDggInfo());
        stringBuffer.append(" )\n    .fcSttbfRMark         = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbfRMark()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbfRMark());
        stringBuffer.append(" )\n    .lcbSttbfRMark        = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbfRMark()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbfRMark());
        stringBuffer.append(" )\n    .fcSttbCaption        = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbCaption()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbCaption());
        stringBuffer.append(" )\n    .lcbSttbCaption       = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbCaption()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbCaption());
        stringBuffer.append(" )\n    .fcSttbAutoCaption    = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbAutoCaption()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbAutoCaption());
        stringBuffer.append(" )\n    .lcbSttbAutoCaption   = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbAutoCaption()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbAutoCaption());
        stringBuffer.append(" )\n    .fcPlcfwkb            = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfwkb()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfwkb());
        stringBuffer.append(" )\n    .lcbPlcfwkb           = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfwkb()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfwkb());
        stringBuffer.append(" )\n    .fcPlcfspl            = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfspl()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfspl());
        stringBuffer.append(" )\n    .lcbPlcfspl           = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfspl()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfspl());
        stringBuffer.append(" )\n    .fcPlcftxbxTxt        = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcftxbxTxt()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcftxbxTxt());
        stringBuffer.append(" )\n    .lcbPlcftxbxTxt       = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcftxbxTxt()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcftxbxTxt());
        stringBuffer.append(" )\n    .fcPlcffldTxbx        = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcffldTxbx()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcffldTxbx());
        stringBuffer.append(" )\n    .lcbPlcffldTxbx       = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcffldTxbx()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcffldTxbx());
        stringBuffer.append(" )\n    .fcPlcfhdrtxbxTxt     = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfhdrtxbxTxt()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfhdrtxbxTxt());
        stringBuffer.append(" )\n    .lcbPlcfhdrtxbxTxt    = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfhdrtxbxTxt()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfhdrtxbxTxt());
        stringBuffer.append(" )\n    .fcPlcffldHdrTxbx     = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcffldHdrTxbx()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcffldHdrTxbx());
        stringBuffer.append(" )\n    .lcbPlcffldHdrTxbx    = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcffldHdrTxbx()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcffldHdrTxbx());
        stringBuffer.append(" )\n    .fcStwUser            = ");
        stringBuffer.append(HexDump.intToHex(getFcStwUser()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcStwUser());
        stringBuffer.append(" )\n    .lcbStwUser           = ");
        stringBuffer.append(HexDump.intToHex(getLcbStwUser()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbStwUser());
        stringBuffer.append(" )\n    .fcSttbttmbd          = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbttmbd()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbttmbd());
        stringBuffer.append(" )\n    .cbSttbttmbd          = ");
        stringBuffer.append(HexDump.intToHex(getCbSttbttmbd()));
        stringBuffer.append(" (");
        stringBuffer.append(getCbSttbttmbd());
        stringBuffer.append(" )\n    .fcUnused             = ");
        stringBuffer.append(HexDump.intToHex(getFcUnused()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcUnused());
        stringBuffer.append(" )\n    .lcbUnused            = ");
        stringBuffer.append(HexDump.intToHex(getLcbUnused()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbUnused());
        stringBuffer.append(" )\n    .fcPgdMother          = ");
        stringBuffer.append(HexDump.intToHex(getFcPgdMother()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPgdMother());
        stringBuffer.append(" )\n    .lcbPgdMother         = ");
        stringBuffer.append(HexDump.intToHex(getLcbPgdMother()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPgdMother());
        stringBuffer.append(" )\n    .fcBkdMother          = ");
        stringBuffer.append(HexDump.intToHex(getFcBkdMother()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcBkdMother());
        stringBuffer.append(" )\n    .lcbBkdMother         = ");
        stringBuffer.append(HexDump.intToHex(getLcbBkdMother()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbBkdMother());
        stringBuffer.append(" )\n    .fcPgdFtn             = ");
        stringBuffer.append(HexDump.intToHex(getFcPgdFtn()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPgdFtn());
        stringBuffer.append(" )\n    .lcbPgdFtn            = ");
        stringBuffer.append(HexDump.intToHex(getLcbPgdFtn()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPgdFtn());
        stringBuffer.append(" )\n    .fcBkdFtn             = ");
        stringBuffer.append(HexDump.intToHex(getFcBkdFtn()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcBkdFtn());
        stringBuffer.append(" )\n    .lcbBkdFtn            = ");
        stringBuffer.append(HexDump.intToHex(getLcbBkdFtn()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbBkdFtn());
        stringBuffer.append(" )\n    .fcPgdEdn             = ");
        stringBuffer.append(HexDump.intToHex(getFcPgdEdn()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPgdEdn());
        stringBuffer.append(" )\n    .lcbPgdEdn            = ");
        stringBuffer.append(HexDump.intToHex(getLcbPgdEdn()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPgdEdn());
        stringBuffer.append(" )\n    .fcBkdEdn             = ");
        stringBuffer.append(HexDump.intToHex(getFcBkdEdn()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcBkdEdn());
        stringBuffer.append(" )\n    .lcbBkdEdn            = ");
        stringBuffer.append(HexDump.intToHex(getLcbBkdEdn()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbBkdEdn());
        stringBuffer.append(" )\n    .fcSttbfIntlFld       = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbfIntlFld()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbfIntlFld());
        stringBuffer.append(" )\n    .lcbSttbfIntlFld      = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbfIntlFld()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbfIntlFld());
        stringBuffer.append(" )\n    .fcRouteSlip          = ");
        stringBuffer.append(HexDump.intToHex(getFcRouteSlip()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcRouteSlip());
        stringBuffer.append(" )\n    .lcbRouteSlip         = ");
        stringBuffer.append(HexDump.intToHex(getLcbRouteSlip()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbRouteSlip());
        stringBuffer.append(" )\n    .fcSttbSavedBy        = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbSavedBy()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbSavedBy());
        stringBuffer.append(" )\n    .lcbSttbSavedBy       = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbSavedBy()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbSavedBy());
        stringBuffer.append(" )\n    .fcSttbFnm            = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbFnm()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbFnm());
        stringBuffer.append(" )\n    .lcbSttbFnm           = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbFnm()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbFnm());
        stringBuffer.append(" )\n    .fcPlcfLst            = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfLst()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfLst());
        stringBuffer.append(" )\n    .lcbPlcfLst           = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfLst()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfLst());
        stringBuffer.append(" )\n    .fcPlfLfo             = ");
        stringBuffer.append(HexDump.intToHex(getFcPlfLfo()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlfLfo());
        stringBuffer.append(" )\n    .lcbPlfLfo            = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlfLfo()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlfLfo());
        stringBuffer.append(" )\n    .fcPlcftxbxBkd        = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcftxbxBkd()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcftxbxBkd());
        stringBuffer.append(" )\n    .lcbPlcftxbxBkd       = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcftxbxBkd()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcftxbxBkd());
        stringBuffer.append(" )\n    .fcPlcftxbxHdrBkd     = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcftxbxHdrBkd()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcftxbxHdrBkd());
        stringBuffer.append(" )\n    .lcbPlcftxbxHdrBkd    = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcftxbxHdrBkd()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcftxbxHdrBkd());
        stringBuffer.append(" )\n    .fcDocUndo            = ");
        stringBuffer.append(HexDump.intToHex(getFcDocUndo()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcDocUndo());
        stringBuffer.append(" )\n    .lcbDocUndo           = ");
        stringBuffer.append(HexDump.intToHex(getLcbDocUndo()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbDocUndo());
        stringBuffer.append(" )\n    .fcRgbuse             = ");
        stringBuffer.append(HexDump.intToHex(getFcRgbuse()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcRgbuse());
        stringBuffer.append(" )\n    .lcbRgbuse            = ");
        stringBuffer.append(HexDump.intToHex(getLcbRgbuse()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbRgbuse());
        stringBuffer.append(" )\n    .fcUsp                = ");
        stringBuffer.append(HexDump.intToHex(getFcUsp()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcUsp());
        stringBuffer.append(" )\n    .lcbUsp               = ");
        stringBuffer.append(HexDump.intToHex(getLcbUsp()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbUsp());
        stringBuffer.append(" )\n    .fcUskf               = ");
        stringBuffer.append(HexDump.intToHex(getFcUskf()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcUskf());
        stringBuffer.append(" )\n    .lcbUskf              = ");
        stringBuffer.append(HexDump.intToHex(getLcbUskf()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbUskf());
        stringBuffer.append(" )\n    .fcPlcupcRgbuse       = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcupcRgbuse()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcupcRgbuse());
        stringBuffer.append(" )\n    .lcbPlcupcRgbuse      = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcupcRgbuse()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcupcRgbuse());
        stringBuffer.append(" )\n    .fcPlcupcUsp          = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcupcUsp()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcupcUsp());
        stringBuffer.append(" )\n    .lcbPlcupcUsp         = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcupcUsp()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcupcUsp());
        stringBuffer.append(" )\n    .fcSttbGlsyStyle      = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbGlsyStyle()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbGlsyStyle());
        stringBuffer.append(" )\n    .lcbSttbGlsyStyle     = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbGlsyStyle()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbGlsyStyle());
        stringBuffer.append(" )\n    .fcPlgosl             = ");
        stringBuffer.append(HexDump.intToHex(getFcPlgosl()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlgosl());
        stringBuffer.append(" )\n    .lcbPlgosl            = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlgosl()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlgosl());
        stringBuffer.append(" )\n    .fcPlcocx             = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcocx()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcocx());
        stringBuffer.append(" )\n    .lcbPlcocx            = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcocx()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcocx());
        stringBuffer.append(" )\n    .fcPlcfbteLvc         = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfbteLvc()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfbteLvc());
        stringBuffer.append(" )\n    .lcbPlcfbteLvc        = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfbteLvc()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfbteLvc());
        stringBuffer.append(" )\n    .dwLowDateTime        = ");
        stringBuffer.append(HexDump.intToHex(getDwLowDateTime()));
        stringBuffer.append(" (");
        stringBuffer.append(getDwLowDateTime());
        stringBuffer.append(" )\n    .dwHighDateTime       = ");
        stringBuffer.append(HexDump.intToHex(getDwHighDateTime()));
        stringBuffer.append(" (");
        stringBuffer.append(getDwHighDateTime());
        stringBuffer.append(" )\n    .fcPlcflvc            = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcflvc()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcflvc());
        stringBuffer.append(" )\n    .lcbPlcflvc           = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcflvc()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcflvc());
        stringBuffer.append(" )\n    .fcPlcasumy           = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcasumy()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcasumy());
        stringBuffer.append(" )\n    .lcbPlcasumy          = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcasumy()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcasumy());
        stringBuffer.append(" )\n    .fcPlcfgram           = ");
        stringBuffer.append(HexDump.intToHex(getFcPlcfgram()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcPlcfgram());
        stringBuffer.append(" )\n    .lcbPlcfgram          = ");
        stringBuffer.append(HexDump.intToHex(getLcbPlcfgram()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbPlcfgram());
        stringBuffer.append(" )\n    .fcSttbListNames      = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbListNames()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbListNames());
        stringBuffer.append(" )\n    .lcbSttbListNames     = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbListNames()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbListNames());
        stringBuffer.append(" )\n    .fcSttbfUssr          = ");
        stringBuffer.append(HexDump.intToHex(getFcSttbfUssr()));
        stringBuffer.append(" (");
        stringBuffer.append(getFcSttbfUssr());
        stringBuffer.append(" )\n    .lcbSttbfUssr         = ");
        stringBuffer.append(HexDump.intToHex(getLcbSttbfUssr()));
        stringBuffer.append(" (");
        stringBuffer.append(getLcbSttbfUssr());
        stringBuffer.append(" )\n[/FIB]\n");
        return stringBuffer.toString();
    }
}
