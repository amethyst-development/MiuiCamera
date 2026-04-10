package Sc;

import android.content.DialogInterface;
import com.android.camera.log.LogU;
import com.xiaomi.milive.ui.LiveWorkspaceAdapter;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        LogU.i("LiveWorkspaceAdapter", "onClick NegativeButton");
        LiveWorkspaceAdapter.e("workspace_rename_cancel");
    }
}
