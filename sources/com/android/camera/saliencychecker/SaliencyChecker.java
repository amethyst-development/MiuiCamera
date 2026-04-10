package com.android.camera.saliencychecker;

import A.O;
import Bg.l;
import Dd.c;
import androidx.annotation.Keep;
import com.android.camera.log.Log;
import com.android.camera.saliencychecker.data.SaliencyFreeObject;
import com.android.camera.saliencychecker.data.SaliencyInitInputObject;
import com.android.camera.saliencychecker.data.SaliencyInitOutputObject;
import com.android.camera.saliencychecker.data.SaliencyProcessInputObject;
import com.android.camera.saliencychecker.data.SaliencyProcessOutputObject;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class SaliencyChecker {
    public static final String ADSP_PATH = "/vendor/lib/rfsa/adsp/";
    public static final String ASSET_PATH = "/vendor/etc/camera;/odm/etc/camera";
    private static final String TAG = "SaliencyChecker";
    private static SaliencyChecker sInstance;
    private long mAlgoHandle = 0;
    private double mRatio = 1.0d;
    private int mWidth = 0;
    private int mHeight = 0;

    static {
        try {
            System.loadLibrary("mialgo_saliency_jni");
        } catch (UnsatisfiedLinkError e) {
            Log.e(TAG, "can't loadLibrary, " + e.getMessage(), new Object[0]);
        }
    }

    public static SaliencyChecker getInstance() {
        if (sInstance == null) {
            sInstance = new SaliencyChecker();
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$destroy$0(SaliencyFreeObject saliencyFreeObject) {
        Log.d(TAG, String.format("nativeFree E: algoHandle = 0x%x", Long.valueOf(saliencyFreeObject.getAlgoHandle())), new Object[0]);
        nativeFree(saliencyFreeObject);
        Log.d(TAG, "nativeFree X", new Object[0]);
    }

    private native boolean nativeFree(SaliencyFreeObject saliencyFreeObject);

    private native String nativeGetVersion();

    private native boolean nativeInit(SaliencyInitInputObject saliencyInitInputObject, SaliencyInitOutputObject saliencyInitOutputObject);

    private native boolean nativeProcess(SaliencyProcessInputObject saliencyProcessInputObject, SaliencyProcessOutputObject saliencyProcessOutputObject);

    public void destroy() {
        Log.d(TAG, "destroy E", new Object[0]);
        if (this.mAlgoHandle != 0) {
            SaliencyFreeObject saliencyFreeObject = new SaliencyFreeObject();
            saliencyFreeObject.setAlgoHandle(this.mAlgoHandle);
            this.mAlgoHandle = 0L;
            this.mRatio = 1.0d;
            this.mWidth = 0;
            this.mHeight = 0;
            l.u(Schedulers.io(), new c(8, this, saliencyFreeObject));
        }
        Log.d(TAG, "destroy X", new Object[0]);
    }

    public boolean hasInit() {
        boolean z4 = this.mAlgoHandle != 0;
        Log.d(TAG, O.b("hasInit: ", z4), new Object[0]);
        return z4;
    }

    public boolean init(SaliencyInitInputObject saliencyInitInputObject) {
        if (saliencyInitInputObject.isInvalid()) {
            Log.d(TAG, "init input isInvalid, return", new Object[0]);
            return false;
        }
        if (hasInit()) {
            if (this.mRatio == saliencyInitInputObject.getRatio() && this.mWidth == saliencyInitInputObject.getImgWidth() && this.mHeight == saliencyInitInputObject.getImgHeight()) {
                return true;
            }
            destroy();
            Log.d(TAG, "size changed, reinit", new Object[0]);
        }
        Log.d(TAG, "init E", new Object[0]);
        this.mAlgoHandle = 0L;
        SaliencyInitOutputObject saliencyInitOutputObject = new SaliencyInitOutputObject();
        if (nativeInit(saliencyInitInputObject, saliencyInitOutputObject)) {
            long j10 = saliencyInitOutputObject.algoHandle;
            if (j10 != 0) {
                this.mAlgoHandle = j10;
                this.mRatio = saliencyInitInputObject.getRatio();
                this.mWidth = saliencyInitInputObject.getImgWidth();
                this.mHeight = saliencyInitInputObject.getImgHeight();
            }
        }
        boolean z4 = this.mAlgoHandle != 0;
        Log.d(TAG, String.format("init X: result = %b, algoHandle = 0x%x, version = %s", Boolean.valueOf(z4), Long.valueOf(this.mAlgoHandle), nativeGetVersion()), new Object[0]);
        return z4;
    }

    public boolean process(SaliencyProcessInputObject saliencyProcessInputObject, SaliencyProcessOutputObject saliencyProcessOutputObject) {
        boolean zNativeProcess;
        Log.d(TAG, "process E", new Object[0]);
        long j10 = this.mAlgoHandle;
        if (j10 != 0) {
            saliencyProcessInputObject.setAlgoHandle(j10);
            zNativeProcess = nativeProcess(saliencyProcessInputObject, saliencyProcessOutputObject);
        } else {
            zNativeProcess = false;
        }
        Log.d(TAG, O.b("process X: ", zNativeProcess), new Object[0]);
        return zNativeProcess;
    }
}
