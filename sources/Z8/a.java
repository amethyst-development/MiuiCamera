package Z8;

import android.os.Build;
import h9.C2693b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f10495a = 0;

    static {
        System.loadLibrary("aivs_jni");
        int i10 = Build.VERSION.SDK_INT;
        if (C2693b.d == Integer.MAX_VALUE) {
            C2693b.d = i10;
        }
        if (C2693b.d >= 21) {
            C2693b.b.setRemoveOnCancelPolicy(true);
        }
    }
}
