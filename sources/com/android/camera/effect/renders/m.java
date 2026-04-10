package com.android.camera.effect.renders;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.opengl.GLES20;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.xiaomi.camera.basic.Global;
import f6.InterfaceC2342g;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends AbstractC1475d {
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public P0.c f13019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f13020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f13021i;

    public m(InterfaceC2342g interfaceC2342g) {
        super(interfaceC2342g);
        Resources resources = Global.getApplication().getResources();
        this.f13020h = resources.getDimensionPixelSize(R.dimen.bqz);
        this.f13021i = resources.getDimensionPixelSize(R.dimen.bqv);
    }

    public final Matrix b() {
        Matrix matrix = new Matrix();
        matrix.reset();
        matrix.setRotate(this.mOrientation - this.mJpegOrientation);
        matrix.preTranslate(-0.5f, -0.5f);
        matrix.postTranslate(0.5f, 0.5f);
        return matrix;
    }

    public final void c(RectF rectF) {
        if (rectF != null) {
            float[] fArr = this.mPreviewEffectRect;
            fArr[0] = rectF.left;
            fArr[1] = rectF.top;
            fArr[2] = rectF.right;
            fArr[3] = rectF.bottom;
            return;
        }
        float[] fArr2 = this.mPreviewEffectRect;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 1.0f;
        fArr2[3] = 1.0f;
    }

    @Override // com.android.camera.effect.renders.AbstractC1475d, com.android.camera.effect.renders.k, com.android.camera.effect.renders.r
    public void initShader() {
        super.initShader();
        this.d = GLES20.glGetUniformLocation(this.mProgram, "uEffectRect");
        this.e = GLES20.glGetUniformLocation(this.mProgram, "uInvertRect");
        this.f13018f = GLES20.glGetUniformLocation(this.mProgram, "uEffectArray");
    }

    @Override // com.android.camera.effect.renders.AbstractC1475d, com.android.camera.effect.renders.k
    public void initShaderValue(boolean z4) {
        float[] fArr;
        float[] fArr2;
        RectF rectF;
        super.initShaderValue(z4);
        int i10 = this.d;
        if (z4) {
            if (!this.mMirror) {
                float[] fArr3 = this.mPreviewEffectRect;
                rectF = new RectF(fArr3[0], fArr3[1], fArr3[2], fArr3[3]);
            } else if (this.mOrientation % 180 == 0) {
                float[] fArr4 = this.mPreviewEffectRect;
                rectF = new RectF(1.0f - fArr4[0], fArr4[1], 1.0f - fArr4[2], fArr4[3]);
            } else {
                float[] fArr5 = this.mPreviewEffectRect;
                rectF = new RectF(fArr5[0], 1.0f - fArr5[1], fArr5[2], 1.0f - fArr5[3]);
            }
            b().mapRect(rectF);
            fArr = this.mSnapshotEffectRect;
            fArr[0] = rectF.left;
            fArr[1] = rectF.top;
            fArr[2] = rectF.right;
            fArr[3] = rectF.bottom;
        } else {
            EffectController effectControllerQ = EffectController.q();
            effectControllerQ.getClass();
            RectF rectF2 = new RectF(effectControllerQ.f12956y.f6462a);
            if (this.mPreviewWidth <= this.f13020h || this.mPreviewHeight <= this.f13021i) {
                c(null);
            } else {
                c(rectF2);
            }
            fArr = this.mPreviewEffectRect;
        }
        GLES20.glUniform4fv(i10, 1, fArr, 0);
        GLES20.glUniform1i(this.e, z4 ? this.f13019g.d : EffectController.q().f12956y.d);
        int i11 = this.f13018f;
        if (z4) {
            Matrix matrixB = b();
            P0.c cVar = this.f13019g;
            PointF pointF = cVar.b;
            float f10 = pointF.x;
            float f11 = pointF.y;
            PointF pointF2 = cVar.f6463c;
            fArr2 = new float[]{f10, f11, pointF2.x, pointF2.y, cVar.e};
            matrixB.mapPoints(fArr2, 0, fArr2, 0, 2);
        } else {
            P0.c cVar2 = EffectController.q().f12956y;
            PointF pointF3 = cVar2.b;
            float f12 = pointF3.x;
            float f13 = pointF3.y;
            PointF pointF4 = cVar2.f6463c;
            fArr2 = new float[]{f12, f13, pointF4.x, pointF4.y, cVar2.e};
        }
        GLES20.glUniform1fv(i11, 5, fArr2, 0);
    }

    @Override // com.android.camera.effect.renders.n
    public final void setEffectRangeAttribute(P0.c cVar) {
        this.f13019g = cVar;
        c(cVar.f6462a);
    }
}
