package Ag;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes6.dex */
public final class f<E> extends AbstractList<E> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f981a;
    public Object b;

    public static class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f982a = new a();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public final T next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new IllegalStateException();
        }
    }

    public class b extends c<E> {
        public final int b;

        public b() {
            this.b = ((AbstractList) f.this).modCount;
        }

        @Override // Ag.f.c
        public final void a() {
            f fVar = f.this;
            int i10 = ((AbstractList) fVar).modCount;
            int i11 = this.b;
            if (i10 == i11) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) fVar).modCount + "; expected: " + i11);
        }

        @Override // java.util.Iterator
        public final void remove() {
            a();
            f.this.clear();
        }
    }

    public static abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f984a;

        public abstract void a();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f984a;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f984a) {
                throw new NoSuchElementException();
            }
            this.f984a = true;
            a();
            return (T) f.this.b;
        }
    }

    public static /* synthetic */ void b(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i10 == 2 || i10 == 3) {
            objArr[1] = "iterator";
        } else if (i10 == 5 || i10 == 6 || i10 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        int i10 = this.f981a;
        if (i10 == 0) {
            this.b = e;
        } else if (i10 == 1) {
            this.b = new Object[]{this.b, e};
        } else {
            Object[] objArr = (Object[]) this.b;
            int length = objArr.length;
            if (i10 >= length) {
                int iD = androidx.concurrent.futures.a.d(length, 3, 2, 1);
                int i11 = i10 + 1;
                if (iD < i11) {
                    iD = i11;
                }
                Object[] objArr2 = new Object[iD];
                this.b = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f981a] = e;
        }
        this.f981a++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.b = null;
        this.f981a = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.f981a)) {
            return i11 == 1 ? (E) this.b : (E) ((Object[]) this.b)[i10];
        }
        StringBuilder sbG = Mf.f.g(i10, "Index: ", ", Size: ");
        sbG.append(this.f981a);
        throw new IndexOutOfBoundsException(sbG.toString());
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        int i10 = this.f981a;
        if (i10 == 0) {
            return a.f982a;
        }
        if (i10 == 1) {
            return new b();
        }
        Iterator<E> it = super.iterator();
        if (it != null) {
            return it;
        }
        b(3);
        throw null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E remove(int i10) {
        int i11;
        E e;
        if (i10 < 0 || i10 >= (i11 = this.f981a)) {
            StringBuilder sbG = Mf.f.g(i10, "Index: ", ", Size: ");
            sbG.append(this.f981a);
            throw new IndexOutOfBoundsException(sbG.toString());
        }
        if (i11 == 1) {
            e = (E) this.b;
            this.b = null;
        } else {
            Object[] objArr = (Object[]) this.b;
            Object obj = objArr[i10];
            if (i11 == 2) {
                this.b = objArr[1 - i10];
            } else {
                int i12 = (i11 - i10) - 1;
                if (i12 > 0) {
                    System.arraycopy(objArr, i10 + 1, objArr, i10, i12);
                }
                objArr[this.f981a - 1] = null;
            }
            e = (E) obj;
        }
        this.f981a--;
        ((AbstractList) this).modCount++;
        return e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i10, E e) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f981a)) {
            StringBuilder sbG = Mf.f.g(i10, "Index: ", ", Size: ");
            sbG.append(this.f981a);
            throw new IndexOutOfBoundsException(sbG.toString());
        }
        if (i11 == 1) {
            E e2 = (E) this.b;
            this.b = e;
            return e2;
        }
        Object[] objArr = (Object[]) this.b;
        E e4 = (E) objArr[i10];
        objArr[i10] = e;
        return e4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f981a;
    }

    @Override // java.util.List
    public final void sort(Comparator<? super E> comparator) {
        int i10 = this.f981a;
        if (i10 >= 2) {
            Arrays.sort((Object[]) this.b, 0, i10, comparator);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: T[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] tArr) {
        if (tArr == 0) {
            b(4);
            throw null;
        }
        int length = tArr.length;
        int i10 = this.f981a;
        if (i10 == 1) {
            if (length == 0) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
                tArr2[0] = this.b;
                return tArr2;
            }
            tArr[0] = this.b;
        } else {
            if (length < i10) {
                T[] tArr3 = (T[]) Arrays.copyOf((Object[]) this.b, i10, tArr.getClass());
                if (tArr3 != null) {
                    return tArr3;
                }
                b(6);
                throw null;
            }
            if (i10 != 0) {
                System.arraycopy(this.b, 0, tArr, 0, i10);
            }
        }
        int i11 = this.f981a;
        if (length > i11) {
            tArr[i11] = 0;
        }
        return tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, E e) {
        int i11;
        if (i10 >= 0 && i10 <= (i11 = this.f981a)) {
            if (i11 == 0) {
                this.b = e;
            } else if (i11 == 1 && i10 == 0) {
                this.b = new Object[]{e, this.b};
            } else {
                Object[] objArr = new Object[i11 + 1];
                if (i11 == 1) {
                    objArr[0] = this.b;
                } else {
                    Object[] objArr2 = (Object[]) this.b;
                    System.arraycopy(objArr2, 0, objArr, 0, i10);
                    System.arraycopy(objArr2, i10, objArr, i10 + 1, this.f981a - i10);
                }
                objArr[i10] = e;
                this.b = objArr;
            }
            this.f981a++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder sbG = Mf.f.g(i10, "Index: ", ", Size: ");
        sbG.append(this.f981a);
        throw new IndexOutOfBoundsException(sbG.toString());
    }
}
