package A;

import com.android.camera.Camera;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f103a;
    public final /* synthetic */ Object b;

    public /* synthetic */ M0(Object obj, int i10) {
        this.f103a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Object obj2 = this.b;
        switch (this.f103a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                return Boolean.valueOf(!((V3.E0) obj).e1((String) obj2));
            case 1:
                return Boolean.valueOf(((b0.E0) obj).isModified(((A3.Q0) obj2).v9()));
            case 2:
                FragmentBottomPopupTips fragmentBottomPopupTips = (FragmentBottomPopupTips) obj2;
                fragmentBottomPopupTips.getClass();
                return Boolean.valueOf(((List) obj).stream().anyMatch(new U1.f(fragmentBottomPopupTips, 0)));
            default:
                return ((CaptureModule) obj2).lambda$isZoomSegmentEnabled$3((f0.Y) obj);
        }
    }
}
