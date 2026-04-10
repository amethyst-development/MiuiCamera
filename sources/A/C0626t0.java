package A;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.android.camera.BatteryDetector;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import j6.C2797b;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: A.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0626t0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BatteryDetector f400a;

    public C0626t0(BatteryDetector batteryDetector) {
        this.f400a = batteryDetector;
    }

    @Override // android.content.BroadcastReceiver
    @JacocoIgnore(ignore = false, key = "isSupportLowBatteryCloudControl", type = 0)
    public final void onReceive(Context context, Intent intent) {
        BatteryDetector batteryDetector;
        WeakReference<BatteryDetector.b> weakReference;
        int i10;
        if (intent == null || (weakReference = (batteryDetector = this.f400a).d) == null || weakReference.get() == null || !TextUtils.equals(intent.getAction(), "sys.action.lowbattery.control")) {
            return;
        }
        int i11 = 0;
        batteryDetector.f12068f = intent.getIntExtra("batterylevel", 0);
        batteryDetector.f12070h = intent.getIntExtra("falshClose", 1);
        batteryDetector.f12069g = intent.getIntExtra("temperature", 0);
        Log.e("BatteryDetector", "onCreate battery = " + batteryDetector.f12068f + " mFlashLightCLoseState = " + batteryDetector.f12070h + " mBatteryTemperature = " + batteryDetector.f12069g, new Object[0]);
        if (C2797b.f22994j || (i10 = batteryDetector.f12068f) < 0) {
            return;
        }
        if (i10 <= 5 && batteryDetector.f12070h == 1) {
            i11 = 1;
        }
        if (i10 <= 2) {
            i11 |= 4;
        }
        if (batteryDetector.f12071i == 1) {
            i11 |= 1;
        }
        if (batteryDetector.f12069g <= -50) {
            i11 |= 8;
        }
        batteryDetector.b(i11);
    }
}
