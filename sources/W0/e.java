package W0;

import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements IntPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9491a;

    @Override // java.util.function.IntPredicate
    public final boolean test(int i10) {
        switch (this.f9491a) {
            case 0:
                return i10 == 4;
            case 1:
                return i10 == 16 || i10 == 24;
            default:
                return i10 == 4;
        }
    }
}
