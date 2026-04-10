package Ig;

import Eg.InterfaceC0851o;
import Eg.p0;
import Eg.u0;
import Hg.InterfaceC0883f;
import Ig.p;
import af.C1192i;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1447d;

/* JADX INFO: loaded from: classes6.dex */
public final class o<T> extends AbstractC1446c implements InterfaceC0883f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0883f<T> f3775a;
    public final InterfaceC1191h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3776c;
    public InterfaceC1191h d;
    public InterfaceC1188e<? super We.s> e;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: Hg.f<? super T> */
    /* JADX WARN: Multi-variable type inference failed */
    public o(InterfaceC0883f<? super T> interfaceC0883f, InterfaceC1191h interfaceC1191h) {
        super(l.f3773a, C1192i.f10857a);
        this.f3775a = interfaceC0883f;
        this.b = interfaceC1191h;
        this.f3776c = ((Number) interfaceC1191h.fold(0, new n())).intValue();
    }

    public final Object a(InterfaceC1188e<? super We.s> interfaceC1188e, T t10) {
        InterfaceC1191h context = interfaceC1188e.getContext();
        p0 p0Var = (p0) context.get(p0.a.f2475a);
        if (p0Var != null && !p0Var.isActive()) {
            throw p0Var.t();
        }
        InterfaceC1191h interfaceC1191h = this.d;
        if (interfaceC1191h != context) {
            if (interfaceC1191h instanceof j) {
                throw new IllegalStateException(Cg.i.B("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((j) interfaceC1191h).b + ", but then emission attempt of value '" + t10 + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new lf.p() { // from class: Ig.q
                @Override // lf.p
                /* JADX INFO: renamed from: invoke */
                public final Object mo1invoke(Object obj, Object obj2) {
                    int i10;
                    int iIntValue = ((Integer) obj).intValue();
                    InterfaceC1191h.a aVar = (InterfaceC1191h.a) obj2;
                    InterfaceC1191h.b<?> key = aVar.getKey();
                    InterfaceC1191h.a aVar2 = this.f3779a.b.get(key);
                    if (key != p0.a.f2475a) {
                        i10 = aVar != aVar2 ? Integer.MIN_VALUE : iIntValue + 1;
                    } else {
                        p0 p0Var2 = (p0) aVar2;
                        p0 parent = (p0) aVar;
                        while (true) {
                            if (parent != null) {
                                if (parent == p0Var2 || !(parent instanceof Jg.t)) {
                                    break;
                                }
                                InterfaceC0851o interfaceC0851o = (InterfaceC0851o) u0.b.get((Jg.t) parent);
                                parent = interfaceC0851o != null ? interfaceC0851o.getParent() : null;
                            } else {
                                parent = null;
                                break;
                            }
                        }
                        if (parent != p0Var2) {
                            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + parent + ", expected child of " + p0Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                        }
                        if (p0Var2 != null) {
                            iIntValue++;
                        }
                        i10 = iIntValue;
                    }
                    return Integer.valueOf(i10);
                }
            })).intValue() != this.f3776c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.d = context;
        }
        this.e = interfaceC1188e;
        p.a aVar = p.f3777a;
        InterfaceC0883f<T> interfaceC0883f = this.f3775a;
        kotlin.jvm.internal.l.d(interfaceC0883f, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        aVar.getClass();
        Object objEmit = interfaceC0883f.emit(t10, this);
        if (!kotlin.jvm.internal.l.a(objEmit, EnumC1371a.f11494a)) {
            this.e = null;
        }
        return objEmit;
    }

    @Override // Hg.InterfaceC0883f
    public final Object emit(T t10, InterfaceC1188e<? super We.s> interfaceC1188e) {
        try {
            Object objA = a(interfaceC1188e, t10);
            return objA == EnumC1371a.f11494a ? objA : We.s.f9920a;
        } catch (Throwable th2) {
            this.d = new j(interfaceC1188e.getContext(), th2);
            throw th2;
        }
    }

    @Override // cf.AbstractC1444a, cf.InterfaceC1447d
    public final InterfaceC1447d getCallerFrame() {
        InterfaceC1188e<? super We.s> interfaceC1188e = this.e;
        if (interfaceC1188e instanceof InterfaceC1447d) {
            return (InterfaceC1447d) interfaceC1188e;
        }
        return null;
    }

    @Override // cf.AbstractC1446c, af.InterfaceC1188e
    public final InterfaceC1191h getContext() {
        InterfaceC1191h interfaceC1191h = this.d;
        return interfaceC1191h == null ? C1192i.f10857a : interfaceC1191h;
    }

    @Override // cf.AbstractC1444a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        Throwable thA = We.k.a(obj);
        if (thA != null) {
            this.d = new j(getContext(), thA);
        }
        InterfaceC1188e<? super We.s> interfaceC1188e = this.e;
        if (interfaceC1188e != null) {
            interfaceC1188e.resumeWith(obj);
        }
        return EnumC1371a.f11494a;
    }
}
