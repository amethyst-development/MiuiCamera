package z6;

/* JADX INFO: renamed from: z6.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3757r implements I6.h {
    CAN_WRITE_BINARY_NATIVELY,
    CAN_WRITE_FORMATTED_NUMBERS;


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30644a = 1 << ordinal();

    EnumC3757r() {
    }

    @Override // I6.h
    public final int a() {
        return this.f30644a;
    }

    @Override // I6.h
    public final boolean b() {
        return false;
    }
}
