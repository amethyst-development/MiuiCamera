package Me;

import android.graphics.Rect;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.renderengine.log.LogRE;

/* JADX INFO: loaded from: classes6.dex */
public final class O extends t {
    public Fe.i d;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1950c0;
    }

    @Override // Me.t
    public final void c(A5.a aVar) {
        this.d = (Fe.i) aVar;
    }

    @Override // Me.t
    public final void d() {
        this.b = false;
    }

    @Override // Me.t
    public final int e(Be.l lVar) {
        if (this.d == null) {
            LogRE.w("YUV444ToRgbRenderer", "skip YUV444ToRgbRenderer because attribute not ready yet!");
            return lVar.f1167c.c();
        }
        MIGL.glBindFramebuffer(lVar.d.a());
        GLES20.glUseProgram(0);
        Rect rect = lVar.f1168f;
        GLES20.glViewport(0, 0, rect.width(), rect.height());
        lVar.f1172j.c(rect.width(), rect.height());
        int i10 = Ge.i.f3142a;
        GLES20.glDisable(3042);
        lVar.f1172j.e();
        Ge.h hVar = lVar.f1172j;
        this.d.getClass();
        float f10 = 0;
        this.d.getClass();
        hVar.g(f10, f10);
        this.d.getClass();
        throw null;
    }
}
