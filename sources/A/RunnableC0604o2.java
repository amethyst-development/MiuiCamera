package A;

import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.android.camera.module.loader.base.StartControl;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;

/* JADX INFO: renamed from: A.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0604o2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0.q f358a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f359c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Camera e;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public RunnableC0604o2(Camera camera, e0.q qVar, int i10, int i11, boolean z4) {
        this.e = camera;
        this.f358a = qVar;
        this.b = i10;
        this.f359c = i11;
        this.d = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Camera camera = this.e;
        LogC.v(camera.f12097W0, "mResumeCameraRunnable: start", new Object[0]);
        camera.f12127x1 = null;
        boolean zIsSessionOffline = OfflineSessionManager.getInstance().isSessionOffline();
        ActivityBase.c cVar = camera.f12015y0;
        if (!zIsSessionOffline) {
            camera.f12108c1 += 10;
            cVar.postDelayed(this, 10L);
            return;
        }
        e0.q qVar = this.f358a;
        camera.ac(StartControl.create(qVar.B(qVar.f21573r)).setResetType(this.b).setViewConfigType(this.f359c).setNeedBlurAnimation(this.d).setNeedSwitch(false));
        if (camera.f12108c1 > 0) {
            LogK.d(camera.f12097W0, "onModeSelected delay " + camera.f12108c1 + " ms");
        }
        camera.f12108c1 = 0;
        cVar.removeCallbacks(this);
    }
}
