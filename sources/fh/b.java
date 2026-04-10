package fh;

import android.view.ViewTreeObserver;
import micamx.compat.ui.widget.recyclerview.layoutmanager.HoverLinearLayoutManager;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f22174a;
    public final /* synthetic */ HoverLinearLayoutManager b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public b(HoverLinearLayoutManager hoverLinearLayoutManager, ViewTreeObserver viewTreeObserver) {
        this.b = hoverLinearLayoutManager;
        this.f22174a = viewTreeObserver;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f22174a.removeOnGlobalLayoutListener(this);
        HoverLinearLayoutManager hoverLinearLayoutManager = this.b;
        int i10 = hoverLinearLayoutManager.f24253f;
        if (i10 != -1) {
            hoverLinearLayoutManager.scrollToPositionWithOffset(i10, hoverLinearLayoutManager.f24254g);
            hoverLinearLayoutManager.f24253f = -1;
            hoverLinearLayoutManager.f24254g = Integer.MIN_VALUE;
        }
    }
}
