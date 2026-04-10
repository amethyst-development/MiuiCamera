package miuix.appcompat.internal.view.menu;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.internal.view.menu.c.a;
import miuix.appcompat.internal.view.menu.h;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class e implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f25437a;
    public AlertDialog b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f25438c;
    public h.a d;

    public e(d dVar) {
        this.f25437a = dVar;
    }

    @Override // miuix.appcompat.internal.view.menu.h.a
    public final void a(d dVar, boolean z4) {
        AlertDialog alertDialog;
        if ((z4 || dVar == this.f25437a) && (alertDialog = this.b) != null) {
            alertDialog.dismiss();
            this.b = null;
        }
        h.a aVar = this.d;
        if (aVar != null) {
            aVar.a(dVar, z4);
        }
    }

    @Override // miuix.appcompat.internal.view.menu.h.a
    public final boolean b(j jVar) {
        h.a aVar = this.d;
        return aVar != null && aVar.b(jVar);
    }

    public final void c(IBinder iBinder) {
        d dVar = this.f25437a;
        AlertDialog.a aVar = new AlertDialog.a(dVar.f25417a);
        Context context = dVar.f25417a;
        c cVar = new c(C3113a.j.miuix_appcompat_expanded_menu_layout, C3113a.j.miuix_appcompat_dialog_list_menu_item_layout);
        cVar.f25410a = context;
        cVar.b = LayoutInflater.from(context);
        this.f25438c = cVar;
        cVar.f25413g = this;
        dVar.c(cVar);
        c cVar2 = this.f25438c;
        if (cVar2.f25414h == null) {
            cVar2.f25414h = cVar2.new a();
        }
        aVar.b(cVar2.f25414h, this);
        View view = dVar.f25428o;
        if (view != null) {
            aVar.g(view);
        } else {
            aVar.j(dVar.f25427n);
            aVar.I(dVar.f25426m);
        }
        aVar.s(R.string.cancel, null);
        aVar.z(this);
        AlertDialog alertDialogA = aVar.a();
        this.b = alertDialogA;
        alertDialogA.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        Context context2 = dVar.f25417a;
        if (context2 != null) {
            Resources resources = context2.getResources();
            attributes.setTitle(resources != null ? resources.getString(C3113a.k.miuix_appcompat_show_dialog_description) : null);
        }
        this.b.show();
        attributes.setTitle("");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        c cVar = this.f25438c;
        if (cVar.f25414h == null) {
            cVar.f25414h = cVar.new a();
        }
        this.f25437a.q(cVar.f25414h.getItem(i10), 0);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        this.f25438c.a(this.f25437a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        d dVar = this.f25437a;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                AlertDialog alertDialog = this.b;
                if (alertDialog == null) {
                    return false;
                }
                Window window = alertDialog.getWindow();
                if (window != null && (decorView2 = window.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled()) {
                AlertDialog alertDialog2 = this.b;
                if (alertDialog2 == null) {
                    return false;
                }
                Window window2 = alertDialog2.getWindow();
                if (window2 != null && (decorView = window2.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                    dVar.d(true);
                    dialogInterface.dismiss();
                    return true;
                }
            }
        }
        return dVar.performShortcut(i10, keyEvent, 0);
    }
}
