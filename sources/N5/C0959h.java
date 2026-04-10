package N5;

import P5.C0998h;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Range;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import f0.C2320w;
import h1.InterfaceC2673a;
import java.lang.ref.WeakReference;
import java.util.function.Consumer;
import s0.C3290b;
import s0.C3294f;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: renamed from: N5.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0959h extends p {
    @Override // M5.g
    public final void E6() {
        InterfaceC3314j cameraManager = this.b.get().getCameraManager();
        if (cameraManager == null) {
            return;
        }
        this.e = true;
        setZoomRatio(((Float) this.f5109h.clamp(Float.valueOf(com.android.camera.data.data.h.J(this.f5106c)))).floatValue());
        if (C3290b.Z()) {
            this.f5107f = 3.0f;
        }
        Point point = ((C2320w) Z.a.i().v(C2320w.class)).f21982c.get(Z.a.f().z());
        if (point == null) {
            Rect rectD = C0998h.d(cameraManager.getCapabilities());
            point = new Point(rectD.centerX(), rectD.centerY());
        }
        P5.G gN = cameraManager.N();
        if (C3294f.t()) {
            point = null;
        }
        gN.f6521a.f6675f0 = point;
        Log.d("CosmeticMirrorZoomManager", "initializeZoomRatio zoom:" + this.f5111j, new Object[0]);
    }

    @Override // M5.g
    public final Range<Float> P5() {
        return new Range<>(Float.valueOf(1.0f), Float.valueOf(Math.min(3.0f, C0998h.x(this.b.get().getCameraManager().getCapabilities()))));
    }

    @Override // M5.g
    public final Range<Float> T4() {
        return L5.b.b;
    }

    @Override // N5.p, M5.g, a4.c, L5.a
    public final boolean c0(final float f10, int i10) {
        final CosmeticMirrorModule cosmeticMirrorModule = (CosmeticMirrorModule) this.b.get();
        if (i10 != 8) {
            InterfaceC2673a.impl().ifPresent(new Consumer() { // from class: N5.f
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    final InterfaceC2673a interfaceC2673a = (InterfaceC2673a) obj;
                    boolean zT = C3294f.t();
                    final float f11 = f10;
                    if (!zT) {
                        interfaceC2673a.g7(f11);
                    } else {
                        final CosmeticMirrorModule cosmeticMirrorModule2 = cosmeticMirrorModule;
                        cosmeticMirrorModule2.getHandler().postDelayed(new Runnable() { // from class: N5.g
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (cosmeticMirrorModule2.isDeviceAndModuleAlive()) {
                                    interfaceC2673a.g7(f11);
                                }
                            }
                        }, 360L);
                    }
                }
            });
        }
        return super.c0(f10, 8);
    }

    @Override // N5.p, M5.g
    public final boolean h7(float f10, float f11, int i10) {
        if (!C3290b.Z()) {
            return super.h7(f10, f11, i10);
        }
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.e.F4() || f11 >= 1.0f || f10 < 1.0f) {
            return false;
        }
        WeakReference<J> weakReference = this.b;
        if (weakReference.get().getActualCameraId() == F3.f.T().F()) {
            return false;
        }
        M5.g.U7(weakReference.get(), true);
        return true;
    }
}
