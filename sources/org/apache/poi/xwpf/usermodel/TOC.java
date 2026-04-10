package org.apache.poi.xwpf.usermodel;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.math.BigInteger;
import org.apache.poi.util.Internal;
import org.apache.xmlbeans.impl.xb.xmlschema.SpaceAttribute;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFonts;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTP;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTR;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtBlock;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTabStop;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTText;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STFldCharType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTabJc;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTabTlc;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTheme;

/* JADX INFO: loaded from: classes7.dex */
public class TOC {
    CTSdtBlock block;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TOC() {
        this(CTSdtBlock.Factory.newInstance());
    }

    public void addRow(int i10, String str, int i11, String str2) {
        CTP ctpAddNewP = this.block.getSdtContent().addNewP();
        ctpAddNewP.setRsidR("00EF7E24".getBytes());
        ctpAddNewP.setRsidRDefault("00EF7E24".getBytes());
        CTPPr cTPPrAddNewPPr = ctpAddNewP.addNewPPr();
        cTPPrAddNewPPr.addNewPStyle().setVal("TOC" + i10);
        CTTabStop cTTabStopAddNewTab = cTPPrAddNewPPr.addNewTabs().addNewTab();
        cTTabStopAddNewTab.setVal(STTabJc.RIGHT);
        cTTabStopAddNewTab.setLeader(STTabTlc.DOT);
        cTTabStopAddNewTab.setPos(new BigInteger("8290"));
        cTPPrAddNewPPr.addNewRPr().addNewNoProof();
        CTR ctrAddNewR = ctpAddNewP.addNewR();
        ctrAddNewR.addNewRPr().addNewNoProof();
        ctrAddNewR.addNewT().setStringValue(str);
        CTR ctrAddNewR2 = ctpAddNewP.addNewR();
        ctrAddNewR2.addNewRPr().addNewNoProof();
        ctrAddNewR2.addNewTab();
        CTR ctrAddNewR3 = ctpAddNewP.addNewR();
        ctrAddNewR3.addNewRPr().addNewNoProof();
        ctrAddNewR3.addNewFldChar().setFldCharType(STFldCharType.BEGIN);
        CTR ctrAddNewR4 = ctpAddNewP.addNewR();
        ctrAddNewR4.addNewRPr().addNewNoProof();
        CTText cTTextAddNewInstrText = ctrAddNewR4.addNewInstrText();
        cTTextAddNewInstrText.setSpace(SpaceAttribute.Space.PRESERVE);
        cTTextAddNewInstrText.setStringValue(" PAGEREF _Toc" + str2 + " \\h ");
        ctpAddNewP.addNewR().addNewRPr().addNewNoProof();
        CTR ctrAddNewR5 = ctpAddNewP.addNewR();
        ctrAddNewR5.addNewRPr().addNewNoProof();
        ctrAddNewR5.addNewFldChar().setFldCharType(STFldCharType.SEPARATE);
        CTR ctrAddNewR6 = ctpAddNewP.addNewR();
        ctrAddNewR6.addNewRPr().addNewNoProof();
        ctrAddNewR6.addNewT().setStringValue(Integer.valueOf(i11).toString());
        CTR ctrAddNewR7 = ctpAddNewP.addNewR();
        ctrAddNewR7.addNewRPr().addNewNoProof();
        ctrAddNewR7.addNewFldChar().setFldCharType(STFldCharType.END);
    }

    @Internal
    public CTSdtBlock getBlock() {
        return this.block;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TOC(CTSdtBlock cTSdtBlock) {
        this.block = cTSdtBlock;
        CTSdtPr cTSdtPrAddNewSdtPr = cTSdtBlock.addNewSdtPr();
        cTSdtPrAddNewSdtPr.addNewId().setVal(new BigInteger("4844945"));
        cTSdtPrAddNewSdtPr.addNewDocPartObj().addNewDocPartGallery().setVal("Table of contents");
        CTRPr cTRPrAddNewRPr = cTSdtBlock.addNewSdtEndPr().addNewRPr();
        CTFonts cTFontsAddNewRFonts = cTRPrAddNewRPr.addNewRFonts();
        STTheme.Enum r12 = STTheme.MINOR_H_ANSI;
        cTFontsAddNewRFonts.setAsciiTheme(r12);
        cTFontsAddNewRFonts.setEastAsiaTheme(r12);
        cTFontsAddNewRFonts.setHAnsiTheme(r12);
        cTFontsAddNewRFonts.setCstheme(STTheme.MINOR_BIDI);
        CTOnOff cTOnOffAddNewB = cTRPrAddNewRPr.addNewB();
        STOnOff.Enum r13 = STOnOff.OFF;
        cTOnOffAddNewB.setVal(r13);
        cTRPrAddNewRPr.addNewBCs().setVal(r13);
        cTRPrAddNewRPr.addNewColor().setVal(TtmlNode.TEXT_EMPHASIS_AUTO);
        cTRPrAddNewRPr.addNewSz().setVal(new BigInteger("24"));
        cTRPrAddNewRPr.addNewSzCs().setVal(new BigInteger("24"));
        CTP ctpAddNewP = cTSdtBlock.addNewSdtContent().addNewP();
        ctpAddNewP.setRsidR("00EF7E24".getBytes());
        ctpAddNewP.setRsidRDefault("00EF7E24".getBytes());
        ctpAddNewP.addNewPPr().addNewPStyle().setVal("TOCHeading");
        ctpAddNewP.addNewR().addNewT().setStringValue("Table of Contents");
    }
}
