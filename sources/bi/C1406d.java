package bi;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: renamed from: bi.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1406d implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ miuix.internal.widget.a f11584a;

    public C1406d(miuix.internal.widget.a aVar) {
        this.f11584a = aVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        if (view.isEnabled()) {
            miuix.internal.widget.a aVar = this.f11584a;
            DialogInterface.OnClickListener onClickListener = aVar.f25752q;
            AlertDialog alertDialog = aVar.b;
            onClickListener.onClick(alertDialog, i10);
            alertDialog.dismiss();
        }
    }
}
