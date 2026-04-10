package Vf;

import bg.C1384i;

/* JADX INFO: loaded from: classes6.dex */
public enum i implements C1384i.a {
    /* JADX INFO: Fake field, exist only in values array */
    DECLARATION(0),
    /* JADX INFO: Fake field, exist only in values array */
    FAKE_OVERRIDE(1),
    /* JADX INFO: Fake field, exist only in values array */
    DELEGATION(2),
    /* JADX INFO: Fake field, exist only in values array */
    SYNTHESIZED(3);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9235a;

    i(int i10) {
        this.f9235a = i10;
    }

    @Override // bg.C1384i.a
    public final int getNumber() {
        return this.f9235a;
    }
}
