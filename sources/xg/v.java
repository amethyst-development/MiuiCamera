package xg;

import hg.C2718b;
import kotlin.jvm.internal.Lambda;
import xg.f;

/* JADX INFO: loaded from: classes6.dex */
public abstract class v implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lambda f30194a;
    public final String b;

    public static final class a extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f30195c = new a("Boolean", u.f30193a);
    }

    public static final class b extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f30196c = new b("Int", w.f30198a);
    }

    public static final class c extends v {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f30197c = new c("Unit", x.f30199a);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.l */
    /* JADX WARN: Multi-variable type inference failed */
    public v(String str, lf.l lVar) {
        this.f30194a = (Lambda) lVar;
        this.b = "must return ".concat(str);
    }

    @Override // xg.f
    public final String a(Mf.e eVar) {
        return f.a.a(this, eVar);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.n, lf.l] */
    @Override // xg.f
    public final boolean b(Mf.e eVar) {
        return kotlin.jvm.internal.l.a(eVar.f2383g, this.f30194a.invoke(C2718b.e(eVar)));
    }

    @Override // xg.f
    public final String getDescription() {
        return this.b;
    }
}
