package com.xiaomi.camera.isp;

import A.C0542c0;
import A.C0589l2;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.imagecodec.FeatureSetting;
import com.xiaomi.camera.imagecodec.QueryFeatureSettingParameter;
import com.xiaomi.engine.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class IspInterface {
    private static boolean DEBUG = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(System.getProperty("camera.debug.enable", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE));
    private static final String TAG = "IspInterface";
    private final Object mContextLock = new Object();
    private Handler mEventHandler;
    private ArrayList<IspStream> mInputStreamList;
    private long mNativeContext;
    private Surface mPicOutputSurface;
    private Parcelable mSettings;
    private Surface mTuningOutputSurface;
    private Surface mYuvOutputSurface;

    static {
        try {
            System.loadLibrary("camera_ispinterface_jni.xiaomi");
        } catch (UnsatisfiedLinkError e) {
            Log.e(TAG, "load library libcamera_ispinterface_jni.xiaomi.so failed", e);
        }
        nativeClassInit();
    }

    private IspInterface(ArrayList<IspStream> arrayList, Surface surface, Surface surface2, Surface surface3, int i10, Parcelable parcelable, Handler handler) {
        String str = TAG;
        Log.d(str, "ctor: E " + hashCode());
        this.mInputStreamList = arrayList;
        this.mPicOutputSurface = surface;
        this.mYuvOutputSurface = surface2;
        this.mTuningOutputSurface = surface3;
        this.mSettings = parcelable;
        this.mEventHandler = handler;
        nativeCreate(new WeakReference(this), this.mInputStreamList, this.mPicOutputSurface, this.mYuvOutputSurface, this.mTuningOutputSurface, i10, this.mSettings);
        Log.d(str, "ctor: X " + hashCode());
    }

    public static IspInterface create(@NonNull ArrayList<IspStream> arrayList, @Nullable Surface surface, @NonNull Surface surface2, @NonNull Surface surface3, int i10, @NonNull Parcelable parcelable, @Nullable Handler handler) {
        if (arrayList.size() != 0) {
            return new IspInterface(arrayList, surface, surface2, surface3, i10, parcelable, handler);
        }
        throw new IllegalArgumentException("The inputStreamList is empty");
    }

    public static int getVersionCode() {
        return nativeGetVersionCode();
    }

    private static native void nativeClassInit();

    private native void nativeCreate(Object obj, ArrayList<IspStream> arrayList, Surface surface, Surface surface2, Surface surface3, int i10, Parcelable parcelable);

    private native void nativeDestroy();

    private static native int nativeGetVersionCode();

    private native FeatureSetting nativeQueryFeatureSetting(QueryFeatureSettingParameter queryFeatureSettingParameter);

    private native void nativeRawToJpeg(IspRequest ispRequest);

    private native void nativeRawToYuv(IspRequest ispRequest);

    private native void nativeSetFlipFlag(int i10);

    private native void nativeYuvToHeif(IspRequest ispRequest);

    private native void nativeYuvToJpeg(IspRequest ispRequest);

    private native void nativeYuvToYuv(IspRequest ispRequest);

    private static void postEventFromNative(Object obj, int i10) {
        WeakReference weakReference = (WeakReference) obj;
        if (weakReference == null) {
            Log.d(TAG, "postEventFromNative: weak self null, skip message " + i10);
            return;
        }
        IspInterface ispInterface = (IspInterface) weakReference.get();
        if (ispInterface == null) {
            Log.d(TAG, "postEventFromNative: skip message " + i10);
            return;
        }
        if (ispInterface.mEventHandler != null) {
            Log.d(TAG, "postEventFromNative: send message " + i10);
            ispInterface.mEventHandler.sendEmptyMessage(i10);
        }
    }

    private static void postEventFromNativeWithAttachment(Object obj, int i10, Object obj2) {
        WeakReference weakReference = (WeakReference) obj;
        if (weakReference == null) {
            Log.d(TAG, "postEventFromNativeWithAttachment: weak self null, skip message " + i10);
            return;
        }
        IspInterface ispInterface = (IspInterface) weakReference.get();
        if (ispInterface == null) {
            Log.d(TAG, "postEventFromNativeWithAttachment: skip message " + i10);
            return;
        }
        if (ispInterface.mEventHandler != null) {
            Log.d(TAG, "postEventFromNativeWithAttachment: send message " + i10);
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.obj = obj2;
            ispInterface.mEventHandler.sendMessage(messageObtain);
        }
    }

    public long getInputStreamId(int i10, int i11, int i12) {
        ArrayList<IspStream> arrayList = this.mInputStreamList;
        if (arrayList != null) {
            for (IspStream ispStream : arrayList) {
                if (i10 == ispStream.width && i11 == ispStream.height && i12 == ispStream.format) {
                    return ispStream.streamId;
                }
            }
        }
        if (this.mInputStreamList == null) {
            Log.e(TAG, "getInputStreamId: input stream has not been initialized");
            if (DEBUG) {
                throw new RuntimeException("getInputStreamId: input stream has not been initialized");
            }
            return 0L;
        }
        Locale locale = Locale.ENGLISH;
        String strK = C0542c0.k(C0589l2.b(i10, i11, "getInputStreamId: no stream found with [width=", " height=", " format="), "]", i12);
        Log.e(TAG, strK);
        if (DEBUG) {
            throw new RuntimeException(strK);
        }
        return 0L;
    }

    public FeatureSetting queryFeatureSetting(QueryFeatureSettingParameter queryFeatureSettingParameter) {
        return nativeQueryFeatureSetting(queryFeatureSettingParameter);
    }

    public void rawToJpeg(IspRequest ispRequest) {
        nativeRawToJpeg(ispRequest);
    }

    public void rawToYuv(IspRequest ispRequest) {
        nativeRawToYuv(ispRequest);
    }

    public void release() {
        String str = TAG;
        Log.d(str, "release: E " + hashCode());
        synchronized (this.mContextLock) {
            nativeDestroy();
        }
        Log.d(str, "release: X " + hashCode());
    }

    public void setFlip(boolean z4) {
        synchronized (this.mContextLock) {
            nativeSetFlipFlag(z4 ? 1 : 0);
        }
    }

    public void yuvToHeif(IspRequest ispRequest) {
        nativeYuvToHeif(ispRequest);
    }

    public void yuvToJpeg(IspRequest ispRequest) {
        nativeYuvToJpeg(ispRequest);
    }

    public void yuvToYuv(IspRequest ispRequest) {
        nativeYuvToYuv(ispRequest);
    }
}
