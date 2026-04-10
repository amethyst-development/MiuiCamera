package org.apache.poi.hwpf.sprm;

import java.util.ArrayList;
import java.util.Arrays;
import org.apache.poi.hwpf.usermodel.Paragraph;
import org.apache.poi.hwpf.usermodel.ParagraphProperties;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class ParagraphSprmCompressor {
    public static byte[] compressParagraphProperty(ParagraphProperties paragraphProperties, ParagraphProperties paragraphProperties2) {
        ArrayList arrayList = new ArrayList();
        int iAddSprm = paragraphProperties.getIstd() != paragraphProperties2.getIstd() ? SprmUtils.addSprm((short) 17920, paragraphProperties.getIstd(), null, arrayList) : 0;
        if (paragraphProperties.getJc() != paragraphProperties2.getJc()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_JC, paragraphProperties.getJc(), null, arrayList);
        }
        if (paragraphProperties.getFSideBySide() != paragraphProperties2.getFSideBySide()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FSIDEBYSIDE, paragraphProperties.getFSideBySide(), arrayList);
        }
        if (paragraphProperties.getFKeep() != paragraphProperties2.getFKeep()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FKEEP, paragraphProperties.getFKeep(), arrayList);
        }
        if (paragraphProperties.getFKeepFollow() != paragraphProperties2.getFKeepFollow()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FKEEPFOLLOW, paragraphProperties.getFKeepFollow(), arrayList);
        }
        if (paragraphProperties.getFPageBreakBefore() != paragraphProperties2.getFPageBreakBefore()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FPAGEBREAKBEFORE, paragraphProperties.getFPageBreakBefore(), arrayList);
        }
        if (paragraphProperties.getBrcl() != paragraphProperties2.getBrcl()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_BRCL, paragraphProperties.getBrcl(), null, arrayList);
        }
        if (paragraphProperties.getBrcp() != paragraphProperties2.getBrcp()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_BRCP, paragraphProperties.getBrcp(), null, arrayList);
        }
        if (paragraphProperties.getIlvl() != paragraphProperties2.getIlvl()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_ILVL, paragraphProperties.getIlvl(), null, arrayList);
        }
        if (paragraphProperties.getIlfo() != paragraphProperties2.getIlfo()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_ILFO, paragraphProperties.getIlfo(), null, arrayList);
        }
        if (paragraphProperties.getFNoLnn() != paragraphProperties2.getFNoLnn()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FNOLINENUMB, paragraphProperties.getFNoLnn(), arrayList);
        }
        if (paragraphProperties.getItbdMac() == paragraphProperties2.getItbdMac() && Arrays.equals(paragraphProperties.getRgdxaTab(), paragraphProperties2.getRgdxaTab())) {
            Arrays.equals(paragraphProperties.getRgtbd(), paragraphProperties2.getRgtbd());
        }
        if (paragraphProperties.getDxaLeft() != paragraphProperties2.getDxaLeft()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_DXALEFT, paragraphProperties.getDxaLeft(), null, arrayList);
        }
        if (paragraphProperties.getDxaLeft1() != paragraphProperties2.getDxaLeft1()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_DXALEFT1, paragraphProperties.getDxaLeft1(), null, arrayList);
        }
        if (paragraphProperties.getDxaRight() != paragraphProperties2.getDxaRight()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_DXARIGHT, paragraphProperties.getDxaRight(), null, arrayList);
        }
        if (paragraphProperties.getDxcLeft() != paragraphProperties2.getDxcLeft()) {
            iAddSprm += SprmUtils.addSprm((short) 17494, paragraphProperties.getDxcLeft(), null, arrayList);
        }
        if (paragraphProperties.getDxcLeft1() != paragraphProperties2.getDxcLeft1()) {
            iAddSprm += SprmUtils.addSprm((short) 17495, paragraphProperties.getDxcLeft1(), null, arrayList);
        }
        if (paragraphProperties.getDxcRight() != paragraphProperties2.getDxcRight()) {
            iAddSprm += SprmUtils.addSprm((short) 17493, paragraphProperties.getDxcRight(), null, arrayList);
        }
        if (!paragraphProperties.getLspd().equals(paragraphProperties2.getLspd())) {
            byte[] bArr = new byte[4];
            paragraphProperties.getLspd().serialize(bArr, 0);
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_DYALINE, LittleEndian.getInt(bArr), null, arrayList);
        }
        if (paragraphProperties.getDyaBefore() != paragraphProperties2.getDyaBefore()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_DYABEFORE, paragraphProperties.getDyaBefore(), null, arrayList);
        }
        if (paragraphProperties.getDyaAfter() != paragraphProperties2.getDyaAfter()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_DYAAFTER, paragraphProperties.getDyaAfter(), null, arrayList);
        }
        if (paragraphProperties.getFDyaBeforeAuto() != paragraphProperties2.getFDyaBeforeAuto()) {
            iAddSprm += SprmUtils.addSprm((short) 9307, paragraphProperties.getFDyaBeforeAuto(), arrayList);
        }
        if (paragraphProperties.getFDyaAfterAuto() != paragraphProperties2.getFDyaAfterAuto()) {
            iAddSprm += SprmUtils.addSprm((short) 9308, paragraphProperties.getFDyaAfterAuto(), arrayList);
        }
        if (paragraphProperties.getFInTable() != paragraphProperties2.getFInTable()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FINTABLE, paragraphProperties.getFInTable(), arrayList);
        }
        if (paragraphProperties.getFTtp() != paragraphProperties2.getFTtp()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FTTP, paragraphProperties.getFTtp(), arrayList);
        }
        if (paragraphProperties.getDxaAbs() != paragraphProperties2.getDxaAbs()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_DXAABS, paragraphProperties.getDxaAbs(), null, arrayList);
        }
        if (paragraphProperties.getDyaAbs() != paragraphProperties2.getDyaAbs()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_DYAABS, paragraphProperties.getDyaAbs(), null, arrayList);
        }
        if (paragraphProperties.getDxaWidth() != paragraphProperties2.getDxaWidth()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_DXAWIDTH, paragraphProperties.getDxaWidth(), null, arrayList);
        }
        if (paragraphProperties.getWr() != paragraphProperties2.getWr()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_WR, paragraphProperties.getWr(), null, arrayList);
        }
        if (paragraphProperties.getBrcBar().equals(paragraphProperties2.getBrcBar())) {
            iAddSprm += SprmUtils.addSprm((short) 25640, paragraphProperties.getBrcBar().toInt(), null, arrayList);
        }
        if (!paragraphProperties.getBrcBottom().equals(paragraphProperties2.getBrcBottom())) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_BRCBOTTOM, paragraphProperties.getBrcBottom().toInt(), null, arrayList);
        }
        if (!paragraphProperties.getBrcLeft().equals(paragraphProperties2.getBrcLeft())) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_BRCLEFT, paragraphProperties.getBrcLeft().toInt(), null, arrayList);
        }
        if (!paragraphProperties.getBrcRight().equals(paragraphProperties2.getBrcRight())) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_BRCRIGHT, paragraphProperties.getBrcRight().toInt(), null, arrayList);
        }
        if (!paragraphProperties.getBrcTop().equals(paragraphProperties2.getBrcTop())) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_BRCTOP, paragraphProperties.getBrcTop().toInt(), null, arrayList);
        }
        if (paragraphProperties.getFNoAutoHyph() != paragraphProperties2.getFNoAutoHyph()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FNOAUTOHYPH, paragraphProperties.getFNoAutoHyph(), arrayList);
        }
        if (paragraphProperties.getDyaHeight() != paragraphProperties2.getDyaHeight() || paragraphProperties.getFMinHeight() != paragraphProperties2.getFMinHeight()) {
            short dyaHeight = (short) paragraphProperties.getDyaHeight();
            if (paragraphProperties.getFMinHeight()) {
                dyaHeight = (short) (dyaHeight | Short.MIN_VALUE);
            }
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_WHEIGHTABS, dyaHeight, null, arrayList);
        }
        if (paragraphProperties.getDcs() != null && !paragraphProperties.getDcs().equals(paragraphProperties2.getDcs())) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_DCS, paragraphProperties.getDcs().toShort(), null, arrayList);
        }
        if (paragraphProperties.getDyaFromText() != paragraphProperties2.getDyaFromText()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_DYAFROMTEXT, paragraphProperties.getDyaFromText(), null, arrayList);
        }
        if (paragraphProperties.getDxaFromText() != paragraphProperties2.getDxaFromText()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_DXAFROMTEXT, paragraphProperties.getDxaFromText(), null, arrayList);
        }
        if (paragraphProperties.getFLocked() != paragraphProperties2.getFLocked()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FLOCKED, paragraphProperties.getFLocked(), arrayList);
        }
        if (paragraphProperties.getFWidowControl() != paragraphProperties2.getFWidowControl()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FWIDOWCONTROL, paragraphProperties.getFWidowControl(), arrayList);
        }
        if (paragraphProperties.getFKinsoku() != paragraphProperties2.getFKinsoku()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FKINSOKU, paragraphProperties.getDyaBefore(), null, arrayList);
        }
        if (paragraphProperties.getFWordWrap() != paragraphProperties2.getFWordWrap()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FWORDWRAP, paragraphProperties.getFWordWrap(), arrayList);
        }
        if (paragraphProperties.getFOverflowPunct() != paragraphProperties2.getFOverflowPunct()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FOVERFLOWPUNCT, paragraphProperties.getFOverflowPunct(), arrayList);
        }
        if (paragraphProperties.getFTopLinePunct() != paragraphProperties2.getFTopLinePunct()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FTOPLINEPUNCT, paragraphProperties.getFTopLinePunct(), arrayList);
        }
        if (paragraphProperties.getFAutoSpaceDE() != paragraphProperties2.getFAutoSpaceDE()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_AUTOSPACEDE, paragraphProperties.getFAutoSpaceDE(), arrayList);
        }
        if (paragraphProperties.getFAutoSpaceDN() != paragraphProperties2.getFAutoSpaceDN()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_AUTOSPACEDN, paragraphProperties.getFAutoSpaceDN(), arrayList);
        }
        if (paragraphProperties.getWAlignFont() != paragraphProperties2.getWAlignFont()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_WALIGNFONT, paragraphProperties.getWAlignFont(), null, arrayList);
        }
        if (paragraphProperties.isFBackward() != paragraphProperties2.isFBackward() || paragraphProperties.isFVertical() != paragraphProperties2.isFVertical() || paragraphProperties.isFRotateFont() != paragraphProperties2.isFRotateFont()) {
            int i10 = paragraphProperties.isFBackward() ? 2 : 0;
            if (paragraphProperties.isFVertical()) {
                i10 |= 1;
            }
            if (paragraphProperties.isFRotateFont()) {
                i10 |= 4;
            }
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FRAMETEXTFLOW, i10, null, arrayList);
        }
        if (!Arrays.equals(paragraphProperties.getAnld(), paragraphProperties2.getAnld())) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_ANLD, 0, paragraphProperties.getAnld(), arrayList);
        }
        if (paragraphProperties.getFPropRMark() != paragraphProperties2.getFPropRMark() || paragraphProperties.getIbstPropRMark() != paragraphProperties2.getIbstPropRMark() || !paragraphProperties.getDttmPropRMark().equals(paragraphProperties2.getDttmPropRMark())) {
            byte[] bArr2 = new byte[7];
            bArr2[0] = paragraphProperties.getFPropRMark() ? (byte) 1 : (byte) 0;
            LittleEndian.putShort(bArr2, 1, (short) paragraphProperties.getIbstPropRMark());
            paragraphProperties.getDttmPropRMark().serialize(bArr2, 3);
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_PROPRMARK, 0, bArr2, arrayList);
        }
        if (paragraphProperties.getLvl() != paragraphProperties2.getLvl()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_OUTLVL, paragraphProperties.getLvl(), null, arrayList);
        }
        if (paragraphProperties.getFBiDi() != paragraphProperties2.getFBiDi()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FBIDI, paragraphProperties.getFBiDi(), arrayList);
        }
        if (paragraphProperties.getFNumRMIns() != paragraphProperties2.getFNumRMIns()) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_FNUMRMLNS, paragraphProperties.getFNumRMIns(), arrayList);
        }
        if (!Arrays.equals(paragraphProperties.getNumrm(), paragraphProperties2.getNumrm())) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_NUMRM, 0, paragraphProperties.getNumrm(), arrayList);
        }
        if (paragraphProperties.getFInnerTableCell() != paragraphProperties2.getFInnerTableCell()) {
            iAddSprm += SprmUtils.addSprm((short) 9291, paragraphProperties.getFInnerTableCell(), arrayList);
        }
        if (paragraphProperties.getFTtpEmbedded() != paragraphProperties2.getFTtpEmbedded()) {
            iAddSprm += SprmUtils.addSprm((short) 9292, paragraphProperties.getFTtpEmbedded(), arrayList);
        }
        if (paragraphProperties.getShd() != null && !paragraphProperties.getShd().equals(paragraphProperties2.getShd())) {
            iAddSprm += SprmUtils.addSprm(Paragraph.SPRM_SHD, 0, paragraphProperties.getShd().serialize(), arrayList);
        }
        if (paragraphProperties.getItap() != paragraphProperties2.getItap()) {
            iAddSprm += SprmUtils.addSprm((short) 26185, paragraphProperties.getItap(), null, arrayList);
        }
        if (paragraphProperties.getRsid() != paragraphProperties2.getRsid()) {
            byte[] bArr3 = new byte[4];
            LittleEndian.putUInt(bArr3, paragraphProperties.getRsid());
            iAddSprm += SprmUtils.addSprm((short) 25703, 0, bArr3, arrayList);
        }
        return SprmUtils.getGrpprl(arrayList, iAddSprm);
    }
}
