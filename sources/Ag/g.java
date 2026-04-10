package Ag;

import Xe.F;
import Xe.k;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.C2855c;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class g<T> extends AbstractSet<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f985c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f986a;
    public int b;

    public static final class a<T> implements Iterator<T>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2855c f987a;

        public a(T[] array) {
            l.f(array, "array");
            this.f987a = Ae.b.p(array);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f987a.hasNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            return (T) this.f987a.next();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public static final class b<T> implements Iterator<T>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f988a;
        public boolean b = true;

        public b(T t10) {
            this.f988a = t10;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.b;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (!this.b) {
                throw new NoSuchElementException();
            }
            this.b = false;
            return this.f988a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(T t10) {
        Object obj;
        int i10 = this.b;
        if (i10 == 0) {
            this.f986a = t10;
        } else if (i10 == 1) {
            if (l.a(this.f986a, t10)) {
                return false;
            }
            this.f986a = new Object[]{this.f986a, t10};
        } else if (i10 < 5) {
            Object obj2 = this.f986a;
            l.d(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj2;
            if (k.E(objArr, t10)) {
                return false;
            }
            int i11 = this.b;
            if (i11 == 4) {
                Object[] elements = Arrays.copyOf(objArr, objArr.length);
                l.f(elements, "elements");
                LinkedHashSet linkedHashSet = new LinkedHashSet(F.H(elements.length));
                k.R(elements, linkedHashSet);
                linkedHashSet.add(t10);
                obj = linkedHashSet;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, i11 + 1);
                l.e(objArrCopyOf, "copyOf(this, newSize)");
                objArrCopyOf[objArrCopyOf.length - 1] = t10;
                obj = objArrCopyOf;
            }
            this.f986a = obj;
        } else {
            Object obj3 = this.f986a;
            l.d(obj3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!H.c(obj3).add(t10)) {
                return false;
            }
        }
        this.b++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f986a = null;
        this.b = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i10 = this.b;
        if (i10 == 0) {
            return false;
        }
        if (i10 == 1) {
            return l.a(this.f986a, obj);
        }
        if (i10 < 5) {
            Object obj2 = this.f986a;
            l.d(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return k.E((Object[]) obj2, obj);
        }
        Object obj3 = this.f986a;
        l.d(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<T> iterator() {
        Iterator<T> aVar;
        int i10 = this.b;
        if (i10 == 0) {
            return Collections.emptySet().iterator();
        }
        if (i10 == 1) {
            aVar = new b<>(this.f986a);
        } else {
            if (i10 >= 5) {
                Object obj = this.f986a;
                l.d(obj, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
                return H.c(obj).iterator();
            }
            Object obj2 = this.f986a;
            l.d(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            aVar = new a<>((Object[]) obj2);
        }
        return aVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.b;
    }
}
