package bi;

import Dh.n;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11593a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f11593a = i10;
        this.b = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        switch (this.f11593a) {
            case 0:
                ((n.a) this.b).f2085k0.getClass();
                break;
            default:
                ((miuix.appcompat.internal.view.menu.b) this.b).j();
                break;
        }
    }
}
