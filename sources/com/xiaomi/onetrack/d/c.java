package com.xiaomi.onetrack.d;

import com.google.android.exoplayer2.C;
import com.google.common.base.Ascii;
import com.xiaomi.onetrack.util.r;
import java.io.UnsupportedEncodingException;
import okio.Utf8;
import org.apache.poi.hslf.model.PPFont;
import org.apache.poi.hssf.record.PaletteRecord;
import org.apache.poi.ss.formula.ptg.Area3DPtg;
import org.apache.poi.ss.formula.ptg.AreaErrPtg;
import org.apache.poi.ss.formula.ptg.DeletedArea3DPtg;
import org.apache.poi.ss.formula.ptg.DeletedRef3DPtg;
import org.apache.poi.ss.formula.ptg.MemFuncPtg;
import org.apache.poi.ss.formula.ptg.Ref3DPtg;
import org.apache.poi.ss.formula.ptg.RefErrorPtg;
import org.apache.poi.ss.formula.ptg.RefNPtg;
import org.apache.poi.ss.formula.ptg.RefPtg;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20163a = "Base64Util";
    private static char[] b = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static byte[] f20164c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, PaletteRecord.STANDARD_PALETTE_SIZE, 57, Ref3DPtg.sid, Area3DPtg.sid, DeletedRef3DPtg.sid, DeletedArea3DPtg.sid, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, 29, 30, 31, 32, 33, 34, 35, RefPtg.sid, 37, 38, 39, 40, MemFuncPtg.sid, RefErrorPtg.sid, AreaErrPtg.sid, RefNPtg.sid, 45, 46, 47, PPFont.FF_MODERN, 49, 50, 51, -1, -1, -1, -1, -1};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            int i11 = i10 + 1;
            byte b4 = bArr[i10];
            int i12 = b4 & 255;
            if (i11 == length) {
                stringBuffer.append(b[i12 >>> 2]);
                stringBuffer.append(b[(b4 & 3) << 4]);
                stringBuffer.append("==");
                break;
            }
            int i13 = i10 + 2;
            byte b10 = bArr[i11];
            if (i13 == length) {
                stringBuffer.append(b[i12 >>> 2]);
                stringBuffer.append(b[((b4 & 3) << 4) | ((b10 & 240) >>> 4)]);
                stringBuffer.append(b[(b10 & 15) << 2]);
                stringBuffer.append("=");
                break;
            }
            i10 += 3;
            byte b11 = bArr[i13];
            stringBuffer.append(b[i12 >>> 2]);
            stringBuffer.append(b[((b4 & 3) << 4) | ((b10 & 240) >>> 4)]);
            stringBuffer.append(b[((b10 & 15) << 2) | ((b11 & 192) >>> 6)]);
            stringBuffer.append(b[b11 & Utf8.REPLACEMENT_BYTE]);
        }
        return stringBuffer.toString();
    }

    private static byte[] b(String str) throws UnsupportedEncodingException {
        int i10;
        byte b4;
        int i11;
        byte b10;
        int i12;
        byte b11;
        int i13;
        byte b12;
        StringBuffer stringBuffer = new StringBuffer();
        byte[] bytes = str.getBytes(C.ASCII_NAME);
        int length = bytes.length;
        int i14 = 0;
        while (i14 < length) {
            while (true) {
                i10 = i14 + 1;
                b4 = f20164c[bytes[i14]];
                if (i10 >= length || b4 != -1) {
                    break;
                }
                i14 = i10;
            }
            if (b4 == -1) {
                break;
            }
            while (true) {
                i11 = i10 + 1;
                b10 = f20164c[bytes[i10]];
                if (i11 >= length || b10 != -1) {
                    break;
                }
                i10 = i11;
            }
            if (b10 == -1) {
                break;
            }
            stringBuffer.append((char) ((b4 << 2) | ((b10 & PPFont.FF_MODERN) >>> 4)));
            while (true) {
                i12 = i11 + 1;
                byte b13 = bytes[i11];
                if (b13 == 61) {
                    return stringBuffer.toString().getBytes("iso8859-1");
                }
                b11 = f20164c[b13];
                if (i12 >= length || b11 != -1) {
                    break;
                }
                i11 = i12;
            }
            if (b11 == -1) {
                break;
            }
            stringBuffer.append((char) (((b10 & 15) << 4) | ((b11 & DeletedRef3DPtg.sid) >>> 2)));
            while (true) {
                i13 = i12 + 1;
                byte b14 = bytes[i12];
                if (b14 == 61) {
                    return stringBuffer.toString().getBytes("iso8859-1");
                }
                b12 = f20164c[b14];
                if (i13 >= length || b12 != -1) {
                    break;
                }
                i12 = i13;
            }
            if (b12 == -1) {
                break;
            }
            stringBuffer.append((char) (b12 | ((b11 & 3) << 6)));
            i14 = i13;
        }
        return stringBuffer.toString().getBytes("iso8859-1");
    }

    public static byte[] a(String str) {
        try {
            return b(str);
        } catch (UnsupportedEncodingException e) {
            r.b(r.a(f20163a), "decode e", e);
            return new byte[0];
        }
    }

    public static byte[] a() {
        return new byte[]{84, 123, 100, 101, 118, 33, PPFont.FF_DECORATIVE, 100, 101, 116, 116, 37, 94, 52, 77, 73};
    }
}
