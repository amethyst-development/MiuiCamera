package A3;

import A.C0587l0;
import A.U3;
import S3.g;
import V3.InterfaceC1086o;
import com.android.camera.ActivityBase;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.lang.ref.WeakReference;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class x2 implements V3.F0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<ActivityBase> f840a;

    public x2(ActivityBase activityBase) {
        this.f840a = new WeakReference<>(activityBase);
    }

    @Override // V3.F0
    public final void N2(int i10) {
        com.android.camera.module.J jM = m();
        if (jM != null) {
            jM.getUserEventMgr().onShineChanged(i10);
        }
    }

    @Override // V3.F0
    public final void gf(int i10, boolean z4) {
        com.android.camera.module.J jM = m();
        if (jM == null) {
            return;
        }
        int moduleIndex = jM.getModuleIndex();
        f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
        boolean z7 = d0Var.f21805i == 5;
        final boolean zP = d0Var.P();
        if (z7 || zP) {
            boolean z10 = d0Var.f21799f;
            boolean zI = d0Var.i(moduleIndex);
            if (z10 != zI) {
                Log.d("ShineChangeImpl", A.O.b("beauty status changed: ", zI), new Object[0]);
                n(new Runnable() { // from class: A3.w2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!zP) {
                            V3.e1.a().updateConfigItem(212);
                            return;
                        }
                        InterfaceC1086o interfaceC1086oA = InterfaceC1086o.a();
                        if (interfaceC1086oA == null || !interfaceC1086oA.n2()) {
                            return;
                        }
                        interfaceC1086oA.Bc();
                    }
                });
            }
        }
        if (z4) {
            return;
        }
        N2(i10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    @Override // V3.F0
    @JacocoIgnore(ignore = false, key = "isSupportAmbientLighting", type = 2)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ja(boolean z4) {
        byte b;
        V3.c1 c1VarA = V3.c1.a();
        V3.B bA = V3.B.a();
        com.android.camera.module.J jM = m();
        if (jM == null || c1VarA == null) {
            return;
        }
        String strB = com.android.camera.data.data.v.b(jM.getModuleIndex());
        switch (strB.hashCode()) {
            case -983277782:
                b = !strB.equals("pref_ambient_lighting_blue") ? (byte) -1 : (byte) 5;
                break;
            case -983248178:
                if (strB.equals("pref_ambient_lighting_clod")) {
                    b = 3;
                    break;
                }
                break;
            case -982917624:
                if (strB.equals("pref_ambient_lighting_none")) {
                    b = 1;
                    break;
                }
                break;
            case -982662827:
                if (strB.equals("pref_ambient_lighting_warm")) {
                    b = 4;
                    break;
                }
                break;
            case 296236919:
                if (strB.equals("pref_ambient_lighting_nature")) {
                    b = 2;
                    break;
                }
                break;
            case 371901068:
                if (strB.equals("pref_ambient_lighting_purple")) {
                    b = 6;
                    break;
                }
                break;
        }
        if (b == 2 || b == 3 || b == 4 || b == 5 || b == 6) {
            com.android.camera.data.data.v.l0(true);
            com.android.camera.data.data.j.q0(jM.getModuleIndex(), "108");
            n(new F(c1VarA, 3));
            V3.e1.impl().ifPresent(new C0587l0(15));
            bA.fc("q", 194, 2849);
            Y.a aVar = Y.a.f10219f;
            int moduleIndex = jM.getModuleIndex();
            aVar.getClass();
            Y.a.n(moduleIndex, false, false, false, false);
        } else {
            com.android.camera.data.data.v.l0(false);
            if (z4) {
                com.android.camera.data.data.j.q0(jM.getModuleIndex(), SessionDescription.SUPPORTED_SDP_VERSION);
            }
            n(new U3(c1VarA, 2));
        }
        n(new A.I0(1));
    }

    public final com.android.camera.module.J m() {
        return (com.android.camera.module.J) Optional.ofNullable(this.f840a.get()).map(new A.J(2)).orElse(null);
    }

    public final void n(Runnable runnable) {
        Optional.ofNullable(this.f840a.get()).ifPresent(new C0739x(runnable, 2));
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(V3.F0.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(V3.F0.class, this);
    }
}
