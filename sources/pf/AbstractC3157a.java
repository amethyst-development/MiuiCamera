package pf;

import java.util.Random;

/* JADX INFO: renamed from: pf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3157a extends AbstractC3159c {
    @Override // pf.AbstractC3159c
    public final int a(int i10) {
        return (e().nextInt() >>> (32 - i10)) & ((-i10) >> 31);
    }

    @Override // pf.AbstractC3159c
    public final int b() {
        return e().nextInt();
    }

    @Override // pf.AbstractC3159c
    public final int c(int i10) {
        return e().nextInt(i10);
    }

    public abstract Random e();
}
