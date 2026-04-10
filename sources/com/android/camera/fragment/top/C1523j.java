package com.android.camera.fragment.top;

import android.animation.ValueAnimator;
import com.xiaomi.camera.features.ocr.ui.widgets.OCRContentView;

/* JADX INFO: renamed from: com.android.camera.fragment.top.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1523j implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14931a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1523j(Object obj, int i10) {
        this.f14931a = i10;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f14931a) {
            case 0:
                ((FragmentTopAlert) this.b).lambda$alertZoom$26(valueAnimator);
                break;
            case 1:
                i5.h hVar = (i5.h) this.b;
                hVar.d().f22354m = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hVar.invalidateSelf();
                break;
            default:
                OCRContentView oCRContentView = (OCRContentView) this.b;
                oCRContentView.e.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                oCRContentView.invalidate();
                break;
        }
    }
}
