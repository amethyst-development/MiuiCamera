package rd;

import A.W;
import com.android.camera.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: rd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3241a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f27957a = {"ok", "aixin", "beishang", "love", "qidai", "shengqi", "13", "14", "15", "16", "17", "18"};
    public static final int[] b = {37, 31, 20, 17, 9, 11, 26, 42, 73, 25, 59, 43};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f27958c = {R.string.fvd, R.string.fva, R.string.fvf, R.string.fvc, R.string.fv8, R.string.fv5, R.string.fv9, R.string.fvb, R.string.fv_, R.string.fve, R.string.fv7, R.string.fv6};
    public static final HashMap d = new HashMap();

    public static String a(int i10) {
        HashMap map = d;
        if (map.containsKey(Integer.valueOf(i10))) {
            return (String) map.get(Integer.valueOf(i10));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ENGLISH);
        StringBuilder sb2 = new StringBuilder("GIF_");
        sb2.append(simpleDateFormat.format(new Date()));
        sb2.append("_");
        String strH = W.h(sb2, f27957a[i10], ".gif");
        map.put(Integer.valueOf(i10), strH);
        return strH;
    }
}
