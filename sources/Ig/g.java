package Ig;

import Hg.InterfaceC0883f;
import af.InterfaceC1188e;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
@InterfaceC1448e(c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", f = "ChannelFlow.kt", l = {148}, m = "invokeSuspend")
public final class g extends AbstractC1452i implements lf.p<InterfaceC0883f<Object>, InterfaceC1188e<? super We.s>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3770a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h<Object, Object> f3771c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h<Object, Object> hVar, InterfaceC1188e<? super g> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.f3771c = hVar;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        g gVar = new g(this.f3771c, interfaceC1188e);
        gVar.b = obj;
        return gVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke */
    public final Object mo1invoke(InterfaceC0883f<Object> interfaceC0883f, InterfaceC1188e<? super We.s> interfaceC1188e) {
        return ((g) create(interfaceC0883f, interfaceC1188e)).invokeSuspend(We.s.f9920a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type af.e to Ig.g for r3v6 'this'  af.e
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // cf.AbstractC1444a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            bf.a r0 = bf.EnumC1371a.f11494a
            int r1 = r3.f3770a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            We.l.b(r4)
            goto L30
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            We.l.b(r4)
            java.lang.Object r4 = r3.b
            Hg.f r4 = (Hg.InterfaceC0883f) r4
            r3.f3770a = r2
            Ig.h<java.lang.Object, java.lang.Object> r1 = r3.f3771c
            Ig.i r1 = (Ig.i) r1
            Hg.e<S> r1 = r1.d
            java.lang.Object r3 = r1.collect(r4, r3)
            if (r3 != r0) goto L2b
            goto L2d
        L2b:
            We.s r3 = We.s.f9920a
        L2d:
            if (r3 != r0) goto L30
            return r0
        L30:
            We.s r3 = We.s.f9920a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Ig.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
