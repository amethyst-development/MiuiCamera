package Bh;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import miuix.appcompat.internal.view.menu.h;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public miuix.appcompat.internal.view.menu.d f1281a;
    public h.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f1282c;
    public View d;
    public Context e;

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        h.a aVar = this.b;
        miuix.appcompat.internal.view.menu.d dVar = this.f1281a;
        if (aVar != null) {
            aVar.a(dVar, true);
        }
        dVar.f25429p = true;
        dVar.clear();
        dVar.clearHeader();
        dVar.f25429p = false;
        dVar.f25430q = false;
        dVar.p(true);
    }
}
