package Me;

import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;

/* JADX INFO: loaded from: classes6.dex */
public final class Q extends t {
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Fe.j f5361g;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1947a0;
    }

    @Override // Me.t
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        int iA = ShaderManager.a(16);
        this.f5360f = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(Q.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        GLES20.glGetUniformLocation(this.f5360f, "uMVPMatrix");
        GLES20.glGetUniformLocation(this.f5360f, "uSTMatrix");
        this.d = GLES20.glGetAttribLocation(this.f5360f, "aPosition");
        this.e = GLES20.glGetAttribLocation(this.f5360f, "aTexCoord");
        GLES20.glGetUniformLocation(this.f5360f, "uYuvTexture");
        GLES20.glGetUniformLocation(this.f5360f, "swapUV");
    }

    @Override // Me.t
    public final void c(A5.a aVar) {
        this.f5361g = (Fe.j) aVar;
    }

    @Override // Me.t
    public final void d() {
        this.b = false;
        MIGL.glDeleteProgram(this.f5360f, "YuvToRgbRenderer");
        this.f5360f = 0;
        this.f5361g = null;
    }

    @Override // Me.t
    public final int e(Be.l lVar) {
        if (this.f5361g == null) {
            LogRE.w("YuvToRgbRenderer", "skip YuvToRgbRender because attribute not ready yet!");
            return lVar.f1167c.c();
        }
        System.currentTimeMillis();
        Rect rect = lVar.f1168f;
        Size size = lVar.f1169g;
        if (size == null) {
            size = new Size(rect.width(), rect.height());
        }
        MIGL.glBindFramebuffer(lVar.d.a());
        GLES20.glUseProgram(this.f5360f);
        int i10 = Ge.i.f3142a;
        GLES20.glDisable(3042);
        Rect rect2 = lVar.f1168f;
        GLES20.glViewport(0, 0, rect2.width(), rect2.height());
        lVar.f1172j.c(rect2.width(), rect2.height());
        lVar.f1172j.e();
        lVar.f1172j.f(rect.width(), rect.height());
        float[] fArr = lVar.f1172j.e;
        float width = rect.left / size.getWidth();
        float height = rect.top / size.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, rect.width() / size.getWidth(), rect.height() / size.getHeight(), 1.0f);
        GLES20.glEnableVertexAttribArray(this.d);
        GLES20.glEnableVertexAttribArray(this.e);
        this.f5361g.getClass();
        throw null;
    }
}
