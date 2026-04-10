package C3;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.ThermalDetector;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.BaseModule;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.VideoBase;
import j6.C2797b;
import java.lang.ref.WeakReference;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: C3.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0793v extends B3.l<Integer, B3.i> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ThermalDetector f1606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference<VideoBase> f1607i;

    public C0793v(ThermalDetector thermalDetector) {
        this.f1606h = thermalDetector;
    }

    @Override // B3.d
    public final void a() {
        ThermalDetector thermalDetector;
        if (!o() || (thermalDetector = this.f1606h) == null) {
            return;
        }
        Integer numU = u(0);
        thermalDetector.b = numU.intValue();
        WeakReference<VideoBase> weakReference = this.f1607i;
        if (weakReference == null || weakReference.get() == null || C2797b.f22994j) {
            return;
        }
        this.f1607i.get().updateThermalLevel(numU.intValue());
    }

    @Override // B3.d
    @JacocoForceIgnore
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return LongExposureModule.NEXT_UPDATE_DELAY;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "CameraThermalLevelSimpleASD";
    }

    @Override // B3.d
    public final boolean g() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3594c.c()) {
            return true;
        }
        BaseModule baseModule = this.f1067a;
        if (com.android.camera.data.data.h.f0(baseModule.getModuleIndex()) || com.android.camera.data.data.h.g0(baseModule.getModuleIndex()) || !(baseModule instanceof VideoBase)) {
            return true;
        }
        this.f1607i = new WeakReference<>((VideoBase) baseModule);
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Integer> t() {
        return d6.I.f20760V0.a();
    }
}
