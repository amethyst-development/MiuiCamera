package com.android.camera2.compat.theme.custom.mm.cinemaster;

import android.content.DialogInterface;
import com.android.camera.fragment.manually.FragmentManually;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import za.C3770d;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17291a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f17291a = i10;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f17291a) {
            case 0:
                ((FragmentCinemasterProcess) this.b).lambda$showExitDialog$27(dialogInterface);
                break;
            case 1:
                ((BaseWorkspaceFragment) this.b).lambda$deleteActiveItem$12(dialogInterface);
                break;
            case 2:
                ((FragmentManually) this.b).f14316i = null;
                break;
            default:
                LogU.i("MiScannerHelper", "requireScannerInstalled: dailog onDismiss");
                ((C3770d) this.b).b = null;
                break;
        }
    }
}
