package ma;

import A.C0542c0;
import A.R2;
import V1.A;
import Wb.f;
import Xb.t;
import android.location.Location;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.gl.texture.Jpeg;
import java.io.File;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: renamed from: ma.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2972a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f24138a = f.c("dump.cv.watermark", false);

    @JacocoForceIgnore
    public static void a(String str, String str2, byte[] bArr, int i10, int i11) {
        if (f24138a) {
            if (bArr == null) {
                Log.w("ExternalWatermarkUtil", "dumpYuv: data is null!", new Object[0]);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                str = System.currentTimeMillis() + "";
            } else if (str.contains(".")) {
                str = str.substring(0, str.indexOf("."));
            }
            File file = new File(Global.getApplication().getExternalFilesDir(null), str + "_" + str2 + "_" + i10 + "x" + i11 + ".i420");
            try {
                t.p(file, bArr);
                Log.d("ExternalWatermarkUtil", "successfully write Yuv into file: " + file.getAbsolutePath(), new Object[0]);
            } catch (IOException unused) {
                Log.d("ExternalWatermarkUtil", Mf.f.e(file, new StringBuilder("failed to write Yuv into file: ")), new Object[0]);
            }
            if (i10 <= 0 || i11 <= 0) {
                Log.w("ExternalWatermarkUtil", "width or height is small than 0!", new Object[0]);
                return;
            }
            File file2 = new File(Global.getApplication().getExternalFilesDir(null), str + "_" + str2 + FUMediaConstants.IMAGE_FORMAT_JPG);
            StringBuilder sb2 = new StringBuilder("dumpYuv: ");
            sb2.append(file);
            sb2.append(", ");
            sb2.append(file2);
            Log.v("ExternalWatermarkUtil", sb2.toString());
            if (i10 <= 0 || i11 <= 0) {
                throw new IllegalArgumentException("width and height must large than 0");
            }
            R2 r22 = R2.NORMAL;
            byte[] bArrI420CompressToJpeg = Jpeg.i420CompressToJpeg(bArr, i10, i11, 87);
            if (bArrI420CompressToJpeg == null || bArrI420CompressToJpeg.length == 0) {
                Log.w("ExternalWatermarkUtil", "jpeg is null or empty: " + bArrI420CompressToJpeg, new Object[0]);
            } else {
                try {
                    t.p(file2, bArrI420CompressToJpeg);
                    Log.d("ExternalWatermarkUtil", "successfully write Jpeg into file: " + file2.getAbsolutePath(), new Object[0]);
                } catch (IOException unused2) {
                    Log.d("ExternalWatermarkUtil", Mf.f.e(file2, new StringBuilder("failed to write Jpeg into file: ")), new Object[0]);
                }
            }
        }
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r8v5 */
    public static String b(long j10) {
        double d = (j10 * 1.0f) / 1000000000;
        Log.d("ExternalWatermarkUtil", "formatExposureTime: time=" + d, new Object[0]);
        if (d < 0.29d) {
            Locale locale = Locale.US;
            return A.c(Math.round(1.0d / d), "1/");
        }
        if (d < 0.9d) {
            return String.format(Locale.US, "%.1f", Double.valueOf(d + 0.01d));
        }
        double d10 = d - ((double) ((int) d));
        if (d10 >= 0.1d && d10 < 0.9d) {
            return String.format(Locale.US, "%.1f", Double.valueOf(d));
        }
        Locale locale2 = Locale.US;
        long jRound = Math.round(d);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(jRound);
        return sb2.toString();
    }

    public static String c(double d) {
        StringBuilder sb2 = new StringBuilder();
        double dAbs = Math.abs(d);
        long j10 = (long) dAbs;
        sb2.append((int) j10);
        sb2.append("°");
        sb2.append((int) ((long) ((dAbs - j10) * 60.0d)));
        sb2.append("'");
        return C0542c0.k(sb2, "\"", (int) ((r9 - r5) * 60.0d));
    }

    public static String d(Location location) {
        if (location == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        sb2.append(c(latitude));
        sb2.append(latitude > 0.0d ? "N" : ExifInterface.LATITUDE_SOUTH);
        sb2.append("  ");
        sb2.append(c(longitude));
        sb2.append(longitude > 0.0d ? ExifInterface.LONGITUDE_EAST : ExifInterface.LONGITUDE_WEST);
        return sb2.toString();
    }
}
