package bi;

import android.view.View;
import androidx.annotation.NonNull;
import ui.C3440h;

/* JADX INFO: loaded from: classes6.dex */
public class n extends C3440h {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public j f11595i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public View f11596j0;

    @Override // ui.C3440h, android.widget.PopupWindow
    public final void showAsDropDown(@NonNull View view) {
        this.f11596j0 = view;
        if (m(view)) {
            super.showAsDropDown(view);
        }
    }

    @Override // ui.C3440h, android.widget.PopupWindow
    public final void showAtLocation(View view, int i10, int i11, int i12) {
        if (m(view)) {
            super.showAtLocation(view.getRootView(), i10, i11, i12);
        }
    }
}
