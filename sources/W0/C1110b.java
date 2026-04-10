package W0;

import A.N2;
import A.W;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.renderengine.log.LogRE;
import com.xiaomi.utils.OpenGl3dUtils;
import java.io.File;
import java.util.Arrays;
import java.util.stream.Stream;

/* JADX INFO: renamed from: W0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1110b extends z {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9472i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f9473j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f9474k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float[] f9475l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f9477n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f9478o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f9479p = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f9476m = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1110b(int i10, String str, float[] fArr, int i11) {
        this.f9472i = i10;
        this.f9473j = str;
        this.f9474k = i11;
        this.f9475l = fArr;
    }

    public final Bitmap c(Context context) {
        Bitmap bitmapB;
        Stream stream = Arrays.stream(OpenGl3dUtils.f20598a);
        String str = this.f9473j;
        if (stream.allMatch(new Se.c(str, 0))) {
            return Ge.g.b(context, "lut_debug_blank_lut");
        }
        if (this.f9476m && str.matches("\\d+")) {
            bitmapB = Ge.g.a(OpenGl3dUtils.b(context, String.valueOf(Integer.parseInt(str) & 4095)));
            if (bitmapB == null && (bitmapB = Ge.g.a(OpenGl3dUtils.b(context, String.valueOf(Integer.parseInt(str))))) == null) {
                bitmapB = Ge.g.b(context, "lut_debug_blank_lut");
            }
        } else {
            int i10 = Ge.i.f3142a;
            if (i10 == 1) {
                bitmapB = Ge.g.a(Environment.getExternalStorageDirectory().toString() + File.separator + "res/raw/" + str + FUMediaConstants.IMAGE_FORMAT_PNG);
                StringBuilder sb2 = new StringBuilder("LUT debug mode, find in sdcard/");
                sb2.append(str);
                sb2.append(", bitmap=");
                sb2.append(bitmapB);
                LogRE.d("OpenGl3dUtils", sb2.toString());
            } else if (i10 == 2) {
                bitmapB = Ge.g.b(context, "lut_debug_blank_lut");
                LogRE.d("OpenGl3dUtils", "LUT debug mode,blank lut.");
            } else {
                bitmapB = null;
            }
        }
        if (bitmapB != null) {
            return bitmapB;
        }
        Log.d("OpenGl3dUtils", N2.g("load3dLutTexture(39): mCurrentLutName = ", str), new Object[0]);
        return Ge.g.b(context, str);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ColorLookupFilter(");
        int i10 = this.f9472i;
        androidx.concurrent.futures.a.h(sb2, i10, "x", i10, ", ");
        return W.h(sb2, this.f9473j, ")");
    }

    public C1110b(String str, int i10, int i11, float[] fArr, int i12) {
        this.f9472i = i10;
        this.f9473j = str;
        this.f9474k = i11;
        this.f9475l = fArr;
    }
}
