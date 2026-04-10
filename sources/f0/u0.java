package f0;

import A.C0644w3;
import P5.C0998h;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v0 f21976a;
    public v0 b;

    public final int a(boolean z4) {
        int iB = b();
        if (z4) {
            return iB;
        }
        if (iB == 4) {
            return ((com.android.camera.module.L.i() && C0998h.y2(F3.f.T().P())) || com.android.camera.data.data.j.T() || ((com.android.camera.module.L.k() || com.android.camera.module.L.m(com.android.camera.module.L.f15593a)) && C0998h.v3(F3.f.T().P()))) ? 4 : 0;
        }
        if (iB != 5) {
            return iB;
        }
        return 1;
    }

    public final int b() {
        v0 v0Var = this.b;
        if (v0Var == null) {
            return 0;
        }
        kotlin.jvm.internal.l.c(v0Var);
        return v0Var.e;
    }

    public final void c(v0 v0Var) {
        Log.d("DataItemRunning", C0644w3.i("setPaintCondition: ", v0Var.e), new Object[0]);
        this.f21976a = this.b;
        this.b = v0Var;
    }
}
