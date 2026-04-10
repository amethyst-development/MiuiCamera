package Nc;

import java.util.Collection;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;

/* JADX INFO: renamed from: Nc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0966a extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f5751a;

    public C0966a(c cVar) {
        this.f5751a = cVar;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onCancel(Object obj) {
        this.f5751a.b = false;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onComplete(Object obj) {
        this.f5751a.b = false;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
        int intValue = UpdateInfo.findByName(collection, "TARGET_X_TAG").getIntValue();
        c cVar = this.f5751a;
        cVar.e = intValue;
        cVar.f5769t.setTranslationX(cVar.e);
    }
}
