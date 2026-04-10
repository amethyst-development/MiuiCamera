package ve;

import android.util.Size;
import ve.C3508a;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f29402n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f29403o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f29404p;

    public g(int i10, String str) {
        super(str);
        this.f29402n = i10;
    }

    @Override // ve.e, ve.C3508a
    public final void a(Pe.a aVar, String requestLayerGroup) {
        kotlin.jvm.internal.l.f(requestLayerGroup, "requestLayerGroup");
        if (h(requestLayerGroup)) {
            int i10 = this.f29402n;
            aVar.k(i10, this.f29379g / 2.0f, this.f29380h / 2.0f);
            if (i10 % 180 != 0) {
                int i11 = this.f29379g;
                int i12 = this.f29380h;
                aVar.l((i11 - i12) / 2.0f, (i12 - i11) / 2.0f);
            }
            super.a(aVar, requestLayerGroup);
        }
    }

    @Override // ve.C3508a
    public final Size f() {
        this.f29403o = 0;
        this.f29404p = 0;
        for (C3508a c3508a : this.f29398m) {
            c3508a.i(this.f29379g, this.f29380h);
            int i10 = this.f29403o;
            int i11 = c3508a.f29379g;
            C3508a.C0419a c0419a = c3508a.d;
            this.f29403o = Math.max(i10, i11 + c0419a.d);
            this.f29404p = Math.max(this.f29404p, c3508a.f29380h + c0419a.e);
        }
        int i12 = this.f29403o;
        this.f29403o = (i12 % 2) + i12;
        int i13 = this.f29404p;
        this.f29404p = (i13 % 2) + i13;
        return this.f29402n % 180 != 0 ? new Size(this.f29404p, this.f29403o) : new Size(this.f29403o, this.f29404p);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    @Override // ve.e, ve.C3508a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        for (C3508a c3508a : this.f29398m) {
            c3508a.i(i10, i11);
            if (this.f29402n % 180 != 0) {
                c3508a.g(c3508a.f29380h, c3508a.f29379g);
            } else {
                c3508a.g(c3508a.f29379g, c3508a.f29380h);
            }
            C3508a.C0419a c0419a = c3508a.d;
            int i18 = c0419a.f29386c;
            if ((i18 & 32) != 0) {
                i13 = (this.f29403o / 2) - (c3508a.f29379g / 2);
                i14 = c0419a.d;
            } else if ((i18 & 8) != 0) {
                i13 = this.f29403o - c3508a.f29379g;
                i14 = c0419a.d;
            } else {
                i12 = c0419a.d;
                c3508a.e = i12;
                if ((i18 & 16) == 0) {
                    i16 = (this.f29404p / 2) - (c3508a.f29380h / 2);
                    i17 = c0419a.e;
                } else if ((i18 & 2) != 0) {
                    i16 = this.f29404p - c3508a.f29380h;
                    i17 = c0419a.e;
                } else {
                    i15 = c0419a.e;
                    c3508a.e = i12 - (i12 % 2);
                    c3508a.f29378f = i15 - (i15 % 2);
                }
                i15 = i16 + i17;
                c3508a.e = i12 - (i12 % 2);
                c3508a.f29378f = i15 - (i15 % 2);
            }
            i12 = i13 + i14;
            c3508a.e = i12;
            if ((i18 & 16) == 0) {
            }
            i15 = i16 + i17;
            c3508a.e = i12 - (i12 % 2);
            c3508a.f29378f = i15 - (i15 % 2);
        }
    }
}
