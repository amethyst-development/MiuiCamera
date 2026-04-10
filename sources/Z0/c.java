package Z0;

import Z0.d;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import io.reactivex.functions.Consumer;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Consumer {
    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        A9.a aVar = (A9.a) obj;
        Log.v("MiviHelperForMiui", "[WTP]requestCloudData: E");
        String strA = d.a();
        if (!TextUtils.isEmpty(strA)) {
            Log.d("MiviHelperForMiui", "requestCloudData: config with local mivi info", new Object[0]);
            d.e(strA);
        } else if (!TextUtils.isEmpty(aVar.f896a)) {
            d.e(aVar.f896a);
        } else if (d.f10408c.get()) {
            Log.d("MiviHelperForMiui", "requestCloudData: set null info", new Object[0]);
            d.e(null);
        } else if (!new File("/odm/etc/camera/xiaomi/", "EcoInfo.json").exists()) {
            Log.d("MiviHelperForMiui", "listenSettingDataChange", new Object[0]);
            Global.getApplication().getContentResolver().registerContentObserver(Uri.parse("content://com.android.settings.cloud.CloudSettings/cloud_all_data/notify"), true, new d.a(new Handler(Looper.getMainLooper())));
        }
        Log.v("MiviHelperForMiui", "[WTP]requestCloudData: X");
    }
}
