package Ke;

import De.e;
import Ge.a;
import Ge.h;
import Ge.i;
import K2.j;
import android.graphics.Rect;
import android.opengl.GLES20;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.ShaderManager;
import com.xiaomi.renderengine.log.LogRE;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f4377a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4378c = 0;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FloatBuffer f4384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public FloatBuffer f4385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FloatBuffer f4386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4387n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4388o;

    public a(e eVar) {
        this.f4377a = eVar;
        c();
        b();
    }

    public final void a(int i10, Ge.a aVar, int i11, Ge.a aVar2, int i12, int i13, float[] fArr, Rect rect, h hVar) {
        hVar.e();
        MIGL.checkGlErrorAndExit("clear error!");
        MIGL.glBindFramebuffer(i11);
        if (i11 != 0) {
            hVar.b();
        }
        if (!GLES20.glIsProgram(this.f4378c)) {
            LogRE.w("TextureProgram", "Invalid shader program. shaderProgram:" + this.f4378c);
            d();
            c();
            b();
        }
        GLES20.glUseProgram(this.f4378c);
        GLES20.glEnableVertexAttribArray(this.f4380g);
        GLES20.glEnableVertexAttribArray(this.f4381h);
        GLES20.glViewport(0, 0, i12, i13);
        hVar.c(i12, i13);
        hVar.g(rect.left, rect.top);
        hVar.f(rect.width(), rect.height());
        float f10 = hVar.f3138g;
        float f11 = hVar.f3139h;
        e eVar = e.b;
        e eVar2 = this.f4377a;
        float[] fArr2 = eVar2 == eVar ? fArr : hVar.e;
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.b, i10);
        if (f10 < 0.95f || f11 >= 0.0f) {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
        } else {
            GLES20.glDisable(3042);
        }
        GLES20.glUniformMatrix4fv(this.d, 1, false, hVar.a(), 0);
        GLES20.glUniformMatrix4fv(this.e, 1, false, fArr2, 0);
        GLES20.glUniform1i(this.f4379f, 0);
        GLES20.glUniform1f(this.f4382i, f10);
        GLES20.glUniform1f(this.f4383j, f11);
        int i14 = this.f4387n;
        a.f fVar = Ge.a.d;
        if (i14 != -1) {
            if (aVar == fVar && aVar2 == Ge.a.f3100g) {
                GLES20.glUniform1f(i14, 1.0f);
            } else {
                GLES20.glUniform1f(i14, 0.0f);
            }
        }
        int i15 = this.f4388o;
        if (i15 != -1) {
            a.C0042a c0042a = Ge.a.f3097a;
            a.e eVar3 = Ge.a.f3098c;
            if ((aVar == c0042a && aVar2 == eVar3) || (aVar == fVar && aVar2 == eVar3)) {
                GLES20.glUniform1f(i15, 1.0f);
            } else {
                GLES20.glUniform1f(i15, 0.0f);
            }
        }
        GLES20.glVertexAttribPointer(this.f4380g, 2, 5126, false, 8, (Buffer) this.f4384k);
        if (eVar2 == eVar) {
            GLES20.glVertexAttribPointer(this.f4381h, 2, 5126, false, 8, (Buffer) this.f4385l);
        } else {
            GLES20.glVertexAttribPointer(this.f4381h, 2, 5126, false, 8, (Buffer) this.f4386m);
        }
        GLES20.glDrawArrays(5, 0, 4);
        MIGL.glBindFramebuffer(0);
        GLES20.glDisableVertexAttribArray(this.f4380g);
        GLES20.glDisableVertexAttribArray(this.f4381h);
        hVar.d();
        MIGL.checkGlErrorAndExit("check error!");
    }

    public final void b() {
        if (this.f4384k == null) {
            this.f4384k = i.b(i.b);
        }
        if (this.f4377a == e.b) {
            if (this.f4385l == null) {
                this.f4385l = i.b(i.f3143c);
            }
        } else if (this.f4386m == null) {
            this.f4386m = i.b(i.d);
        }
    }

    public final void c() {
        StringBuilder sb2 = new StringBuilder("initShader start, mTextureType:");
        e eVar = this.f4377a;
        sb2.append(eVar);
        LogRE.d("TextureProgram", sb2.toString());
        int iOrdinal = eVar.ordinal();
        if (iOrdinal == 0) {
            this.b = 3553;
            this.f4378c = ShaderManager.a(1);
        } else if (iOrdinal != 1) {
            LogRE.e("TextureProgram", "Texture type Unsupported");
        } else {
            this.b = 36197;
            this.f4378c = ShaderManager.a(2);
        }
        int i10 = this.f4378c;
        if (i10 == 0) {
            throw new IllegalArgumentException(j.h(a.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(i10);
        this.d = GLES20.glGetUniformLocation(this.f4378c, "uMVPMatrix");
        this.e = GLES20.glGetUniformLocation(this.f4378c, "uSTMatrix");
        this.f4379f = GLES20.glGetUniformLocation(this.f4378c, "sTexture");
        this.f4382i = GLES20.glGetUniformLocation(this.f4378c, "uAlpha");
        this.f4383j = GLES20.glGetUniformLocation(this.f4378c, "uMixAlpha");
        this.f4380g = GLES20.glGetAttribLocation(this.f4378c, "aPosition");
        this.f4381h = GLES20.glGetAttribLocation(this.f4378c, "aTexCoord");
        this.f4387n = GLES20.glGetUniformLocation(this.f4378c, "uBT2020ToLinear");
        this.f4388o = GLES20.glGetUniformLocation(this.f4378c, "uSrgbToDisplayP3");
        if (!GLES20.glIsProgram(this.f4378c)) {
            LogRE.e("TextureProgram", "Invalid shader program. shaderProgram:" + this.f4378c);
        }
        LogRE.d("TextureProgram", "initShader end, mProgram:" + this.f4378c);
    }

    public final void d() {
        MIGL.glDeleteProgram(this.f4378c, "TextureProgram");
        this.f4378c = 0;
    }
}
