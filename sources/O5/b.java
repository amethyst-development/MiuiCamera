package O5;

import java.util.Collection;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f5978a;

    public b(c cVar) {
        this.f5978a = cVar;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
        int intValue = UpdateInfo.findByName(collection, "TARGET_Y_TAG").getIntValue();
        c cVar = this.f5978a;
        cVar.d = intValue;
        cVar.f5986i.setTranslationY(cVar.d);
    }
}
