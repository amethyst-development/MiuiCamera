package W6;

import J6.A;
import J6.C;
import J6.m;
import J6.v;
import M6.l;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import miuix.animation.internal.AnimTask;
import z6.AbstractC3742c;
import z6.AbstractC3745f;
import z6.C3743d;
import z6.InterfaceC3753n;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final J6.v f9816a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Iterator<?>[] f9817a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9818c;

        public final void a(Iterator<?> it) {
            int i10 = this.b;
            int i11 = this.f9818c;
            if (i10 < i11) {
                Iterator<?>[] itArr = this.f9817a;
                this.b = i10 + 1;
                itArr[i10] = it;
                return;
            }
            if (this.f9817a == null) {
                this.f9818c = 10;
                this.f9817a = new Iterator[10];
            } else {
                int iMin = Math.min(AnimTask.MAX_MAIN_THREAD_TASK_SIZE, Math.max(20, i11 >> 1)) + i11;
                this.f9818c = iMin;
                this.f9817a = (Iterator[]) Arrays.copyOf(this.f9817a, iMin);
            }
            Iterator<?>[] itArr2 = this.f9817a;
            int i12 = this.b;
            this.b = i12 + 1;
            itArr2[i12] = it;
        }
    }

    public static class b extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final W6.b f9819a;
        public C b;

        public b(W6.b bVar) {
            this.f9819a = bVar;
        }

        @Override // J6.m
        public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
            this.b = c6;
            W6.b bVar = this.f9819a;
            if (bVar instanceof s) {
                ((s) bVar).b.size();
                abstractC3745f.N(this);
                g(abstractC3745f, new a(), bVar.s());
            } else {
                if (!(bVar instanceof W6.a)) {
                    bVar.f(abstractC3745f, c6);
                    return;
                }
                bVar.size();
                abstractC3745f.K(this);
                g(abstractC3745f, new a(), ((W6.a) bVar).b.iterator());
            }
        }

        public final void g(AbstractC3745f abstractC3745f, a aVar, Iterator<?> it) throws IOException {
            J6.l lVar;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) next;
                        abstractC3745f.r((String) entry.getKey());
                        lVar = (J6.l) entry.getValue();
                    } else {
                        lVar = (J6.l) next;
                    }
                    if (lVar instanceof s) {
                        aVar.a(it);
                        it = lVar.s();
                        ((s) lVar).b.size();
                        abstractC3745f.N(lVar);
                    } else if (lVar instanceof W6.a) {
                        aVar.a(it);
                        it = ((W6.a) lVar).b.iterator();
                        lVar.size();
                        abstractC3745f.K(lVar);
                    } else {
                        lVar.f(abstractC3745f, this.b);
                    }
                } else {
                    if (abstractC3745f.g().d()) {
                        abstractC3745f.p();
                    } else {
                        abstractC3745f.q();
                    }
                    int i10 = aVar.b;
                    if (i10 == 0) {
                        it = null;
                    } else {
                        Iterator<?>[] itArr = aVar.f9817a;
                        int i11 = i10 - 1;
                        aVar.b = i11;
                        it = itArr[i11];
                    }
                    if (it == null) {
                        return;
                    }
                }
            }
        }
    }

    static {
        T6.a aVar = new T6.a(new C3743d(null));
        f9816a = new J6.v(aVar, aVar.d);
        A a10 = aVar.d;
        new J6.v(aVar, a10);
        InterfaceC3753n interfaceC3753n = a10.f3906l;
        v.a aVar2 = v.a.b;
        if (interfaceC3753n == null) {
            interfaceC3753n = J6.v.f4029f;
        }
        if (aVar2 != (interfaceC3753n == null ? aVar2 : new v.a(interfaceC3753n))) {
        }
        J6.i iVarK = aVar.b.k(J6.l.class);
        J6.f fVar = aVar.f4025g;
        new J6.u();
        M6.l lVar = aVar.f4026h;
        ConcurrentHashMap<J6.i, J6.j<Object>> concurrentHashMap = aVar.f4028j;
        fVar.getClass();
        fVar.r(J6.h.UNWRAP_ROOT_VALUE);
        if (iVarK != null && fVar.r(J6.h.EAGER_DESERIALIZER_FETCH) && concurrentHashMap.get(iVarK) == null) {
            try {
                l.a aVar3 = (l.a) lVar;
                aVar3.getClass();
                J6.j<Object> jVarT = new l.a(aVar3, fVar).t(iVarK);
                if (jVarT != null) {
                    concurrentHashMap.put(iVarK, jVarT);
                }
            } catch (AbstractC3742c unused) {
            }
        }
    }
}
