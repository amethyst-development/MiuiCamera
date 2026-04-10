package Rc;

import Te.a;
import com.android.camera.module.CloneModule;
import com.xiaomi.milab.videosdk.XmsTimeline;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8263a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.module.CloneModule.showStopAndCancel():void] */
    public /* synthetic */ b(int i10) {
        this.f8263a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8263a) {
            case 0:
                XmsTimeline xmsTimeline = a.C0103a.f8632a.d;
                if (xmsTimeline != null) {
                    xmsTimeline.stopPreview();
                }
                break;
            default:
                CloneModule.lambda$showStopAndCancel$4();
                break;
        }
    }
}
