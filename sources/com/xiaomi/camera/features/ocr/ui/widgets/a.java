package com.xiaomi.camera.features.ocr.ui.widgets;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PointF;
import android.graphics.RectF;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent;
import com.xiaomi.ocr.sdk_ocr.OCRData;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentOCRContent f18445a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f18446c;
    public final /* synthetic */ int d;
    public final /* synthetic */ OCRData.RegionData e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ PointF f18447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f18448g;

    public a(FragmentOCRContent fragmentOCRContent, int i10, float f10, int i11, OCRData.RegionData regionData, PointF pointF, float f11) {
        this.f18445a = fragmentOCRContent;
        this.b = i10;
        this.f18446c = f10;
        this.d = i11;
        this.e = regionData;
        this.f18447f = pointF;
        this.f18448g = f11;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    @JacocoForceIgnore
    public final void onAnimationCancel(Animator animator) {
        FragmentOCRContent fragmentOCRContent = this.f18445a;
        if (fragmentOCRContent != null) {
            fragmentOCRContent.Zb();
        }
        animator.removeAllListeners();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        FragmentOCRContent fragmentOCRContent = this.f18445a;
        if (fragmentOCRContent != null) {
            float f10 = this.b;
            float f11 = this.f18446c;
            PointF pointF = this.f18447f;
            float f12 = pointF.x;
            float f13 = (f10 * f11) / 2.0f;
            float f14 = pointF.y;
            float f15 = (this.d * f11) / 2.0f;
            fragmentOCRContent.Ac(this.e, new RectF(f12 - f13, f14 - f15, f12 + f13, f14 + f15), this.f18448g * f11);
        }
    }
}
