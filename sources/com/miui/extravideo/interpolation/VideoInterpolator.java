package com.miui.extravideo.interpolation;

import android.graphics.Bitmap;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class VideoInterpolator {
    private static final String TAG = "VideoInterpolator";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void doDecodeAndEncodeAsync(String str, String str2, boolean z4, EncodeListener encodeListener) {
        doDecodeAndEncodeAsyncWithWatermark(str, str2, null, null, z4, encodeListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void doDecodeAndEncodeAsyncWithWatermark(String str, String str2, Bitmap bitmap, float[] fArr, boolean z4, EncodeListener encodeListener) {
        VideoInterpolatorAsyncImp videoInterpolatorAsyncImp = new VideoInterpolatorAsyncImp(str, str2, null, fArr, z4);
        videoInterpolatorAsyncImp.setEncodeListener(encodeListener);
        videoInterpolatorAsyncImp.doDecodeAndEncode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean doDecodeAndEncodeSync(String str, String str2) {
        return doDecodeAndEncodeSync(str, str2, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean doDecodeAndEncodeSyncWithWatermark(String str, String str2, Bitmap bitmap, float[] fArr, boolean z4) {
        final boolean[] zArr = new boolean[1];
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock.newCondition();
        VideoInterpolatorAsyncImp videoInterpolatorAsyncImp = new VideoInterpolatorAsyncImp(str, str2, bitmap, fArr, z4);
        videoInterpolatorAsyncImp.setEncodeListener(new EncodeListener() { // from class: com.miui.extravideo.interpolation.VideoInterpolator.1
            @Override // com.miui.extravideo.interpolation.EncodeListener
            public void onEncodeFinish() {
                reentrantLock.lock();
                zArr[0] = true;
                try {
                    conditionNewCondition.signal();
                } finally {
                    reentrantLock.unlock();
                }
            }

            @Override // com.miui.extravideo.interpolation.EncodeListener
            public void onError() {
                reentrantLock.lock();
                zArr[0] = false;
                try {
                    conditionNewCondition.signal();
                } finally {
                    reentrantLock.unlock();
                }
            }
        });
        reentrantLock.lock();
        try {
            try {
                videoInterpolatorAsyncImp.doDecodeAndEncode();
                conditionNewCondition.await();
            } catch (Exception e) {
                e.printStackTrace();
                zArr[0] = false;
            }
            return zArr[0];
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void doDecodeAndEncodeAsync(int i10, int i11, String str, String str2, boolean z4, EncodeListener encodeListener) {
        doDecodeAndEncodeAsyncWithWatermark(i10, i11, str, str2, null, null, z4, encodeListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean doDecodeAndEncodeSync(String str, String str2, boolean z4) {
        return doDecodeAndEncodeSyncWithWatermark(str, str2, null, null, z4);
    }

    public static boolean doDecodeAndEncodeSync(int i10, int i11, String str, String str2, boolean z4, boolean z7) {
        return doDecodeAndEncodeSyncWithWatermark(i10, i11, str, str2, null, null, z4, z7);
    }

    public static void doDecodeAndEncodeAsyncWithWatermark(int i10, int i11, String str, String str2, Bitmap bitmap, float[] fArr, boolean z4, EncodeListener encodeListener) {
        VideoInterpolatorAsyncImp videoInterpolatorAsyncImp = new VideoInterpolatorAsyncImp(i10, i11, str, str2, null, fArr, z4);
        videoInterpolatorAsyncImp.setEncodeListener(encodeListener);
        videoInterpolatorAsyncImp.doDecodeAndEncode();
    }

    public static boolean doDecodeAndEncodeSyncWithWatermark(int i10, int i11, String str, String str2, Bitmap bitmap, float[] fArr, boolean z4, boolean z7) {
        final boolean[] zArr = new boolean[1];
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock.newCondition();
        VideoInterpolatorAsyncImp videoInterpolatorAsyncImp = new VideoInterpolatorAsyncImp(i10, i11, str, str2, bitmap, fArr, z4, z7);
        videoInterpolatorAsyncImp.setEncodeListener(new EncodeListener() { // from class: com.miui.extravideo.interpolation.VideoInterpolator.2
            @Override // com.miui.extravideo.interpolation.EncodeListener
            public void onEncodeFinish() {
                reentrantLock.lock();
                zArr[0] = true;
                try {
                    conditionNewCondition.signal();
                } finally {
                    reentrantLock.unlock();
                }
            }

            @Override // com.miui.extravideo.interpolation.EncodeListener
            public void onError() {
                reentrantLock.lock();
                zArr[0] = false;
                try {
                    conditionNewCondition.signal();
                } finally {
                    reentrantLock.unlock();
                }
            }
        });
        reentrantLock.lock();
        try {
            try {
                videoInterpolatorAsyncImp.doDecodeAndEncode();
                conditionNewCondition.await();
            } catch (Exception e) {
                e.printStackTrace();
                zArr[0] = false;
            }
            return zArr[0];
        } finally {
            reentrantLock.unlock();
        }
    }
}
