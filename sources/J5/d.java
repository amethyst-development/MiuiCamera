package J5;

import A.C0644w3;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.SizeF;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.WideSelfieModule;
import com.arcsoft.camera.wideselfie.ProcessResult;
import com.arcsoft.camera.wideselfie.WideSelfieCallback;
import com.arcsoft.camera.wideselfie.WideSelfieEngine;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final b f3878A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3879a;
    public final int b;
    public int d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SizeF f3886k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3889n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f3890o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SensorManager f3891p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Sensor f3892q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final WeakReference<InterfaceC0053d> f3893r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public HandlerThread f3897v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final J5.c f3898w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3899x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final c f3900y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @SuppressLint({"HandlerLeak"})
    public final a f3901z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3880c = 90;
    public int e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicInteger f3881f = new AtomicInteger(8193);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3882g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3883h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3884i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3885j = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3887l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3888m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f3894s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f3895t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3896u = false;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void handleMessage(Message message) {
            byte[] bArr;
            Rect rect;
            int i10;
            ProcessResult processResult = (ProcessResult) message.obj;
            int i11 = message.arg1;
            int i12 = message.what;
            if (i11 != 0) {
                Log.w("WideSelfieEngine", C0644w3.i("ProcessResult resultCode ", i11), new Object[0]);
            }
            d dVar = d.this;
            InterfaceC0053d interfaceC0053d = dVar.f3893r.get();
            if (i12 != 0) {
                if (i12 == 2) {
                    Log.d("WideSelfieEngine", "onMessage AWS_COMMAND_STOP, callback " + interfaceC0053d + ", resultImageArray = " + processResult.resultImageArray, new Object[0]);
                    dVar.d = -1;
                    if (interfaceC0053d == null || (bArr = processResult.resultImageArray) == null) {
                        return;
                    }
                    interfaceC0053d.onNv21Available(bArr, processResult.resultImageWidth, processResult.resultImageHeight, dVar.e);
                    return;
                }
                return;
            }
            if (dVar.f3880c % 180 == 90) {
                Point point = processResult.progressBarThumbOffset;
                int i13 = point.x;
                Rect rect2 = dVar.f3890o;
                rect = new Rect(i13, rect2.top + point.y, rect2.width() + processResult.progressBarThumbOffset.x, dVar.f3890o.height() + dVar.f3890o.top + processResult.progressBarThumbOffset.y);
            } else {
                Rect rect3 = dVar.f3890o;
                int i14 = rect3.left;
                Point point2 = processResult.progressBarThumbOffset;
                int i15 = i14 + point2.x;
                int i16 = -point2.y;
                int iWidth = rect3.width();
                Rect rect4 = dVar.f3890o;
                rect = new Rect(i15, i16, iWidth + rect4.left + processResult.progressBarThumbOffset.x, rect4.height() - processResult.progressBarThumbOffset.y);
            }
            Rect rect5 = rect;
            if (interfaceC0053d != null) {
                int i17 = dVar.f3880c;
                int i18 = i17 % 180 == 90 ? processResult.progressBarThumbOffset.y : -processResult.progressBarThumbOffset.x;
                if (i18 > 0) {
                    int i19 = dVar.f3890o.top;
                    i10 = i18 <= i19 ? 0 : i18 - i19;
                } else {
                    int i20 = -i18;
                    int i21 = dVar.f3890o.top;
                    if (i20 > i21) {
                        i10 = i18 + i21;
                    }
                }
                boolean z4 = dVar.f3899x;
                if (z4 && i17 % 180 == 0) {
                    if (i10 > 0) {
                        int i22 = dVar.f3890o.left;
                        i10 = i10 <= i22 ? 0 : i10 - i22;
                    } else {
                        int i23 = -i10;
                        int i24 = dVar.f3890o.left;
                        if (i23 > i24) {
                            i10 += i24;
                        }
                    }
                }
                int i25 = i10;
                int i26 = i17 % 180 == 90 ? processResult.progressBarThumbOffset.x : -processResult.progressBarThumbOffset.y;
                interfaceC0053d.onPreviewUpdate(z4, processResult.progressBarThumbArray, processResult.progressBarThumbImageWidth, processResult.progressBarThumbImageHeight, processResult.progressBarThumbRect, rect5);
                int i27 = processResult.progress;
                interfaceC0053d.onMove(dVar.f3899x, processResult.direction, i27, new Point(i25, i26), processResult.progressBarThumbOffset, i27 == 100 || i11 == 28679);
            }
        }
    }

    public static class b implements SensorEventListener {
        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i10) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            Sensor sensor = sensorEvent.sensor;
            if (sensor == null || sensorEvent.accuracy == 0 || sensor.getType() != 4) {
                return;
            }
            WideSelfieEngine.getSingleInstance().setSensorData(sensorEvent.values, sensorEvent.timestamp, sensorEvent.sensor.getType());
        }
    }

    public static class c implements WideSelfieCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<d> f3903a;

        @Override // com.arcsoft.camera.wideselfie.WideSelfieCallback
        @JacocoForceIgnore
        public final void onProcessCallback(int i10, ProcessResult processResult) {
            if (processResult == null) {
                Log.w("WideSelfieEngine", "onProcessCallback data is null", new Object[0]);
                return;
            }
            d dVar = this.f3903a.get();
            if (dVar == null) {
                Log.w("WideSelfieEngine", "onProcessCallback wrapper is null", new Object[0]);
                return;
            }
            a aVar = dVar.f3901z;
            Message messageObtainMessage = aVar.obtainMessage();
            messageObtainMessage.obj = processResult;
            messageObtainMessage.arg1 = i10;
            int i11 = dVar.d;
            messageObtainMessage.what = i11;
            if (i11 == 2) {
                Log.d("WideSelfieEngine", "handleProcessCallback AWS_COMMAND_STOP", new Object[0]);
            }
            aVar.sendMessage(messageObtainMessage);
        }
    }

    /* JADX INFO: renamed from: J5.d$d, reason: collision with other inner class name */
    public interface InterfaceC0053d {
        void onMove(boolean z4, int i10, int i11, Point point, Point point2, boolean z7);

        void onNv21Available(byte[] bArr, int i10, int i11, int i12);

        void onPreviewUpdate(boolean z4, byte[] bArr, int i10, int i11, Rect rect, Rect rect2);

        void onWideSelfCompleted();
    }

    public d(Context context, int i10, WideSelfieModule wideSelfieModule) {
        this.f3879a = null;
        c cVar = new c();
        cVar.f3903a = new WeakReference<>(this);
        this.f3900y = cVar;
        this.f3901z = new a(Looper.getMainLooper());
        this.f3878A = new b();
        this.f3879a = context;
        this.b = i10;
        this.f3893r = new WeakReference<>(wideSelfieModule);
        SensorManager sensorManager = (SensorManager) context.getApplicationContext().getSystemService("sensor");
        this.f3891p = sensorManager;
        this.f3892q = sensorManager.getDefaultSensor(4);
        this.f3889n = context.getResources().getDimensionPixelSize(R.dimen.e0h);
        HandlerThread handlerThread = new HandlerThread("WideSelfieThread");
        this.f3897v = handlerThread;
        handlerThread.start();
        this.f3898w = new J5.c(this, this.f3897v.getLooper());
    }

    public static SizeF a(CameraCharacteristics cameraCharacteristics) {
        SizeF sizeF = (SizeF) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
        float[] fArr = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
        if (fArr == null || fArr.length <= 0) {
            return null;
        }
        return new SizeF((float) Math.toDegrees(StrictMath.atan(sizeF.getWidth() / (fArr[0] * 2.0f)) * 2.0d), (float) Math.toDegrees(StrictMath.atan(sizeF.getHeight() / (fArr[0] * 2.0f)) * 2.0d));
    }
}
