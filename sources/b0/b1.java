package b0;

import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b1 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<Integer> f11257a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11258c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f11259f = false;

        public final boolean a(int i10) {
            int iD = b1.d(i10);
            int i11 = i10 ^ iD;
            List<Integer> list = this.f11257a;
            if (list != null) {
                if (list.isEmpty()) {
                    throw new RuntimeException("specifiedRange  empty!!");
                }
                if (!this.f11257a.contains(Integer.valueOf(iD | i11))) {
                    return false;
                }
            }
            return iD >= this.f11258c && iD <= this.b && i11 >= this.e && i11 <= this.d;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("QualityLimit{range: ");
            sb2.append(this.f11257a);
            sb2.append(", size: (");
            sb2.append(this.f11258c);
            sb2.append(" - ");
            sb2.append(this.b);
            sb2.append("), fps: (");
            sb2.append(this.e);
            sb2.append(" - ");
            sb2.append(this.d);
            sb2.append("), seesaw mutex: ");
            return A.S.j(sb2, this.f11259f, "}");
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e("VideoQualityUtil", "Quality is empty!", new Object[0]);
            return "";
        }
        String[] strArrSplit = str.split(ab.b);
        return strArrSplit.length == 1 ? "" : strArrSplit[1];
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e("VideoQualityUtil", "Quality is empty!", new Object[0]);
            return "";
        }
        String[] strArrSplit = str.split(ab.b);
        return strArrSplit.length == 1 ? "" : strArrSplit[0];
    }

    public static String c(int i10) {
        int i11 = i10 << 8;
        return i11 != 1280 ? i11 != 2048 ? i11 != 768256 ? "1080P" : "8K" : "4K" : "720P";
    }

    public static int d(int i10) {
        return (i10 >> 8) << 8;
    }

    public static int e(String str) {
        String[] strArrSplit = str.split(ab.b);
        return strArrSplit.length == 1 ? g(Integer.valueOf(strArrSplit[0]).intValue(), 30) : g(Integer.valueOf(strArrSplit[0]).intValue(), Integer.valueOf(strArrSplit[1]).intValue());
    }

    public static int f(String str, String str2) {
        return g(Integer.valueOf(str).intValue(), TextUtils.isEmpty(str2) ? 30 : Integer.valueOf(str2).intValue());
    }

    public static int g(int i10, int i11) {
        return (i10 << 8) | i11;
    }
}
