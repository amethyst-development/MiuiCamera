package Ka;

import A.P;
import android.hardware.SensorEvent;
import androidx.annotation.NonNull;
import com.android.camera.module.J;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f4340l = Wb.f.c("camera.preview.debug.liveShot.shakeDetect", false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f4341m = Wb.f.d("persist.vendor.camera.miaihighlight.accel", 10.0f);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final float f4342n = Wb.f.d("persist.vendor.camera.miaihighlight.gyro", 0.25f);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final float f4343o = Wb.f.d("persist.vendor.camera.miaihighlight.gyroshake", 1.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f4344a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f4345c;
    public boolean d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c[] f4347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float[][] f4348h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4349i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f4350j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public WeakReference<J> f4351k;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final float f4352c = Wb.f.d("camera.debug.accel.abnormal.threshold", 150.0f);
        public static final int d = Wb.f.e("camera.debug.accel.restore.count", 10);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f4353a;
        public int b;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4354a;
        public c[] b;

        @NonNull
        public final String toString() {
            Locale locale = Locale.ENGLISH;
            return P.e(this.f4354a, "position=", ", capacity=20, array: ", Arrays.toString(this.b));
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f4355a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f4356c;
        public float d;

        public c(SensorEvent sensorEvent) {
            this.f4355a = sensorEvent.timestamp;
            float[] fArr = sensorEvent.values;
            this.b = fArr[0];
            this.f4356c = fArr[1];
            this.d = fArr[2];
        }

        @NonNull
        public final String toString() {
            return String.format(Locale.ENGLISH, "[x,y,z]=[%.2f, %.2f, %.2f], ts=%d", Float.valueOf(this.b), Float.valueOf(this.f4356c), Float.valueOf(this.d), Long.valueOf(this.f4355a));
        }
    }
}
