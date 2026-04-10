package P8;

import P8.l;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class y {
    public static final ArrayList d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<l.e> f7666a;
    public final ThreadLocal<c> b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f7667c = new LinkedHashMap();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f7668a = new ArrayList();
    }

    public static final class b<T> extends l<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f7669a;

        @Nullable
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f7670c;

        @Nullable
        public l<T> d;

        public b(Type type, @Nullable String str, Object obj) {
            this.f7669a = type;
            this.b = str;
            this.f7670c = obj;
        }

        @Override // P8.l
        public final T fromJson(q qVar) throws IOException {
            l<T> lVar = this.d;
            if (lVar != null) {
                return lVar.fromJson(qVar);
            }
            throw new IllegalStateException("JsonAdapter isn't ready");
        }

        @Override // P8.l
        public final void toJson(v vVar, T t10) throws IOException {
            l<T> lVar = this.d;
            if (lVar == null) {
                throw new IllegalStateException("JsonAdapter isn't ready");
            }
            lVar.toJson(vVar, t10);
        }

        public final String toString() {
            l<T> lVar = this.d;
            return lVar != null ? lVar.toString() : super.toString();
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f7671a = new ArrayList();
        public final ArrayDeque b = new ArrayDeque();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f7672c;

        public c() {
        }

        public final IllegalArgumentException a(IllegalArgumentException illegalArgumentException) {
            if (this.f7672c) {
                return illegalArgumentException;
            }
            this.f7672c = true;
            ArrayDeque arrayDeque = this.b;
            if (arrayDeque.size() == 1 && ((b) arrayDeque.getFirst()).b == null) {
                return illegalArgumentException;
            }
            StringBuilder sb2 = new StringBuilder(illegalArgumentException.getMessage());
            Iterator itDescendingIterator = arrayDeque.descendingIterator();
            while (itDescendingIterator.hasNext()) {
                b bVar = (b) itDescendingIterator.next();
                sb2.append("\nfor ");
                sb2.append(bVar.f7669a);
                String str = bVar.b;
                if (str != null) {
                    sb2.append(' ');
                    sb2.append(str);
                }
            }
            return new IllegalArgumentException(sb2.toString(), illegalArgumentException);
        }

        public final void b(boolean z4) {
            this.b.removeLast();
            if (this.b.isEmpty()) {
                y.this.b.remove();
                if (z4) {
                    synchronized (y.this.f7667c) {
                        try {
                            int size = this.f7671a.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                b bVar = (b) this.f7671a.get(i10);
                                l<T> lVar = (l) y.this.f7667c.put(bVar.f7670c, bVar.d);
                                if (lVar != 0) {
                                    bVar.d = lVar;
                                    y.this.f7667c.put(bVar.f7670c, lVar);
                                }
                            }
                        } finally {
                        }
                    }
                }
            }
        }
    }

    static {
        ArrayList arrayList = new ArrayList(5);
        d = arrayList;
        arrayList.add(A.f7578a);
        arrayList.add(h.b);
        arrayList.add(x.f7664c);
        arrayList.add(C1035a.f7590c);
        arrayList.add(z.f7673a);
        arrayList.add(g.d);
    }

    public y(a aVar) {
        ArrayList arrayList = aVar.f7668a;
        int size = arrayList.size();
        ArrayList arrayList2 = d;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        this.f7666a = Collections.unmodifiableList(arrayList3);
    }

    @CheckReturnValue
    public final <T> l<T> a(Type type, Set<? extends Annotation> set) {
        return b(type, set, null);
    }

    @CheckReturnValue
    public final <T> l<T> b(Type type, Set<? extends Annotation> set, @Nullable String str) {
        b bVar;
        if (type == null) {
            throw new NullPointerException("type == null");
        }
        if (set == null) {
            throw new NullPointerException("annotations == null");
        }
        Type typeA = Q8.c.a(type);
        if (typeA instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) typeA;
            if (wildcardType.getLowerBounds().length == 0) {
                Type[] upperBounds = wildcardType.getUpperBounds();
                if (upperBounds.length != 1) {
                    throw new IllegalArgumentException();
                }
                typeA = upperBounds[0];
            }
        }
        Object objAsList = set.isEmpty() ? typeA : Arrays.asList(typeA, set);
        synchronized (this.f7667c) {
            try {
                l<T> lVar = (l) this.f7667c.get(objAsList);
                if (lVar != null) {
                    return lVar;
                }
                c cVar = this.b.get();
                if (cVar == null) {
                    cVar = new c();
                    this.b.set(cVar);
                }
                ArrayList arrayList = cVar.f7671a;
                int size = arrayList.size();
                int i10 = 0;
                while (true) {
                    ArrayDeque arrayDeque = cVar.b;
                    if (i10 >= size) {
                        b bVar2 = new b(typeA, str, objAsList);
                        arrayList.add(bVar2);
                        arrayDeque.add(bVar2);
                        bVar = null;
                        break;
                    }
                    bVar = (b) arrayList.get(i10);
                    if (bVar.f7670c.equals(objAsList)) {
                        arrayDeque.add(bVar);
                        l<T> lVar2 = bVar.d;
                        if (lVar2 != null) {
                            bVar = lVar2;
                        }
                    } else {
                        i10++;
                    }
                }
                try {
                    if (bVar != null) {
                        return bVar;
                    }
                    try {
                        int size2 = this.f7666a.size();
                        for (int i11 = 0; i11 < size2; i11++) {
                            l<T> lVar3 = (l<T>) this.f7666a.get(i11).a(typeA, set, this);
                            if (lVar3 != null) {
                                ((b) cVar.b.getLast()).d = lVar3;
                                cVar.b(true);
                                return lVar3;
                            }
                        }
                        throw new IllegalArgumentException("No JsonAdapter for " + Q8.c.h(typeA, set));
                    } catch (IllegalArgumentException e) {
                        throw cVar.a(e);
                    }
                } finally {
                    cVar.b(false);
                }
            } finally {
            }
        }
    }
}
