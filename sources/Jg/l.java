package Jg;

import Eg.J;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes6.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4111a = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4112c = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public /* synthetic */ class a extends kotlin.jvm.internal.t {
        public final Object e() {
            return this.receiver.getClass().getSimpleName();
        }
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:5:0x000e */
    public final boolean b(l lVar, int i10) {
        while (true) {
            l lVarC = c();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            if (lVarC == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    lVarC = (l) obj;
                    if (!lVarC.f()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVarC);
                }
            }
            if (lVarC instanceof j) {
                return (((j) lVarC).d & i10) == 0 && lVarC.b(lVar, i10);
            }
            atomicReferenceFieldUpdater.set(lVar, lVarC);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f4111a;
            atomicReferenceFieldUpdater2.set(lVar, this);
            while (!atomicReferenceFieldUpdater2.compareAndSet(lVarC, this, lVar)) {
                if (atomicReferenceFieldUpdater2.get(lVarC) != this) {
                    break;
                }
            }
            lVar.d(this);
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        r6 = ((Jg.r) r6).f4122a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0041, code lost:
    
        if (r5.get(r4) == r3) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final l c() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            l lVar = (l) atomicReferenceFieldUpdater.get(this);
            l lVar2 = lVar;
            while (true) {
                l lVar3 = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f4111a;
                    Object obj = atomicReferenceFieldUpdater2.get(lVar2);
                    if (obj == this) {
                        if (lVar == lVar2) {
                            return lVar2;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, lVar, lVar2)) {
                            if (atomicReferenceFieldUpdater.get(this) != lVar) {
                                break;
                            }
                        }
                        return lVar2;
                    }
                    if (f()) {
                        return null;
                    }
                    if (!(obj instanceof r)) {
                        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        lVar3 = lVar2;
                        lVar2 = (l) obj;
                    } else {
                        if (lVar3 != null) {
                            break;
                        }
                        lVar2 = (l) atomicReferenceFieldUpdater.get(lVar2);
                    }
                }
                lVar2 = lVar3;
            }
        }
    }

    public final void d(l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            l lVar2 = (l) atomicReferenceFieldUpdater.get(lVar);
            if (f4111a.get(this) != lVar) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(lVar, lVar2, this)) {
                if (atomicReferenceFieldUpdater.get(lVar) != lVar2) {
                    break;
                }
            }
            if (f()) {
                lVar.c();
                return;
            }
            return;
        }
    }

    public final l e() {
        l lVar;
        Object obj = f4111a.get(this);
        r rVar = obj instanceof r ? (r) obj : null;
        if (rVar != null && (lVar = rVar.f4122a) != null) {
            return lVar;
        }
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (l) obj;
    }

    public boolean f() {
        return f4111a.get(this) instanceof r;
    }

    public String toString() {
        return new a(this, J.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + J.c(this);
    }
}
