package Ff;

import Bf.g0;
import Bf.h0;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2947c = new a("package", false);

    @Override // Bf.h0
    public final Integer a(h0 visibility) {
        l.f(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        Ye.c cVar = g0.f1216a;
        return (visibility == g0.e.f1221c || visibility == g0.f.f1222c) ? 1 : -1;
    }

    @Override // Bf.h0
    public final String b() {
        return "public/*package*/";
    }

    @Override // Bf.h0
    public final h0 c() {
        return g0.g.f1223c;
    }
}
