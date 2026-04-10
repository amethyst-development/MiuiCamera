package xg;

import xg.f;

/* JADX INFO: loaded from: classes6.dex */
public abstract class z implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30202a;

    public static final class a extends z {
        public final int b;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(int i10) {
            StringBuilder sbG = Mf.f.g(i10, "must have at least ", " value parameter");
            sbG.append(i10 > 1 ? "s" : "");
            super(sbG.toString());
            this.b = i10;
        }

        @Override // xg.f
        public final boolean b(Mf.e eVar) {
            return eVar.e().size() >= this.b;
        }
    }

    public static final class b extends z {
        public final int b;

        public b() {
            super("must have exactly 2 value parameters");
            this.b = 2;
        }

        @Override // xg.f
        public final boolean b(Mf.e eVar) {
            return eVar.e().size() == this.b;
        }
    }

    public static final class c extends z {
        public static final c b = new c("must have no value parameters");

        @Override // xg.f
        public final boolean b(Mf.e eVar) {
            return eVar.e().isEmpty();
        }
    }

    public static final class d extends z {
        public static final d b = new d("must have a single value parameter");

        @Override // xg.f
        public final boolean b(Mf.e eVar) {
            return eVar.e().size() == 1;
        }
    }

    public z(String str) {
        this.f30202a = str;
    }

    @Override // xg.f
    public final String a(Mf.e eVar) {
        return f.a.a(this, eVar);
    }

    @Override // xg.f
    public final String getDescription() {
        return this.f30202a;
    }
}
