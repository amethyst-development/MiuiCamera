package com.android.camera2.compat.theme.custom.cv.filter;

import Q0.b;
import Q0.c;
import Q0.g;
import W0.C1110b;
import W0.z;
import android.content.Context;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.opengl.Matrix;
import com.android.camera.effect.renders.r;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import f6.AbstractC2337b;
import f6.C2336a;
import f6.InterfaceC2342g;
import java.nio.FloatBuffer;
import p9.C3148b;

/* JADX INFO: loaded from: classes2.dex */
public class CvStyleFilterRender extends r {
    private static final String TAG = "CvStyleFilterRender";
    private static final float[] VERTICES = {0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f};
    private float[] mConvertedVertex;
    protected z mFilter;
    private Rect mRenderRect;

    public CvStyleFilterRender(InterfaceC2342g interfaceC2342g, int i10, z zVar, Context context) {
        super(interfaceC2342g, i10);
        this.mRenderRect = new Rect();
        this.mConvertedVertex = new float[16];
        this.mFilter = zVar;
        initFilter(context);
    }

    private void checkRenderRect(Rect rect) {
        if (this.mRenderRect.equals(rect)) {
            return;
        }
        this.mRenderRect.set(rect);
        updateVertexData(rect);
    }

    private void updateVertexData(Rect rect) {
        ((C2336a) this.mGLCanvas).f21996c.d();
        ((C2336a) this.mGLCanvas).f21996c.g(rect.left, rect.top);
        ((C2336a) this.mGLCanvas).f21996c.f(rect.width(), rect.height());
        Matrix.multiplyMM(this.mConvertedVertex, 0, ((C2336a) this.mGLCanvas).f21996c.a(), 0, VERTICES, 0);
        for (int i10 = 0; i10 < 4; i10++) {
            for (int i11 = 0; i11 < 2; i11++) {
                this.mVertexBuffer.put(this.mConvertedVertex[(i10 * 4) + i11]);
            }
        }
        this.mVertexBuffer.position(0);
        Matrix.multiplyMM(this.mConvertedVertex, 0, ((C2336a) this.mGLCanvas).f21996c.e, 0, VERTICES, 0);
        for (int i12 = 0; i12 < 4; i12++) {
            for (int i13 = 0; i13 < 2; i13++) {
                this.mTexCoorBuffer.put(this.mConvertedVertex[(i12 * 4) + i13]);
            }
        }
        this.mTexCoorBuffer.position(0);
        ((C2336a) this.mGLCanvas).f21996c.c();
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public void destroy() {
        super.destroy();
        releaseFilter();
        Log.i(TAG, "releaseFilter hash: " + hashCode(), new Object[0]);
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public boolean draw(b bVar) {
        if (!isAttriSupported(bVar.f7951a)) {
            Log.w(TAG, "unsupported target " + bVar.f7951a, new Object[0]);
            return false;
        }
        if (this.mFilter == null) {
            Log.e(TAG, "null filter!", new Object[0]);
            return false;
        }
        int i10 = bVar.f7951a;
        if (i10 == 5) {
            c cVar = (c) bVar;
            drawTexture(cVar.f7952c, cVar.b, C3148b.f27472a);
            return true;
        }
        if (i10 == 6) {
            g gVar = (g) bVar;
            drawTexture(gVar.f7961c, gVar.b, C3148b.f27472a);
            return true;
        }
        Log.w(TAG, "attr unsupported, target:" + bVar.f7951a, new Object[0]);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void drawTexture(AbstractC2337b abstractC2337b, Rect rect, Context context) {
        int i10 = this.mProgram;
        if (i10 != 0) {
            GLES20.glUseProgram(i10);
        }
        if (abstractC2337b.f(this.mGLCanvas) && bindTexture(abstractC2337b, 33984)) {
            setBlendEnabled(false);
            updateViewport();
            checkRenderRect(rect);
            if (this.mVertexBuffer == null || this.mTexCoorBuffer == null) {
                return;
            }
            this.mFilter.b(abstractC2337b.b(), this.mVertexBuffer, this.mTexCoorBuffer, context);
        }
    }

    @Override // com.android.camera.effect.renders.r
    public String getFragShaderString() {
        return null;
    }

    public void initFilter(Context context) {
        z zVar = this.mFilter;
        if (zVar == null || zVar.f9757h) {
            return;
        }
        zVar.a(context);
        Log.i(TAG, "initFilter hash: " + hashCode(), new Object[0]);
    }

    @Override // com.android.camera.effect.renders.r
    public void initShader() {
    }

    @Override // com.android.camera.effect.renders.r
    public void initSupportAttriList() {
        this.mAttriSupportedList.add(5);
        this.mAttriSupportedList.add(6);
    }

    @Override // com.android.camera.effect.renders.r
    public void initVertexData() {
        int length = (VERTICES.length * 32) / 8;
        this.mVertexBuffer = r.allocateByteBuffer(length).asFloatBuffer();
        this.mTexCoorBuffer = r.allocateByteBuffer(length).asFloatBuffer();
    }

    public void releaseFilter() {
        z zVar = this.mFilter;
        if (zVar == null || !zVar.f9757h) {
            return;
        }
        zVar.f9757h = false;
        MIGL.glDeleteProgram(zVar.d, "GPUImageFilter");
        zVar.d = 0;
        C1110b c1110b = (C1110b) zVar;
        MIGL.glDeleteTexture(c1110b.f9479p, "ColorLookupFilter");
        c1110b.f9479p = -1;
    }

    @Override // com.android.camera.effect.renders.n
    public void setViewportSize(int i10, int i11) {
        super.setViewportSize(i10, i11);
        this.mRenderRect.setEmpty();
        z zVar = this.mFilter;
        if (zVar != null) {
            zVar.getClass();
        }
    }

    public void drawTexture(int i10, Rect rect, Context context) {
        FloatBuffer floatBuffer;
        int i11 = this.mProgram;
        if (i11 != 0) {
            GLES20.glUseProgram(i11);
        }
        bindTexture(i10, 33984);
        setBlendEnabled(false);
        updateViewport();
        checkRenderRect(rect);
        FloatBuffer floatBuffer2 = this.mVertexBuffer;
        if (floatBuffer2 == null || (floatBuffer = this.mTexCoorBuffer) == null) {
            return;
        }
        this.mFilter.b(i10, floatBuffer2, floatBuffer, context);
    }
}
