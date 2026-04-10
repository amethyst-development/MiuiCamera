package W0;

import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements IntPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9496a;

    @Override // java.util.function.IntPredicate
    public final boolean test(int i10) {
        switch (this.f9496a) {
            case 0:
                return i10 == 24;
            case 1:
                return i10 == 4;
            default:
                return i10 == 16 || i10 == 24 || i10 == 17 || i10 == 22;
        }
    }
}
