package L0;

import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard;
import java.util.function.Predicate;

/* JADX INFO: renamed from: L0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0928u implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4616a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [L0.v.f():boolean, com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizard.getRemoteDeviceList():java.util.List<I0.c>, com.android.camera2.compat.theme.custom.mm.top.TopAlertImp.executeFunction(java.util.function.Consumer<com.android.camera.fragment.top.FragmentTopAlert>):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$addViewForGestureRecognize$28(android.view.MotionEvent, L0.X):java.lang.Boolean, o3.l.u0(int):java.util.List<java.lang.Integer>] */
    public /* synthetic */ C0928u(int i10) {
        this.f4616a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4616a) {
            case 0:
                return ((InterfaceC0915g) obj).u();
            case 1:
                return ((Y) obj).a() != M0.g.REMOTE_SOURCE;
            case 2:
                return FriendWizard.lambda$getRemoteDeviceList$0((I0.c) obj);
            case 3:
                return ((FragmentTopAlert) obj).isAdded();
            default:
                Integer num = (Integer) obj;
                return (240 == num.intValue() || num.intValue() == 0) ? false : true;
        }
    }
}
