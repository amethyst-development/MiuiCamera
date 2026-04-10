package cj;

import A.X;
import com.google.common.base.Ascii;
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

/* JADX INFO: renamed from: cj.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C1471a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f11938h = {13, 10};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f11939i = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, PaletteRecord.STANDARD_PALETTE_SIZE, 57, Ref3DPtg.sid, Area3DPtg.sid, DeletedRef3DPtg.sid, DeletedArea3DPtg.sid, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, 29, 30, 31, 32, 33, 34, 35, RefPtg.sid, 37, 38, 39, 40, MemFuncPtg.sid, RefErrorPtg.sid, AreaErrPtg.sid, RefNPtg.sid, 45, 46, 47, PPFont.FF_MODERN, 49, 50, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f11940a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11941c;
    public boolean d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11943g;

    public C1471a() {
        byte[] bArr = f11938h;
        for (int i10 = 0; i10 < 2; i10++) {
            byte b = bArr[i10];
            if (61 != b) {
                if (b >= 0) {
                    byte[] bArr2 = f11939i;
                    if (b >= 123 || bArr2[b] == -1) {
                    }
                }
            }
            try {
                throw new IllegalArgumentException(X.i("lineSeparator must not contain base64 characters: [", new String(bArr, "UTF-8"), "]"));
            } catch (UnsupportedEncodingException e) {
                StringBuffer stringBuffer = new StringBuffer("UTF-8: ");
                stringBuffer.append(e);
                throw new IllegalStateException(stringBuffer.toString());
            }
        }
        this.f11942f = 3;
    }

    public static byte[] b(byte[] bArr) {
        C1471a c1471a = new C1471a();
        c1471a.f11940a = null;
        c1471a.b = 0;
        c1471a.f11941c = 0;
        c1471a.e = 0;
        c1471a.d = false;
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        c1471a.a(bArr.length, bArr);
        c1471a.a(-1, bArr);
        int i10 = c1471a.b;
        byte[] bArr2 = new byte[i10];
        if (c1471a.f11940a != null) {
            int iMin = Math.min(i10 - c1471a.f11941c, i10);
            System.arraycopy(c1471a.f11940a, c1471a.f11941c, bArr2, 0, iMin);
            int i11 = c1471a.f11941c + iMin;
            c1471a.f11941c = i11;
            if (i11 >= c1471a.b) {
                c1471a.f11940a = null;
            }
        }
        return bArr2;
    }

    public final void a(int i10, byte[] bArr) {
        int i11;
        byte b;
        if (this.d) {
            return;
        }
        if (i10 < 0) {
            this.d = true;
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            i11 = this.f11942f;
            if (i12 >= i10) {
                break;
            }
            c(i11);
            int i14 = i13 + 1;
            byte b4 = bArr[i13];
            if (b4 == 61) {
                this.d = true;
                break;
            }
            if (b4 >= 0 && b4 < 123 && (b = f11939i[b4]) >= 0) {
                int i15 = (this.e + 1) % 4;
                this.e = i15;
                int i16 = (this.f11943g << 6) + b;
                this.f11943g = i16;
                if (i15 == 0) {
                    byte[] bArr2 = this.f11940a;
                    int i17 = this.b;
                    int i18 = i17 + 1;
                    this.b = i18;
                    bArr2[i17] = (byte) ((i16 >> 16) & 255);
                    int i19 = i17 + 2;
                    this.b = i19;
                    bArr2[i18] = (byte) ((i16 >> 8) & 255);
                    this.b = i17 + 3;
                    bArr2[i19] = (byte) (i16 & 255);
                }
            }
            i12++;
            i13 = i14;
        }
        if (!this.d || this.e == 0) {
            return;
        }
        c(i11);
        int i20 = this.e;
        if (i20 == 2) {
            int i21 = this.f11943g >> 4;
            this.f11943g = i21;
            byte[] bArr3 = this.f11940a;
            int i22 = this.b;
            this.b = i22 + 1;
            bArr3[i22] = (byte) (i21 & 255);
            return;
        }
        if (i20 != 3) {
            return;
        }
        int i23 = this.f11943g;
        int i24 = i23 >> 2;
        this.f11943g = i24;
        byte[] bArr4 = this.f11940a;
        int i25 = this.b;
        int i26 = i25 + 1;
        this.b = i26;
        bArr4[i25] = (byte) ((i23 >> 10) & 255);
        this.b = i25 + 2;
        bArr4[i26] = (byte) (i24 & 255);
    }

    public final void c(int i10) {
        byte[] bArr = this.f11940a;
        if (bArr == null || bArr.length < this.b + i10) {
            if (bArr == null) {
                this.f11940a = new byte[8192];
                this.b = 0;
                this.f11941c = 0;
            } else {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f11940a = bArr2;
            }
        }
    }
}
