package Y6;

import J6.C;
import java.io.IOException;
import y6.AbstractC3670K;
import z6.AbstractC3745f;
import z6.C3744e;

/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3670K<?> f10289a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10290c = false;

    public u(AbstractC3670K<?> abstractC3670K) {
        this.f10289a = abstractC3670K;
    }

    public final void a(AbstractC3745f abstractC3745f, C c6, j jVar) throws IOException {
        this.f10290c = true;
        if (abstractC3745f.c()) {
            Object obj = this.b;
            abstractC3745f.D(obj == null ? null : String.valueOf(obj));
            return;
        }
        C6.j jVar2 = jVar.b;
        if (jVar2 != null) {
            abstractC3745f.s(jVar2);
            jVar.d.f(this.b, abstractC3745f, c6);
        }
    }

    public final boolean b(AbstractC3745f abstractC3745f, C c6, j jVar) throws IOException {
        if (this.b == null) {
            return false;
        }
        if (!this.f10290c && !jVar.e) {
            return false;
        }
        if (abstractC3745f.c()) {
            String.valueOf(this.b);
            throw new C3744e("No native support for writing Object Ids", abstractC3745f);
        }
        jVar.d.f(this.b, abstractC3745f, c6);
        return true;
    }
}
