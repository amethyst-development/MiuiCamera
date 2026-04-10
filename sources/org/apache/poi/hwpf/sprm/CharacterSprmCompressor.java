package org.apache.poi.hwpf.sprm;

import java.util.ArrayList;
import org.apache.poi.hwpf.usermodel.CharacterProperties;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class CharacterSprmCompressor {
    public static byte[] compressCharacterProperty(CharacterProperties characterProperties, CharacterProperties characterProperties2) {
        ArrayList arrayList = new ArrayList();
        int iAddSprm = characterProperties.isFRMarkDel() != characterProperties2.isFRMarkDel() ? SprmUtils.addSprm((short) 2048, characterProperties.isFRMarkDel() ? 1 : 0, null, arrayList) : 0;
        if (characterProperties.isFRMark() != characterProperties2.isFRMark()) {
            iAddSprm += SprmUtils.addSprm((short) 2049, characterProperties.isFRMark() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFFldVanish() != characterProperties2.isFFldVanish()) {
            iAddSprm += SprmUtils.addSprm((short) 2050, characterProperties.isFFldVanish() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFSpec() != characterProperties2.isFSpec() || characterProperties.getFcPic() != characterProperties2.getFcPic()) {
            iAddSprm += SprmUtils.addSprm((short) 27139, characterProperties.getFcPic(), null, arrayList);
        }
        if (characterProperties.getIbstRMark() != characterProperties2.getIbstRMark()) {
            iAddSprm += SprmUtils.addSprm((short) 18436, characterProperties.getIbstRMark(), null, arrayList);
        }
        if (!characterProperties.getDttmRMark().equals(characterProperties2.getDttmRMark())) {
            byte[] bArr = new byte[4];
            characterProperties.getDttmRMark().serialize(bArr, 0);
            iAddSprm += SprmUtils.addSprm((short) 26629, LittleEndian.getInt(bArr), null, arrayList);
        }
        if (characterProperties.isFData() != characterProperties2.isFData()) {
            iAddSprm += SprmUtils.addSprm((short) 2054, characterProperties.isFData() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFSpec() && characterProperties.getFtcSym() != 0) {
            byte[] bArr2 = new byte[4];
            LittleEndian.putShort(bArr2, 0, (short) characterProperties.getFtcSym());
            LittleEndian.putShort(bArr2, 2, (short) characterProperties.getXchSym());
            iAddSprm += SprmUtils.addSprm((short) 27145, 0, bArr2, arrayList);
        }
        if (characterProperties.isFOle2() != characterProperties.isFOle2()) {
            iAddSprm += SprmUtils.addSprm((short) 2058, characterProperties.isFOle2() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.getIcoHighlight() != characterProperties2.getIcoHighlight()) {
            iAddSprm += SprmUtils.addSprm((short) 10764, characterProperties.getIcoHighlight(), null, arrayList);
        }
        if (characterProperties.getFcObj() != characterProperties2.getFcObj()) {
            iAddSprm += SprmUtils.addSprm((short) 26638, characterProperties.getFcObj(), null, arrayList);
        }
        if (characterProperties.getIstd() != characterProperties2.getIstd()) {
            iAddSprm += SprmUtils.addSprm((short) 18992, characterProperties.getIstd(), null, arrayList);
        }
        if (characterProperties.isFBold() != characterProperties2.isFBold()) {
            iAddSprm += SprmUtils.addSprm((short) 2101, characterProperties.isFBold() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFItalic() != characterProperties2.isFItalic()) {
            iAddSprm += SprmUtils.addSprm((short) 2102, characterProperties.isFItalic() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFStrike() != characterProperties2.isFStrike()) {
            iAddSprm += SprmUtils.addSprm((short) 2103, characterProperties.isFStrike() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFOutline() != characterProperties2.isFOutline()) {
            iAddSprm += SprmUtils.addSprm((short) 2104, characterProperties.isFOutline() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFShadow() != characterProperties2.isFShadow()) {
            iAddSprm += SprmUtils.addSprm((short) 2105, characterProperties.isFShadow() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFSmallCaps() != characterProperties2.isFSmallCaps()) {
            iAddSprm += SprmUtils.addSprm((short) 2106, characterProperties.isFSmallCaps() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFCaps() != characterProperties2.isFCaps()) {
            iAddSprm += SprmUtils.addSprm((short) 2107, characterProperties.isFCaps() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFVanish() != characterProperties2.isFVanish()) {
            iAddSprm += SprmUtils.addSprm((short) 2108, characterProperties.isFVanish() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.getKul() != characterProperties2.getKul()) {
            iAddSprm += SprmUtils.addSprm((short) 10814, characterProperties.getKul(), null, arrayList);
        }
        if (characterProperties.getDxaSpace() != characterProperties2.getDxaSpace()) {
            iAddSprm += SprmUtils.addSprm((short) -30656, characterProperties.getDxaSpace(), null, arrayList);
        }
        if (characterProperties.getIco() != characterProperties2.getIco()) {
            iAddSprm += SprmUtils.addSprm((short) 10818, characterProperties.getIco(), null, arrayList);
        }
        if (characterProperties.getHps() != characterProperties2.getHps()) {
            iAddSprm += SprmUtils.addSprm((short) 19011, characterProperties.getHps(), null, arrayList);
        }
        if (characterProperties.getHpsPos() != characterProperties2.getHpsPos()) {
            iAddSprm += SprmUtils.addSprm((short) 18501, characterProperties.getHpsPos(), null, arrayList);
        }
        if (characterProperties.getHpsKern() != characterProperties2.getHpsKern()) {
            iAddSprm += SprmUtils.addSprm((short) 18507, characterProperties.getHpsKern(), null, arrayList);
        }
        if (characterProperties.getHresi().equals(characterProperties2.getHresi())) {
            iAddSprm += SprmUtils.addSprm((short) 18510, characterProperties.getHresi().getValue(), null, arrayList);
        }
        if (characterProperties.getFtcAscii() != characterProperties2.getFtcAscii()) {
            iAddSprm += SprmUtils.addSprm((short) 19023, characterProperties.getFtcAscii(), null, arrayList);
        }
        if (characterProperties.getFtcFE() != characterProperties2.getFtcFE()) {
            iAddSprm += SprmUtils.addSprm((short) 19024, characterProperties.getFtcFE(), null, arrayList);
        }
        if (characterProperties.getFtcOther() != characterProperties2.getFtcOther()) {
            iAddSprm += SprmUtils.addSprm((short) 19025, characterProperties.getFtcOther(), null, arrayList);
        }
        if (characterProperties.isFDStrike() != characterProperties2.isFDStrike()) {
            iAddSprm += SprmUtils.addSprm((short) 10835, characterProperties.isFDStrike() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFImprint() != characterProperties2.isFImprint()) {
            iAddSprm += SprmUtils.addSprm((short) 2132, characterProperties.isFImprint() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFSpec() != characterProperties2.isFSpec()) {
            iAddSprm += SprmUtils.addSprm((short) 2133, characterProperties.isFSpec() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFObj() != characterProperties2.isFObj()) {
            iAddSprm += SprmUtils.addSprm((short) 2134, characterProperties.isFObj() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.isFEmboss() != characterProperties2.isFEmboss()) {
            iAddSprm += SprmUtils.addSprm((short) 2136, characterProperties.isFEmboss() ? 1 : 0, null, arrayList);
        }
        if (characterProperties.getSfxtText() != characterProperties2.getSfxtText()) {
            iAddSprm += SprmUtils.addSprm((short) 10329, characterProperties.getSfxtText(), null, arrayList);
        }
        if (!characterProperties.getCv().equals(characterProperties2.getCv()) && !characterProperties.getCv().isEmpty()) {
            iAddSprm += SprmUtils.addSprm(CharacterProperties.SPRM_CCV, characterProperties.getCv().getValue(), null, arrayList);
        }
        return SprmUtils.getGrpprl(arrayList, iAddSprm);
    }
}
