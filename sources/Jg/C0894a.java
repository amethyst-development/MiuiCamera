package Jg;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Jg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0894a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ja.a f4095a = new Ja.a("CLOSED", 1);

    public static final <S extends u<S>> Object a(S s9, long j10, lf.p<? super Long, ? super S, ? extends S> pVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (s9.f4123c >= j10 && !s9.d()) {
                return s9;
            }
            Object obj = AbstractC0895b.f4096a.get(s9);
            Ja.a aVar = f4095a;
            if (obj == aVar) {
                return aVar;
            }
            S sMo1invoke = (S) ((AbstractC0895b) obj);
            if (sMo1invoke == null) {
                sMo1invoke = pVar.mo1invoke(Long.valueOf(s9.f4123c + 1), s9);
                do {
                    atomicReferenceFieldUpdater = AbstractC0895b.f4096a;
                    if (atomicReferenceFieldUpdater.compareAndSet(s9, null, sMo1invoke)) {
                        if (s9.d()) {
                            s9.e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(s9) == null);
            }
            s9 = (Object) sMo1invoke;
        }
    }
}
