package p2;

import A.N;
import A.Q;
import android.view.GestureDetector;
import android.view.View;
import java.util.Objects;
import java.util.function.IntSupplier;

/* JADX INFO: renamed from: p2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3132a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27376a;
    public final IntSupplier b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View.OnClickListener f27377c;
    public final N d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f27378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f27379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f27380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f27381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f27382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f27383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f27384l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f27385m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f27386n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f27387o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final c f27388p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final H1.b f27389q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f27390r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d f27391s;

    /* JADX INFO: renamed from: p2.a$a, reason: collision with other inner class name */
    public static class C0378a<T extends C0378a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View.OnClickListener f27392a;
        public N b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f27393c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27394f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27395g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f27396h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f27397i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f27398j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f27399k = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f27400l = true;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public c f27401m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f27402n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public IntSupplier f27403o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f27404p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public H1.b f27405q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public d f27406r;

        public C0378a(int i10) {
            this.f27393c = i10;
        }
    }

    /* JADX INFO: renamed from: p2.a$b */
    public static abstract class b extends GestureDetector.SimpleOnGestureListener {
    }

    /* JADX INFO: renamed from: p2.a$c */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f27407a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27408c;
        public int d;
    }

    /* JADX INFO: renamed from: p2.a$d */
    public interface d {
        default boolean a() {
            return true;
        }
    }

    public <T extends C0378a> C3132a(C0378a c0378a) {
        this.d = c0378a.b;
        this.f27377c = c0378a.f27392a;
        this.e = c0378a.f27393c;
        this.f27378f = c0378a.d;
        this.f27379g = c0378a.e;
        this.f27380h = c0378a.f27394f;
        this.f27381i = c0378a.f27395g;
        this.f27382j = c0378a.f27397i;
        this.f27383k = c0378a.f27396h;
        this.f27385m = c0378a.f27398j;
        this.f27386n = c0378a.f27399k;
        this.f27387o = c0378a.f27400l;
        this.f27388p = c0378a.f27401m;
        this.f27376a = c0378a.f27402n;
        this.b = c0378a.f27403o;
        this.f27390r = c0378a.f27404p;
        this.f27389q = c0378a.f27405q;
        this.f27391s = c0378a.f27406r;
    }

    public final int a() {
        IntSupplier intSupplier = this.b;
        return intSupplier != null ? intSupplier.getAsInt() : this.f27376a;
    }

    public void b(boolean z4) {
        this.f27385m = z4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3132a c3132a = (C3132a) obj;
        if (this.e == c3132a.e && this.f27378f == c3132a.f27378f && this.f27379g == c3132a.f27379g && this.f27380h == c3132a.f27380h && this.f27381i == c3132a.f27381i && Objects.equals(this.f27382j, c3132a.f27382j) && Objects.equals(this.f27383k, c3132a.f27383k) && this.f27385m == c3132a.f27385m && this.f27386n == c3132a.f27386n && this.f27387o == c3132a.f27387o && Objects.equals(this.f27377c, c3132a.f27377c) && Objects.equals(this.d, c3132a.d) && Objects.equals(this.f27389q, c3132a.f27389q)) {
            return Objects.equals(this.f27384l, c3132a.f27384l);
        }
        return false;
    }

    public int hashCode() {
        View.OnClickListener onClickListener = this.f27377c;
        int iHashCode = (onClickListener != null ? onClickListener.hashCode() : 0) * 31;
        H1.b bVar = this.f27389q;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        N n5 = this.d;
        int iHashCode3 = (((((((((((iHashCode2 + (n5 != null ? n5.hashCode() : 0)) * 31) + this.e) * 31) + this.f27378f) * 31) + this.f27379g) * 31) + this.f27380h) * 31) + this.f27381i) * 31;
        String str = this.f27382j;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        Object obj = this.f27384l;
        return ((((((iHashCode4 + (obj != null ? obj.hashCode() : 0)) * 31) + (this.f27385m ? 1 : 0)) * 31) + (this.f27386n ? 1 : 0)) * 31) + (this.f27387o ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BasePanelEntranceItem{ mKey=");
        sb2.append(this.e);
        sb2.append(", mSupportRotation=");
        return Q.g(sb2, this.f27386n, '}');
    }
}
