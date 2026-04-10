package Ig;

import Hg.InterfaceC0883f;
import Jg.A;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
public final class t<T> implements InterfaceC0883f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1191h f3782a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f3783c;

    @InterfaceC1448e(c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", f = "ChannelFlow.kt", l = {208}, m = "invokeSuspend")
    public static final class a extends AbstractC1452i implements lf.p<T, InterfaceC1188e<? super We.s>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3784a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC0883f<T> f3785c;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: Hg.f<? super T> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC0883f<? super T> interfaceC0883f, InterfaceC1188e<? super a> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.f3785c = interfaceC0883f;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            a aVar = new a(this.f3785c, interfaceC1188e);
            aVar.b = obj;
            return aVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(Object obj, InterfaceC1188e<? super We.s> interfaceC1188e) {
            return ((a) create(obj, interfaceC1188e)).invokeSuspend(We.s.f9920a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type af.e to Ig.t$a for r3v4 'this'  af.e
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
                int r1 = r3.f3784a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                We.l.b(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                We.l.b(r4)
                java.lang.Object r4 = r3.b
                r3.f3784a = r2
                Hg.f<T> r1 = r3.f3785c
                java.lang.Object r3 = r1.emit(r4, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                We.s r3 = We.s.f9920a
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: Ig.t.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public t(InterfaceC0883f<? super T> interfaceC0883f, InterfaceC1191h interfaceC1191h) {
        this.f3782a = interfaceC1191h;
        this.b = A.b(interfaceC1191h);
        this.f3783c = new a(interfaceC0883f, null);
    }

    @Override // Hg.InterfaceC0883f
    public final Object emit(T t10, InterfaceC1188e<? super We.s> interfaceC1188e) {
        Object objQ = Ti.b.q(this.f3782a, t10, this.b, this.f3783c, interfaceC1188e);
        return objQ == EnumC1371a.f11494a ? objQ : We.s.f9920a;
    }
}
