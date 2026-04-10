package b0;

import java.util.function.IntFunction;

/* JADX INFO: renamed from: b0.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1326u0 implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11321a;

    @Override // java.util.function.IntFunction
    public final Object apply(int i10) {
        switch (this.f11321a) {
            case 0:
                return String.valueOf(i10);
            default:
                return new String[i10];
        }
    }
}
