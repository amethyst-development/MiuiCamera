package Me;

import android.graphics.Rect;
import android.opengl.GLES20;
import androidx.annotation.WorkerThread;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.milab.filtersdk.CandySDK;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.FloatBuffer;

/* JADX INFO: renamed from: Me.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0944k extends t {
    public CandySDK d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Fe.d f5488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FloatBuffer f5489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FloatBuffer f5490h;

    @Override // Me.t
    public final De.d a() {
        return De.d.f1961l;
    }

    @Override // Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        if (this.b) {
            LogRE.w("KaleidoscopeRenderer", "skip onAttach, this renderer already be attached");
            return;
        }
        super.b(kVar);
        int iA = ShaderManager.a(7);
        this.e = iA;
        if (iA == 0) {
            throw new IllegalArgumentException(K2.j.h(C0944k.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iA);
        GLES20.glGetUniformLocation(this.e, "uMVPMatrix");
        GLES20.glGetUniformLocation(this.e, "uSTMatrix");
        GLES20.glGetAttribLocation(this.e, "aPosition");
        GLES20.glGetAttribLocation(this.e, "aTexCoord");
        GLES20.glGetUniformLocation(this.e, "sTexture");
        GLES20.glGetUniformLocation(this.e, "uMode");
        GLES20.glGetUniformLocation(this.e, "uResolution");
        if (this.f5489g == null) {
            this.f5489g = Ge.i.b(Ge.i.b);
        }
        if (this.f5490h == null) {
            this.f5490h = Ge.i.b(Ge.i.d);
        }
    }

    @Override // Me.t
    public final void c(A5.a aVar) {
        if (((De.d) aVar.b) == De.d.f1961l) {
            this.f5488f = (Fe.d) aVar;
            LogRE.d("KaleidoscopeRenderer", "onAttributeUpdate");
        } else {
            LogRE.e("KaleidoscopeRenderer", "onAttributeUpdate exception, unsupported attr type:" + ((De.d) aVar.b));
        }
    }

    @Override // Me.t
    @WorkerThread
    public final void d() {
        if (!this.b) {
            LogRE.w("KaleidoscopeRenderer", "skip onDetach, this renderer already be detached");
            return;
        }
        CandySDK candySDK = this.d;
        if (candySDK != null) {
            candySDK.e();
            this.d = null;
        }
        this.b = false;
        MIGL.glDeleteProgram(this.e, "KaleidoscopeRenderer");
        this.e = 0;
    }

    @Override // Me.t
    @WorkerThread
    public final int e(Be.l lVar) {
        int i10;
        i10 = 5;
        if (this.d == null) {
            CandySDK candySDK = new CandySDK(6);
            this.d = candySDK;
            candySDK.a("Kaleidoscope");
        }
        String str = this.f5488f.f2938c;
        str.getClass();
        switch (str) {
            case "1":
                break;
            case "2":
                i10 = 4;
                break;
            case "3":
                i10 = 3;
                break;
            case "4":
                i10 = 2;
                break;
            case "5":
                i10 = 1;
                break;
            case "6":
                i10 = 6;
                break;
            default:
                i10 = 0;
                break;
        }
        float fWidth = lVar.f1168f.width();
        Rect rect = lVar.f1168f;
        this.d.i("Kaleidoscope;uMode=" + i10);
        this.d.d(lVar.f1172j.e, lVar.f1167c.c(), lVar.d.a(), rect.width(), rect.height(), new float[]{0.0f, 0.0f, fWidth, rect.height()});
        MIGL.checkGlError("CandySDK");
        return lVar.d.c();
    }
}
