package b7;

import c7.c;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class o<K, V> implements p<K, V>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient c7.c<K, V> f11446a;

    public o(int i10, int i11) {
        c.b bVar = new c.b();
        bVar.f11706c = -1L;
        bVar.b = 16;
        bVar.f11705a = 16;
        boolean z4 = i10 >= 0;
        int i12 = c7.c.f11691o;
        if (!z4) {
            throw new IllegalArgumentException();
        }
        bVar.b = i10;
        long j10 = i11;
        if (j10 < 0) {
            throw new IllegalArgumentException();
        }
        bVar.f11706c = j10;
        bVar.f11705a = 4;
        if (j10 < 0) {
            throw new IllegalStateException();
        }
        this.f11446a = new c7.c<>(bVar);
    }

    @Override // b7.p
    public final Object a(Object obj, J6.i iVar) {
        return this.f11446a.g(obj, iVar, true);
    }

    @Override // b7.p
    public final V get(Object obj) {
        return this.f11446a.get(obj);
    }
}
