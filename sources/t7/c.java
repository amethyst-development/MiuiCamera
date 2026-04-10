package t7;

import A.Q;
import androidx.exifinterface.media.ExifInterface;
import com.xiaomi.onetrack.api.am;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?>[] f28528a = {Boolean.TYPE, Byte.TYPE, Character.TYPE, Short.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Void.TYPE};
    public static final String[] b = {"Z", am.f19820a, "C", ExifInterface.LATITUDE_SOUTH, "I", "J", "F", "D", ExifInterface.GPS_MEASUREMENT_INTERRUPTED};

    static {
        new WeakHashMap();
    }

    public static String a(Class<?> cls) {
        int i10 = 0;
        while (true) {
            String[] strArr = b;
            Class<?>[] clsArr = f28528a;
            if (i10 >= 9) {
                String name = cls.getName();
                for (int i11 = 0; i11 < 9; i11++) {
                    if (clsArr[i11].getName().equals(name)) {
                        name = strArr[i11];
                    }
                }
                String strReplace = name.replace(".", "/");
                return strReplace.startsWith("[") ? strReplace : Q.e("L", strReplace, ";");
            }
            if (cls == clsArr[i10]) {
                return strArr[i10];
            }
            i10++;
        }
    }
}
