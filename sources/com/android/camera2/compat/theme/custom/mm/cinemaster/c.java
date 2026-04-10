package com.android.camera2.compat.theme.custom.mm.cinemaster;

import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import com.xiaomi.idm.api.IDMClient;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17276a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17277c;

    public /* synthetic */ c(Object obj, int i10, int i11) {
        this.f17276a = i11;
        this.f17277c = obj;
        this.b = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually.zh(com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually, int):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.si(com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment, int):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.idm.api.IDMClient.c(com.xiaomi.idm.api.IDMClient, int):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17276a) {
            case 0:
                ((FragmentCineManually) this.f17277c).lambda$notifySpecifyDataSetChange$30(this.b);
                break;
            case 1:
                ((BaseWorkspaceFragment) this.f17277c).lambda$updateView$1(this.b);
                break;
            default:
                ((IDMClient) this.f17277c).lambda$callOnDiscoveryResult$3(this.b);
                break;
        }
    }
}
