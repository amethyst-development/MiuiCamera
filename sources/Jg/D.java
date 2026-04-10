package Jg;

import Eg.AbstractC0832e0;
import Jg.E;
import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes6.dex */
public class D<T extends E & Comparable<? super T>> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(D.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T[] f4092a;

    public final void a(AbstractC0832e0.c cVar) {
        cVar.b((AbstractC0832e0.d) this);
        T[] tArr = this.f4092a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (tArr == null) {
            tArr = (T[]) new E[4];
            this.f4092a = tArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= tArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(tArr, atomicIntegerFieldUpdater.get(this) * 2);
            kotlin.jvm.internal.l.e(objArrCopyOf, "copyOf(...)");
            tArr = (T[]) ((E[]) objArrCopyOf);
            this.f4092a = tArr;
        }
        int i10 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i10 + 1);
        tArr[i10] = cVar;
        cVar.b = i10;
        c(i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final T b(int i10) {
        T[] tArr = this.f4092a;
        kotlin.jvm.internal.l.c(tArr);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i10 < atomicIntegerFieldUpdater.get(this)) {
            d(i10, atomicIntegerFieldUpdater.get(this));
            int i11 = (i10 - 1) / 2;
            if (i10 > 0) {
                T t10 = tArr[i10];
                kotlin.jvm.internal.l.c(t10);
                T t11 = tArr[i11];
                kotlin.jvm.internal.l.c(t11);
                if (((Comparable) t10).compareTo(t11) < 0) {
                    d(i10, i11);
                    c(i11);
                } else {
                    while (true) {
                        int i12 = i10 * 2;
                        int i13 = i12 + 1;
                        if (i13 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        T[] tArr2 = this.f4092a;
                        kotlin.jvm.internal.l.c(tArr2);
                        int i14 = i12 + 2;
                        if (i14 < atomicIntegerFieldUpdater.get(this)) {
                            T t12 = tArr2[i14];
                            kotlin.jvm.internal.l.c(t12);
                            T t13 = tArr2[i13];
                            kotlin.jvm.internal.l.c(t13);
                            if (((Comparable) t12).compareTo(t13) >= 0) {
                                i14 = i13;
                            }
                            T t14 = tArr2[i10];
                            kotlin.jvm.internal.l.c(t14);
                            T t15 = tArr2[i14];
                            kotlin.jvm.internal.l.c(t15);
                            if (((Comparable) t14).compareTo(t15) <= 0) {
                                break;
                            }
                            d(i10, i14);
                            i10 = i14;
                        }
                    }
                }
            }
        }
        T t16 = tArr[atomicIntegerFieldUpdater.get(this)];
        kotlin.jvm.internal.l.c(t16);
        t16.b(null);
        t16.setIndex(-1);
        tArr[atomicIntegerFieldUpdater.get(this)] = null;
        return t16;
    }

    public final void c(int i10) {
        while (i10 > 0) {
            T[] tArr = this.f4092a;
            kotlin.jvm.internal.l.c(tArr);
            int i11 = (i10 - 1) / 2;
            T t10 = tArr[i11];
            kotlin.jvm.internal.l.c(t10);
            T t11 = tArr[i10];
            kotlin.jvm.internal.l.c(t11);
            if (((Comparable) t10).compareTo(t11) <= 0) {
                return;
            }
            d(i10, i11);
            i10 = i11;
        }
    }

    public final void d(int i10, int i11) {
        T[] tArr = this.f4092a;
        kotlin.jvm.internal.l.c(tArr);
        T t10 = tArr[i11];
        kotlin.jvm.internal.l.c(t10);
        T t11 = tArr[i10];
        kotlin.jvm.internal.l.c(t11);
        tArr[i10] = t10;
        tArr[i11] = t11;
        t10.setIndex(i10);
        t11.setIndex(i11);
    }
}
