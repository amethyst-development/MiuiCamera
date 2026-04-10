package com.xiaomi.camera.imagecodec;

import android.content.Context;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.xiaomi.camera.isp.IspInterfaceIO;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public interface Reprocessor {
    public static final int KEY_MAX_JPEG_SIZE = 102;
    public static final int KEY_MFNR_SUPPORTED = 101;
    public static final int KEY_YUV_TUNING_BUFFER_SIZE = 103;
    public static final int REPROCESS_ERROR_CAPTURE_FAILED = 1;
    public static final int REPROCESS_ERROR_DEVICE_DISCONNECTED = 2;
    public static final int REPROCESS_ERROR_DEVICE_ERROR = 3;
    public static final int VERSION_CODE_NOT_SUPPORTED = -1;

    public static abstract class Singleton<T> {
        private T mInstance;

        public abstract T create();

        public final T get() {
            T t10;
            synchronized (this) {
                try {
                    if (this.mInstance == null) {
                        this.mInstance = create();
                    }
                    t10 = this.mInstance;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return t10;
        }
    }

    void customize(HashMap map);

    void deInit();

    int getVersionCode();

    void init(Context context);

    boolean isMFNRSupported();

    FeatureSetting queryFeatureSetting(@NonNull IspInterfaceIO ispInterfaceIO, @NonNull Parcelable parcelable, @NonNull QueryFeatureSettingParameter queryFeatureSettingParameter, boolean z4);

    void setOfflineCameraIds(String str, String str2);

    void setOutputPictureSpec(int i10, int i11, int i12);

    void setVirtualCameraIds(String str, String str2);

    void submit(ReprocessData reprocessData);
}
