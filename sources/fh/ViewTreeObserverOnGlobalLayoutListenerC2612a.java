package fh;

import android.view.ViewTreeObserver;
import micamx.compat.ui.widget.recyclerview.layoutmanager.HoverGridLayoutManager;

/* JADX INFO: renamed from: fh.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2612a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f22173a;
    public final /* synthetic */ HoverGridLayoutManager b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public ViewTreeObserverOnGlobalLayoutListenerC2612a(HoverGridLayoutManager hoverGridLayoutManager, ViewTreeObserver viewTreeObserver) {
        this.b = hoverGridLayoutManager;
        this.f22173a = viewTreeObserver;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f22173a.removeOnGlobalLayoutListener(this);
        HoverGridLayoutManager hoverGridLayoutManager = this.b;
        int i10 = hoverGridLayoutManager.f24245f;
        if (i10 != -1) {
            hoverGridLayoutManager.scrollToPositionWithOffset(i10, hoverGridLayoutManager.f24246g);
            hoverGridLayoutManager.f24245f = -1;
            hoverGridLayoutManager.f24246g = Integer.MIN_VALUE;
        }
    }
}
