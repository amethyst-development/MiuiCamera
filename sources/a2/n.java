package a2;

import com.android.camera.fragment.dual.FragmentZoomPanel;
import com.android.camera.ui.DragLayout;
import miuix.animation.listener.TransitionListener;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10679a = 0;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public n(DragLayout dragLayout) {
        this.b = dragLayout;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onComplete(Object obj) {
        switch (this.f10679a) {
            case 0:
                super.onComplete(obj);
                FragmentZoomPanel fragmentZoomPanel = (FragmentZoomPanel) this.b;
                if (fragmentZoomPanel.isAdded()) {
                    fragmentZoomPanel.ri();
                }
                break;
            default:
                super.onComplete(obj);
                DragLayout dragLayout = (DragLayout) this.b;
                dragLayout.f16077q = dragLayout.getDragChildren().getTranslationY();
                dragLayout.setState(4);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public n(FragmentZoomPanel fragmentZoomPanel, boolean z4) {
        this.b = fragmentZoomPanel;
    }
}
