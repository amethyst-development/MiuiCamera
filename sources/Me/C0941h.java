package Me;

import android.opengl.GLES20;
import androidx.annotation.WorkerThread;
import com.xiaomi.renderengine.log.LogRE;

/* JADX INFO: renamed from: Me.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0941h extends AbstractC0940g {
    @Override // Me.t
    public final De.d a() {
        return De.d.f1953f;
    }

    @Override // Me.AbstractC0940g, Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        LogRE.v("FilterCoverRenderer", "onAttach");
    }

    @Override // Me.AbstractC0940g, Me.t
    @WorkerThread
    public final void d() {
        super.d();
        LogRE.v("FilterCoverRenderer", "onDetach");
    }

    @Override // Me.AbstractC0940g
    public final void g(int i10, Ge.h hVar) {
        super.g(i10, hVar);
        GLES20.glUniform1i(this.f5464q, this.f5443G.d ? 1 : 0);
        GLES20.glUniform1i(this.f5465r, this.f5443G.f2928g ? 1 : 0);
        GLES20.glUniform1i(this.f5462o, this.f5443G.f2930i ? 1 : 0);
    }
}
