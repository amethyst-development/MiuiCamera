package org.apache.poi.xssf.usermodel;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Color;
import org.apache.poi.util.Internal;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFColor implements Color {
    private CTColor ctColor;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFColor(CTColor cTColor) {
        this.ctColor = cTColor;
    }

    private static byte applyTint(int i10, double d) {
        int i11;
        if (d > 0.0d) {
            double d10 = 1.0d - d;
            i11 = (int) ((255.0d - (d10 * 255.0d)) + (((double) i10) * d10));
        } else {
            if (d >= 0.0d) {
                return (byte) i10;
            }
            i11 = (int) ((d + 1.0d) * ((double) i10));
        }
        return (byte) i11;
    }

    private byte[] correctRGB(byte[] bArr) {
        if (bArr.length == 4) {
            return bArr;
        }
        byte b = bArr[0];
        return (b == 0 && bArr[1] == 0 && bArr[2] == 0) ? new byte[]{-1, -1, -1} : (b == -1 && bArr[1] == -1 && bArr[2] == -1) ? new byte[]{0, 0, 0} : bArr;
    }

    private byte[] getRGBOrARGB() {
        HSSFColor hSSFColor;
        if (this.ctColor.isSetIndexed() && this.ctColor.getIndexed() > 0 && (hSSFColor = HSSFColor.getIndexHash().get(Integer.valueOf((int) this.ctColor.getIndexed()))) != null) {
            return new byte[]{(byte) hSSFColor.getTriplet()[0], (byte) hSSFColor.getTriplet()[1], (byte) hSSFColor.getTriplet()[2]};
        }
        if (this.ctColor.isSetRgb()) {
            return correctRGB(this.ctColor.getRgb());
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof XSSFColor)) {
            return false;
        }
        return this.ctColor.toString().equals(((XSSFColor) obj).getCTColor().toString());
    }

    public String getARGBHex() {
        StringBuffer stringBuffer = new StringBuffer();
        byte[] aRgb = getARgb();
        if (aRgb == 0) {
            return null;
        }
        for (int i10 : aRgb) {
            if (i10 < 0) {
                i10 += 256;
            }
            String hexString = Integer.toHexString(i10);
            if (hexString.length() == 1) {
                stringBuffer.append('0');
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString().toUpperCase();
    }

    public byte[] getARgb() {
        byte[] rGBOrARGB = getRGBOrARGB();
        if (rGBOrARGB == null) {
            return null;
        }
        if (rGBOrARGB.length != 3) {
            return rGBOrARGB;
        }
        byte[] bArr = new byte[4];
        bArr[0] = -1;
        System.arraycopy(rGBOrARGB, 0, bArr, 1, 3);
        return bArr;
    }

    @Internal
    public CTColor getCTColor() {
        return this.ctColor;
    }

    public short getIndexed() {
        return (short) this.ctColor.getIndexed();
    }

    public byte[] getRgb() {
        byte[] rGBOrARGB = getRGBOrARGB();
        if (rGBOrARGB == null) {
            return null;
        }
        if (rGBOrARGB.length != 4) {
            return rGBOrARGB;
        }
        byte[] bArr = new byte[3];
        System.arraycopy(rGBOrARGB, 1, bArr, 0, 3);
        return bArr;
    }

    public byte[] getRgbWithTint() {
        byte[] rgb = this.ctColor.getRgb();
        if (rgb != null) {
            if (rgb.length == 4) {
                byte[] bArr = new byte[3];
                System.arraycopy(rgb, 1, bArr, 0, 3);
                rgb = bArr;
            }
            for (int i10 = 0; i10 < rgb.length; i10++) {
                rgb[i10] = applyTint(rgb[i10] & 255, this.ctColor.getTint());
            }
        }
        return rgb;
    }

    public int getTheme() {
        return (int) this.ctColor.getTheme();
    }

    public double getTint() {
        return this.ctColor.getTint();
    }

    public int hashCode() {
        return this.ctColor.toString().hashCode();
    }

    public boolean isAuto() {
        return this.ctColor.getAuto();
    }

    public void setAuto(boolean z4) {
        this.ctColor.setAuto(z4);
    }

    public void setIndexed(int i10) {
        this.ctColor.setIndexed(i10);
    }

    public void setRgb(byte[] bArr) {
        this.ctColor.setRgb(correctRGB(bArr));
    }

    public void setTheme(int i10) {
        this.ctColor.setTheme(i10);
    }

    public void setTint(double d) {
        this.ctColor.setTint(d);
    }

    public XSSFColor() {
        this.ctColor = CTColor.Factory.newInstance();
    }

    public XSSFColor(java.awt.Color color) {
        this();
        this.ctColor.setRgb(new byte[]{(byte) color.getRed(), (byte) color.getGreen(), (byte) color.getBlue()});
    }

    public XSSFColor(byte[] bArr) {
        this();
        this.ctColor.setRgb(bArr);
    }
}
