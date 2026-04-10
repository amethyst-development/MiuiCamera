package com.android.camera.effect.renders;

import android.annotation.SuppressLint;
import android.opengl.GLES20;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: com.android.camera.effect.renders.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1475d extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12983a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f12984c;

    @SuppressLint({"ClassSimpleName"})
    public final void a(int i10, int i11) {
        if (i10 != 0) {
            this.b = 1.0f / i10;
        } else {
            Log.e(getClass().getSimpleName(), "setStep: illegal width: 0", new Object[0]);
            this.b = 9.259259E-4f;
        }
        if (i11 != 0) {
            this.f12984c = 1.0f / i11;
        } else {
            this.f12984c = 6.9444446E-4f;
            Log.e(getClass().getSimpleName(), "setStep: illegal height: 0", new Object[0]);
        }
    }

    @Override // com.android.camera.effect.renders.k, com.android.camera.effect.renders.r
    public void initShader() {
        super.initShader();
        this.f12983a = GLES20.glGetUniformLocation(this.mProgram, "uStep");
    }

    @Override // com.android.camera.effect.renders.k
    public void initShaderValue(boolean z4) {
        super.initShaderValue(z4);
        GLES20.glUniform2f(this.f12983a, this.b, this.f12984c);
    }

    @Override // com.android.camera.effect.renders.n
    public void setPreviewSize(int i10, int i11) {
        super.setPreviewSize(i10, i11);
        a(this.mPreviewWidth, this.mPreviewHeight);
    }
}
