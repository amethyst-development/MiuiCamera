package com.android.camera.beautyshot;

import android.content.Context;
import android.content.res.AssetManager;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes.dex */
public class BeautyShot {
    private static final String TAG = "BeautyShot";
    private AssetManager mAssetsManager = null;

    static {
        try {
            System.loadLibrary("camera_beauty_mpbase");
            System.loadLibrary("camera_arcsoft_beautyshot");
            System.loadLibrary("jni_arcsoft_beautyshot");
        } catch (UnsatisfiedLinkError e) {
            Log.e(TAG, "can't loadLibrary, " + e.getMessage(), new Object[0]);
        }
    }

    public static native void flipYuvHorizontal(byte[] bArr, int i10, int i11);

    public static native void flipYuvVertical(byte[] bArr, int i10, int i11);

    private native void nativeInit();

    private native void nativeUninit();

    private native int processByBeautyLevel(AssetManager assetManager, byte[] bArr, int i10, int i11, int i12, int i13, int i14);

    private native int processBySmoothLevel(AssetManager assetManager, byte[] bArr, int i10, int i11, int i12, int i13, int i14);

    public void init(Context context) {
        this.mAssetsManager = context.getAssets();
        nativeInit();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int processByBeautyLevel(byte[] bArr, int i10, int i11, int i12, int i13, int i14) {
        AssetManager assetManager = this.mAssetsManager;
        if (assetManager != null) {
            return processByBeautyLevel(assetManager, bArr, i10, i11, i12, i13, i14);
        }
        Log.d(TAG, "BeautyShot is not initialized", new Object[0]);
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int processBySmoothLevel(byte[] bArr, int i10, int i11, int i12, int i13, int i14) {
        AssetManager assetManager = this.mAssetsManager;
        if (assetManager != null) {
            return processBySmoothLevel(assetManager, bArr, i10, i11, i12, i13, i14);
        }
        Log.d(TAG, "BeautyShot is not initialized", new Object[0]);
        return 0;
    }

    public void uninit() {
        this.mAssetsManager = null;
        nativeUninit();
    }
}
