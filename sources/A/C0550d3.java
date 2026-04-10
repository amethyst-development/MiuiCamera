package A;

import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: A.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0550d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f281a;

    /* JADX INFO: renamed from: A.d3$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SimpleDateFormat f282a;
        public SimpleDateFormat b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f283c;
        public int d;
        public String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f284f;

        public static long b(String str) {
            String[] strArrSplit;
            if (str != null && str.length() >= 19) {
                try {
                    String[] strArrSplit2 = str.split(ab.f20373a);
                    if (strArrSplit2 == null || strArrSplit2.length <= 0 || (strArrSplit = strArrSplit2[0].split("_")) == null || strArrSplit.length < 3) {
                        return -1L;
                    }
                    return new SimpleDateFormat("yyyyMMddHHmmss", Locale.ENGLISH).parse(strArrSplit[1] + strArrSplit[2]).getTime() / 1000;
                } catch (ParseException e) {
                    Log.w("ImageFileNamer", "parseName e: " + e, new Object[0]);
                }
            }
            return -1L;
        }

        public final String a(long j10) {
            String str = this.f282a.format(new Date(j10));
            if (j10 / 1000 != this.f283c / 1000) {
                this.f283c = j10;
                this.d = 0;
                return str;
            }
            this.d++;
            StringBuilder sbI = A3.H2.i(str, "_");
            sbI.append(this.d);
            return sbI.toString();
        }

        public final void c() {
            String id2 = TimeZone.getDefault().getID();
            if (this.f284f.equals(id2)) {
                return;
            }
            Log.d("ImageFileNamer", P.f(new StringBuilder("timeZone changed from "), this.f284f, " to ", id2), new Object[0]);
            Locale locale = Locale.ENGLISH;
            this.f282a = new SimpleDateFormat(this.e, locale);
            this.b = new SimpleDateFormat("'IMG'_yyyyMMdd_HHmmssSSS", locale);
            this.f284f = id2;
        }
    }

    public static String a(long j10) {
        String strA;
        synchronized (f281a) {
            strA = f281a.a(j10);
        }
        return strA;
    }
}
