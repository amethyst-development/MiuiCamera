package C3;

import P5.C0996g;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import cc.C1437b;
import cc.C1439d;
import com.android.camera.BatteryDetector;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import java.util.HashSet;

/* JADX INFO: renamed from: C3.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0788p extends B3.l<Integer, BaseModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1552h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1553i;

    @Override // B3.d
    public final void a() {
        this.f1552h = u(0).intValue();
        if (o()) {
            Log.d("BatteryEmergencyASD", "  mBatteryEmergencyState value : " + this.f1552h, new Object[0]);
            boolean z4 = BatteryDetector.f12065j;
            BatteryDetector batteryDetector = BatteryDetector.a.f12072a;
            int i10 = (this.f1552h & 1) != 0 ? 1 : 0;
            batteryDetector.getClass();
            Log.d("BatteryDetector", "setBatteryEmergencySate = " + i10, new Object[0]);
            batteryDetector.f12071i = i10;
            batteryDetector.c();
            this.f1553i = this.f1552h;
            Z.a.i().f21937G = (this.f1552h & 2) != 0;
            Z.a.i().f21938H = (this.f1552h & 4) != 0;
            C1439d c1439dF = C1439d.f();
            C1439d.a aVar = C1439d.a.b;
            boolean z7 = (this.f1552h & 8) != 0;
            if (c1439dF.d instanceof C1437b) {
                Log.d("VibratorContext", "updateCameraVibratorType: type = " + aVar + ", isAdd = " + z7, new Object[0]);
                if (z7) {
                    ((C1437b) c1439dF.d).f11761c.add(aVar);
                    return;
                }
                HashSet hashSet = ((C1437b) c1439dF.d).f11761c;
                if (hashSet.contains(aVar)) {
                    hashSet.remove(aVar);
                }
            }
        }
    }

    @Override // B3.d
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    public final String f() {
        return "BatteryEmergencyASD";
    }

    @Override // B3.d
    public final boolean g() {
        C0996g c0996g = this.b;
        return c0996g != null && c0996g.B0(d6.I.f20850u2.b());
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.j
    public final boolean o() {
        return this.f1553i != this.f1552h;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Integer> t() {
        return d6.I.f20850u2.a();
    }
}
