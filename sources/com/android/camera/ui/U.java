package com.android.camera.ui;

import android.animation.ValueAnimator;
import ui.C3440h;

/* JADX INFO: loaded from: classes2.dex */
public final class U implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16715a;
    public final /* synthetic */ Object b;

    public /* synthetic */ U(Object obj, int i10) {
        this.f16715a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16715a) {
            case 0:
                MotionDetectionView motionDetectionView = (MotionDetectionView) this.b;
                ValueAnimator valueAnimator = motionDetectionView.f16444e0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    motionDetectionView.f16444e0.cancel();
                    motionDetectionView.f16444e0 = null;
                    break;
                }
                break;
            default:
                C3440h c3440h = (C3440h) this.b;
                super/*android.widget.PopupWindow*/.dismiss();
                c3440h.f28892e0 = false;
                break;
        }
    }
}
