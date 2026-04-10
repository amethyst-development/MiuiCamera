package R3;

import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements IntPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8160a;
    public final /* synthetic */ int b;

    public /* synthetic */ p(int i10, int i11) {
        this.f8160a = i11;
        this.b = i10;
    }

    @Override // java.util.function.IntPredicate
    public final boolean test(int i10) {
        switch (this.f8160a) {
            case 0:
                if (i10 != this.b || i10 == 167 || i10 == 180 || i10 == 169) {
                }
                break;
            default:
                if (i10 == this.b) {
                }
                break;
        }
        return false;
    }
}
