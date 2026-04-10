package i;

import A.B2;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: i.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2734k implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k.b f22531a;
    public Iterator b;

    /* JADX INFO: renamed from: i.k$a */
    public class a implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22532a;
        public final C2737n b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f22533c;
        public Iterator d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Iterator f22534f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public l.c f22535g;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a() {
            this.f22532a = 0;
            this.d = null;
            this.e = 0;
            this.f22534f = Collections.EMPTY_LIST.iterator();
            this.f22535g = null;
        }

        public final String a(C2737n c2737n, String str, int i10) {
            String str2;
            String str3;
            if (c2737n.f22544c == null || c2737n.k().c(Integer.MIN_VALUE)) {
                return null;
            }
            if (c2737n.f22544c.k().c(512)) {
                str2 = "[" + String.valueOf(i10) + "]";
                str3 = "";
            } else {
                str2 = c2737n.f22543a;
                str3 = "/";
            }
            return (str == null || str.length() == 0) ? str2 : C2734k.this.f22531a.c(1024) ? !str2.startsWith("?") ? str2 : str2.substring(1) : B2.g(str, str3, str2);
        }

        public final boolean b(Iterator it) {
            C2734k c2734k = C2734k.this;
            if (!this.f22534f.hasNext() && it.hasNext()) {
                C2737n c2737n = (C2737n) it.next();
                int i10 = this.e + 1;
                this.e = i10;
                this.f22534f = c2734k.new a(c2737n, this.f22533c, i10);
            }
            if (!this.f22534f.hasNext()) {
                return false;
            }
            this.f22535g = (l.c) this.f22534f.next();
            return true;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f22535g != null) {
                return true;
            }
            int i10 = this.f22532a;
            C2734k c2734k = C2734k.this;
            C2737n c2737n = this.b;
            if (i10 == 0) {
                this.f22532a = 1;
                if (c2737n.f22544c == null || (c2734k.f22531a.c(512) && c2737n.n())) {
                    return hasNext();
                }
                this.f22535g = new C2733j(c2737n, this.f22533c, c2737n.k().c(Integer.MIN_VALUE) ? null : c2737n.b);
                return true;
            }
            if (i10 != 1) {
                if (this.d == null) {
                    this.d = c2737n.q();
                }
                return b(this.d);
            }
            if (this.d == null) {
                this.d = c2737n.p();
            }
            boolean zB = b(this.d);
            if (zB || !c2737n.o() || c2734k.f22531a.c(4096)) {
                return zB;
            }
            this.f22532a = 2;
            this.d = null;
            return hasNext();
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (!hasNext()) {
                throw new NoSuchElementException("There are no more nodes to return");
            }
            l.c cVar = this.f22535g;
            this.f22535g = null;
            return cVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public a(C2737n c2737n, String str, int i10) {
            this.f22532a = 0;
            this.d = null;
            this.e = 0;
            this.f22534f = Collections.EMPTY_LIST.iterator();
            this.f22535g = null;
            this.b = c2737n;
            this.f22532a = 0;
            if (c2737n.k().c(Integer.MIN_VALUE)) {
                C2734k.this.getClass();
            }
            this.f22533c = a(c2737n, str, i10);
        }
    }

    /* JADX INFO: renamed from: i.k$b */
    public class b extends a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f22537i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Iterator f22538j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f22539k;

        public b(C2737n c2737n, String str) {
            super();
            this.f22539k = 0;
            if (c2737n.k().c(Integer.MIN_VALUE)) {
                C2734k.this.getClass();
            }
            this.f22537i = a(c2737n, str, 1);
            this.f22538j = c2737n.p();
        }

        @Override // i.C2734k.a, java.util.Iterator
        public final boolean hasNext() {
            if (this.f22535g != null) {
                return true;
            }
            C2734k c2734k = C2734k.this;
            Iterator it = this.f22538j;
            if (!it.hasNext()) {
                return false;
            }
            C2737n c2737n = (C2737n) it.next();
            this.f22539k++;
            String strA = (c2737n.k().c(Integer.MIN_VALUE) || c2737n.f22544c == null) ? null : a(c2737n, this.f22537i, this.f22539k);
            if (c2734k.f22531a.c(512) && c2737n.n()) {
                return hasNext();
            }
            this.f22535g = new C2733j(c2737n, strA, c2737n.k().c(Integer.MIN_VALUE) ? null : c2737n.b);
            return true;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.b.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("The XMPIterator does not support remove().");
    }
}
