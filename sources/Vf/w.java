package Vf;

import bg.C1384i;

/* JADX INFO: loaded from: classes6.dex */
public enum w implements C1384i.a {
    /* JADX INFO: Fake field, exist only in values array */
    INTERNAL(0),
    /* JADX INFO: Fake field, exist only in values array */
    PRIVATE(1),
    /* JADX INFO: Fake field, exist only in values array */
    PROTECTED(2),
    /* JADX INFO: Fake field, exist only in values array */
    PUBLIC(3),
    /* JADX INFO: Fake field, exist only in values array */
    PRIVATE_TO_THIS(4),
    /* JADX INFO: Fake field, exist only in values array */
    LOCAL(5);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9425a;

    w(int i10) {
        this.f9425a = i10;
    }

    @Override // bg.C1384i.a
    public final int getNumber() {
        return this.f9425a;
    }
}
