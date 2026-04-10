package com.android.camera;

import A.C0594m2;
import A.C0644w3;
import A.O;
import A.S;
import A.X;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogUtil;
import com.xiaomi.camera.basic.Global;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import miuix.appcompat.app.AppCompatActivity;
import org.apache.poi.hssf.record.BOFRecord;

/* JADX INFO: loaded from: classes.dex */
public class SensorStateManager implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final boolean f12673s0 = LogUtil.isDebugOsBuild();

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final double f12674t0 = Wb.f.e("camera_stable_threshold", 9) / 10.0f;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final double f12675u0 = Wb.f.e("camera_moving_threshold", 15) / 10.0f;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final int f12676v0 = Wb.f.e("capture_degree", 45);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f12677V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f12678W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f12679Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f12680Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public p f12682a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float[] f12683b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12684c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float[] f12685c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f12686d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final HashSet f12687e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public volatile boolean f12689f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SensorManager f12690g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final d f12691g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Sensor f12692h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final e f12693h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Sensor f12694i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final f f12695i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Sensor f12696j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final g f12697j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public n f12698k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final h f12699k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Handler f12700l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final i f12701l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HandlerThread f12702m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final j f12703m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public SparseArray<SensorEventListener> f12704n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final k f12705n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SparseArray<Sensor> f12706o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final l f12707o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final a f12709p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final double[] f12710q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final b f12711q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12712r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final c f12713r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f12714s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f12715t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f12716u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f12717w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f12718x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12719y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12681a = "SensorSM@" + hashCode();
    public float b = -1.0f;
    public boolean d = false;
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12688f = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double f12708p = 0.0d;

    public class a implements SensorEventListener {
        public a() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            Iterator it = SensorStateManager.this.f12687e0.iterator();
            while (it.hasNext()) {
                ((m) it.next()).a((int) sensorEvent.values[0]);
            }
        }
    }

    public class b implements SensorEventListener {
        public b() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            Iterator it = SensorStateManager.this.f12687e0.iterator();
            while (it.hasNext()) {
                ((m) it.next()).b((int) sensorEvent.values[0]);
            }
        }
    }

    public class c implements SensorEventListener {
        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
        }
    }

    public class d implements SensorEventListener {
        public d() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            p pVarB;
            boolean z4 = SensorStateManager.f12673s0;
            SensorStateManager sensorStateManager = SensorStateManager.this;
            p pVarB2 = sensorStateManager.b();
            if (pVarB2 == null || !pVarB2.c()) {
                return;
            }
            long jAbs = Math.abs(sensorEvent.timestamp - sensorStateManager.f12715t);
            if (sensorStateManager.f12686d0 || jAbs >= 100000000) {
                if (sensorStateManager.f12715t == 0 || jAbs > 1000000000) {
                    sensorStateManager.f12715t = sensorEvent.timestamp;
                    return;
                }
                float f10 = jAbs * 1.0E-9f;
                float[] fArr = sensorEvent.values;
                float f11 = fArr[0];
                float f12 = fArr[1];
                float f13 = fArr[2];
                double dSqrt = Math.sqrt((f13 * f13) + (f12 * f12) + (f11 * f11));
                sensorStateManager.f12715t = sensorEvent.timestamp;
                if (SensorStateManager.f12675u0 < dSqrt) {
                    sensorStateManager.b();
                }
                int i10 = sensorStateManager.f12712r + 1;
                sensorStateManager.f12712r = i10;
                double[] dArr = sensorStateManager.f12710q;
                int length = i10 % dArr.length;
                sensorStateManager.f12712r = length;
                dArr[length] = dSqrt;
                if (sensorStateManager.f12686d0 || dSqrt >= 0.05000000074505806d) {
                    double d = (dSqrt * ((double) f10)) + sensorStateManager.f12708p;
                    sensorStateManager.f12708p = d;
                    if (d > 1.0471975511965976d) {
                        sensorStateManager.f12708p = 0.0d;
                        if (sensorStateManager.f12716u && (pVarB = sensorStateManager.b()) != null) {
                            pVarB.a(10000.0d);
                        }
                    }
                    if (pVarB2.c()) {
                        pVarB2.onSensorChanged(sensorEvent);
                    }
                }
            }
        }
    }

    public class e implements SensorEventListener {
        public e() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            p pVarB;
            boolean z4 = SensorStateManager.f12673s0;
            SensorStateManager sensorStateManager = SensorStateManager.this;
            p pVarB2 = sensorStateManager.b();
            if (pVarB2 == null || !pVarB2.c()) {
                return;
            }
            long jAbs = Math.abs(sensorEvent.timestamp - sensorStateManager.f12714s);
            if (jAbs < 100000000) {
                return;
            }
            if (sensorStateManager.f12714s == 0 || jAbs > 1000000000) {
                sensorStateManager.f12714s = sensorEvent.timestamp;
                return;
            }
            float[] fArr = sensorEvent.values;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[2];
            double dSqrt = Math.sqrt((f12 * f12) + (f11 * f11) + (f10 * f10));
            sensorStateManager.f12714s = sensorEvent.timestamp;
            if (dSqrt > 0.8999999761581421d && sensorStateManager.f12716u && (pVarB = sensorStateManager.b()) != null) {
                pVarB.a(dSqrt);
            }
            if (pVarB2.c()) {
                pVarB2.onSensorChanged(sensorEvent);
            }
        }
    }

    public class f implements SensorEventListener {
        public f() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        @JacocoForceIgnore
        public final void onSensorChanged(SensorEvent sensorEvent) {
            p pVarB;
            SensorStateManager sensorStateManager = SensorStateManager.this;
            if ((sensorStateManager.f12718x || sensorStateManager.f12717w) && (pVarB = sensorStateManager.b()) != null) {
                StringBuilder sb2 = new StringBuilder("OrientationSensorEvent sensor.type=");
                sb2.append(sensorEvent.sensor.getType());
                sb2.append(", values=");
                LogC.v(sensorStateManager.f12681a, O.d(sb2, sensorEvent.values), new Object[0]);
                if (sensorEvent.sensor.getType() == 3) {
                    float[] fArr = sensorEvent.values;
                    float f10 = fArr[1];
                    float f11 = fArr[2];
                    if (f10 != 0.0f || f11 != 0.0f) {
                        pVarB.e(f10, f11);
                    }
                    SensorStateManager.a(sensorStateManager, f10, f11);
                    return;
                }
                if (sensorEvent.sensor.getType() == 1) {
                    sensorStateManager.f12683b0 = sensorEvent.values;
                }
                if (sensorEvent.sensor.getType() == 2) {
                    sensorStateManager.f12685c0 = sensorEvent.values;
                }
                float[] fArr2 = new float[3];
                float[] fArr3 = new float[9];
                SensorManager.getRotationMatrix(fArr3, null, sensorStateManager.f12683b0, sensorStateManager.f12685c0);
                SensorManager.getOrientation(fArr3, fArr2);
                fArr2[1] = (float) Math.toDegrees(fArr2[1]);
                float degrees = (float) Math.toDegrees(fArr2[2]);
                fArr2[2] = degrees;
                float f12 = fArr2[1];
                if (f12 != 0.0f || degrees != 0.0f) {
                    pVarB.e(f12, degrees);
                }
                if (pVarB.c()) {
                    pVarB.onSensorChanged(sensorEvent);
                }
                SensorStateManager.a(sensorStateManager, fArr2[1], fArr2[2]);
            }
        }
    }

    public class g implements SensorEventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float[] f12725a = new float[3];
        public final float[] b = new float[3];

        public g() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i10) {
            C0594m2.k(i10, "onAccuracyChanged accuracy=", SensorStateManager.this.f12681a);
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            float fRound;
            p pVarB;
            boolean z4 = SensorStateManager.f12673s0;
            SensorStateManager sensorStateManager = SensorStateManager.this;
            p pVarB2 = sensorStateManager.b();
            if (pVarB2 == null) {
                return;
            }
            float[] fArr = this.f12725a;
            float f10 = fArr[0] * 0.8f;
            float[] fArr2 = sensorEvent.values;
            float f11 = (fArr2[0] * 0.19999999f) + f10;
            fArr[0] = f11;
            float f12 = (fArr2[1] * 0.19999999f) + (fArr[1] * 0.8f);
            fArr[1] = f12;
            float f13 = (fArr2[2] * 0.19999999f) + (fArr[2] * 0.8f);
            fArr[2] = f13;
            float[] fArr3 = this.b;
            fArr3[0] = (f11 * 0.3f) + (fArr3[0] * 0.7f);
            fArr3[1] = (f12 * 0.3f) + (fArr3[1] * 0.7f);
            fArr3[2] = (f13 * 0.3f) + (fArr3[2] * 0.7f);
            String str = sensorStateManager.f12681a;
            LogC.v(str, "finalFilter=" + fArr3[0] + " " + fArr3[1] + " " + fArr3[2] + " event.values=" + sensorEvent.values[0] + " " + sensorEvent.values[1] + " " + sensorEvent.values[2], new Object[0]);
            float f14 = -fArr3[0];
            float f15 = -fArr3[1];
            float f16 = -fArr3[2];
            float f17 = (f15 * f15) + (f14 * f14);
            if (Math.abs(f14) > 150.0f || Math.abs(f15) > 150.0f || Math.abs(f16) > 150.0f) {
                pVarB2.f(-1);
            } else {
                pVarB2.f(0);
            }
            if (f17 * 4.0f >= f16 * f16) {
                fRound = 90 - Math.round(((float) Math.atan2(-f15, f14)) * 57.29578f);
                while (fRound >= 360.0f) {
                    fRound -= 360.0f;
                }
                while (fRound < 0.0f) {
                    fRound += 360.0f;
                }
            } else {
                fRound = -1.0f;
            }
            float f18 = sensorStateManager.b;
            if (fRound != f18) {
                if (Math.abs(f18 - fRound) > 3.0f) {
                    for (int i10 = 0; i10 < fArr.length; i10++) {
                        fArr[i10] = 0.0f;
                        fArr3[i10] = 0.0f;
                    }
                }
                sensorStateManager.b = fRound;
                LogC.v(str, "SensorEventListenerImpl TYPE_ACCELEROMETER mOrientation=" + sensorStateManager.b + " mIsLyingForGradienter=" + sensorStateManager.d, new Object[0]);
                pVarB2.d(sensorStateManager.b, sensorStateManager.d);
            }
            if (pVarB2.c()) {
                pVarB2.onSensorChanged(sensorEvent);
            }
            if ((Math.abs(sensorEvent.values[0] - fArr3[0]) > 0.5d || Math.abs(sensorEvent.values[1] - fArr3[1]) > 0.5d || Math.abs(sensorEvent.values[2] - fArr3[2]) > 0.5d) && sensorStateManager.f12716u && (pVarB = sensorStateManager.b()) != null) {
                pVarB.a(0.5d);
            }
        }
    }

    public class h implements SensorEventListener {
        public h() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            float[] fArr;
            boolean z4 = SensorStateManager.f12673s0;
            p pVarB = SensorStateManager.this.b();
            if (pVarB == null || !pVarB.c() || (fArr = sensorEvent.values) == null || fArr.length < 4) {
                return;
            }
            float[] fArr2 = new float[9];
            SensorManager.getRotationMatrixFromVector(fArr2, fArr);
            pVarB.b(fArr2);
        }
    }

    public class i implements SensorEventListener {
        public i() {
        }

        @Override // android.hardware.SensorEventListener
        @JacocoForceIgnore
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        @JacocoForceIgnore
        public final void onSensorChanged(SensorEvent sensorEvent) {
            boolean z4 = SensorStateManager.f12673s0;
            p pVarB = SensorStateManager.this.b();
            if (pVarB == null || !pVarB.c()) {
                return;
            }
            pVarB.onSensorChanged(sensorEvent);
        }
    }

    public class j implements SensorEventListener {
        public j() {
        }

        @Override // android.hardware.SensorEventListener
        @JacocoForceIgnore
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        @JacocoForceIgnore
        public final void onSensorChanged(SensorEvent sensorEvent) {
            boolean z4 = SensorStateManager.f12673s0;
            p pVarB = SensorStateManager.this.b();
            if (pVarB == null || !pVarB.c()) {
                return;
            }
            pVarB.onSensorChanged(sensorEvent);
        }
    }

    public class k implements SensorEventListener {
        public k() {
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            boolean z4 = SensorStateManager.f12673s0;
            p pVarB = SensorStateManager.this.b();
            if (pVarB == null || !pVarB.c()) {
                return;
            }
            pVarB.onSensorChanged(sensorEvent);
        }
    }

    public class l implements SensorEventListener {
        public l() {
        }

        @Override // android.hardware.SensorEventListener
        @JacocoForceIgnore
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        @JacocoForceIgnore
        public final void onSensorChanged(SensorEvent sensorEvent) {
            boolean z4 = SensorStateManager.f12673s0;
            p pVarB = SensorStateManager.this.b();
            if (pVarB == null || !pVarB.c()) {
                return;
            }
            pVarB.onSensorChanged(sensorEvent);
        }
    }

    public interface m {
        default void a(int i10) {
        }

        default void b(int i10) {
        }
    }

    public class n extends Handler {
        public n(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 2) {
                return;
            }
            int i10 = message.arg1;
            boolean z4 = message.arg2 == 1;
            boolean z7 = SensorStateManager.f12673s0;
            SensorStateManager.this.p(i10, z4);
        }
    }

    public static class o implements p {
        @Override // com.android.camera.SensorStateManager.p
        public void a(double d) {
        }

        @Override // com.android.camera.SensorStateManager.p
        public void d(float f10, boolean z4) {
        }

        @Override // com.android.camera.SensorStateManager.p
        public void e(float f10, float f11) {
        }

        @Override // com.android.camera.SensorStateManager.p
        public void onSensorChanged(SensorEvent sensorEvent) {
        }
    }

    public interface p {
        void a(double d);

        default void b(float[] fArr) {
        }

        boolean c();

        void d(float f10, boolean z4);

        void e(float f10, float f11);

        default void f(int i10) {
        }

        @JacocoForceIgnore
        default void g(boolean z4) {
        }

        void onSensorChanged(SensorEvent sensorEvent);
    }

    public SensorStateManager(AppCompatActivity appCompatActivity) {
        double d10 = f12674t0;
        this.f12710q = new double[]{d10, d10, d10, d10, d10};
        this.f12712r = -1;
        this.f12714s = 0L;
        this.f12715t = 0L;
        this.f12683b0 = new float[3];
        this.f12685c0 = new float[3];
        this.f12687e0 = new HashSet();
        this.f12691g0 = new d();
        this.f12693h0 = new e();
        this.f12695i0 = new f();
        this.f12697j0 = new g();
        this.f12699k0 = new h();
        this.f12701l0 = new i();
        this.f12703m0 = new j();
        this.f12705n0 = new k();
        this.f12707o0 = new l();
        this.f12709p0 = new a();
        this.f12711q0 = new b();
        this.f12713r0 = new c();
        appCompatActivity.getLifecycle().addObserver(this);
    }

    public static void a(SensorStateManager sensorStateManager, float f10, float f11) {
        int i10;
        p pVarB = sensorStateManager.b();
        String str = sensorStateManager.f12681a;
        if (pVarB == null) {
            Log.w(str, "Null SensorStateListener", new Object[0]);
            return;
        }
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if (sensorStateManager.f12718x) {
            boolean z4 = sensorStateManager.e;
            int i11 = z4 ? 5 : 0;
            int i12 = i11 + 10;
            int i13 = 170 - i11;
            float f12 = i12;
            boolean z7 = (fAbs <= f12 || fAbs >= ((float) i13)) && (fAbs2 <= f12 || fAbs2 >= ((float) i13));
            if (z7 != z4) {
                sensorStateManager.e = z7;
                Log.i(str, "SensorEventListenerImpl TYPE_ORIENTATION mIsLyingForLie=" + sensorStateManager.e, new Object[0]);
                pVarB.g(sensorStateManager.e);
            }
        }
        if (sensorStateManager.f12717w) {
            boolean z10 = sensorStateManager.d;
            int i14 = z10 ? 5 : 0;
            int i15 = i14 + 26;
            int i16 = 153 - i14;
            float f13 = i15;
            boolean z11 = (fAbs <= f13 || fAbs >= ((float) i16)) && (fAbs2 <= f13 || fAbs2 >= ((float) i16));
            if (z11 != z10) {
                sensorStateManager.d = z11;
                Log.i(str, "SensorEventListenerImpl TYPE_ORIENTATION mIsLyingForGradienter=" + sensorStateManager.d + " mOrientation=" + sensorStateManager.b, new Object[0]);
                pVarB.d(sensorStateManager.b, sensorStateManager.d);
            }
        }
        if (Math.abs(fAbs2 - 90.0f) >= f12676v0) {
            if (sensorStateManager.f12688f != 0) {
                sensorStateManager.f12688f = 0;
                sensorStateManager.b();
                return;
            }
            return;
        }
        if (sensorStateManager.f12696j != null) {
            i10 = f11 >= 0.0f ? 2 : 1;
            if (sensorStateManager.f12688f != i10) {
                sensorStateManager.f12688f = i10;
                sensorStateManager.b();
                return;
            }
            return;
        }
        i10 = f11 <= 0.0f ? 2 : 1;
        if (sensorStateManager.f12688f != i10) {
            sensorStateManager.f12688f = i10;
            sensorStateManager.b();
        }
    }

    public final synchronized p b() {
        return this.f12682a0;
    }

    @RequiresApi(api = 30)
    public final void c(Looper looper) {
        if (d()) {
            return;
        }
        SensorManager sensorManager = (SensorManager) Global.getContext().getSystemService("sensor");
        this.f12690g = sensorManager;
        this.f12694i = sensorManager.getDefaultSensor(4);
        this.f12692h = this.f12690g.getDefaultSensor(10);
        Sensor defaultSensor = this.f12690g.getDefaultSensor(1);
        this.f12696j = this.f12690g.getDefaultSensor(3);
        Sensor defaultSensor2 = this.f12690g.getDefaultSensor(1);
        Sensor defaultSensor3 = this.f12690g.getDefaultSensor(2);
        Sensor defaultSensor4 = this.f12690g.getDefaultSensor(11);
        Sensor defaultSensor5 = this.f12690g.getDefaultSensor(9);
        Sensor defaultSensor6 = this.f12690g.getDefaultSensor(15);
        Sensor defaultSensor7 = this.f12690g.getDefaultSensor(16);
        Sensor defaultSensor8 = this.f12690g.getDefaultSensor(14);
        this.f12690g.getDefaultSensor(33171055);
        Sensor defaultSensor9 = this.f12690g.getDefaultSensor(36);
        Sensor defaultSensor10 = this.f12690g.getDefaultSensor(268369921);
        Sensor defaultSensor11 = this.f12690g.getDefaultSensor(27);
        this.f12698k = new n(looper);
        SparseArray<SensorEventListener> sparseArray = new SparseArray<>();
        this.f12704n = sparseArray;
        sparseArray.put(2, this.f12691g0);
        this.f12704n.put(1, this.f12693h0);
        Sensor sensor = this.f12696j;
        f fVar = this.f12695i0;
        if (sensor == null) {
            this.f12704n.put(1024, fVar);
            this.f12704n.put(512, fVar);
        } else {
            this.f12704n.put(4, fVar);
        }
        this.f12704n.put(8, this.f12697j0);
        this.f12704n.put(16, this.f12699k0);
        this.f12704n.put(32, this.f12701l0);
        this.f12704n.put(64, this.f12703m0);
        this.f12704n.put(128, this.f12705n0);
        if (defaultSensor8 != null) {
            this.f12704n.put(256, this.f12707o0);
        }
        this.f12704n.put(2048, this.f12709p0);
        this.f12704n.put(4096, this.f12713r0);
        this.f12704n.put(8192, this.f12711q0);
        SparseArray<Sensor> sparseArray2 = new SparseArray<>();
        this.f12706o = sparseArray2;
        sparseArray2.put(2, this.f12694i);
        this.f12706o.put(1, this.f12692h);
        Sensor sensor2 = this.f12696j;
        if (sensor2 == null) {
            this.f12706o.put(1024, defaultSensor3);
            this.f12706o.put(512, defaultSensor2);
        } else {
            this.f12706o.put(4, sensor2);
        }
        this.f12706o.put(8, defaultSensor);
        this.f12706o.put(16, defaultSensor4);
        this.f12706o.put(32, defaultSensor5);
        this.f12706o.put(64, defaultSensor6);
        this.f12706o.put(128, defaultSensor7);
        if (defaultSensor8 != null) {
            this.f12706o.put(256, defaultSensor8);
        }
        this.f12706o.put(2048, defaultSensor9);
        this.f12706o.put(4096, defaultSensor10);
        this.f12706o.put(8192, defaultSensor11);
        this.f12684c = 30000;
        HandlerThread handlerThread = new HandlerThread("SensorListenerThread");
        this.f12702m = handlerThread;
        handlerThread.start();
        this.f12700l = new Handler(this.f12702m.getLooper());
        f();
    }

    public final boolean d() {
        SparseArray<Sensor> sparseArray = this.f12706o;
        return sparseArray != null && sparseArray.size() > 0;
    }

    public final void e() {
        if (!d()) {
            Log.e(this.f12681a, "reset fail cause not init", new Object[0]);
            return;
        }
        int i10 = this.f12680Z;
        if (i10 != 0) {
            o(i10);
        }
        this.f12687e0.clear();
        this.f12698k.removeCallbacksAndMessages(null);
        Handler handler = this.f12700l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f12700l = null;
        }
        HandlerThread handlerThread = this.f12702m;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f12702m = null;
        }
        this.f12689f0 = false;
    }

    public final void f() {
        int i10;
        if (!d()) {
            Log.e(this.f12681a, "register fail cause not init", new Object[0]);
            return;
        }
        if (!this.f12689f0) {
            Log.w(this.f12681a, "register fail because activity is not alive.", new Object[0]);
            return;
        }
        if (this.f12716u) {
            Sensor sensor = this.f12692h;
            i10 = (sensor == null && this.f12694i == null) ? 8 : (sensor == null || this.f12694i != null) ? 3 : 9;
        } else {
            i10 = 0;
        }
        if (this.f12717w) {
            i10 = i10 | 8 | (this.f12696j == null ? 1536 : 4);
        }
        if (this.f12718x) {
            i10 |= this.f12696j == null ? 1536 : 4;
        }
        if (this.f12719y) {
            i10 |= 16;
        }
        if (this.f12677V) {
            i10 |= 2;
        }
        if (this.f12679Y) {
            i10 |= 14336;
        }
        g(i10, false);
    }

    public final void g(int i10, boolean z4) {
        HandlerThread handlerThread;
        if (!d()) {
            Log.e(this.f12681a, "register fail cause not init", new Object[0]);
            return;
        }
        if (!this.f12689f0) {
            Log.w(this.f12681a, "register fail because activity is not alive.", new Object[0]);
            return;
        }
        int i11 = i10 & 16383;
        if ((this.f12680Z & i11) == i11) {
            Log.e(this.f12681a, C0644w3.i("mSensorRegistered has contain sensorList: ", i10), new Object[0]);
            return;
        }
        if (this.f12716u) {
            Sensor sensor = this.f12692h;
            i11 = (sensor == null && this.f12694i == null) ? i11 | 8 : (sensor == null || this.f12694i != null) ? i11 | 3 : i11 | 9;
            this.f12698k.removeMessages(2);
        }
        int i12 = this.f12680Z;
        int i13 = (~i12) & i11;
        if (i13 == 0) {
            Log.w(this.f12681a, "register fail, no sensor need register, mSensorRegistered = %d, registerList = %d", Integer.valueOf(i12), Integer.valueOf(i11));
            return;
        }
        if (f12673s0) {
            Log.d(this.f12681a, S.g(3, Mf.f.g(i13, "register ", ", ")), new Object[0]);
        }
        for (int i14 = 0; i14 < 14; i14++) {
            int i15 = 1 << i14;
            if ((i13 & i15) == i15) {
                Sensor sensor2 = this.f12706o.get(i15);
                if (sensor2 == null) {
                    Log.w(this.f12681a, "register fail, device does not have this sensor, sensorKey = %d,", Integer.valueOf(i15));
                } else {
                    if (i15 == 2) {
                        this.f12686d0 = z4;
                    }
                    boolean z7 = ((1548 & i15) == 0 || (handlerThread = this.f12702m) == null || !handlerThread.isAlive() || this.f12700l == null) ? false : true;
                    String str = this.f12681a;
                    Locale locale = Locale.ENGLISH;
                    Log.d(str, "register " + i15 + " success on " + (z7 ? "SensorListenerThread" : "UI Thread") + ".", new Object[0]);
                    if (z7) {
                        try {
                            this.f12690g.registerListener(this.f12704n.get(i15), sensor2, this.f12684c, this.f12700l);
                        } catch (RuntimeException e2) {
                            Log.e(this.f12681a, "Register sensor on work thread failed: " + e2.getMessage() + ", fallback to UI thread", new Object[0]);
                            this.f12690g.registerListener(this.f12704n.get(i15), sensor2, 2);
                        }
                    } else {
                        this.f12690g.registerListener(this.f12704n.get(i15), sensor2, 2);
                    }
                    this.f12680Z |= i15;
                }
            }
        }
    }

    public final void h() {
        if (d()) {
            this.f12708p = 0.0d;
        } else {
            Log.e(this.f12681a, "reset fail cause not init", new Object[0]);
        }
    }

    public final void i(boolean z4) {
        boolean zD = d();
        String str = this.f12681a;
        if (!zD) {
            Log.e(str, "setFocusSensorEnabled fail cause not init", new Object[0]);
            return;
        }
        if (this.f12716u != z4) {
            this.f12698k.removeMessages(2);
            Sensor sensor = this.f12692h;
            int i10 = (sensor == null && this.f12694i == null) ? 8 : (sensor == null || this.f12694i != null) ? 3 : 9;
            if (this.f12717w) {
                i10 &= -9;
            }
            this.f12716u = z4;
            Log.d(str, "setFocusSensorEnabled enabled: " + this.f12716u, new Object[0]);
            n nVar = this.f12698k;
            nVar.sendMessageDelayed(nVar.obtainMessage(2, i10, z4 ? 1 : 0), 1000L);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportGradienter", type = 0)
    public final void j(boolean z4) {
        if (!d()) {
            Log.e(this.f12681a, "setGradienterEnabled fail cause not init", new Object[0]);
        } else if (this.f12717w != z4) {
            int i10 = this.f12696j == null ? BOFRecord.VERSION : 4;
            this.f12717w = z4;
            p(i10 | 8, z4);
        }
    }

    public final void k(boolean z4) {
        if (!d()) {
            Log.e(this.f12681a, "setHingeAngleEnabled fail cause not init", new Object[0]);
        } else if (this.f12679Y != z4) {
            this.f12679Y = z4;
            p(14336, z4);
        }
    }

    public final void l(boolean z4) {
        if (!d()) {
            Log.e(this.f12681a, "setLieIndicatorEnabled fail cause not init", new Object[0]);
        } else if (this.f12718x != z4) {
            int i10 = this.f12696j == null ? BOFRecord.VERSION : 4;
            this.f12718x = z4;
            p(i10, z4);
        }
    }

    public final void m(boolean z4) {
        if (!d()) {
            Log.e(this.f12681a, "setRotationVectorEnabled fail cause not init", new Object[0]);
        } else if (this.f12719y != z4) {
            this.f12719y = z4;
            p(16, z4);
        }
    }

    public final synchronized void n(p pVar) {
        this.f12682a0 = pVar;
    }

    public final void o(int i10) {
        boolean zD = d();
        String str = this.f12681a;
        if (!zD) {
            Log.e(str, "unregister fail cause not init", new Object[0]);
            return;
        }
        int i11 = i10 & 16383;
        this.f12686d0 = false;
        if (this.f12680Z == 0) {
            if (this.f12698k.hasMessages(2)) {
                this.f12698k.removeMessages(2);
            }
            Log.d(str, "unregister fail, no sensor registered", new Object[0]);
            return;
        }
        boolean z4 = this.f12716u;
        if (!z4 || i11 == 16383) {
            if (!z4 && this.f12698k.hasMessages(2)) {
                Sensor sensor = this.f12692h;
                i11 = (sensor == null && this.f12694i == null) ? i11 | 8 : (sensor == null || this.f12694i != null) ? i11 | 3 : i11 | 9;
            }
            h();
            this.f12698k.removeMessages(2);
        }
        int i12 = this.f12680Z;
        int i13 = i12 & i11;
        if (i13 == 0) {
            Log.d(str, "unregister fail, no sensor need unRegister, mSensorRegistered = %d, unRegisterList = %d", Integer.valueOf(i12), Integer.valueOf(i11));
            return;
        }
        if (f12673s0) {
            Log.d(str, S.g(3, Mf.f.g(i13, "unregister ", ", ")), new Object[0]);
        }
        for (int i14 = 0; i14 < 14; i14++) {
            int i15 = 1 << i14;
            if ((i13 & i15) == i15) {
                this.f12690g.unregisterListener(this.f12704n.get(i15));
                int i16 = this.f12680Z & (~i15);
                this.f12680Z = i16;
                Locale locale = Locale.ENGLISH;
                Log.d(str, X.g(i15, i16, "unregister ", " and left registered is ", "."), new Object[0]);
                if (i15 == (this.f12696j == null ? 1024 : 4)) {
                    this.d = false;
                    this.e = false;
                    this.f12683b0 = new float[3];
                    this.f12685c0 = new float[3];
                    if (this.f12688f != 0) {
                        this.f12688f = 0;
                        b();
                    }
                }
            }
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onPause(@NonNull LifecycleOwner lifecycleOwner) {
        o(16383);
        this.f12689f0 = false;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onResume(@NonNull LifecycleOwner lifecycleOwner) {
        this.f12689f0 = true;
        f();
    }

    public final void p(int i10, boolean z4) {
        if (!z4 && (this.f12680Z & i10) != 0) {
            o(i10);
        } else if (z4 && (this.f12680Z & i10) != i10) {
            g(i10, false);
        } else {
            Log.d(this.f12681a, "update sensor %d, enable %b", Integer.valueOf(i10), Boolean.valueOf(z4));
        }
    }

    public final void q(boolean z4) {
        if (!d()) {
            Log.e(this.f12681a, "updateAccSensorState fail cause not init", new Object[0]);
        } else {
            if (this.f12678W || this.f12717w || this.f12716u) {
                return;
            }
            p(8, z4);
        }
    }
}
