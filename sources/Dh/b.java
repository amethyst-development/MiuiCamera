package Dh;

import android.view.View;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Eh.b f1996a;
    public boolean b = false;

    public interface a {
        void end();
    }

    public final void a(View view, boolean z4, View view2, miuix.appcompat.app.h hVar) {
        if (this.f1996a == null) {
            if (z4) {
                this.f1996a = new Eh.c();
            } else {
                this.f1996a = new Eh.e();
            }
        }
        this.f1996a.a(view, view2, hVar);
        this.f1996a = null;
    }

    public final void b(View view, View view2, boolean z4, boolean z7, AlertDialog.d dVar) {
        if (this.f1996a == null) {
            if (z4) {
                this.f1996a = new Eh.c();
            } else {
                Eh.e eVar = new Eh.e();
                this.f1996a = eVar;
                eVar.f2500c = this.b;
            }
        }
        this.f1996a.c(view, view2, z7, dVar);
    }
}
