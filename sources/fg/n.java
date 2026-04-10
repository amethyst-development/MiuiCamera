package fg;

import Bf.InterfaceC0755h;
import Bf.Z;
import com.xiaomi.onetrack.util.ab;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.J;
import rg.Y;
import rg.a0;
import tg.C3393i;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<AbstractC3250C> f22166a;
    public final We.n b;

    public static final class a extends Lambda implements InterfaceC2906a<List<J>> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<J> invoke() {
            n.this.getClass();
            throw null;
        }
    }

    public n() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public n(Set set) {
        Y.b.getClass();
        Y attributes = Y.f27991c;
        int i10 = C3251D.f27974a;
        kotlin.jvm.internal.l.f(attributes, "attributes");
        C3251D.f(Xe.w.f10168a, C3393i.b(2, new String[]{"unknown integer literal type"}, true), attributes, this, false);
        this.b = Ag.a.w(new a());
        this.f22166a = set;
    }

    @Override // rg.a0
    public final InterfaceC0755h c() {
        return null;
    }

    @Override // rg.a0
    public final boolean d() {
        return false;
    }

    @Override // rg.a0
    public final Collection<AbstractC3250C> g() {
        return (List) this.b.getValue();
    }

    @Override // rg.a0
    public final List<Z> getParameters() {
        return Xe.w.f10168a;
    }

    @Override // rg.a0
    public final yf.j j() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntegerLiteralType");
        sb2.append("[" + Xe.u.a0(this.f22166a, ab.b, null, null, o.f22168a, 30) + ']');
        return sb2.toString();
    }
}
