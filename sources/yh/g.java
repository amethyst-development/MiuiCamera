package yh;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import miuix.appcompat.internal.app.widget.SearchActionModeView;
import miuix.appcompat.internal.app.widget.k;
import miuix.view.j;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends C3727b implements j {
    @Override // miuix.view.j
    public final void b(j.a aVar) {
        ((SearchActionModeView) this.b.get()).setAnimatedViewListener(aVar);
    }

    public final void f(Rect rect) {
        WeakReference<k> weakReference = this.b;
        SearchActionModeView searchActionModeView = weakReference != null ? (SearchActionModeView) weakReference.get() : null;
        if (searchActionModeView != null) {
            int i10 = searchActionModeView.f25170s;
            int i11 = rect.top;
            if (i10 != i11) {
                searchActionModeView.f25170s = i11;
                searchActionModeView.setPaddingRelative(searchActionModeView.getPaddingStart(), searchActionModeView.f25168r + searchActionModeView.f25170s, searchActionModeView.getPaddingEnd(), searchActionModeView.getPaddingBottom());
                searchActionModeView.getLayoutParams().height = searchActionModeView.f25165p0 + searchActionModeView.f25170s;
                if (!searchActionModeView.f25179x) {
                    WeakReference<View> weakReference2 = searchActionModeView.f25160n;
                    if ((weakReference2 != null ? weakReference2.get() : null) instanceof Kh.b) {
                        searchActionModeView.g(searchActionModeView.getViewHeight() + searchActionModeView.f25170s, 0);
                    } else {
                        searchActionModeView.g(searchActionModeView.f25170s, 0);
                    }
                }
                searchActionModeView.j(searchActionModeView.d);
                searchActionModeView.requestLayout();
            }
        }
    }

    @Override // yh.C3727b, android.view.ActionMode
    public final View getCustomView() {
        return ((SearchActionModeView) this.b.get()).getCustomView();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        ((SearchActionModeView) this.b.get()).setCustomView(view);
    }
}
