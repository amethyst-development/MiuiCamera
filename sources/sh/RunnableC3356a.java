package sh;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.appcompat.app.floatingactivity.multiapp.MultiAppFloatingActivitySwitcher;
import qh.c;

/* JADX INFO: renamed from: sh.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC3356a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f28375a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: sh.a$a, reason: collision with other inner class name */
    public class C0403a extends TransitionListener {
        public C0403a() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            RunnableC3356a runnableC3356a = RunnableC3356a.this;
            ((ViewGroup) runnableC3356a.b.getParent()).getOverlay().remove(runnableC3356a.f28375a);
            MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.f24664k;
            if (multiAppFloatingActivitySwitcher != null) {
                multiAppFloatingActivitySwitcher.f24670h = new WeakReference<>(null);
            }
        }
    }

    public RunnableC3356a(View view, View view2) {
        this.f28375a = view;
        this.b = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View childAt = ((ViewGroup) this.f28375a).getChildAt(0);
        AnimConfig animConfigC = c.c(0);
        animConfigC.addListeners(new C0403a());
        c.a(childAt, animConfigC);
    }
}
