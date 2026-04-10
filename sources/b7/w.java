package b7;

import A.B2;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K.a f11451a;
    public K.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11452c;
    public Object[] d;

    public final void a(Object obj, Object[] objArr, int i10, int i11) {
        int i12 = 0;
        for (K.a aVar = this.f11451a; aVar != null; aVar = (K.a) aVar.b) {
            Object[] objArr2 = (Object[]) aVar.f4176a;
            int length = objArr2.length;
            System.arraycopy(objArr2, 0, obj, i12, length);
            i12 += length;
        }
        System.arraycopy(objArr, 0, obj, i12, i11);
        int i13 = i12 + i11;
        if (i13 != i10) {
            throw new IllegalStateException(B2.e(i10, i13, "Should have gotten ", " entries, got "));
        }
    }

    public final void b() {
        K.a aVar = this.b;
        if (aVar != null) {
            this.d = (Object[]) aVar.f4176a;
        }
        this.b = null;
        this.f11451a = null;
        this.f11452c = 0;
    }

    public final Object[] c(Object[] objArr) {
        K.a aVar = new K.a(objArr, null);
        if (this.f11451a == null) {
            this.b = aVar;
            this.f11451a = aVar;
        } else {
            K.a aVar2 = this.b;
            if (((K.a) aVar2.b) != null) {
                throw new IllegalStateException();
            }
            aVar2.b = aVar;
            this.b = aVar;
        }
        int length = objArr.length;
        this.f11452c += length;
        if (length < 16384) {
            length += length;
        } else if (length < 262144) {
            length += length >> 2;
        }
        return new Object[length];
    }

    public final <T> T[] d(Object[] objArr, int i10, Class<T> cls) {
        int i11 = this.f11452c + i10;
        T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i11));
        a(tArr, objArr, i11, i10);
        b();
        return tArr;
    }

    public final Object[] e() {
        b();
        Object[] objArr = this.d;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArr2 = new Object[12];
        this.d = objArr2;
        return objArr2;
    }

    public final Object[] f(int i10, Object[] objArr) {
        b();
        Object[] objArr2 = this.d;
        if (objArr2 == null || objArr2.length < i10) {
            this.d = new Object[Math.max(12, i10)];
        }
        System.arraycopy(objArr, 0, this.d, 0, i10);
        return this.d;
    }
}
