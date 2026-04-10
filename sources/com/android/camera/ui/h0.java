package com.android.camera.ui;

import A.C0542c0;
import android.animation.ArgbEvaluator;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public final class h0 extends Ui.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f16918a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16919c;
    public final /* synthetic */ SlideSwitchButton d;

    public h0(SlideSwitchButton slideSwitchButton, float f10, int i10, int i11) {
        this.d = slideSwitchButton;
        this.f16918a = f10;
        this.b = i10;
        this.f16919c = i11;
    }

    @Override // Ui.g, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        float f11 = this.b;
        float f12 = this.f16918a;
        float fD = C0542c0.d(f11, f12, interpolation, f12);
        SlideSwitchButton slideSwitchButton = this.d;
        slideSwitchButton.f16612l = fD;
        Paint paint = slideSwitchButton.b;
        ArgbEvaluator argbEvaluator = slideSwitchButton.f16619s;
        Integer numValueOf = Integer.valueOf(slideSwitchButton.c(slideSwitchButton.f16611k));
        int i10 = this.f16919c;
        paint.setColor(((Integer) argbEvaluator.evaluate(interpolation, numValueOf, Integer.valueOf(slideSwitchButton.c(i10)))).intValue());
        slideSwitchButton.f(i10, ((Integer) slideSwitchButton.f16619s.evaluate(interpolation, Integer.valueOf(slideSwitchButton.f16606f), Integer.valueOf(slideSwitchButton.f16605c))).intValue());
        int i11 = slideSwitchButton.f16611k;
        if (i11 != -1) {
            slideSwitchButton.f(i11, ((Integer) slideSwitchButton.f16619s.evaluate(interpolation, Integer.valueOf(slideSwitchButton.f16605c), Integer.valueOf(slideSwitchButton.f16606f))).intValue());
            slideSwitchButton.d(slideSwitchButton.f16611k, false);
        }
        slideSwitchButton.invalidate();
        return interpolation;
    }
}
