package G3;

import A.C0594m2;
import A.C0607p0;
import A.E0;
import Hg.g;
import P5.C0996g;
import P5.C0998h;
import P9.o;
import Xb.I;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import com.android.camera.b;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.xiaomi.camera.basic.Global;
import d6.C2215h;
import d6.J;
import d6.K;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Optional;
import v3.C3474r;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Camera2Module> f3013a;
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3014c = new Object();
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C3474r f3015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3016g;

    public f(Camera2Module camera2Module) {
        this.f3013a = new WeakReference<>(camera2Module);
    }

    public static int d() {
        return ((Integer) Optional.ofNullable(b.c.f12763a.a()).map(new C0607p0(10)).orElse(0)).intValue();
    }

    public final void a(o oVar) {
        Camera2Module camera2Module;
        Log.i("ParallelManager", "algo begin: " + oVar.f7786q + " | " + Thread.currentThread().getName(), new Object[0]);
        if (this.f3015f != null || (camera2Module = this.f3013a.get()) == null) {
            return;
        }
        this.f3015f = new C3474r(camera2Module.getCameraManager().r(), camera2Module);
        Optional.ofNullable(b.c.f12763a.a()).ifPresent(new E0(this, 4));
        oVar.f7800x = this.f3015f;
    }

    @JacocoIgnore(ignore = false, key = "supportMtkIspHidl", type = 0)
    public final void b() {
        Camera2Module camera2Module;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.B1() || (camera2Module = this.f3013a.get()) == null || b.c.f12763a.a() == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(101, Boolean.valueOf(c3593b.F1()));
        F3.b bVar = F3.f.T().f2680a;
        C0996g c0996gR = bVar.R();
        if (c0996gR != null) {
            if (c0996gR.f7373r2 == null) {
                Integer num = (Integer) K.g(c0996gR.d, C2215h.l1, 47806);
                c0996gR.f7373r2 = Integer.valueOf(num != null ? num.intValue() : 0);
            }
            iIntValue = c0996gR.f7373r2.intValue();
        }
        Log.v("Camera2CompatAdapter", "getMaxJpegSize: mCurrentOpenedCameraId = " + bVar.f2662a + ", maxJpegSize = " + iIntValue);
        if (Z.a.f().K() || 175 == camera2Module.getModuleIndex() || j.X()) {
            C0996g capabilities = camera2Module.getCameraManager().getCapabilities();
            if (capabilities.f7179Q1 == null) {
                J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21142z0;
                Integer num2 = capabilities.B0(j10.b()) ? (Integer) K.g(capabilities.d, j10, K.f20871a) : null;
                capabilities.f7179Q1 = Integer.valueOf((num2 == null || num2.intValue() <= 0) ? 3 : num2.intValue());
            }
            int iIntValue = capabilities.f7179Q1.intValue();
            iIntValue *= iIntValue;
            C0594m2.k(iIntValue, "getMaxJpegSize -> binningFactor = ", "ParallelManager");
        }
        if (c3593b.e.p5()) {
            map.put(102, Integer.valueOf(iIntValue));
        }
        Size sizeF0 = C0998h.f0(1, camera2Module.getCameraManager().getCapabilities());
        if (sizeF0 != null && !g.s(sizeF0)) {
            map.put(103, new Size(sizeF0.getWidth(), sizeF0.getHeight()));
        }
        com.android.camera.b.b().customize(map);
        this.f3016g = true;
    }

    public final ec.b c() {
        boolean zN0 = h.n0();
        boolean zR0 = h.r0();
        boolean z4 = h.m0() && h.Y0();
        ec.e eVarH = com.android.camera.data.data.o.h(z4);
        ec.e eVarW = com.android.camera.data.data.o.w(z4);
        ec.e eVarM = com.android.camera.data.data.o.m();
        if (I.b(Global.getApplication())) {
            eVarH = ec.e.a(eVarH);
            eVarW = ec.e.a(eVarW);
        }
        boolean zX = v.x(this.f3013a.get().getModuleIndex());
        j.a0();
        ec.b bVar = new ec.b(zR0);
        bVar.b = zX;
        bVar.f21664c = !I.b(Global.getContext());
        bVar.d = zN0 ? com.android.camera.data.data.o.g() : "";
        bVar.e = eVarH;
        bVar.f21665f = eVarW;
        bVar.f21666g = eVarM;
        return bVar;
    }
}
