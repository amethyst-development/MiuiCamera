package b7;

import A.B2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f11453a;
    public a<T> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a<T> f11454c;
    public int d;

    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f11455a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a<T> f11456c;

        public a(T t10, int i10) {
            this.f11455a = t10;
            this.b = i10;
        }
    }

    public abstract T a(int i10);

    public final Object b(int i10, Object obj) {
        a<T> aVar = new a<>(obj, i10);
        if (this.b == null) {
            this.f11454c = aVar;
            this.b = aVar;
        } else {
            a<T> aVar2 = this.f11454c;
            if (aVar2.f11456c != null) {
                throw new IllegalStateException();
            }
            aVar2.f11456c = aVar;
            this.f11454c = aVar;
        }
        this.d += i10;
        return a(i10 < 16384 ? i10 + i10 : i10 + (i10 >> 2));
    }

    public final Object c(int i10, Object obj) {
        int i11 = this.d + i10;
        T tA = a(i11);
        int i12 = 0;
        for (a<T> aVar = this.b; aVar != null; aVar = aVar.f11456c) {
            T t10 = aVar.f11455a;
            int i13 = aVar.b;
            System.arraycopy(t10, 0, tA, i12, i13);
            i12 += i13;
        }
        System.arraycopy(obj, 0, tA, i12, i10);
        int i14 = i12 + i10;
        if (i14 == i11) {
            return tA;
        }
        throw new IllegalStateException(B2.e(i11, i14, "Should have gotten ", " entries, got "));
    }

    public final T d() {
        a<T> aVar = this.f11454c;
        if (aVar != null) {
            this.f11453a = aVar.f11455a;
        }
        this.f11454c = null;
        this.b = null;
        this.d = 0;
        T t10 = this.f11453a;
        return t10 == null ? a(12) : t10;
    }
}
