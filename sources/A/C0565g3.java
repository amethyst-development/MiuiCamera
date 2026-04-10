package A;

import L0.C0927t;
import L0.InterfaceC0915g;
import M0.f;
import R6.C1041c;
import V3.InterfaceC1061b0;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.android.camera.ActivityBase;
import com.android.camera.LaunchCameraBroadcastReceiver;
import java.util.ArrayList;
import java.util.function.Predicate;
import y6.InterfaceC3684h;

/* JADX INFO: renamed from: A.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0565g3 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f307a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [P5.g.s():java.lang.Byte, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.addOrDelRemoteConfig(boolean):void] */
    public /* synthetic */ C0565g3(int i10) {
        this.f307a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i10 = 0;
        switch (this.f307a) {
            case 0:
                int i11 = LaunchCameraBroadcastReceiver.f12147a;
                return ((Activity) obj) instanceof ActivityBase;
            case 1:
                return ((Integer) obj).intValue() == 1;
            case 2:
                return M0.f.f().f5072a.stream().noneMatch(new C0927t((InterfaceC0915g) obj, i10));
            case 3:
                return ((f.a) obj).f5074c == 1000;
            case 4:
                C1041c c1041c = (C1041c) obj;
                if (((R6.k) c1041c.f8209a).d.getParameterCount() == 1 && ((R6.k) c1041c.f8209a).u(0) == String.class) {
                    if (c1041c.b != InterfaceC3684h.a.f30269c) {
                        return false;
                    }
                }
                return true;
            case 5:
                return !((ArrayList) obj).isEmpty();
            case 6:
                return ((Integer) obj).intValue() != 1000;
            default:
                return ((Fragment) obj) instanceof InterfaceC1061b0;
        }
    }
}
