package Nf;

import Bg.e;
import Bg.q;
import Bg.r;
import Bg.t;
import Bg.w;
import Bg.y;
import Cf.h;
import Rf.InterfaceC1047a;
import Xe.u;
import ag.C1196c;
import ag.C1199f;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;
import lf.l;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Cf.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f5862a;
    public final Rf.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5863c;
    public final qg.h<InterfaceC1047a, Cf.c> d;

    public static final class a extends Lambda implements l<InterfaceC1047a, Cf.c> {
        public a() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Cf.c invoke(InterfaceC1047a interfaceC1047a) {
            InterfaceC1047a annotation = interfaceC1047a;
            kotlin.jvm.internal.l.f(annotation, "annotation");
            C1199f c1199f = Lf.c.f4973a;
            e eVar = e.this;
            return Lf.c.b(eVar.f5862a, annotation, eVar.f5863c);
        }
    }

    public e(g c6, Rf.d annotationOwner, boolean z4) {
        kotlin.jvm.internal.l.f(c6, "c");
        kotlin.jvm.internal.l.f(annotationOwner, "annotationOwner");
        this.f5862a = c6;
        this.b = annotationOwner;
        this.f5863c = z4;
        this.d = c6.f5867a.f5840a.b(new a());
    }

    @Override // Cf.h
    public final Cf.c a(C1196c fqName) {
        Cf.c cVarInvoke;
        kotlin.jvm.internal.l.f(fqName, "fqName");
        Rf.d dVar = this.b;
        InterfaceC1047a interfaceC1047aA = dVar.a(fqName);
        if (interfaceC1047aA != null && (cVarInvoke = this.d.invoke(interfaceC1047aA)) != null) {
            return cVarInvoke;
        }
        C1199f c1199f = Lf.c.f4973a;
        return Lf.c.a(fqName, dVar, this.f5862a);
    }

    @Override // Cf.h
    public final boolean e(C1196c c1196c) {
        return h.b.b(this, c1196c);
    }

    @Override // Cf.h
    public final boolean isEmpty() {
        return this.b.getAnnotations().isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<Cf.c> iterator() {
        Rf.d dVar = this.b;
        y yVarI = w.I(u.N(dVar.getAnnotations()), this.d);
        C1199f c1199f = Lf.c.f4973a;
        return new e.a(w.F(q.z(Xe.k.B(new Bg.h[]{yVarI, new r(Lf.c.a(m.a.f30493m, dVar, this.f5862a), 0)})), new t(0)));
    }
}
