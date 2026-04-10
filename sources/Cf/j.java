package Cf;

import Bf.U;
import ag.C1196c;
import ag.C1199f;
import fg.AbstractC2610g;
import java.util.Map;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;
import rg.J;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yf.j f1740a;
    public final C1196c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<C1199f, AbstractC2610g<?>> f1741c;
    public final Object d;

    public static final class a extends Lambda implements InterfaceC2906a<J> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final J invoke() {
            j jVar = j.this;
            return jVar.f1740a.i(jVar.b).m();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.Map<ag.f, ? extends fg.g<?>> */
    /* JADX WARN: Multi-variable type inference failed */
    public j(yf.j jVar, C1196c fqName, Map<C1199f, ? extends AbstractC2610g<?>> map) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        this.f1740a = jVar;
        this.b = fqName;
        this.f1741c = map;
        this.d = Ag.a.v(We.g.b, new a());
    }

    @Override // Cf.c
    public final Map<C1199f, AbstractC2610g<?>> b() {
        return this.f1741c;
    }

    @Override // Cf.c
    public final C1196c c() {
        return this.b;
    }

    @Override // Cf.c
    public final U getSource() {
        return U.f1202v;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [We.f, java.lang.Object] */
    @Override // Cf.c
    public final AbstractC3250C getType() {
        Object value = this.d.getValue();
        kotlin.jvm.internal.l.e(value, "<get-type>(...)");
        return (AbstractC3250C) value;
    }
}
