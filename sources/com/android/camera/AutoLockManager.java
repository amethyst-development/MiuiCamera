package com.android.camera;

import A.C0572i0;
import A.C0589l2;
import A.RunnableC0567h0;
import Bg.l;
import Wb.f;
import Xb.A;
import androidx.annotation.NonNull;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.rx.CameraSchedulers;

/* JADX INFO: loaded from: classes.dex */
public class AutoLockManager implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile AutoLockManager f12060h;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12062c;
    public Camera e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f12061a = C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A f12063f = new A();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0572i0 f12064g = new C0572i0(this, 0);
    public final boolean d = f.c("camera_always_keep_screen_on", false);

    private AutoLockManager() {
        int iE = f.e("camera.debug.hibernation_timeout_seconds", 0) * 1000;
        long j10 = iE > 0 ? iE : 180000L;
        this.b = j10;
        StringBuilder sbC = C0589l2.c(j10, "mHibernationTimeOut = ", ", mScreenOffTimeOut = ");
        sbC.append(this.f12061a);
        Log.v("AutoLockManager", sbC.toString());
        l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0567h0(this, 0));
    }

    public static AutoLockManager a() {
        if (f12060h == null) {
            synchronized (AutoLockManager.class) {
                try {
                    if (f12060h == null) {
                        f12060h = new AutoLockManager();
                    }
                } finally {
                }
            }
        }
        return f12060h;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b() {
        if (this.d || this.f12062c) {
            return;
        }
        long j10 = this.f12061a;
        long j11 = this.b;
        if (j11 >= j10) {
            return;
        }
        A a10 = this.f12063f;
        C0572i0 c0572i0 = this.f12064g;
        a10.a(c0572i0);
        Camera camera = this.e;
        if (camera == null || camera.isRecording() || camera.isStreaming()) {
            return;
        }
        a10.c(c0572i0, CameraSchedulers.sCameraWorkScheduler, j11);
        Log.v("AutoLockManager", "send MSG_HIBERNATE");
    }

    public final void c() {
        this.f12063f.b();
        Log.v("AutoLockManager", "removeMessage");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
        this.e = null;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onPause(@NonNull LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
        Log.d("AutoLockManager", "onPause: ", new Object[0]);
        this.f12062c = true;
        c();
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onResume(@NonNull LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
        Log.d("AutoLockManager", "onResume: ", new Object[0]);
        this.f12062c = false;
        l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0567h0(this, 0));
    }
}
