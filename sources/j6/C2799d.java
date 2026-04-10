package j6;

import A.W;
import android.app.Application;
import android.content.ContextWrapper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.Display;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: j6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2799d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f23012a = -1;

    public static int a() {
        if (f23012a == -1) {
            try {
                f23012a = ((Integer) Ci.a.c(null, Display.class, "SUB_BUILTIN_DISPLAY")).intValue();
                Log.d("Fw36ReflectionUtil", "getSubScreenDisplayId: " + f23012a, new Object[0]);
            } catch (Exception e) {
                Log.e("Fw36ReflectionUtil", W.d(e, "reflect exception: "), new Object[0]);
                f23012a = 1;
            }
        }
        return f23012a;
    }

    public static void b(@NonNull ContextWrapper contextWrapper, int i10) {
        PowerManager powerManager = (PowerManager) contextWrapper.getSystemService("power");
        try {
            Class<?> cls = powerManager.getClass();
            Class cls2 = Integer.TYPE;
            Ci.a.e(cls, powerManager, "goToSleep", new Class[]{cls2, Long.TYPE, cls2, cls2}, Integer.valueOf(i10), Long.valueOf(SystemClock.uptimeMillis()), 0, 0);
        } catch (Exception e) {
            Log.e("Fw36ReflectionUtil", W.d(e, "reflect exception: "), new Object[0]);
        }
    }

    public static void c(@NonNull Application application) {
        PowerManager powerManager = (PowerManager) application.getSystemService("power");
        try {
            Class<?> cls = powerManager.getClass();
            Class cls2 = Long.TYPE;
            Class cls3 = Integer.TYPE;
            Ci.a.e(cls, powerManager, "wakeUp", new Class[]{cls2, cls3, String.class, cls3}, Long.valueOf(SystemClock.uptimeMillis()), 2, "rearDisplayPreview", Integer.valueOf(a()));
        } catch (Exception e) {
            Log.e("Fw36ReflectionUtil", W.d(e, "reflect exception: "), new Object[0]);
        }
    }
}
