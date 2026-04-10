package W0;

import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements IntPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9501a;

    @Override // java.util.function.IntPredicate
    public final boolean test(int i10) {
        switch (this.f9501a) {
            case 0:
                if (i10 == 16 || i10 == 24) {
                }
                break;
            case 1:
                if (i10 == 16) {
                }
                break;
            default:
                if (i10 == 24) {
                }
                break;
        }
        return false;
    }
}
