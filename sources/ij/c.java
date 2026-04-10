package ij;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a<T>[] f22813a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22814c;
    public int d;

    public static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f22815a;
        public WeakReference b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a<T> f22816c;

        public a(long j10, WeakReference weakReference, a aVar) {
            this.f22815a = j10;
            this.b = weakReference;
            this.f22816c = aVar;
        }
    }

    public final T a(long j10) {
        for (a<T> aVar = this.f22813a[((((int) (j10 >>> 32)) ^ ((int) j10)) & Integer.MAX_VALUE) % this.b]; aVar != null; aVar = aVar.f22816c) {
            if (aVar.f22815a == j10) {
                return (T) aVar.b;
            }
        }
        return null;
    }

    public final void b(long j10, WeakReference weakReference) {
        int i10 = ((((int) (j10 >>> 32)) ^ ((int) j10)) & Integer.MAX_VALUE) % this.b;
        a<T> aVar = this.f22813a[i10];
        for (a<T> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f22816c) {
            if (aVar2.f22815a == j10) {
                aVar2.b = weakReference;
                return;
            }
        }
        this.f22813a[i10] = new a<>(j10, weakReference, aVar);
        int i11 = this.d + 1;
        this.d = i11;
        if (i11 > this.f22814c) {
            c(this.b * 2);
        }
    }

    public final void c(int i10) {
        a<T>[] aVarArr = new a[i10];
        int length = this.f22813a.length;
        for (int i11 = 0; i11 < length; i11++) {
            a<T> aVar = this.f22813a[i11];
            while (aVar != null) {
                long j10 = aVar.f22815a;
                int i12 = ((((int) (j10 >>> 32)) ^ ((int) j10)) & Integer.MAX_VALUE) % i10;
                a<T> aVar2 = aVar.f22816c;
                aVar.f22816c = aVarArr[i12];
                aVarArr[i12] = aVar;
                aVar = aVar2;
            }
        }
        this.f22813a = aVarArr;
        this.b = i10;
        this.f22814c = (i10 * 4) / 3;
    }
}
