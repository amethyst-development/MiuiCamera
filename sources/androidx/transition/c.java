package androidx.transition;

import androidx.transition.Transition;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Transition.TransitionNotification {
    @Override // androidx.transition.Transition.TransitionNotification
    public final void notifyListener(Transition.TransitionListener transitionListener, Transition transition, boolean z4) {
        transitionListener.onTransitionStart(transition, z4);
    }
}
