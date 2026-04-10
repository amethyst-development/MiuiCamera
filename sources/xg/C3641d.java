package xg;

import Xe.AbstractC1122b;
import java.util.Arrays;
import java.util.Iterator;
import rg.W;

/* JADX INFO: renamed from: xg.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3641d<T> extends AbstractC3640c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f30156a;
    public int b;

    /* JADX INFO: renamed from: xg.d$a */
    public static final class a extends AbstractC1122b<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30157c = -1;
        public final /* synthetic */ C3641d<T> d;

        public a(C3641d<T> c3641d) {
            this.d = c3641d;
        }

        @Override // Xe.AbstractC1122b
        public final void c() {
            int i10;
            Object[] objArr;
            do {
                i10 = this.f30157c + 1;
                this.f30157c = i10;
                objArr = this.d.f30156a;
                if (i10 >= objArr.length) {
                    break;
                }
            } while (objArr[i10] == null);
            if (i10 >= objArr.length) {
                this.f10152a = 2;
                return;
            }
            T t10 = (T) objArr[i10];
            kotlin.jvm.internal.l.d(t10, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            this.b = t10;
            this.f10152a = 1;
        }
    }

    @Override // xg.AbstractC3640c
    public final int c() {
        return this.b;
    }

    @Override // xg.AbstractC3640c
    public final void d(int i10, W value) {
        kotlin.jvm.internal.l.f(value, "value");
        Object[] objArr = this.f30156a;
        if (objArr.length <= i10) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length * 2);
            kotlin.jvm.internal.l.e(objArrCopyOf, "copyOf(this, newSize)");
            this.f30156a = objArrCopyOf;
        }
        Object[] objArr2 = this.f30156a;
        if (objArr2[i10] == null) {
            this.b++;
        }
        objArr2[i10] = value;
    }

    @Override // xg.AbstractC3640c
    public final T get(int i10) {
        return (T) Xe.k.J(i10, this.f30156a);
    }

    @Override // xg.AbstractC3640c, java.lang.Iterable
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
