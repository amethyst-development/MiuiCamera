package C;

import Wb.f;
import android.net.Uri;
import android.os.Build;
import com.market.sdk.utils.Constants$Properties;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1299a = f.a(Constants$Properties.RO_MIUI_UI_VERSION_NAME) + "." + f.a("ro.build.version.incremental");
    public static final Uri b;

    static {
        b = Uri.parse("content://".concat(Build.VERSION.SDK_INT >= 34 ? "com.miui.securitycore.model.MaintenanceModeProvider" : "com.miui.maintenancemode.model.MaintenanceModeProvider") + "/camera");
    }
}
