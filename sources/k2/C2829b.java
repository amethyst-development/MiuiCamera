package k2;

import java.util.Collection;
import k2.C2830c;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;

/* JADX INFO: renamed from: k2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2829b extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2830c.a f23126a;

    public C2829b(C2830c.a aVar) {
        this.f23126a = aVar;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
        UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, "bgScale");
        if (updateInfoFindByName == null) {
            return;
        }
        float floatValue = updateInfoFindByName.getFloatValue();
        C2830c.a aVar = this.f23126a;
        aVar.f23147t = floatValue;
        aVar.invalidate();
    }
}
