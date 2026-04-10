package com.android.camera.fragment;

import miuix.animation.listener.TransitionListener;

/* JADX INFO: loaded from: classes2.dex */
public final class F extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentPanelBackground f13300a;

    public F(FragmentPanelBackground fragmentPanelBackground) {
        this.f13300a = fragmentPanelBackground;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onBegin(Object obj) {
        super.onBegin(obj);
        this.f13300a.e = true;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onCancel(Object obj) {
        super.onCancel(obj);
        this.f13300a.e = false;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onComplete(Object obj) {
        super.onComplete(obj);
        FragmentPanelBackground fragmentPanelBackground = this.f13300a;
        fragmentPanelBackground.f13404a.setVisibility(8);
        fragmentPanelBackground.e = false;
    }
}
