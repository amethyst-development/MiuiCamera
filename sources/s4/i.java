package s4;

import A.C0534a2;
import A.C0550d3;
import A.C0581k;
import A.C0589l2;
import A.C0612q0;
import A.G;
import A.M;
import A.P1;
import A.RunnableC0609p2;
import A.V0;
import A.b4;
import A3.C0665b0;
import A3.C0733v;
import A3.X;
import Bg.l;
import C3.C0776d;
import S3.g;
import V1.x;
import V3.InterfaceC1070g;
import V3.InterfaceC1087o0;
import V3.L0;
import V3.O0;
import V3.U;
import V3.a1;
import V3.b1;
import V3.c1;
import V9.a;
import Xb.C1119i;
import android.content.Intent;
import b0.C1293d0;
import b0.V;
import cc.C1439d;
import com.android.camera.AutoLockManager;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.fragment.top.D;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.K;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import com.google.android.exoplayer2.C;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.vlog.vv.s;
import e0.q;
import f0.C2322y;
import g1.C2621b;
import gd.C2643b;
import hd.C2701c;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import j2.C2788b;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Optional;
import k2.C2831d;
import r2.C3213c;
import s3.C3305a;
import t4.C3365a;
import w3.C3581a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements a1 {
    public final WeakReference<BaseModule> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1119i f28233c;
    public boolean d;
    public b e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f28232a = 6000000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28234f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f28235g = null;

    public i(BaseModule baseModule) {
        this.b = new WeakReference<>(baseModule);
    }

    public static boolean s(int i10) {
        return v.f0() && e.d(i10);
    }

    @Override // V3.a1
    public final boolean C1() {
        return this.f28235g.c();
    }

    @Override // V3.a1
    public final boolean Ca() {
        return this.d;
    }

    @Override // V3.a1
    public final void F7() {
        this.d = false;
    }

    @Override // V3.a1
    public final String M2() {
        n();
        StringBuilder sb2 = new StringBuilder();
        e eVar = this.f28235g;
        String strA = C0550d3.a(System.currentTimeMillis());
        if (eVar.e == null) {
            eVar.e = strA;
        }
        sb2.append(eVar.e);
        sb2.append("_TIMEBURST");
        sb2.append(this.f28235g.a());
        return sb2.toString();
    }

    @Override // V3.a1
    public final void Qb() {
        boolean z4;
        Disposable disposable;
        int i10 = 10;
        int i11 = 7;
        int i12 = 0;
        BaseModule baseModule = this.b.get();
        if (baseModule == null) {
            return;
        }
        baseModule.keepScreenOnAwhile();
        AutoLockManager autoLockManagerA = AutoLockManager.a();
        autoLockManagerA.f12063f.a(autoLockManagerA.f12064g);
        n();
        this.f28235g.b = true;
        O0 o0A = O0.a();
        if (o0A == null || !this.f28235g.b()) {
            z4 = true;
        } else {
            o0A.onFinish();
            z4 = false;
        }
        a4.d.impl().ifPresent(new G(27));
        C3581a c3581a = (C3581a) baseModule.getFlashAsdManager();
        c3581a.getClass();
        l.u(CameraSchedulers.sMainThreadScheduler, new s(c3581a, 12));
        T3.a.impl().ifPresent(new C2322y(baseModule, 4));
        this.f28234f = -1;
        this.d = false;
        b1.impl().ifPresent(new X(z4, 5));
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_timer_burst_taken";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        int iD = com.android.camera.data.data.s.d();
        e eVar = this.f28235g;
        iVar.a(new C3365a(((C3305a) baseModule.getAppStateMgr()).e, iD, eVar.a() - 1, ((C3305a) baseModule.getAppStateMgr()).f28149g, eVar.f28225a.b));
        iVar.d();
        this.f28235g.e(false, false);
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.G0() && o.S()) {
            a.c.f9015l.b(false);
        }
        if (baseModule.getCameraManager().r() != null) {
            baseModule.getCameraManager().N().L(false);
            baseModule.lockScreenOrientation(false);
        }
        C1119i c1119i = this.f28233c;
        if (c1119i != null && (disposable = c1119i.f10120a) != null && !disposable.isDisposed()) {
            InterfaceC1087o0.impl().ifPresent(new C2788b(2));
            this.f28233c.a();
        }
        AutoLockManager.a().b();
        c1.impl().ifPresent(new g5.c(i11));
        InterfaceC1070g.impl().ifPresent(new C2621b(i10));
        c1.impl().ifPresent(new i1.b(6));
        if (((C3305a) baseModule.getAppStateMgr()).e) {
            baseModule.exitAutoHibernation();
            InterfaceC1070g.impl().ifPresent(new C0534a2(i12));
        }
        U.impl().ifPresent(new C1638v(i10));
        S3.d.impl().ifPresent(new C2701c(i11));
    }

    @Override // V3.a1
    public final boolean R1(long j10) {
        BaseModule baseModule = this.b.get();
        if (!n().b()) {
            this.d = false;
            tryRemoveCountDownMessage();
            return baseModule.getCameraManager().D() == 3 && System.currentTimeMillis() - j10 < BaseModule.CAPTURE_DURATION_THRESHOLD;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - ((C3305a) baseModule.getAppStateMgr()).f28146a > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            ((C3305a) baseModule.getAppStateMgr()).f28146a = jCurrentTimeMillis;
            b4.c(Global.getContext(), Aa.c.timerburst_pressed_hint, false);
        } else {
            Qb();
        }
        return true;
    }

    @Override // V3.a1
    public final int Sg(int i10, boolean z4) {
        e eVarN = n();
        if (!z4) {
            eVarN.getClass();
            return i10;
        }
        if (eVarN.f28228g == -1) {
            eVarN.f28228g = i10;
        }
        return eVarN.f28228g;
    }

    @Override // V3.a1
    public final int Ug(int i10) {
        int intExtra;
        BaseModule baseModule = this.b.get();
        if (baseModule == null) {
            return 0;
        }
        K moduleCallback = baseModule.getModuleCallback();
        Intent broadcastIntent = baseModule.getBroadcastIntent();
        if (broadcastIntent != null && !broadcastIntent.hasExtra("android.intent.extra.TIMER_DURATION_SECONDS")) {
            broadcastIntent = null;
        }
        if (broadcastIntent != null) {
            intExtra = broadcastIntent.getIntExtra("android.intent.extra.TIMER_DURATION_SECONDS", -1);
        } else if (moduleCallback == null || moduleCallback.Zb() == null) {
            intExtra = 0;
        } else {
            Intent intent = moduleCallback.Zb().f10117a;
            intExtra = intent == null ? -1 : intent.getIntExtra("android.intent.extra.TIMER_DURATION_SECONDS", -1);
        }
        if (intExtra == -1) {
            if (i10 != 100 || !o.L()) {
                int i11 = this.f28234f;
                return i11 != -1 ? i11 : v.d();
            }
            int iD = v.d();
            if (iD != 0) {
                return iD;
            }
            return 3;
        }
        if (broadcastIntent != null) {
            broadcastIntent.removeExtra("android.intent.extra.TIMER_DURATION_SECONDS");
        } else {
            baseModule.getActivityOpt().ifPresent(new C2788b(3));
        }
        if (intExtra == 0) {
            return 0;
        }
        int i12 = 5;
        if (intExtra != 5) {
            i12 = 10;
            if (intExtra != 10) {
                return 3;
            }
        }
        return i12;
    }

    @Override // V3.a1
    public final boolean Yd() {
        return this.f28235g.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020b  */
    @Override // V3.a1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z9(int i10) {
        int iB;
        BaseModule baseModule;
        int iUg = Ug(i10);
        int i11 = 1;
        boolean z4 = iUg > 0;
        n();
        Log.i("TimerBurstManager", "isInShotting: " + this.f28235g.b() + "\n(20:volume 10:shutter 120:timer) triggerMode:  " + i10 + ",isMenuTimer = " + z4, new Object[0]);
        if (!s(this.b.get().getModuleIndex())) {
            if (!z4) {
                return false;
            }
            if (!Z.a.i().f21957x && this.b.get().canStartCount()) {
                xd(iUg, i10);
                if (i10 != 70 && this.d) {
                    b1.impl().ifPresent(new C0776d(iUg, 2));
                }
            }
            return true;
        }
        BaseModule baseModule2 = this.b.get();
        n();
        if (!this.f28235g.b() && ((i10 == 10 || i10 == 20 || i10 == 40 || i10 == 90 || i10 == 100 || i10 == 110 || i10 == 150 || i10 == 170) && !z4)) {
            if (l4.C.q()) {
                Log.d("TimerBurstManager", "checkStopCountDown: low storage", new Object[0]);
                return true;
            }
            baseModule2.keepScreenOn();
            c1.impl().ifPresent(new C1638v(9));
            this.f28235g.e(true, false);
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.G0() && o.S()) {
                a.c.f9015l.a();
            }
            baseModule2.lockScreenOrientation(true);
            e eVar = this.f28235g;
            eVar.getClass();
            eVar.f28225a.f28223a = com.android.camera.data.data.s.d();
            O0.impl().ifPresent(new P1(baseModule2, 26));
            c1.impl().ifPresent(new C2643b(6));
            baseModule2.recheckAndKeepAutoHibernation();
            C1439d.f().r();
            q qVarF = Z.a.f();
            iB = qVarF.B(qVarF.f21573r);
            this.f28232a = 6000000L;
            if (iB == 163) {
            }
            Log.d("TimerBurstManager", M.e((this.f28232a / 1000) / 1000, "MB", new StringBuilder("Default PictureSize is: ")), new Object[0]);
            baseModule = this.b.get();
            if (!this.f28235g.d) {
            }
            baseModule.keepScreenOn();
            int iC = com.android.camera.data.data.s.c();
            if (baseModule.canStartCount()) {
            }
            return this.f28235g.d;
        }
        if (this.f28235g.b() && i10 == 120) {
            InterfaceC1070g.impl().ifPresent(new C3213c(this, i11));
            c1.impl().ifPresent(new g5.c(8));
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.f4()) {
                L0.impl().ifPresent(new h());
            }
        } else if (this.f28235g.b() && i10 != 120) {
            Qb();
            return true;
        }
        q qVarF2 = Z.a.f();
        iB = qVarF2.B(qVarF2.f21573r);
        this.f28232a = 6000000L;
        if (iB == 163) {
            if (iB == 167) {
                Optional map = Z.a.a().t(V.class).map(new C0733v(iB, 1));
                Boolean bool = Boolean.FALSE;
                if (((Boolean) map.orElse(bool)).booleanValue()) {
                    this.f28232a = 8000000L;
                }
                if (((Boolean) Z.a.a().t(C1293d0.class).map(new C0581k(23)).orElse(bool)).booleanValue()) {
                    this.f28232a = 12000000L;
                }
            }
        } else if (com.android.camera.data.data.h.w0()) {
            this.f28232a = 2000000L;
        }
        Log.d("TimerBurstManager", M.e((this.f28232a / 1000) / 1000, "MB", new StringBuilder("Default PictureSize is: ")), new Object[0]);
        baseModule = this.b.get();
        if (!this.f28235g.d || !z4) {
            baseModule.keepScreenOn();
            int iC2 = com.android.camera.data.data.s.c();
            if (baseModule.canStartCount()) {
                xd(iC2, 120);
            }
            return this.f28235g.d;
        }
        e eVar2 = this.f28235g;
        eVar2.getClass();
        eVar2.f28225a.f28223a = com.android.camera.data.data.s.d();
        if (!baseModule.canStartCount()) {
            return true;
        }
        xd(iUg, 10);
        if (!this.d) {
            return true;
        }
        b1.impl().ifPresent(new C0776d(iUg, 2));
        return true;
    }

    @Override // V3.a1
    public final boolean isInCountDown() {
        Disposable disposable;
        C1119i c1119i = this.f28233c;
        return (c1119i == null || (disposable = c1119i.f10120a) == null || disposable.isDisposed()) ? false : true;
    }

    @Override // V3.a1
    public final boolean isShooting() {
        return n().b();
    }

    @Override // V3.a1
    public final int lg(int i10) {
        e eVarN = n();
        if (eVarN.f28227f == -1) {
            eVarN.f28227f = i10;
        }
        return eVarN.f28227f;
    }

    public final b m() {
        if (this.e == null) {
            this.e = new b(this.b.get());
        }
        return this.e;
    }

    public final e n() {
        if (this.f28235g == null) {
            this.f28235g = (e) Z.a.g().v(e.class);
        }
        return this.f28235g;
    }

    @Override // V3.a1
    public final void onComplete() {
        this.d = false;
        this.f28234f = -1;
        tryRemoveCountDownMessage();
        BaseModule baseModule = this.b.get();
        if (baseModule == null) {
            return;
        }
        b1.impl().ifPresent(new C3315a(baseModule, 1));
        a4.d.impl().ifPresent(new x(29));
        Log.d("TimerBurstManager", "onComplete", new Object[0]);
    }

    @Override // V3.a1
    @JacocoForceIgnore
    public final void onError(Throwable th2) {
        this.d = false;
        this.f28234f = -1;
        Log.e("TimerBurstManager", A.X.j(th2, new StringBuilder("onError: ")), new Object[0]);
    }

    @Override // V3.a1
    public final void p2(long j10) {
        n();
        BaseModule baseModule = this.b.get();
        if (baseModule != null && s(baseModule.getModuleIndex())) {
            e eVar = this.f28235g;
            c cVar = eVar.f28225a;
            final int i10 = cVar.f28223a;
            long j11 = cVar.b;
            if (i10 <= 1) {
                l.u(CameraSchedulers.sMainThreadScheduler, new Runnable() { // from class: s4.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        a1.impl().ifPresent(new C0612q0(i10, 4));
                    }
                });
                return;
            }
            if (eVar.b()) {
                StringBuilder sbC = C0589l2.c(j11, "dealTimerBurst: TimerTask", "   now:");
                sbC.append(j10);
                Log.i("TimerBurstManager", sbC.toString(), new Object[0]);
                e eVar2 = this.f28235g;
                eVar2.f28225a.f28223a = i10 - 1;
                if (i10 > 1) {
                    eVar2.d = true;
                }
                l.u(CameraSchedulers.sMainThreadScheduler, new V0(3));
            }
        }
    }

    @Override // V3.a1
    public final void pd(int i10) {
        this.f28234f = i10;
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(a1.class, this);
    }

    @Override // V3.a1
    public final void tryRemoveCountDownMessage() {
        if (this.b.get() != null && isInCountDown()) {
            this.f28234f = -1;
            this.f28233c.a();
            this.f28233c = null;
            l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0609p2(4));
        }
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(a1.class, this);
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [s4.f] */
    @Override // V3.a1
    public final void xd(int i10, final int i11) {
        BaseModule baseModule = this.b.get();
        n();
        if (baseModule == null || !baseModule.canStartCount()) {
            return;
        }
        if ((i11 == 160 || i11 == 70) && this.f28235g.b()) {
            return;
        }
        this.d = true;
        if (!baseModule.checkShutterCondition()) {
            this.d = false;
            if (l4.C.q()) {
                if (this.f28235g.c()) {
                    baseModule.getActivityOpt().ifPresent(new C2831d(2));
                }
                Qb();
                return;
            } else {
                if (i11 == 120) {
                    l.v(CameraSchedulers.sMainThreadScheduler, new M.c(this, baseModule, i10, i11), 300L);
                    return;
                }
                return;
            }
        }
        if (i11 != 120 || this.f28235g.b()) {
            if (Z.a.g().f20609l) {
                baseModule.getModuleState().q(120);
            } else {
                baseModule.getModuleState().q(i11);
            }
            if (!this.f28235g.d) {
                baseModule.handleCountDownSnapClickVibrator();
            }
            tryRemoveCountDownMessage();
            Log.d("TimerBurstManager", "startCount: " + i10, new Object[0]);
            e eVar = this.f28235g;
            c cVar = eVar.f28225a;
            int i12 = cVar.f28223a;
            long j10 = cVar.b;
            if (i12 > 1 && eVar.c()) {
                int i13 = (l4.C.h() - 209715200) / this.f28232a > 180 / j10 ? 8 : 0;
                c1.impl().ifPresent(new D(i13, 1));
                InterfaceC1070g.impl().ifPresent(new Zc.a(i13, 1));
            }
            AutoLockManager autoLockManagerA = AutoLockManager.a();
            autoLockManagerA.f12063f.a(autoLockManagerA.f12064g);
            this.f28233c = new C1119i();
            m().f28221a = i10;
            m().b = i11;
            c1.impl().ifPresent(new C1638v(9));
            C1119i c1119i = this.f28233c;
            c1119i.f10121c = i10;
            c1119i.d = new Action() { // from class: s4.f
                @Override // io.reactivex.functions.Action
                public final void run() {
                    i iVar = this.f28230a;
                    iVar.getClass();
                    if (o.L()) {
                        Optional.ofNullable(iVar.b.get()).map(new A3.V(21)).map(new C0665b0(25)).ifPresent(new com.android.camera2.compat.theme.custom.mm.top.M(13));
                    }
                    a4.d.impl().ifPresent(new x(29));
                    Log.d("TimerBurstManager", "CountDown has been canceled. mode " + i11, new Object[0]);
                }
            };
            c1119i.f10124h = 200;
            c1119i.e = 1;
            c1119i.b(m());
        }
    }
}
