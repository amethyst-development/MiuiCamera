package com.xiaomi.engine;

import android.media.Image;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TaskSession {
    private static final boolean DEBUG = false;
    private static final String TAG = "TaskSession";
    private boolean mHasDestroyed;
    private boolean mHasFlushed;
    private final long mSessionHandle;

    @FunctionalInterface
    public interface FrameCallback {
        void onFrameProcessed(int i10, String str, Object obj);
    }

    @FunctionalInterface
    public interface SessionStatusCallback {
        void onSessionCallback(int i10, String str, Object obj);
    }

    public TaskSession(long j10) {
        this.mSessionHandle = j10;
    }

    private void destroy() {
        if (this.mHasDestroyed) {
            Log.w(TAG, toString() + " has been destroyed");
            return;
        }
        int iDestroySession = MiCamAlgoInterfaceJNI.destroySession(this.mSessionHandle);
        Util.assertOrNot(iDestroySession, TAG, "destroy");
        if (iDestroySession == 0) {
            this.mHasDestroyed = true;
        }
    }

    private void flush() {
        if (this.mHasFlushed) {
            Log.w(TAG, toString() + " has been flushed");
            return;
        }
        int iFlush = MiCamAlgoInterfaceJNI.flush(this.mSessionHandle);
        Util.assertOrNot(iFlush, TAG, "flush");
        if (iFlush == 0) {
            this.mHasFlushed = true;
        }
    }

    public void close() {
        flush();
        destroy();
        Log.d(TAG, "session has been closed: " + this);
    }

    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    public void flushCurrentTask() {
        Util.assertOrNot(MiCamAlgoInterfaceJNI.flush(this.mSessionHandle), TAG, "flushCurrentTask");
    }

    public long getSessionHandle() {
        return this.mSessionHandle;
    }

    public void preProcess(@NonNull PreProcessData preProcessData) {
        MiCamAlgoInterfaceJNI.preProcess(this.mSessionHandle, preProcessData);
    }

    public void processFrame(@NonNull FrameData frameData, FrameCallback frameCallback) {
        String str = TAG;
        Log.d(str, "processFrame: " + frameData.toString());
        int iProcessFrame = MiCamAlgoInterfaceJNI.processFrame(this.mSessionHandle, frameData, frameCallback);
        Util.assertOrNot(iProcessFrame, str, "processFrame");
        if (iProcessFrame == 0) {
            frameCallback.onFrameProcessed(iProcessFrame, "onProcessStarted", null);
        }
    }

    public int processFrameWithSync(@NonNull List<FrameData> list, @NonNull Image image, int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = TAG;
        Log.d(str, "processFrameWithSync: E");
        int iProcessFrameWithSync = MiCamAlgoInterfaceJNI.processFrameWithSync(this.mSessionHandle, list, image, i10);
        Log.d(str, "processFrameWithSync: X. cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return iProcessFrameWithSync;
    }

    public void quickFinish(long j10) {
        if (MiCamAlgoInterfaceJNI.getVersionCode() >= 202204120) {
            Util.assertOrNot(MiCamAlgoInterfaceJNI.quickFinish(this.mSessionHandle, j10, false), TAG, "flushCurrentTask quick flush");
        } else {
            Util.assertOrNot(MiCamAlgoInterfaceJNI.flush(this.mSessionHandle), TAG, "flushCurrentTask normal flush");
        }
    }
}
