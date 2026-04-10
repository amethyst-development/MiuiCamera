package p;

import A3.H2;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.color.utilities.Contrast;
import java.util.ArrayList;
import java.util.List;
import m.C2931c;
import z.C3731a;

/* JADX INFO: renamed from: p.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3123a<K, A> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c<K> f27341c;

    @Nullable
    public z.c<A> e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f27340a = new ArrayList(1);
    public boolean b = false;
    public float d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public A f27342f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f27343g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f27344h = -1.0f;

    /* JADX INFO: renamed from: p.a$a, reason: collision with other inner class name */
    public interface InterfaceC0375a {
        void d();
    }

    /* JADX INFO: renamed from: p.a$b */
    public static final class b<T> implements c<T> {
        @Override // p.AbstractC3123a.c
        public final C3731a<T> a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // p.AbstractC3123a.c
        public final float b() {
            return 0.0f;
        }

        @Override // p.AbstractC3123a.c
        public final boolean c(float f10) {
            throw new IllegalStateException("not implemented");
        }

        @Override // p.AbstractC3123a.c
        public final boolean d(float f10) {
            return false;
        }

        @Override // p.AbstractC3123a.c
        public final float e() {
            return 1.0f;
        }

        @Override // p.AbstractC3123a.c
        public final boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: renamed from: p.a$c */
    public interface c<T> {
        C3731a<T> a();

        @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
        float b();

        boolean c(float f10);

        boolean d(float f10);

        @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
        float e();

        boolean isEmpty();
    }

    /* JADX INFO: renamed from: p.a$d */
    public static final class d<T> implements c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<? extends C3731a<T>> f27345a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C3731a<T> f27346c = null;
        public float d = -1.0f;

        @NonNull
        public C3731a<T> b = f(0.0f);

        public d(List<? extends C3731a<T>> list) {
            this.f27345a = list;
        }

        @Override // p.AbstractC3123a.c
        @NonNull
        public final C3731a<T> a() {
            return this.b;
        }

        @Override // p.AbstractC3123a.c
        public final float b() {
            return this.f27345a.get(0).b();
        }

        @Override // p.AbstractC3123a.c
        public final boolean c(float f10) {
            C3731a<T> c3731a = this.f27346c;
            C3731a<T> c3731a2 = this.b;
            if (c3731a == c3731a2 && this.d == f10) {
                return true;
            }
            this.f27346c = c3731a2;
            this.d = f10;
            return false;
        }

        @Override // p.AbstractC3123a.c
        public final boolean d(float f10) {
            C3731a<T> c3731a = this.b;
            if (f10 >= c3731a.b() && f10 < c3731a.a()) {
                return !this.b.c();
            }
            this.b = f(f10);
            return true;
        }

        @Override // p.AbstractC3123a.c
        public final float e() {
            return ((C3731a) H2.g(1, this.f27345a)).a();
        }

        public final C3731a<T> f(float f10) {
            List<? extends C3731a<T>> list = this.f27345a;
            C3731a<T> c3731a = (C3731a) H2.g(1, list);
            if (f10 >= c3731a.b()) {
                return c3731a;
            }
            for (int size = list.size() - 2; size >= 1; size--) {
                C3731a<T> c3731a2 = list.get(size);
                if (this.b != c3731a2 && f10 >= c3731a2.b() && f10 < c3731a2.a()) {
                    return c3731a2;
                }
            }
            return list.get(0);
        }

        @Override // p.AbstractC3123a.c
        public final boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: renamed from: p.a$e */
    public static final class e<T> implements c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final C3731a<T> f27347a;
        public float b = -1.0f;

        public e(List<? extends C3731a<T>> list) {
            this.f27347a = list.get(0);
        }

        @Override // p.AbstractC3123a.c
        public final C3731a<T> a() {
            return this.f27347a;
        }

        @Override // p.AbstractC3123a.c
        public final float b() {
            return this.f27347a.b();
        }

        @Override // p.AbstractC3123a.c
        public final boolean c(float f10) {
            if (this.b == f10) {
                return true;
            }
            this.b = f10;
            return false;
        }

        @Override // p.AbstractC3123a.c
        public final boolean d(float f10) {
            return !this.f27347a.c();
        }

        @Override // p.AbstractC3123a.c
        public final float e() {
            return this.f27347a.a();
        }

        @Override // p.AbstractC3123a.c
        public final boolean isEmpty() {
            return false;
        }
    }

    public AbstractC3123a(List<? extends C3731a<K>> list) {
        c<K> eVar;
        if (list.isEmpty()) {
            eVar = new b<>();
        } else {
            eVar = list.size() == 1 ? new e<>(list) : new d<>(list);
        }
        this.f27341c = eVar;
    }

    public final void a(InterfaceC0375a interfaceC0375a) {
        this.f27340a.add(interfaceC0375a);
    }

    public final C3731a<K> b() {
        C3731a<K> c3731aA = this.f27341c.a();
        C2931c.a();
        return c3731aA;
    }

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public float c() {
        if (this.f27344h == -1.0f) {
            this.f27344h = this.f27341c.e();
        }
        return this.f27344h;
    }

    public final float d() {
        C3731a<K> c3731aB = b();
        if (c3731aB.c()) {
            return 0.0f;
        }
        return c3731aB.d.getInterpolation(e());
    }

    public final float e() {
        if (this.b) {
            return 0.0f;
        }
        C3731a<K> c3731aB = b();
        if (c3731aB.c()) {
            return 0.0f;
        }
        return (this.d - c3731aB.b()) / (c3731aB.a() - c3731aB.b());
    }

    public A f() {
        float fD = d();
        if (this.e == null && this.f27341c.c(fD)) {
            return this.f27342f;
        }
        A aG = g(b(), fD);
        this.f27342f = aG;
        return aG;
    }

    public abstract A g(C3731a<K> c3731a, float f10);

    public void h() {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f27340a;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((InterfaceC0375a) arrayList.get(i10)).d();
            i10++;
        }
    }

    public void i(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        c<K> cVar = this.f27341c;
        if (cVar.isEmpty()) {
            return;
        }
        if (this.f27343g == -1.0f) {
            this.f27343g = cVar.b();
        }
        float f11 = this.f27343g;
        if (f10 < f11) {
            if (f11 == -1.0f) {
                this.f27343g = cVar.b();
            }
            f10 = this.f27343g;
        } else if (f10 > c()) {
            f10 = c();
        }
        if (f10 == this.d) {
            return;
        }
        this.d = f10;
        if (cVar.d(f10)) {
            h();
        }
    }

    public final void j(@Nullable z.c<A> cVar) {
        z.c<A> cVar2 = this.e;
        if (cVar2 != null) {
            cVar2.getClass();
        }
        this.e = cVar;
    }
}
