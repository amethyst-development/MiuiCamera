package com.xiaomi.microfilm.vlog.vv;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VVWorkspaceActivity f19021a;

    public t(VVWorkspaceActivity vVWorkspaceActivity) {
        this.f19021a = vVWorkspaceActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f19021a.f18974m = null;
    }
}
