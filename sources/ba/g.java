package ba;

import java.util.function.IntUnaryOperator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements IntUnaryOperator {
    @Override // java.util.function.IntUnaryOperator
    public final int applyAsInt(int i10) {
        if (i10 > 0) {
            return i10 - 1;
        }
        return 0;
    }
}
