package hc;

import A.N;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.HighSpeedVideoConfiguration;
import android.hardware.camera2.params.ReprocessFormatsMap;
import android.hardware.camera2.params.StreamConfiguration;
import android.hardware.camera2.params.StreamConfigurationDuration;
import android.util.Log;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: hc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2698a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CameraCharacteristics.Key<HighSpeedVideoConfiguration[]> f22412a = a("CONTROL_AVAILABLE_HIGH_SPEED_VIDEO_CONFIGURATIONS");
    public static final CameraCharacteristics.Key<StreamConfigurationDuration[]> b = a("SCALER_AVAILABLE_MIN_FRAME_DURATIONS");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CameraCharacteristics.Key<StreamConfigurationDuration[]> f22413c = a("SCALER_AVAILABLE_STALL_DURATIONS");
    public static final CameraCharacteristics.Key<StreamConfiguration[]> d = a("DEPTH_AVAILABLE_DEPTH_STREAM_CONFIGURATIONS");
    public static final CameraCharacteristics.Key<StreamConfigurationDuration[]> e = a("DEPTH_AVAILABLE_DEPTH_MIN_FRAME_DURATIONS");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CameraCharacteristics.Key<StreamConfigurationDuration[]> f22414f = a("DEPTH_AVAILABLE_DEPTH_STALL_DURATIONS");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CameraCharacteristics.Key<StreamConfiguration[]> f22415g = a("DEPTH_AVAILABLE_DYNAMIC_DEPTH_STREAM_CONFIGURATIONS");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final CameraCharacteristics.Key<StreamConfigurationDuration[]> f22416h = a("DEPTH_AVAILABLE_DYNAMIC_DEPTH_MIN_FRAME_DURATIONS");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final CameraCharacteristics.Key<StreamConfigurationDuration[]> f22417i = a("DEPTH_AVAILABLE_DYNAMIC_DEPTH_STALL_DURATIONS");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final CameraCharacteristics.Key<StreamConfiguration[]> f22418j = a("HEIC_AVAILABLE_HEIC_STREAM_CONFIGURATIONS");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final CameraCharacteristics.Key<StreamConfigurationDuration[]> f22419k = a("HEIC_AVAILABLE_HEIC_MIN_FRAME_DURATIONS");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final CameraCharacteristics.Key<StreamConfigurationDuration[]> f22420l = a("HEIC_AVAILABLE_HEIC_STALL_DURATIONS");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final CameraCharacteristics.Key<ReprocessFormatsMap> f22421m = a("SCALER_AVAILABLE_INPUT_OUTPUT_FORMATS_MAP");

    public static <T> CameraCharacteristics.Key<T> a(String str) {
        try {
            Field declaredField = CameraCharacteristics.class.getDeclaredField(str);
            if (declaredField == null) {
                Log.w("CameraCharacteristicsCompat", "Failed to get constant null field ".concat(str));
                return null;
            }
            declaredField.setAccessible(true);
            return (CameraCharacteristics.Key) declaredField.get(null);
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            StringBuilder sbI = N.i("Failed to get constant ", str, ": ");
            sbI.append(e2.getMessage());
            Log.w("CameraCharacteristicsCompat", sbI.toString());
            return null;
        }
    }
}
