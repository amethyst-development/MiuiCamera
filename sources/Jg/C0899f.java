package Jg;

import Eg.AbstractC0830d0;
import Eg.C0856u;
import Eg.G0;
import Eg.J;
import Eg.U;
import Xe.C1128h;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import cf.InterfaceC1447d;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: Jg.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0899f<T> extends U<T> implements InterfaceC1447d, InterfaceC1188e<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4100h = AtomicReferenceFieldUpdater.newUpdater(C0899f.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final Eg.C d;
    public final InterfaceC1188e<T> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f4102g;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: af.e<? super T> */
    /* JADX WARN: Multi-variable type inference failed */
    public C0899f(Eg.C c6, InterfaceC1188e<? super T> interfaceC1188e) {
        super(-1);
        this.d = c6;
        this.e = interfaceC1188e;
        this.f4101f = g.f4103a;
        this.f4102g = A.b(interfaceC1188e.getContext());
    }

    @Override // Eg.U
    public final InterfaceC1188e<T> c() {
        return this;
    }

    @Override // cf.InterfaceC1447d
    public final InterfaceC1447d getCallerFrame() {
        InterfaceC1188e<T> interfaceC1188e = this.e;
        if (interfaceC1188e instanceof InterfaceC1447d) {
            return (InterfaceC1447d) interfaceC1188e;
        }
        return null;
    }

    @Override // af.InterfaceC1188e
    public final InterfaceC1191h getContext() {
        return this.e.getContext();
    }

    @Override // Eg.U
    public final Object i() {
        Object obj = this.f4101f;
        this.f4101f = g.f4103a;
        return obj;
    }

    @Override // af.InterfaceC1188e
    public final void resumeWith(Object obj) {
        Throwable thA = We.k.a(obj);
        Object c0856u = thA == null ? obj : new C0856u(thA, false);
        InterfaceC1188e<T> interfaceC1188e = this.e;
        InterfaceC1191h context = interfaceC1188e.getContext();
        Eg.C c6 = this.d;
        if (c6.isDispatchNeeded(context)) {
            this.f4101f = c0856u;
            this.f2439c = 0;
            c6.dispatch(interfaceC1188e.getContext(), this);
            return;
        }
        AbstractC0830d0 abstractC0830d0A = G0.a();
        if (abstractC0830d0A.f2452a >= IjkMediaMeta.AV_CH_WIDE_RIGHT) {
            this.f4101f = c0856u;
            this.f2439c = 0;
            C1128h<U<?>> c1128h = abstractC0830d0A.f2453c;
            if (c1128h == null) {
                c1128h = new C1128h<>();
                abstractC0830d0A.f2453c = c1128h;
            }
            c1128h.addLast(this);
            return;
        }
        abstractC0830d0A.n(true);
        try {
            InterfaceC1191h context2 = interfaceC1188e.getContext();
            Object objC = A.c(context2, this.f4102g);
            try {
                interfaceC1188e.resumeWith(obj);
                We.s sVar = We.s.f9920a;
                while (abstractC0830d0A.q()) {
                }
            } finally {
                A.a(context2, objC);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + J.i(this.e) + ']';
    }
}
