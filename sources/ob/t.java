package ob;

import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f27213a;

    static {
        String str = Build.TYPE;
        boolean z4 = true;
        if (!str.equals("eng") && !str.equals("userdebug") && Wb.f.e("ro.debuggable", 0) != 1) {
            z4 = false;
        }
        f27213a = z4;
    }

    public static String a(Object obj) {
        if (obj == null) {
            return null;
        }
        String string = obj.toString();
        return f27213a ? string : "********************************".substring(0, Math.min(string.length(), 32));
    }
}
