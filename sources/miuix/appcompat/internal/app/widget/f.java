package miuix.appcompat.internal.app.widget;

import android.view.View;
import yh.C3727b;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActionBarImpl f25250a;

    public f(ActionBarImpl actionBarImpl) {
        this.f25250a = actionBarImpl;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C3727b c3727b = this.f25250a.f24870a;
        if (c3727b != null) {
            c3727b.finish();
        }
    }
}
