package D5;

import A.C0644w3;
import H.m;
import V1.A;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import p9.C3148b;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    @JacocoForceIgnore
    public f() {
    }

    @JacocoForceIgnore
    public static void a(int i10, int i11, int[] iArr) {
        int i12 = iArr[0];
        int i13 = iArr[2] + i12;
        if (i13 > i10) {
            int i14 = i13 - i10;
            iArr[0] = i12 - i14;
            Log.d("WaterMarkUtil", C0644w3.i("getWatermarkRange range[0] diff - ", i14), new Object[0]);
        }
        int i15 = iArr[1];
        int i16 = iArr[3] + i15;
        if (i16 > i11) {
            int i17 = i16 - i11;
            iArr[1] = i15 - i17;
            Log.d("WaterMarkUtil", C0644w3.i("getWatermarkRange range[1] diff - ", i17), new Object[0]);
        }
    }

    public static int[] b(long j10, m mVar) {
        int[] iArr = new int[4];
        int[] iArrRemove = mVar.f3235n.remove(Long.valueOf(j10));
        if (iArrRemove == null) {
            iArrRemove = mVar.f3231j;
        }
        Log.d("WaterMarkUtil", A.g(new StringBuilder("getLocation -> "), iArrRemove), new Object[0]);
        if (iArrRemove != null) {
            iArr[0] = iArrRemove[0];
            iArr[1] = iArrRemove[1];
            iArr[2] = iArrRemove[2];
            iArr[3] = iArrRemove[3];
        }
        return iArr;
    }

    public static Drawable c(String str) {
        int i10 = Ae.a.f918a;
        return "Redmi".equalsIgnoreCase(str) ? ContextCompat.getDrawable(C3148b.f27472a, zb.b.ic_device_watermark_logo_redmi) : "POCO".equalsIgnoreCase(str) ? ContextCompat.getDrawable(C3148b.f27472a, zb.b.ic_device_watermark_logo_poco) : ContextCompat.getDrawable(C3148b.f27472a, zb.b.ic_device_watermark_logo_xiaomi);
    }

    public static float[] d(int i10, int i11, Rect rect) {
        int iHeight = rect.height();
        int iWidth = rect.width();
        return new float[]{Math.max(i10, i11) / Math.max(iHeight, iWidth), Math.min(i10, i11) / Math.min(iHeight, iWidth)};
    }

    public static int e(int i10, int i11) {
        return (int) (((double) (Math.min(i10, i11) - ((Math.max(i10, i11) * 9) / 21.5f))) * 0.5d);
    }
}
