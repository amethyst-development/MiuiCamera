package da;

import Ab.a;
import L3.l;
import P5.C0998h;
import P5.Z;
import android.annotation.SuppressLint;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.impl.CameraCaptureSessionImpl;
import android.hardware.camera2.impl.CameraConstrainedHighSpeedCaptureSessionImpl;
import android.os.Handler;
import androidx.annotation.NonNull;
import ca.HandlerThreadC1434a;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.util.Arrays;
import java.util.HashSet;
import w7.C3593b;
import x9.C3627b;

/* JADX INFO: renamed from: da.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2235e extends AbstractC2233c<Void> {
    public final ca.f e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f21511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f21512g;

    public C2235e(String str, a.C0001a c0001a, a.C0001a c0001a2, boolean z4, String... strArr) {
        super(str, c0001a);
        HashSet hashSet = new HashSet();
        this.f21511f = hashSet;
        this.f21512g = z4;
        this.e = new ca.f(c0001a2);
        hashSet.add(str);
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        hashSet.addAll(Arrays.asList(strArr));
    }

    @Override // da.AbstractC2233c
    @NonNull
    @SuppressLint({"MissingPermission"})
    public final C2232b<Void> a() {
        if (!F3.f.T().f2680a.isInitialized()) {
            Log.d(this.f21508a, "Camera2 Compat Adapter is not initialized, camera id is " + this.f21509c, new Object[0]);
            return new C2232b<>(new RuntimeException("not to open camera when not initialize camera list."));
        }
        HandlerThreadC1434a.C0197a c0197aA = AbstractC2233c.b().a(this.f21509c);
        if (c0197aA.e != null) {
            Log.d(this.f21508a, "Camera is already opened: cid = " + c0197aA.e.f6950a, new Object[0]);
            c0197aA.e.J2(null);
            if (C0998h.H2(c0197aA.d)) {
                Z z4 = c0197aA.e;
                boolean z7 = this.f21512g;
                Log.d("MiCamera2", "E: cancelSession: id=" + z4.f6950a, new Object[0]);
                synchronized (z4.f6884T) {
                    try {
                        try {
                            Log.d("MiCamera2", "cancelSession", new Object[0]);
                            z4.f6876K = z4.c2();
                            z4.f6920x = true;
                            if (Z.m2(z4.f6918w, z4.f6905o0, "cancelSession")) {
                                l.g().q();
                                z4.f6918w.stopRepeating();
                                if (!z7) {
                                    z4.A1();
                                }
                                CameraConstrainedHighSpeedCaptureSessionImpl cameraConstrainedHighSpeedCaptureSessionImpl = z4.f6918w;
                                if (cameraConstrainedHighSpeedCaptureSessionImpl instanceof CameraConstrainedHighSpeedCaptureSession) {
                                    cameraConstrainedHighSpeedCaptureSessionImpl.replaceSessionClose();
                                } else {
                                    ((CameraCaptureSessionImpl) cameraConstrainedHighSpeedCaptureSessionImpl).replaceSessionClose();
                                }
                                Log.d("MiCamera2", "cancelSession: reset session " + z4.f6918w, new Object[0]);
                                z4.f6918w = null;
                            }
                            boolean z10 = C3593b.f29847h;
                            if (!C3593b.C0436b.f29857a.e.J3()) {
                                z4.E2();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    } catch (CameraAccessException | IllegalStateException e) {
                        z4.h2(e, "stop repeating session", false);
                    }
                }
                Log.d("MiCamera2", "X: cancelSession: id=" + z4.f6950a, new Object[0]);
            }
            C3627b c3627b = c0197aA.e.f6916v;
            ca.f stateCallback = this.e;
            c3627b.getClass();
            kotlin.jvm.internal.l.f(stateCallback, "stateCallback");
            if (c3627b.b) {
                throw new IllegalStateException("try to reuse closed camera device!");
            }
            stateCallback.onOpened(c3627b.f30011a);
            return C2232b.a();
        }
        for (HandlerThreadC1434a.C0197a c0197a : AbstractC2233c.b().b()) {
            if (c0197a.e != null && !this.f21511f.contains(c0197a.f11750g)) {
                LogK.i(this.f21508a, "Try to close " + c0197a.f11750g + ", postpone open request " + this.f21509c);
                ca.d.b((String[]) this.f21511f.toArray(new String[0]));
                Handler handler = ca.d.d().f11754a;
                handler.sendMessageDelayed(handler.obtainMessage(1, this), 10L);
                return C2232b.a();
            }
            if (c0197a.f11747a) {
                LogK.i(this.f21508a, "Busy in opening " + c0197a.f11750g + ", postpone open request " + this.f21509c);
                Handler handler2 = ca.d.d().f11754a;
                handler2.sendMessageDelayed(handler2.obtainMessage(1, this), 10L);
                return C2232b.a();
            }
            if (c0197a.b) {
                Handler handler3 = ca.d.d().f11754a;
                handler3.sendMessageDelayed(handler3.obtainMessage(1, this), 10L);
                LogK.i(this.f21508a, "Busy in closing " + c0197a.f11750g + ", postpone open request " + this.f21509c);
                return C2232b.a();
            }
        }
        l.g().c("1:createActivity2openCamera");
        l.g().m("2:[HAL]openCamera@" + this.f21509c);
        int i10 = 0;
        while (true) {
            try {
                LogK.i(this.f21508a, "openCamera: retries = " + i10);
                CameraManager cameraManager = AbstractC2233c.b().f11751a;
                Handler handler4 = ca.d.d().f11754a;
                LogK.i(this.f21508a, "openCamera: E: cid = " + this.f21509c);
                cameraManager.openCamera(this.f21509c, this.e, handler4);
                AbstractC2233c.b().a(this.f21509c).f11747a = true;
                LogK.i(this.f21508a, "openCamera: X: cid = " + this.f21509c);
                return C2232b.a();
            } catch (CameraAccessException e2) {
                Log.d(this.f21508a, "CameraAccessException: Can't open camera " + this.f21509c, new Object[0]);
                return new C2232b<>(e2);
            } catch (IllegalArgumentException | SecurityException e4) {
                Log.d(this.f21508a, "Can't open camera " + this.f21509c + ", " + e4, new Object[0]);
                i10++;
                if (i10 > 10) {
                    Log.d(this.f21508a, "Retry exceed max limit, return exception", new Object[0]);
                    return new C2232b<>(e4);
                }
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException e7) {
                    Log.e(this.f21508a, "InterruptedException: while opening camera " + this.f21509c, new Object[0]);
                    return new C2232b<>(e7);
                }
            }
        }
    }

    @Override // da.AbstractC2233c
    public final String c() {
        return "OpenCameraCallable";
    }

    @Override // da.AbstractC2233c
    public final void d(G2.d dVar) {
        Log.d(this.f21508a, "postCallback", new Object[0]);
        Bg.l.u(CameraSchedulers.sCameraSetupScheduler, dVar);
    }
}
