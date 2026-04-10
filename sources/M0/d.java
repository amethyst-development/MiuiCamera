package M0;

import L0.A;
import M0.f;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5070a;
    public final /* synthetic */ A b;

    public /* synthetic */ d(A a10, int i10) {
        this.f5070a = i10;
        this.b = a10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f5070a) {
            case 0:
                if (((f.a) obj).f5073a == this.b) {
                }
                break;
            default:
                if (((i) obj).f5079a == this.b) {
                }
                break;
        }
        return false;
    }
}
