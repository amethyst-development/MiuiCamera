package a2;

import com.android.camera.fragment.dual.FragmentZoomPanel;
import miuix.animation.listener.TransitionListener;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentZoomPanel f10678a;

    public m(FragmentZoomPanel fragmentZoomPanel) {
        this.f10678a = fragmentZoomPanel;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onBegin(Object obj) {
        super.onBegin(obj);
        this.f10678a.b.setIsZoomPanelExpanding(true);
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onCancel(Object obj) {
        super.onCancel(obj);
        this.f10678a.b.setIsZoomPanelExpanding(false);
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onComplete(Object obj) {
        super.onComplete(obj);
        this.f10678a.b.setIsZoomPanelExpanding(false);
    }
}
