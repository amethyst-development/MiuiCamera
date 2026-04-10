package r9;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.os.Parcelable;
import com.android.camera.log.Log;
import com.xiaomi.protocol.ICustomCaptureResult;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: r9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3230a {
    public static ICustomCaptureResult a(CaptureResult captureResult, String str) {
        Parcelable parcelableB = b(captureResult);
        Log.d("CameraDeviceUtil", "getCustomCaptureResult: resultCameraMetadataNative =" + parcelableB, new Object[0]);
        ICustomCaptureResult iCustomCaptureResult = null;
        try {
            Method method = CaptureRequest.class.getMethod("getNativeCopy", null);
            method.setAccessible(true);
            Parcelable parcelable = (Parcelable) method.invoke(captureResult.getRequest(), null);
            Log.d("CameraDeviceUtil", "getCustomCaptureResult: requestNativeMetadata =" + parcelable, new Object[0]);
            ICustomCaptureResult iCustomCaptureResult2 = new ICustomCaptureResult();
            try {
                iCustomCaptureResult2.setFrameNumber(captureResult.getFrameNumber());
                iCustomCaptureResult2.setRequest(captureResult.getRequest());
                iCustomCaptureResult2.setParcelRequest(parcelable);
                iCustomCaptureResult2.setSequenceId(captureResult.getSequenceId());
                iCustomCaptureResult2.setResults(parcelableB);
                iCustomCaptureResult2.setCaptureId(str);
                Long l8 = (Long) captureResult.get(CaptureResult.SENSOR_TIMESTAMP);
                if (l8 != null) {
                    iCustomCaptureResult2.setTimeStamp(l8.longValue());
                }
                Log.d("CameraDeviceUtil", "getCustomCaptureResult: " + iCustomCaptureResult2, new Object[0]);
                return iCustomCaptureResult2;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                e = e;
                iCustomCaptureResult = iCustomCaptureResult2;
                Log.e("CameraDeviceUtil", "getCustomCaptureResult: getCustomCaptureResult", e);
                return iCustomCaptureResult;
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            e = e2;
        }
    }

    public static Parcelable b(CaptureResult captureResult) {
        try {
            Method method = CaptureResult.class.getMethod("getNativeCopy", null);
            method.setAccessible(true);
            return (Parcelable) method.invoke(captureResult, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            Log.e("CameraDeviceUtil", e.getMessage(), new Object[0]);
            return null;
        }
    }
}
