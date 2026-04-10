package Xe;

import A.B2;
import A.C0589l2;
import androidx.exifinterface.media.ExifInterface;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.Metadata;
import mf.InterfaceC2980a;

/* JADX INFO: renamed from: Xe.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0010*\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\b'\u0018\u0000  *\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0004\u001d\u001e\u001f B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\u0007H¦\u0002¢\u0006\u0002\u0010\fJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0096\u0002J\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0016J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\b\u0010\u001c\u001a\u00020\u0007H\u0016R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006!"}, d2 = {"Lkotlin/collections/AbstractList;", ExifInterface.LONGITUDE_EAST, "Lkotlin/collections/AbstractCollection;", "", "<init>", "()V", "size", "", "getSize", "()I", "get", "index", "(I)Ljava/lang/Object;", "iterator", "", "indexOf", "element", "(Ljava/lang/Object;)I", "lastIndexOf", "listIterator", "", "subList", "fromIndex", "toIndex", "equals", "", "other", "", "hashCode", "SubList", "IteratorImpl", "ListIteratorImpl", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractC1123c<E> extends AbstractC1121a<E> implements List<E> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final int maxArraySize = 2147483639;

    /* JADX INFO: renamed from: Xe.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public static void a(int i10, int i11) {
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException(B2.e(i10, i11, "index: ", ", size: "));
            }
        }

        public static void b(int i10, int i11) {
            if (i10 < 0 || i10 > i11) {
                throw new IndexOutOfBoundsException(B2.e(i10, i11, "index: ", ", size: "));
            }
        }

        public static void c(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                StringBuilder sbB = C0589l2.b(i10, i11, "fromIndex: ", ", toIndex: ", ", size: ");
                sbB.append(i12);
                throw new IndexOutOfBoundsException(sbB.toString());
            }
            if (i10 > i11) {
                throw new IllegalArgumentException(B2.e(i10, i11, "fromIndex: ", " > toIndex: "));
            }
        }

        public static int d(int i10, int i11) {
            int i12 = i10 + (i10 >> 1);
            if (i12 - i11 < 0) {
                i12 = i11;
            }
            if (i12 - AbstractC1123c.maxArraySize <= 0) {
                return i12;
            }
            if (i11 > AbstractC1123c.maxArraySize) {
                return Integer.MAX_VALUE;
            }
            return AbstractC1123c.maxArraySize;
        }
    }

    /* JADX INFO: renamed from: Xe.c$b */
    public class b implements Iterator<E>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10153a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public b() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f10153a < AbstractC1123c.this.size();
        }

        @Override // java.util.Iterator
        public final E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f10153a;
            this.f10153a = i10 + 1;
            return AbstractC1123c.this.get(i10);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: Xe.c$c, reason: collision with other inner class name */
    public class C0138c extends AbstractC1123c<E>.b implements ListIterator<E> {
        public C0138c(int i10) {
            super();
            Companion companion = AbstractC1123c.INSTANCE;
            int size = AbstractC1123c.this.size();
            companion.getClass();
            Companion.b(i10, size);
            this.f10153a = i10;
        }

        @Override // java.util.ListIterator
        public final void add(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public final boolean hasPrevious() {
            return this.f10153a > 0;
        }

        @Override // java.util.ListIterator
        public final int nextIndex() {
            return this.f10153a;
        }

        @Override // java.util.ListIterator
        public final E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            int i10 = this.f10153a - 1;
            this.f10153a = i10;
            return AbstractC1123c.this.get(i10);
        }

        @Override // java.util.ListIterator
        public final int previousIndex() {
            return this.f10153a - 1;
        }

        @Override // java.util.ListIterator
        public final void set(E e) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: Xe.c$d */
    public static final class d<E> extends AbstractC1123c<E> implements RandomAccess {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC1123c<E> f10155a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10156c;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Xe.c<? extends E> */
        /* JADX WARN: Multi-variable type inference failed */
        public d(AbstractC1123c<? extends E> list, int i10, int i11) {
            kotlin.jvm.internal.l.f(list, "list");
            this.f10155a = list;
            this.b = i10;
            Companion companion = AbstractC1123c.INSTANCE;
            int size = list.size();
            companion.getClass();
            Companion.c(i10, i11, size);
            this.f10156c = i11 - i10;
        }

        @Override // Xe.AbstractC1123c, java.util.List
        public final E get(int i10) {
            Companion companion = AbstractC1123c.INSTANCE;
            int i11 = this.f10156c;
            companion.getClass();
            Companion.a(i10, i11);
            return this.f10155a.get(this.b + i10);
        }

        @Override // Xe.AbstractC1123c, Xe.AbstractC1121a
        public final int getSize() {
            return this.f10156c;
        }

        @Override // Xe.AbstractC1123c, java.util.List
        public final List<E> subList(int i10, int i11) {
            Companion companion = AbstractC1123c.INSTANCE;
            int i12 = this.f10156c;
            companion.getClass();
            Companion.c(i10, i11, i12);
            int i13 = this.b;
            return new d(this.f10155a, i10 + i13, i13 + i11);
        }
    }

    @Override // java.util.List
    public void add(int i10, E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof List)) {
            return false;
        }
        Collection other2 = (Collection) other;
        INSTANCE.getClass();
        kotlin.jvm.internal.l.f(other2, "other");
        if (size() == other2.size()) {
            Iterator<E> it = other2.iterator();
            Iterator<E> it2 = iterator();
            while (it2.hasNext()) {
                if (!kotlin.jvm.internal.l.a(it2.next(), it.next())) {
                }
            }
            return true;
        }
        return false;
    }

    public abstract E get(int index);

    @Override // Xe.AbstractC1121a
    public abstract int getSize();

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        INSTANCE.getClass();
        Iterator<E> it = iterator();
        int iHashCode = 1;
        while (it.hasNext()) {
            E next = it.next();
            iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
        }
        return iHashCode;
    }

    public int indexOf(Object element) {
        Iterator<E> it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (kotlin.jvm.internal.l.a(it.next(), element)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // Xe.AbstractC1121a, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return new b();
    }

    public int lastIndexOf(Object element) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (kotlin.jvm.internal.l.a(listIterator.previous(), element)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new C0138c(0);
    }

    @Override // java.util.List
    public E remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i10, E e) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<E> subList(int fromIndex, int toIndex) {
        return new d(this, fromIndex, toIndex);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.List
    public ListIterator<E> listIterator(int index) {
        return new C0138c(index);
    }
}
