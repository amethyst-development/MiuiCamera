package A3;

import L0.InterfaceC0915g;
import M0.f;
import android.hardware.camera2.CaptureRequest;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Predicate;
import v9.b;

/* JADX INFO: renamed from: A3.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0709m1 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f772a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [L0.X.b(f6.g, android.util.Size):boolean, L0.v.d():java.util.ArrayList<L0.g>, P9.r.a(P9.r, v9.b, int):com.xiaomi.protocol.ICustomCaptureResult, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.addOrDelRemoteConfig(boolean):void] */
    public /* synthetic */ C0709m1(int i10) {
        this.f772a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f772a) {
            case 0:
                return ((com.android.camera.module.J) obj).isZoomEnabled();
            case 1:
                return ((InterfaceC0915g) obj).isVisible();
            case 2:
                Integer num = (Integer) ((b.a) obj).f29173c.getRequest().get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION);
                return num != null && num.intValue() == 0;
            default:
                return DualVideoModuleBase.lambda$addOrDelRemoteConfig$59((f.a) obj);
        }
    }
}
