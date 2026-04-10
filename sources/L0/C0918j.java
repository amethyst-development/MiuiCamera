package L0;

import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.function.Predicate;

/* JADX INFO: renamed from: L0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0918j implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4603a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4604c;

    public /* synthetic */ C0918j(int i10, int i11, int i12) {
        this.f4603a = i12;
        this.b = i10;
        this.f4604c = i11;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4603a) {
            case 0:
                return ((InterfaceC0915g) obj).t().b.contains(this.b, this.f4604c);
            default:
                FilterData filterData = (FilterData) obj;
                return filterData.getData().getCategoryType() == this.b && filterData.getData().getCameraId() == this.f4604c;
        }
    }
}
