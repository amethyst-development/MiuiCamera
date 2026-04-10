package com.android.camera.ui;

import com.android.camera.fragment.mode.more.ModeAdapter;
import java.util.Collection;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16926a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k0(Object obj, int i10) {
        this.f16926a = i10;
        this.b = obj;
    }

    @Override // miuix.animation.listener.TransitionListener
    public void onComplete(Object obj) {
        switch (this.f16926a) {
            case 1:
                super.onComplete(obj);
                ((ModeAdapter) this.b).getClass();
                break;
            default:
                super.onComplete(obj);
                break;
        }
    }

    @Override // miuix.animation.listener.TransitionListener
    public void onUpdate(Object obj, Collection collection) {
        switch (this.f16926a) {
            case 0:
                m0 m0Var = (m0) this.b;
                UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, m0Var.f16954a);
                if (updateInfoFindByName != null) {
                    m0Var.f16967q = updateInfoFindByName.getFloatValue();
                    m0Var.invalidate();
                }
                break;
            default:
                super.onUpdate(obj, collection);
                break;
        }
    }
}
