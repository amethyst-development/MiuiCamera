package te;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ie.C2772a;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import ke.c;
import le.EnumC2904a;
import le.EnumC2905b;
import ue.C3422a;
import ue.b;

/* JADX INFO: renamed from: te.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3383a implements C3422a.InterfaceC0410a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3422a f28539a;

    public AbstractC3383a() {
        C3422a c3422a = new C3422a();
        this.f28539a = c3422a;
        c3422a.b = this;
    }

    public final void f(@NonNull C2772a c2772a, int i10, int i11, @NonNull Map<String, List<String>> map) {
        C3422a c3422a = this.f28539a;
        b<C3422a.b> bVar = c3422a.f28832a;
        c2772a.k();
        C3422a.b bVar2 = (C3422a.b) bVar.a(c2772a);
        if (bVar2 == null) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        if (bool.equals(bVar2.f28834c) && bool.equals(bVar2.d)) {
            bVar2.d = Boolean.FALSE;
        }
        AbstractC3383a abstractC3383a = c3422a.b;
        if (abstractC3383a != null) {
            bVar2.e.get();
            abstractC3383a.b(c2772a);
        }
    }

    public final void g(@NonNull C2772a c2772a, @NonNull c cVar, @NonNull EnumC2905b enumC2905b) {
        AbstractC3383a abstractC3383a;
        C3422a c3422a = this.f28539a;
        C3422a.b bVar = (C3422a.b) c3422a.f28832a.a(c2772a);
        if (bVar == null) {
            return;
        }
        bVar.a(cVar);
        if (bVar.b.booleanValue() && (abstractC3383a = c3422a.b) != null) {
            abstractC3383a.a(c2772a);
        }
        Boolean bool = Boolean.TRUE;
        bVar.b = bool;
        bVar.f28834c = Boolean.FALSE;
        bVar.d = bool;
    }

    public final void h(@NonNull C2772a c2772a, @NonNull c cVar) {
        C3422a.b bVar = (C3422a.b) this.f28539a.f28832a.a(c2772a);
        if (bVar == null) {
            return;
        }
        bVar.a(cVar);
        Boolean bool = Boolean.TRUE;
        bVar.b = bool;
        bVar.f28834c = bool;
        bVar.d = bool;
    }

    public final void i(@NonNull C2772a c2772a, int i10, long j10) {
        C3422a c3422a = this.f28539a;
        c3422a.getClass();
        c2772a.k();
        C3422a.b bVar = (C3422a.b) c3422a.f28832a.a(c2772a);
        if (bVar == null) {
            return;
        }
        AtomicLong atomicLong = bVar.e;
        atomicLong.addAndGet(j10);
        AbstractC3383a abstractC3383a = c3422a.b;
        if (abstractC3383a != null) {
            abstractC3383a.e(c2772a, atomicLong.get());
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x002e */
    /* JADX DEBUG: Type inference failed for r3v1. Raw type applied. Possible types: android.util.SparseArray<T extends ue.b$a>, android.util.SparseArray */
    /* JADX DEBUG: Type inference failed for r4v0. Raw type applied. Possible types: android.util.SparseArray<T extends ue.b$a>, android.util.SparseArray */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7, types: [ue.a$b] */
    public final void j(@NonNull C2772a c2772a, @NonNull EnumC2904a enumC2904a, @Nullable IOException iOException) {
        ?? bVar;
        C3422a c3422a = this.f28539a;
        b<C3422a.b> bVar2 = c3422a.f28832a;
        c cVarK = c2772a.k();
        bVar2.getClass();
        int i10 = c2772a.b;
        synchronized (bVar2) {
            try {
                if (bVar2.f28835a == null || bVar2.f28835a.f28833a != i10) {
                    b.a aVar = (b.a) bVar2.b.get(i10);
                    bVar2.b.remove(i10);
                    bVar = aVar;
                } else {
                    C3422a.b bVar3 = bVar2.f28835a;
                    bVar2.f28835a = null;
                    bVar = bVar3;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bVar == 0) {
            bVar2.f28836c.getClass();
            bVar = new C3422a.b(i10);
            if (cVarK != null) {
                bVar.a(cVarK);
            }
        }
        AbstractC3383a abstractC3383a = c3422a.b;
        if (abstractC3383a != null) {
            abstractC3383a.d(c2772a, enumC2904a, iOException);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void k(@NonNull C2772a c2772a) {
        C3422a c3422a = this.f28539a;
        b<C3422a.b> bVar = c3422a.f28832a;
        C3422a c3422a2 = bVar.f28836c;
        int i10 = c2772a.b;
        c3422a2.getClass();
        C3422a.b bVar2 = new C3422a.b(i10);
        synchronized (bVar) {
            if (bVar.f28835a == null) {
                bVar.f28835a = bVar2;
            } else {
                bVar.b.put(c2772a.b, bVar2);
            }
        }
        AbstractC3383a abstractC3383a = c3422a.b;
        if (abstractC3383a != null) {
            abstractC3383a.c(c2772a);
        }
    }
}
