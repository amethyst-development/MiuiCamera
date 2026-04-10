package F6;

import A.C0644w3;
import A.Q;
import C6.k;
import com.google.android.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import z6.AbstractC3752m;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6.c f2756a;
    public final InputStream b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f2757c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2759g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2760h;

    public a(C6.c cVar, InputStream inputStream) {
        this.f2756a = cVar;
        this.b = inputStream;
        C6.c.a(cVar.f1678f);
        byte[] bArrA = cVar.e.a(0);
        cVar.f1678f = bArrA;
        this.f2757c = bArrA;
        this.d = 0;
        this.e = 0;
        this.f2758f = true;
    }

    public static void c(String str) throws IOException {
        throw new CharConversionException(Q.e("Unsupported UCS-4 endianness (", str, ") detected"));
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final A6.b a(int i10, AbstractC3752m abstractC3752m, G6.a aVar, G6.b bVar, int i11) throws IOException {
        int i12;
        char c6;
        String str;
        Reader inputStreamReader;
        boolean z4;
        int i13;
        int i14 = this.d;
        boolean zB = b(4);
        byte[] bArr = this.f2757c;
        if (zB) {
            int i15 = this.d;
            int i16 = i15 + 2;
            int i17 = i15 + 3;
            int i18 = ((bArr[i16] & 255) << 8) | (bArr[i15] << 24) | ((bArr[i15 + 1] & 255) << 16) | (bArr[i17] & 255);
            if (i18 == -16842752) {
                c("3412");
                throw null;
            }
            if (i18 == -131072) {
                this.d = i15 + 4;
                this.f2760h = 4;
                this.f2759g = false;
            } else if (i18 == 65279) {
                this.f2759g = true;
                this.d = i15 + 4;
                this.f2760h = 4;
            } else {
                if (i18 == 65534) {
                    c("2143");
                    throw null;
                }
                int i19 = i18 >>> 16;
                if (i19 == 65279) {
                    this.d = i16;
                    this.f2760h = 2;
                    this.f2759g = true;
                } else if (i19 == 65534) {
                    this.d = i16;
                    this.f2760h = 2;
                    this.f2759g = false;
                } else if ((i18 >>> 8) == 15711167) {
                    this.d = i17;
                    this.f2760h = 1;
                    this.f2759g = true;
                } else {
                    if ((i18 >> 8) == 0) {
                        this.f2759g = true;
                    } else if ((16777215 & i18) == 0) {
                        this.f2759g = false;
                    } else {
                        if (((-16711681) & i18) == 0) {
                            c("3412");
                            throw null;
                        }
                        if (((-65281) & i18) == 0) {
                            c("2143");
                            throw null;
                        }
                        if ((65280 & i19) == 0) {
                            this.f2759g = true;
                        } else {
                            if ((i19 & 255) == 0) {
                                this.f2759g = false;
                            }
                            i12 = 1;
                        }
                        this.f2760h = 2;
                    }
                    this.f2760h = 4;
                }
            }
            i13 = this.f2760h;
            if (i13 != 1) {
                i12 = 1;
            } else if (i13 == 2) {
                i12 = this.f2759g ? 2 : 3;
            } else {
                if (i13 != 4) {
                    throw new RuntimeException("Internal error");
                }
                i12 = this.f2759g ? 4 : 5;
            }
        } else {
            if (b(2)) {
                int i20 = this.d;
                int i21 = (bArr[i20 + 1] & 255) | ((bArr[i20] & 255) << 8);
                if ((65280 & i21) == 0) {
                    this.f2759g = true;
                } else if ((i21 & 255) == 0) {
                    this.f2759g = false;
                }
                this.f2760h = 2;
                i13 = this.f2760h;
                if (i13 != 1) {
                }
            }
            i12 = 1;
        }
        C6.c cVar = this.f2756a;
        cVar.f1677c = i12;
        int i22 = this.d - i14;
        if (i12 == 1 && C0644w3.b(2, i11)) {
            return new h(this.f2756a, i10, this.b, abstractC3752m, new G6.a(aVar, aVar.f3034c, aVar.b.get(), C0644w3.b(1, i11), C0644w3.b(3, i11)), this.f2757c, this.d, this.e, i22, this.f2758f);
        }
        int i23 = cVar.f1677c;
        if (i23 != 1) {
            c6 = 16;
            if (i23 != 2 && i23 != 3) {
                c6 = ' ';
                if (i23 != 4 && i23 != 5) {
                    throw null;
                }
            }
        } else {
            c6 = '\b';
        }
        if (c6 == '\b' || c6 == 16) {
            InputStream fVar = this.b;
            if (fVar == null) {
                fVar = new ByteArrayInputStream(bArr, this.d, this.e);
            } else if (this.d < this.e) {
                fVar = new C6.f(this.f2756a, fVar, this.f2757c, this.d, this.e);
            }
            if (i23 == 1) {
                str = "UTF-8";
            } else if (i23 == 2) {
                str = "UTF-16BE";
            } else if (i23 == 3) {
                str = C.UTF16LE_NAME;
            } else if (i23 == 4) {
                str = "UTF-32BE";
            } else {
                if (i23 != 5) {
                    throw null;
                }
                str = "UTF-32LE";
            }
            inputStreamReader = new InputStreamReader(fVar, str);
        } else {
            if (c6 != ' ') {
                throw new RuntimeException("Internal error");
            }
            int i24 = this.d;
            int i25 = this.e;
            int i26 = cVar.f1677c;
            if (i26 == 1) {
                z4 = false;
                inputStreamReader = new k(cVar, this.b, this.f2757c, i24, i25, z4);
            } else {
                if (i26 != 2) {
                    if (i26 != 3) {
                        if (i26 != 4) {
                            if (i26 != 5) {
                                throw null;
                            }
                        }
                    }
                    z4 = false;
                    inputStreamReader = new k(cVar, this.b, this.f2757c, i24, i25, z4);
                }
                z4 = true;
                inputStreamReader = new k(cVar, this.b, this.f2757c, i24, i25, z4);
            }
        }
        return new g(cVar, i10, inputStreamReader, abstractC3752m, new G6.b(bVar, i11, bVar.f3050c, bVar.b.get()));
    }

    public final boolean b(int i10) throws IOException {
        int i11;
        int i12 = this.e - this.d;
        while (i12 < i10) {
            InputStream inputStream = this.b;
            if (inputStream == null) {
                i11 = -1;
            } else {
                int i13 = this.e;
                byte[] bArr = this.f2757c;
                i11 = inputStream.read(bArr, i13, bArr.length - i13);
            }
            if (i11 < 1) {
                return false;
            }
            this.e += i11;
            i12 += i11;
        }
        return true;
    }
}
