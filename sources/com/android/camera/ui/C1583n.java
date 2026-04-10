package com.android.camera.ui;

import M.i;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.android.camera.ui.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1583n implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16972a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16973c;

    public /* synthetic */ C1583n(int i10, Object obj, Object obj2) {
        this.f16972a = i10;
        this.b = obj;
        this.f16973c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f16973c;
        Object obj2 = this.b;
        switch (this.f16972a) {
            case 0:
                boolean z4 = DragLayout.f16062r;
                i.c cVar = (i.c) obj2;
                if (cVar != null) {
                    cVar.a(((Float) ((ValueAnimator) obj).getAnimatedValue()).floatValue());
                }
                break;
            default:
                i5.v vVar = (i5.v) obj2;
                vVar.getClass();
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                vVar.f22684T = iIntValue;
                vVar.f22685U = (int) ((iIntValue / 127.0f) * 33.0f);
                ((Drawable) obj).invalidateSelf();
                break;
        }
    }
}
