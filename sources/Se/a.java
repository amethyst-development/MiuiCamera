package Se;

import A.M;
import A.S;
import android.graphics.Bitmap;
import com.android.camera.log.Log;
import com.xiaomi.renderengine.log.LogRE;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double[] f8415a;
    public int b;

    public static double a(double d, double d10, double d11) {
        return M.b(1.0d, d11, d, d10 * d11);
    }

    public final double[] b(double d, double d10, double d11) {
        int i10 = this.b;
        long jRound = Math.round(((((((double) i10) * d11) + d10) * ((double) i10)) + d) * 3.0d);
        return Arrays.copyOfRange(this.f8415a, (int) jRound, (int) (jRound + 3));
    }

    public final boolean c(String str) {
        String[] strArrSplit = str.replace("\r", "").split("\\r?\\n");
        int i10 = 0;
        String strGroup = "";
        while (true) {
            Matcher matcher = Pattern.compile("^([\\d\\.Ee-]+) ([\\d\\.Ee-]+) ([\\d\\.Ee-]+)$").matcher(strArrSplit[i10]);
            if ((matcher.find() ? matcher.group(0) : "") != "") {
                try {
                    break;
                } catch (Exception e) {
                    LogRE.d("CubeToBitmap", e.toString());
                    return false;
                }
            }
            if (strGroup == "") {
                Matcher matcher2 = Pattern.compile("^LUT_3D_SIZE (\\d+)$").matcher(strArrSplit[i10]);
                strGroup = matcher2.find() ? matcher2.group(0) : "";
            }
            i10++;
        }
        int iIntValue = Integer.valueOf(strGroup.split(" ")[1]).intValue();
        double[] dArr = new double[iIntValue * 3 * iIntValue * iIntValue];
        for (int i11 = 0; i11 < iIntValue * iIntValue * iIntValue; i11++) {
            String[] strArrSplit2 = strArrSplit[i10].split(" ");
            int i12 = i11 * 3;
            dArr[i12] = Double.valueOf(strArrSplit2[0]).doubleValue();
            dArr[i12 + 1] = Double.valueOf(strArrSplit2[1]).doubleValue();
            dArr[i12 + 2] = Double.valueOf(strArrSplit2[2]).doubleValue();
            i10++;
        }
        if (strArrSplit.length > i10) {
            return false;
        }
        this.b = iIntValue;
        this.f8415a = dArr;
        return true;
    }

    public final boolean d(String str) throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream;
        int[] iArr = new int[262144];
        int i10 = 0;
        while (true) {
            int i11 = 64;
            if (i10 >= 64) {
                break;
            }
            int i12 = 0;
            while (i12 < i11) {
                int i13 = 0;
                while (i13 < i11) {
                    int i14 = ((i13 % 8) * i11) + i10;
                    int iE = androidx.constraintlayout.core.a.e(i13, 8, i11, i12);
                    double d = ((double) i10) / 63.0d;
                    double d10 = ((double) i12) / 63.0d;
                    int i15 = i10;
                    double d11 = ((double) i13) / 63.0d;
                    double dFloor = Math.floor(((double) (this.b - 2)) * d);
                    double dFloor2 = Math.floor(((double) (this.b - 2)) * d10);
                    double dFloor3 = Math.floor(((double) (this.b - 2)) * d11);
                    double d12 = this.b - 2;
                    double d13 = (d * d12) % 1.0d;
                    double d14 = (d10 * d12) % 1.0d;
                    double d15 = (d11 * d12) % 1.0d;
                    double[] dArrB = b(dFloor, dFloor2, dFloor3);
                    double d16 = dFloor3 + 1.0d;
                    double[] dArrB2 = b(dFloor, dFloor2, d16);
                    double d17 = dFloor2 + 1.0d;
                    double[] dArrB3 = b(dFloor, d17, dFloor3);
                    double[] dArrB4 = b(dFloor, d17, d16);
                    double d18 = dFloor + 1.0d;
                    double[] dArrB5 = b(d18, dFloor2, dFloor3);
                    double[] dArrB6 = b(d18, dFloor2, d16);
                    double[] dArrB7 = b(d18, d17, dFloor3);
                    double[] dArrB8 = b(d18, d17, d16);
                    double[] dArr = new double[3];
                    for (int i16 = 0; i16 < 3; i16++) {
                        dArr[i16] = a(a(a(dArrB[i16], dArrB2[i16], d15), a(dArrB3[i16], dArrB4[i16], d15), d14), a(a(dArrB5[i16], dArrB6[i16], d15), a(dArrB7[i16], dArrB8[i16], d15), d14), d13);
                    }
                    int i17 = (iE * 512) + i14;
                    iArr[i17] = (int) ((Math.min(Math.max(0L, Math.round(dArr[2] * 255.0d)), 255L) & 255) | ((Math.min(Math.max(0L, Math.round(dArr[0] * 255.0d)), 255L) << 16) & 16711680) | (-16777216) | ((Math.min(Math.max(0L, Math.round(dArr[1] * 255.0d)), 255L) << 8) & 65280));
                    i13++;
                    i10 = i15;
                    i11 = 64;
                }
                i12++;
                i11 = 64;
            }
            i10++;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, 512, 512, Bitmap.Config.ARGB_8888);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(new File(androidx.concurrent.futures.a.g(str, "_lut.png")));
            } catch (FileNotFoundException e) {
                e = e;
            }
        } catch (Throwable th3) {
            th2 = th3;
        }
        try {
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            try {
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception e2) {
                Log.e("CubeToBitmap", S.h(e2, new StringBuilder("saveBitmap: ")), new Object[0]);
            }
            return true;
        } catch (FileNotFoundException e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            Log.e("CubeToBitmap", "saveBitmap: " + e.getMessage(), new Object[0]);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (Exception e7) {
                    Log.e("CubeToBitmap", S.h(e7, new StringBuilder("saveBitmap: ")), new Object[0]);
                }
            }
            return false;
        } catch (Throwable th4) {
            th2 = th4;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 == null) {
                throw th2;
            }
            try {
                fileOutputStream2.flush();
                fileOutputStream2.close();
                throw th2;
            } catch (Exception e10) {
                Log.e("CubeToBitmap", S.h(e10, new StringBuilder("saveBitmap: ")), new Object[0]);
                throw th2;
            }
        }
    }
}
