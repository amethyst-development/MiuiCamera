package i5;

import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.Collection;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f22690a;

    public x(y yVar) {
        this.f22690a = yVar;
    }

    @Override // miuix.animation.listener.TransitionListener
    @JacocoForceIgnore
    public final void onBegin(Object obj, Collection<UpdateInfo> collection) {
        super.onBegin(obj, collection);
        y yVar = this.f22690a;
        if (yVar.f22615k != 2) {
            yVar.f22698u.o(0);
            return;
        }
        n nVar = yVar.f22698u;
        nVar.f(yVar.f22608a);
        nVar.j(yVar.f22608a);
    }

    @Override // miuix.animation.listener.TransitionListener
    @JacocoForceIgnore
    public final void onComplete(Object obj) {
        super.onComplete(obj);
        y yVar = this.f22690a;
        if (yVar.f22615k == 2) {
            yVar.f22698u.o(0);
            n nVar = yVar.f22698u;
            nVar.f(yVar.f22608a);
            nVar.j(yVar.f22608a);
            yVar.invalidateSelf();
        }
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
        super.onUpdate(obj, collection);
        UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, "split_tag");
        if (updateInfoFindByName != null) {
            float floatValue = updateInfoFindByName.getFloatValue();
            y yVar = this.f22690a;
            yVar.f22697t.n(floatValue);
            yVar.f22699w.n(floatValue);
            yVar.invalidateSelf();
        }
    }
}
