package z6;

/* JADX INFO: renamed from: z6.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3755p implements I6.h {
    DUPLICATE_PROPERTIES,
    /* JADX INFO: Fake field, exist only in values array */
    SCALARS_AS_OBJECTS,
    UNTYPED_SCALARS,
    /* JADX INFO: Fake field, exist only in values array */
    EXACT_FLOATS;


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30640a = 1 << ordinal();

    EnumC3755p() {
    }

    @Override // I6.h
    public final int a() {
        return this.f30640a;
    }

    @Override // I6.h
    public final boolean b() {
        return false;
    }
}
