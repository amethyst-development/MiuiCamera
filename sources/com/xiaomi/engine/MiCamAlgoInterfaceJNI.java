package com.xiaomi.engine;

import android.hardware.camera2.params.OutputConfiguration;
import android.media.Image;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.xiaomi.engine.TaskSession;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MiCamAlgoInterfaceJNI {
    private static final String LIB_NAME = "camera_algoup_jni.xiaomi";
    private static final String TAG = "MiCamAlgoInterfaceJNI";

    static {
        try {
            Log.e("MiCamAlgoInterfaceJNI", "start loading camera_algoup_jni.xiaomi");
            System.loadLibrary(LIB_NAME);
            Log.d("MiCamAlgoInterfaceJNI", "static initializer: loadLibrary camera_algoup_jni.xiaomi");
        } catch (UnsatisfiedLinkError e) {
            Log.e(TAG, "can not load library:camera_algoup_jni.xiaomi : " + Log.getStackTraceString(e));
        }
    }

    private MiCamAlgoInterfaceJNI() {
    }

    public static native long createSessionByOutputConfigurations(BufferFormat bufferFormat, List<OutputConfiguration> list, @NonNull TaskSession.SessionStatusCallback sessionStatusCallback);

    public static native long createSessionWithSurfaces(BufferFormat bufferFormat, List<Surface> list, @NonNull TaskSession.SessionStatusCallback sessionStatusCallback);

    public static native int deInit();

    public static native int destroySession(long j10);

    public static native void dumpGcov();

    public static native int flush(long j10);

    public static native int getVersionCode();

    public static native int init(String str);

    public static native int preProcess(long j10, @NonNull PreProcessData preProcessData);

    public static native int processFrame(long j10, @NonNull FrameData frameData, @NonNull TaskSession.FrameCallback frameCallback);

    public static native int processFrameWithSync(long j10, @NonNull List<FrameData> list, @NonNull Image image, int i10);

    public static native int quickFinish(long j10, long j11, boolean z4);

    public static native int setMiViInfo(String str);
}
