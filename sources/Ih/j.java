package Ih;

import android.os.Trace;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
import miuix.core.util.SystemProperties;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f3825a;
    public static final AtomicInteger b = new AtomicInteger(0);

    static {
        boolean z4 = false;
        try {
            boolean z7 = SystemProperties.getBoolean("persist.miuix.animation.trace.enable", false);
            boolean z10 = SystemProperties.getBoolean("log.tag.miuix.animation.trace.enable", false);
            if (z7 || z10) {
                z4 = true;
            }
        } catch (Exception e) {
            Log.i("MiuixTraceUtils", "can not access property log.tag.miuix.animation.trace.enable | persist.sys.miuix.animation.trace.enable, debug mode disabled", e);
        }
        f3825a = z4;
    }

    public static void a(int i10) {
        if (f3825a) {
            Trace.beginAsyncSection("MIUIX_Widget_Animation", i10);
        }
    }

    public static void b(int i10) {
        if (f3825a) {
            Trace.endAsyncSection("MIUIX_Widget_Animation", i10);
        }
    }
}
