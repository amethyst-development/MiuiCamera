package com.android.camera.ui;

import android.view.ViewGroup;
import java.util.Collection;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f16928a;

    public l0(m0 m0Var) {
        this.f16928a = m0Var;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onCancel(Object obj) {
        super.onCancel(obj);
        this.f16928a.setEnabled(true);
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onComplete(Object obj) {
        super.onComplete(obj);
        this.f16928a.setEnabled(true);
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
        m0 m0Var = this.f16928a;
        UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, m0Var.f16955c);
        UpdateInfo updateInfoFindByName2 = UpdateInfo.findByName(collection, m0Var.b);
        if (updateInfoFindByName == null || updateInfoFindByName2 == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) m0Var.getLayoutParams();
        marginLayoutParams.setMarginStart(updateInfoFindByName2.getIntValue());
        marginLayoutParams.width = updateInfoFindByName.getIntValue();
        m0Var.setLayoutParams(marginLayoutParams);
    }
}
