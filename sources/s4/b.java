package s4;

import A.T3;
import A3.D0;
import E2.j;
import V3.InterfaceC1070g;
import V3.InterfaceC1087o0;
import V3.O0;
import V3.W0;
import V3.a1;
import V3.b1;
import V3.c1;
import b0.A0;
import com.android.camera.AutoLockManager;
import com.android.camera.data.data.s;
import com.android.camera.data.data.v;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import com.android.camera2.compat.theme.custom.mm.top.M;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.l0;
import g1.C2621b;
import gd.C2643b;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import j2.C2788b;
import java.lang.ref.WeakReference;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Observer<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28221a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference<BaseModule> f28222c;

    public b(BaseModule baseModule) {
        this.f28222c = new WeakReference<>(baseModule);
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        BaseModule baseModule = this.f28222c.get();
        a1.impl().ifPresent(new C1528o(19));
        if (baseModule == null || !baseModule.getModuleState().w() || baseModule.getModuleCallback() == null || baseModule.getModuleCallback().isActivityPaused()) {
            return;
        }
        if (!v.f0()) {
            c1.impl().ifPresent(new i1.b(5));
            return;
        }
        O0 o0A = O0.a();
        if (!e.d(baseModule.getModuleIndex()) || this.b == 120) {
            return;
        }
        e eVar = (e) Z.a.g().v(e.class);
        if (eVar.b()) {
            return;
        }
        eVar.e(true, false);
        eVar.f28225a.f28223a = s.d();
        int i10 = this.b;
        if (i10 == 160 || i10 == 70 || SessionDescription.SUPPORTED_SDP_VERSION.equals(((l0) Z.a.i().v(l0.class)).getComponentValue(160))) {
            o0A.le(baseModule);
        }
        c1.impl().ifPresent(new C2621b(9));
        baseModule.recheckAndKeepAutoHibernation();
    }

    @Override // io.reactivex.Observer
    @JacocoForceIgnore
    public final void onError(Throwable th2) {
        Optional<a1> optionalImpl = a1.impl();
        if (optionalImpl.isPresent()) {
            optionalImpl.get().onError(th2);
        } else {
            Log.w("CountObserver", "onError - TimeBurstProtocol is null, returning.", new Object[0]);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.Observer
    public final void onNext(Long l8) {
        int i10;
        int i11;
        Long l10 = l8;
        BaseModule baseModule = this.f28222c.get();
        if (baseModule == null) {
            Log.w("CountObserver", "onNext - module is null, returning.", new Object[0]);
            return;
        }
        int iIntValue = l10.intValue();
        if (iIntValue == this.f28221a) {
            c1.impl().ifPresent(new C1638v(9));
            baseModule.playCameraSound(9);
            if (!b1.impl().isPresent() || (i11 = this.b) == 160 || i11 == 70 || ((e) Z.a.g().v(e.class)).b()) {
                InterfaceC1087o0.impl().ifPresent(new D0(iIntValue, 5));
            } else {
                b1.impl().ifPresent(new M5.c(iIntValue, 3));
            }
            InterfaceC1070g.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(12));
            W0.impl().ifPresent(new com.android.camera.fragment.s(26, (byte) 0));
            return;
        }
        if (iIntValue != 0) {
            if (!b1.impl().isPresent() || (i10 = this.b) == 160 || i10 == 70 || ((e) Z.a.g().v(e.class)).b()) {
                baseModule.playCameraSound(7);
                InterfaceC1087o0.impl().ifPresent(new T3(iIntValue, 6));
            } else {
                if (iIntValue > 2) {
                    baseModule.playCameraSound(7);
                }
                b1.impl().ifPresent(new j(iIntValue, 6));
            }
            InterfaceC1070g.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(12));
            return;
        }
        AutoLockManager.a().b();
        b1.impl().ifPresent(new C3315a(baseModule, 0));
        InterfaceC1087o0.impl().ifPresent(new C2788b(2));
        W0.impl().ifPresent(new C2643b(5));
        if (baseModule.getCameraManager().k() == 0 || !baseModule.shouldCheckSatFallbackState()) {
            baseModule.getCameraManager().X0(false);
            if (this.b == 160) {
                baseModule.handleCountDownSnapClickVibrator();
            }
            baseModule.startTimerCapture(120);
            if (baseModule.getModuleIndex() == 167 && ((A0) Z.a.a().v(A0.class)).m(167)) {
                InterfaceC1070g.impl().ifPresent(new C1615j(14));
            }
        } else {
            baseModule.getCameraManager().X0(true);
            Log.w("CountObserver", "capture check in startCount: sat fallback", new Object[0]);
        }
        InterfaceC1070g.impl().ifPresent(new M(12));
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        c1.impl().ifPresent(new d3.i(8));
        if (InterfaceC1087o0.impl().isPresent()) {
            InterfaceC1087o0.impl().get().Ze(7);
        }
    }
}
