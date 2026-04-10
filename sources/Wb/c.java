package Wb;

import A.N2;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f9860a = f.b("persist.vendor.camera.sensorffrlist", "");
    public static final String b = f.b("persist.vendor.camera.errorFrameworkId", "");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ArrayList<Integer> f9861c;
    public static ArrayList<Integer> d;

    public static ArrayList<Integer> a() {
        if (f9861c == null) {
            f9861c = new ArrayList<>();
            StringBuilder sb2 = new StringBuilder("[IMMUNESYS] ErrorFrameworkIds = ");
            String str = b;
            sb2.append(str);
            Log.e("CameraImmunity", sb2.toString(), new Object[0]);
            if (TextUtils.isEmpty(str)) {
                return f9861c;
            }
            for (String str2 : str.split(ab.b)) {
                try {
                    f9861c.add(Integer.valueOf(Integer.parseInt(str2)));
                } catch (NumberFormatException unused) {
                    Log.e("CameraImmunity", N2.g("[IMMUNESYS] ErrorFrameworkIds parseInt fail, errorId = ", str2), new Object[0]);
                }
            }
        }
        return f9861c;
    }

    public static ArrayList<Integer> b() {
        if (d == null) {
            d = new ArrayList<>();
            StringBuilder sb2 = new StringBuilder("[IMMUNESYS] ErrorRoleIds = ");
            String str = f9860a;
            sb2.append(str);
            Log.e("CameraImmunity", sb2.toString(), new Object[0]);
            if (TextUtils.isEmpty(str)) {
                return d;
            }
            for (String str2 : str.split(ab.b)) {
                try {
                    d.add(Integer.valueOf(Integer.parseInt(str2)));
                } catch (NumberFormatException unused) {
                    Log.e("CameraImmunity", N2.g("[IMMUNESYS] ErrorRoleIds parseInt fail, errorId = ", str2), new Object[0]);
                }
            }
        }
        return d;
    }

    public static boolean c() {
        Iterator<Integer> it = b().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue != 1 && iIntValue != 40 && iIntValue != 41) {
                return true;
            }
        }
        return false;
    }
}
