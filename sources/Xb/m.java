package Xb;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements DialogInterface.OnClickListener, DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DialogInterface.OnClickListener f10128a;
    public V5.e b;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        kotlin.jvm.internal.l.f(dialog, "dialog");
        V5.e eVar = this.b;
        if (eVar != null) {
            eVar.onCancel(dialog);
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialog, int i10) {
        kotlin.jvm.internal.l.f(dialog, "dialog");
        DialogInterface.OnClickListener onClickListener = this.f10128a;
        if (onClickListener != null) {
            onClickListener.onClick(dialog, i10);
        }
    }
}
