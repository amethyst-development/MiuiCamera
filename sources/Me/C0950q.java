package Me;

import android.opengl.GLES20;
import androidx.annotation.WorkerThread;
import com.xiaomi.renderengine.log.LogRE;

/* JADX INFO: renamed from: Me.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0950q extends AbstractC0940g {
    @Override // Me.t
    public final De.d a() {
        return De.d.f1972x;
    }

    @Override // Me.AbstractC0940g, Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        LogRE.w("PortraitStyleRenderer", "start onAttach");
    }

    @Override // Me.AbstractC0940g, Me.t
    @WorkerThread
    public final void d() {
        super.d();
        LogRE.w("PortraitStyleRenderer", "start onDetach");
    }

    @Override // Me.AbstractC0940g
    public final void g(int i10, Ge.h hVar) {
        super.g(i10, hVar);
        GLES20.glUniform1i(this.f5464q, this.f5443G.d ? 1 : 0);
        GLES20.glUniform1i(this.f5465r, this.f5443G.f2928g ? 1 : 0);
    }
}
