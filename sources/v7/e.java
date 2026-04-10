package v7;

import A.C0535a3;
import E2.x;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static boolean a(String str) {
        try {
            PackageManager packageManager = C0535a3.f245a.getPackageManager();
            int applicationEnabledSetting = packageManager.getApplicationEnabledSetting(str);
            x.e("PkgUtils", "state: " + applicationEnabledSetting);
            return applicationEnabledSetting != 0 ? applicationEnabledSetting == 1 : packageManager.getApplicationInfo(str, 0).enabled;
        } catch (IllegalArgumentException unused) {
            return false;
        } catch (Exception e) {
            x.g("PkgUtils", e.toString(), e);
            return false;
        }
    }
}
