package S0;

import P5.AbstractC0984a;
import com.android.camera.fragment.BasePanelFragment;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8342a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f8342a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f8342a) {
            case 0:
                return ((FilterData) obj).getData().getFilterId() == ((FilterData) this.b).getData().getFilterId();
            case 1:
                return ((BasePanelFragment) this.b).lambda$needsContainerShowAnimation$5((Integer) obj);
            default:
                return DualVideoModuleBase.lambda$applyZoomForDevices$45((AbstractC0984a) this.b, (M0.i) obj);
        }
    }
}
