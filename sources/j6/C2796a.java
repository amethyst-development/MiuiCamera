package j6;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: j6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2796a {
    public static Display[] a(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        return (i10 > 32 || (i10 == 32 && Build.VERSION.PREVIEW_SDK_INT != 0)) ? ((DisplayManager) context.getSystemService("display")).getDisplays("android.hardware.display.category.ALL_INCLUDING_DISABLED") : ((DisplayManager) context.getSystemService("display")).getDisplays();
    }

    public static boolean b() {
        StringBuilder sb2 = new StringBuilder("isAndroidS sdk ");
        int i10 = Build.VERSION.SDK_INT;
        sb2.append(i10);
        sb2.append(" preview sdk ");
        int i11 = Build.VERSION.PREVIEW_SDK_INT;
        sb2.append(i11);
        Log.d("CompatibilityUtils", sb2.toString(), new Object[0]);
        return i10 > 30 || (i10 == 30 && i11 != 0);
    }

    public static boolean c(int i10) {
        return i10 == 1212500294;
    }

    public static int d() {
        return Build.VERSION.SDK_INT >= 33 ? 2 : 0;
    }

    public static void e(Window window) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.layoutInDisplayCutoutMode = Build.VERSION.SDK_INT > 29 ? 3 : 1;
        window.setAttributes(attributes);
    }

    public static void f(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            accessibilityNodeInfo.setStateDescription(str);
        }
    }
}
