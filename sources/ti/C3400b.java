package ti;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import miuix.popupwidget.internal.widget.ArrowPopupView;

/* JADX INFO: renamed from: ti.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3400b extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrowPopupView f28591a;

    public C3400b(ArrowPopupView arrowPopupView) {
        this.f28591a = arrowPopupView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return;
        }
        Rect rect = new Rect(0, 0, view.getWidth(), view.getHeight());
        rect.bottom -= view.getPaddingBottom();
        rect.top = view.getPaddingTop() + rect.top;
        rect.right -= view.getPaddingRight();
        rect.left = view.getPaddingLeft() + rect.left;
        outline.setRoundRect(rect, this.f28591a.getContext().getResources().getDimensionPixelOffset(qi.c.miuix_appcompat_arrow_popup_view_round_corners));
    }
}
