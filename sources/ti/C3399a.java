package ti;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewOutlineProvider;
import miuix.popupwidget.internal.widget.ArrowPopupView;

/* JADX INFO: renamed from: ti.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3399a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrowPopupView f28590a;

    public C3399a(ArrowPopupView arrowPopupView) {
        this.f28590a = arrowPopupView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        boolean z4 = false;
        Rect rect = new Rect(0, 0, width, height);
        if (width > height) {
            int i10 = (width - height) / 2;
            rect.left += i10;
            rect.right -= i10;
        } else {
            int i11 = (height - width) / 2;
            rect.top += i11;
            rect.bottom -= i11;
        }
        Path path = new Path();
        ArrowPopupView arrowPopupView = this.f28590a;
        int i12 = arrowPopupView.f26158q0;
        if (i12 != 32 && i12 != 64) {
            switch (i12) {
                case 8:
                    int i13 = rect.right;
                    path.moveTo(rect.left, rect.bottom);
                    path.quadTo((i13 + r0) / 2.0f, -rect.height(), rect.right, rect.bottom);
                    path.close();
                    break;
                case 9:
                case 10:
                    int i14 = arrowPopupView.f26132c0;
                    if ((i14 != 1 && i12 == 9) || (i14 == 1 && i12 == 10)) {
                        z4 = true;
                    }
                    path.moveTo(0.0f, arrowPopupView.f26155p.getIntrinsicHeight());
                    if (z4) {
                        path.quadTo(0.0f, (-arrowPopupView.f26155p.getIntrinsicHeight()) * 0.7f, rect.right * 0.52f, arrowPopupView.f26155p.getIntrinsicHeight());
                    } else {
                        path.quadTo(rect.right, (-arrowPopupView.f26155p.getIntrinsicHeight()) * 0.7f, rect.right * 0.5f, arrowPopupView.f26155p.getIntrinsicHeight());
                    }
                    path.close();
                    break;
            }
        } else {
            int i15 = arrowPopupView.f26132c0;
            if ((i15 != 1 && i12 == 32) || (i15 == 1 && i12 == 64)) {
                z4 = true;
            }
            int i16 = rect.bottom;
            int i17 = rect.top;
            float f10 = (i16 + i17) / 2.0f;
            if (z4) {
                path.moveTo(rect.right, i17);
                path.quadTo(-rect.width(), f10, rect.right, rect.bottom);
            } else {
                path.moveTo(rect.left, i17);
                path.quadTo(rect.width() + rect.right, f10, rect.left, rect.bottom);
            }
            path.close();
        }
        if (path.isConvex()) {
            outline.setConvexPath(path);
        } else {
            Log.d("ArrowPopupView", "outline path is not convex");
            outline.setOval(rect);
        }
    }
}
