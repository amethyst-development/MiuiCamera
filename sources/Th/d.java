package Th;

import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f8720a;

    static {
        int iIntValue;
        Method method = b.b;
        if (method != null) {
            try {
                iIntValue = ((Integer) method.invoke(null, "ro.debuggable", 0)).intValue();
            } catch (Exception e) {
                Log.e("Log:LiteSystemProperties", "key: ro.debuggable detail:" + e);
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        f8720a = iIntValue == 1;
    }
}
