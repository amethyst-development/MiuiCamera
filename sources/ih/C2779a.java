package ih;

import android.util.Log;
import miuix.core.util.SystemProperties;

/* JADX INFO: renamed from: ih.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2779a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f22797a = SystemProperties.getBoolean("log.miuix.haptic.enabled", false);

    public static void a(String str) {
        if (f22797a) {
            Log.d("MiuixHaptic", str, new Throwable());
        }
    }
}
