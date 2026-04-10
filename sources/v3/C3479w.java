package v3;

import A.C0644w3;
import A.W;
import A.b4;
import A3.O;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import P5.L;
import P5.M;
import P5.a1;
import V3.InterfaceC1064d;
import V3.InterfaceC1086o;
import V3.O0;
import V3.c1;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import cc.C1439d;
import com.android.camera.BatteryDetector;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.K;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.android.camera2.compat.theme.custom.mm.top.g1;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import d6.C2215h;
import d6.I;
import d6.J;
import e6.C2261e;
import e6.i;
import e6.l;
import f0.s0;
import f0.t0;
import fb.C2587b;
import fb.InterfaceC2586a;
import gd.C2643b;
import h0.C2669d;
import hd.C2701c;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import j2.C2788b;
import j6.C2801f;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import k2.C2831d;
import l5.C2883c;
import s3.InterfaceC3314j;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: v3.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3479w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<InterfaceC2586a> f29072a;
    public Disposable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3453E f29073c;
    public PublishSubject<Integer> d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l.a f29075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f29078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f29080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f29081m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f29082n;

    public C3479w(Camera2Module camera2Module) {
        this.f29072a = new WeakReference<>(camera2Module);
    }

    public static void d() {
        InterfaceC1086o.impl().ifPresent(new C2883c(5));
    }

    public static boolean e(int i10) {
        if (i10 == 173) {
            return !Z.a.i().f21932B;
        }
        t0 t0Var = (t0) Z.a.i().v(t0.class);
        return t0Var != null && (t0Var.f21966i || t0Var.g());
    }

    public static boolean j(int i10) {
        return i10 == 163 || i10 == 228;
    }

    public final void a(boolean z4) {
        boolean z7;
        InterfaceC2586a interfaceC2586a = this.f29072a.get();
        if (interfaceC2586a == null) {
            return;
        }
        K moduleCallback = interfaceC2586a.getModuleCallback();
        InterfaceC3314j cameraManager = interfaceC2586a.getCameraManager();
        t0 t0Var = (t0) Z.a.i().v(t0.class);
        boolean z10 = false;
        boolean z11 = moduleCallback == null || moduleCallback.isActivityPaused();
        if (t0Var != null && C0998h.a1(cameraManager.getCapabilities()) && !z11) {
            t0Var.f21966i = false;
            AbstractC0984a abstractC0984aR = cameraManager.r();
            if (abstractC0984aR != null && abstractC0984aR.Z()) {
                cameraManager.N().P(0);
            }
        }
        De.c cVar = De.c.f1938a;
        if (t0Var != null && t0Var.g()) {
            InterfaceC1064d.impl().ifPresent(new C2701c(9));
            if (!z11 && !C3593b.P()) {
                if (t0Var.f21967j) {
                    return;
                }
                C1439d.f().r();
                moduleCallback.Cf().w(cVar, Boolean.TRUE);
                return;
            }
            if (z11 || !C3593b.P()) {
                return;
            }
            t0Var.f21968k = true;
            interfaceC2586a.stopCameraSound();
            interfaceC2586a.playCameraSound(0);
            interfaceC2586a.animateCapture();
            C1439d.f().r();
            return;
        }
        if (z11 || interfaceC2586a.isDeparted()) {
            z7 = false;
        } else {
            if (C3593b.P() || !(C0998h.a1(cameraManager.getCapabilities()) || C0998h.Y0(cameraManager.getCapabilities()) || C0998h.m3(cameraManager.getCapabilities()))) {
                if (t0Var == null || (!t0Var.e() && !t0Var.f21969l)) {
                    interfaceC2586a.animateCapture();
                    if (t0Var != null) {
                        t0Var.f21969l = true;
                    }
                }
                if (t0Var == null || !t0Var.f21968k) {
                    Log.v("NightManager", "SuperNightEventConsumer: playCameraSound.");
                    if (t0Var != null) {
                        t0Var.f21968k = true;
                    }
                    interfaceC2586a.stopCameraSound();
                    interfaceC2586a.playCameraSound(0);
                }
            } else {
                if (t0Var == null || !t0Var.f21967j) {
                    moduleCallback.Cf().w(cVar, Boolean.TRUE);
                    z7 = true;
                }
                C1439d.f().r();
            }
            z7 = false;
            C1439d.f().r();
        }
        O0.impl().ifPresent(new O(z4, 3));
        if (Z.a.f().Q() && cameraManager.x0()) {
            z10 = true;
        }
        if (t0Var == null || z7 || !z10 || z11 || !C3594c.f29863i) {
            return;
        }
        boolean z12 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.x1()) {
            return;
        }
        if (t0Var.f21969l) {
            moduleCallback.Cf().w(cVar, Boolean.FALSE);
        } else {
            moduleCallback.Cf().w(cVar, Boolean.TRUE);
        }
        C1439d.f().r();
        t0Var.f21967j = true;
    }

    public final int b() {
        if (f()) {
            return this.f29080l - 2;
        }
        return 0;
    }

    public final boolean c() {
        InterfaceC2586a interfaceC2586a = this.f29072a.get();
        if (interfaceC2586a == null || interfaceC2586a.getModuleIndex() != 173 || Z.a.i().f21932B) {
            return false;
        }
        if (!Z.a.f().Q() && C3594c.f29863i) {
            P9.c.b().i(bc.f.b);
        }
        if (Z.a.f().P() && !Z.a.i().E()) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.s1()) {
                if (C3593b.P()) {
                    interfaceC2586a.playCameraSound(0);
                }
                return false;
            }
        }
        if (Z.a.i().E()) {
            PublishSubject<Integer> publishSubject = this.d;
            if (publishSubject != null) {
                publishSubject.onNext(4);
            }
            return false;
        }
        Disposable disposable = this.b;
        if (disposable != null && !disposable.isDisposed()) {
            this.b.dispose();
            this.b = null;
        }
        boolean z7 = this.f29079k;
        boolean z10 = !z7;
        if (!z7) {
            Log.d("NightManager", "SuperNight: force trigger shutter animation, sound and post saving", new Object[0]);
        }
        if (Xb.G.c()) {
            a(z10);
        } else {
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Ka.m(this, z10, 2));
        }
        return true;
    }

    public final boolean f() {
        return this.f29080l >= 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(CaptureResult captureResult, a1.a aVar, boolean z4) {
        C2261e c2261e;
        int iB;
        InterfaceC2586a interfaceC2586a;
        InterfaceC2586a interfaceC2586a2;
        t0 t0Var;
        C2261e c2261e2;
        int unsignedLong;
        int i10 = 4;
        int i11 = 1;
        WeakReference<InterfaceC2586a> weakReference = this.f29072a;
        InterfaceC2586a interfaceC2586a3 = weakReference.get();
        if (interfaceC2586a3 == null || captureResult == null || aVar == null) {
            return;
        }
        if (C0998h.j2(interfaceC2586a3.getCameraManager().getCapabilities()) && aVar.f7001H && !z4) {
            return;
        }
        InterfaceC2586a interfaceC2586a4 = weakReference.get();
        if (interfaceC2586a4 != null && interfaceC2586a4.getModuleIndex() == 173) {
            InterfaceC3314j cameraManager = interfaceC2586a4.getCameraManager();
            this.f29079k = false;
            if (!Z.a.i().f21932B) {
                t0 t0Var2 = (t0) Z.a.i().v(t0.class);
                if (Z.a.f().Q() && t0Var2 == null) {
                    byte[] bArrI = aVar.f7003J;
                    if (bArrI == null) {
                        bArrI = M.i(captureResult);
                    }
                    if (bArrI != null && bArrI.length > 68) {
                        t0Var = t0Var2;
                        unsignedLong = (int) (Byte.toUnsignedLong(bArrI[bArrI.length - 4]) + ((long) ((int) (((long) ((int) (((long) ((int) (((long) 0) + (Byte.toUnsignedLong(bArrI[bArrI.length - 1]) << 24)))) + (Byte.toUnsignedLong(bArrI[bArrI.length - 2]) << 16)))) + (Byte.toUnsignedLong(bArrI[bArrI.length - 3]) << 8)))));
                    } else {
                        t0Var = t0Var2;
                        unsignedLong = 0;
                    }
                    s0 s0VarI = Z.a.i();
                    s0VarI.f21931A = unsignedLong;
                    Log.d("DataItemRunning", "initMultiFrameTotalCaptureDuration: " + s0VarI.f21931A, new Object[0]);
                } else {
                    t0Var = t0Var2;
                }
                if (!Z.a.f().Q()) {
                    Log.d("NightManager", "prepareSuperNight: startCpuBoost", new Object[0]);
                    if (C3594c.f29863i) {
                        bc.f.b = P9.c.b().f(0, 4);
                    }
                }
                if (Z.a.f().P()) {
                    boolean z7 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.s1() || Z.a.i().E()) {
                        if (t0Var != null && C0998h.a1(cameraManager.getCapabilities()) && (c2261e2 = t0Var.f21962c) != null && !cameraManager.x0()) {
                            int i12 = c2261e2.f21612c;
                            if (i12 == 7) {
                                cameraManager.N().P(6);
                            } else if (i12 == 6) {
                                cameraManager.N().P(2);
                            } else if (i12 == 2) {
                                cameraManager.N().P(5);
                            } else if (i12 == 1) {
                                cameraManager.N().P(1);
                            }
                        }
                        if (this.f29073c == null) {
                            this.f29073c = new C3453E(interfaceC2586a4);
                        }
                        if (Z.a.i().E()) {
                            PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
                            this.d = publishSubjectCreate;
                            this.b = publishSubjectCreate.observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(this.f29073c);
                            Log.d("NightManager", "prepareSuperNight: emitter STATE START", new Object[0]);
                            this.d.onNext(1);
                        } else {
                            if (t0Var != null && t0Var.e()) {
                                interfaceC2586a4.animateCapture();
                            }
                            aVar.f7011S = System.currentTimeMillis();
                            if (t0Var != null) {
                                aVar.f7010R = t0Var.b();
                            }
                            if (t0Var == null || !t0Var.g()) {
                                if (t0Var != null && C0998h.a1(cameraManager.getCapabilities())) {
                                    t0Var.f21966i = true;
                                }
                                O0.impl().ifPresent(new g5.c(10));
                                this.b = Observable.just(300, 2000).flatMap(new C2669d(i11)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(this.f29073c);
                            } else {
                                if (!this.f29082n) {
                                    this.e = true;
                                    c1.impl().ifPresent(new com.android.camera2.compat.theme.custom.mm.top.M(15));
                                }
                                InterfaceC1064d.impl().ifPresent(new d3.i(12));
                            }
                        }
                    }
                }
            } else if (C0998h.a1(cameraManager.getCapabilities())) {
                cameraManager.N().P(0);
            }
        }
        if (!f() && (interfaceC2586a2 = weakReference.get()) != null && !interfaceC2586a2.isRepeatingRequestInProgress()) {
            if (com.android.camera.data.data.o.g0(interfaceC2586a2.getModuleIndex())) {
                aVar.f7007O = "icon_disabled";
                aVar.f7006N = true;
            } else if (j(interfaceC2586a2.getModuleIndex()) && !com.android.camera.data.data.o.C()) {
                aVar.f7007O = "setting_off";
                aVar.f7006N = true;
            }
            InterfaceC2586a interfaceC2586a5 = weakReference.get();
            if (interfaceC2586a5 != null && ((j(interfaceC2586a5.getModuleIndex()) || interfaceC2586a5.getModuleIndex() == 173) && !this.f29076h)) {
                boolean z10 = BatteryDetector.f12065j;
                if (BatteryDetector.a.f12072a.a(5)) {
                    b4.c(Global.getContext(), C2587b.close_night_algo_toast_low_power, false);
                    this.f29076h = true;
                }
            }
            if (!Z.a.i().f21932B) {
                if (!aVar.f6999F) {
                    t0 t0Var3 = (t0) Z.a.i().v(t0.class);
                    e0.q qVarF = Z.a.f();
                    if (qVarF.B(qVarF.f21573r) == 173) {
                        boolean z11 = C3593b.f29847h;
                        if (!C3593b.C0436b.f29857a.I1() && !C0998h.a1(weakReference.get().getCameraManager().getCapabilities()) && t0Var3 != null && t0Var3.g()) {
                            this.e = true;
                            c1.impl().ifPresent(new g1(this, 7));
                        }
                    }
                }
            }
        }
        if (!f() && (interfaceC2586a = weakReference.get()) != null && interfaceC2586a.getModuleIndex() != 182 && interfaceC2586a.getModuleIndex() != 186 && interfaceC2586a.getModuleIndex() != 205 && this.f29081m && aVar.f6996C && !this.e && !this.f29082n) {
            this.f29078j = true;
            c1.impl().ifPresent(new C2788b(i10));
        }
        InterfaceC2586a interfaceC2586a6 = weakReference.get();
        if (interfaceC2586a6 != null) {
            InterfaceC3314j cameraManager2 = interfaceC2586a6.getCameraManager();
            t0 t0Var4 = (t0) Z.a.i().v(t0.class);
            if (interfaceC2586a6.isMultiCaptureWorking() || t0Var4 == null || !t0Var4.a()) {
                return;
            }
            if ((C0998h.c1(cameraManager2.getCapabilities()) && com.android.camera.data.data.o.f0()) || (c2261e = t0Var4.f21962c) == null) {
                return;
            }
            interfaceC2586a6.lockScreenOrientation(true);
            boolean z12 = (cameraManager2.r() == null || cameraManager2.r().s() == null || !cameraManager2.r().s().f6655a1) ? false : true;
            if (cameraManager2.N().f6521a.f6734r1) {
                iB = t0Var4.b();
                if (C0998h.c1(cameraManager2.getCapabilities())) {
                    int i13 = c2261e.f21612c;
                    if (i13 == 7) {
                        cameraManager2.N().P(6);
                    } else if (i13 == 6) {
                        cameraManager2.N().P(2);
                    } else if (i13 == 2) {
                        cameraManager2.N().P(5);
                    } else if (i13 == 1) {
                        cameraManager2.N().P(1);
                    }
                }
                Log.d("NightManager", C0644w3.i("prepareLongExpCaptureIfNeeded : SuperNight, captureTime = ", iB), new Object[0]);
            } else if (this.f29081m && z12 && !interfaceC2586a6.getMutexModePicker().b()) {
                c2261e.f21612c = 0;
                iB = c2261e.b();
                if (C0998h.c1(cameraManager2.getCapabilities())) {
                    cameraManager2.N().P(0);
                }
                Log.d("NightManager", C0644w3.i("prepareLongExpCaptureIfNeeded : LLS + MFNR, captureTime = ", iB), new Object[0]);
            } else {
                iB = 0;
            }
            aVar.f7010R = iB;
            if (!C3593b.C0436b.f29857a.e.W3()) {
                aVar.f7011S = System.currentTimeMillis();
            }
            if (!t0Var4.c()) {
                iB = 0;
            }
            if (iB <= 0) {
                if (t0Var4.g()) {
                    InterfaceC1064d.impl().ifPresent(new C1615j(17));
                    return;
                }
                return;
            }
            Log.d("NightManager", "prepareLongExpCaptureIfNeeded: start animation", new Object[0]);
            t0Var4.f21966i = true;
            O0.impl().ifPresent(new C2643b(7));
            if (this.f29073c == null) {
                this.f29073c = new C3453E(interfaceC2586a6);
            }
            Disposable disposable = this.b;
            if (disposable != null && !disposable.isDisposed()) {
                this.b.dispose();
                this.b = null;
            }
            this.b = Observable.just(8).delaySubscription(iB, TimeUnit.MILLISECONDS).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(this.f29073c);
            if (t0Var4.e()) {
                interfaceC2586a6.animateCapture();
            }
        }
    }

    public final void h() {
        PublishSubject<Integer> publishSubject = this.d;
        if (publishSubject != null) {
            publishSubject.onComplete();
        }
        Disposable disposable = this.b;
        if (disposable != null && !disposable.isDisposed()) {
            this.b.dispose();
        }
        this.b = null;
    }

    public final void i() {
        InterfaceC2586a interfaceC2586a = this.f29072a.get();
        if (interfaceC2586a == null) {
            return;
        }
        interfaceC2586a.getCameraManager().N().f6521a.f6734r1 = false;
        t0 t0Var = (t0) Z.a.i().v(t0.class);
        if (t0Var != null && t0Var.g()) {
            if (Xb.G.c()) {
                InterfaceC1064d.impl().ifPresent(new d3.i(11));
                d();
            } else {
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new i1.f(this, 9));
            }
        }
        Z.a.i().s(t0.class);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v3, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r13v33, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r13v34, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r13v40, resolved type: java.lang.Object[] */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02ed, code lost:
    
        if (r13.intValue() == 0) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0435  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(CaptureResult captureResult, a1.a aVar, int i10) {
        boolean z4;
        int i11;
        boolean z7;
        boolean z10;
        boolean z11;
        t0 t0Var;
        boolean z12;
        C2261e c2261e;
        InterfaceC3314j cameraManager;
        C0996g capabilities;
        boolean z13;
        int i12;
        boolean z14 = true;
        char c6 = 1;
        this.f29082n = false;
        WeakReference<InterfaceC2586a> weakReference = this.f29072a;
        InterfaceC2586a interfaceC2586a = weakReference.get();
        if (aVar != null && aVar.f7013U) {
            aVar.f7007O = "edof_mutex";
        }
        if (interfaceC2586a != null && aVar != null && !com.android.camera.data.data.o.g0(interfaceC2586a.getModuleIndex()) && !interfaceC2586a.isMultiCaptureWorking()) {
            boolean z15 = C3593b.f29847h;
            int iC5 = C3593b.C0436b.f29857a.e.C5();
            if (iC5 <= 0 || i10 < iC5 || C2801f.f23014a >= 4) {
                InterfaceC3314j cameraManager2 = interfaceC2586a.getCameraManager();
                CaptureResult captureResultA = captureResult == null ? cameraManager2.r().A() : captureResult;
                int moduleIndex = interfaceC2586a.getModuleIndex();
                if (captureResultA != null && !com.android.camera.data.data.o.g0(moduleIndex) && !aVar.f7013U) {
                    C0996g capabilities2 = cameraManager2.getCapabilities();
                    if (!aVar.f7002I || C0998h.j2(capabilities2)) {
                        aVar.f6996C = M.j(captureResultA);
                        Log.i("NightManager", "fillSuperNightParameters: llsNeeded = " + aVar.f6996C, new Object[0]);
                        boolean z16 = L.f6802a;
                        if ((capabilities2 != null && capabilities2.B0(d6.s.f21299U0.b())) == true) {
                            i.a[] aVarArrA = e6.i.a(captureResultA);
                            if (aVarArrA == null || aVarArrA.length <= 0) {
                                i12 = 0;
                            } else {
                                int length = aVarArrA.length;
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= length) {
                                        i12 = 0;
                                        break;
                                    }
                                    i.a aVar2 = aVarArrA[i13];
                                    if (aVar2.f21620a == 10) {
                                        i12 = aVar2.b >> 8;
                                        break;
                                    }
                                    i13++;
                                }
                                Log.d("CaptureResultParser", C0644w3.i("getNightMotionResult : ", i12), new Object[0]);
                            }
                        } else {
                            i12 = 0;
                        }
                        this.f29080l = i12;
                        aVar.f6997D = f();
                        aVar.f6998E = b();
                        Log.i("NightManager", "fillSuperNightParameters: mNightMotionResult = " + this.f29080l, new Object[0]);
                        int iA = L.a(captureResultA);
                        aVar.f7000G = iA;
                        aVar.f6999F = iA != 0 && com.android.camera.data.data.v.S();
                        if (aVar.f7000G != 0 && !com.android.camera.data.data.v.S()) {
                            aVar.f7007O = "critical_point";
                        }
                        Log.i("NightManager", "fillSuperNightParameters: superNightTriggerMode = " + aVar.f7000G + ", isSuperNightOn = " + aVar.f6999F, new Object[0]);
                        boolean z17 = capabilities2 != null && capabilities2.B0(I.f20730L0.b());
                        byte[] bArr = new byte[0];
                        if (z17) {
                            bArr = (byte[]) d6.K.j(captureResultA, I.f20730L0, 57005);
                        }
                        l.a aVarA = e6.l.a(bArr);
                        if (((Integer) d6.K.j(captureResultA, I.f20733M0, 47806)) != null) {
                            aVarA.f21626f = r4.intValue() << 8;
                        }
                        String str = (String) d6.K.j(captureResultA, I.f20736N0, 47806);
                        if (str != null) {
                            aVarA.f21628h = str;
                        }
                        this.f29075g = aVarA;
                        aVar.f7005M = aVarA;
                        aVar.f7003J = M.i(captureResultA);
                        Log.i("NightManager", "fillSuperNightParameters: halSuperNightValues = " + Arrays.toString(aVar.f7003J), new Object[0]);
                    } else {
                        aVar.f7007O = "flash_mutex";
                    }
                }
                InterfaceC2586a interfaceC2586a2 = weakReference.get();
                if (interfaceC2586a2 == null || !aVar.f6997D || aVar.f7002I || (capabilities = interfaceC2586a2.getCameraManager().getCapabilities()) == null || !capabilities.B0(d6.s.f21299U0.b())) {
                    z4 = false;
                } else {
                    int moduleIndex2 = interfaceC2586a2.getModuleIndex();
                    if (capabilities == null) {
                        z13 = false;
                        if ((j(moduleIndex2) || com.android.camera.module.L.m(moduleIndex2)) && Z.a.f().I() && (z13 || (interfaceC2586a2.getZoomManager().l0() == 1.0f && !com.android.camera.data.data.j.L() && !interfaceC2586a2.getModuleState().J()))) {
                            boolean z18 = BatteryDetector.f12065j;
                            if (!BatteryDetector.a.f12072a.a(5)) {
                                z4 = true;
                            }
                        }
                    } else {
                        if (capabilities.f7334m1 == null) {
                            J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20997Y1;
                            Boolean bool = capabilities.B0(j10.b()) ? (Boolean) d6.K.g(capabilities.d, j10, d6.K.f20871a) : null;
                            capabilities.f7334m1 = Boolean.valueOf(bool != null && bool.booleanValue());
                        }
                        if (capabilities.f7334m1.booleanValue()) {
                            z13 = true;
                        }
                        if (j(moduleIndex2)) {
                            boolean z182 = BatteryDetector.f12065j;
                            if (!BatteryDetector.a.f12072a.a(5)) {
                            }
                        } else {
                            boolean z1822 = BatteryDetector.f12065j;
                            if (!BatteryDetector.a.f12072a.a(5)) {
                            }
                        }
                    }
                }
                Log.d("NightManager", A.O.b("updateSuperNight : nightMotionCaptureRequired = ", z4), new Object[0]);
                if (z4) {
                    cameraManager2.N().f6521a.f6739s1 = b();
                    cameraManager2.N().f6521a.f6748u1 = aVar.f7003J;
                    i();
                    aVar.f7007O = "motion_mutex";
                    return;
                }
                this.f29080l = 0;
                aVar.f6997D = f();
                aVar.f6998E = b();
                int moduleIndex3 = interfaceC2586a.getModuleIndex();
                boolean z19 = moduleIndex3 == 173 || aVar.f6999F;
                InterfaceC2586a interfaceC2586a3 = weakReference.get();
                if (interfaceC2586a3 == null) {
                    z7 = false;
                    i11 = 0;
                } else {
                    InterfaceC3314j cameraManager3 = interfaceC2586a3.getCameraManager();
                    if (captureResultA != null) {
                        C0996g capabilities3 = cameraManager3.getCapabilities();
                        boolean z20 = L.f6802a;
                        if (capabilities3 != null) {
                            J<CaptureResult.Key<Integer>> j11 = I.f20769Y0;
                            if (capabilities3.B0(j11.b())) {
                                Integer num = (Integer) d6.K.j(captureResultA, j11, 47806);
                                Log.d("CaptureResultParser", W.e("superNightCaptureMode : ", num), new Object[0]);
                                if (num != null) {
                                }
                            }
                        }
                        if (!C3594c.f29863i && !C3594c.f29866l) {
                            boolean z21 = BatteryDetector.f12065j;
                            if (BatteryDetector.a.f12072a.a(5)) {
                                aVar.f7007O = "lowPower";
                                z7 = true;
                            }
                            i11 = 0;
                        }
                    }
                    i11 = 0;
                    Log.w("NightManager", "Night algo disabled by HAL!", new Object[0]);
                    aVar.f7007O = "highTemp";
                    z7 = true;
                }
                if (z19 && z7) {
                    Log.d("NightManager", A.O.b("<updateSuperNight> nightAlgoShouldBeDisabled : ", z19), new Object[i11]);
                    aVar.f6999F = i11;
                    Z.a.i().f21932B = moduleIndex3 == 173;
                    z10 = false;
                } else {
                    Z.a.i().f21932B = false;
                    z10 = z19;
                }
                if (aVar.f6999F) {
                    interfaceC2586a.updatePreferenceTrampoline(11, 149);
                }
                Log.d("NightManager", A.O.b("<updateSuperNight> isSuperNightSeOn:", z10), new Object[0]);
                cameraManager2.N().f6521a.f6734r1 = z10;
                cameraManager2.N().f6521a.f6739s1 = b();
                C0996g capabilities4 = cameraManager2.getCapabilities();
                if (!aVar.f7002I || C0998h.j2(capabilities4)) {
                    z11 = false;
                } else {
                    InterfaceC2586a interfaceC2586a4 = weakReference.get();
                    if (interfaceC2586a4 != null && (cameraManager = interfaceC2586a4.getCameraManager()) != null && cameraManager.x0()) {
                        boolean z22 = C3593b.f29847h;
                        boolean zR0 = (C3593b.C0436b.f29857a.e.V6() && interfaceC2586a4.getModuleIndex() == 173) ? C0998h.R0(cameraManager.getCapabilities()) : false;
                        if (!zR0) {
                            z11 = true;
                        }
                    }
                }
                if ((!z10 && !this.f29081m) || !C0998h.b1(capabilities4) || z7 || z11) {
                    t0 t0Var2 = (t0) Z.a.i().v(t0.class);
                    if (t0Var2 != null && t0Var2.g()) {
                        if (Xb.G.c()) {
                            InterfaceC1064d.impl().ifPresent(new C2831d(5));
                        } else {
                            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC3475s(c6 == true ? 1 : 0));
                        }
                    }
                    Z.a.i().s(t0.class);
                    return;
                }
                boolean z23 = cameraManager2.N().f6521a.f6655a1;
                if (!z10 && this.f29081m && !z23) {
                    Z.a.i().s(t0.class);
                    return;
                }
                boolean zJ = j(moduleIndex3);
                if (captureResultA == null) {
                    int i14 = t0.f21960q;
                    t0Var = null;
                } else {
                    t0Var = new t0(captureResultA, z10, zJ, moduleIndex3, capabilities4);
                }
                if (moduleIndex3 != 173 && (t0Var == null || !t0Var.a())) {
                    Z.a.i().s(t0.class);
                    return;
                }
                if (t0Var == null || t0Var.f21973p || !interfaceC2586a.getSuperNightCbImpl().b() || (c2261e = t0Var.f21962c) == null) {
                    z12 = false;
                } else {
                    z12 = false;
                    t0Var.f21965h = 0;
                    c2261e.f21612c = 0;
                }
                Z.a.i().y(t0Var);
                if (t0Var == null) {
                    z14 = z12;
                } else {
                    int i15 = t0Var.f21972o;
                    if (!((i15 == 0 || t0Var.b() > i15) ? z12 : true)) {
                    }
                }
                this.f29082n = z14;
                return;
            }
        }
        i();
    }
}
