package Tf;

import ig.EnumC2777c;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f8664a = new c(EnumC2777c.BOOLEAN);
    public static final c b = new c(EnumC2777c.CHAR);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f8665c = new c(EnumC2777c.BYTE);
    public static final c d = new c(EnumC2777c.SHORT);
    public static final c e = new c(EnumC2777c.INT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f8666f = new c(EnumC2777c.FLOAT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f8667g = new c(EnumC2777c.LONG);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f8668h = new c(EnumC2777c.DOUBLE);

    public static final class a extends n {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final n f8669i;

        public a(n elementType) {
            kotlin.jvm.internal.l.f(elementType, "elementType");
            this.f8669i = elementType;
        }
    }

    public static final class b extends n {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f8670i;

        public b(String internalName) {
            kotlin.jvm.internal.l.f(internalName, "internalName");
            this.f8670i = internalName;
        }
    }

    public static final class c extends n {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final EnumC2777c f8671i;

        public c(EnumC2777c enumC2777c) {
            this.f8671i = enumC2777c;
        }
    }

    public final String toString() {
        return o.c(this);
    }
}
