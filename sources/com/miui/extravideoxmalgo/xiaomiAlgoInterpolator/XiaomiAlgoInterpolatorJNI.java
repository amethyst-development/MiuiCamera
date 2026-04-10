package com.miui.extravideoxmalgo.xiaomiAlgoInterpolator;

import com.android.camera.log.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class XiaomiAlgoInterpolatorJNI {
    private static final String TAG = "XiaomiAlgoInterpolatorJNI";
    private long mNativeContext;

    static {
        try {
            System.loadLibrary("mialgo_utils");
            System.loadLibrary("xmi_slow_motion_mein");
            System.loadLibrary("camera_video_mein_algo_jni");
        } catch (UnsatisfiedLinkError unused) {
            Log.d(TAG, "libmialgo_slow_motion not found", new Object[0]);
        }
    }

    private final native boolean MiVideoMeinHandlerNullable();

    private final native int MiVideoMeinInit(int i10, int i11, int i12, int i13);

    private final native int MiVideoMeinProcess(long j10, byte[] bArr, byte[] bArr2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, int i10, int i11, int i12);

    private final native int MiVideoMeinUnit(long j10);

    public static native ByteBuffer allocateBuffer(int i10);

    public static native void freeBuffer(ByteBuffer byteBuffer);

    public static native long getAddress(ByteBuffer byteBuffer);

    public void Process(long j10, byte[] bArr, byte[] bArr2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, int i10, int i11, int i12) {
        MiVideoMeinProcess(j10, bArr, bArr2, byteBuffer, byteBuffer2, byteBuffer3, byteBuffer4, i10, i11, i12);
    }

    public int UnInit() {
        return MiVideoMeinUnit(this.mNativeContext);
    }

    public long initializeAlgo(int i10, int i11, int i12, int i13) {
        long jMiVideoMeinInit = MiVideoMeinInit(i10, i11, i12, i13);
        this.mNativeContext = jMiVideoMeinInit;
        return jMiVideoMeinInit;
    }

    public boolean isAlgoHandlerNull() {
        return MiVideoMeinHandlerNullable();
    }
}
