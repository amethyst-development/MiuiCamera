package U;

import A.C0644w3;
import A.N3;
import N3.d;
import Wb.f;
import android.bluetooth.BluetoothAdapter;
import android.provider.Settings;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void a(int i10) {
        boolean z4;
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.h0();
        if (f.c("support_bluetooth_mic", false)) {
            z4 = true;
        } else {
            Log.d("BluetoothScoManager", "(stopBluetoothSco)not supported bluetooth headset mic!", new Object[0]);
            z4 = false;
        }
        if (z4 && d.a() && Z.a.f().g("pref_earphone_key", false)) {
            int i11 = Settings.Secure.getInt(Global.getApplication().getContentResolver(), "miui_bluetooth_sco_state", 0);
            Log.d("BluetoothScoManager", C0644w3.i("system bluetooth sco state:", i11), new Object[0]);
            if (i11 == 1) {
                return;
            }
            if (BluetoothAdapter.getDefaultAdapter().getProfileConnectionState(1) != 2) {
                Log.d("BluetoothScoManager", "bluetooth headset no connect:", new Object[0]);
            } else {
                N3.a();
            }
        }
    }
}
