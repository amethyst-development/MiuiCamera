package L0;

import M0.f;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4517a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$addViewForGestureRecognize$28(android.view.MotionEvent, L0.X):java.lang.Boolean, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.releaseRemote():void] */
    public /* synthetic */ K(int i10) {
        this.f4517a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4517a) {
            case 0:
                return ((InterfaceC0915g) obj).q() == A.DOWN_FULL;
            case 1:
                int i10 = FragmentBottomAction.f13776r0;
                return !Z3.a.b();
            default:
                return DualVideoRecordModule.lambda$releaseRemote$1((f.a) obj);
        }
    }
}
