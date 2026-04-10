package Hc;

import Te.a;
import com.android.camera.features.mode.doc.DocModule;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import com.xiaomi.microfilm.vlog.vv.VVWorkspaceActivity;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3431a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.h0.run():void, com.android.camera.features.mode.doc.DocModule.handleSaveFinishIfNeed(android.net.Uri, java.lang.String):void, com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment.deleteActiveItem():void] */
    public /* synthetic */ a(int i10) {
        this.f3431a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3431a) {
            case 0:
                a.C0103a.f8632a.a();
                break;
            case 1:
                BaseWorkspaceFragment.lambda$deleteActiveItem$11();
                break;
            case 2:
                int i10 = VVWorkspaceActivity.f18966p;
                LogU.i("VVWorkspaceActivity", "mDeleteDialog onClick negative");
                break;
            default:
                DocModule.lambda$handleSaveFinishIfNeed$22();
                break;
        }
    }
}
