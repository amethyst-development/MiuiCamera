package A;

import androidx.fragment.app.FragmentActivity;
import com.android.camera.module.BaseModule;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.util.function.Predicate;

/* JADX INFO: renamed from: A.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0546d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f276a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.j1.run():void, com.android.camera.ActivityBase.onLayoutChange(k3.g, k3.g):void, com.android.camera.module.BaseModule.lambda$exitAutoHibernation$25():void] */
    public /* synthetic */ C0546d(int i10) {
        this.f276a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f276a) {
            case 0:
                return ((com.android.camera.module.J) obj).isDeviceAndModuleAlive();
            case 1:
                return ((Me.t) obj).a() == De.d.f1954f0;
            case 2:
                CloudFilterItem cloudFilterItem = (CloudFilterItem) obj;
                String initValue = cloudFilterItem.getInitValue();
                String name = cloudFilterItem.getName();
                int i10 = Integer.parseInt(initValue);
                return i10 >= 0 && i10 <= 100 && name.length() <= 10;
            default:
                return BaseModule.lambda$exitAutoHibernation$23((FragmentActivity) obj);
        }
    }
}
