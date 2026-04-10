package ki;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f23392a = Log.isLoggable("OverScroll", 3);
    public static final boolean b = Log.isLoggable("OverScroll", 2);

    public static void a(String str) {
        if (f23392a) {
            Log.d("OverScroll", str);
        }
    }

    public static void b(String str, Object... objArr) {
        if (f23392a) {
            Log.d("OverScroll", String.format(Locale.US, str, objArr));
        }
    }
}
