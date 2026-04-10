package com.xiaomi.engine;

import android.media.Image;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MiaNodeJNI {
    private static final String LIB_NAME = "camera_mianode_jni.xiaomi";
    private static final String TAG = "MiaNodeJNI";
    private static final Object mObjLock = new Object();
    private static boolean sInitialized;
    private static int sType;
    private Handler mHandler;
    private HandlerThread mHandlerThread;

    public static class InstanceHolder {
        static MiaNodeJNI INSTANCE = new MiaNodeJNI();
    }

    private static native int deInit(int i10);

    /* JADX INFO: Access modifiers changed from: private */
    public void deInitialize(int i10) {
        synchronized (mObjLock) {
            try {
                if (sInitialized) {
                    deInit(i10);
                    Log.i(TAG, "MiaNode: " + i10 + " has been deInitialized");
                    sInitialized = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static MiaNodeJNI getInstance() {
        return InstanceHolder.INSTANCE;
    }

    private static native int init(int i10);

    private void initialize(int i10) {
        int i11;
        synchronized (mObjLock) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (sInitialized && (i11 = sType) != i10 && i11 != 0) {
                    deInitialize(i11);
                }
                if (!sInitialized) {
                    sType = i10;
                    init(i10);
                    Log.i(TAG, "MiaNode: " + i10 + " has been initialized, cost :" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    sInitialized = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static native int processRequest(@NonNull List<FrameData> list, @NonNull Image image, int i10, boolean z4);

    private void tryToCloseNode() {
        this.mHandler.removeCallbacksAndMessages(null);
        this.mHandler.postDelayed(new Runnable() { // from class: com.xiaomi.engine.MiaNodeJNI.1
            @Override // java.lang.Runnable
            public void run() {
                MiaNodeJNI.this.deInitialize(MiaNodeJNI.sType);
            }
        }, WorkRequest.MIN_BACKOFF_MILLIS);
    }

    public int process(@NonNull List<FrameData> list, @NonNull Image image, int i10, boolean z4) {
        int iProcessRequest;
        synchronized (mObjLock) {
            try {
                if (!sInitialized) {
                    initialize(i10);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Log.d(TAG, "processRequest: start");
                iProcessRequest = processRequest(list, image, i10, z4);
                Log.d(TAG, "processRequest: end, cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                tryToCloseNode();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iProcessRequest;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private MiaNodeJNI() {
        this.mHandlerThread = new HandlerThread("MiaNodeLifeCycle");
        try {
            Log.e(TAG, "start loading camera_mianode_jni.xiaomi");
            System.loadLibrary(LIB_NAME);
            Log.d(TAG, "static initializer: loadLibrary camera_mianode_jni.xiaomi");
        } catch (UnsatisfiedLinkError e) {
            Log.e(TAG, "can not load library:camera_mianode_jni.xiaomi : " + Log.getStackTraceString(e));
        }
        this.mHandlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper());
    }
}
