package Fg;

import We.k;
import We.l;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes6.dex */
public final class h {
    private static volatile Choreographer choreographer;

    static {
        Object objA;
        try {
            objA = new f(a(Looper.getMainLooper()));
        } catch (Throwable th2) {
            objA = l.a(th2);
        }
        if (objA instanceof k.a) {
            objA = null;
        }
    }

    @VisibleForTesting
    public static final Handler a(Looper looper) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        kotlin.jvm.internal.l.d(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) objInvoke;
    }
}
