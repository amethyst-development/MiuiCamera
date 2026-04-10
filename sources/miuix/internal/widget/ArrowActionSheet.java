package miuix.internal.widget;

import A.RunnableC0621s0;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.ListView;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes6.dex */
public class ArrowActionSheet extends AlertDialog {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f25701g = 0;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25702f;

    @Override // miuix.appcompat.app.AlertDialog
    public final void d(View view) {
        if (Thread.currentThread() == view.getHandler().getLooper().getThread()) {
            throw null;
        }
        view.post(new RunnableC0621s0(this, 15));
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        Window window = getWindow();
        if (window != null) {
            window.getDecorView();
        }
        throw null;
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        throw null;
    }

    @Override // miuix.appcompat.app.AlertDialog
    public final ListView getListView() {
        throw null;
    }

    @Override // miuix.appcompat.app.AlertDialog, android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            window.getDecorView();
        }
        throw null;
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        AlertDialog.b bVar;
        if (AlertDialog.h() && (bVar = this.b) != null) {
            bVar.a();
        }
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(0);
        }
        l(bundle);
        throw null;
    }

    @Override // miuix.appcompat.app.AlertDialog, android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        m();
        throw null;
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onStart() {
        n();
        throw null;
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onStop() {
        boolean zH = AlertDialog.h();
        AlertDialog.b bVar = this.b;
        if (zH && bVar != null) {
            bVar.c();
        }
        o();
        if (!AlertDialog.h() || bVar == null) {
            return;
        }
        bVar.b();
    }

    @Override // miuix.appcompat.app.AlertDialog, android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z4) {
        throw null;
    }

    @Override // miuix.appcompat.app.AlertDialog
    public final void setMessage(CharSequence charSequence) {
        throw null;
    }

    @Override // miuix.appcompat.app.AlertDialog, android.app.Dialog
    public final void show() {
        p();
    }
}
