package L5;

import android.util.Range;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Range<Float> f4757a;
    public static final Range<Float> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Range<Float> f4758c;
    public static final Range<Float> d;

    static {
        Float fValueOf = Float.valueOf(1.0f);
        f4757a = Range.create(fValueOf, fValueOf);
        b = Range.create(fValueOf, Float.valueOf(2.0f));
        f4758c = Range.create(fValueOf, Float.valueOf(5.0f));
        d = Range.create(fValueOf, Float.valueOf(6.0f));
    }
}
