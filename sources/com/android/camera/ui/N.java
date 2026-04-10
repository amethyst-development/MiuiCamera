package com.android.camera.ui;

import com.android.camera.ui.ModeSelectView;
import miuix.animation.Folme;
import miuix.animation.listener.TransitionListener;

/* JADX INFO: loaded from: classes2.dex */
public final class N extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ModeSelectView.ModeSelectViewHolder f16470a;

    public N(ModeSelectView.ModeSelectViewHolder modeSelectViewHolder) {
        this.f16470a = modeSelectViewHolder;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onComplete(Object obj) {
        super.onComplete(obj);
        Folme.clean(this.f16470a.f16432a);
    }
}
