package cc;

import A.S;
import cc.C1439d;
import com.android.camera.log.Log;
import java.util.HashSet;
import miuix.view.g;

/* JADX INFO: renamed from: cc.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1437b implements InterfaceC1436a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ti.a f11760a;
    public final float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f11761c;

    public C1437b(Ti.a aVar, boolean z4, float[] fArr) {
        this.f11760a = aVar;
        this.b = fArr;
        HashSet hashSet = new HashSet();
        this.f11761c = hashSet;
        if (z4) {
            hashSet.add(C1439d.a.f11765a);
        }
    }

    @Override // cc.InterfaceC1436a
    public final void a() {
        Log.d("LinearMotorStrategyVersion2", "performModeSwitch: ", new Object[0]);
        this.f11760a.d(g.f26599C, 2);
    }

    @Override // cc.InterfaceC1436a
    public final void b() {
        Log.d("LinearMotorStrategyVersion2", "performBokehAdjust: ", new Object[0]);
        this.f11760a.d(g.f26598B, 2);
    }

    @Override // cc.InterfaceC1436a
    public final void c() {
        Log.d("LinearMotorStrategyVersion2", "performEditModeList: ", new Object[0]);
        this.f11760a.d(g.f26599C, 2);
    }

    @Override // cc.InterfaceC1436a
    public final void d() {
        Log.d("LinearMotorStrategyVersion2", "performSelectZoomLightMM: ", new Object[0]);
        boolean zContains = this.f11761c.contains(C1439d.a.f11765a);
        Ti.a aVar = this.f11760a;
        if (!zContains) {
            aVar.d(g.f26610k, 0);
            return;
        }
        aVar.b(Math.max(this.b[0], 0.0f), g.f26610k);
    }

    @Override // cc.InterfaceC1436a
    public final void e() {
        Log.d("LinearMotorStrategyVersion2", "performTopEditorLongClickEnter: ", new Object[0]);
        this.f11760a.d(g.f26599C, 2);
    }

    @Override // cc.InterfaceC1436a
    public final void h() {
        this.f11760a.d(g.f26610k, 0);
    }

    @Override // cc.InterfaceC1436a
    public final void i() {
        this.f11760a.c(g.f26598B);
    }

    @Override // cc.InterfaceC1436a
    public final void j() {
        Log.d("LinearMotorStrategyVersion2", "performEVChange: ignore...", new Object[0]);
    }

    @Override // cc.InterfaceC1436a
    public final void k() {
        Log.d("LinearMotorStrategyVersion2", "performSelectZoomNormal: ", new Object[0]);
        boolean zContains = this.f11761c.contains(C1439d.a.b);
        Ti.a aVar = this.f11760a;
        if (!zContains) {
            aVar.d(g.f26598B, 2);
            return;
        }
        float fMax = Math.max(this.b[2], 0.0f);
        Log.d("LinearMotorStrategyVersion2", S.e(fMax, "performSelectZoomNormal:zoomVibratorStrength = "), new Object[0]);
        aVar.b(fMax, g.f26598B);
    }

    @Override // cc.InterfaceC1436a
    public final void l() {
        Log.d("LinearMotorStrategyVersion2", "performSwitchFilter: ", new Object[0]);
        this.f11760a.d(g.f26599C, 2);
    }

    @Override // cc.InterfaceC1436a
    public final void m() {
        Log.d("LinearMotorStrategyVersion2", "performBurstCapture: ", new Object[0]);
        this.f11760a.a(217);
    }

    @Override // cc.InterfaceC1436a
    public final void n() {
        Log.d("LinearMotorStrategyVersion2", "performSelectZoomNormalMM: ", new Object[0]);
        boolean zContains = this.f11761c.contains(C1439d.a.f11765a);
        Ti.a aVar = this.f11760a;
        if (!zContains) {
            aVar.d(g.f26610k, 2);
            return;
        }
        float f10 = this.b[1];
        if (f10 < 0.0f) {
            f10 = 0.2f;
        }
        aVar.b(f10, g.f26610k);
    }

    @Override // cc.InterfaceC1436a
    public final void p() {
        Log.d("LinearMotorStrategyVersion2", "performSwitchCamera: ", new Object[0]);
        this.f11760a.d(g.f26597A, 2);
    }

    @Override // cc.InterfaceC1436a
    public final void r() {
        Log.d("LinearMotorStrategyVersion2", "performSnapClick: effect > 217", new Object[0]);
        this.f11760a.a(217);
    }

    @Override // cc.InterfaceC1436a
    public final void s() {
        Log.d("LinearMotorStrategyVersion2", "performPopZoomPanel: ", new Object[0]);
        this.f11760a.d(g.f26612m, 2);
    }

    @Override // cc.InterfaceC1436a
    public final void v() {
        Log.d("LinearMotorStrategyVersion2", "performImagePrint: ", new Object[0]);
        this.f11760a.d(g.f26625z, 2);
    }

    @Override // cc.InterfaceC1436a
    public final void w() {
        this.f11760a.d(g.f26610k, 2);
    }
}
