package Nc;

import android.content.DialogInterface;
import com.android.camera.log.LogU;
import com.xiaomi.microfilm.vlogpro.vp.VPWorkspaceAdapter;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v implements DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        LogU.i("VPWorkspaceAdapter", "onClick NegativeButton");
        VPWorkspaceAdapter.f("workspace_rename_cancel");
    }
}
