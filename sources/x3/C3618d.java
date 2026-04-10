package x3;

import A3.M0;
import P5.C1004k;
import P5.G;
import P5.H;
import V3.InterfaceC1087o0;
import V3.M;
import android.annotation.SuppressLint;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.module.Camera2Module;
import java.lang.ref.WeakReference;
import l2.C2863a;
import org.apache.poi.hssf.record.UnknownRecord;
import s3.InterfaceC3314j;

/* JADX INFO: renamed from: x3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3618d implements M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Camera2Module> f29998a;
    public float b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29999c;

    public C3618d(Camera2Module camera2Module, boolean z4) {
        this.f29998a = new WeakReference<>(camera2Module);
        this.f29999c = !z4;
    }

    @Override // V3.M
    @SuppressLint({"WrongConstant"})
    public final void Ee() {
        if (m()) {
            s(false);
        }
    }

    public final void init() {
        registerProtocol();
        if (m()) {
            G gN = this.f29998a.get().getCameraManager().N();
            H h10 = gN.f6521a;
            if (!h10.f6710m2) {
                h10.f6710m2 = true;
            }
            gN.c().ifPresent(new C1004k(gN, 1));
        }
        InterfaceC1087o0.impl().ifPresent(new C2863a(6));
    }

    @Override // V3.M
    public final void j6(float f10) {
        if (m() && this.f29999c) {
            this.b = f10;
            WeakReference<Camera2Module> weakReference = this.f29998a;
            n(weakReference.get().getModuleState().G());
            weakReference.get().getUserEventMgr().updatePreferenceInWorkThread(new int[0]);
        }
    }

    public final boolean m() {
        return this.f29998a.get() != null;
    }

    public final void n(C1497p c1497p) {
        if (!this.f29999c) {
            this.b = 1.0f;
        }
        float f10 = this.b;
        C1497p c1497p2 = new C1497p();
        c1497p2.f13716H = -1000;
        c1497p2.f13718J = 2;
        if (c1497p != null) {
            c1497p2.f13720a = c1497p.f13720a;
            c1497p2.b = (int) (c1497p.b * f10);
            c1497p2.f13721c = (int) (c1497p.f13721c * f10);
            c1497p2.d = (int) (c1497p.d * f10);
            c1497p2.e = (int) (c1497p.e * f10);
            c1497p2.f13722f = (int) (c1497p.f13722f * f10);
            c1497p2.f13723g = (int) (c1497p.f13723g * f10);
            c1497p2.f13724h = (int) (c1497p.f13724h * f10);
            c1497p2.f13725i = (int) (c1497p.f13725i * f10);
            c1497p2.f13726j = (int) (c1497p.f13726j * f10);
            c1497p2.f13727k = (int) (c1497p.f13727k * f10);
            c1497p2.f13728l = (int) (c1497p.f13728l * f10);
            c1497p2.f13729m = (int) (c1497p.f13729m * f10);
            c1497p2.f13730n = (int) (c1497p.f13730n * f10);
            c1497p2.f13731o = (int) (c1497p.f13731o * f10);
            c1497p2.f13732p = (int) (c1497p.f13732p * f10);
            c1497p2.f13738v = (int) (c1497p.f13738v * f10);
            c1497p2.f13739w = (int) (c1497p.f13739w * f10);
            c1497p2.f13740x = (int) (c1497p.f13740x * f10);
            c1497p2.f13741y = (int) (c1497p.f13741y * f10);
            c1497p2.f13742z = (int) (c1497p.f13742z * f10);
            c1497p2.f13709A = (int) (c1497p.f13709A * f10);
            c1497p2.f13712D = c1497p.f13712D;
            c1497p2.f13713E = (int) (c1497p.f13713E * f10);
            c1497p2.f13733q = (int) (c1497p.f13733q * f10);
            c1497p2.f13734r = (int) (c1497p.f13734r * f10);
            c1497p2.f13735s = (int) (c1497p.f13735s * f10);
            c1497p2.f13736t = (int) (c1497p.f13736t * f10);
            c1497p2.f13737u = (int) (c1497p.f13737u * f10);
            c1497p2.f13710B = c1497p.f13710B;
            c1497p2.f13718J = c1497p.f13718J;
            c1497p2.f13715G = c1497p.f13715G;
            c1497p2.L = c1497p.L;
        }
        this.f29998a.get().getCameraManager().N().q(c1497p2);
    }

    public final void s(boolean z4) {
        if (m()) {
            WeakReference<Camera2Module> weakReference = this.f29998a;
            InterfaceC3314j cameraManager = weakReference.get().getCameraManager();
            boolean zX0 = cameraManager.x0();
            if (!z4 || (weakReference.get().mFaceAnim != null && !Z.a.f().J())) {
                InterfaceC1087o0.impl().ifPresent(new M0(zX0, 5));
            } else {
                if (!weakReference.get().getModuleState().D() || 1 == cameraManager.N().f6521a.f6694j0) {
                    return;
                }
                InterfaceC1087o0.impl().ifPresent(new com.android.camera2.compat.theme.custom.mm.aid.a(cameraManager, zX0));
            }
        }
    }

    @Override // V3.M
    public final void y0() {
        if (m()) {
            unRegisterProtocol();
            WeakReference<Camera2Module> weakReference = this.f29998a;
            weakReference.get().mFaceAnim = null;
            s(true);
            G gN = weakReference.get().getCameraManager().N();
            H h10 = gN.f6521a;
            if (h10.f6710m2) {
                h10.f6710m2 = false;
            }
            gN.c().ifPresent(new C1004k(gN, 1));
            weakReference.get().getUserEventMgr().onShineChanged(UnknownRecord.PHONETICPR_00EF);
        }
    }
}
