package xg;

import xg.f;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30167a;

    public static final class a extends n {
        public static final a b = new a("must be a member function");

        @Override // xg.f
        public final boolean b(Mf.e eVar) {
            return eVar.f2386j != null;
        }
    }

    public static final class b extends n {
        public static final b b = new b("must be a member or an extension function");

        @Override // xg.f
        public final boolean b(Mf.e eVar) {
            return (eVar.f2386j == null && eVar.f2385i == null) ? false : true;
        }
    }

    public n(String str) {
        this.f30167a = str;
    }

    @Override // xg.f
    public final String a(Mf.e eVar) {
        return f.a.a(this, eVar);
    }

    @Override // xg.f
    public final String getDescription() {
        return this.f30167a;
    }
}
