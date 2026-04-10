package Eg;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Eg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0827c<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(C0827c.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M<T>[] f2446a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* JADX INFO: renamed from: Eg.c$a */
    public final class a extends t0 {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f2447h = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;
        public final C0843k e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Z f2448f;

        public a(C0843k c0843k) {
            this.e = c0843k;
        }

        @Override // Eg.t0
        public final boolean h() {
            return false;
        }

        @Override // Eg.t0
        public final void i(Throwable th2) {
            C0843k c0843k = this.e;
            if (th2 != null) {
                c0843k.getClass();
                Ja.a aVarD = c0843k.D(new C0856u(th2, false), null);
                if (aVarD != null) {
                    c0843k.o(aVarD);
                    b bVar = (b) f2447h.get(this);
                    if (bVar != null) {
                        bVar.b();
                        return;
                    }
                    return;
                }
                return;
            }
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C0827c.b;
            C0827c<T> c0827c = C0827c.this;
            if (atomicIntegerFieldUpdater.decrementAndGet(c0827c) == 0) {
                M<T>[] mArr = c0827c.f2446a;
                ArrayList arrayList = new ArrayList(mArr.length);
                for (M<T> m4 : mArr) {
                    arrayList.add(m4.b());
                }
                c0843k.resumeWith(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: Eg.c$b */
    public final class b implements InterfaceC0837h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0827c<T>.a[] f2450a;

        public b(a[] aVarArr) {
            this.f2450a = aVarArr;
        }

        @Override // Eg.InterfaceC0837h
        public final void a(Throwable th2) {
            b();
        }

        public final void b() {
            for (C0827c<T>.a aVar : this.f2450a) {
                Z z4 = aVar.f2448f;
                if (z4 == null) {
                    kotlin.jvm.internal.l.n("handle");
                    throw null;
                }
                z4.dispose();
            }
        }

        public final String toString() {
            return "DisposeHandlersOnCancel[" + this.f2450a + ']';
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: Eg.M<? extends T>[] */
    /* JADX WARN: Multi-variable type inference failed */
    public C0827c(M<? extends T>[] mArr) {
        this.f2446a = mArr;
        this.notCompletedCount$volatile = mArr.length;
    }
}
