package org.apache.poi.hssf.usermodel;

import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import org.apache.poi.hssf.record.PaletteRecord;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class HSSFPalette {
    private PaletteRecord _palette;

    public static final class CustomColor extends HSSFColor {
        private byte _blue;
        private short _byteOffset;
        private byte _green;
        private byte _red;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public CustomColor(short s9, byte[] bArr) {
            this(s9, bArr[0], bArr[1], bArr[2]);
        }

        private String getGnumericPart(byte b) {
            if (b == 0) {
                return SessionDescription.SUPPORTED_SDP_VERSION;
            }
            int i10 = b & 255;
            String upperCase = Integer.toHexString(i10 | (i10 << 8)).toUpperCase();
            while (upperCase.length() < 4) {
                upperCase = SessionDescription.SUPPORTED_SDP_VERSION.concat(upperCase);
            }
            return upperCase;
        }

        @Override // org.apache.poi.hssf.util.HSSFColor
        public String getHexString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(getGnumericPart(this._red));
            stringBuffer.append(NameUtil.COLON);
            stringBuffer.append(getGnumericPart(this._green));
            stringBuffer.append(NameUtil.COLON);
            stringBuffer.append(getGnumericPart(this._blue));
            return stringBuffer.toString();
        }

        @Override // org.apache.poi.hssf.util.HSSFColor
        public short getIndex() {
            return this._byteOffset;
        }

        @Override // org.apache.poi.hssf.util.HSSFColor
        public short[] getTriplet() {
            return new short[]{(short) (this._red & 255), (short) (this._green & 255), (short) (this._blue & 255)};
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private CustomColor(short s9, byte b, byte b4, byte b10) {
            this._byteOffset = s9;
            this._red = b;
            this._green = b4;
            this._blue = b10;
        }
    }

    public HSSFPalette(PaletteRecord paletteRecord) {
        this._palette = paletteRecord;
    }

    private int unsignedInt(byte b) {
        return b & 255;
    }

    public HSSFColor addColor(byte b, byte b4, byte b10) {
        short s9 = 8;
        byte[] color = this._palette.getColor(8);
        while (s9 < 64) {
            if (color == null) {
                setColorAtIndex(s9, b, b4, b10);
                return getColor(s9);
            }
            s9 = (short) (s9 + 1);
            color = this._palette.getColor(s9);
        }
        throw new RuntimeException("Could not find free color index");
    }

    public HSSFColor findColor(byte b, byte b4, byte b10) {
        short s9 = 8;
        byte[] color = this._palette.getColor(8);
        while (color != null) {
            if (color[0] == b && color[1] == b4 && color[2] == b10) {
                return new CustomColor(s9, color);
            }
            s9 = (short) (s9 + 1);
            color = this._palette.getColor(s9);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HSSFColor findSimilarColor(byte b, byte b4, byte b10) {
        return findSimilarColor(unsignedInt(b), unsignedInt(b4), unsignedInt(b10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HSSFColor getColor(short s9) {
        if (s9 == 64) {
            return HSSFColor.AUTOMATIC.getInstance();
        }
        byte[] color = this._palette.getColor(s9);
        if (color != null) {
            return new CustomColor(s9, color);
        }
        return null;
    }

    public void setColorAtIndex(short s9, byte b, byte b4, byte b10) {
        this._palette.setColor(s9, b, b4, b10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HSSFColor findSimilarColor(int i10, int i11, int i12) {
        short s9 = 8;
        byte[] color = this._palette.getColor(8);
        HSSFColor color2 = null;
        int i13 = Integer.MAX_VALUE;
        while (color != null) {
            int iAbs = Math.abs(i12 - unsignedInt(color[2])) + Math.abs(i11 - unsignedInt(color[1])) + Math.abs(i10 - unsignedInt(color[0]));
            if (iAbs < i13) {
                color2 = getColor(s9);
                i13 = iAbs;
            }
            s9 = (short) (s9 + 1);
            color = this._palette.getColor(s9);
        }
        return color2;
    }

    public HSSFColor getColor(int i10) {
        return getColor((short) i10);
    }
}
