package L0;

import A.C0565g3;
import S3.g;
import android.content.res.Resources;
import com.android.camera.log.Log;
import w7.C3593b;

/* JADX INFO: renamed from: L0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0931x implements V3.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X f4623a;

    public C0931x(Resources resources) {
        X x2 = new X();
        this.f4623a = x2;
        x2.f4538l = resources;
    }

    @Override // V3.G
    public final X nc() {
        return this.f4623a;
    }

    @Override // S3.a
    public final void registerProtocol() {
        Log.d("DualVideoRenderProtocol", "registerProtocol: ", new Object[0]);
        g.a.f8386a.a(V3.G.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        Log.d("DualVideoRenderProtocol", "unRegisterProtocol: ", new Object[0]);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
        if (M0.f.f().f5072a.stream().anyMatch(new He.c(1))) {
            M0.f fVarF = M0.f.f();
            synchronized (fVarF) {
                fVarF.f5072a.removeIf(new C0565g3(3));
            }
            com.android.camera.data.data.v.g().j();
        }
        g.a.f8386a.b(V3.G.class, this);
    }
}
