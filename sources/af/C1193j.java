package af;

import We.k;
import bf.EnumC1371a;
import cf.InterfaceC1447d;
import com.xiaomi.onetrack.api.al;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: af.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1193j<T> implements InterfaceC1188e<T>, InterfaceC1447d {
    public static final AtomicReferenceFieldUpdater<C1193j<?>, Object> b = AtomicReferenceFieldUpdater.newUpdater(C1193j.class, Object.class, al.f19774N);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1188e<T> f10858a;
    private volatile Object result;

    public C1193j() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: af.e<? super T> */
    /* JADX WARN: Multi-variable type inference failed */
    public C1193j(InterfaceC1188e<? super T> interfaceC1188e) {
        EnumC1371a enumC1371a = EnumC1371a.b;
        this.f10858a = interfaceC1188e;
        this.result = enumC1371a;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        EnumC1371a enumC1371a = EnumC1371a.b;
        if (obj == enumC1371a) {
            AtomicReferenceFieldUpdater<C1193j<?>, Object> atomicReferenceFieldUpdater = b;
            EnumC1371a enumC1371a2 = EnumC1371a.f11494a;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC1371a, enumC1371a2)) {
                if (atomicReferenceFieldUpdater.get(this) != enumC1371a) {
                    obj = this.result;
                }
            }
            return EnumC1371a.f11494a;
        }
        if (obj == EnumC1371a.f11495c) {
            return EnumC1371a.f11494a;
        }
        if (obj instanceof k.a) {
            throw ((k.a) obj).f9912a;
        }
        return obj;
    }

    @Override // cf.InterfaceC1447d
    public final InterfaceC1447d getCallerFrame() {
        InterfaceC1188e<T> interfaceC1188e = this.f10858a;
        if (interfaceC1188e instanceof InterfaceC1447d) {
            return (InterfaceC1447d) interfaceC1188e;
        }
        return null;
    }

    @Override // af.InterfaceC1188e
    public final InterfaceC1191h getContext() {
        return this.f10858a.getContext();
    }

    @Override // af.InterfaceC1188e
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            EnumC1371a enumC1371a = EnumC1371a.b;
            if (obj2 == enumC1371a) {
                AtomicReferenceFieldUpdater<C1193j<?>, Object> atomicReferenceFieldUpdater = b;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC1371a, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != enumC1371a) {
                        break;
                    }
                }
                return;
            }
            EnumC1371a enumC1371a2 = EnumC1371a.f11494a;
            if (obj2 != enumC1371a2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater<C1193j<?>, Object> atomicReferenceFieldUpdater2 = b;
            EnumC1371a enumC1371a3 = EnumC1371a.f11495c;
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, enumC1371a2, enumC1371a3)) {
                if (atomicReferenceFieldUpdater2.get(this) != enumC1371a2) {
                    break;
                }
            }
            this.f10858a.resumeWith(obj);
            return;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.f10858a;
    }
}
