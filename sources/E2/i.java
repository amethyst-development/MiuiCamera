package E2;

import android.widget.ScrollView;
import miuix.animation.listener.TransitionListener;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScrollView f2114a;

    public i(ScrollView scrollView) {
        this.f2114a = scrollView;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onComplete(Object obj) {
        super.onComplete(obj);
        this.f2114a.setVisibility(4);
    }
}
