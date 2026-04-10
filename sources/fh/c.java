package fh;

import android.view.ViewTreeObserver;
import micamx.compat.ui.widget.recyclerview.layoutmanager.HoverStaggeredGridLayoutManager;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f22175a;
    public final /* synthetic */ HoverStaggeredGridLayoutManager b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public c(HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager, ViewTreeObserver viewTreeObserver) {
        this.b = hoverStaggeredGridLayoutManager;
        this.f22175a = viewTreeObserver;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f22175a.removeOnGlobalLayoutListener(this);
        HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = this.b;
        int i10 = hoverStaggeredGridLayoutManager.f24262f;
        if (i10 != -1) {
            hoverStaggeredGridLayoutManager.scrollToPositionWithOffset(i10, hoverStaggeredGridLayoutManager.f24263g);
            hoverStaggeredGridLayoutManager.f24262f = -1;
            hoverStaggeredGridLayoutManager.f24263g = Integer.MIN_VALUE;
        }
    }
}
