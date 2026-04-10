package A;

import android.app.Application;
import android.content.Intent;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class V3 {
    public static void a(int i10, int i11) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        Log.d("ThermalHelper", "notifyThermalRecordStop: quality = " + i10 + ", fps = " + i11, new Object[0]);
        Intent intent = new Intent();
        intent.setPackage("com.miui.powerkeeper");
        intent.setAction("record_end");
        intent.putExtra("quality", i10);
        intent.putExtra("fps", i11);
        Global.getApplication().sendBroadcast(intent);
    }

    @JacocoIgnore(ignore = false, key = "supportHighScreenRefreshRate", type = 0)
    public static void b(Application application, boolean z4) {
        Log.d("ThermalHelper", O.b("updateDisplayFrameRate: ", z4), new Object[0]);
        Intent intent = new Intent();
        intent.setPackage("com.miui.powerkeeper");
        intent.setAction("com.miui.powerkeeper.set_fps");
        intent.putExtra("pkg", application.getPackageName());
        intent.putExtra("uid", application.getApplicationInfo().uid);
        intent.putExtra("isRestore", z4);
        Global.getApplication().sendBroadcast(intent);
    }
}
