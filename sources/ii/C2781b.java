package ii;

import Ih.o;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import android.view.Display;
import androidx.annotation.Nullable;
import miuix.core.util.SystemProperties;

/* JADX INFO: renamed from: ii.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2781b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f22804a = SystemProperties.getInt("persist.sys.secondary_builtin_display_id", -1);

    public static int a() {
        if (C2780a.f22800f) {
            return 3;
        }
        if (C2780a.f22801g) {
            return 4;
        }
        if (C2780a.f22802h) {
            return 5;
        }
        if (C2780a.b) {
            return 2;
        }
        if (C2780a.f22799c) {
            return 11;
        }
        return C2780a.d ? 10 : 1;
    }

    public static boolean b(Context context, @Nullable Display display) {
        if (display == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    display = context.getDisplay();
                } catch (Exception unused) {
                }
            }
            if (display == null) {
                try {
                    display = ((DisplayManager) context.getSystemService("display")).getDisplay(0);
                } catch (Exception unused2) {
                }
            }
        }
        if (display == null || display.getName() == null) {
            return false;
        }
        return display.getName().toLowerCase().contains("carlink") || display.getName().toLowerCase().contains("ucar");
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(Context context) {
        char c6;
        String string = context.getResources().getConfiguration().toString();
        if (!string.contains("screenType=0")) {
            c6 = string.contains("screenType=1") ? (char) 1 : string.contains("screenType=2") ? (char) 2 : string.contains("screenType=3") ? (char) 3 : string.contains("screenType=4") ? (char) 4 : string.contains("screenType=5") ? (char) 5 : (char) 0;
        }
        if (a() == 4) {
            return c6 == 1;
        }
        Point point = new Point();
        o.b(context, point);
        return ((int) (((float) Math.max(point.x, point.y)) / context.getResources().getDisplayMetrics().density)) <= 640;
    }

    public static boolean d(Context context) {
        Point pointB = Ih.a.b(context);
        return ((float) Math.min(pointB.x, pointB.y)) > context.getResources().getDisplayMetrics().density * 600.0f;
    }

    public static boolean e(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "synergy_mode", 0) == 1;
        } catch (Exception e) {
            Log.w("Miuix.DeviceHelper", "isXiaomiSynergy warning!! context cannot get synergy_mode: " + e);
            return false;
        }
    }
}
