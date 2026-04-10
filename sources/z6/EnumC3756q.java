package z6;

import z6.AbstractC3748i;

/* JADX INFO: renamed from: z6.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3756q implements I6.h {
    /* JADX INFO: Fake field, exist only in values array */
    AUTO_CLOSE_SOURCE(AbstractC3748i.a.AUTO_CLOSE_SOURCE),
    /* JADX INFO: Fake field, exist only in values array */
    STRICT_DUPLICATE_DETECTION(AbstractC3748i.a.STRICT_DUPLICATE_DETECTION),
    /* JADX INFO: Fake field, exist only in values array */
    IGNORE_UNDEFINED(AbstractC3748i.a.IGNORE_UNDEFINED),
    /* JADX INFO: Fake field, exist only in values array */
    INCLUDE_SOURCE_IN_LOCATION(AbstractC3748i.a.INCLUDE_SOURCE_IN_LOCATION),
    USE_FAST_DOUBLE_PARSER(AbstractC3748i.a.USE_FAST_DOUBLE_PARSER);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f30641a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC3748i.a f30642c;

    EnumC3756q(AbstractC3748i.a aVar) {
        this.f30642c = aVar;
        this.b = aVar.b;
        this.f30641a = aVar.f30611a;
    }

    @Override // I6.h
    public final int a() {
        return this.b;
    }

    @Override // I6.h
    public final boolean b() {
        return this.f30641a;
    }
}
