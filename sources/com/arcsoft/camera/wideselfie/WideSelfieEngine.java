package com.arcsoft.camera.wideselfie;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class WideSelfieEngine {
    public static final int HORIZ_FLIP = 12289;
    public static final int MPAF_16BITS = 83886080;
    public static final int MPAF_32BITS = 117440512;
    public static final int MPAF_BGR = 4096;
    public static final int MPAF_OTHERS_NV21 = 1879048194;
    public static final int MPAF_RGB16_R5G6B5 = MPAF_MAKE_B(5) | ((MPAF_MAKE_R(5) | 352321536) | MPAF_MAKE_G(6));
    public static final int MPAF_RGB32_A8R8G8B8;
    public static final int MPAF_RGB32_B8G8R8A8;
    public static final int MPAF_RGBA_BASE = 805306368;
    public static final int MPAF_RGB_BASE = 268435456;
    public static final int VERT_FLIP = 12290;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f17479a = "com.arcsoft.camera.wideselfie.WideSelfieEngine";
    private static WideSelfieEngine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AwsInitParameter f17480c = null;
    private WideSelfieCallback d = null;
    private boolean e = false;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17481a;
        int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f17482c;
        int d;
        String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f17483f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f17484g;

        private a() {
        }
    }

    static {
        int iMPAF_MAKE_B = MPAF_MAKE_B(8) | MPAF_MAKE_R(8) | 922746880 | MPAF_MAKE_G(8);
        MPAF_RGB32_A8R8G8B8 = iMPAF_MAKE_B;
        MPAF_RGB32_B8G8R8A8 = iMPAF_MAKE_B | 4096;
        System.loadLibrary("camera_wideselfie_mpbase");
        System.loadLibrary("arcsoft_wideselfie");
        System.loadLibrary("jni_wideselfie");
    }

    private native byte[] ConvertCS(byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15);

    private native Bitmap ConvertCS2Bitmap(byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z4);

    private native byte[] ConvertCSEx(ByteBuffer[] byteBufferArr, int i10, int i11, int i12, int i13, int i14, int i15);

    private native byte[] ConvertCSExx(long j10, int i10, int i11, int i12);

    public static final int MPAF_MAKE_B(int i10) {
        return i10 - 1;
    }

    public static final int MPAF_MAKE_G(int i10) {
        return (i10 - 1) << 4;
    }

    public static final int MPAF_MAKE_R(int i10) {
        return (i10 - 1) << 8;
    }

    private native void SetLogLevel(int i10);

    private a a() {
        return native_version();
    }

    private int b() {
        return native_capture();
    }

    private WideSelfieCallback c() {
        return this.d;
    }

    public static synchronized WideSelfieEngine getSingleInstance() {
        try {
            if (b == null) {
                synchronized (WideSelfieEngine.class) {
                    try {
                        if (b == null) {
                            b = new WideSelfieEngine();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return b;
    }

    private native int native_capture();

    private native int native_init(int i10, int i11, float f10, float f11, float f12, float f13, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, float f14, int i22, int i23, boolean z4);

    private native int native_init_default(int i10, int i11);

    private native int native_process(int i10, byte[] bArr);

    private native int native_process(int i10, byte[] bArr, boolean z4, int i11);

    private native int native_push_sensor_data_in(float[] fArr, long j10, int i10);

    private native void native_register_callback(WideSelfieCallback wideSelfieCallback);

    private native int native_uninit();

    private native a native_version();

    public synchronized byte[] convertCS(byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        return ConvertCS(bArr, i10, i11, i12, i13, i14, i15);
    }

    public synchronized Bitmap convertCS2Bitmap(byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z4) {
        return ConvertCS2Bitmap(bArr, i10, i11, i12, i13, i14, i15, i16, i17, z4);
    }

    public synchronized byte[] convertCSEx(ByteBuffer[] byteBufferArr, int i10, int i11, int i12, int i13, int i14, int i15, boolean z4) {
        return ConvertCSEx(byteBufferArr, i10, i11, i12, i13, i14, i15);
    }

    public synchronized byte[] convertCSExx(long j10, int i10, int i11, int i12) {
        return ConvertCSExx(j10, i10, i11, i12);
    }

    public synchronized int init(AwsInitParameter awsInitParameter) {
        try {
            try {
                if (this.e) {
                    return 0;
                }
                if (awsInitParameter == null) {
                    return 2;
                }
                this.f17480c = awsInitParameter;
                int bufferSize = awsInitParameter.getBufferSize();
                AwsInitParameter awsInitParameter2 = this.f17480c;
                int i10 = awsInitParameter2.mode;
                float f10 = awsInitParameter2.cameraViewAngleForWidth;
                float f11 = awsInitParameter2.cameraViewAngleForHeight;
                float f12 = awsInitParameter2.resultAngleForWidth;
                float f13 = awsInitParameter2.resultAngleForHeight;
                int srcFormat = awsInitParameter2.getSrcFormat();
                int fullImageWidth = this.f17480c.getFullImageWidth();
                int fullImageHeight = this.f17480c.getFullImageHeight();
                int thumbForamt = this.f17480c.getThumbForamt();
                int thumbnailWidth = this.f17480c.getThumbnailWidth();
                int thumbnailHeight = this.f17480c.getThumbnailHeight();
                AwsInitParameter awsInitParameter3 = this.f17480c;
                try {
                    int iNative_init = native_init(bufferSize, i10, f10, f11, f12, f13, srcFormat, fullImageWidth, fullImageHeight, thumbForamt, thumbnailWidth, thumbnailHeight, awsInitParameter3.maxResultWidth, awsInitParameter3.progressBarThumbHeight, awsInitParameter3.guideStopBarThumbHeight, awsInitParameter3.guideStableBarThumbHeight, awsInitParameter3.progressBarThumbHeightCropRatio, awsInitParameter3.changeDirectionThumbThreshold, awsInitParameter3.getDeviceOrientation(), this.f17480c.convertNV21);
                    this.e = iNative_init == 0;
                    return iNative_init;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public synchronized int process(int i10, byte[] bArr, boolean z4, int i11) {
        return bArr != null ? native_process(i10, bArr, z4, i11) : 2;
    }

    public synchronized void setOnCallback(WideSelfieCallback wideSelfieCallback) {
        this.d = wideSelfieCallback;
        if (wideSelfieCallback != null) {
            native_register_callback(wideSelfieCallback);
        }
    }

    public void setSensorData(float[] fArr, long j10, int i10) {
        if (this.e) {
            native_push_sensor_data_in(fArr, j10, i10);
        }
    }

    public synchronized int uninit() {
        if (!this.e) {
            return 0;
        }
        int iNative_uninit = native_uninit();
        this.e = iNative_uninit != 0;
        return iNative_uninit;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public synchronized int process(int i10, byte[] bArr) {
        return bArr != null ? native_process(i10, bArr) : 2;
    }
}
