package com.xiaomi.camera.mivi;

import A.O;
import P9.o;
import android.media.Image;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;

/* JADX INFO: loaded from: classes5.dex */
public class MIVICaptureManagerImpl {
    private static final String TAG = "MIVICaptureManagerImpl";
    protected MIVICaptureManager.MIVIStatusListener mMIVIStatusListener;
    private volatile int mSnapshotAvailability = 1;
    private volatile boolean mMIVIBinderDied = false;

    public void addAll(long j10, String str, o oVar, MIVICaptureManager.FinalPictureListener finalPictureListener, String str2) {
    }

    public void addJpegListener(MIVICaptureManager.JpegListener jpegListener, long j10, String str) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void addListener(long j10, String str, MIVICaptureManager.FinalPictureListener finalPictureListener, String str2) {
    }

    public void addPassedProcessPictureListener(MIVICaptureManager.FinalPictureListener finalPictureListener) {
    }

    public void clearAllParallelTaskData() {
    }

    public void clearAllParallelTaskDataAndSaveTaskByProviderDied() {
    }

    public void clearPendingEarlyImage() {
    }

    public String createKey(String str, long j10) {
        return str + "|" + j10;
    }

    public int getJpegListenerMapSize() {
        return 0;
    }

    public int getListenerMapSize() {
        return 0;
    }

    public o getParallelTaskData(String str, long j10, boolean z4) {
        return null;
    }

    public Image getPendingEarlyImage(long j10) {
        return null;
    }

    public String getTaskSize() {
        return "";
    }

    public void handleDSACTimeoutRecords() {
    }

    public boolean hasParallelTaskData() {
        return false;
    }

    public boolean isMIVIBinderDied() {
        return this.mMIVIBinderDied;
    }

    public boolean isSnapshotAvailable() {
        boolean z4 = this.mSnapshotAvailability > 0;
        Log.i(TAG, O.b("isSnapshotAvailable: ", z4), new Object[0]);
        return z4;
    }

    public void notifyCaptureCompleted(String str, long j10) {
    }

    public void notifyCaptureFailed(String str, long j10, String str2) {
    }

    public void notifyDataReady(long j10, String str, long j11) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void notifyFinish(ResultOutputData resultOutputData, String str) {
    }

    public void putPendingEarlyImage(Image image) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void releaseData(ResultOutputData resultOutputData) {
    }

    public void releaseUnuseEarlyImage(long j10) {
    }

    public void removeJpegListener(long j10, String str) {
    }

    public void removeListener(String str) {
    }

    public void removePendingEarlyImage(long j10) {
    }

    public void sendCheckTimeout(boolean z4, long j10) {
    }

    public void setIsLongExp(boolean z4) {
    }

    public void setMIVIBinderDied(boolean z4) {
        this.mMIVIBinderDied = z4;
    }

    public void setMIVIStatusListener(MIVICaptureManager.MIVIStatusListener mIVIStatusListener) {
        this.mMIVIStatusListener = mIVIStatusListener;
    }

    public void setSnapshotAvailability(int i10) {
        LogK.i(TAG, "setSnapshotAvailability: " + i10);
        this.mSnapshotAvailability = i10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void addListener(String str, MIVICaptureManager.BgCallBackListener bgCallBackListener) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void notifyFinish(o oVar, String str) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void releaseData(String str, long j10) {
    }

    public void addListener(String str, MIVICaptureManager.FinalPictureListener finalPictureListener, String str2) {
    }
}
