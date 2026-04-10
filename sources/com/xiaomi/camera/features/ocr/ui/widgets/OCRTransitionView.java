package com.xiaomi.camera.features.ocr.ui.widgets;

import A.C0535a3;
import A.C0589l2;
import A.S;
import Ui.j;
import Xb.C1113c;
import Xb.C1115e;
import android.animation.ArgbEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.android.camera.data.data.v;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent;
import com.xiaomi.camera.features.ocr.ui.widgets.OCRTransitionView;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import java.util.Arrays;
import lf.l;
import pa.C3150a;
import pa.C3151b;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
public class OCRTransitionView extends View {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f18429k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18430a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f18431c;
    public final Matrix d;
    public final Path e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArgbEvaluator f18432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Size f18433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f18434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f18435i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f18436j;

    public interface a {
        void i1(RectF rectF);
    }

    public OCRTransitionView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18430a = getResources().getColor(C3150a.ocr_transition_background_color, null);
        this.b = getResources().getDimension(C3151b.ocr_region_round_radius);
        this.f18431c = new Paint(1);
        this.d = new Matrix();
        this.e = new Path();
        this.f18432f = new ArgbEvaluator();
    }

    private float getScreenScaleRatio() {
        Size size = this.f18433g;
        if (size == null) {
            return 1.0f;
        }
        int width = size.getWidth();
        int height = this.f18433g.getHeight();
        if (width <= 0 || height <= 0) {
            return 1.0f;
        }
        Rect rectF = v.f();
        if (rectF.isEmpty()) {
            return 1.0f;
        }
        int iWidth = rectF.width();
        int iHeight = rectF.height();
        return Math.max(Math.min(iWidth, iHeight) / Math.min(width, height), Math.max(iWidth, iHeight) / Math.max(width, height));
    }

    public final float a(Rect rect) {
        return Math.min(Math.min(rect.width() / this.f18434h.getWidth(), rect.height() / this.f18434h.getHeight()), C3290b.U() ? 2.0f : Float.MAX_VALUE);
    }

    @UiThread
    public final void b(OCRData.RegionData regionData, Rect rect, j jVar, FragmentOCRContent fragmentOCRContent) {
        float[] fArr;
        float f10;
        ValueAnimator valueAnimator = this.f18435i;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            this.f18435i.cancel();
        }
        this.f18436j = C3294f.f((Activity) getContext());
        final float screenScaleRatio = getScreenScaleRatio();
        Log.d("OCRTransitionView", "startTransition: mDisplayRotation=" + this.f18436j + ", screenScaleRatio=" + screenScaleRatio, new Object[0]);
        float[] fArr2 = regionData.regionLoc.box;
        Rect rectF = v.f();
        float[] fArrL = C1113c.l(fArr2, new l() { // from class: va.d
            @Override // lf.l
            public final Object invoke(Object obj) {
                int i10 = OCRTransitionView.f18429k;
                return Float.valueOf(((Float) obj).floatValue() * screenScaleRatio);
            }
        });
        Log.d("OCRTransitionView", "getStartPoints: points=" + Arrays.toString(fArr2) + ", scaledPoints=" + Arrays.toString(fArrL) + ", displayRect=" + rectF, new Object[0]);
        int i10 = this.f18436j;
        if (i10 == 90) {
            int i11 = rectF.left;
            int i12 = rectF.top;
            float[] fArr3 = new float[fArrL.length];
            for (int i13 = 0; i13 < fArrL.length; i13++) {
                if (i13 % 2 == 0) {
                    fArr3[i13] = fArrL[i13 + 1] + i11;
                } else {
                    fArr3[i13] = (rectF.height() - fArrL[i13 - 1]) + i12;
                }
            }
            fArr = new float[]{fArr3[2], fArr3[3], fArr3[4], fArr3[5], fArr3[6], fArr3[7], fArr3[0], fArr3[1]};
        } else if (i10 == 180) {
            int i14 = rectF.left;
            int i15 = rectF.top;
            float[] fArr4 = new float[fArrL.length];
            for (int i16 = 0; i16 < fArrL.length; i16++) {
                if (i16 % 2 == 0) {
                    fArr4[i16] = (rectF.width() - fArrL[i16]) + i14;
                } else {
                    fArr4[i16] = (rectF.height() - fArrL[i16]) + i15;
                }
            }
            fArr = new float[]{fArr4[4], fArr4[5], fArr4[6], fArr4[7], fArr4[0], fArr4[1], fArr4[2], fArr4[3]};
        } else if (i10 != 270) {
            int i17 = rectF.left;
            int i18 = rectF.top;
            fArr = new float[fArrL.length];
            for (int i19 = 0; i19 < fArrL.length; i19++) {
                if (i19 % 2 == 0) {
                    fArr[i19] = fArrL[i19] + i17;
                } else {
                    fArr[i19] = fArrL[i19] + i18;
                }
            }
        } else {
            int i20 = rectF.left;
            int i21 = rectF.top;
            float[] fArr5 = new float[fArrL.length];
            for (int i22 = 0; i22 < fArrL.length; i22++) {
                if (i22 % 2 == 0) {
                    fArr5[i22] = (rectF.width() - fArrL[i22 + 1]) + i20;
                } else {
                    fArr5[i22] = fArrL[i22 - 1] + i21;
                }
            }
            fArr = new float[]{fArr5[6], fArr5[7], fArr5[0], fArr5[1], fArr5[2], fArr5[3], fArr5[4], fArr5[5]};
        }
        Log.d("OCRTransitionView", "startTransition: regionPoints=" + Arrays.toString(fArr2) + ", startPoints=" + Arrays.toString(fArr) + ", bound=" + rect, new Object[0]);
        PointF[] pointFArrE = C0535a3.E(fArr);
        final PointF pointFS = C0535a3.s(pointFArrE[0], pointFArrE[2]);
        PointF pointFR = C0535a3.r((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
        Log.d("OCRTransitionView", "startTransition: startPos=" + pointFS + ", endPos=" + pointFR, new Object[0]);
        PointF pointFS2 = C0535a3.s(pointFArrE[1], pointFArrE[2]);
        float f11 = -((float) Math.toDegrees(Math.atan2((double) (pointFS2.y - pointFS.y), (double) (pointFS2.x - pointFS.x))));
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.T() && !C3290b.S()) {
            int i23 = this.f18436j;
            if (i23 == 90) {
                f10 = 90.0f;
            } else if (i23 == 180) {
                f11 += 180.0f;
            } else if (i23 != 270) {
                f11 += 0.0f;
            } else {
                f10 = -90.0f;
            }
            f11 += f10;
        }
        float fSignum = f11 % 360.0f;
        if (Math.abs(fSignum) > 180.0f) {
            fSignum -= Math.signum(fSignum) * 360.0f;
        }
        final float f12 = fSignum;
        Log.d("OCRTransitionView", S.e(f12, "startTransition: degreeToUpright="), new Object[0]);
        Bitmap bitmapI = C1115e.i(regionData.regionImg, 0, screenScaleRatio, false);
        this.f18434h = bitmapI;
        final int width = bitmapI.getWidth();
        final int height = this.f18434h.getHeight();
        float fMin = Math.min(this.b, Math.min(width, height) * 0.15f);
        float fA = a(rect);
        StringBuilder sbB = C0589l2.b(width, height, "startTransition: bmpWidth=", ", bmpHeight=", ", scaleBmpRatio=");
        sbB.append(fA);
        sbB.append(", bmpRadius=");
        sbB.append(fMin);
        Log.d("OCRTransitionView", sbB.toString(), new Object[0]);
        Path path = this.e;
        path.reset();
        path.addRoundRect(0.0f, 0.0f, width, height, fMin, fMin, Path.Direction.CW);
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofObject(TtmlNode.ATTR_TTS_BACKGROUND_COLOR, this.f18432f, 0, Integer.valueOf(this.f18430a)), PropertyValuesHolder.ofFloat("translationX", 0.0f, pointFR.x - pointFS.x), PropertyValuesHolder.ofFloat("translationY", 0.0f, pointFR.y - pointFS.y), PropertyValuesHolder.ofFloat("rotate", 0.0f, f12), PropertyValuesHolder.ofFloat("scale", 1.0f, fA));
        this.f18435i = valueAnimatorOfPropertyValuesHolder;
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: va.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i24 = OCRTransitionView.f18429k;
                OCRTransitionView oCRTransitionView = this.f29248a;
                oCRTransitionView.getClass();
                int iIntValue = ((Integer) valueAnimator2.getAnimatedValue(TtmlNode.ATTR_TTS_BACKGROUND_COLOR)).intValue();
                float fFloatValue = ((Float) valueAnimator2.getAnimatedValue("translationX")).floatValue();
                float fFloatValue2 = ((Float) valueAnimator2.getAnimatedValue("translationY")).floatValue();
                float fFloatValue3 = ((Float) valueAnimator2.getAnimatedValue("rotate")).floatValue();
                float fFloatValue4 = ((Float) valueAnimator2.getAnimatedValue("scale")).floatValue();
                oCRTransitionView.setBackgroundColor(iIntValue);
                Matrix matrix = oCRTransitionView.d;
                matrix.reset();
                matrix.postTranslate((-width) / 2.0f, (-height) / 2.0f);
                matrix.postRotate(-f12);
                matrix.postRotate(fFloatValue3);
                matrix.postScale(fFloatValue4, fFloatValue4);
                PointF pointF = pointFS;
                matrix.postTranslate(pointF.x, pointF.y);
                matrix.postTranslate(fFloatValue, fFloatValue2);
                oCRTransitionView.invalidate();
            }
        });
        this.f18435i.addListener(new com.xiaomi.camera.features.ocr.ui.widgets.a(fragmentOCRContent, width, fA, height, regionData, pointFR, fMin));
        this.f18435i.setInterpolator(jVar);
        this.f18435i.setDuration(330L);
        this.f18435i.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f18435i;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            return;
        }
        this.f18435i.cancel();
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        if (this.f18434h != null) {
            canvas.save();
            canvas.concat(this.d);
            canvas.clipPath(this.e);
            canvas.drawBitmap(this.f18434h, 0.0f, 0.0f, this.f18431c);
            canvas.restore();
        }
    }

    public void setPreviewSize(Size size) {
        this.f18433g = size;
        Log.d("OCRTransitionView", "setPreviewSize: mPreviewSize=" + this.f18433g, new Object[0]);
    }
}
