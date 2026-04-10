package H1;

import com.android.camera.features.mode.portrait.PortraitModule;
import com.android.camera.log.LogU;
import com.android.camera.module.Camera2Module;
import com.xiaomi.fenshen.FenShenCam;
import com.xiaomi.milive.ui.LiveWorkspaceActivity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3270a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Sc.m.onMenuItemClick(android.view.MenuItem):void, com.android.camera.features.mode.portrait.PortraitModule.onPictureTakenFinished(boolean, long, int):void, com.android.camera.module.Camera2Module.onCaptureCompleted(boolean):void, com.android.camera.module.CloneModule.lambda$onCloneMessage$3(com.xiaomi.fenshen.FenShenCam$Message, int):void, p2.i.c(int):p2.c] */
    public /* synthetic */ i(int i10) {
        this.f3270a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3270a) {
            case 0:
                PortraitModule.lambda$onPictureTakenFinished$7();
                break;
            case 1:
                int i10 = LiveWorkspaceActivity.f19336j;
                LogU.i("VPWorkspaceActivity", "mDeleteDialog onClick negative");
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_vlog2_click";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new Ob.a("workspace_delete_cancel", null, null, null, null, null));
                iVar.d();
                break;
            case 2:
                Camera2Module.lambda$onCaptureCompleted$25();
                break;
            case 3:
                FenShenCam.start();
                break;
            default:
                c.a();
                break;
        }
    }
}
