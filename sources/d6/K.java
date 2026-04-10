package d6;

import A.S;
import android.annotation.SuppressLint;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.impl.CameraMetadataNative;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.log.LogC;

/* JADX INFO: loaded from: classes2.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f20871a;

    static {
        f20871a = (Wb.f.c("camera.vendortag.exception.enabled", false) || Log.isLoggable("VENDOR_TAG_NFE_RETHROW", 2)) ? 51966 : 47806;
    }

    public static void a(Exception exc, Object obj, int i10) throws IllegalArgumentException {
        if (i10 == 51966) {
            throw new IllegalArgumentException(exc);
        }
        if (i10 == 47806) {
            StringBuilder sb2 = new StringBuilder("VTNF: ");
            sb2.append(obj);
            sb2.append(", ");
            com.android.camera.log.Log.w("VendorTagHelper", S.h(exc, sb2), new Object[0]);
        }
    }

    @SuppressLint({"CaptureRequestSet"})
    public static <T> void b(@NonNull CaptureRequest.Builder builder, @NonNull CaptureRequest.Key<T> key, T t10, boolean z4) {
        try {
            LogC.v("VendorTagHelper", "setValue: key=" + key.getName() + ", value=" + t10, new Object[0]);
            builder.set(key, t10);
        } catch (Exception e) {
            a(e, key, z4 ? 51966 : f20871a);
        }
    }

    public static <T> void c(CaptureRequest.Builder builder, J<CaptureRequest.Key<T>> j10, T t10, boolean z4) {
        k(builder, j10, t10, z4 ? 51966 : f20871a);
    }

    public static <T> void d(CaptureRequest.Builder builder, J<CaptureRequest.Key<T>> j10, T t10) {
        k(builder, j10, t10, 57005);
    }

    public static <T> void e(CaptureRequest.Builder builder, J<CaptureRequest.Key<T>> j10, T t10) {
        k(builder, j10, t10, 47806);
    }

    public static void f(CameraMetadataNative cameraMetadataNative, J j10, Integer num) {
        try {
            cameraMetadataNative.set((CaptureRequest.Key) j10.a(), num);
        } catch (Exception e) {
            a(e, j10, 47806);
        }
    }

    @Nullable
    public static <T> T g(CameraCharacteristics cameraCharacteristics, J<CameraCharacteristics.Key<T>> j10, int i10) {
        try {
            return (T) cameraCharacteristics.get(j10.a());
        } catch (Exception e) {
            a(e, j10, i10);
            return null;
        }
    }

    @Nullable
    public static <T> T h(CaptureRequest.Builder builder, J<CaptureRequest.Key<T>> j10, int i10) {
        try {
            return (T) builder.get(j10.a());
        } catch (Exception e) {
            a(e, j10, i10);
            return null;
        }
    }

    @Nullable
    public static <T> T i(CaptureRequest captureRequest, J<CaptureRequest.Key<T>> j10, int i10) {
        try {
            return (T) captureRequest.get(j10.a());
        } catch (Exception e) {
            a(e, j10, i10);
            return null;
        }
    }

    @Nullable
    public static <T> T j(CaptureResult captureResult, J<CaptureResult.Key<T>> j10, int i10) {
        try {
            return (T) captureResult.get(j10.a());
        } catch (Exception e) {
            a(e, j10, i10);
            return null;
        }
    }

    @SuppressLint({"CaptureRequestSet"})
    public static <T> void k(CaptureRequest.Builder builder, J<CaptureRequest.Key<T>> j10, T t10, int i10) {
        try {
            LogC.v("VendorTagHelper", "trySetValue: key=" + j10.b() + ", value=" + t10, new Object[0]);
            builder.set(j10.a(), t10);
        } catch (Exception e) {
            a(e, j10, i10);
        }
    }
}
