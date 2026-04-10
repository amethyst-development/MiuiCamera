package A;

import B.b;
import android.hardware.display.DisplayManager;
import android.provider.Settings;
import com.android.camera.CameraAppImpl;
import com.android.camera.log.Log;
import java.lang.Thread;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class O2 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CameraAppImpl f116a;
    public Thread.UncaughtExceptionHandler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f117c = new AtomicBoolean();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final O2 f118a = new O2();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        q3.b.j().f(false);
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        int iZ = qVarF.z();
        String strConcat = "G".concat("6.2.000870.5");
        Locale locale = Locale.ENGLISH;
        StringBuilder sbB = C0589l2.b(iB, iZ, "Camera FC, @Module = ", " And @CameraId = ", " And @Version = ");
        sbB.append(strConcat);
        Log.e("CameraFCHandler", sbB.toString(), new Object[0]);
        StringBuilder sb2 = new StringBuilder("Error:Java Crash");
        if (th2.toString().contains(":")) {
            sb2.append(" ");
            sb2.append(th2.toString().split(":")[0]);
        }
        if (th2.getStackTrace().length > 0) {
            sb2.append(" ");
            sb2.append(th2.getStackTrace()[0]);
        }
        L3.l.g().a(L3.a.f4659P0, 2000L, sb2.toString());
        String str = B.b.e;
        b.C0005b.f1035a.a(1, -1, iB, System.currentTimeMillis());
        Log.e("CameraFCHandler", "Camera FC, msg=" + th2.getMessage(), th2);
        hb.b.c().a("CameraFCHandler");
        if (this.f117c.compareAndSet(false, true)) {
            CameraAppImpl cameraAppImpl = this.f116a;
            if (cameraAppImpl != null) {
                DisplayManager displayManager = (DisplayManager) cameraAppImpl.getSystemService(DisplayManager.class);
                try {
                    if (1 == Settings.System.getInt(cameraAppImpl.getContentResolver(), "screen_brightness_mode")) {
                        try {
                            displayManager.setTemporaryAutoBrightnessAdjustment(0.0f);
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Settings.SettingNotFoundException | SecurityException e) {
                    Log.e("CameraFCHandler", W.d(e, "Meet exception when resetBrightnessInAutoMode(): "), new Object[0]);
                }
                F2.e(-1);
                F2.f(false);
            }
            C3593b.C0436b.f29857a.A0();
            if (cameraAppImpl != null && Wb.f.c("cam.app.debug.memory.oomdump", true) && !C3594c.g() && ((th2 instanceof OutOfMemoryError) || ((th2.getMessage() != null && th2.getMessage().contains("OOM")) || th2.toString().contains("OutOfMemoryError")))) {
                hb.b.c().getClass();
                hb.b.b();
            }
            if (this.b != null) {
                Log.e("CameraFCHandler", "mDefaultHandler=" + this.b, new Object[0]);
                this.b.uncaughtException(thread, th2);
                this.b = null;
            }
        }
    }
}
