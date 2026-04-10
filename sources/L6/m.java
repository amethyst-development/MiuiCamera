package L6;

/* JADX INFO: loaded from: classes2.dex */
public enum m implements I6.h {
    READ_NULL_PROPERTIES,
    WRITE_NULL_PROPERTIES;


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4788a = 1 << ordinal();

    m() {
    }

    @Override // I6.h
    public final int a() {
        return this.f4788a;
    }

    @Override // I6.h
    public final boolean b() {
        return true;
    }

    public final boolean c(int i10) {
        return (this.f4788a & i10) != 0;
    }
}
