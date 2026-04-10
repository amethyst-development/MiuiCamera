package A;

import V3.InterfaceC1088p;
import V3.InterfaceC1098u0;
import com.android.camera.features.mode.portrait.PortraitModule;
import com.xiaomi.camera.mivi.ImagePoolAdapter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f177a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.Camera.zj(com.android.camera.Camera, E3.i):void, com.android.camera.features.mode.portrait.PortraitModule.prepareNormalCapture(android.hardware.camera2.CaptureResult, P5.a1$a):void, com.android.camera.fragment.dual.FragmentZoomPanel.<init>():void, s4.i.p2(long):void] */
    public /* synthetic */ V0(int i10) {
        this.f177a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f177a) {
            case 0:
                ImagePoolAdapter.trimPoolBuffer();
                break;
            case 1:
                PortraitModule.lambda$prepareNormalCapture$2();
                break;
            case 2:
                InterfaceC1098u0.impl().ifPresent(new a2.i(0));
                break;
            default:
                InterfaceC1088p.impl().ifPresent(new com.android.camera.features.mode.capture.f(26));
                break;
        }
    }
}
