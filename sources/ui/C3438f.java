package ui;

import miuix.animation.listener.TransitionListener;

/* JADX INFO: renamed from: ui.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3438f extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3436d f28880a;

    public C3438f(C3436d c3436d) {
        this.f28880a = c3436d;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onComplete(Object obj) {
        super.onComplete(obj);
        this.f28880a.f28854c.end();
    }
}
