package Gg;

import Eg.M0;
import af.InterfaceC1191h;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class m<E> extends Jg.u<m<E>> {
    public final c<E> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f3191f;

    public m(long j10, m<E> mVar, c<E> cVar, int i10) {
        super(j10, mVar, i10);
        this.e = cVar;
        this.f3191f = new AtomicReferenceArray(g.b * 2);
    }

    @Override // Jg.u
    public final int g() {
        return g.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x005b, code lost:
    
        n(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005e, code lost:
    
        if (r1 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0060, code lost:
    
        kotlin.jvm.internal.l.c(r4);
        r6 = r4.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0065, code lost:
    
        if (r6 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0067, code lost:
    
        Ag.d.d(r6, r0, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return;
     */
    @Override // Jg.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i10, InterfaceC1191h interfaceC1191h) {
        int i11 = g.b;
        boolean z4 = i10 >= i11;
        if (z4) {
            i10 -= i11;
        }
        Object obj = this.f3191f.get(i10 * 2);
        while (true) {
            Object objL = l(i10);
            boolean z7 = objL instanceof M0;
            c<E> cVar = this.e;
            if (z7 || (objL instanceof z)) {
                if (k(i10, objL, z4 ? g.f3177j : g.f3178k)) {
                    n(i10, null);
                    m(i10, !z4);
                    if (z4) {
                        kotlin.jvm.internal.l.c(cVar);
                        lf.l<E, We.s> lVar = cVar.b;
                        if (lVar != null) {
                            Ag.d.d(lVar, obj, interfaceC1191h);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                if (objL == g.f3177j || objL == g.f3178k) {
                    break;
                }
                if (objL != g.f3174g && objL != g.f3173f) {
                    if (objL == g.f3176i || objL == g.d || objL == g.f3179l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objL).toString());
                }
            }
        }
    }

    public final boolean k(int i10, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f3191f;
        int i11 = (i10 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i11, obj, obj2)) {
            if (atomicReferenceArray.get(i11) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object l(int i10) {
        return this.f3191f.get((i10 * 2) + 1);
    }

    public final void m(int i10, boolean z4) {
        if (z4) {
            c<E> cVar = this.e;
            kotlin.jvm.internal.l.c(cVar);
            cVar.G((this.f4123c * ((long) g.b)) + ((long) i10));
        }
        i();
    }

    public final void n(int i10, Object obj) {
        this.f3191f.set(i10 * 2, obj);
    }

    public final void o(int i10, Ja.a aVar) {
        this.f3191f.set((i10 * 2) + 1, aVar);
    }
}
