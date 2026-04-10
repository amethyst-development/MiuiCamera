package com.xiaomi.protocol;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class ICustomCaptureResult implements Parcelable {
    private static final String CAPTURE_RESULT_EXTRA_CLASS = "android.hardware.camera2.impl.CaptureResultExtras";
    public static final Parcelable.Creator<ICustomCaptureResult> CREATOR = new Parcelable.Creator<ICustomCaptureResult>() { // from class: com.xiaomi.protocol.ICustomCaptureResult.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ICustomCaptureResult createFromParcel(Parcel parcel) {
            return new ICustomCaptureResult(parcel);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: newArray(I)[Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ICustomCaptureResult[] newArray(int i10) {
            return new ICustomCaptureResult[i10];
        }
    };
    private static final String PHYSICAL_CAPTURE_RESULT_CLASS = "android.hardware.camera2.impl.PhysicalCaptureResultInfo";
    private static final String TAG = "ICustomCaptureResult";
    private String mCaptureId;
    private long mFrameNumber;
    private Parcelable mMainPhysicalResult;
    private Parcelable mParcelRequest;
    private CaptureRequest mRequest;
    private Parcelable mResults;
    private int mSequenceId;
    private int mSessionId;
    private Parcelable mSubPhysicalResult;
    private long mTimestamp;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ICustomCaptureResult() {
    }

    public static Object getCameraMetaDataCopy(Object obj) {
        try {
            Class<?> cls = Class.forName("android.hardware.camera2.impl.CameraMetadataNative");
            return cls.getDeclaredConstructor(cls).newInstance(obj);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            Log.e(TAG, "getCameraMetaDataCopy: failed", e);
            return null;
        }
    }

    private static String retrieveLogicalCameraId(CaptureRequest captureRequest) {
        try {
            Method method = CaptureRequest.class.getMethod("getLogicalCameraId", null);
            if (method == null) {
                return "none";
            }
            method.setAccessible(true);
            Object objInvoke = method.invoke(captureRequest, null);
            return objInvoke != null ? (String) objInvoke : "none";
        } catch (IllegalAccessException unused) {
            Log.w(TAG, "Cannot access the method");
            return "none";
        } catch (NoSuchMethodException unused2) {
            Log.w(TAG, "Failed to get method");
            return "none";
        } catch (InvocationTargetException unused3) {
            Log.w(TAG, "Failed to invoke the method.");
            return "none";
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static TotalCaptureResult toTotalCaptureResult(ICustomCaptureResult iCustomCaptureResult, int i10) {
        return toTotalCaptureResult(iCustomCaptureResult, i10, false);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCaptureId() {
        return this.mCaptureId;
    }

    public long getFrameNumber() {
        return this.mFrameNumber;
    }

    public Parcelable getMainPhysicalResult() {
        return this.mMainPhysicalResult;
    }

    public Parcelable getParcelRequest() {
        return this.mParcelRequest;
    }

    public CaptureRequest getRequest() {
        return this.mRequest;
    }

    public Parcelable getResults() {
        return this.mResults;
    }

    public int getSequenceId() {
        return this.mSequenceId;
    }

    public int getSessionId() {
        return this.mSessionId;
    }

    public Parcelable getSubPhysicalResult() {
        return this.mSubPhysicalResult;
    }

    public long getTimeStamp() {
        return this.mTimestamp;
    }

    public void setCaptureId(String str) {
        this.mCaptureId = str;
    }

    public void setFrameNumber(long j10) {
        this.mFrameNumber = j10;
    }

    public void setMainPhysicalResult(Parcelable parcelable) {
        this.mMainPhysicalResult = parcelable;
    }

    public void setParcelRequest(Parcelable parcelable) {
        this.mParcelRequest = parcelable;
    }

    public void setRequest(CaptureRequest captureRequest) {
        this.mRequest = captureRequest;
    }

    public void setResults(Parcelable parcelable) {
        this.mResults = parcelable;
    }

    public void setSequenceId(int i10) {
        this.mSequenceId = i10;
    }

    public void setSessionId(int i10) {
        this.mSessionId = i10;
    }

    public void setSubPhysicalResult(Parcelable parcelable) {
        this.mSubPhysicalResult = parcelable;
    }

    public void setTimeStamp(long j10) {
        this.mTimestamp = j10;
    }

    public String toString() {
        return "ICustomCaptureResult{mSessionId=" + this.mSessionId + ", mSequenceId=" + this.mSequenceId + ", mFrameNumber=" + this.mFrameNumber + ", mResults=" + this.mResults + ", mRequest=" + this.mRequest + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.mSessionId);
        parcel.writeInt(this.mSequenceId);
        parcel.writeLong(this.mFrameNumber);
        parcel.writeLong(this.mTimestamp);
        parcel.writeString(this.mCaptureId);
        parcel.writeParcelable(this.mResults, i10);
        parcel.writeParcelable(this.mRequest, i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ICustomCaptureResult(int i10, int i11, long j10, Parcelable parcelable, CaptureRequest captureRequest) {
        this.mSessionId = i10;
        this.mSequenceId = i11;
        this.mFrameNumber = j10;
        this.mResults = parcelable;
        this.mRequest = captureRequest;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static TotalCaptureResult toTotalCaptureResult(ICustomCaptureResult iCustomCaptureResult, int i10, boolean z4) {
        Constructor<?> declaredConstructor;
        Object objNewInstance;
        Parcelable results;
        try {
            int sequenceId = iCustomCaptureResult.getSequenceId();
            long frameNumber = iCustomCaptureResult.getFrameNumber();
            String str = TAG;
            StringBuilder sb2 = new StringBuilder("toTotalCaptureResult: ");
            sb2.append(i10);
            sb2.append("|");
            sb2.append(sequenceId);
            sb2.append("|");
            sb2.append(frameNumber);
            sb2.append(", sdk int ");
            int i11 = Build.VERSION.SDK_INT;
            sb2.append(i11);
            sb2.append(" preview sdk int ");
            int i12 = Build.VERSION.PREVIEW_SDK_INT;
            sb2.append(i12);
            Log.d(str, sb2.toString());
            Class<?> cls = Class.forName(CAPTURE_RESULT_EXTRA_CLASS);
            if (i11 > 33 || (i11 == 33 && i12 > 0)) {
                Class cls2 = Integer.TYPE;
                Class cls3 = Long.TYPE;
                declaredConstructor = cls.getDeclaredConstructor(cls2, cls2, cls2, cls2, cls3, cls2, cls2, String.class, cls3, cls3, cls3, Boolean.TYPE, cls3);
                objNewInstance = declaredConstructor.newInstance(Integer.valueOf(sequenceId), 0, 0, 0, Long.valueOf(frameNumber), 0, 0, null, -1, -1, -1, Boolean.FALSE, -1);
            } else if (i11 >= 30) {
                try {
                    Class cls4 = Integer.TYPE;
                    Class cls5 = Long.TYPE;
                    declaredConstructor = cls.getDeclaredConstructor(cls4, cls4, cls4, cls4, cls5, cls4, cls4, String.class, cls5, cls5, cls5);
                    objNewInstance = declaredConstructor.newInstance(Integer.valueOf(sequenceId), 0, 0, 0, Long.valueOf(frameNumber), 0, 0, null, -1, -1, -1);
                } catch (Exception unused) {
                    Log.d(TAG, "could not reflect constructor with more params, try anthor");
                    Class cls6 = Integer.TYPE;
                    declaredConstructor = cls.getDeclaredConstructor(cls6, cls6, cls6, cls6, Long.TYPE, cls6, cls6, String.class);
                    objNewInstance = declaredConstructor.newInstance(Integer.valueOf(sequenceId), 0, 0, 0, Long.valueOf(frameNumber), 0, 0, null);
                }
            } else {
                Class cls7 = Integer.TYPE;
                declaredConstructor = cls.getDeclaredConstructor(cls7, cls7, cls7, cls7, Long.TYPE, cls7, cls7, String.class);
                objNewInstance = declaredConstructor.newInstance(Integer.valueOf(sequenceId), 0, 0, 0, Long.valueOf(frameNumber), 0, 0, null);
            }
            Object obj = objNewInstance;
            Constructor<?>[] declaredConstructors = TotalCaptureResult.class.getDeclaredConstructors();
            int length = declaredConstructors.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length) {
                    break;
                }
                Constructor<?> constructor = declaredConstructors[i13];
                if (constructor.getParameters().length > 2) {
                    declaredConstructor = constructor;
                    break;
                }
                i13++;
            }
            if (z4) {
                String str2 = TAG;
                Log.d(str2, "prefer physical meta");
                results = iCustomCaptureResult.getMainPhysicalResult();
                if (results == null) {
                    Log.d(str2, "no physical meta, use logical");
                    results = iCustomCaptureResult.getResults();
                }
            } else {
                results = iCustomCaptureResult.getResults();
            }
            Object cameraMetaDataCopy = getCameraMetaDataCopy(results);
            if (cameraMetaDataCopy == null) {
                Log.e(TAG, "null native metadata", new RuntimeException());
                return null;
            }
            if (Build.VERSION.SDK_INT > 30) {
                Object objNewInstance2 = Array.newInstance(Class.forName(PHYSICAL_CAPTURE_RESULT_CLASS), 0);
                CaptureRequest request = iCustomCaptureResult.getRequest();
                String strRetrieveLogicalCameraId = retrieveLogicalCameraId(request);
                Log.d(TAG, "logicalCameraId is " + strRetrieveLogicalCameraId);
                return (TotalCaptureResult) declaredConstructor.newInstance(strRetrieveLogicalCameraId, cameraMetaDataCopy, request, Integer.valueOf(sequenceId), Long.valueOf(frameNumber), null, Integer.valueOf(i10), objNewInstance2);
            }
            Object objNewInstance3 = Array.newInstance(Class.forName(PHYSICAL_CAPTURE_RESULT_CLASS), 0);
            try {
                return (TotalCaptureResult) declaredConstructor.newInstance(cameraMetaDataCopy, iCustomCaptureResult.getRequest(), obj, null, Integer.valueOf(i10), objNewInstance3);
            } catch (IllegalArgumentException unused2) {
                CaptureRequest request2 = iCustomCaptureResult.getRequest();
                String strRetrieveLogicalCameraId2 = retrieveLogicalCameraId(request2);
                Log.d(TAG, "Still sdk 30: logicalCameraId is " + strRetrieveLogicalCameraId2);
                return (TotalCaptureResult) declaredConstructor.newInstance(strRetrieveLogicalCameraId2, cameraMetaDataCopy, request2, Integer.valueOf(sequenceId), Long.valueOf(frameNumber), null, Integer.valueOf(i10), objNewInstance3);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "null capture result!", new RuntimeException());
            return null;
        }
    }

    public ICustomCaptureResult(int i10, int i11, long j10, Parcelable parcelable, Parcelable parcelable2) {
        this.mSessionId = i10;
        this.mSequenceId = i11;
        this.mFrameNumber = j10;
        this.mResults = parcelable;
        this.mParcelRequest = parcelable2;
    }

    public ICustomCaptureResult(Parcel parcel) {
        this.mSessionId = parcel.readInt();
        this.mSequenceId = parcel.readInt();
        this.mFrameNumber = parcel.readLong();
        this.mTimestamp = parcel.readLong();
        this.mCaptureId = parcel.readString();
        this.mResults = parcel.readParcelable(Parcelable.class.getClassLoader());
        this.mRequest = (CaptureRequest) parcel.readParcelable(Parcelable.class.getClassLoader());
    }
}
