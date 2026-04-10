package ve;

import android.util.Size;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f29419n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f29420o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f29421p;

    public n(int i10) {
        super(0);
        this.f29419n = i10;
    }

    @Override // ve.e, ve.C3508a
    public final void a(Pe.a aVar, String requestLayerGroup) {
        kotlin.jvm.internal.l.f(requestLayerGroup, "requestLayerGroup");
        if (h(requestLayerGroup)) {
            int i10 = this.f29419n;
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
        ArrayList<C3508a> arrayList = this.f29398m;
        arrayList.get(0).i(this.f29379g, this.f29380h);
        this.f29420o = arrayList.get(0).f29379g;
        this.f29421p = arrayList.get(0).f29380h;
        return this.f29419n % 180 != 0 ? new Size(this.f29421p, this.f29420o) : new Size(this.f29420o, this.f29421p);
    }

    @Override // ve.e, ve.C3508a
    public final void g(int i10, int i11) {
        if (this.f29419n % 180 != 0) {
            super.g(i11, i10);
        } else {
            super.g(i10, i11);
        }
    }
}
