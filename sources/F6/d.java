package F6;

import A.Q;
import java.io.Closeable;
import z6.AbstractC3748i;
import z6.AbstractC3750k;
import z6.C3747h;
import z6.C3749j;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends AbstractC3750k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f2770c;
    public final b d;
    public d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f2771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2773h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2774i;

    public d(d dVar, b bVar, int i10, int i11, int i12) {
        this.f2770c = dVar;
        this.d = bVar;
        this.f30617a = i10;
        this.f2773h = i11;
        this.f2774i = i12;
        this.b = -1;
    }

    @Override // z6.AbstractC3750k
    public final String a() {
        return this.f2771f;
    }

    @Override // z6.AbstractC3750k
    public final Object b() {
        return this.f2772g;
    }

    @Override // z6.AbstractC3750k
    public final AbstractC3750k c() {
        return this.f2770c;
    }

    @Override // z6.AbstractC3750k
    public final void g(Object obj) {
        this.f2772g = obj;
    }

    public final d i(int i10, int i11) {
        d dVar = this.e;
        if (dVar == null) {
            b bVar = this.d;
            dVar = new d(this, bVar != null ? bVar.a() : null, 1, i10, i11);
            this.e = dVar;
        } else {
            dVar.f30617a = 1;
            dVar.b = -1;
            dVar.f2773h = i10;
            dVar.f2774i = i11;
            dVar.f2771f = null;
            dVar.f2772g = null;
            b bVar2 = dVar.d;
            if (bVar2 != null) {
                bVar2.b = null;
                bVar2.f2762c = null;
                bVar2.d = null;
            }
        }
        return dVar;
    }

    public final d j(int i10, int i11) {
        d dVar = this.e;
        if (dVar == null) {
            b bVar = this.d;
            d dVar2 = new d(this, bVar != null ? bVar.a() : null, 2, i10, i11);
            this.e = dVar2;
            return dVar2;
        }
        dVar.f30617a = 2;
        dVar.b = -1;
        dVar.f2773h = i10;
        dVar.f2774i = i11;
        dVar.f2771f = null;
        dVar.f2772g = null;
        b bVar2 = dVar.d;
        if (bVar2 != null) {
            bVar2.b = null;
            bVar2.f2762c = null;
            bVar2.d = null;
        }
        return dVar;
    }

    public final boolean k() {
        int i10 = this.b + 1;
        this.b = i10;
        return this.f30617a != 0 && i10 > 0;
    }

    public final void l(String str) throws C3749j {
        this.f2771f = str;
        b bVar = this.d;
        if (bVar == null || !bVar.b(str)) {
            return;
        }
        Closeable closeable = bVar.f2761a;
        throw new C3747h(closeable instanceof AbstractC3748i ? (AbstractC3748i) closeable : null, Q.e("Duplicate field '", str, "'"));
    }
}
