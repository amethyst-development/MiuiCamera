package bg;

import A.W;
import bg.AbstractC1378c;
import bg.C1390o;
import bg.C1390o.a;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: renamed from: bg.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1394s extends AbstractC1378c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f11534h;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC1378c f11535c;
    public final AbstractC1378c d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11537g = 0;

    /* JADX INFO: renamed from: bg.s$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Stack<AbstractC1378c> f11538a = new Stack<>();

        public final void a(AbstractC1378c abstractC1378c) {
            if (!abstractC1378c.h()) {
                if (!(abstractC1378c instanceof C1394s)) {
                    String strValueOf = String.valueOf(abstractC1378c.getClass());
                    throw new IllegalArgumentException(W.h(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
                }
                C1394s c1394s = (C1394s) abstractC1378c;
                a(c1394s.f11535c);
                a(c1394s.d);
                return;
            }
            int size = abstractC1378c.size();
            int[] iArr = C1394s.f11534h;
            int iBinarySearch = Arrays.binarySearch(iArr, size);
            if (iBinarySearch < 0) {
                iBinarySearch = (-(iBinarySearch + 1)) - 1;
            }
            int i10 = iArr[iBinarySearch + 1];
            Stack<AbstractC1378c> stack = this.f11538a;
            if (stack.isEmpty() || stack.peek().size() >= i10) {
                stack.push(abstractC1378c);
                return;
            }
            int i11 = iArr[iBinarySearch];
            AbstractC1378c abstractC1378cPop = stack.pop();
            while (!stack.isEmpty() && stack.peek().size() < i11) {
                abstractC1378cPop = new C1394s(stack.pop(), abstractC1378cPop);
            }
            C1394s c1394s2 = new C1394s(abstractC1378cPop, abstractC1378c);
            while (!stack.isEmpty()) {
                int[] iArr2 = C1394s.f11534h;
                int iBinarySearch2 = Arrays.binarySearch(iArr2, c1394s2.b);
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
                }
                if (stack.peek().size() >= iArr2[iBinarySearch2 + 1]) {
                    break;
                } else {
                    c1394s2 = new C1394s(stack.pop(), c1394s2);
                }
            }
            stack.push(c1394s2);
        }
    }

    /* JADX INFO: renamed from: bg.s$b */
    public static class b implements Iterator<C1390o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Stack<C1394s> f11539a = new Stack<>();
        public C1390o b;

        public b(AbstractC1378c abstractC1378c) {
            while (abstractC1378c instanceof C1394s) {
                C1394s c1394s = (C1394s) abstractC1378c;
                this.f11539a.push(c1394s);
                abstractC1378c = c1394s.f11535c;
            }
            this.b = (C1390o) abstractC1378c;
        }

        /* JADX DEBUG: Method merged with bridge method: next()Ljava/lang/Object; */
        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C1390o next() {
            C1390o c1390o;
            C1390o c1390o2 = this.b;
            if (c1390o2 == null) {
                throw new NoSuchElementException();
            }
            while (true) {
                Stack<C1394s> stack = this.f11539a;
                if (!stack.isEmpty()) {
                    AbstractC1378c abstractC1378c = stack.pop().d;
                    while (abstractC1378c instanceof C1394s) {
                        C1394s c1394s = (C1394s) abstractC1378c;
                        stack.push(c1394s);
                        abstractC1378c = c1394s.f11535c;
                    }
                    c1390o = (C1390o) abstractC1378c;
                    if (c1390o.b.length != 0) {
                        break;
                    }
                } else {
                    c1390o = null;
                    break;
                }
            }
            this.b = c1390o;
            return c1390o2;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.b != null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: bg.s$c */
    public class c implements AbstractC1378c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f11540a;
        public C1390o.a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11541c;

        public c(C1394s c1394s) {
            b bVar = new b(c1394s);
            this.f11540a = bVar;
            this.b = bVar.next().new a();
            this.f11541c = c1394s.b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f11541c > 0;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.Iterator
        public final Byte next() {
            if (!this.b.hasNext()) {
                this.b = this.f11540a.next().new a();
            }
            this.f11541c--;
            return Byte.valueOf(this.b.nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 1;
        while (i10 > 0) {
            arrayList.add(Integer.valueOf(i10));
            int i12 = i11 + i10;
            i11 = i10;
            i10 = i12;
        }
        arrayList.add(Integer.MAX_VALUE);
        f11534h = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = f11534h;
            if (i13 >= iArr.length) {
                return;
            }
            iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }

    public C1394s(AbstractC1378c abstractC1378c, AbstractC1378c abstractC1378c2) {
        this.f11535c = abstractC1378c;
        this.d = abstractC1378c2;
        int size = abstractC1378c.size();
        this.e = size;
        this.b = abstractC1378c2.size() + size;
        this.f11536f = Math.max(abstractC1378c.g(), abstractC1378c2.g()) + 1;
    }

    public final boolean equals(Object obj) {
        int iO;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1378c)) {
            return false;
        }
        AbstractC1378c abstractC1378c = (AbstractC1378c) obj;
        int size = abstractC1378c.size();
        int i10 = this.b;
        if (i10 != size) {
            return false;
        }
        if (i10 == 0) {
            return true;
        }
        if (this.f11537g != 0 && (iO = abstractC1378c.o()) != 0 && this.f11537g != iO) {
            return false;
        }
        b bVar = new b(this);
        C1390o next = bVar.next();
        b bVar2 = new b(abstractC1378c);
        C1390o next2 = bVar2.next();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int length = next.b.length - i11;
            int length2 = next2.b.length - i12;
            int iMin = Math.min(length, length2);
            if (!(i11 == 0 ? next.s(next2, i12, iMin) : next2.s(next, i11, iMin))) {
                return false;
            }
            i13 += iMin;
            if (i13 >= i10) {
                if (i13 == i10) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == length) {
                next = bVar.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
            if (iMin == length2) {
                next2 = bVar2.next();
                i12 = 0;
            } else {
                i12 += iMin;
            }
        }
    }

    @Override // bg.AbstractC1378c
    public final void f(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        AbstractC1378c abstractC1378c = this.f11535c;
        int i14 = this.e;
        if (i13 <= i14) {
            abstractC1378c.f(bArr, i10, i11, i12);
            return;
        }
        AbstractC1378c abstractC1378c2 = this.d;
        if (i10 >= i14) {
            abstractC1378c2.f(bArr, i10 - i14, i11, i12);
            return;
        }
        int i15 = i14 - i10;
        abstractC1378c.f(bArr, i10, i11, i15);
        abstractC1378c2.f(bArr, 0, i11 + i15, i12 - i15);
    }

    @Override // bg.AbstractC1378c
    public final int g() {
        return this.f11536f;
    }

    @Override // bg.AbstractC1378c
    public final boolean h() {
        return this.b >= f11534h[this.f11536f];
    }

    public final int hashCode() {
        int iM = this.f11537g;
        if (iM == 0) {
            int i10 = this.b;
            iM = m(i10, 0, i10);
            if (iM == 0) {
                iM = 1;
            }
            this.f11537g = iM;
        }
        return iM;
    }

    @Override // bg.AbstractC1378c
    public final boolean i() {
        int iN = this.f11535c.n(0, 0, this.e);
        AbstractC1378c abstractC1378c = this.d;
        return abstractC1378c.n(iN, 0, abstractC1378c.size()) == 0;
    }

    /* JADX DEBUG: Return type fixed from 'java.util.Iterator' to match base method */
    @Override // bg.AbstractC1378c, java.lang.Iterable
    public final Iterator<Byte> iterator() {
        return new c(this);
    }

    @Override // bg.AbstractC1378c
    /* JADX INFO: renamed from: j */
    public final AbstractC1378c.a iterator() {
        return new c(this);
    }

    @Override // bg.AbstractC1378c
    public final int m(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        AbstractC1378c abstractC1378c = this.f11535c;
        int i14 = this.e;
        if (i13 <= i14) {
            return abstractC1378c.m(i10, i11, i12);
        }
        AbstractC1378c abstractC1378c2 = this.d;
        if (i11 >= i14) {
            return abstractC1378c2.m(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return abstractC1378c2.m(abstractC1378c.m(i10, i11, i15), 0, i12 - i15);
    }

    @Override // bg.AbstractC1378c
    public final int n(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        AbstractC1378c abstractC1378c = this.f11535c;
        int i14 = this.e;
        if (i13 <= i14) {
            return abstractC1378c.n(i10, i11, i12);
        }
        AbstractC1378c abstractC1378c2 = this.d;
        if (i11 >= i14) {
            return abstractC1378c2.n(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return abstractC1378c2.n(abstractC1378c.n(i10, i11, i15), 0, i12 - i15);
    }

    @Override // bg.AbstractC1378c
    public final int o() {
        return this.f11537g;
    }

    @Override // bg.AbstractC1378c
    public final String p() throws UnsupportedEncodingException {
        byte[] bArr;
        int i10 = this.b;
        if (i10 == 0) {
            bArr = C1384i.f11525a;
        } else {
            byte[] bArr2 = new byte[i10];
            f(bArr2, 0, 0, i10);
            bArr = bArr2;
        }
        return new String(bArr, "UTF-8");
    }

    @Override // bg.AbstractC1378c
    public final void r(OutputStream outputStream, int i10, int i11) throws IOException {
        int i12 = i10 + i11;
        AbstractC1378c abstractC1378c = this.f11535c;
        int i13 = this.e;
        if (i12 <= i13) {
            abstractC1378c.r(outputStream, i10, i11);
            return;
        }
        AbstractC1378c abstractC1378c2 = this.d;
        if (i10 >= i13) {
            abstractC1378c2.r(outputStream, i10 - i13, i11);
            return;
        }
        int i14 = i13 - i10;
        abstractC1378c.r(outputStream, i10, i14);
        abstractC1378c2.r(outputStream, 0, i11 - i14);
    }

    @Override // bg.AbstractC1378c
    public final int size() {
        return this.b;
    }
}
