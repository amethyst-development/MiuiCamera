package miuix.appcompat.app;

import Dh.b;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlertDialog f24691a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [miuix.appcompat.app.AlertDialog.<init>(android.content.Context, int):void] */
    public /* synthetic */ h(AlertDialog alertDialog) {
        this.f24691a = alertDialog;
    }

    @Override // Dh.b.a
    public final void end() {
        AlertDialog.b(this.f24691a);
    }
}
