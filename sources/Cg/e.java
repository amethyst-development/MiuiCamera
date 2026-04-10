package Cg;

import Bg.w;
import Bg.y;
import Xe.AbstractC1121a;
import Xe.AbstractC1123c;
import Xe.u;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import rf.C3246d;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f1793a;
    public a b;

    public static final class a extends AbstractC1123c<String> {
        public a() {
        }

        @Override // Xe.AbstractC1121a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return super.contains((String) obj);
            }
            return false;
        }

        @Override // Xe.AbstractC1123c, java.util.List
        public final Object get(int i10) {
            String strGroup = e.this.f1793a.group(i10);
            return strGroup == null ? "" : strGroup;
        }

        @Override // Xe.AbstractC1123c, Xe.AbstractC1121a
        public final int getSize() {
            return e.this.f1793a.groupCount() + 1;
        }

        @Override // Xe.AbstractC1123c, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return super.indexOf((String) obj);
            }
            return -1;
        }

        @Override // Xe.AbstractC1123c, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return super.lastIndexOf((String) obj);
            }
            return -1;
        }
    }

    public static final class b extends AbstractC1121a<d> {
        public b() {
        }

        @Override // Xe.AbstractC1121a, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof d) {
                return super.contains((d) obj);
            }
            return false;
        }

        @Override // Xe.AbstractC1121a
        public final int getSize() {
            return e.this.f1793a.groupCount() + 1;
        }

        @Override // Xe.AbstractC1121a, java.util.Collection
        public final boolean isEmpty() {
            return false;
        }

        @Override // Xe.AbstractC1121a, java.util.Collection, java.lang.Iterable
        public final Iterator<d> iterator() {
            return new y.a(w.I(u.N(new C3246d(0, size() - 1, 1)), new f(this, 0)));
        }
    }

    public e(Matcher matcher, CharSequence input) {
        kotlin.jvm.internal.l.f(input, "input");
        this.f1793a = matcher;
        new b();
    }

    public final List<String> a() {
        if (this.b == null) {
            this.b = new a();
        }
        a aVar = this.b;
        kotlin.jvm.internal.l.c(aVar);
        return aVar;
    }
}
