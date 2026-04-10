package Y6;

import b7.E;
import c7.c;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a[] f10281a;
    public final int b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final J6.n<Object> f10282a;
        public final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Class<?> f10283c;
        public final J6.i d;
        public final boolean e;

        public a(a aVar, E e, J6.n<Object> nVar) {
            this.b = aVar;
            this.f10282a = nVar;
            this.e = e.d;
            this.f10283c = e.b;
            this.d = e.f11420c;
        }
    }

    public m(b7.o<E, J6.n<Object>> oVar) {
        int size = oVar.f11446a.f11693a.size();
        int i10 = 8;
        while (i10 < (size <= 64 ? size + size : size + (size >> 2))) {
            i10 += i10;
        }
        this.b = i10 - 1;
        a[] aVarArr = new a[i10];
        for (Map.Entry entry : (c.e) oVar.f11446a.entrySet()) {
            E e = (E) entry.getKey();
            J6.n nVar = (J6.n) entry.getValue();
            int i11 = e.f11419a & this.b;
            aVarArr[i11] = new a(aVarArr[i11], e, nVar);
        }
        this.f10281a = aVarArr;
    }

    public final J6.n<Object> a(J6.i iVar) {
        a aVar = this.f10281a[(iVar.b - 1) & this.b];
        if (aVar == null) {
            return null;
        }
        if (!aVar.e && iVar.equals(aVar.d)) {
            return aVar.f10282a;
        }
        while (true) {
            aVar = aVar.b;
            if (aVar == null) {
                return null;
            }
            if (!aVar.e && iVar.equals(aVar.d)) {
                return aVar.f10282a;
            }
        }
    }

    public final J6.n<Object> b(Class<?> cls) {
        a aVar = this.f10281a[cls.getName().hashCode() & this.b];
        if (aVar == null) {
            return null;
        }
        if (aVar.f10283c == cls && !aVar.e) {
            return aVar.f10282a;
        }
        while (true) {
            aVar = aVar.b;
            if (aVar == null) {
                return null;
            }
            if (aVar.f10283c == cls && !aVar.e) {
                return aVar.f10282a;
            }
        }
    }
}
