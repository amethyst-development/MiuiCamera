package q3;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import androidx.core.location.LocationManagerCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements InterfaceC3176a {
    public static b e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC3176a f27599a = new c();
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27600c;
    public boolean d;

    public interface a {
        void a();

        void b(Location location);
    }

    /* JADX INFO: renamed from: q3.b$b, reason: collision with other inner class name */
    public static class C0384b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f27601a;
        public long b;
    }

    public static boolean h(Context context) {
        return LocationManagerCompat.isLocationEnabled((LocationManager) context.getSystemService(LocationManager.class));
    }

    public static b j() {
        if (e == null) {
            e = new b();
        }
        return e;
    }

    @Override // q3.InterfaceC3176a
    public final C0384b a(Location location) {
        return this.f27599a.a(location);
    }

    @Override // q3.InterfaceC3176a
    public final Location b() {
        return this.f27599a.b();
    }

    @Override // q3.InterfaceC3176a
    public final Location c() {
        return this.f27599a.c();
    }

    @Override // q3.InterfaceC3176a
    public final void d(a aVar) {
        this.f27599a.d(aVar);
    }

    @Override // q3.InterfaceC3176a
    public final Location e() {
        return this.f27599a.e();
    }

    @Override // q3.InterfaceC3176a
    public final void f(boolean z4) {
        this.f27599a.f(z4);
    }

    @Override // q3.InterfaceC3176a
    public final void g(a aVar) {
        this.f27599a.g(aVar);
    }

    public final void i() {
        if (!this.b || !this.f27600c) {
            if (this.f27599a instanceof c) {
                return;
            }
            this.f27599a = new c();
        } else {
            if (this.f27599a instanceof d) {
                return;
            }
            d dVar = new d();
            this.f27599a = dVar;
            dVar.f(this.d);
        }
    }
}
