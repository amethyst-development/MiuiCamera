package I6;

import com.android.camera.module.LongExposureModule;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final char[] f3718l = new char[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f3719a;
    public char[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3720c;
    public int d;
    public ArrayList<char[]> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char[] f3723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f3725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public char[] f3726k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public n(a aVar) {
        this.f3719a = aVar;
    }

    public final void a(int i10, int i11, String str) {
        if (this.f3720c >= 0) {
            p(i11);
        }
        this.f3725j = null;
        this.f3726k = null;
        char[] cArr = this.f3723h;
        int length = cArr.length;
        int i12 = this.f3724i;
        int i13 = length - i12;
        if (i13 >= i11) {
            str.getChars(i10, i10 + i11, cArr, i12);
            this.f3724i += i11;
            return;
        }
        if (i13 > 0) {
            int i14 = i10 + i13;
            str.getChars(i10, i14, cArr, i12);
            i11 -= i13;
            i10 = i14;
        }
        while (true) {
            i();
            int iMin = Math.min(this.f3723h.length, i11);
            int i15 = i10 + iMin;
            str.getChars(i10, i15, this.f3723h, 0);
            this.f3724i += iMin;
            i11 -= iMin;
            if (i11 <= 0) {
                return;
            } else {
                i10 = i15;
            }
        }
    }

    public final void b(char[] cArr, int i10, int i11) {
        if (this.f3720c >= 0) {
            p(i11);
        }
        this.f3725j = null;
        this.f3726k = null;
        char[] cArr2 = this.f3723h;
        int length = cArr2.length;
        int i12 = this.f3724i;
        int i13 = length - i12;
        if (i13 >= i11) {
            System.arraycopy(cArr, i10, cArr2, i12, i11);
            this.f3724i += i11;
            return;
        }
        if (i13 > 0) {
            System.arraycopy(cArr, i10, cArr2, i12, i13);
            i10 += i13;
            i11 -= i13;
        }
        do {
            i();
            int iMin = Math.min(this.f3723h.length, i11);
            System.arraycopy(cArr, i10, this.f3723h, 0, iMin);
            this.f3724i += iMin;
            i10 += iMin;
            i11 -= iMin;
        } while (i11 > 0);
    }

    public final char[] c(int i10) {
        a aVar = this.f3719a;
        return aVar != null ? aVar.b(2, i10) : new char[Math.max(i10, LongExposureModule.NEXT_UPDATE_DELAY)];
    }

    public final void d() {
        this.f3721f = false;
        this.e.clear();
        this.f3722g = 0;
        this.f3724i = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final char[] e() {
        int i10;
        char[] cArrCopyOf = this.f3726k;
        if (cArrCopyOf == null) {
            String str = this.f3725j;
            if (str != null) {
                cArrCopyOf = str.toCharArray();
            } else {
                int i11 = this.f3720c;
                char[] cArr = f3718l;
                if (i11 >= 0) {
                    int i12 = this.d;
                    cArrCopyOf = i12 < 1 ? cArr : i11 == 0 ? Arrays.copyOf(this.b, i12) : Arrays.copyOfRange(this.b, i11, i12 + i11);
                } else {
                    int iO = o();
                    if (iO >= 1) {
                        cArrCopyOf = new char[iO];
                        ArrayList<char[]> arrayList = this.e;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            i10 = 0;
                            for (int i13 = 0; i13 < size; i13++) {
                                char[] cArr2 = this.e.get(i13);
                                int length = cArr2.length;
                                System.arraycopy(cArr2, 0, cArrCopyOf, i10, length);
                                i10 += length;
                            }
                        } else {
                            i10 = 0;
                        }
                        System.arraycopy(this.f3723h, 0, cArrCopyOf, i10, this.f3724i);
                    }
                }
            }
            this.f3726k = cArrCopyOf;
        }
        return cArrCopyOf;
    }

    public final int f(boolean z4) {
        char[] cArr;
        int i10 = this.f3720c;
        return (i10 < 0 || (cArr = this.b) == null) ? z4 ? -C6.g.g(this.f3723h, 1, this.f3724i - 1) : C6.g.g(this.f3723h, 0, this.f3724i) : z4 ? -C6.g.g(cArr, i10 + 1, this.d - 1) : C6.g.g(cArr, i10, this.d);
    }

    public final String g() {
        if (this.f3725j == null) {
            char[] cArr = this.f3726k;
            if (cArr != null) {
                this.f3725j = new String(cArr);
            } else {
                int i10 = this.f3720c;
                if (i10 >= 0) {
                    int i11 = this.d;
                    if (i11 < 1) {
                        this.f3725j = "";
                        return "";
                    }
                    this.f3725j = new String(this.b, i10, i11);
                } else {
                    int i12 = this.f3722g;
                    int i13 = this.f3724i;
                    if (i12 == 0) {
                        this.f3725j = i13 != 0 ? new String(this.f3723h, 0, i13) : "";
                    } else {
                        StringBuilder sb2 = new StringBuilder(i12 + i13);
                        ArrayList<char[]> arrayList = this.e;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            for (int i14 = 0; i14 < size; i14++) {
                                char[] cArr2 = this.e.get(i14);
                                sb2.append(cArr2, 0, cArr2.length);
                            }
                        }
                        sb2.append(this.f3723h, 0, this.f3724i);
                        this.f3725j = sb2.toString();
                    }
                }
            }
        }
        return this.f3725j;
    }

    public final char[] h() {
        this.f3720c = -1;
        this.f3724i = 0;
        this.d = 0;
        this.b = null;
        this.f3725j = null;
        this.f3726k = null;
        if (this.f3721f) {
            d();
        }
        char[] cArr = this.f3723h;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrC = c(0);
        this.f3723h = cArrC;
        return cArrC;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026 A[PHI: r1
      0x0026: PHI (r1v8 int) = (r1v6 int), (r1v7 int) binds: [B:6:0x0024, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        if (this.e == null) {
            this.e = new ArrayList<>();
        }
        char[] cArr = this.f3723h;
        this.f3721f = true;
        this.e.add(cArr);
        this.f3722g += cArr.length;
        this.f3724i = 0;
        int length = cArr.length;
        int i10 = length + (length >> 1);
        int i11 = LongExposureModule.NEXT_UPDATE_DELAY;
        if (i10 < 500) {
            i10 = i11;
        } else {
            i11 = 65536;
            if (i10 > 65536) {
            }
        }
        this.f3723h = new char[i10];
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027 A[PHI: r1
      0x0027: PHI (r1v7 int) = (r1v5 int), (r1v6 int) binds: [B:6:0x0025, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final char[] j() {
        if (this.e == null) {
            this.e = new ArrayList<>();
        }
        this.f3721f = true;
        this.e.add(this.f3723h);
        int length = this.f3723h.length;
        this.f3722g += length;
        this.f3724i = 0;
        int i10 = length + (length >> 1);
        int i11 = LongExposureModule.NEXT_UPDATE_DELAY;
        if (i10 < 500) {
            i10 = i11;
        } else {
            i11 = 65536;
            if (i10 > 65536) {
            }
        }
        char[] cArr = new char[i10];
        this.f3723h = cArr;
        return cArr;
    }

    public final char[] k() {
        if (this.f3720c >= 0) {
            p(1);
        } else {
            char[] cArr = this.f3723h;
            if (cArr == null) {
                this.f3723h = c(0);
            } else if (this.f3724i >= cArr.length) {
                i();
            }
        }
        return this.f3723h;
    }

    public final char[] l() {
        if (this.f3720c >= 0) {
            return this.b;
        }
        char[] cArr = this.f3726k;
        if (cArr != null) {
            return cArr;
        }
        String str = this.f3725j;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.f3726k = charArray;
            return charArray;
        }
        if (this.f3721f) {
            return e();
        }
        char[] cArr2 = this.f3723h;
        return cArr2 == null ? f3718l : cArr2;
    }

    public final void m() {
        char[] cArr;
        this.f3720c = -1;
        this.f3724i = 0;
        this.d = 0;
        this.b = null;
        this.f3726k = null;
        if (this.f3721f) {
            d();
        }
        a aVar = this.f3719a;
        if (aVar == null || (cArr = this.f3723h) == null) {
            return;
        }
        this.f3723h = null;
        aVar.b.set(2, cArr);
    }

    public final void n(char[] cArr, int i10, int i11) {
        this.f3725j = null;
        this.f3726k = null;
        this.b = cArr;
        this.f3720c = i10;
        this.d = i11;
        if (this.f3721f) {
            d();
        }
    }

    public final int o() {
        if (this.f3720c >= 0) {
            return this.d;
        }
        char[] cArr = this.f3726k;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.f3725j;
        return str != null ? str.length() : this.f3722g + this.f3724i;
    }

    public final void p(int i10) {
        int i11 = this.d;
        this.d = 0;
        char[] cArr = this.b;
        this.b = null;
        int i12 = this.f3720c;
        this.f3720c = -1;
        int i13 = i10 + i11;
        char[] cArr2 = this.f3723h;
        if (cArr2 == null || i13 > cArr2.length) {
            this.f3723h = c(i13);
        }
        if (i11 > 0) {
            System.arraycopy(cArr, i12, this.f3723h, 0, i11);
        }
        this.f3722g = 0;
        this.f3724i = i11;
    }

    public final String toString() {
        return g();
    }

    public n(char[] cArr) {
        this.f3719a = null;
        this.f3723h = cArr;
        this.f3724i = cArr.length;
        this.f3720c = -1;
    }
}
