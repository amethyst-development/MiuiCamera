package com.android.camera.effect.renders;

import W0.C1110b;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import f6.AbstractC2337b;
import f6.C2336a;
import f6.InterfaceC2342g;
import java.nio.FloatBuffer;
import p9.C3148b;

/* JADX INFO: loaded from: classes.dex */
public final class w extends r {
    public static final float[] d = {0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f13035a;
    public final float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1110b f13036c;

    public w(InterfaceC2342g interfaceC2342g, int i10, C1110b c1110b, Application application) {
        super(interfaceC2342g, i10);
        this.f13035a = new Rect();
        this.b = new float[16];
        this.f13036c = c1110b;
        if (c1110b == null || c1110b.f9757h) {
            return;
        }
        c1110b.a(application);
        Log.i("WrapperRender", "initFilter id: " + this.mId + " hash: " + hashCode(), new Object[0]);
    }

    public final void checkRenderRect(Rect rect) {
        float[] fArr;
        Rect rect2 = this.f13035a;
        if (rect2.equals(rect)) {
            return;
        }
        rect2.set(rect);
        ((C2336a) this.mGLCanvas).f21996c.d();
        ((C2336a) this.mGLCanvas).f21996c.g(rect.left, rect.top);
        ((C2336a) this.mGLCanvas).f21996c.f(rect.width(), rect.height());
        float[] fArrA = ((C2336a) this.mGLCanvas).f21996c.a();
        float[] fArr2 = d;
        Matrix.multiplyMM(this.b, 0, fArrA, 0, fArr2, 0);
        int i10 = 0;
        while (true) {
            fArr = this.b;
            if (i10 >= 4) {
                break;
            }
            for (int i11 = 0; i11 < 2; i11++) {
                this.mVertexBuffer.put(fArr[(i10 * 4) + i11]);
            }
            i10++;
        }
        this.mVertexBuffer.position(0);
        Matrix.multiplyMM(this.b, 0, ((C2336a) this.mGLCanvas).f21996c.e, 0, fArr2, 0);
        for (int i12 = 0; i12 < 4; i12++) {
            for (int i13 = 0; i13 < 2; i13++) {
                this.mTexCoorBuffer.put(fArr[(i12 * 4) + i13]);
            }
        }
        this.mTexCoorBuffer.position(0);
        ((C2336a) this.mGLCanvas).f21996c.c();
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public final void destroy() {
        super.destroy();
        C1110b c1110b = this.f13036c;
        if (c1110b != null && c1110b.f9757h) {
            c1110b.f9757h = false;
            MIGL.glDeleteProgram(c1110b.d, "GPUImageFilter");
            c1110b.d = 0;
            MIGL.glDeleteTexture(c1110b.f9479p, "ColorLookupFilter");
            c1110b.f9479p = -1;
        }
        Log.i("WrapperRender", "releaseFilter hash: " + hashCode(), new Object[0]);
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public final boolean draw(Q0.b bVar) {
        FloatBuffer floatBuffer;
        if (!isAttriSupported(bVar.f7951a)) {
            Log.w("WrapperRender", "unsupported target " + bVar.f7951a, new Object[0]);
            return false;
        }
        C1110b c1110b = this.f13036c;
        if (c1110b == null) {
            Log.e("WrapperRender", "null filter!", new Object[0]);
            return false;
        }
        int i10 = bVar.f7951a;
        if (i10 == 5) {
            Q0.c cVar = (Q0.c) bVar;
            AbstractC2337b abstractC2337b = cVar.f7952c;
            Rect rect = cVar.b;
            Context context = C3148b.f27472a;
            int i11 = this.mProgram;
            if (i11 != 0) {
                GLES20.glUseProgram(i11);
            }
            if (!abstractC2337b.f(this.mGLCanvas) || !bindTexture(abstractC2337b, 33984)) {
                return true;
            }
            setBlendEnabled(false);
            updateViewport();
            checkRenderRect(rect);
            if (this.mVertexBuffer == null || this.mTexCoorBuffer == null) {
                return true;
            }
            c1110b.b(abstractC2337b.b(), this.mVertexBuffer, this.mTexCoorBuffer, context);
            return true;
        }
        if (i10 != 6) {
            return true;
        }
        Q0.g gVar = (Q0.g) bVar;
        int i12 = gVar.f7961c;
        Rect rect2 = gVar.b;
        Context context2 = C3148b.f27472a;
        int i13 = this.mProgram;
        if (i13 != 0) {
            GLES20.glUseProgram(i13);
        }
        bindTexture(i12, 33984);
        setBlendEnabled(false);
        updateViewport();
        checkRenderRect(rect2);
        FloatBuffer floatBuffer2 = this.mVertexBuffer;
        if (floatBuffer2 == null || (floatBuffer = this.mTexCoorBuffer) == null) {
            return true;
        }
        c1110b.b(i12, floatBuffer2, floatBuffer, context2);
        return true;
    }

    @Override // com.android.camera.effect.renders.r
    public final String getFragShaderString() {
        return null;
    }

    @Override // com.android.camera.effect.renders.r
    public final void initShader() {
    }

    @Override // com.android.camera.effect.renders.r
    public final void initSupportAttriList() {
        this.mAttriSupportedList.add(5);
        this.mAttriSupportedList.add(6);
    }

    @Override // com.android.camera.effect.renders.r
    public final void initVertexData() {
        this.mVertexBuffer = r.allocateByteBuffer(64).asFloatBuffer();
        this.mTexCoorBuffer = r.allocateByteBuffer(64).asFloatBuffer();
    }

    @Override // com.android.camera.effect.renders.n
    public final void setViewportSize(int i10, int i11) {
        super.setViewportSize(i10, i11);
        this.f13035a.setEmpty();
    }
}
