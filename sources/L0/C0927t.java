package L0;

import M0.f;
import O1.C0967a;
import P5.AbstractC1001i0;
import com.android.camera2.compat.theme.custom.mm.top.BaseExtraTopBarAdapter;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarAdapter;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.function.Predicate;

/* JADX INFO: renamed from: L0.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0927t implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4615a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0927t(Object obj, int i10) {
        this.f4615a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4615a) {
            case 0:
                return ((f.a) obj).f5073a == ((InterfaceC0915g) this.b).o();
            case 1:
                return ((Boolean) ((O1.v) this.b).invoke(obj)).booleanValue();
            case 2:
                return ((AbstractC1001i0) this.b) == ((AbstractC1001i0) obj);
            case 3:
                return ((com.android.camera.data.data.d) obj).f12804p.equals((String) this.b);
            case 4:
                return (((FilterData) obj).getData().getFilterId() & 4095) == (Integer.parseInt(((com.android.camera.data.data.d) this.b).f12804p) & 4095);
            case 5:
                return ((BaseExtraTopBarAdapter) this.b).lambda$updateChangeList$3((r2.g) obj);
            case 6:
                return ((TopBarAdapter) this.b).lambda$setData$0((r2.g) obj);
            default:
                return ((Boolean) ((C0967a) this.b).invoke(obj)).booleanValue();
        }
    }
}
