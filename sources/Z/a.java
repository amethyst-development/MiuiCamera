package Z;

import a0.C1155a;
import b0.W0;
import com.android.camera.log.Log;
import d0.j;
import e0.q;
import f0.s0;
import g0.C2619b;
import h0.C2666a;
import h2.i;
import j0.C2784a;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f10400a;
    public C2784a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2666a f10401c;

    /* JADX INFO: renamed from: Z.a$a, reason: collision with other inner class name */
    public static class C0155a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f10402a;

        static {
            a aVar = new a();
            try {
                i iVar = new i();
                iVar.f22313a = new C1155a();
                aVar.f10400a = iVar;
                aVar.b = new C2784a();
                f10402a = aVar;
            } catch (Exception e) {
                Log.e("DataRepository", "init error", e);
                throw e;
            }
        }
    }

    public static W0 a() {
        return ((C2784a.C0314a) h()).a();
    }

    @Deprecated
    public static W0 b() {
        return a();
    }

    @Deprecated
    public static q c() {
        return f();
    }

    public static C2666a d() {
        a aVar = C0155a.f10402a;
        if (aVar.f10401c == null) {
            aVar.f10401c = new C2666a();
        }
        return aVar.f10401c;
    }

    @Deprecated
    public static s0 e() {
        return i();
    }

    public static q f() {
        return ((C2784a.C0314a) h()).b;
    }

    public static j g() {
        C2784a.C0314a c0314a = (C2784a.C0314a) h();
        if (c0314a.d == null) {
            c0314a.d = new j(C2784a.b);
        }
        return c0314a.d;
    }

    public static W9.a h() {
        return C0155a.f10402a.b.f22914a;
    }

    public static s0 i() {
        return ((C2784a.C0314a) h()).f22916c;
    }

    public static C2619b j() {
        C2784a.C0314a c0314a = (C2784a.C0314a) h();
        if (c0314a.e == null) {
            c0314a.e = new C2619b(C2784a.f22913f);
        }
        return c0314a.e;
    }
}
