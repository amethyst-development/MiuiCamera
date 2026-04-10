package Ti;

import android.content.Context;
import android.os.Build;
import android.os.VibrationAttributes;
import android.util.Log;
import androidx.annotation.RequiresPermission;
import ih.C2779a;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import miui.util.HapticFeedbackUtil;
import miuix.view.HapticCompat;
import miuix.view.PlatformConstants;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f8721c;
    public static final boolean d;
    public static final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f8722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ExecutorService f8723g = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HapticFeedbackUtil f8724a;

    static {
        if (PlatformConstants.VERSION >= 1) {
            try {
                b = HapticFeedbackUtil.isSupportLinearMotorVibrate();
            } catch (Throwable th2) {
                Log.w("HapticFeedbackCompat", "MIUI Haptic Implementation is not available", th2);
                b = false;
            }
            if (b) {
                try {
                    HapticFeedbackUtil.class.getMethod("performHapticFeedback", Integer.TYPE, Double.TYPE, String.class);
                    f8721c = true;
                } catch (Throwable th3) {
                    Log.w("HapticFeedbackCompat", "Not support haptic with reason", th3);
                    f8721c = false;
                }
                try {
                    HapticFeedbackUtil.class.getMethod("isSupportExtHapticFeedback", Integer.TYPE);
                } catch (Throwable unused) {
                }
                try {
                    HapticFeedbackUtil.class.getMethod("performExtHapticFeedback", Integer.TYPE, Boolean.TYPE);
                } catch (Throwable unused2) {
                }
                try {
                    HapticFeedbackUtil.class.getMethod("stop", null);
                } catch (Throwable unused3) {
                }
                try {
                    HapticFeedbackUtil.class.getMethod("performExtHapticFeedback", Integer.TYPE, Double.TYPE, String.class);
                } catch (Throwable th4) {
                    Log.w("HapticFeedbackCompat", "Not support ext haptic with reason", th4);
                }
            }
        }
        if (PlatformConstants.romHapticVersion < 1.2d || Build.VERSION.SDK_INT < 30) {
            return;
        }
        try {
            HapticFeedbackUtil.class.getMethod("performExtHapticFeedback", VibrationAttributes.class, Integer.TYPE);
        } catch (Exception unused4) {
        }
        try {
            HapticFeedbackUtil.class.getMethod("performExtHapticFeedback", VibrationAttributes.class, Integer.TYPE, Boolean.TYPE);
            d = true;
        } catch (Exception unused5) {
        }
        try {
            Class cls = Integer.TYPE;
            HapticFeedbackUtil.class.getMethod("performHapticFeedback", VibrationAttributes.class, cls, Boolean.TYPE, cls);
            e = true;
        } catch (Exception unused6) {
        }
        try {
            HapticFeedbackUtil.class.getMethod("performHapticFeedback", VibrationAttributes.class, Integer.TYPE, Double.TYPE, String.class);
            f8722f = true;
        } catch (Exception unused7) {
        }
    }

    @Deprecated
    public a(Context context) {
        if (PlatformConstants.VERSION < 1) {
            Log.w("HapticFeedbackCompat", "MiuiHapticFeedbackConstants not found or not compatible for LinearVibrator.");
        } else if (b) {
            this.f8724a = new HapticFeedbackUtil(context, true);
        } else {
            Log.w("HapticFeedbackCompat", "linear motor is not supported in this platform.");
        }
    }

    @RequiresPermission("android.permission.VIBRATE")
    public final void a(int i10) {
        if (this.f8724a != null) {
            C2779a.a("performExtHapticFeedback: " + i10);
            this.f8724a.performExtHapticFeedback(i10);
        }
    }

    @RequiresPermission("android.permission.VIBRATE")
    public final boolean b(double d10, int i10) {
        int iC;
        if (this.f8724a == null || !f8721c || (iC = HapticCompat.c(i10)) == -1) {
            return false;
        }
        try {
            C2779a.a("performHapticFeedback: attributes: null, effectId: " + i10 + ", suitIntensity: " + d10 + ", reason: USAGE_PHYSICAL_EMULATION");
            return (PlatformConstants.romHapticVersion < 1.2d || !f8722f) ? this.f8724a.performHapticFeedback(iC, d10, "USAGE_PHYSICAL_EMULATION") : this.f8724a.performHapticFeedback((VibrationAttributes) null, iC, d10, "USAGE_PHYSICAL_EMULATION");
        } catch (Exception e2) {
            Log.e("HapticFeedbackCompat", "Failed to perform haptic!", e2);
            return false;
        }
    }

    @RequiresPermission("android.permission.VIBRATE")
    public final boolean c(int i10) {
        int iC;
        if (this.f8724a != null && (iC = HapticCompat.c(i10)) != -1) {
            try {
                C2779a.a("performHapticFeedback: attributes: null, effectId: " + i10 + ", always: false");
                return (PlatformConstants.romHapticVersion < 1.2d || !d) ? this.f8724a.performHapticFeedback(iC, false) : this.f8724a.performHapticFeedback((VibrationAttributes) null, iC, false);
            } catch (Exception e2) {
                Log.e("HapticFeedbackCompat", "Failed to perform haptic!", e2);
            }
        }
        return false;
    }

    @RequiresPermission("android.permission.VIBRATE")
    public final boolean d(int i10, int i11) {
        int iC;
        if (this.f8724a != null && (iC = HapticCompat.c(i10)) != -1) {
            try {
                C2779a.a("performHapticFeedback: attributes: null, effectId: " + i10 + ", effectStrength: " + i11 + ", always: false");
                return (PlatformConstants.romHapticVersion < 1.2d || !e) ? this.f8724a.performHapticFeedback(iC, false, i11) : this.f8724a.performHapticFeedback((VibrationAttributes) null, i10, false, i11);
            } catch (Exception e2) {
                Log.e("HapticFeedbackCompat", "Failed to perform haptic!", e2);
            }
        }
        return false;
    }
}
