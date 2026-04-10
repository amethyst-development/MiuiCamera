package miuix.autodensity;

import A.M2;
import A3.H2;
import android.os.Build;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f25619a;

    static {
        String str = Build.TAGS;
        boolean z4 = true;
        boolean z7 = str != null && str.contains("test-keys");
        if (z7) {
            z4 = z7;
        } else {
            String[] strArr = {"/system/bin/su", "/system/xbin/su"};
            for (int i10 = 0; i10 < 2; i10++) {
                if (H2.l(strArr[i10])) {
                    break;
                }
            }
            z4 = z7;
        }
        if (z4 && M2.h()) {
            M2.j("Current device is rooted");
        }
        f25619a = z4;
    }
}
