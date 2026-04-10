package com.xiaomi.milab.filtersdk;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class CandySDK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f19184a;

    static {
        try {
            System.loadLibrary("MiFilterSDK");
        } catch (Exception e) {
            Log.e("CandySDK", e.toString());
        }
    }

    public CandySDK(int i10) {
        this.f19184a = 0L;
        this.f19184a = initJni(i10);
    }

    private static native boolean configPipeline(long j10, String str);

    private static native boolean copyHardwareBuffer(HardwareBuffer hardwareBuffer, HardwareBuffer hardwareBuffer2, int i10, int i11, int i12, int i13, int i14, int i15);

    private static native int[] findEffectIndices(long j10, String str, String str2);

    private static native long initJni(int i10);

    private static native void processBitmap(long j10, Bitmap bitmap, float[] fArr);

    private static native void processHardwareBuffer(long j10, HardwareBuffer hardwareBuffer, float[] fArr);

    private static native void processTexture(long j10, int i10, int i11, float[] fArr, float[] fArr2, int i12, int i13);

    private static native boolean release(long j10);

    private static native boolean setBlendingLutBitmap(long j10, Bitmap bitmap, Bitmap bitmap2, int i10);

    public static native void setLogLevel(int i10);

    private static native boolean setLutBitmap(long j10, Bitmap bitmap, int i10);

    private static native boolean setLutPath(long j10, String str, int i10);

    private static native boolean setWatermark(long j10, Object obj, int i10);

    private static native boolean updatePipeline(long j10, String str);

    public final void a(String str) {
        long j10 = this.f19184a;
        if (j10 == 0) {
            return;
        }
        configPipeline(j10, str);
    }

    public final int[] b(String str) {
        long j10 = this.f19184a;
        if (j10 == 0) {
            return null;
        }
        return findEffectIndices(j10, str, "CubeLutEffect");
    }

    public final void c(Object obj, float[] fArr) {
        long j10 = this.f19184a;
        if (j10 == 0) {
            return;
        }
        if (obj instanceof Bitmap) {
            processBitmap(j10, (Bitmap) obj, fArr);
        } else if (obj instanceof HardwareBuffer) {
            processHardwareBuffer(j10, (HardwareBuffer) obj, fArr);
        } else {
            Log.e("CandySDK", "Unsupported object type");
        }
    }

    public final void d(float[] fArr, int i10, int i11, int i12, int i13, float[] fArr2) {
        long j10 = this.f19184a;
        if (j10 == 0) {
            return;
        }
        processTexture(j10, i10, i11, fArr, fArr2, i12, i13);
    }

    public final void e() {
        long j10 = this.f19184a;
        if (j10 == 0) {
            return;
        }
        release(j10);
        this.f19184a = 0L;
    }

    public final void f(int i10, Bitmap bitmap) {
        long j10 = this.f19184a;
        if (j10 == 0) {
            return;
        }
        setLutBitmap(j10, bitmap, i10);
    }

    public final void g(Bitmap bitmap) {
        long j10 = this.f19184a;
        if (j10 == 0) {
            return;
        }
        setLutBitmap(j10, bitmap, -1);
    }

    public final void h(int i10, Bitmap bitmap) {
        long j10 = this.f19184a;
        if (j10 == 0) {
            return;
        }
        setWatermark(j10, bitmap, i10);
    }

    public final void i(String str) {
        long j10 = this.f19184a;
        if (j10 == 0) {
            return;
        }
        updatePipeline(j10, str);
    }
}
