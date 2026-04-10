package L3;

import com.android.camera.log.LogK;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, Long> f4727a = new HashMap<>(8);
    public static final Long b = 60000L;

    public static String a(String... strArr) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            sb2.append(str);
            sb2.append(" ");
        }
        String strTrim = sb2.toString().trim();
        LogK.e("MqsHelper", "Error occur the reason is that " + strTrim);
        return strTrim;
    }
}
