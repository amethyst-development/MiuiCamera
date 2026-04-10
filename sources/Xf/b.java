package Xf;

import Vf.b;
import Vf.i;
import Vf.j;
import Vf.w;
import bg.C1384i;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final a f10174A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final a f10175B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final a f10176C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final a f10177D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final a f10178E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final a f10179F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final a f10180G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final a f10181H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final a f10182I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final a f10183J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final a f10184K;
    public static final a L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final a f10185M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f10186a;
    public static final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f10187c;
    public static final C0139b d;
    public static final C0139b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0139b f10188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f10189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f10190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f10191i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f10192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f10193k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f10194l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f10195m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f10196n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0139b f10197o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f10198p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f10199q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f10200r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f10201s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f10202t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f10203u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f10204v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f10205w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f10206x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f10207y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final a f10208z;

    public static class a extends c<Boolean> {
        public final Boolean c(int i10) {
            return Boolean.valueOf(((1 << this.f10210a) & i10) != 0);
        }
    }

    /* JADX INFO: renamed from: Xf.b$b, reason: collision with other inner class name */
    public static class C0139b<E extends C1384i.a> extends c<E> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final E[] f10209c;

        /* JADX WARN: Illegal instructions before constructor call */
        public C0139b(int i10, E[] eArr) {
            if (eArr == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'enumEntries' of kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField.bitWidth must not be null");
            }
            int i11 = 1;
            int length = eArr.length - 1;
            if (length != 0) {
                for (int i12 = 31; i12 >= 0; i12--) {
                    if (((1 << i12) & length) != 0) {
                        i11 = 1 + i12;
                    }
                }
                throw new IllegalStateException("Empty enum: " + eArr.getClass());
            }
            super(i10, i11);
            this.f10209c = eArr;
        }

        public final Object c(int i10) {
            int i11 = (1 << this.b) - 1;
            int i12 = this.f10210a;
            int i13 = (i10 & (i11 << i12)) >> i12;
            for (E e : this.f10209c) {
                if (e.getNumber() == i13) {
                    return e;
                }
            }
            return null;
        }
    }

    public static abstract class c<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10210a;
        public final int b;

        public c(int i10, int i11) {
            this.f10210a = i10;
            this.b = i11;
        }

        public static a a(c<?> cVar) {
            return new a(cVar.f10210a + cVar.b, 1);
        }

        public static a b() {
            return new a(0, 1);
        }
    }

    static {
        a aVarB = c.b();
        f10186a = aVarB;
        b = c.a(aVarB);
        a aVarB2 = c.b();
        f10187c = aVarB2;
        w[] wVarArrValues = w.values();
        int i10 = aVarB2.f10210a + aVarB2.b;
        C0139b c0139b = new C0139b(i10, wVarArrValues);
        d = c0139b;
        j[] jVarArrValues = j.values();
        int i11 = i10 + c0139b.b;
        C0139b c0139b2 = new C0139b(i11, jVarArrValues);
        e = c0139b2;
        b.c[] cVarArrValues = b.c.values();
        int i12 = c0139b2.b;
        C0139b c0139b3 = new C0139b(i11 + i12, cVarArrValues);
        f10188f = c0139b3;
        a aVarA = c.a(c0139b3);
        f10189g = aVarA;
        a aVarA2 = c.a(aVarA);
        f10190h = aVarA2;
        a aVarA3 = c.a(aVarA2);
        f10191i = aVarA3;
        a aVarA4 = c.a(aVarA3);
        f10192j = aVarA4;
        a aVarA5 = c.a(aVarA4);
        f10193k = aVarA5;
        f10194l = c.a(aVarA5);
        a aVarA6 = c.a(c0139b);
        f10195m = aVarA6;
        f10196n = c.a(aVarA6);
        C0139b c0139b4 = new C0139b(i11 + i12, i.values());
        f10197o = c0139b4;
        a aVarA7 = c.a(c0139b4);
        f10198p = aVarA7;
        a aVarA8 = c.a(aVarA7);
        f10199q = aVarA8;
        a aVarA9 = c.a(aVarA8);
        f10200r = aVarA9;
        a aVarA10 = c.a(aVarA9);
        f10201s = aVarA10;
        a aVarA11 = c.a(aVarA10);
        f10202t = aVarA11;
        a aVarA12 = c.a(aVarA11);
        f10203u = aVarA12;
        a aVarA13 = c.a(aVarA12);
        f10204v = aVarA13;
        f10205w = c.a(aVarA13);
        a aVarA14 = c.a(c0139b4);
        f10206x = aVarA14;
        a aVarA15 = c.a(aVarA14);
        f10207y = aVarA15;
        a aVarA16 = c.a(aVarA15);
        f10208z = aVarA16;
        a aVarA17 = c.a(aVarA16);
        f10174A = aVarA17;
        a aVarA18 = c.a(aVarA17);
        f10175B = aVarA18;
        a aVarA19 = c.a(aVarA18);
        f10176C = aVarA19;
        a aVarA20 = c.a(aVarA19);
        f10177D = aVarA20;
        a aVarA21 = c.a(aVarA20);
        f10178E = aVarA21;
        f10179F = c.a(aVarA21);
        a aVarA22 = c.a(aVarB2);
        f10180G = aVarA22;
        a aVarA23 = c.a(aVarA22);
        f10181H = aVarA23;
        f10182I = c.a(aVarA23);
        a aVarA24 = c.a(c0139b2);
        f10183J = aVarA24;
        a aVarA25 = c.a(aVarA24);
        f10184K = aVarA25;
        L = c.a(aVarA25);
        f10185M = c.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "modality";
        } else if (i10 == 2) {
            objArr[0] = "kind";
        } else if (i10 != 5) {
            if (i10 == 6) {
                objArr[0] = "memberKind";
            } else if (i10 != 8) {
                if (i10 != 9) {
                    if (i10 != 11) {
                        objArr[0] = "visibility";
                    }
                }
            }
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags";
        switch (i10) {
            case 3:
                objArr[2] = "getConstructorFlags";
                break;
            case 4:
            case 5:
            case 6:
                objArr[2] = "getFunctionFlags";
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "getPropertyFlags";
                break;
            case 10:
            case 11:
                objArr[2] = "getAccessorFlags";
                break;
            default:
                objArr[2] = "getClassFlags";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }
}
