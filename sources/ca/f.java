package ca;

import A.G2;
import A.M;
import A.N;
import A.N2;
import A.Q;
import A.RunnableC0578j1;
import A3.R0;
import Ab.a;
import Bg.l;
import C3.r;
import F3.k;
import P5.C0996g;
import P5.Z;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import androidx.annotation.NonNull;
import ca.HandlerThreadC1434a;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.rx.CameraSchedulers;
import x9.C3627b;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends CameraDevice.StateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a.C0001a f11757a;

    public f(a.C0001a c0001a) {
        this.f11757a = c0001a;
    }

    public static void a(Runnable runnable) {
        l.u(CameraSchedulers.sCameraSetupScheduler, runnable);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(@NonNull CameraDevice cameraDevice) {
        String id2 = cameraDevice.getId();
        HandlerThreadC1434a.C0197a c0197aA = d.c().a(id2);
        StringBuilder sbI = N.i("onClosed: cid = ", id2, ", closing = ");
        sbI.append(c0197aA.b);
        sbI.append(",camera = ");
        sbI.append(cameraDevice);
        LogK.i("CameraStateCallback", sbI.toString());
        Z z4 = c0197aA.e;
        if (z4 != null && z4.f6916v.equals(cameraDevice)) {
            c0197aA.e = null;
            Log.d("CameraStateCallback", N2.g("onClosed: cache removed: cid = ", id2), new Object[0]);
        }
        c0197aA.f11747a = false;
        c0197aA.b = false;
        c0197aA.f11748c = false;
        c0197aA.f11749f.removeCallbacksAndMessages(null);
        a(new r(4, this, cameraDevice));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(@NonNull CameraDevice cameraDevice) {
        String id2 = cameraDevice.getId();
        LogK.i("CameraStateCallback", "onDisconnected: cid = " + id2 + ",camera = " + cameraDevice);
        HandlerThreadC1434a.C0197a c0197aA = d.c().a(id2);
        c0197aA.f11747a = false;
        c0197aA.b = false;
        c0197aA.f11748c = false;
        Z z4 = c0197aA.e;
        if (z4 != null && z4.f6916v.equals(cameraDevice)) {
            Z z7 = c0197aA.e;
            z7.getClass();
            Log.d("MiCamera2", "E: onCameraDisconnected", new Object[0]);
            C3627b c3627b = z7.f6916v;
            c3627b.f30011a.close();
            c3627b.b = true;
            synchronized (z7.f6884T) {
                z7.f6920x = true;
            }
            G2 g2 = z7.b;
            if (g2 != null) {
                g2.a(z7.f6950a, 1);
            }
            Log.d("MiCamera2", "X: onCameraDisconnected", new Object[0]);
            c0197aA.e.n0(1);
            c0197aA.e.E2();
            c0197aA.e.R1(1);
            c0197aA.e = null;
            Log.d("CameraStateCallback", N2.g("onDisconnected: cache removed: cid = ", id2), new Object[0]);
        }
        c0197aA.f11749f.removeCallbacksAndMessages(null);
        a(new R0(6, this, cameraDevice));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(@NonNull CameraDevice cameraDevice, int i10) {
        String id2 = cameraDevice.getId();
        HandlerThreadC1434a.C0197a c0197aA = d.c().a(id2);
        StringBuilder sbH = M.h("onError: cid = ", id2, ", error = ", i10, ", opening = ");
        sbH.append(c0197aA.f11747a);
        sbH.append(",camera = ");
        sbH.append(cameraDevice);
        LogK.e("CameraStateCallback", sbH.toString());
        c0197aA.f11747a = false;
        c0197aA.b = false;
        c0197aA.f11748c = false;
        Z z4 = c0197aA.e;
        if (z4 != null && z4.f6916v.equals(cameraDevice)) {
            c0197aA.e.c0(i10);
            c0197aA.e.e0();
            c0197aA.e.n0(2);
            c0197aA.e.E2();
            c0197aA.e.R1(2);
            c0197aA.e = null;
            Log.e("CameraStateCallback", N2.g("onError: cache removed: cid = ", id2), new Object[0]);
        }
        c0197aA.f11749f.removeCallbacksAndMessages(null);
        a(new e(this, i10, 0, cameraDevice));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(@NonNull CameraDevice cameraDevice) {
        String id2 = cameraDevice.getId();
        LogK.i("CameraStateCallback", "onOpened: cid = " + id2);
        HandlerThreadC1434a.C0197a c0197aA = d.c().a(id2);
        if (c0197aA.e == null) {
            L3.l.g().c("2:[HAL]openCamera@" + id2);
            L3.l.g().m("3:cameraOpened2createCaptureSession@" + id2);
        }
        c0197aA.f11747a = false;
        c0197aA.b = false;
        if (c0197aA.f11748c) {
            c0197aA.f11748c = false;
            Log.d("CameraStateCallback", Q.e("onOpened: cid = ", id2, ", but camera has been released"), new Object[0]);
            cameraDevice.close();
            c0197aA.b = true;
            a(new RunnableC0578j1(4, this, cameraDevice));
            return;
        }
        C0996g c0996gO = F3.f.T().O(Integer.parseInt(id2));
        c0197aA.d = c0996gO;
        if (c0996gO == null) {
            Log.d("CameraStateCallback", Q.e("onOpened: cid = ", id2, ", but camera capabilities is null"), new Object[0]);
            cameraDevice.close();
            c0197aA.b = true;
            a(new Be.f(7, this, cameraDevice));
            return;
        }
        Z z4 = c0197aA.e;
        if (z4 != null && !z4.f6916v.equals(cameraDevice)) {
            Log.d("CameraStateCallback", N2.g("onOpened: already cached: cid = ", id2), new Object[0]);
        }
        F3.f.T().g0(Integer.parseInt(id2));
        N n5 = k.c().f2691h;
        int i10 = Integer.parseInt(id2);
        C0996g c0996g = c0197aA.d;
        Handler handler = d.d().f11754a;
        Handler handler2 = c0197aA.f11749f;
        n5.getClass();
        Z z7 = new Z(i10, cameraDevice, c0996g, handler, handler2);
        c0197aA.e = z7;
        Log.d("CameraStateCallback", String.format("onOpened: device = %s , camera = %s", z7, cameraDevice), new Object[0]);
        a(new Fc.k(4, this, cameraDevice));
    }
}
