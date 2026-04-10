package q7;

import E2.x;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f27639a;
    public static final Method b;

    static {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            f27639a = cls;
            b = cls.getDeclaredMethod("get", String.class, String.class);
        } catch (Exception e) {
            x.g("MarketSdkUtils", e.getMessage(), e);
        }
    }

    @NonNull
    public static String a(String str, String str2) {
        try {
            String str3 = (String) b.invoke(f27639a, str, str2);
            return !TextUtils.isEmpty(str3) ? str3 : str2;
        } catch (Exception e) {
            x.g("MarketSdkUtils", e.getMessage(), e);
            return str2;
        }
    }
}
