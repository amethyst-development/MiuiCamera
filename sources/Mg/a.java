package Mg;

import Eg.InterfaceC0837h;
import Eg.InterfaceC0839i;
import Eg.M0;
import Jg.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a<R> implements InterfaceC0837h, b, M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5572a = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "state$volatile");
    private volatile /* synthetic */ Object state$volatile;

    /* JADX INFO: renamed from: Mg.a$a, reason: collision with other inner class name */
    public final class C0076a {
    }

    @Override // Eg.InterfaceC0837h
    public final void a(Throwable th2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5572a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == c.b) {
                return;
            }
            Ja.a aVar = c.f5574c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, aVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            return;
        }
    }

    @Override // Eg.M0
    public final void b(u<?> uVar, int i10) {
    }

    @Override // Mg.b
    public final boolean c(Object obj, Object obj2) {
        return d(obj) == 0;
    }

    public final int d(Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5572a;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof InterfaceC0839i)) {
                if (l.a(obj2, c.b) || (obj2 instanceof C0076a)) {
                    return 3;
                }
                if (l.a(obj2, c.f5574c)) {
                    return 2;
                }
                if (l.a(obj2, c.f5573a)) {
                    List listQ = Bg.l.q(obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, listQ)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    return 1;
                }
                if (!(obj2 instanceof List)) {
                    throw new IllegalStateException(("Unexpected state: " + obj2).toString());
                }
                ArrayList arrayListG0 = Xe.u.g0(obj, (Collection) obj2);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, arrayListG0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return 1;
            }
        }
    }
}
