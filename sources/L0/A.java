package L0;

/* JADX INFO: loaded from: classes.dex */
public enum A {
    UNDEFINED(0, 0),
    MINI(10, 30),
    DOWN_FULL(1, 50),
    UP_FULL(2, 50),
    UP(11, 50),
    DOWN(12, 50),
    FULL(13, 80),
    PATCH_0(20, 100),
    PATCH_1(21, 100),
    /* JADX INFO: Fake field, exist only in values array */
    PATCH_2(22, 100),
    /* JADX INFO: Fake field, exist only in values array */
    PATCH_3(23, 100),
    /* JADX INFO: Fake field, exist only in values array */
    PATCH_4(24, 100),
    /* JADX INFO: Fake field, exist only in values array */
    PATCH_5(25, 100),
    /* JADX INFO: Fake field, exist only in values array */
    PATCH_6(26, 100),
    /* JADX INFO: Fake field, exist only in values array */
    PATCH_7(27, 100),
    /* JADX INFO: Fake field, exist only in values array */
    PATCH_8(28, 100),
    /* JADX INFO: Fake field, exist only in values array */
    PATCH_9(29, 100),
    /* JADX INFO: Fake field, exist only in values array */
    PATCH_10(30, 100);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4496a;
    public final int b;

    A(int i10, int i11) {
        this.f4496a = i10;
        this.b = i11;
    }

    public final boolean a() {
        return this.f4496a >= 20;
    }
}
