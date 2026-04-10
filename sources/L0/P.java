package L0;

import M0.f;
import V3.InterfaceC1061b0;
import androidx.fragment.app.Fragment;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4522a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.bottom.action.FragmentBottomAction.ti(android.view.View, com.android.camera.module.J, boolean):void, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.lambda$addViewForGestureRecognize$28(android.view.MotionEvent, L0.X):java.lang.Boolean, f0.B.j():void, p3.j.d(androidx.fragment.app.FragmentActivity, androidx.fragment.app.Fragment, V3.a0, androidx.fragment.app.FragmentTransaction):void] */
    public /* synthetic */ P(int i10) {
        this.f4522a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4522a) {
            case 0:
                Y y10 = (Y) obj;
                return y10.d() != null && y10.f();
            case 1:
                return ((CloudFilterItem) obj).supported();
            case 2:
                int i10 = FragmentBottomAction.f13776r0;
                return !Z3.a.b();
            case 3:
                return ((f.a) obj).a() == EnumC0933z.f4626c;
            default:
                return ((Fragment) obj) instanceof InterfaceC1061b0;
        }
    }
}
