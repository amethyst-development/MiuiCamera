package y3;

import A.C0629t3;
import A.P;
import Bg.l;
import F1.j;
import P0.d;
import P5.AbstractC0984a;
import P5.B;
import P5.C0996g;
import P5.C0998h;
import P5.C1008m;
import P5.C1033z;
import P5.G;
import P5.H;
import androidx.exifinterface.media.ExifInterface;
import b0.D;
import b0.F;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.J;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.rx.CameraSchedulers;
import d6.I;
import d6.s;
import java.lang.ref.WeakReference;
import java.util.Locale;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: renamed from: y3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3655a implements AbstractC0984a.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<J> f30232a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30233c;
    public boolean d;
    public volatile boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3656b f30235g = new C3656b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f30237i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f30238j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f30239k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f30240l;

    public C3655a(Camera2Module camera2Module) {
        this.f30232a = new WeakReference<>(camera2Module);
    }

    @Override // P5.AbstractC0984a.g
    @JacocoIgnore(ignore = false, key = "isHdrThermalDetectionSupported", type = 2)
    public final void a(boolean z4) {
        C0996g capabilities;
        Camera2Module camera2Module = (Camera2Module) this.f30232a.get();
        if (camera2Module == null || (capabilities = camera2Module.getCameraManager().getCapabilities()) == null || !capabilities.B0(I.f20766X0.b()) || this.b == z4) {
            return;
        }
        if (camera2Module.mIsHighQualityQuickShotEnabled && camera2Module.getCameraManager().D() == 3) {
            return;
        }
        this.b = z4;
        camera2Module.getUserEventMgr().updatePreferenceTrampoline(11, 149);
    }

    @Override // P5.AbstractC0984a.g
    public final boolean b() {
        J j10 = this.f30232a.get();
        if (j10 == null) {
            return false;
        }
        if (j10.getModuleIndex() != 171) {
            return j10.getModuleIndex() == 167 ? ((F) Z.a.a().v(F.class)).d : this.d;
        }
        if (!((F) Z.a.a().v(F.class)).f11204c) {
            return this.d;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.S2() && !c3593b.e.J3() && !c3593b.y0() && ((!j10.getCameraManager().x0() && j10.getModuleState().G() != null && j10.getModuleState().G().f()) || j10.getModuleState().B() != d.f6479w)) {
            return false;
        }
        j10.getModuleState().getClass();
        return true;
    }

    @Override // P5.AbstractC0984a.g
    public final boolean c(int i10) {
        J j10 = this.f30232a.get();
        if (j10 == null) {
            return false;
        }
        C0996g capabilities = j10.getCameraManager().getCapabilities();
        return !(capabilities != null && capabilities.B0(s.f21424s.b())) || j10.getCameraManager().N().f6521a.x2 == i10;
    }

    @Override // P5.AbstractC0984a.g
    @JacocoForceIgnore
    public final void d(boolean z4) {
        C0996g capabilities;
        J j10 = this.f30232a.get();
        if (j10 == null || (capabilities = j10.getCameraManager().getCapabilities()) == null || !capabilities.B0(I.f20728K0.b()) || this.f30233c == z4) {
            return;
        }
        this.f30233c = z4;
        j10.getUserEventMgr().updatePreferenceTrampoline(11, 149);
    }

    public final void e(String str) {
        C3656b c3656b = this.f30235g;
        if (("on".equals(c3656b.f30242c) || "normal".equals(c3656b.f30242c)) && TtmlNode.TEXT_EMPHASIS_AUTO.equals(str)) {
            c3656b.f30241a = true;
            c3656b.b = System.currentTimeMillis();
            LogC.v("HdrTrigger", "Cut from HDR_ON to HDR_AUTO，autoHdrModeChange = true", new Object[0]);
        } else {
            c3656b.f30241a = false;
        }
        c3656b.f30242c = str;
    }

    @JacocoForceIgnore
    public final boolean f(boolean z4) {
        Camera2Module camera2Module = (Camera2Module) this.f30232a.get();
        if (camera2Module == null || Z.a.f().M()) {
            return true;
        }
        InterfaceC3314j cameraManager = camera2Module.getCameraManager();
        if ((!camera2Module.getModuleState().M() && camera2Module.isDoingAction()) || cameraManager.N().f6521a.f6549A1 || this.f30239k) {
            return true;
        }
        if (!TtmlNode.TEXT_EMPHASIS_AUTO.equals(this.f30238j) && !this.f30240l) {
            return true;
        }
        if (z4) {
            if (camera2Module.getZoomManager().n3() > 1.0f && F.k(this.f30238j) != 1) {
                boolean z7 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (!c3593b.r1() && (c3593b.e.m6() & 2) <= 0) {
                    return true;
                }
            }
            AbstractC0984a abstractC0984aR = cameraManager.r();
            if (abstractC0984aR != null && abstractC0984aR.W() && !C0998h.Q1(cameraManager.getCapabilities())) {
                return true;
            }
        }
        return this.f30234f;
    }

    public final void g(String str) {
        J j10 = this.f30232a.get();
        if (j10 == null) {
            return;
        }
        if (TtmlNode.TEXT_EMPHASIS_AUTO.equals(str)) {
            this.e = false;
        }
        C0629t3 mutexModePicker = j10.getMutexModePicker();
        if (mutexModePicker == null) {
            return;
        }
        boolean zEquals = "normal".equals(str);
        if (zEquals) {
            mutexModePicker.e(zEquals ? 1 : 0);
        } else if (mutexModePicker.a()) {
            mutexModePicker.d();
            this.f30234f = false;
            Log.d("HDRManager", "resetMutexModeManually,mIsNeedNightHDR: false", new Object[0]);
        }
        F f10 = (F) Z.a.a().v(F.class);
        this.f30239k = f10.isEmpty();
        this.f30240l = ("on".equals(str) || "normal".equals(str)) ? f10.e : false;
        if (str == null || str.equals(this.f30238j)) {
            return;
        }
        this.f30238j = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        F f10 = (F) Z.a.a().v(F.class);
        if (f10.isEmpty()) {
            return;
        }
        WeakReference<J> weakReference = this.f30232a;
        Camera2Module camera2Module = (Camera2Module) weakReference.get();
        if (camera2Module == null) {
            return;
        }
        InterfaceC3314j cameraManager = camera2Module.getCameraManager();
        String componentValue = f10.getComponentValue(camera2Module.getModuleIndex());
        if ((camera2Module.getZoomManager().n3() > 1.0f || this.f30233c || this.b) && camera2Module.getMutexModePicker().a() && TtmlNode.TEXT_EMPHASIS_AUTO.equals(componentValue)) {
            onHdrSceneChanged(false);
            i(false);
        }
        boolean z4 = ("on".equals(componentValue) || "normal".equals(componentValue)) ? f10.e : false;
        if (this.f30233c || this.b) {
            g("off");
        } else {
            J j10 = weakReference.get();
            if (j10 != null) {
                InterfaceC3314j cameraManager2 = j10.getCameraManager();
                if (C0998h.Q1(cameraManager2.getCapabilities()) && ((!v.S() || cameraManager2.r() == null || cameraManager2.r().W()) && j10.getZoomManager().l0() == 1.0f && (cameraManager2.r() == null || cameraManager2.r().s() == null || cameraManager2.r().s().x2 == 2))) {
                    String componentValue2 = ((F) Z.a.a().v(F.class)).getComponentValue(j10.getModuleIndex());
                    String componentValue3 = ((D) Z.a.a().v(D.class)).getComponentValue(j10.getModuleIndex());
                    if (cameraManager2.r() != null && componentValue3.equals(ExifInterface.GPS_MEASUREMENT_3D) && cameraManager2.r().V(-1, -1) && componentValue2.equals(TtmlNode.TEXT_EMPHASIS_AUTO)) {
                        this.f30234f = true;
                        g("normal");
                        Log.d("HDRManager", "flash auto into hdr mode,mIsNeedNightHDR:" + this.f30234f, new Object[0]);
                    }
                }
            } else if (z4) {
                g(TtmlNode.TEXT_EMPHASIS_AUTO);
            } else {
                g(componentValue);
            }
        }
        AbstractC0984a abstractC0984aR = cameraManager.r();
        if (!"off".equals(componentValue) || camera2Module.getAiSceneManager().f28944c) {
            if (camera2Module.getZoomManager().n3() > 1.0f && !"normal".equals(componentValue)) {
                boolean z7 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.r1() || (c3593b.e.m6() & 2) > 0) {
                }
            } else if (!v.S() || abstractC0984aR == null || abstractC0984aR.W()) {
                camera2Module.getAiSceneManager().i();
                if (z4 || TtmlNode.TEXT_EMPHASIS_AUTO.equals(componentValue)) {
                    this.d = true;
                } else {
                    this.d = false;
                }
                G gN = cameraManager.N();
                H h10 = gN.f6521a;
                if (!h10.f6608O0) {
                    h10.f6608O0 = true;
                    gN.c().ifPresent(new C1033z(gN, 2));
                }
            } else {
                G gN2 = cameraManager.N();
                H h11 = gN2.f6521a;
                if (h11.f6608O0) {
                    h11.f6608O0 = false;
                    gN2.c().ifPresent(new C1033z(gN2, 2));
                }
                this.d = false;
                if (TtmlNode.TEXT_EMPHASIS_AUTO.equals(componentValue)) {
                    i(false);
                }
                if (camera2Module.getMutexModePicker().a()) {
                    camera2Module.getMutexModePicker().d();
                }
            }
        }
        G gN3 = cameraManager.N();
        int iK = F.k(componentValue);
        H h12 = gN3.f6521a;
        if (h12.f6612P0 != iK) {
            h12.f6612P0 = iK;
            gN3.c().ifPresent(new B(gN3, 2));
        }
        if (camera2Module.getModuleIndex() == 171) {
            G gN4 = cameraManager.N();
            int iK2 = F.k(componentValue);
            H h13 = gN4.f6521a;
            if (h13.x2 != iK2) {
                h13.x2 = iK2;
                gN4.c().ifPresent(new C1008m(gN4, 3));
                return;
            }
            return;
        }
        G gN5 = cameraManager.N();
        int iK3 = F.k(componentValue);
        H h14 = gN5.f6521a;
        if (h14.x2 != iK3) {
            h14.x2 = iK3;
            gN5.c().ifPresent(new C1008m(gN5, 2));
        }
    }

    public final void i(boolean z4) {
        J j10 = this.f30232a.get();
        if (j10 == null) {
            return;
        }
        boolean z7 = !this.f30239k && this.f30240l;
        StringBuilder sbH = P.h("newHDRState: ", ", oldHDRState: ", z4);
        sbH.append(this.f30236h);
        sbH.append(", updated: ");
        sbH.append(this.f30237i);
        LogC.v("HDRManager", sbH.toString(), new Object[0]);
        if (f(z4) || z7) {
            return;
        }
        C3656b c3656b = this.f30235g;
        c3656b.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!c3656b.f30241a || jCurrentTimeMillis - c3656b.b >= 800) {
            c3656b.f30241a = false;
            if (!(this.f30237i && this.f30236h == z4) && j10.getModuleState().w()) {
                this.f30236h = z4;
                this.f30237i = true;
                Log.d("HDRManager", "mAutoHDRTargetState:" + this.f30236h, new Object[0]);
                l.u(CameraSchedulers.sMainThreadScheduler, new j(4));
            }
        }
    }

    @Override // P5.AbstractC0984a.g
    public final void onHdrSceneChanged(boolean z4) {
        int i10;
        Camera2Module camera2Module = (Camera2Module) this.f30232a.get();
        if (camera2Module == null || camera2Module.getModuleState().isPaused() || f(z4)) {
            return;
        }
        i(z4);
        synchronized (camera2Module.mMateDataParserLock) {
            try {
                if (this.e == z4) {
                    return;
                }
                int iD = camera2Module.getCameraManager().D();
                if (iD == 3) {
                    Locale locale = Locale.ENGLISH;
                    LogK.i("HDRManager", "Need ignore HDR scene change. state=" + iD);
                    return;
                }
                C0629t3 mutexModePicker = camera2Module.getMutexModePicker();
                StringBuilder sb2 = new StringBuilder("onHdrSceneChanged: isInHdr=");
                sb2.append(z4);
                sb2.append(", mutexMode -> ");
                synchronized (mutexModePicker) {
                    i10 = mutexModePicker.b;
                }
                sb2.append(i10);
                Log.d("HDRManager", sb2.toString(), new Object[0]);
                if (z4) {
                    if (!b()) {
                        Log.d("HDRManager", "onHdrSceneChanged: hdr detection not started, return", new Object[0]);
                        return;
                    } else {
                        if ((mutexModePicker.b == 0) || mutexModePicker.b()) {
                            mutexModePicker.e(1);
                        }
                    }
                } else if (mutexModePicker.b == 1 || mutexModePicker.b()) {
                    synchronized (camera2Module.getCameraManager().N0()) {
                        mutexModePicker.d();
                    }
                    camera2Module.getUserEventMgr().updatePreferenceInWorkThread(10);
                }
                this.e = z4;
                Log.d("HDRManager", "onHdrSceneChanged: isDetectedInHdr=" + this.e + ", caller: " + DumpTrace.getCallers(3), new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
