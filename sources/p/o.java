package p;

import androidx.annotation.Nullable;
import java.util.Collections;
import z.C3731a;

/* JADX INFO: loaded from: classes.dex */
public final class o<K, A> extends AbstractC3123a<K, A> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A f27373i;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public o(@Nullable Object obj, z.c cVar) {
        super(Collections.emptyList());
        j(cVar);
        this.f27373i = obj;
    }

    @Override // p.AbstractC3123a
    public final float c() {
        return 1.0f;
    }

    @Override // p.AbstractC3123a
    public final A f() {
        z.c<A> cVar = this.e;
        A a10 = this.f27373i;
        return (A) cVar.b(a10, a10);
    }

    @Override // p.AbstractC3123a
    public final A g(C3731a<K> c3731a, float f10) {
        return f();
    }

    @Override // p.AbstractC3123a
    public final void h() {
        if (this.e != null) {
            super.h();
        }
    }
}
