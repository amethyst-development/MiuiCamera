package W6;

import java.util.Iterator;
import java.util.Map;
import z6.AbstractC3750k;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p extends AbstractC3750k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f9830c;
    public String d;
    public Object e;

    public static final class a extends p {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Iterator<J6.l> f9831f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public J6.l f9832g;

        public a(J6.l lVar, p pVar) {
            super(1, pVar);
            this.f9831f = lVar.r();
        }

        @Override // z6.AbstractC3750k
        public final AbstractC3750k c() {
            return this.f9830c;
        }

        @Override // W6.p
        public final J6.l i() {
            return this.f9832g;
        }

        @Override // W6.p
        public final EnumC3751l j() {
            Iterator<J6.l> it = this.f9831f;
            if (!it.hasNext()) {
                this.f9832g = null;
                return EnumC3751l.END_ARRAY;
            }
            this.b++;
            J6.l next = it.next();
            this.f9832g = next;
            return next.d();
        }

        @Override // W6.p
        public final a k() {
            return new a(this.f9832g, this);
        }

        @Override // W6.p
        public final b l() {
            return new b(this.f9832g, this);
        }
    }

    public static final class b extends p {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Iterator<Map.Entry<String, J6.l>> f9833f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Map.Entry<String, J6.l> f9834g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f9835h;

        public b(J6.l lVar, p pVar) {
            super(2, pVar);
            this.f9833f = ((s) lVar).s();
            this.f9835h = true;
        }

        @Override // z6.AbstractC3750k
        public final AbstractC3750k c() {
            return this.f9830c;
        }

        @Override // W6.p
        public final J6.l i() {
            Map.Entry<String, J6.l> entry = this.f9834g;
            if (entry == null) {
                return null;
            }
            return entry.getValue();
        }

        @Override // W6.p
        public final EnumC3751l j() {
            if (!this.f9835h) {
                this.f9835h = true;
                return this.f9834g.getValue().d();
            }
            Iterator<Map.Entry<String, J6.l>> it = this.f9833f;
            if (!it.hasNext()) {
                this.d = null;
                this.f9834g = null;
                return EnumC3751l.END_OBJECT;
            }
            this.b++;
            this.f9835h = false;
            Map.Entry<String, J6.l> next = it.next();
            this.f9834g = next;
            this.d = next != null ? next.getKey() : null;
            return EnumC3751l.FIELD_NAME;
        }

        @Override // W6.p
        public final a k() {
            return new a(i(), this);
        }

        @Override // W6.p
        public final b l() {
            return new b(i(), this);
        }
    }

    public static final class c extends p {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public J6.l f9836f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f9837g;

        @Override // z6.AbstractC3750k
        public final AbstractC3750k c() {
            return this.f9830c;
        }

        @Override // W6.p
        public final J6.l i() {
            if (this.f9837g) {
                return this.f9836f;
            }
            return null;
        }

        @Override // W6.p
        public final EnumC3751l j() {
            if (this.f9837g) {
                this.f9836f = null;
                return null;
            }
            this.b++;
            this.f9837g = true;
            return this.f9836f.d();
        }

        @Override // W6.p
        public final a k() {
            return new a(this.f9836f, this);
        }

        @Override // W6.p
        public final b l() {
            return new b(this.f9836f, this);
        }
    }

    public p(int i10, p pVar) {
        this.f30617a = i10;
        this.b = -1;
        this.f9830c = pVar;
    }

    @Override // z6.AbstractC3750k
    public final String a() {
        return this.d;
    }

    @Override // z6.AbstractC3750k
    public final Object b() {
        return this.e;
    }

    @Override // z6.AbstractC3750k
    public final void g(Object obj) {
        this.e = obj;
    }

    public abstract J6.l i();

    public abstract EnumC3751l j();

    public abstract a k();

    public abstract b l();
}
