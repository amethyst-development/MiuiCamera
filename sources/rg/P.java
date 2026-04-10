package rg;

import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class P extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bf.Z f27985a;
    public final Object b;

    public static final class a extends Lambda implements InterfaceC2906a<AbstractC3250C> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final AbstractC3250C invoke() {
            return Ag.c.A(P.this.f27985a);
        }
    }

    public P(Bf.Z typeParameter) {
        kotlin.jvm.internal.l.f(typeParameter, "typeParameter");
        this.f27985a = typeParameter;
        this.b = Ag.a.v(We.g.b, new a());
    }

    @Override // rg.f0
    public final boolean a() {
        return true;
    }

    @Override // rg.f0
    public final int b() {
        return 3;
    }

    @Override // rg.f0
    public final f0 c(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // rg.f0
    public final AbstractC3250C getType() {
        return (AbstractC3250C) this.b.getValue();
    }
}
