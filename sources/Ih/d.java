package Ih;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.Nullable;
import miuix.core.util.SystemProperties;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Boolean f3794a;
    public static Boolean b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f3795c;

    static {
        if (Build.VERSION.SDK_INT < 33) {
            f3794a = Boolean.FALSE;
            f3795c = -1;
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(SystemProperties.get("persist.sys.background_blur_supported", "false"));
        f3794a = boolValueOf;
        if (Ec.a.j() > 1) {
            f3795c = SystemProperties.getInt("persist.sys.advanced_visual_release", -1);
        } else if (Ec.a.j() == 1) {
            f3795c = SystemProperties.getInt("persist.sys.background_blur_version", -1);
        }
        Log.i("HyperMaterialUtils", "SUPPORT = " + boolValueOf + ", OS = " + Ec.a.j() + ", VERSION = " + f3795c + ", DEFAULT = " + Boolean.valueOf(SystemProperties.get("persist.sys.background_blur_status_default", "false")));
    }

    public static synchronized boolean a(@Nullable Context context) {
        if (!f3794a.booleanValue()) {
            return false;
        }
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(Settings.Secure.getInt(context.getContentResolver(), "background_blur_enable", 0) == 1);
        b = boolValueOf;
        return boolValueOf.booleanValue();
    }
}
