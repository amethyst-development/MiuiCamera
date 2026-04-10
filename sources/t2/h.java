package t2;

import A.O;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.android.camera.Camera;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.log.Log;
import j6.C2799d;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends BroadcastReceiver {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        boolean z4;
        Log.d("SubScreenStateBroadcastReceiver", "onReceive", new Object[0]);
        if (com.android.camera.data.data.j.I()) {
            Log.d("SubScreenStateBroadcastReceiver", "esp display is on", new Object[0]);
            return;
        }
        WeakReference<Activity> weakReferenceB = u9.a.b();
        DualScreenManager.b bVar = DualScreenManager.e;
        if (weakReferenceB == null || !(weakReferenceB.get() instanceof Camera)) {
            z4 = false;
        } else {
            bVar.a();
            if (DualScreenManager.d(weakReferenceB.get())) {
                z4 = true;
            }
        }
        Log.d("SubScreenStateBroadcastReceiver", O.b("camera is displaying ", z4), new Object[0]);
        if ("miui.intent.action.SUB_SCREEN_ON".equals(intent.getAction()) && z4) {
            bVar.a().g(C2799d.a(), false);
        } else {
            bVar.a();
            DualScreenManager.j(C2799d.a(), false);
        }
    }
}
