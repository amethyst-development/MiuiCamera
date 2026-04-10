package A3;

import A.C0563g1;
import Te.a;
import V3.InterfaceC1087o0;
import com.android.camera.log.LogU;
import com.xiaomi.microfilm.vlogpro.vp.VPWorkspaceActivity;
import com.xiaomi.milab.videosdk.XmsTimeline;
import s0.C3299k;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f470a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.be(int, boolean):void, F0.f.onForegroundInfoChanged(miui.process.ForegroundInfo):void, I2.p.onMenuItemClick(android.view.MenuItem):void, Rc.e.j():void, com.android.camera.features.mode.polaroid.ImagePrinterManger.b.onReceive(android.content.Context, android.content.Intent):void] */
    public /* synthetic */ G0(int i10) {
        this.f470a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f470a) {
            case 0:
                InterfaceC1087o0.impl().ifPresent(new C0563g1(2));
                break;
            case 1:
                C3299k.h(false);
                break;
            case 2:
                Xb.t.c(F1.s.f2630a);
                break;
            case 3:
                int i10 = VPWorkspaceActivity.f19146k;
                LogU.i("VPWorkspaceActivity", "mDeleteDialog onClick negative");
                VPWorkspaceActivity.Li("workspace_delete_cancel");
                break;
            default:
                XmsTimeline xmsTimeline = a.C0103a.f8632a.d;
                if (xmsTimeline != null) {
                    xmsTimeline.stopPreviewRecording();
                    xmsTimeline.startPreview();
                }
                break;
        }
    }
}
