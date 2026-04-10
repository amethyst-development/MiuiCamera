package I;

import V3.B;
import V3.e1;
import android.content.Intent;
import android.provider.MiuiSettings;
import com.android.camera.log.Log;
import com.android.camera.log.LogP;
import com.xiaomi.camera.basic.Global;
import java.util.List;
import l5.C2883c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3631a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.x2.run():void, I.f.run():void, L3.l.a(L3.a, long, java.lang.String[]):void] */
    public /* synthetic */ g(int i10) {
        this.f3631a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List cloudDataList;
        switch (this.f3631a) {
            case 0:
                B bA = B.a();
                if (bA != null) {
                    bA.findBestWatermarkItem(89);
                }
                break;
            case 1:
                LogP.i("PerformanceManager", "logSystemCheck sendBroadcast to CatchLog.");
                Intent intent = new Intent("com.android.camera.logsystem.check");
                intent.setPackage("com.bsp.catchlog");
                intent.putExtra("packagesource", Global.getApplication().getPackageName());
                Global.getApplication().sendBroadcast(intent);
                break;
            case 2:
                try {
                    try {
                        cloudDataList = MiuiSettings.SettingsCloudData.getCloudDataList(Global.getApplication().getContentResolver(), "camera_hal");
                    } catch (Throwable unused) {
                    }
                    String string = cloudDataList != null ? cloudDataList.toString() : "";
                    Y0.a.a(string);
                } catch (Exception e) {
                    Log.w("HalCloudDataManager", "onError| " + e.getLocalizedMessage(), new Object[0]);
                    Y0.a.b("{}");
                    return;
                }
                break;
            default:
                e1.impl().ifPresent(new C2883c(1));
                break;
        }
    }
}
