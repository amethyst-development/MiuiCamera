package dc;

import android.app.Application;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static boolean a() {
        try {
            Application application = Global.getApplication();
            Bundle bundle = application.getPackageManager().getServiceInfo(new ComponentName(application, "com.xiaomi.camera.videocast.VideoCastTileService"), 128).metaData;
            if (bundle == null) {
                return false;
            }
            String string = bundle.getString("com.android.device.restriction");
            if (TextUtils.isEmpty(string)) {
                return false;
            }
            for (String str : string.split(";")) {
                if (str != null && str.trim().equals(C3594c.f29858a)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.d("VideoCastUtil", "isRemoteOnlineSupported(): service does not exist", new Object[0]);
            return false;
        }
    }
}
