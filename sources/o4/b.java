package o4;

import A.P;
import A.Q;
import A.W;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import f8.C2347b;
import g8.c;
import kotlin.jvm.internal.l;
import l4.C2877d;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f27112a = Log.isLoggable("ExifDumpDebug", 3);
    public static final String[] b = {ExifInterface.TAG_GPS_LATITUDE_REF, ExifInterface.TAG_GPS_LATITUDE, ExifInterface.TAG_GPS_LONGITUDE_REF, ExifInterface.TAG_GPS_LONGITUDE, ExifInterface.TAG_MODEL, ExifInterface.TAG_DATETIME, ExifInterface.TAG_EXPOSURE_TIME, ExifInterface.TAG_F_NUMBER, ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY, "themeCustomize", ExifInterface.TAG_EXPOSURE_BIAS_VALUE, "XiaomiProduct", ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM};

    public static void d(String str, String str2, String str3) {
        if (str2 == null || str2.length() == 0) {
            com.android.camera.log.Log.w("ExifDumpDebug", Q.e("PhotoEditDepend check Error: ", str, " is Null or Empty"), new Object[0]);
        } else {
            if (l.a(str3, str2)) {
                return;
            }
            com.android.camera.log.Log.w("ExifDumpDebug", W.h(P.g("PhotoEditDepend check Error: ", str, " value error, SureValue='", str3, "' ExifValue='"), str2, "'"), new Object[0]);
        }
    }

    @Override // g8.c
    public final boolean a() {
        return f27112a;
    }

    @Override // g8.c
    public final void b(C2347b exifInterface) {
        l.f(exifInterface, "exifInterface");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    @Override // g8.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C2347b exifInterface) throws Throwable {
        l.f(exifInterface, "exifInterface");
        String strE = exifInterface.e(ExifInterface.TAG_IMAGE_WIDTH);
        if (strE == null || Integer.parseInt(strE) >= 2000) {
            com.android.camera.log.Log.d("ExifDumpDebug", "doCheck start", new Object[0]);
            for (String str : b) {
                String strE2 = exifInterface.e(str);
                int iHashCode = str.hashCode();
                if (iHashCode != -2001999980) {
                    if (iHashCode != -458577798) {
                        if (iHashCode == 74517257 && str.equals(ExifInterface.TAG_MODEL)) {
                            Long l8 = C2877d.b;
                            String str2 = C3594c.f29862h;
                            if (TextUtils.isEmpty(str2)) {
                                str2 = Build.MODEL;
                            }
                            l.e(str2, "getModelContent(...)");
                            d(str, strE2, str2);
                        } else if (strE2 == null || strE2.length() == 0) {
                            com.android.camera.log.Log.w("ExifDumpDebug", Q.e("PhotoEditDepend check Error: ", str, " is Null or Empty"), new Object[0]);
                        }
                    } else if (str.equals("themeCustomize")) {
                        Long l10 = C2877d.b;
                        boolean z4 = C3593b.f29847h;
                        d(str, strE2, C3593b.C0436b.f29857a.v1() ? "Madrid" : "");
                    }
                } else if (str.equals("XiaomiProduct")) {
                    String MARKET_NAME = C3594c.f29862h;
                    l.e(MARKET_NAME, "MARKET_NAME");
                    d(str, strE2, MARKET_NAME);
                }
            }
        }
    }
}
