package P;

import A.C0558f1;
import A.C0594m2;
import A.C0644w3;
import A3.C0680f;
import P5.G;
import P5.H;
import P5.r;
import S3.g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1094s0;
import b0.A0;
import b0.C1311m0;
import b0.D0;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.J;
import f0.C2308j;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class d implements g, W3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<J> f6395a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public D0 f6396c;
    public boolean d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f6397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6398g;

    public d(BaseModule baseModule) {
        this.f6395a = new WeakReference<>(baseModule);
        this.b = baseModule.getModuleIndex();
    }

    @Override // W3.b
    public final void P0() {
        if (this.f6396c.f11193i) {
            InterfaceC1065d0.impl().ifPresent(new C0558f1(26));
        }
    }

    @Override // W3.b
    public boolean la(byte b) {
        WeakReference<J> weakReference = this.f6395a;
        J j10 = weakReference.get();
        if (j10 == null || !j10.isDeviceAndModuleAlive()) {
            return false;
        }
        boolean z4 = C2308j.f21847r0;
        if (z4) {
            Log.d("ExposureModeManager", C0644w3.i("onExposureModeActionUpdate(): newValue = ", b), new Object[0]);
        }
        if (z4) {
            Log.d("ExposureModeManager", C0644w3.i("setExposureMode(): ", b), new Object[0]);
        }
        this.f6397f = b;
        D0 d02 = this.f6396c;
        String string = Byte.toString(b);
        int i10 = this.b;
        d02.setComponentValue(i10, string);
        this.f6396c.m(i10);
        C1311m0 c1311m0 = (C1311m0) Z.a.a().v(C1311m0.class);
        c1311m0.z(i10);
        c1311m0.y(i10);
        c1311m0.I(i10, c1311m0.getComponentValue(i10));
        A0 a02 = (A0) Z.a.a().v(A0.class);
        a02.p();
        a02.o(i10, a02.getComponentValue(i10));
        j10.getUserEventMgr().updatePreferenceInWorkThread(114, 15, 16, 104);
        if (this.f6396c.f11193i) {
            int moduleIndex = weakReference.get().getModuleIndex();
            if (this.f6396c == null) {
                n();
            }
            D0 d03 = this.f6396c;
            if (d03.f11193i) {
                int i11 = Integer.parseInt(d03.getComponentValue(moduleIndex));
                if (this.f6398g || this.d != this.f6396c.l() || this.e != i11) {
                    this.f6396c.f11188a = !r0.l();
                    InterfaceC1094s0.impl().ifPresent(new C0680f(14));
                    this.e = i11;
                }
                this.d = this.f6396c.l();
                this.f6398g = false;
            }
        }
        return true;
    }

    @Override // P.g
    @JacocoIgnore(ignore = false, key = "isSupportExposureModeAdjust", type = 2)
    public void m() {
        byte b = this.f6397f;
        if (C2308j.f21847r0) {
            Log.d("ExposureModeManager", C0644w3.i("applyExposureMode(): apply ExposureMode to device = ", b), new Object[0]);
        }
        G gN = this.f6395a.get().getCameraManager().N();
        gN.getClass();
        C0594m2.k(b, "setExposureMode(): ", "CameraConfigManager");
        H h10 = gN.f6521a;
        h10.getClass();
        Log.d("CameraConfigs", "setExposureMode: " + ((int) b), new Object[0]);
        h10.f6671e0 = b;
        gN.c().ifPresent(new r(gN, 3));
    }

    public final void n() {
        D0 d02 = (D0) Z.a.a().v(D0.class);
        this.f6396c = d02;
        try {
            this.f6397f = Byte.parseByte(d02.getComponentValue(this.b));
        } catch (Exception unused) {
            this.f6397f = (byte) 0;
        }
        this.d = this.f6396c.l();
        this.f6398g = true;
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(W3.b.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(W3.b.class, this);
    }
}
