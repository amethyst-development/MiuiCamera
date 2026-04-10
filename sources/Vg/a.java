package Vg;

import We.k;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f9426a;

    static {
        Object objA;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            kotlin.jvm.internal.l.e(property, "getProperty(...)");
            objA = Cg.l.E(property);
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        if (objA instanceof k.a) {
            objA = null;
        }
        Integer num = (Integer) objA;
        f9426a = num != null ? num.intValue() : 2097152;
    }
}
