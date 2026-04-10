package C3;

import M0.f;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v0 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1608a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v0(Object obj, int i10) {
        this.f1608a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f1608a) {
            case 0:
                return ((w0) this.b).f1610g.a();
            default:
                return ((f.a) obj).f5073a == ((L0.A) this.b);
        }
    }
}
