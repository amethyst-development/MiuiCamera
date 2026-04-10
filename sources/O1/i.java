package O1;

import com.android.camera2.compat.theme.custom.mm.adapter.HorizontalNonSATSliderDrawAdapter;
import com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5941a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f5941a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.adapter.HorizontalNonSATSliderDrawAdapter.e(com.android.camera2.compat.theme.custom.mm.adapter.HorizontalNonSATSliderDrawAdapter, java.lang.Float):boolean */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f5941a) {
            case 0:
                return ((Boolean) ((h) this.b).invoke(obj)).booleanValue();
            case 1:
                return ((Boolean) ((h) this.b).invoke(obj)).booleanValue();
            case 2:
                return ((HorizontalNonSATSliderDrawAdapter) this.b).lambda$initValue$0((Float) obj);
            default:
                return BaseFilterFragment.lambda$processCloudFilter$6((com.android.camera.data.data.d) this.b, (FilterData) obj);
        }
    }
}
