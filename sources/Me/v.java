package Me;

import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends t {
    public int d;
    public FloatBuffer e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FloatBuffer f5558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Fe.e f5559g;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1951d0;
    }

    @Override // Me.t
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        int iA = ShaderManager.a(18);
        this.d = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(v.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        GLES20.glGetUniformLocation(this.d, "uMVPMatrix");
        GLES20.glGetUniformLocation(this.d, "uSTMatrix");
        GLES20.glGetUniformLocation(this.d, "sTexture");
        GLES20.glGetAttribLocation(this.d, "aPosition");
        GLES20.glGetAttribLocation(this.d, "aTexCoord");
        GLES20.glGetUniformLocation(this.d, "swapUV");
        if (this.e == null) {
            this.e = Ge.i.b(Ge.i.b);
        }
        if (this.f5558f == null) {
            this.f5558f = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    public final void c(A5.a aVar) {
        this.f5559g = (Fe.e) aVar;
    }

    @Override // Me.t
    public final void d() {
        this.b = false;
        MIGL.glDeleteProgram(this.d, "RgbToYuvRenderer");
        this.d = 0;
        this.f5559g = null;
    }

    @Override // Me.t
    public final int e(Be.l lVar) {
        System.currentTimeMillis();
        if (this.f5559g != null) {
            throw null;
        }
        LogRE.w("RgbToYuvRenderer", "skip RgbToYuvRenderer because attribute not ready yet!");
        return lVar.f1167c.c();
    }
}
