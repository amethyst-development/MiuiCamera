package Ih;

import android.os.Parcel;
import android.util.Log;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final c f3796a;

    @Nullable
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final b f3797c;

    @Nullable
    public final d d;

    @Nullable
    public final a e;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3798a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3799c;
        public float d;
        public float e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f3800f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f3801g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f3802h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f3803i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f3804j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f3805k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f3806l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f3807m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f3808n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f3809o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f3810p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f3811q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public float f3812r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public float f3813s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f3814t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f3815u;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3816a;

        @Nullable
        public c b;
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f3817a;
        public final int[] b;

        public c(int[] iArr, int[] iArr2) {
            this.f3817a = iArr;
            this.b = iArr2;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3818a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3819c;
        public float d;
        public float e;
    }

    public f(Parcel parcel) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int i10 = parcel.readInt();
        String string = parcel.readString();
        String string2 = parcel.readString();
        if (i10 > 30) {
            Log.e("MaterialConfig", String.format("Error! Can't read this token: the support version is %d, your token version is %d, tokenInfo:%s_%s", 30, Integer.valueOf(i10), string, string2));
            return;
        }
        if (Math.max(0, parcel.readInt()) > 0) {
            int iMax = Math.max(0, parcel.readInt());
            if (iMax > 0) {
                iArr = new int[iMax];
                parcel.readIntArray(iArr);
            } else {
                iArr = null;
            }
            int iMax2 = Math.max(0, parcel.readInt());
            if (iMax2 > 0) {
                iArr2 = new int[iMax2];
                parcel.readIntArray(iArr2);
            } else {
                iArr2 = null;
            }
            int iMax3 = Math.max(0, parcel.readInt());
            if (iMax3 > 0) {
                parcel.readFloatArray(new float[iMax3]);
            }
            this.f3796a = new c(iArr, iArr2);
            if (Math.max(0, parcel.readInt()) > 0) {
                int iMax4 = Math.max(0, parcel.readInt());
                if (iMax4 > 0) {
                    iArr3 = new int[iMax4];
                    parcel.readIntArray(iArr3);
                } else {
                    iArr3 = null;
                }
                int iMax5 = Math.max(0, parcel.readInt());
                if (iMax5 > 0) {
                    iArr4 = new int[iMax5];
                    parcel.readIntArray(iArr4);
                } else {
                    iArr4 = null;
                }
                int iMax6 = Math.max(0, parcel.readInt());
                if (iMax6 > 0) {
                    parcel.readFloatArray(new float[iMax6]);
                }
                this.b = new c(iArr3, iArr4);
            }
        }
        if (Math.max(0, parcel.readInt()) > 0) {
            parcel.readInt();
            parcel.readInt();
            parcel.readInt();
            int i11 = parcel.readInt();
            parcel.readInt();
            int iMax7 = Math.max(0, parcel.readInt());
            if (iMax7 > 0) {
                parcel.readFloatArray(new float[iMax7]);
            }
            c cVar = i10 <= Ec.a.j() * 10 ? this.f3796a : this.b;
            b bVar = new b();
            bVar.f3816a = i11;
            bVar.b = cVar;
            this.f3797c = bVar;
        } else {
            this.f3797c = null;
        }
        if (Math.max(0, parcel.readInt()) > 0) {
            int i12 = parcel.readInt();
            float f10 = parcel.readFloat();
            float f11 = parcel.readFloat();
            float f12 = parcel.readFloat();
            float f13 = parcel.readFloat();
            d dVar = new d();
            dVar.f3818a = i12;
            dVar.b = f10;
            dVar.f3819c = f11;
            dVar.d = f12;
            dVar.e = f13;
            this.d = dVar;
        } else {
            this.d = null;
        }
        if (Math.max(0, parcel.readInt()) <= 0) {
            this.e = null;
            return;
        }
        float f14 = parcel.readFloat();
        float f15 = parcel.readFloat();
        float f16 = parcel.readFloat();
        float f17 = parcel.readFloat();
        float f18 = parcel.readFloat();
        float f19 = parcel.readFloat();
        float f20 = parcel.readFloat();
        float f21 = parcel.readFloat();
        float f22 = parcel.readFloat();
        float f23 = parcel.readFloat();
        float f24 = parcel.readFloat();
        float f25 = parcel.readFloat();
        float f26 = parcel.readFloat();
        float f27 = parcel.readFloat();
        float f28 = parcel.readFloat();
        float f29 = parcel.readFloat();
        float f30 = parcel.readFloat();
        float f31 = parcel.readFloat();
        float f32 = parcel.readFloat();
        float f33 = parcel.readFloat();
        float f34 = parcel.readFloat();
        a aVar = new a();
        aVar.f3798a = f14;
        aVar.b = f15;
        aVar.f3799c = f16;
        aVar.d = f17;
        aVar.e = f18;
        aVar.f3800f = f19;
        aVar.f3801g = f20;
        aVar.f3802h = f21;
        aVar.f3803i = f22;
        aVar.f3804j = f23;
        aVar.f3805k = f24;
        aVar.f3806l = f25;
        aVar.f3807m = f26;
        aVar.f3808n = f27;
        aVar.f3809o = f28;
        aVar.f3810p = f29;
        aVar.f3811q = f30;
        aVar.f3812r = f31;
        aVar.f3813s = f32;
        aVar.f3814t = f33;
        aVar.f3815u = f34;
        this.e = aVar;
    }
}
