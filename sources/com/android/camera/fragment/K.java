package com.android.camera.fragment;

import A3.C0680f;
import V3.O0;
import V3.x1;
import android.view.View;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class K extends ViewPropertyAnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f13488a;
    public final /* synthetic */ FragmentTimerCapture b;

    public K(FragmentTimerCapture fragmentTimerCapture, boolean z4) {
        this.b = fragmentTimerCapture;
        this.f13488a = z4;
    }

    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
    public final void onAnimationEnd(View view) {
        super.onAnimationEnd(view);
        FragmentTimerCapture fragmentTimerCapture = this.b;
        fragmentTimerCapture.f13441a.setText("");
        view.setAlpha(1.0f);
        if (this.f13488a) {
            O0.impl().ifPresent(new C0680f(27));
            a4.d.impl().ifPresent(new A.G(27));
            x1.impl().ifPresent(new A.r(22));
        }
        fragmentTimerCapture.b.setVisibility(8);
        fragmentTimerCapture.f13442c.setBackgroundColor(0);
        Z.a.i().f21957x = false;
        fragmentTimerCapture.f13455r = false;
    }
}
