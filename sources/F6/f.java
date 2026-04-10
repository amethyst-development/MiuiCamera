package F6;

import A.Q;
import java.io.Closeable;
import z6.AbstractC3745f;
import z6.AbstractC3750k;
import z6.C3744e;
import z6.C3749j;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends AbstractC3750k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f2778c;
    public b d;
    public f e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f2779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2781h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(int i10, f fVar, b bVar) {
        this.f30617a = i10;
        this.f2778c = fVar;
        this.d = bVar;
        this.b = -1;
    }

    @Override // z6.AbstractC3750k
    public final String a() {
        return this.f2779f;
    }

    @Override // z6.AbstractC3750k
    public final Object b() {
        return this.f2780g;
    }

    @Override // z6.AbstractC3750k
    public final AbstractC3750k c() {
        return this.f2778c;
    }

    @Override // z6.AbstractC3750k
    public final void g(Object obj) {
        this.f2780g = obj;
    }

    public final f i(Object obj) {
        f fVar = this.e;
        if (fVar == null) {
            b bVar = this.d;
            f fVar2 = new f(1, this, bVar != null ? bVar.a() : null, obj);
            this.e = fVar2;
            return fVar2;
        }
        fVar.f30617a = 1;
        fVar.b = -1;
        fVar.f2779f = null;
        fVar.f2781h = false;
        fVar.f2780g = obj;
        b bVar2 = fVar.d;
        if (bVar2 != null) {
            bVar2.b = null;
            bVar2.f2762c = null;
            bVar2.d = null;
        }
        return fVar;
    }

    public final f j(Object obj) {
        f fVar = this.e;
        if (fVar == null) {
            b bVar = this.d;
            f fVar2 = new f(2, this, bVar != null ? bVar.a() : null, obj);
            this.e = fVar2;
            return fVar2;
        }
        fVar.f30617a = 2;
        fVar.b = -1;
        fVar.f2779f = null;
        fVar.f2781h = false;
        fVar.f2780g = obj;
        b bVar2 = fVar.d;
        if (bVar2 != null) {
            bVar2.b = null;
            bVar2.f2762c = null;
            bVar2.d = null;
        }
        return fVar;
    }

    public final int k(String str) throws C3749j {
        if (this.f30617a != 2 || this.f2781h) {
            return 4;
        }
        this.f2781h = true;
        this.f2779f = str;
        b bVar = this.d;
        if (bVar == null || !bVar.b(str)) {
            return this.b < 0 ? 0 : 1;
        }
        String strE = Q.e("Duplicate field '", str, "'");
        Closeable closeable = bVar.f2761a;
        throw new C3744e(strE, closeable instanceof AbstractC3745f ? (AbstractC3745f) closeable : null);
    }

    public final int l() {
        int i10 = this.f30617a;
        if (i10 == 2) {
            if (!this.f2781h) {
                return 5;
            }
            this.f2781h = false;
            this.b++;
            return 2;
        }
        if (i10 == 1) {
            int i11 = this.b;
            this.b = i11 + 1;
            return i11 < 0 ? 0 : 1;
        }
        int i12 = this.b + 1;
        this.b = i12;
        return i12 == 0 ? 0 : 3;
    }

    public f(int i10, f fVar, b bVar, Object obj) {
        this.f30617a = i10;
        this.f2778c = fVar;
        this.d = bVar;
        this.b = -1;
        this.f2780g = obj;
    }
}
