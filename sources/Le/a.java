package Le;

import A.C0589l2;
import Be.l;
import android.opengl.GLES20;
import androidx.work.Data;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.FloatBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4947a = 0;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4948c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4951h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4953j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4954k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4955l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4956m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4957n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4958o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4959p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public FloatBuffer f4960q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public FloatBuffer f4961r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f4962s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int[] f4963t;

    public final void a(int i10, int i11, int i12) {
        int i13;
        int[] iArr = this.f4962s;
        if (iArr[i12] != 0 && (i13 = this.f4963t[i12]) != 0) {
            MIGL.glBindFramebuffer(i13);
            return;
        }
        int iGlGenTextures = MIGL.glGenTextures("BaseProgram");
        GLES20.glBindTexture(3553, iGlGenTextures);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexImage2D(3553, 0, 6408, i10, i11, 0, 6408, 5121, null);
        StringBuilder sbB = C0589l2.b(i10, i11, "glTexture textureSize=", "x", " id=");
        sbB.append(iGlGenTextures);
        Log.v("BaseProgram", sbB.toString());
        iArr[i12] = iGlGenTextures;
        if (!GLES20.glIsTexture(this.f4962s[i12])) {
            Log.e("BaseProgram", "texture is not available, id:" + this.f4962s[i12], new Object[0]);
        }
        this.f4963t[i12] = MIGL.glGenFramebuffers("BaseProgram");
        MIGL.glBindFramebuffer(this.f4963t[i12]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f4962s[i12], 0);
    }

    public final void b(l lVar, int i10, int i11) {
        if (!GLES20.glIsProgram(this.f4947a)) {
            LogRE.e("BaseProgram", "Invalid shader program. shaderProgram:" + this.f4947a);
            return;
        }
        lVar.f1172j.b();
        GLES20.glUseProgram(this.f4947a);
        GLES20.glViewport(0, 0, i10, i11);
        float f10 = i10;
        float f11 = i11;
        lVar.f1172j.c(f10, f11);
        lVar.f1172j.f(f10, f11);
    }

    public final void c(int[] iArr, int[] iArr2) {
        d();
        if (this.f4960q == null) {
            this.f4960q = Ge.i.b(Ge.i.b);
        }
        if (this.f4961r == null) {
            this.f4961r = Ge.i.b(Ge.i.d);
        }
        this.f4962s = iArr;
        this.f4963t = iArr2;
    }

    public abstract void d();

    public final void e() {
        MIGL.glDeleteTextures(this.f4962s, "BaseProgram");
        Arrays.fill(this.f4962s, 0);
        MIGL.glDeleteFramebuffers(this.f4963t, "BaseProgram");
        Arrays.fill(this.f4963t, 0);
        MIGL.glDeleteProgram(this.f4947a, "BaseProgram");
        this.f4947a = 0;
    }
}
