package Xe;

import Xe.AbstractC1123c;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Xe.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1128h<E> extends AbstractC1125e<E> {
    public static final Object[] d = new Object[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10158a;
    public Object[] b = d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10159c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        addLast(e);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        m();
        g(elements.size() + c());
        f(l(c() + this.f10158a), elements);
        return true;
    }

    public final void addFirst(E e) {
        m();
        g(this.f10159c + 1);
        int length = this.f10158a;
        if (length == 0) {
            Object[] objArr = this.b;
            kotlin.jvm.internal.l.f(objArr, "<this>");
            length = objArr.length;
        }
        int i10 = length - 1;
        this.f10158a = i10;
        this.b[i10] = e;
        this.f10159c++;
    }

    public final void addLast(E e) {
        m();
        g(c() + 1);
        this.b[l(c() + this.f10158a)] = e;
        this.f10159c = c() + 1;
    }

    @Override // Xe.AbstractC1125e
    public final int c() {
        return this.f10159c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m();
            j(this.f10158a, l(c() + this.f10158a));
        }
        this.f10158a = 0;
        this.f10159c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // Xe.AbstractC1125e
    public final E d(int i10) {
        AbstractC1123c.Companion aVar = AbstractC1123c.INSTANCE;
        int i11 = this.f10159c;
        aVar.getClass();
        AbstractC1123c.Companion.a(i10, i11);
        if (i10 == m.z(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        m();
        int iL = l(this.f10158a + i10);
        Object[] objArr = this.b;
        E e = (E) objArr[iL];
        if (i10 < (this.f10159c >> 1)) {
            int i12 = this.f10158a;
            if (iL >= i12) {
                Jg.i.f(objArr, i12 + 1, objArr, i12, iL);
            } else {
                Jg.i.f(objArr, 1, objArr, 0, iL);
                Object[] objArr2 = this.b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i13 = this.f10158a;
                Jg.i.f(objArr2, i13 + 1, objArr2, i13, objArr2.length - 1);
            }
            Object[] objArr3 = this.b;
            int i14 = this.f10158a;
            objArr3[i14] = null;
            this.f10158a = h(i14);
        } else {
            int iL2 = l(m.z(this) + this.f10158a);
            if (iL <= iL2) {
                Object[] objArr4 = this.b;
                Jg.i.f(objArr4, iL, objArr4, iL + 1, iL2 + 1);
            } else {
                Object[] objArr5 = this.b;
                Jg.i.f(objArr5, iL, objArr5, iL + 1, objArr5.length);
                Object[] objArr6 = this.b;
                objArr6[objArr6.length - 1] = objArr6[0];
                Jg.i.f(objArr6, 0, objArr6, 1, iL2 + 1);
            }
            this.b[iL2] = null;
        }
        this.f10159c--;
        return e;
    }

    public final void f(int i10, Collection<? extends E> collection) {
        Iterator<? extends E> it = collection.iterator();
        int length = this.b.length;
        while (i10 < length && it.hasNext()) {
            this.b[i10] = it.next();
            i10++;
        }
        int i11 = this.f10158a;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.b[i12] = it.next();
        }
        this.f10159c = collection.size() + c();
    }

    public final void g(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.b;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == d) {
            if (i10 < 10) {
                i10 = 10;
            }
            this.b = new Object[i10];
            return;
        }
        AbstractC1123c.Companion aVar = AbstractC1123c.INSTANCE;
        int length = objArr.length;
        aVar.getClass();
        Object[] objArr2 = new Object[AbstractC1123c.Companion.d(length, i10)];
        Object[] objArr3 = this.b;
        Jg.i.f(objArr3, 0, objArr2, this.f10158a, objArr3.length);
        Object[] objArr4 = this.b;
        int length2 = objArr4.length;
        int i11 = this.f10158a;
        Jg.i.f(objArr4, length2 - i11, objArr2, 0, i11);
        this.f10158a = 0;
        this.b = objArr2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        AbstractC1123c.Companion aVar = AbstractC1123c.INSTANCE;
        int i11 = this.f10159c;
        aVar.getClass();
        AbstractC1123c.Companion.a(i10, i11);
        return (E) this.b[l(this.f10158a + i10)];
    }

    public final int h(int i10) {
        kotlin.jvm.internal.l.f(this.b, "<this>");
        if (i10 == r1.length - 1) {
            return 0;
        }
        return i10 + 1;
    }

    public final int i(int i10) {
        return i10 < 0 ? i10 + this.b.length : i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i10;
        int iL = l(c() + this.f10158a);
        int length = this.f10158a;
        if (length < iL) {
            while (length < iL) {
                if (kotlin.jvm.internal.l.a(obj, this.b[length])) {
                    i10 = this.f10158a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iL) {
            return -1;
        }
        int length2 = this.b.length;
        while (true) {
            if (length >= length2) {
                for (int i11 = 0; i11 < iL; i11++) {
                    if (kotlin.jvm.internal.l.a(obj, this.b[i11])) {
                        length = i11 + this.b.length;
                        i10 = this.f10158a;
                    }
                }
                return -1;
            }
            if (kotlin.jvm.internal.l.a(obj, this.b[length])) {
                i10 = this.f10158a;
                break;
            }
            length++;
        }
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return c() == 0;
    }

    public final void j(int i10, int i11) {
        if (i10 < i11) {
            Jg.i.m(i10, i11, this.b);
            return;
        }
        Object[] objArr = this.b;
        Jg.i.m(i10, objArr.length, objArr);
        Jg.i.m(0, i11, this.b);
    }

    public final int l(int i10) {
        Object[] objArr = this.b;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i10;
        int iL = l(this.f10159c + this.f10158a);
        int i11 = this.f10158a;
        if (i11 < iL) {
            length = iL - 1;
            if (i11 <= length) {
                while (!kotlin.jvm.internal.l.a(obj, this.b[length])) {
                    if (length != i11) {
                        length--;
                    }
                }
                i10 = this.f10158a;
                return length - i10;
            }
            return -1;
        }
        if (i11 > iL) {
            int i12 = iL - 1;
            while (true) {
                if (-1 >= i12) {
                    Object[] objArr = this.b;
                    kotlin.jvm.internal.l.f(objArr, "<this>");
                    length = objArr.length - 1;
                    int i13 = this.f10158a;
                    if (i13 <= length) {
                        while (!kotlin.jvm.internal.l.a(obj, this.b[length])) {
                            if (length != i13) {
                                length--;
                            }
                        }
                        i10 = this.f10158a;
                    }
                } else {
                    if (kotlin.jvm.internal.l.a(obj, this.b[i12])) {
                        length = i12 + this.b.length;
                        i10 = this.f10158a;
                        break;
                    }
                    i12--;
                }
            }
        }
        return -1;
    }

    public final void m() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        d(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection<?> elements) {
        int iL;
        kotlin.jvm.internal.l.f(elements, "elements");
        boolean z4 = false;
        z4 = false;
        z4 = false;
        if (!isEmpty() && this.b.length != 0) {
            int iL2 = l(this.f10159c + this.f10158a);
            int i10 = this.f10158a;
            if (i10 < iL2) {
                iL = i10;
                while (i10 < iL2) {
                    Object obj = this.b[i10];
                    if (elements.contains(obj)) {
                        z4 = true;
                    } else {
                        this.b[iL] = obj;
                        iL++;
                    }
                    i10++;
                }
                Jg.i.m(iL, iL2, this.b);
            } else {
                int length = this.b.length;
                boolean z7 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        z7 = true;
                    } else {
                        this.b[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iL = l(i11);
                for (int i12 = 0; i12 < iL2; i12++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        z7 = true;
                    } else {
                        this.b[iL] = obj3;
                        iL = h(iL);
                    }
                }
                z4 = z7;
            }
            if (z4) {
                m();
                this.f10159c = i(iL - this.f10158a);
            }
        }
        return z4;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m();
        Object[] objArr = this.b;
        int i10 = this.f10158a;
        E e = (E) objArr[i10];
        objArr[i10] = null;
        this.f10158a = h(i10);
        this.f10159c = c() - 1;
        return e;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        m();
        int iL = l(m.z(this) + this.f10158a);
        Object[] objArr = this.b;
        E e = (E) objArr[iL];
        objArr[iL] = null;
        this.f10159c = c() - 1;
        return e;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        AbstractC1123c.Companion aVar = AbstractC1123c.INSTANCE;
        int i12 = this.f10159c;
        aVar.getClass();
        AbstractC1123c.Companion.c(i10, i11, i12);
        int i13 = i11 - i10;
        if (i13 == 0) {
            return;
        }
        if (i13 == this.f10159c) {
            clear();
            return;
        }
        if (i13 == 1) {
            d(i10);
            return;
        }
        m();
        if (i10 < this.f10159c - i11) {
            int iL = l(this.f10158a + (i10 - 1));
            int iL2 = l(this.f10158a + (i11 - 1));
            while (i10 > 0) {
                int i14 = iL + 1;
                int iMin = Math.min(i10, Math.min(i14, iL2 + 1));
                Object[] objArr = this.b;
                int i15 = iL2 - iMin;
                int i16 = iL - iMin;
                Jg.i.f(objArr, i15 + 1, objArr, i16 + 1, i14);
                iL = i(i16);
                iL2 = i(i15);
                i10 -= iMin;
            }
            int iL3 = l(this.f10158a + i13);
            j(this.f10158a, iL3);
            this.f10158a = iL3;
        } else {
            int iL4 = l(this.f10158a + i11);
            int iL5 = l(this.f10158a + i10);
            int i17 = this.f10159c;
            while (true) {
                i17 -= i11;
                if (i17 <= 0) {
                    break;
                }
                Object[] objArr2 = this.b;
                i11 = Math.min(i17, Math.min(objArr2.length - iL4, objArr2.length - iL5));
                Object[] objArr3 = this.b;
                int i18 = iL4 + i11;
                Jg.i.f(objArr3, iL5, objArr3, iL4, i18);
                iL4 = l(i18);
                iL5 = l(iL5 + i11);
            }
            int iL6 = l(this.f10159c + this.f10158a);
            j(i(iL6 - i13), iL6);
        }
        this.f10159c -= i13;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection<?> elements) {
        int iL;
        kotlin.jvm.internal.l.f(elements, "elements");
        boolean z4 = false;
        z4 = false;
        z4 = false;
        if (!isEmpty() && this.b.length != 0) {
            int iL2 = l(this.f10159c + this.f10158a);
            int i10 = this.f10158a;
            if (i10 < iL2) {
                iL = i10;
                while (i10 < iL2) {
                    Object obj = this.b[i10];
                    if (elements.contains(obj)) {
                        this.b[iL] = obj;
                        iL++;
                    } else {
                        z4 = true;
                    }
                    i10++;
                }
                Jg.i.m(iL, iL2, this.b);
            } else {
                int length = this.b.length;
                boolean z7 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.b;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        this.b[i11] = obj2;
                        i11++;
                    } else {
                        z7 = true;
                    }
                    i10++;
                }
                iL = l(i11);
                for (int i12 = 0; i12 < iL2; i12++) {
                    Object[] objArr2 = this.b;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        this.b[iL] = obj3;
                        iL = h(iL);
                    } else {
                        z7 = true;
                    }
                }
                z4 = z7;
            }
            if (z4) {
                m();
                this.f10159c = i(iL - this.f10158a);
            }
        }
        return z4;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e) {
        AbstractC1123c.Companion aVar = AbstractC1123c.INSTANCE;
        int i11 = this.f10159c;
        aVar.getClass();
        AbstractC1123c.Companion.a(i10, i11);
        int iL = l(this.f10158a + i10);
        Object[] objArr = this.b;
        E e2 = (E) objArr[iL];
        objArr[iL] = e;
        return e2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[c()]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e) {
        int length;
        AbstractC1123c.Companion aVar = AbstractC1123c.INSTANCE;
        int i11 = this.f10159c;
        aVar.getClass();
        AbstractC1123c.Companion.b(i10, i11);
        if (i10 == this.f10159c) {
            addLast(e);
            return;
        }
        if (i10 == 0) {
            addFirst(e);
            return;
        }
        m();
        g(this.f10159c + 1);
        int iL = l(this.f10158a + i10);
        int i12 = this.f10159c;
        if (i10 < ((i12 + 1) >> 1)) {
            if (iL == 0) {
                Object[] objArr = this.b;
                kotlin.jvm.internal.l.f(objArr, "<this>");
                iL = objArr.length;
            }
            int i13 = iL - 1;
            int i14 = this.f10158a;
            if (i14 == 0) {
                Object[] objArr2 = this.b;
                kotlin.jvm.internal.l.f(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i14 - 1;
            }
            int i15 = this.f10158a;
            if (i13 >= i15) {
                Object[] objArr3 = this.b;
                objArr3[length] = objArr3[i15];
                Jg.i.f(objArr3, i15, objArr3, i15 + 1, i13 + 1);
            } else {
                Object[] objArr4 = this.b;
                Jg.i.f(objArr4, i15 - 1, objArr4, i15, objArr4.length);
                Object[] objArr5 = this.b;
                objArr5[objArr5.length - 1] = objArr5[0];
                Jg.i.f(objArr5, 0, objArr5, 1, i13 + 1);
            }
            this.b[i13] = e;
            this.f10158a = length;
        } else {
            int iL2 = l(i12 + this.f10158a);
            if (iL < iL2) {
                Object[] objArr6 = this.b;
                Jg.i.f(objArr6, iL + 1, objArr6, iL, iL2);
            } else {
                Object[] objArr7 = this.b;
                Jg.i.f(objArr7, 1, objArr7, 0, iL2);
                Object[] objArr8 = this.b;
                objArr8[0] = objArr8[objArr8.length - 1];
                Jg.i.f(objArr8, iL + 1, objArr8, iL, objArr8.length - 1);
            }
            this.b[iL] = e;
        }
        this.f10159c++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] array) {
        kotlin.jvm.internal.l.f(array, "array");
        int length = array.length;
        int i10 = this.f10159c;
        if (length < i10) {
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), i10);
            kotlin.jvm.internal.l.d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (T[]) ((Object[]) objNewInstance);
        }
        int iL = l(this.f10159c + this.f10158a);
        int i11 = this.f10158a;
        if (i11 < iL) {
            Jg.i.f(this.b, 0, array, i11, iL);
        } else if (!isEmpty()) {
            Object[] objArr = this.b;
            Jg.i.f(objArr, 0, array, this.f10158a, objArr.length);
            Object[] objArr2 = this.b;
            Jg.i.f(objArr2, objArr2.length - this.f10158a, array, 0, iL);
        }
        int i12 = this.f10159c;
        if (i12 < array.length) {
            array[i12] = null;
        }
        return array;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends E> elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        AbstractC1123c.Companion aVar = AbstractC1123c.INSTANCE;
        int i11 = this.f10159c;
        aVar.getClass();
        AbstractC1123c.Companion.b(i10, i11);
        if (elements.isEmpty()) {
            return false;
        }
        if (i10 == this.f10159c) {
            return addAll(elements);
        }
        m();
        g(elements.size() + this.f10159c);
        int iL = l(this.f10159c + this.f10158a);
        int iL2 = l(this.f10158a + i10);
        int size = elements.size();
        if (i10 < ((this.f10159c + 1) >> 1)) {
            int i12 = this.f10158a;
            int length = i12 - size;
            if (iL2 < i12) {
                Object[] objArr = this.b;
                Jg.i.f(objArr, length, objArr, i12, objArr.length);
                if (size >= iL2) {
                    Object[] objArr2 = this.b;
                    Jg.i.f(objArr2, objArr2.length - size, objArr2, 0, iL2);
                } else {
                    Object[] objArr3 = this.b;
                    Jg.i.f(objArr3, objArr3.length - size, objArr3, 0, size);
                    Object[] objArr4 = this.b;
                    Jg.i.f(objArr4, 0, objArr4, size, iL2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.b;
                Jg.i.f(objArr5, length, objArr5, i12, iL2);
            } else {
                Object[] objArr6 = this.b;
                length += objArr6.length;
                int i13 = iL2 - i12;
                int length2 = objArr6.length - length;
                if (length2 >= i13) {
                    Jg.i.f(objArr6, length, objArr6, i12, iL2);
                } else {
                    Jg.i.f(objArr6, length, objArr6, i12, i12 + length2);
                    Object[] objArr7 = this.b;
                    Jg.i.f(objArr7, 0, objArr7, this.f10158a + length2, iL2);
                }
            }
            this.f10158a = length;
            f(i(iL2 - size), elements);
        } else {
            int i14 = iL2 + size;
            if (iL2 < iL) {
                int i15 = size + iL;
                Object[] objArr8 = this.b;
                if (i15 <= objArr8.length) {
                    Jg.i.f(objArr8, i14, objArr8, iL2, iL);
                } else if (i14 >= objArr8.length) {
                    Jg.i.f(objArr8, i14 - objArr8.length, objArr8, iL2, iL);
                } else {
                    int length3 = iL - (i15 - objArr8.length);
                    Jg.i.f(objArr8, 0, objArr8, length3, iL);
                    Object[] objArr9 = this.b;
                    Jg.i.f(objArr9, i14, objArr9, iL2, length3);
                }
            } else {
                Object[] objArr10 = this.b;
                Jg.i.f(objArr10, size, objArr10, 0, iL);
                Object[] objArr11 = this.b;
                if (i14 >= objArr11.length) {
                    Jg.i.f(objArr11, i14 - objArr11.length, objArr11, iL2, objArr11.length);
                } else {
                    Jg.i.f(objArr11, 0, objArr11, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.b;
                    Jg.i.f(objArr12, i14, objArr12, iL2, objArr12.length - size);
                }
            }
            f(iL2, elements);
        }
        return true;
    }
}
