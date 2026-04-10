package j6;

import A3.Q;
import O1.h;
import android.app.Activity;
import android.app.KeyguardManager;
import android.os.UserManager;
import com.xiaomi.camera.basic.Global;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.internal.functions.Functions;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import lf.InterfaceC2906a;
import sf.InterfaceC3339k;

/* JADX INFO: renamed from: j6.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2802g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2802g f23016a;
    public static final /* synthetic */ InterfaceC3339k<Object>[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Zb.a f23017c;
    public static final Zb.a d;

    /* JADX INFO: renamed from: j6.g$a */
    public static final class a extends KeyguardManager.KeyguardDismissCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SingleEmitter<Boolean> f23018a;

        public a(SingleEmitter<Boolean> singleEmitter) {
            this.f23018a = singleEmitter;
        }

        @Override // android.app.KeyguardManager.KeyguardDismissCallback
        public final void onDismissCancelled() {
            this.f23018a.onSuccess(Boolean.FALSE);
        }

        @Override // android.app.KeyguardManager.KeyguardDismissCallback
        public final void onDismissError() {
            this.f23018a.onSuccess(Boolean.FALSE);
        }

        @Override // android.app.KeyguardManager.KeyguardDismissCallback
        public final void onDismissSucceeded() {
            this.f23018a.onSuccess(Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: j6.g$b */
    public static final class b implements InterfaceC2906a<UserManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f23019a = new b();

        /* JADX WARN: Type inference failed for: r1v3, types: [android.os.UserManager, java.lang.Object] */
        @Override // lf.InterfaceC2906a
        public final UserManager invoke() {
            C2802g.f23016a.getClass();
            return Global.getContext().getSystemService(UserManager.class);
        }
    }

    /* JADX INFO: renamed from: j6.g$c */
    public static final class c implements InterfaceC2906a<KeyguardManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f23020a = new c();

        /* JADX WARN: Type inference failed for: r1v3, types: [android.app.KeyguardManager, java.lang.Object] */
        @Override // lf.InterfaceC2906a
        public final KeyguardManager invoke() {
            C2802g.f23016a.getClass();
            return Global.getContext().getSystemService(KeyguardManager.class);
        }
    }

    static {
        v vVar = new v(C2802g.class, "userManager", "getUserManager()Landroid/os/UserManager;", 0);
        E e = D.f23411a;
        b = new InterfaceC3339k[]{e.f(vVar), e.f(new v(C2802g.class, "keyguardManager", "getKeyguardManager()Landroid/app/KeyguardManager;", 0))};
        f23016a = new C2802g();
        b bVar = b.f23019a;
        Zb.a aVar = new Zb.a();
        aVar.f10553a = bVar;
        f23017c = aVar;
        c cVar = c.f23020a;
        Zb.a aVar2 = new Zb.a();
        aVar2.f10553a = cVar;
        d = aVar2;
    }

    public static final void a(Activity activity) {
        l.f(activity, "<this>");
        if (d()) {
            b(activity).subscribe(Functions.emptyConsumer(), new Q(new h(7), 7));
        }
    }

    public static final Single<Boolean> b(Activity activity) {
        l.f(activity, "<this>");
        Single<Boolean> singleCreate = Single.create(new H1.d(activity, 14));
        l.e(singleCreate, "create(...)");
        return singleCreate;
    }

    public static final boolean c() {
        f23016a.getClass();
        UserManager userManager = (UserManager) f23017c.a(b[0]);
        if (userManager != null) {
            return userManager.isManagedProfile();
        }
        return false;
    }

    public static final boolean d() {
        f23016a.getClass();
        KeyguardManager keyguardManager = (KeyguardManager) d.a(b[1]);
        if (keyguardManager != null) {
            return keyguardManager.isKeyguardLocked();
        }
        return false;
    }

    public static final boolean e() {
        if (!d()) {
            return false;
        }
        f23016a.getClass();
        KeyguardManager keyguardManager = (KeyguardManager) d.a(b[1]);
        return keyguardManager != null ? keyguardManager.isDeviceLocked() : false;
    }
}
