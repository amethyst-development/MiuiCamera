package v3;

import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Range;
import androidx.annotation.NonNull;
import b0.L;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.Camera2Module;
import com.xiaomi.camera.rx.CameraSchedulers;
import d6.C2215h;
import d6.J;
import d6.K;
import defpackage.C0491;
import fb.InterfaceC2586a;
import java.lang.ref.WeakReference;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: renamed from: v3.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3452D implements fb.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<InterfaceC2586a> f28934a;
    public final Range<Float> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28935c;

    public C3452D(@NonNull Camera2Module camera2Module) {
        float[] fArr;
        this.f28934a = new WeakReference<>(camera2Module);
        C0996g capabilities = camera2Module.getCameraManager().getCapabilities();
        boolean z4 = true;
        if (capabilities.f7310j0 != null) {
            capabilities.f7310j0 = new Range<>(-1, -1);
            J<CameraCharacteristics.Key<float[]>> j10 = C2215h.f20978U1;
            if (capabilities.B0(j10.b()) && (fArr = (float[]) K.g(capabilities.d, j10, 47806)) != null && fArr.length >= 2) {
                capabilities.f7310j0 = new Range<>(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
            }
        }
        this.b = capabilities.f7310j0;
        if ((!C3479w.j(camera2Module.getModuleIndex()) || !C0998h.Z0(capabilities)) && (camera2Module.getModuleIndex() != 171 || (capabilities.B() & 4096) == 0)) {
            z4 = false;
        }
        this.f28935c = z4;
    }

    @Override // fb.c
    public final void a(boolean z4) {
        InterfaceC2586a interfaceC2586a = this.f28934a.get();
        if (interfaceC2586a == null || z4 == com.android.camera.data.data.v.S()) {
            return;
        }
        synchronized (interfaceC2586a.getMateDataParserLock()) {
            try {
                int iD = interfaceC2586a.getCameraManager().D();
                AbstractC0984a abstractC0984aR = interfaceC2586a.getCameraManager().r();
                if (iD != 3 && (abstractC0984aR == null || abstractC0984aR.w() <= 0)) {
                    Z.a.i().m("pref_camera_super_night_mode", z4);
                    Log.d("SuperNightCbImageImpl", "super night changed: " + z4, new Object[0]);
                    if (z4) {
                        interfaceC2586a.getCameraManager().N().Y(false);
                    } else {
                        interfaceC2586a.updatePreferenceTrampoline(30);
                        if (interfaceC2586a.getMutexModePicker().b()) {
                            interfaceC2586a.getCameraManager().N().Y(true);
                        }
                    }
                    interfaceC2586a.updatePreferenceTrampoline(11, 149);
                    interfaceC2586a.updatePreferenceInWorkThread(new int[0]);
                    return;
                }
                Locale locale = Locale.ENGLISH;
                LogK.i("SuperNightCbImageImpl", "Need ignore superNightScene change. state=" + iD);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // fb.c
    public final boolean b() {
        AbstractC0984a abstractC0984aR;
        InterfaceC2586a interfaceC2586a = this.f28934a.get();
        return (interfaceC2586a == null || (abstractC0984aR = interfaceC2586a.getCameraManager().r()) == null || abstractC0984aR.s().f6680g0 == 0) ? false : true;
    }

    @Override // fb.c
    public final void c(int i10, boolean z4) {
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new rh.f(this, z4, i10, 1));
    }

    @Override // fb.c
    public boolean d() {
        return false;
    }

    @JacocoForceIgnore
    public final boolean e() {
        boolean z4;
        WeakReference<InterfaceC2586a> weakReference = this.f28934a;
        InterfaceC2586a interfaceC2586a = weakReference.get();
        if (interfaceC2586a == null) {
            return false;
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.C4()) {
            return false;
        }
        if (interfaceC2586a.getCameraManager().x0() && !this.f28935c) {
            return false;
        }
        InterfaceC2586a interfaceC2586a2 = weakReference.get();
        C0491 c0491 = c3593b.e;
        if (interfaceC2586a2 == null) {
            z4 = false;
        } else {
            float fL0 = interfaceC2586a2.getZoomManager().l0();
            Range<Float> range = this.b;
            if (range != null) {
                z4 = !range.contains(Float.valueOf(fL0));
            } else {
                c0491.getClass();
                z4 = false;
            }
        }
        if (z4 || interfaceC2586a.isRepeatingRequestInProgress()) {
            return false;
        }
        if (C0998h.b1(interfaceC2586a.getCameraManager().getCapabilities()) && com.android.camera.data.data.v.f0()) {
            return false;
        }
        return c0491.W0() == 0 || !((L) Z.a.a().v(L.class)).f11217a;
    }
}
