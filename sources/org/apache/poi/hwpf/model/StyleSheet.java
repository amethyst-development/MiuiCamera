package org.apache.poi.hwpf.model;

import K2.j;
import java.io.IOException;
import org.apache.poi.hwpf.model.io.HWPFOutputStream;
import org.apache.poi.hwpf.model.types.StshifAbstractType;
import org.apache.poi.hwpf.sprm.CharacterSprmUncompressor;
import org.apache.poi.hwpf.sprm.ParagraphSprmUncompressor;
import org.apache.poi.hwpf.usermodel.CharacterProperties;
import org.apache.poi.hwpf.usermodel.ParagraphProperties;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class StyleSheet implements HDFType {
    private static final int CHP_TYPE = 2;
    public static final int NIL_STYLE = 4095;
    private static final int PAP_TYPE = 1;
    private static final int SEP_TYPE = 4;
    private static final int TAP_TYPE = 5;
    private int _cbStshi;
    private Stshif _stshif;
    StyleDescription[] _styleDescriptions;

    @Deprecated
    private static final ParagraphProperties NIL_PAP = new ParagraphProperties();

    @Deprecated
    private static final CharacterProperties NIL_CHP = new CharacterProperties();
    private static final byte[] NIL_CHPX = new byte[0];
    private static final byte[] NIL_PAPX = {0, 0};

    public StyleSheet(byte[] bArr, int i10) {
        this._cbStshi = LittleEndian.getShort(bArr, i10);
        int i11 = i10 + 2;
        this._stshif = new Stshif(bArr, i11);
        StshifAbstractType.getSize();
        int i12 = i11 + this._cbStshi;
        this._styleDescriptions = new StyleDescription[this._stshif.getCstd()];
        int i13 = 0;
        for (int i14 = 0; i14 < this._stshif.getCstd(); i14++) {
            short s9 = LittleEndian.getShort(bArr, i12);
            int i15 = i12 + 2;
            if (s9 > 0) {
                this._styleDescriptions[i14] = new StyleDescription(bArr, this._stshif.getCbSTDBaseInFile(), i15, true);
            }
            i12 = i15 + s9;
        }
        while (true) {
            StyleDescription[] styleDescriptionArr = this._styleDescriptions;
            if (i13 >= styleDescriptionArr.length) {
                return;
            }
            if (styleDescriptionArr[i13] != null) {
                createPap(i13);
                createChp(i13);
            }
            i13++;
        }
    }

    @Deprecated
    private void createChp(int i10) {
        StyleDescription styleDescription = this._styleDescriptions[i10];
        CharacterProperties chp = styleDescription.getCHP();
        byte[] chpx = styleDescription.getCHPX();
        int baseStyle = styleDescription.getBaseStyle();
        if (baseStyle == i10) {
            baseStyle = 4095;
        }
        if (chp != null || chpx == null) {
            return;
        }
        CharacterProperties characterProperties = new CharacterProperties();
        if (baseStyle != 4095 && (characterProperties = this._styleDescriptions[baseStyle].getCHP()) == null) {
            createChp(baseStyle);
            characterProperties = this._styleDescriptions[baseStyle].getCHP();
        }
        styleDescription.setCHP(CharacterSprmUncompressor.uncompressCHP(characterProperties, chpx, 0));
    }

    @Deprecated
    private void createPap(int i10) {
        StyleDescription styleDescription = this._styleDescriptions[i10];
        ParagraphProperties pap = styleDescription.getPAP();
        byte[] papx = styleDescription.getPAPX();
        int baseStyle = styleDescription.getBaseStyle();
        if (pap != null || papx == null) {
            return;
        }
        ParagraphProperties paragraphProperties = new ParagraphProperties();
        if (baseStyle != 4095 && (paragraphProperties = this._styleDescriptions[baseStyle].getPAP()) == null) {
            if (baseStyle == i10) {
                throw new IllegalStateException(j.g(i10, "Pap style ", " claimed to have itself as its parent, which isn't allowed"));
            }
            createPap(baseStyle);
            paragraphProperties = this._styleDescriptions[baseStyle].getPAP();
        }
        if (paragraphProperties == null) {
            paragraphProperties = new ParagraphProperties();
        }
        styleDescription.setPAP(ParagraphSprmUncompressor.uncompressPAP(paragraphProperties, papx, 2));
    }

    public boolean equals(Object obj) {
        StyleSheet styleSheet = (StyleSheet) obj;
        if (!styleSheet._stshif.equals(this._stshif) || styleSheet._cbStshi != this._cbStshi || styleSheet._styleDescriptions.length != this._styleDescriptions.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            StyleDescription[] styleDescriptionArr = this._styleDescriptions;
            if (i10 >= styleDescriptionArr.length) {
                return true;
            }
            StyleDescription styleDescription = styleSheet._styleDescriptions[i10];
            Object obj2 = styleDescriptionArr[i10];
            if (styleDescription != obj2 && !styleDescription.equals(obj2)) {
                return false;
            }
            i10++;
        }
    }

    public byte[] getCHPX(int i10) {
        StyleDescription styleDescription;
        if (i10 == 4095) {
            return NIL_CHPX;
        }
        StyleDescription[] styleDescriptionArr = this._styleDescriptions;
        if (i10 < styleDescriptionArr.length && (styleDescription = styleDescriptionArr[i10]) != null && styleDescription.getCHPX() != null) {
            return this._styleDescriptions[i10].getCHPX();
        }
        return NIL_CHPX;
    }

    @Deprecated
    public CharacterProperties getCharacterStyle(int i10) {
        StyleDescription styleDescription;
        if (i10 == 4095) {
            return NIL_CHP;
        }
        StyleDescription[] styleDescriptionArr = this._styleDescriptions;
        if (i10 < styleDescriptionArr.length && (styleDescription = styleDescriptionArr[i10]) != null) {
            return styleDescription.getCHP();
        }
        return NIL_CHP;
    }

    public byte[] getPAPX(int i10) {
        StyleDescription styleDescription;
        if (i10 == 4095) {
            return NIL_PAPX;
        }
        StyleDescription[] styleDescriptionArr = this._styleDescriptions;
        if (i10 < styleDescriptionArr.length && (styleDescription = styleDescriptionArr[i10]) != null && styleDescription.getPAPX() != null) {
            return this._styleDescriptions[i10].getPAPX();
        }
        return NIL_PAPX;
    }

    @Deprecated
    public ParagraphProperties getParagraphStyle(int i10) {
        StyleDescription styleDescription;
        if (i10 == 4095) {
            return NIL_PAP;
        }
        StyleDescription[] styleDescriptionArr = this._styleDescriptions;
        if (i10 < styleDescriptionArr.length && (styleDescription = styleDescriptionArr[i10]) != null && styleDescription.getPAP() != null) {
            return this._styleDescriptions[i10].getPAP();
        }
        return NIL_PAP;
    }

    public StyleDescription getStyleDescription(int i10) {
        return this._styleDescriptions[i10];
    }

    public int numStyles() {
        return this._styleDescriptions.length;
    }

    public void writeTo(HWPFOutputStream hWPFOutputStream) throws IOException {
        this._cbStshi = 18;
        byte[] bArr = new byte[18 + 2];
        LittleEndian.putUShort(bArr, 0, (short) 18);
        this._stshif.setCstd(this._styleDescriptions.length);
        this._stshif.serialize(bArr, 2);
        StshifAbstractType.getSize();
        hWPFOutputStream.write(bArr);
        byte[] bArr2 = new byte[2];
        int i10 = 0;
        while (true) {
            StyleDescription[] styleDescriptionArr = this._styleDescriptions;
            if (i10 >= styleDescriptionArr.length) {
                return;
            }
            StyleDescription styleDescription = styleDescriptionArr[i10];
            if (styleDescription != null) {
                byte[] byteArray = styleDescription.toByteArray();
                LittleEndian.putShort(bArr2, (short) ((byteArray.length % 2) + byteArray.length));
                hWPFOutputStream.write(bArr2);
                hWPFOutputStream.write(byteArray);
                if (byteArray.length % 2 == 1) {
                    hWPFOutputStream.write(0);
                }
            } else {
                bArr2[0] = 0;
                bArr2[1] = 0;
                hWPFOutputStream.write(bArr2);
            }
            i10++;
        }
    }
}
