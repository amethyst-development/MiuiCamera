package L0;

import A.C0607p0;
import A.C0627t1;
import A3.C0709m1;
import A3.C0741x1;
import A3.C0745z;
import android.graphics.Rect;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import d6.C2203A;
import f0.C2289B;
import f6.C2341f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import w7.C3593b;

/* JADX INFO: renamed from: L0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0929v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<InterfaceC0915g> f4617a = new ArrayList<>();
    public final H b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4618c;
    public final ArrayList<Y> d;

    /* JADX INFO: renamed from: L0.v$a */
    public class a implements Consumer<M0.i> {
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.util.function.Consumer
        @JacocoIgnore(ignore = false, key = "!isSupportDualVideoCameraChoose", type = 0)
        public final void accept(M0.i iVar) {
            C0929v c0929v = C0929v.this;
            c0929v.f4617a.add(c0929v.a(iVar.f5079a));
        }
    }

    public C0929v(Object obj, ArrayList<Y> arrayList, int i10) {
        this.d = arrayList;
        this.f4618c = obj;
        this.b = new H(d0.f(i10));
    }

    public final C0914f a(A a10) {
        int i10 = 0;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
        int i11 = d0.f4576a;
        C2341f c2341fC = null;
        C0914f c0914f = new C0914f(a10, (A) com.android.camera.data.data.v.g().b.a().stream().filter(new c0(a10, 0)).findAny().map(new C0607p0(11)).orElse(null), M0.f.f().c(a10));
        A a11 = c0914f.b;
        H h10 = this.b;
        Rect rectA = h10.a(a11);
        EnumC0933z enumC0933z = c0914f.d;
        int iOrdinal = enumC0933z.ordinal();
        if (iOrdinal == 0) {
            c2341fC = c(M0.g.SUB_SOURCE);
        } else if (iOrdinal == 1) {
            c2341fC = c(M0.g.MAIN_SOURCE);
        } else if (iOrdinal == 2) {
            c2341fC = c(M0.g.REMOTE_SOURCE);
        }
        Log.d("CameraItemManager", "initCameraItemAttri, type: " + enumC0933z + " area: " + rectA, new Object[0]);
        Q0.e eVar = new Q0.e(c2341fC, d0.c(enumC0933z, c0914f.b, c2341fC, rectA), rectA);
        eVar.f7959i.set(h10.f4509a.a());
        c0914f.w(eVar);
        ((C2289B) Z.a.i().v(C2289B.class)).b.a().stream().filter(new C0922n(c0914f, i10)).findFirst().ifPresent(new C0745z(c0914f, 3));
        Log.d("CameraItemManager", "initSelected: ", new Object[0]);
        return c0914f;
    }

    public final ArrayList<InterfaceC0915g> b(boolean z4) {
        synchronized (this.f4618c) {
            try {
                if (this.f4617a.isEmpty() && z4) {
                    e();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this.f4617a;
    }

    public final C2341f c(M0.g gVar) {
        C2341f c2341f;
        synchronized (this.f4618c) {
            try {
                ArrayList<Y> arrayList = this.d;
                if (arrayList == null) {
                    throw new NullPointerException("RenderSource is null");
                }
                c2341f = (C2341f) arrayList.stream().filter(new C0921m(gVar, 0)).findFirst().map(new C0627t1(4)).orElse(null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2341f;
    }

    public final ArrayList<InterfaceC0915g> d() {
        return (ArrayList) b(true).stream().filter(new C0709m1(1)).collect(Collectors.toCollection(new C2203A(9)));
    }

    public final void e() {
        Log.d("CameraItemManager", "initRenderableList: " + M0.f.f().f5072a.toString(), new Object[0]);
        if (this.f4617a.isEmpty()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.n0();
            com.android.camera.data.data.v.g().b.a().forEach(new a());
        }
    }

    public final boolean f() {
        ArrayList<InterfaceC0915g> arrayList = this.f4617a;
        return !arrayList.isEmpty() && arrayList.stream().anyMatch(new C0928u(0));
    }

    public final void g(boolean z4) {
        com.android.camera.data.data.v.g().getClass();
        com.android.camera.data.data.v.g().b.a().forEach(new C0741x1(this, 2));
        synchronized (this.f4618c) {
            try {
                Iterator<InterfaceC0915g> it = d().iterator();
                while (it.hasNext()) {
                    it.next().m(this.b, z4);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
