package L0;

import com.android.camera2.compat.theme.custom.mm.top.BaseExtraTopBarAdapter;
import java.util.function.Predicate;

/* JADX INFO: renamed from: L0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0923o implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4610a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0923o(Object obj, int i10) {
        this.f4610a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4610a) {
            case 0:
                return ((M0.i) obj).f5079a == ((A) this.b);
            case 1:
                return ((com.android.camera.data.data.d) obj).f12804p.equals((String) this.b);
            default:
                return ((BaseExtraTopBarAdapter) this.b).lambda$setData$0((r2.g) obj);
        }
    }
}
