package ra;

import A.C0535a3;
import android.graphics.Matrix;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: ra.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3233a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<d> f27889a = new ArrayList<>();
    public final ArrayList<float[]> b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f27890c = new b();
    public final b d = new b();
    public final b e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f27891f = new Matrix();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f27892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f27893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f27894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f27895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f27896k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public OCRData.OCRResult f27897l;

    /* JADX INFO: renamed from: ra.a$a, reason: collision with other inner class name */
    public static class C0393a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float[] f27898a;

        public C0393a(OCRData.OCRChar oCRChar, Matrix matrix) {
            float[] fArr = oCRChar.location.box;
            C0535a3.b(fArr);
            float[] fArr2 = new float[fArr.length];
            matrix.mapPoints(fArr2, fArr);
            this.f27898a = fArr2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: ra.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f27900a;
        public static final c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f27901c;
        public static final /* synthetic */ c[] d;

        static {
            c cVar = new c("IDLE", 0);
            f27900a = cVar;
            c cVar2 = new c("ACTIVE_START", 1);
            b = cVar2;
            c cVar3 = new c("ACTIVE_END", 2);
            f27901c = cVar3;
            d = new c[]{cVar, cVar2, cVar3};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) d.clone();
        }
    }

    /* JADX INFO: renamed from: ra.a$d */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f27902a;
        public final float[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f27903c;

        public d(OCRData.OCRLine oCRLine, Matrix matrix) {
            this.f27902a = new ArrayList(oCRLine.Character.length);
            for (OCRData.OCRChar oCRChar : oCRLine.Character) {
                this.f27902a.add(new C0393a(oCRChar, matrix));
            }
            this.b = c(0, this.f27902a.size() - 1);
            this.f27903c = oCRLine.line_text;
        }

        public final boolean a(int i10) {
            return i10 < 0 || i10 >= this.f27902a.size();
        }

        public final int b(c cVar, float f10, float f11) {
            char c6;
            int iOrdinal = cVar.ordinal();
            char c10 = 1;
            int i10 = 0;
            int i11 = -1;
            if (iOrdinal == 1) {
                c6 = 0;
            } else {
                if (iOrdinal != 2) {
                    return -1;
                }
                c6 = 6;
                c10 = 7;
            }
            float f12 = Float.MAX_VALUE;
            while (true) {
                ArrayList arrayList = this.f27902a;
                if (i10 >= arrayList.size()) {
                    return i11;
                }
                float[] fArr = ((C0393a) arrayList.get(i10)).f27898a;
                float fJ = C0535a3.j(f10, f11, fArr[c6], fArr[c10]);
                if (fJ < f12) {
                    i11 = i10;
                    f12 = fJ;
                }
                i10++;
            }
        }

        public final float[] c(int i10, int i11) {
            float[] fArr;
            if (a(i10) || a(i11) || i10 > i11) {
                return new float[0];
            }
            ArrayList arrayList = this.f27902a;
            if (i10 == 0 && i11 == arrayList.size() - 1 && (fArr = this.b) != null) {
                return fArr;
            }
            if (i10 == i11) {
                return ((C0393a) arrayList.get(i10)).f27898a;
            }
            float[] fArr2 = ((C0393a) arrayList.get(i10)).f27898a;
            float[] fArrCopyOf = Arrays.copyOf(((C0393a) arrayList.get(i11)).f27898a, 8);
            fArrCopyOf[0] = fArr2[0];
            fArrCopyOf[1] = fArr2[1];
            fArrCopyOf[2] = fArr2[2];
            fArrCopyOf[3] = fArr2[3];
            return fArrCopyOf;
        }
    }

    /* JADX INFO: renamed from: ra.a$e */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float[] f27904a;
        public final float b;

        public e(float[] fArr, boolean z4, float f10, float f11) {
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[6] - f12;
            float f15 = fArr[7] - f13;
            double d = (f15 * f15) + (f14 * f14);
            this.b = (float) Math.toDegrees((float) Math.acos(f14 / ((float) Math.sqrt(d))));
            double dAcos = (float) Math.acos(f14 / ((float) Math.sqrt(d)));
            float fCos = (float) Math.cos(dAcos);
            float fSin = (float) Math.sin(dAcos);
            if (z4) {
                float f16 = fArr[0];
                float f17 = fArr[1];
                float f18 = f16 - (f10 * fCos);
                float f19 = f11 * fSin;
                float f20 = (fSin * f10) + f17;
                float f21 = fCos * f11;
                this.f27904a = new float[]{f18 + f19, f20 + f21, f18, f20, f16, f17, f19 + f16, f21 + f17};
                return;
            }
            float f22 = fArr[6];
            float f23 = fArr[7];
            float f24 = f11 * fSin;
            float f25 = f11 * fCos;
            float f26 = (fCos * f10) + f22;
            float f27 = f23 - (fSin * f10);
            this.f27904a = new float[]{f22 + f24, f23 + f25, f22, f23, f26, f27, f24 + f26, f27 + f25};
        }
    }

    /* JADX INFO: renamed from: ra.a$f */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27905a;
        public final boolean b;

        public f(int i10, boolean z4) {
            this.f27905a = i10;
            this.b = z4;
        }
    }

    public C3233a(float f10, float f11) {
        this.f27892g = f10;
        this.f27893h = f11;
        this.f27894i = ((float) Math.sqrt((f11 * f11) + (f10 * f10))) / 2.0f;
    }

    public static boolean f(float f10, float f11, float[] fArr) {
        float f12 = fArr[1];
        if (f12 >= f10 || fArr[7] >= f10) {
            return f12 > f11 && fArr[7] > f11;
        }
        return true;
    }

    public final int a(float f10, float f11, int i10) {
        int i11;
        ArrayList<d> arrayList = this.f27889a;
        d dVar = arrayList.get(i10);
        int size = arrayList.size() - 1;
        if (C0535a3.x(f10, f11, dVar.b)) {
            i11 = i10;
        } else {
            int i12 = 1;
            while (true) {
                i11 = i10 - i12;
                int i13 = i10 + i12;
                if (i11 >= 0 && C0535a3.x(f10, f11, arrayList.get(i11).b)) {
                    break;
                }
                if (i13 <= size && C0535a3.x(f10, f11, arrayList.get(i13).b)) {
                    i11 = i13;
                    break;
                }
                if (i11 < 0 && i13 > size) {
                    break;
                }
                i12++;
            }
            i11 = i10;
        }
        float f12 = f11 - this.f27893h;
        if (f(f12, f11, dVar.b)) {
            int i14 = i10 - 1;
            int i15 = i10 + 1;
            if (i14 >= 0 && !f(f12, f11, arrayList.get(i14).b)) {
                i10 = i14;
            } else if (i15 <= size && !f(f12, f11, arrayList.get(i15).b)) {
                i10 = i15;
            }
        }
        return Math.abs(i11 - i10) > 1 ? i11 : i10;
    }

    public final String b() {
        String strSubstring;
        if (!c() || !d()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        b bVar = this.f27890c;
        int i10 = bVar.f27899a;
        while (true) {
            b bVar2 = this.d;
            if (i10 > bVar2.f27899a) {
                return sb2.toString();
            }
            d dVar = this.f27889a.get(i10);
            int i11 = i10 == bVar.f27899a ? bVar.b : 0;
            int size = i10 == bVar2.f27899a ? bVar2.b : dVar.f27902a.size() - 1;
            if (dVar.a(i11) || dVar.a(size) || i11 > size) {
                strSubstring = "";
            } else {
                strSubstring = dVar.f27903c;
                if (i11 != 0 || size != dVar.f27902a.size() - 1) {
                    strSubstring = strSubstring.substring(i11, size + 1);
                }
            }
            sb2.append(strSubstring);
            if (i10 != bVar2.f27899a) {
                sb2.append("\n");
            }
            i10++;
        }
    }

    public final boolean c() {
        return (this.f27897l == null || this.f27889a.isEmpty()) ? false : true;
    }

    public final boolean d() {
        b bVar = this.f27890c;
        if (bVar.f27899a != -1 && bVar.b != -1) {
            b bVar2 = this.d;
            if (bVar2.f27899a != -1 && bVar2.b != -1 && bVar.compareTo(bVar2) <= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        ArrayList<d> arrayList = this.f27889a;
        int size = arrayList.size() - 1;
        if (this.f27890c.a(0, 0) && size >= 0) {
            if (this.d.a(size, arrayList.get(size).f27902a.size() - 1)) {
                return true;
            }
        }
        return false;
    }

    public final b g(b bVar, int i10) {
        ArrayList<d> arrayList = this.f27889a;
        int size = arrayList.get(bVar.f27899a).f27902a.size();
        int i11 = bVar.f27899a;
        int size2 = bVar.b + i10;
        if (size2 >= 0) {
            int i12 = size - 1;
            if (size2 > i12) {
                int i13 = i11 + 1;
                if (i13 < arrayList.size()) {
                    i11 = i13;
                    size2 = 0;
                } else {
                    size2 = i12;
                }
            }
        } else if (i11 - 1 >= 0) {
            i11--;
            size2 = arrayList.get(i11).f27902a.size() - 1;
        } else {
            size2 = 0;
        }
        return new b(i11, size2);
    }

    public final void h() {
        if (!c() || e()) {
            return;
        }
        ArrayList<d> arrayList = this.f27889a;
        int size = arrayList.size() - 1;
        b bVar = this.f27890c;
        bVar.f27899a = 0;
        bVar.b = 0;
        int size2 = arrayList.get(size).f27902a.size() - 1;
        b bVar2 = this.d;
        bVar2.f27899a = size;
        bVar2.b = size2;
        j();
    }

    public final f i(float f10, float f11) {
        int i10 = 0;
        while (true) {
            ArrayList<d> arrayList = this.f27889a;
            if (i10 >= arrayList.size()) {
                return new f(-1, false);
            }
            if (C0535a3.x(f10, f11, arrayList.get(i10).b)) {
                return (i10 < this.f27890c.f27899a || this.d.f27899a < i10) ? new f(i10, true) : new f(i10, false);
            }
            i10++;
        }
    }

    public final void j() {
        ArrayList<float[]> arrayList = this.b;
        arrayList.clear();
        if (!d()) {
            this.f27895j = null;
            this.f27896k = null;
            return;
        }
        b bVar = this.f27890c;
        int i10 = bVar.f27899a;
        while (true) {
            b bVar2 = this.d;
            int i11 = bVar2.f27899a;
            ArrayList<d> arrayList2 = this.f27889a;
            if (i10 > i11) {
                float[] fArr = ((C0393a) arrayList2.get(bVar.f27899a).f27902a.get(bVar.b)).f27898a;
                float f10 = this.f27892g;
                float f11 = this.f27893h;
                this.f27895j = new e(fArr, true, f10, f11);
                this.f27896k = new e(((C0393a) arrayList2.get(bVar2.f27899a).f27902a.get(bVar2.b)).f27898a, false, f10, f11);
                return;
            }
            d dVar = arrayList2.get(i10);
            float[] fArrC = dVar.c(i10 == bVar.f27899a ? bVar.b : 0, i10 == bVar2.f27899a ? bVar2.b : dVar.f27902a.size() - 1);
            if (fArrC.length > 0) {
                arrayList.add(fArrC);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: ra.a$b */
    public static class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27899a;
        public int b;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public b() {
            this.f27899a = -1;
            this.b = -1;
        }

        public final boolean a(int i10, int i11) {
            return this.f27899a == i10 && this.b == i11;
        }

        /* JADX DEBUG: Method merged with bridge method: compareTo(Ljava/lang/Object;)I */
        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final int compareTo(b bVar) {
            int i10 = this.f27899a;
            int i11 = bVar.f27899a;
            if (i10 < i11) {
                return -1;
            }
            if (i10 > i11) {
                return 1;
            }
            return Integer.compare(this.b, bVar.b);
        }

        @JacocoForceIgnore
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.f27899a == bVar.f27899a && this.b == bVar.b;
        }

        @JacocoForceIgnore
        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.f27899a), Integer.valueOf(this.b));
        }

        public b(int i10, int i11) {
            this.f27899a = i10;
            this.b = i11;
        }
    }
}
