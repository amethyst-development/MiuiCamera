package L0;

import androidx.fragment.app.FragmentActivity;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.module.VideoBase;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import java.util.function.Predicate;
import n3.C2997b;

/* JADX INFO: renamed from: L0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0917i implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4602a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [L0.X.b(f6.g, android.util.Size):boolean, L0.X.isProcessorReady():boolean, com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.android.camera.module.VideoBase.lambda$exitSavePowerMode$6():void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$addViewForGestureRecognize$28(android.view.MotionEvent, L0.X):java.lang.Boolean, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.notifyRemoteDeviceLayoutType():void, n3.a.h(java.util.ArrayList, int, byte[], n3.b):void] */
    public /* synthetic */ C0917i(int i10) {
        this.f4602a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4602a) {
            case 0:
                InterfaceC0915g interfaceC0915g = (InterfaceC0915g) obj;
                return interfaceC0915g.q() == A.PATCH_0 && interfaceC0915g.isVisible();
            case 1:
                return ((InterfaceC0915g) obj).q() == A.MINI;
            case 2:
                return ((Y) obj).a() != M0.g.MAIN_SOURCE;
            case 3:
                int i10 = FragmentBottomAction.f13776r0;
                return !Z3.a.b();
            case 4:
                return VideoBase.lambda$exitSavePowerMode$3((FragmentActivity) obj);
            case 5:
                return DualVideoRecordModule.lambda$notifyRemoteDeviceLayoutType$0((M0.i) obj);
            default:
                return ((C2997b) obj).f26661a == 324;
        }
    }
}
