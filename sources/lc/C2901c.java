package lc;

import android.os.Parcelable;

/* JADX INFO: renamed from: lc.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2901c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b<T> f23843a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23844c;
    public boolean d;
    public Parcelable e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f23846g;

    /* JADX INFO: renamed from: lc.c$a */
    @FunctionalInterface
    public interface a {
        void b(int i10, String str);
    }

    /* JADX INFO: renamed from: lc.c$b */
    @FunctionalInterface
    public interface b<T> {
        void e(Parcelable parcelable);
    }

    public final void a() {
        if (this.f23844c) {
            if (this.d) {
                b<T> bVar = this.f23843a;
                if (bVar != null) {
                    bVar.e(this.e);
                    return;
                }
                return;
            }
            a aVar = this.b;
            if (aVar != null) {
                aVar.b(this.f23845f, this.f23846g);
            }
        }
    }

    public final synchronized void b(int i10, String str) {
        if (this.f23844c) {
            return;
        }
        this.f23844c = true;
        this.f23845f = i10;
        this.f23846g = str;
        a();
    }

    public final synchronized void c(a aVar) {
        this.b = aVar;
        if (this.f23844c && !this.d) {
            aVar.b(this.f23845f, this.f23846g);
        }
    }

    public final synchronized void d(b bVar) {
        this.f23843a = bVar;
        if (this.f23844c && this.d) {
            bVar.e(this.e);
        }
    }

    public final synchronized void e(Parcelable parcelable) {
        if (this.f23844c) {
            return;
        }
        this.f23844c = true;
        this.d = true;
        this.e = parcelable;
        a();
    }
}
