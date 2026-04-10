package Cg;

import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;
import rf.C3246d;
import rf.C3247e;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Bg.h<C3246d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f1785a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1786c;
    public final lf.p<CharSequence, Integer, We.j<Integer, Integer>> d;

    public static final class a implements Iterator<C3246d>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1787a = -1;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1788c;
        public C3246d d;
        public int e;

        public a() {
            int iS = C3247e.s(b.this.b, 0, b.this.f1785a.length());
            this.b = iS;
            this.f1788c = iS;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void c() {
            We.j<Integer, Integer> jVarMo1invoke;
            int i10 = this.f1788c;
            if (i10 < 0) {
                this.f1787a = 0;
                this.d = null;
                return;
            }
            b bVar = b.this;
            int i11 = bVar.f1786c;
            if (i11 > 0) {
                int i12 = this.e + 1;
                this.e = i12;
                if (i12 >= i11) {
                    this.d = new C3246d(this.b, p.T(bVar.f1785a), 1);
                    this.f1788c = -1;
                } else if (i10 <= bVar.f1785a.length() && (jVarMo1invoke = bVar.d.mo1invoke(bVar.f1785a, Integer.valueOf(this.f1788c))) != null) {
                    int iIntValue = jVarMo1invoke.f9910a.intValue();
                    int iIntValue2 = jVarMo1invoke.b.intValue();
                    this.d = C3247e.v(this.b, iIntValue);
                    int i13 = iIntValue + iIntValue2;
                    this.b = i13;
                    this.f1788c = i13 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.d = new C3246d(this.b, p.T(bVar.f1785a), 1);
                    this.f1788c = -1;
                }
            }
            this.f1787a = 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f1787a == -1) {
                c();
            }
            return this.f1787a == 1;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.Iterator
        public final C3246d next() {
            if (this.f1787a == -1) {
                c();
            }
            if (this.f1787a == 0) {
                throw new NoSuchElementException();
            }
            C3246d c3246d = this.d;
            kotlin.jvm.internal.l.d(c3246d, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.d = null;
            this.f1787a = -1;
            return c3246d;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: lf.p<? super java.lang.CharSequence, ? super java.lang.Integer, We.j<java.lang.Integer, java.lang.Integer>> */
    /* JADX WARN: Multi-variable type inference failed */
    public b(CharSequence input, int i10, int i11, lf.p<? super CharSequence, ? super Integer, We.j<Integer, Integer>> pVar) {
        kotlin.jvm.internal.l.f(input, "input");
        this.f1785a = input;
        this.b = i10;
        this.f1786c = i11;
        this.d = pVar;
    }

    @Override // Bg.h
    public final Iterator<C3246d> iterator() {
        return new a();
    }
}
