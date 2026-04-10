package com.android.camera.effect.renders;

import A.S;
import Xb.C1113c;
import android.annotation.SuppressLint;
import android.opengl.GLES20;
import com.android.camera.log.Log;
import f6.AbstractC2337b;
import f6.C2336a;
import f6.InterfaceC2342g;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import p9.C3148b;

/* JADX INFO: loaded from: classes.dex */
public abstract class r extends n {
    protected static final float OPAQUE_ALPHA = 0.95f;
    protected ArrayList<Integer> mAttriSupportedList;
    protected int mAttributePositionH;
    protected int mAttributeTexCoorH;
    protected boolean mBlendEnabled;
    protected float[] mPreviewEffectRect;
    protected int mProgram;
    protected float[] mSnapshotEffectRect;
    protected FloatBuffer mTexCoorBuffer;
    protected int mUniformAlphaH;
    protected int mUniformBlendAlphaH;
    protected int mUniformMVPMatrixH;
    protected int mUniformPointSize;
    protected int mUniformSTMatrixH;
    protected int mUniformTextureH;
    protected FloatBuffer mVertexBuffer;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public r(InterfaceC2342g interfaceC2342g) {
        super(interfaceC2342g);
        this.mProgram = 0;
        this.mBlendEnabled = true;
        this.mAttriSupportedList = new ArrayList<>();
        this.mPreviewEffectRect = new float[]{0.0f, 0.0f, 1.0f, 1.0f};
        this.mSnapshotEffectRect = new float[]{0.0f, 0.0f, 1.0f, 1.0f};
        initShader();
        initVertexData();
        initSupportAttriList();
    }

    public static ByteBuffer allocateByteBuffer(int i10) {
        return ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
    }

    public static boolean isOpaque(int i10) {
        return (i10 >>> 24) == 255;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean bindTexture(AbstractC2337b abstractC2337b, int i10) {
        InterfaceC2342g interfaceC2342g = this.mGLCanvas;
        if (interfaceC2342g != null && !abstractC2337b.f(interfaceC2342g)) {
            return false;
        }
        GLES20.glActiveTexture(i10);
        GLES20.glBindTexture(abstractC2337b.c(), abstractC2337b.b());
        return true;
    }

    @Override // com.android.camera.effect.renders.n
    @SuppressLint({"ClassSimpleName"})
    public void destroy() {
        if (this.mProgram == 0 || this.mGLCanvas == null) {
            return;
        }
        Log.d(getClass().getSimpleName(), "delete program " + this.mProgram, new Object[0]);
        InterfaceC2342g interfaceC2342g = this.mGLCanvas;
        int i10 = this.mProgram;
        C2336a c2336a = (C2336a) interfaceC2342g;
        c2336a.getClass();
        StringBuilder sb2 = new StringBuilder("deleteProgram: ");
        sb2.append(i10);
        sb2.append("---");
        Log.d("BaseGLCanvas", S.g(3, sb2), new Object[0]);
        synchronized (c2336a.f21998g) {
            c2336a.f21998g.add(Integer.valueOf(i10));
        }
        this.mProgram = 0;
    }

    @Override // com.android.camera.effect.renders.n
    public abstract boolean draw(Q0.b bVar);

    public void finalize() throws Throwable {
        destroy();
        super.finalize();
    }

    public abstract String getFragShaderString();

    public String getVertexShaderString() {
        return C1113c.k(C3148b.f27472a, "shading_script/vertex_normal.txt");
    }

    public abstract void initShader();

    public abstract void initSupportAttriList();

    public abstract void initVertexData();

    public boolean isAttriSupported(int i10) {
        return this.mAttriSupportedList.contains(Integer.valueOf(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setBlendEnabled(boolean z4) {
        setBlendEnabled(z4, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setBlendEnabled(boolean z4, boolean z7) {
        if (!z4) {
            GLES20.glDisable(3042);
        } else {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(z7 ? 1 : 770, 771);
        }
    }

    public boolean bindTexture(int i10, int i11) {
        GLES20.glActiveTexture(i11);
        GLES20.glBindTexture(3553, i10);
        return true;
    }

    public r(InterfaceC2342g interfaceC2342g, int i10) {
        super(interfaceC2342g, i10);
        this.mProgram = 0;
        this.mBlendEnabled = true;
        this.mAttriSupportedList = new ArrayList<>();
        this.mPreviewEffectRect = new float[]{0.0f, 0.0f, 1.0f, 1.0f};
        this.mSnapshotEffectRect = new float[]{0.0f, 0.0f, 1.0f, 1.0f};
        initShader();
        initVertexData();
        initSupportAttriList();
    }
}
