package ji;

import java.util.ArrayList;
import ji.AbstractC2822b;
import ji.C2821a;
import miuix.animation.internal.FolmeEngine;

/* JADX INFO: renamed from: ji.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC2822b<T extends AbstractC2822b<T>> implements C2821a.b {
    public final a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f23090a = 0.0f;
    public float b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23091c = false;
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f23092f = Float.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f23093g = -3.4028235E38f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f23094h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<c> f23096j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<d> f23097k = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f23095i = 1.0f;

    /* JADX INFO: renamed from: ji.b$a */
    public class a extends Wg.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ji.d f23098a;

        public a(ji.d dVar) {
            this.f23098a = dVar;
        }
    }

    /* JADX INFO: renamed from: ji.b$b, reason: collision with other inner class name */
    public static class C0322b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f23099a;
        public float b;
    }

    /* JADX INFO: renamed from: ji.b$c */
    public interface c {
        void onAnimationEnd();
    }

    /* JADX INFO: renamed from: ji.b$d */
    public interface d {
        void a(AbstractC2822b abstractC2822b, float f10, float f11);
    }

    public AbstractC2822b(ji.d dVar) {
        this.d = new a(dVar);
    }

    public final void a(boolean z4) {
        ArrayList<c> arrayList;
        int i10 = 0;
        this.e = false;
        C2821a c2821aA = C2821a.a();
        c2821aA.f23078a.remove(this);
        ArrayList<C2821a.b> arrayList2 = c2821aA.b;
        int iIndexOf = arrayList2.indexOf(this);
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, null);
            c2821aA.e = true;
        }
        this.f23094h = 0L;
        this.f23091c = false;
        while (true) {
            arrayList = this.f23096j;
            if (i10 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i10) != null) {
                arrayList.get(i10).onAnimationEnd();
            }
            i10++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public void b(float f10) {
        this.f23092f = f10;
    }

    public void c(float f10) {
        this.f23093g = f10;
    }

    public final void d(float f10) {
        ArrayList<d> arrayList;
        this.d.f23098a.f23104a = f10;
        int i10 = 0;
        while (true) {
            arrayList = this.f23097k;
            if (i10 >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i10) != null) {
                arrayList.get(i10).a(this, this.b, this.f23090a);
            }
            i10++;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    @Override // ji.C2821a.b
    public final boolean doAnimationFrame(long j10) {
        long jA = C2821a.a().b().a();
        boolean zB = C2821a.a().b().b();
        long j11 = this.f23094h;
        if (j11 == 0) {
            this.f23094h = j10;
            d(this.b);
            return false;
        }
        if (jA == 0) {
            jA = j10 - j11;
        }
        long jMin = (!zB || jA == 0) ? Math.min(jA, FolmeEngine.MAX_DELTA) : Math.min(jA, 1000000000L);
        this.f23094h = j10;
        boolean zF = f(jMin);
        float fMin = Math.min(this.b, this.f23092f);
        this.b = fMin;
        float fMax = Math.max(fMin, this.f23093g);
        this.b = fMax;
        d(fMax);
        if (zF) {
            a(false);
        }
        return zF;
    }

    public void e(float f10) {
        this.f23090a = f10;
    }

    public abstract boolean f(long j10);
}
