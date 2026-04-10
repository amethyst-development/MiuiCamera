package F0;

import A.A;
import A.C0589l2;
import A.O;
import A.P0;
import A3.C0742y;
import Q1.d;
import S3.g;
import V3.B;
import V3.L0;
import V3.M0;
import android.app.Presentation;
import androidx.view.Lifecycle;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import e0.q;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import j0.C2784a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d.InterfaceC0089d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile g f2529g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Disposable f2530a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f2531c;
    public int d;
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Presentation f2532f;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2533a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            f2533a = iArr;
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2533a[Lifecycle.Event.ON_DESTROY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static Method b(Class cls, Class... clsArr) throws NoSuchMethodException {
        while (cls != null) {
            try {
                Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
                cls = cls.getSuperclass();
            }
        }
        throw new NoSuchMethodException("Method currentActivityThread with parameters " + Arrays.asList(clsArr) + " not found in " + cls);
    }

    public static g c() {
        if (f2529g == null) {
            synchronized (g.class) {
                try {
                    if (f2529g == null) {
                        f2529g = new g();
                    }
                } finally {
                }
            }
        }
        return f2529g;
    }

    public static void e(int i10, String str) {
        if (Q1.e.c().f7980a.f7975a != i10) {
            Q1.d dVar = Q1.e.c().f7980a;
            dVar.getClass();
            Locale locale = Locale.ROOT;
            StringBuilder sbB = C0589l2.b(dVar.f7975a, i10, "setState ", " -> ", " , reason: ");
            sbB.append(str);
            Log.v("FoldState", sbB.toString());
            if (dVar.f7975a != i10) {
                dVar.f7975a = i10;
            }
            boolean zD = Q1.e.c().d();
            B.impl().ifPresent(new P0(18));
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.d()) {
                c().getClass();
                try {
                    Class<?> cls = Class.forName("android.app.ActivityThread");
                    cls.getDeclaredMethod("setSupportSmartOrient", Boolean.TYPE).invoke(b(cls, new Class[0]).invoke(null, null), Boolean.valueOf(zD));
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                    Log.e("FlatSelfieManager", "setSmartOrientEnable: " + e.getMessage(), new Object[0]);
                }
                Log.d("FlatSelfieManager", O.b("setSmartOrientEnable ", zD), new Object[0]);
            }
        }
    }

    public final void a() {
        g.a.f8386a.d(M0.class).ifPresent(new A(22));
        if (this.f2532f != null) {
            Log.d("FlatSelfieManager", "cancel " + this.f2532f + ", caller: " + DumpTrace.getCallers(5), new Object[0]);
            this.f2532f.cancel();
            this.f2532f = null;
        }
    }

    public final void d() {
        a();
        Disposable disposable = this.f2530a;
        if (disposable != null && !disposable.isDisposed()) {
            this.f2530a.dispose();
        }
        if (Q1.e.c().a() == 5) {
            Q1.e.c().e(6);
            e(1, "interruptSwitch");
            ((C2784a.C0314a) Z.a.h()).b.W(0);
        } else {
            C3299k.h(false);
            e(0, "interruptSwitch");
            q qVar = ((C2784a.C0314a) Z.a.h()).b;
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            qVar.W(C3594c.c() ? 1 : this.d);
        }
        this.e = true;
    }

    public final boolean f() {
        int i10 = 0;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.f4() && com.android.camera.data.data.j.I()) {
            com.android.camera.data.data.j.o0(false);
            L0.impl().ifPresent(new C0742y(14));
        }
        a();
        Disposable disposable = this.f2530a;
        if (disposable != null && !disposable.isDisposed()) {
            this.f2530a.dispose();
        }
        if (Q1.e.c().f7980a.f7975a == 0) {
            if (!Q1.e.c().e(6)) {
                return false;
            }
            this.f2530a = Observable.timer(5000L, TimeUnit.MILLISECONDS, CameraSchedulers.sMainThreadScheduler).subscribe(new d(0));
            e(1, "switchDisplay");
        } else {
            if (!Q1.e.c().e(5)) {
                return false;
            }
            this.f2530a = Observable.timer(C3594c.c() ? 0 : 5000, TimeUnit.MILLISECONDS, CameraSchedulers.sMainThreadScheduler).subscribe(new e(i10));
            e(0, "switchDisplay");
        }
        this.e = true;
        return true;
    }

    @Override // Q1.d.InterfaceC0089d
    public final void onFoldStateChange(int i10, int i11, boolean z4) {
        int i12 = 18;
        if (z4) {
            return;
        }
        if (i10 != -1) {
            if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3) {
                if (Q1.e.c().d()) {
                    g gVarC = c();
                    gVarC.getClass();
                    e(0, "resetState");
                    gVarC.a();
                    q qVar = ((C2784a.C0314a) Z.a.h()).b;
                    boolean z7 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    qVar.W(C3594c.c() ? 1 : gVarC.d);
                    B.impl().ifPresent(new A.B(i12));
                }
            } else if (i10 == 4 && Q1.e.c().d()) {
                c().getClass();
                e(1, "reverseState");
                B.impl().ifPresent(new A.B(i12));
            }
        } else {
            Log.w("FlatSelfieManager", "state error", new Object[0]);
        }
        Log.d("FlatSelfieManager", "applyStateChange, than selfie state :" + Q1.e.c().f7980a.f7975a, new Object[0]);
    }
}
