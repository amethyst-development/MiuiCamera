package com.xiaomi.camera.mivi;

import P9.k;
import P9.m;
import P9.o;
import android.media.Image;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.mivi.mtk.MIVICaptureManagerMtkImpl;
import com.xiaomi.camera.mivi.qcom.MIVICaptureManagerQcomImpl;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;

/* JADX INFO: loaded from: classes5.dex */
public class MIVICaptureManager {
    private static MIVICaptureManagerImpl IMPL = null;
    public static final String SMALL_REASON_ABSENT = "{\"smallPicture\":\"true\",\"type\":\"app\",\"reason\":\"reason is null\",\"imageName\":\"%s\"}";
    public static final String SMALL_REASON_APP_PROCESS_KILLED = "{\"smallPicture\":\"true\",\"type\":\"app\",\"reason\":\"app process was killed\",\"imageName\":\"%s\"}";
    public static final String SMALL_REASON_CAPTURE_FAILED = "{\"smallPicture\":\"true\",\"type\":\"mivi\",\"reason\":\"onCaptureFailed has been called\",\"imageName\":\"%s\"}";
    public static final String SMALL_REASON_IMAGE_POOL = "{\"smallPicture\":\"true\",\"type\":\"app\",\"reason\":\"ImagePool get image failed\",\"imageName\":\"%s\"}";
    public static final String SMALL_REASON_INTERRUPT = "{\"smallPicture\":\"true\",\"type\":\"app\",\"reason\":\"ProMode long expose capture has been interrupted\",\"imageName\":\"%s\"}";
    public static final String SMALL_REASON_PROVIDER_DIED = "{\"smallPicture\":\"true\",\"type\":\"mivi\",\"reason\":\"provider died\",\"imageName\":\"%s\"}";
    public static final String SMALL_REASON_TIMEOUT = "{\"smallPicture\":\"true\",\"type\":\"mivi\",\"reason\":\"big picture does still not back to app\",\"imageName\":\"%s\"}";
    private static final String TAG = "MIVICaptureManager";
    private static ImageProcessorListener sImageProcessorListener;
    private static m sParallelCallback;

    public interface BgCallBackListener {
        void onCaptureCompleted(String str, long j10);

        void onCaptureFailed(String str, long j10, String str2);
    }

    public interface FinalPictureListener {
        void onCaptureCompleted();

        void onCaptureFailed(String str);

        void onImageReceived(ResultOutputData resultOutputData);
    }

    public interface ImageProcessorListener {
        k getYuvProcessor();
    }

    public interface JpegListener {
        void onDataReady(long j10);

        void onImageReceived(o oVar, byte[] bArr, String str);
    }

    public interface MIVIStatusListener {
        void onIdle();
    }

    static {
        initImpl(MIVISDKConfig.getInstance().isSupportMIVI2(), MIVISDKConfig.getInstance().isSupportMIVI3OutputJpeg(), MIVISDKConfig.getInstance().isSupportMIVI2InMTK());
        Log.w(TAG, "static init, IMPL: " + IMPL, new Object[0]);
    }

    private MIVICaptureManager() {
    }

    public static void addAll(long j10, String str, o oVar, FinalPictureListener finalPictureListener, String str2) {
        IMPL.addAll(j10, str, oVar, finalPictureListener, str2);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
    public static void addJpegListener(JpegListener jpegListener, long j10, String str) {
        IMPL.addJpegListener(jpegListener, j10, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
    public static void addListener(String str, BgCallBackListener bgCallBackListener) {
        IMPL.addListener(str, bgCallBackListener);
    }

    public static void clearAllParallelTaskData() {
        IMPL.clearAllParallelTaskData();
    }

    public static void clearAllParallelTaskDataAndSaveTaskByProviderDied() {
        IMPL.clearAllParallelTaskDataAndSaveTaskByProviderDied();
    }

    public static void clearPendingEarlyImage() {
        MIVICaptureManagerImpl mIVICaptureManagerImpl = IMPL;
        if (mIVICaptureManagerImpl != null) {
            mIVICaptureManagerImpl.clearPendingEarlyImage();
        }
    }

    public static ImageProcessorListener getImageProcessorListener() {
        return sImageProcessorListener;
    }

    public static int getJpegListenerMapSize() {
        MIVICaptureManagerImpl mIVICaptureManagerImpl = IMPL;
        if (mIVICaptureManagerImpl == null) {
            return 0;
        }
        return mIVICaptureManagerImpl.getJpegListenerMapSize();
    }

    public static int getListenerMapSize() {
        MIVICaptureManagerImpl mIVICaptureManagerImpl = IMPL;
        if (mIVICaptureManagerImpl == null) {
            return 0;
        }
        return mIVICaptureManagerImpl.getListenerMapSize();
    }

    public static m getParallelCallback() {
        return sParallelCallback;
    }

    public static o getParallelTaskData(String str, long j10, boolean z4) {
        return IMPL.getParallelTaskData(str, j10, z4);
    }

    public static Image getPendingEarlyImage(long j10) {
        MIVICaptureManagerImpl mIVICaptureManagerImpl = IMPL;
        if (mIVICaptureManagerImpl != null) {
            return mIVICaptureManagerImpl.getPendingEarlyImage(j10);
        }
        return null;
    }

    public static String getTaskSize() {
        MIVICaptureManagerImpl mIVICaptureManagerImpl = IMPL;
        return mIVICaptureManagerImpl != null ? mIVICaptureManagerImpl.getTaskSize() : "NULL";
    }

    public static void handleDSACTimeoutRecords() {
        MIVICaptureManagerImpl mIVICaptureManagerImpl = IMPL;
        if (mIVICaptureManagerImpl != null) {
            mIVICaptureManagerImpl.handleDSACTimeoutRecords();
        }
    }

    public static boolean hasParallelTaskData() {
        return IMPL.hasParallelTaskData();
    }

    public static synchronized void initImpl(boolean z4, boolean z7, boolean z10) {
        try {
            if (IMPL == null) {
                if (z4 || z7) {
                    IMPL = new MIVICaptureManagerQcomImpl();
                } else if (z10) {
                    IMPL = new MIVICaptureManagerMtkImpl();
                }
                Log.w(TAG, "initImpl, IMPL: " + IMPL + ", isSupportMIVI2: " + z4 + ", isSupportMIVI3OutputJpeg: " + z7 + ", isSupportMIVI2InMTK: " + z10, new Object[0]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static boolean isMIVIBinderDied() {
        MIVICaptureManagerImpl mIVICaptureManagerImpl = IMPL;
        return mIVICaptureManagerImpl != null && mIVICaptureManagerImpl.isMIVIBinderDied();
    }

    public static boolean isSnapshotAvailable() {
        return IMPL.isSnapshotAvailable();
    }

    public static void notifyCaptureCompleted(String str, long j10) {
        IMPL.notifyCaptureCompleted(str, j10);
    }

    public static void notifyCaptureFailed(String str, long j10, String str2) {
        IMPL.notifyCaptureFailed(str, j10, str2);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
    public static void notifyDataReady(long j10, String str, long j11) {
        IMPL.notifyDataReady(j10, str, j11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
    public static void notifyFinish(o oVar, String str) {
        IMPL.notifyFinish(oVar, str);
    }

    public static void putPendingEarlyImage(Image image) {
        MIVICaptureManagerImpl mIVICaptureManagerImpl = IMPL;
        if (mIVICaptureManagerImpl != null) {
            mIVICaptureManagerImpl.putPendingEarlyImage(image);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void releaseData(ResultOutputData resultOutputData) {
        IMPL.releaseData(resultOutputData);
    }

    public static void releaseUnuseEarlyImage(long j10) {
        MIVICaptureManagerImpl mIVICaptureManagerImpl = IMPL;
        if (mIVICaptureManagerImpl != null) {
            mIVICaptureManagerImpl.releaseUnuseEarlyImage(j10);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
    public static void removeJpegListener(long j10, String str) {
        IMPL.removeJpegListener(j10, str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMIVI2InMTK", type = 0)
    public static void removeListener(String str) {
        IMPL.removeListener(str);
    }

    public static void removePendingEarlyImage(long j10) {
        MIVICaptureManagerImpl mIVICaptureManagerImpl = IMPL;
        if (mIVICaptureManagerImpl != null) {
            mIVICaptureManagerImpl.removePendingEarlyImage(j10);
        }
    }

    public static void sendCheckTimeout(boolean z4, long j10) {
        MIVICaptureManagerImpl mIVICaptureManagerImpl = IMPL;
        if (mIVICaptureManagerImpl != null) {
            mIVICaptureManagerImpl.sendCheckTimeout(z4, j10);
        }
    }

    public static void setImageProcessorListener(ImageProcessorListener imageProcessorListener) {
        sImageProcessorListener = imageProcessorListener;
    }

    public static void setIsLongExp(boolean z4) {
        IMPL.setIsLongExp(z4);
    }

    public static void setMIVIBinderDied(boolean z4) {
        MIVICaptureManagerImpl mIVICaptureManagerImpl = IMPL;
        if (mIVICaptureManagerImpl != null) {
            mIVICaptureManagerImpl.setMIVIBinderDied(z4);
        }
    }

    public static void setMIVIStatusListener(MIVIStatusListener mIVIStatusListener) {
        IMPL.setMIVIStatusListener(mIVIStatusListener);
    }

    public static void setParallelCallback(m mVar) {
        sParallelCallback = mVar;
    }

    public static void setPassedProcessPictureListener(FinalPictureListener finalPictureListener) {
        IMPL.addPassedProcessPictureListener(finalPictureListener);
    }

    public static void setSnapshotAvailability(int i10) {
        IMPL.setSnapshotAvailability(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void addListener(long j10, String str, FinalPictureListener finalPictureListener, String str2) {
        IMPL.addListener(j10, str, finalPictureListener, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void notifyFinish(ResultOutputData resultOutputData, String str) {
        IMPL.notifyFinish(resultOutputData, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void releaseData(String str, long j10) {
        IMPL.releaseData(str, j10);
    }

    public static void addListener(String str, FinalPictureListener finalPictureListener, String str2) {
        IMPL.addListener(str, finalPictureListener, str2);
    }
}
