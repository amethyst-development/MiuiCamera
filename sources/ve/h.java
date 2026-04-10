package ve;

import android.util.Size;
import ve.C3508a;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f29405n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f29406o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f29407p;

    public h(int i10, String str) {
        super(str);
        this.f29405n = i10;
    }

    @Override // ve.e, ve.C3508a
    public final void a(Pe.a aVar, String requestLayerGroup) {
        kotlin.jvm.internal.l.f(requestLayerGroup, "requestLayerGroup");
        if (h(requestLayerGroup)) {
            int i10 = this.f29405n;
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
        this.f29406o = 0;
        this.f29407p = 0;
        for (C3508a c3508a : this.f29398m) {
            c3508a.i(this.f29379g, this.f29380h);
            int i10 = this.f29406o;
            int i11 = c3508a.f29379g;
            C3508a.C0419a c0419a = c3508a.d;
            this.f29406o = Math.max(i10, i11 + c0419a.d);
            this.f29407p = c3508a.f29380h + c0419a.e + this.f29407p;
        }
        int i12 = this.f29406o;
        this.f29406o = (i12 % 2) + i12;
        int i13 = this.f29407p;
        this.f29407p = (i13 % 2) + i13;
        return this.f29405n % 180 != 0 ? new Size(this.f29407p, this.f29406o) : new Size(this.f29406o, this.f29407p);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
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
        int i18;
        int i19 = 0;
        for (C3508a c3508a : this.f29398m) {
            c3508a.i(i10, i11);
            if (this.f29405n % 180 != 0) {
                c3508a.g(c3508a.f29380h, c3508a.f29379g);
            } else {
                c3508a.g(c3508a.f29379g, c3508a.f29380h);
            }
            C3508a.C0419a c0419a = c3508a.d;
            int i20 = c0419a.f29386c;
            if ((i20 & 32) != 0) {
                i13 = (this.f29406o / 2) - (c3508a.f29379g / 2);
                i14 = c0419a.d;
            } else if ((i20 & 8) != 0) {
                i13 = this.f29406o - c3508a.f29379g;
                i14 = c0419a.d;
            } else {
                i12 = c0419a.d;
                c3508a.e = i12;
                i15 = this.d.b;
                if (i15 != -2 && (i20 & 2) != 0) {
                    i17 = i11 - c3508a.f29380h;
                    i18 = c0419a.e;
                } else if (i15 == -2 || (i20 & 16) == 0) {
                    i16 = c0419a.e + i19;
                    c3508a.e = i12 - (i12 % 2);
                    c3508a.f29378f = i16 - (i16 % 2);
                    i19 += c3508a.f29380h + c0419a.e;
                } else {
                    i17 = (i11 / 2) - (c3508a.f29380h / 2);
                    i18 = c0419a.e;
                }
                i16 = i17 + i18;
                c3508a.e = i12 - (i12 % 2);
                c3508a.f29378f = i16 - (i16 % 2);
                i19 += c3508a.f29380h + c0419a.e;
            }
            i12 = i13 + i14;
            c3508a.e = i12;
            i15 = this.d.b;
            if (i15 != -2) {
                if (i15 == -2) {
                }
                i16 = c0419a.e + i19;
            }
            c3508a.e = i12 - (i12 % 2);
            c3508a.f29378f = i16 - (i16 % 2);
            i19 += c3508a.f29380h + c0419a.e;
        }
    }
}
