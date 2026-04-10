package ic;

import android.content.Context;
import android.provider.Settings;
import miui.security.SecurityManager;

/* JADX INFO: renamed from: ic.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2768a {
    public static boolean a(Context context) {
        try {
            if (Settings.Secure.getInt(context.getApplicationContext().getContentResolver(), "access_control_lock_enabled", -1) != 1) {
                return false;
            }
            SecurityManager securityManager = (SecurityManager) context.getSystemService("security");
            return securityManager.getApplicationAccessControlEnabled("com.miui.gallery") && !securityManager.checkAccessControlPass("com.miui.gallery");
        } catch (Throwable unused) {
            return false;
        }
    }
}
