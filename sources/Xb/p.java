package Xb;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.ProgressDialog;

/* JADX INFO: loaded from: classes5.dex */
public final class p {
    public static final ProgressDialog a(Context context, int i10, boolean z4, String str) {
        kotlin.jvm.internal.l.f(context, "<this>");
        ProgressDialog progressDialog = new ProgressDialog(context);
        progressDialog.f24614h = i10;
        progressDialog.setCancelable(z4);
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.r(100);
        progressDialog.setMessage(str);
        progressDialog.show();
        return progressDialog;
    }

    public static final AlertDialog b(Context context, String str, CharSequence charSequence, CharSequence charSequence2, Runnable runnable, CharSequence charSequence3, Runnable runnable2, CharSequence charSequence4, Runnable runnable3) {
        kotlin.jvm.internal.l.f(context, "<this>");
        return c(context, str, charSequence, charSequence2, runnable, charSequence3, runnable2, charSequence4, runnable3, null, false, runnable3);
    }

    public static final AlertDialog c(Context context, String str, CharSequence charSequence, CharSequence charSequence2, final Runnable runnable, CharSequence charSequence3, final Runnable runnable2, CharSequence charSequence4, final Runnable runnable3, String str2, boolean z4, Runnable runnable4) {
        View decorView;
        ViewTreeObserver viewTreeObserver;
        kotlin.jvm.internal.l.f(context, "<this>");
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: Xb.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                Runnable runnable5;
                if (i10 == -3) {
                    Runnable runnable6 = runnable2;
                    if (runnable6 != null) {
                        runnable6.run();
                        return;
                    }
                    return;
                }
                if (i10 != -2) {
                    if (i10 == -1 && (runnable5 = runnable) != null) {
                        runnable5.run();
                        return;
                    }
                    return;
                }
                Runnable runnable7 = runnable3;
                if (runnable7 != null) {
                    runnable7.run();
                }
            }
        };
        V5.e eVar = new V5.e(runnable4, 1);
        m mVar = new m();
        mVar.f10128a = onClickListener;
        mVar.b = eVar;
        AlertDialog.a aVar = new AlertDialog.a(context);
        aVar.I(str);
        aVar.o(charSequence);
        aVar.d(true);
        aVar.w(mVar);
        aVar.z(new o());
        if (str2 != null) {
            aVar.e(str2, z4);
        }
        if (charSequence2 != null) {
            aVar.C(charSequence2, mVar);
        }
        if (charSequence4 != null) {
            aVar.t(charSequence4, mVar);
        }
        if (charSequence3 != null) {
            aVar.v(charSequence3, mVar);
        }
        AlertDialog alertDialogA = aVar.a();
        alertDialogA.show();
        Window window = alertDialogA.getWindow();
        if (window != null && (decorView = window.getDecorView()) != null && (viewTreeObserver = decorView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnWindowAttachListener(new l(mVar));
        }
        return alertDialogA;
    }
}
