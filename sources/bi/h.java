package bi;

import android.content.DialogInterface;
import android.view.View;
import miuix.appcompat.app.AlertDialog;
import miuix.view.HapticCompat;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ miuix.internal.widget.a f11588a;

    public h(miuix.internal.widget.a aVar) {
        this.f11588a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view != null) {
            HapticCompat.performHapticFeedbackAsync(view, miuix.view.g.f26625z, miuix.view.g.f26606g);
        }
        miuix.internal.widget.a aVar = this.f11588a;
        DialogInterface.OnClickListener onClickListener = aVar.f25753r;
        AlertDialog alertDialog = aVar.b;
        if (onClickListener != null) {
            onClickListener.onClick(alertDialog, -2);
        }
        alertDialog.dismiss();
    }
}
