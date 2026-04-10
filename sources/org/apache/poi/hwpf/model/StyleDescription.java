package org.apache.poi.hwpf.model;

import com.google.android.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import org.apache.poi.hwpf.model.types.StdfBaseAbstractType;
import org.apache.poi.hwpf.model.types.StdfPost2000AbstractType;
import org.apache.poi.hwpf.usermodel.CharacterProperties;
import org.apache.poi.hwpf.usermodel.ParagraphProperties;
import org.apache.poi.util.Internal;
import org.apache.poi.util.LittleEndian;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public final class StyleDescription implements HDFType {
    private static final int CHARACTER_STYLE = 2;
    private static final int NUMBERING_STYLE = 4;
    private static final int PARAGRAPH_STYLE = 1;
    private static final int TABLE_STYLE = 3;
    private static final POILogger logger = POILogFactory.getLogger(StyleDescription.class);
    private int _baseLength;

    @Deprecated
    CharacterProperties _chp;
    String _name;

    @Deprecated
    ParagraphProperties _pap;
    private StdfBase _stdfBase;
    private StdfPost2000 _stdfPost2000;
    UPX[] _upxs;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StyleDescription() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StyleDescription.class != obj.getClass()) {
            return false;
        }
        StyleDescription styleDescription = (StyleDescription) obj;
        String str = this._name;
        if (str == null) {
            if (styleDescription._name != null) {
                return false;
            }
        } else if (!str.equals(styleDescription._name)) {
            return false;
        }
        StdfBase stdfBase = this._stdfBase;
        if (stdfBase == null) {
            if (styleDescription._stdfBase != null) {
                return false;
            }
        } else if (!stdfBase.equals(styleDescription._stdfBase)) {
            return false;
        }
        return Arrays.equals(this._upxs, styleDescription._upxs);
    }

    public int getBaseStyle() {
        return this._stdfBase.getIstdBase();
    }

    @Deprecated
    public CharacterProperties getCHP() {
        return this._chp;
    }

    public byte[] getCHPX() {
        byte stk = this._stdfBase.getStk();
        if (stk != 1) {
            if (stk != 2) {
                return null;
            }
            return this._upxs[0].getUPX();
        }
        UPX[] upxArr = this._upxs;
        if (upxArr.length > 1) {
            return upxArr[1].getUPX();
        }
        return null;
    }

    public String getName() {
        return this._name;
    }

    @Deprecated
    public ParagraphProperties getPAP() {
        return this._pap;
    }

    public byte[] getPAPX() {
        if (this._stdfBase.getStk() != 1) {
            return null;
        }
        return this._upxs[0].getUPX();
    }

    public int hashCode() {
        String str = this._name;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        StdfBase stdfBase = this._stdfBase;
        return Arrays.hashCode(this._upxs) + ((iHashCode + (stdfBase != null ? stdfBase.hashCode() : 0)) * 31);
    }

    @Deprecated
    public void setCHP(CharacterProperties characterProperties) {
        this._chp = characterProperties;
    }

    @Deprecated
    public void setPAP(ParagraphProperties paragraphProperties) {
        this._pap = paragraphProperties;
    }

    public byte[] toByteArray() {
        int i10 = 1;
        int size = this._upxs[0].size() + 2 + ((this._name.length() + 1) * 2) + this._baseLength + 2;
        while (true) {
            UPX[] upxArr = this._upxs;
            if (i10 >= upxArr.length) {
                break;
            }
            size = this._upxs[i10].size() + 2 + (upxArr[i10 - 1].size() % 2) + size;
            i10++;
        }
        byte[] bArr = new byte[size];
        this._stdfBase.serialize(bArr, 0);
        int i11 = this._baseLength;
        char[] charArray = this._name.toCharArray();
        LittleEndian.putShort(bArr, this._baseLength, (short) charArray.length);
        int i12 = i11 + 2;
        for (char c6 : charArray) {
            LittleEndian.putShort(bArr, i12, (short) c6);
            i12 += 2;
        }
        int i13 = i12 + 2;
        int i14 = 0;
        while (true) {
            UPX[] upxArr2 = this._upxs;
            if (i14 >= upxArr2.length) {
                return bArr;
            }
            short size2 = (short) upxArr2[i14].size();
            LittleEndian.putShort(bArr, i13, size2);
            int i15 = i13 + 2;
            System.arraycopy(this._upxs[i14].getUPX(), 0, bArr, i15, size2);
            i13 = i15 + (size2 % 2) + size2;
            i14++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[STD]: '");
        sb2.append(this._name);
        sb2.append("'");
        sb2.append(("\nStdfBase:\t" + this._stdfBase).replaceAll("\n", "\n    "));
        sb2.append(("\nStdfPost2000:\t" + this._stdfPost2000).replaceAll("\n", "\n    "));
        for (UPX upx : this._upxs) {
            sb2.append(("\nUPX:\t" + upx).replaceAll("\n", "\n    "));
        }
        return sb2.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public StyleDescription(byte[] bArr, int i10, int i11, boolean z4) {
        boolean z7;
        short s9;
        short s10;
        this._baseLength = i10;
        int i12 = i11 + i10;
        if (i10 == 18) {
            z7 = true;
        } else {
            if (i10 != 10) {
                logger.log(5, "Style definition has non-standard size of ", Integer.valueOf(i10));
            }
            z7 = false;
        }
        this._stdfBase = new StdfBase(bArr, i11);
        int size = StdfBaseAbstractType.getSize() + i11;
        if (z7) {
            this._stdfPost2000 = new StdfPost2000(bArr, size);
            StdfPost2000AbstractType.getSize();
        }
        if (z4) {
            s9 = LittleEndian.getShort(bArr, i12);
            i12 += 2;
            s10 = 2;
        } else {
            s9 = bArr[i12];
            s10 = 1;
        }
        try {
            this._name = new String(bArr, i12, s9 * s10, C.UTF16LE_NAME);
        } catch (UnsupportedEncodingException unused) {
        }
        int i13 = ((s9 + 1) * s10) + i12;
        int cupx = this._stdfBase.getCupx();
        this._upxs = new UPX[cupx];
        for (int i14 = 0; i14 < cupx; i14++) {
            int i15 = LittleEndian.getShort(bArr, i13);
            int i16 = i13 + 2;
            byte[] bArr2 = new byte[i15];
            System.arraycopy(bArr, i16, bArr2, 0, i15);
            this._upxs[i14] = new UPX(bArr2);
            i13 = i16 + i15;
            if (i15 % 2 == 1) {
                i13++;
            }
        }
    }
}
