package Nc;

import java.util.Collection;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f5752a;

    public b(c cVar) {
        this.f5752a = cVar;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onCancel(Object obj) {
        this.f5752a.f5754c = false;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onComplete(Object obj) {
        this.f5752a.f5754c = false;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
        int intValue = UpdateInfo.findByName(collection, "TARGET_Y_TAG").getIntValue();
        c cVar = this.f5752a;
        cVar.f5758i = intValue;
        cVar.f5769t.setTranslationY(cVar.f5758i);
    }
}
