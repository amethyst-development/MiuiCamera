package com.xiaomi.camera.imagecodec;

import android.media.Image;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.isp.IspInterfaceIO;
import com.xiaomi.engine.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseReprocessor implements Reprocessor {
    protected boolean mIsMFNRSupported;

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void customize(HashMap map) {
        Log.w(getClass().getSimpleName(), "customize");
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public int getVersionCode() {
        return -1;
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public boolean isMFNRSupported() {
        return this.mIsMFNRSupported;
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public FeatureSetting queryFeatureSetting(@NonNull IspInterfaceIO ispInterfaceIO, @NonNull Parcelable parcelable, @NonNull QueryFeatureSettingParameter queryFeatureSettingParameter, boolean z4) {
        Log.w(getClass().getSimpleName(), "queryFeatureSetting");
        return null;
    }

    public Image queueImageToPool(Image image) {
        long timestamp = image.getTimestamp();
        ImagePool.ImageFormat imageQueueKey = ImagePool.toImageQueueKey(image);
        ImagePool.getInstance().queueImage(image);
        Image image2 = ImagePool.getInstance().getImage(imageQueueKey, timestamp);
        ImagePool.getInstance().holdImage(image2);
        Log.d(getClass().getSimpleName(), "queueImageToPool: " + image2 + " | " + timestamp);
        return image2;
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void setOfflineCameraIds(@NonNull String str, @NonNull String str2) {
    }

    @Override // com.xiaomi.camera.imagecodec.Reprocessor
    public void setVirtualCameraIds(@NonNull String str, @NonNull String str2) {
    }
}
