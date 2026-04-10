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

/* JADX INFO: renamed from: A.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0631u0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BatteryDetector f407a;

    public C0631u0(BatteryDetector batteryDetector) {
        this.f407a = batteryDetector;
    }

    @Override // android.content.BroadcastReceiver
    @JacocoIgnore(ignore = false, key = "!isSupportLowBatteryCloudControl", type = 0)
    public final void onReceive(Context context, Intent intent) {
        BatteryDetector batteryDetector;
        WeakReference<BatteryDetector.b> weakReference;
        if (intent == null || (weakReference = (batteryDetector = this.f407a).d) == null || weakReference.get() == null || !TextUtils.equals(intent.getAction(), "android.intent.action.BATTERY_CHANGED")) {
            return;
        }
        int i10 = 0;
        int intExtra = intent.getIntExtra(com.xiaomi.onetrack.b.a.d, 0);
        int intExtra2 = intent.getIntExtra("scale", 100);
        int intExtra3 = intent.getIntExtra("temperature", -1);
        int i11 = (int) ((intExtra / intExtra2) * 100.0f);
        if (C2797b.f22994j || intExtra < 0) {
            return;
        }
        StringBuilder sbB = C0589l2.b(i11, intExtra3, "onReceive battery = ", " temperature = ", " cutoff = ");
        boolean z4 = C2797b.f23001q;
        sbB.append(z4);
        Log.d("BatteryDetector", sbB.toString(), new Object[0]);
        batteryDetector.f12068f = i11;
        batteryDetector.f12069g = intExtra3;
        if (i11 <= 5 && z4) {
            i10 = 1;
        }
        if (i11 <= 2) {
            i10 |= 4;
        }
        if (batteryDetector.f12071i == 1) {
            i10 |= 1;
        }
        if (intExtra3 <= -50) {
            i10 |= 8;
        }
        batteryDetector.b(i10);
    }
}
