package Bf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f1182a;
    public static final A b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final A f1183c;
    public static final A d;
    public static final /* synthetic */ A[] e;

    static {
        A a10 = new A("FINAL", 0);
        f1182a = a10;
        A a11 = new A("SEALED", 1);
        b = a11;
        A a12 = new A("OPEN", 2);
        f1183c = a12;
        A a13 = new A("ABSTRACT", 3);
        d = a13;
        e = new A[]{a10, a11, a12, a13};
    }

    public A() {
        throw null;
    }

    public static A valueOf(String str) {
        return (A) Enum.valueOf(A.class, str);
    }

    public static A[] values() {
        return (A[]) e.clone();
    }
}
