package L0;

import M0.f;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4519a;
    public final /* synthetic */ A b;

    public /* synthetic */ M(A a10, int i10) {
        this.f4519a = i10;
        this.b = a10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4519a) {
            case 0:
                if (((InterfaceC0915g) obj).o() == this.b) {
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
