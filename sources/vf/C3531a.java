package vf;

import We.k;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: vf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3531a {
    static {
        Object objA;
        try {
            objA = Class.forName("java.lang.ClassValue");
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        if (!(objA instanceof k.a)) {
            objA = Boolean.TRUE;
        }
        Object obj = Boolean.FALSE;
        if (objA instanceof k.a) {
            objA = obj;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.l */
    /* JADX WARN: Multi-variable type inference failed */
    public static final C5.b a(lf.l compute) {
        kotlin.jvm.internal.l.f(compute, "compute");
        kotlin.jvm.internal.l.f(compute, "compute");
        C5.b bVar = new C5.b();
        bVar.f1660a = (Lambda) compute;
        bVar.b = new ConcurrentHashMap();
        return bVar;
    }
}
