package A;

import android.util.Range;

/* JADX INFO: loaded from: classes.dex */
public enum R2 {
    /* JADX INFO: Fake field, exist only in values array */
    LOW(67, 81),
    NORMAL(87, 89),
    HIGH(96, 95),
    /* JADX INFO: Fake field, exist only in values array */
    SUPER(100, 100);

    public static final Range<Integer> e = new Range<>(0, 100);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f146a;
    public final int b;

    R2(int i10, int i11) {
        this.f146a = i10;
        this.b = i11;
    }
}
