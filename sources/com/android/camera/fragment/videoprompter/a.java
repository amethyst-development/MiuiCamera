package com.android.camera.fragment.videoprompter;

import android.view.View;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public class a extends ViewPropertyAnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArbitraryRectLayout f15062a;

    public a(ArbitraryRectLayout arbitraryRectLayout) {
        this.f15062a = arbitraryRectLayout;
    }

    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
    public final void onAnimationCancel(View view) {
        onAnimationEnd(view);
    }

    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
    public final void onAnimationEnd(View view) {
        super.onAnimationEnd(view);
        ArbitraryRectLayout arbitraryRectLayout = this.f15062a;
        arbitraryRectLayout.setVisibility(8);
        arbitraryRectLayout.f14973r = false;
        arbitraryRectLayout.f14974s = false;
    }

    @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
    public final void onAnimationStart(View view) {
        super.onAnimationStart(view);
        ArbitraryRectLayout arbitraryRectLayout = this.f15062a;
        arbitraryRectLayout.f14973r = true;
        arbitraryRectLayout.f14974s = true;
    }
}
