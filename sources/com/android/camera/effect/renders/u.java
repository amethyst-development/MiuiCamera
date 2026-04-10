package com.android.camera.effect.renders;

import A.P;
import A3.H2;
import android.opengl.GLES20;
import com.faceunity.pta_helper.gles.Drawable2dFull;
import com.xiaomi.mediacodec.GlUtil;
import com.xiaomi.renderengine.log.LogRE;
import f6.C2336a;
import java.nio.Buffer;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class u extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13028a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13029c;
    public int d;
    public Drawable2dFull e;

    public static void a(String str) {
        int i10 = 0;
        for (int iGlGetError = GLES20.glGetError(); iGlGetError != 0; iGlGetError = GLES20.glGetError()) {
            StringBuilder sbI = H2.i(str, " glError 0x");
            sbI.append(Integer.toHexString(iGlGetError));
            LogRE.w("TransformRender", sbI.toString());
            i10 = iGlGetError;
        }
        if (i10 != 0 && !C3594c.d) {
            throw new IllegalStateException(P.c(i10, str, ": "));
        }
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public final boolean draw(Q0.b bVar) {
        if (!isAttriSupported(bVar.f7951a)) {
            return false;
        }
        if (bVar.f7951a == 14) {
            Q0.p pVar = (Q0.p) bVar;
            int i10 = pVar.f7968c;
            int i11 = pVar.b.left;
            float[] fArr = pVar.e;
            float[] fArr2 = pVar.d;
            GLES20.glUseProgram(this.mProgram);
            a("glUseProgram");
            setBlendEnabled(false);
            ((C2336a) this.mGLCanvas).f21996c.d();
            a("draw start");
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, i10);
            if (GLES20.glIsProgram(this.mProgram)) {
                this.f13028a = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
                a("getLoc: " + this.f13028a);
                GLES20.glUniformMatrix4fv(this.f13028a, 1, false, fArr, 0);
                a("matrix4v");
                GLES20.glUniformMatrix4fv(this.b, 1, false, fArr2, 0);
                a("glUniformMatrix4fv");
                GLES20.glEnableVertexAttribArray(this.f13029c);
                a("glEnableVertexAttribArray");
                GLES20.glVertexAttribPointer(this.f13029c, 2, 5126, false, 8, (Buffer) this.e.vertexArray());
                a("glVertexAttribPointer");
                GLES20.glEnableVertexAttribArray(this.d);
                a("glEnableVertexAttribArray");
                GLES20.glVertexAttribPointer(this.d, 2, 5126, false, 8, (Buffer) this.e.texCoordArray());
                a("glVertexAttribPointer");
                GLES20.glDrawArrays(5, 0, this.e.vertexCount());
                a("glDrawArrays");
                GLES20.glDisableVertexAttribArray(this.f13029c);
                GLES20.glDisableVertexAttribArray(this.d);
                GLES20.glBindTexture(3553, 0);
                GLES20.glUseProgram(0);
                ((C2336a) this.mGLCanvas).f21996c.c();
            } else {
                LogRE.e("TransformRender", "Invalid shader program. shaderProgram:" + this.mProgram);
            }
        }
        return true;
    }

    @Override // com.android.camera.effect.renders.r
    public final String getFragShaderString() {
        return "#version 310 es\nprecision mediump float;\nin vec2 vTextureCoord;\nout vec4 outColor;\nuniform sampler2D sTexture;\nvoid main() {\n    outColor = texture(sTexture, vTextureCoord);\n}\n";
    }

    @Override // com.android.camera.effect.renders.r
    public final String getVertexShaderString() {
        return "#version 310 es\nuniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nlayout (location = 0) in vec4 aPosition;\nlayout (location = 1) in vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
    }

    @Override // com.android.camera.effect.renders.r
    public final void initShader() {
        int iK = Bg.l.k("#version 310 es\nuniform mat4 uMVPMatrix;\nuniform mat4 uTexMatrix;\nlayout (location = 0) in vec4 aPosition;\nlayout (location = 1) in vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uMVPMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n", "#version 310 es\nprecision mediump float;\nin vec2 vTextureCoord;\nout vec4 outColor;\nuniform sampler2D sTexture;\nvoid main() {\n    outColor = texture(sTexture, vTextureCoord);\n}\n");
        this.mProgram = iK;
        if (iK == 0) {
            throw new IllegalArgumentException(K2.j.h(u.class, ": mProgram = 0"));
        }
        GLES20.glUseProgram(iK);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
        this.f13029c = iGlGetAttribLocation;
        GlUtil.checkLocation(iGlGetAttribLocation, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.mProgram, "aTextureCoord");
        this.d = iGlGetAttribLocation2;
        GlUtil.checkLocation(iGlGetAttribLocation2, "aTextureCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
        this.f13028a = iGlGetUniformLocation;
        GlUtil.checkLocation(iGlGetUniformLocation, "uMVPMatrix");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.mProgram, "uTexMatrix");
        this.b = iGlGetUniformLocation2;
        GlUtil.checkLocation(iGlGetUniformLocation2, "uTexMatrix");
    }

    @Override // com.android.camera.effect.renders.r
    public final void initSupportAttriList() {
        this.mAttriSupportedList.add(14);
    }

    @Override // com.android.camera.effect.renders.r
    public final void initVertexData() {
        this.e = new Drawable2dFull();
    }
}
