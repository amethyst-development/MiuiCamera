package L0;

import M0.f;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c0 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4573a;
    public final /* synthetic */ A b;

    public /* synthetic */ c0(A a10, int i10) {
        this.f4573a = i10;
        this.b = a10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4573a) {
            case 0:
                if (((M0.i) obj).f5079a == this.b) {
                }
                break;
            default:
                if (((f.a) obj).f5073a == this.b) {
                }
                break;
        }
        return false;
    }
}
