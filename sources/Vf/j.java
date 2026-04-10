package Vf;

import bg.C1384i;

/* JADX INFO: loaded from: classes6.dex */
public enum j implements C1384i.a {
    /* JADX INFO: Fake field, exist only in values array */
    FINAL(0),
    /* JADX INFO: Fake field, exist only in values array */
    OPEN(1),
    /* JADX INFO: Fake field, exist only in values array */
    ABSTRACT(2),
    /* JADX INFO: Fake field, exist only in values array */
    SEALED(3);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9236a;

    j(int i10) {
        this.f9236a = i10;
    }

    @Override // bg.C1384i.a
    public final int getNumber() {
        return this.f9236a;
    }
}
