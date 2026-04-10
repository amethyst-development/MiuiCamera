package A3;

import A.N2;
import V3.InterfaceC1065d0;
import V3.InterfaceC1066e;
import android.text.TextUtils;
import com.android.camera.BatteryDetector;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.rx.CameraSchedulers;
import j6.C2797b;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A3.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0717p0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f784a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0717p0(int i10, int i11) {
        this.f784a = i11;
        this.b = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    @Override // java.util.function.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        boolean z4 = true;
        int i10 = this.b;
        switch (this.f784a) {
            case 0:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                o3.o oVar = new o3.o();
                if (interfaceC1065d0.Wb(13, 255)) {
                    oVar.d(13, 255, 3);
                }
                oVar.d(7, i10, 2);
                oVar.f27103c = new o3.x();
                interfaceC1065d0.Bd(oVar);
                break;
            case 1:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                b0.D d = (b0.D) Z.a.a().v(b0.D.class);
                boolean z7 = (i10 & 1) != 0;
                boolean z10 = z7 && (i10 & 8) != 0;
                if (d.isEmpty()) {
                    Log.w("ConfigChangeImpl", "onLowBatteryNotification: config flash is empty, don't ban flash", new Object[0]);
                    z7 = false;
                }
                if (!b0.D.x()) {
                    Log.w("ConfigChangeImpl", "onLowBatteryNotification: don't ban flash", new Object[0]);
                    z7 = false;
                }
                if (Z.a.f().K() && d.f11183g) {
                    boolean z11 = BatteryDetector.f12065j;
                    BatteryDetector batteryDetector = BatteryDetector.a.f12072a;
                    if (batteryDetector.f12071i != 1 || batteryDetector.f12068f > 5 || !C2797b.f23001q || batteryDetector.f12069g > -50) {
                    }
                } else {
                    Log.w("ConfigChangeImpl", "onLowBatteryNotification: don't ban fill light", new Object[0]);
                    z10 = false;
                }
                boolean z12 = z7 | z10 | d.e;
                String strO = d.o(j10.getModuleIndex());
                if (z7 || z10) {
                    strO = SessionDescription.SUPPORTED_SDP_VERSION;
                }
                Log.d("ConfigChangeImpl", "onLowBatteryNotification: action = " + i10 + ", isNeedBanFlash = " + z7 + ", isNeedBanFillLight = " + z10 + ", configFlash.isBanned = " + d.e + ", isUpdateBanFlash = " + z12 + ", flashMode = " + strO, new Object[0]);
                if (z12) {
                    int moduleIndex = j10.getModuleIndex();
                    Log.d("ModuleUtil", N2.g("updateFlashModeAndRefreshUIBattery flashMode = ", strO), new Object[0]);
                    if (!TextUtils.isEmpty(strO)) {
                        com.android.camera.data.data.j.q0(moduleIndex, strO);
                    }
                    if (!j10.isDoingAction() || SessionDescription.SUPPORTED_SDP_VERSION.equals(strO) || "104".equals(strO)) {
                        j10.getUserEventMgr().updatePreferenceInWorkThread(10);
                    } else {
                        j10.getUserEventMgr().updatePreferenceTrampoline(10);
                    }
                    Bg.l.u(CameraSchedulers.sMainThreadScheduler, new I.g(3));
                    if (!z7 && !z10) {
                        z4 = false;
                    }
                    d.e = z4;
                }
                break;
            case 2:
                ((InterfaceC1065d0) obj).U3(7, i10, 2);
                break;
            case 3:
                ((T3.a) obj).v0(i10);
                break;
            default:
                ((InterfaceC1066e) obj).updateTips(i10);
                break;
        }
    }
}
