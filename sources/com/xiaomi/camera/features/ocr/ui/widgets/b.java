package com.xiaomi.camera.features.ocr.ui.widgets;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PointF;
import android.graphics.RectF;
import com.xiaomi.camera.features.ocr.ui.widgets.OCRTransitionView;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OCRTransitionView.a f18449a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f18450c;
    public final /* synthetic */ int d;
    public final /* synthetic */ PointF e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f18451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ OCRTransitionView f18452g;

    public b(OCRTransitionView oCRTransitionView, OCRTransitionView.a aVar, int i10, float f10, int i11, PointF pointF, int i12) {
        this.f18452g = oCRTransitionView;
        this.f18449a = aVar;
        this.b = i10;
        this.f18450c = f10;
        this.d = i11;
        this.e = pointF;
        this.f18451f = i12;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        OCRTransitionView oCRTransitionView = this.f18452g;
        oCRTransitionView.f18431c.setAlpha(this.f18451f);
        oCRTransitionView.invalidate();
        animator.removeAllListeners();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        OCRTransitionView.a aVar = this.f18449a;
        if (aVar != null) {
            float f10 = this.b;
            float f11 = this.f18450c;
            float f12 = this.d * f11;
            PointF pointF = this.e;
            float f13 = pointF.x;
            float f14 = (f10 * f11) / 2.0f;
            float f15 = pointF.y;
            float f16 = f12 / 2.0f;
            aVar.i1(new RectF(f13 - f14, f15 - f16, f13 + f14, f15 + f16));
        }
    }
}
