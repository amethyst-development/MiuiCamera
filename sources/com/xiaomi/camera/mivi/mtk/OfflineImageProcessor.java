package com.xiaomi.camera.mivi.mtk;

import P9.i;
import P9.o;
import android.media.Image;
import android.util.SparseArray;
import com.android.camera.log.LogK;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.gl.texture.CameraNativeTool;

/* JADX INFO: loaded from: classes5.dex */
public class OfflineImageProcessor extends IOfflineProcessor {
    private static final String TAG = "OfflineImageProcessor";
    protected i mFilterProcessor = new i();

    @Override // com.xiaomi.camera.mivi.mtk.IOfflineProcessor
    public void process(OfflineImageData offlineImageData) {
        LogK.d(TAG, "process: E timestamp = " + offlineImageData.getTimestamp());
        o parallelTaskData = OfflineImageDataZipper.getInstance().getParallelTaskData(offlineImageData.getTimestamp());
        SparseArray<Image> reProcessImages = offlineImageData.getReProcessImages();
        for (int i10 = 0; i10 < reProcessImages.size(); i10++) {
            this.mFilterProcessor.a(parallelTaskData, reProcessImages.valueAt(i10), reProcessImages.keyAt(i10), !CameraNativeTool.isNv21(r6.getHardwareBuffer()), MIVICaptureManager.getImageProcessorListener().getYuvProcessor());
        }
        LogK.d(TAG, "process: X");
    }
}
