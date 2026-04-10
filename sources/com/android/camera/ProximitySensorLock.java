package com.android.camera;

import A.A3;
import A.B3;
import A.C0597n0;
import A.C0607p0;
import A.C0630u;
import A.C0635v;
import A.C3;
import A.D3;
import A.O;
import Ib.g;
import Ib.i;
import Wb.f;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.HandlerThread;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.content.res.ResourcesCompat;
import androidx.view.ComponentActivity;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import com.android.camera.log.Log;
import com.xiaomi.camera.cta.requester.c;
import j6.C2802g;
import java.util.LinkedHashMap;
import java.util.Optional;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class ProximitySensorLock implements SensorEventListener, DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ComponentActivity f12149a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Sensor f12150c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f12151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f12152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HandlerThread f12153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public B3 f12154i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f12155j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f12156k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12157l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public A3 f12158m;

    public ProximitySensorLock(Camera camera, boolean z4) {
        camera.getLifecycle().addObserver(this);
        this.f12149a = camera;
        this.f12152g = null;
        this.f12151f = z4;
        Log.d("ProximitySensorLock", O.b("from volume key ->", z4), new Object[0]);
        this.f12157l = e(24);
        this.d = 0;
        this.e = 0;
        this.f12155j = false;
        HandlerThread handlerThread = new HandlerThread("Proximity sensor lock");
        this.f12153h = handlerThread;
        handlerThread.start();
        this.f12154i = new B3(this, this.f12153h.getLooper());
    }

    public static boolean c() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.H0()) {
            return Z.a.f().g("pref_camera_proximity_lock_key", true);
        }
        if (c3593b.d == null) {
            c3593b.d = Boolean.valueOf(f.c("sys.power.nonui", false));
        }
        return c3593b.d.booleanValue();
    }

    public static int e(int i10) {
        if (i10 == 3) {
            return 4;
        }
        if (i10 == 4) {
            return 8;
        }
        if (i10 == 82 || i10 == 187) {
            return 2;
        }
        switch (i10) {
            case 24:
                return 64;
            case 25:
                return 32;
            case 26:
                return 16;
            default:
                return 1;
        }
    }

    public static void k() {
        i iVar = new i();
        iVar.f3746a = "key_enter_fault";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("pocket_mode_enter", "attr_operate_state");
        iVar.d();
    }

    public final boolean a() {
        View view = this.b;
        return (view == null || view.getParent() == null) ? false : true;
    }

    public final void b() {
        View view;
        if (C3294f.t() && (view = this.b) != null) {
            View viewFindViewById = view.findViewById(R.id.proximity_sensor_img);
            int iIntValue = ((Integer) Optional.ofNullable(this.f12149a).map(new C0597n0(2)).map(new C0607p0(2)).map(new C0630u(2)).map(new C0635v(1)).orElse(0)).intValue();
            if (C3290b.X()) {
                this.b.setPadding(0, 0, iIntValue, 0);
                viewFindViewById.setBackground(ResourcesCompat.getDrawable(this.f12149a.getResources(), R.drawable.proximity_sensor_img_simple_reverse, null));
            } else {
                this.b.setPadding(iIntValue, 0, 0, 0);
                viewFindViewById.setBackground(ResourcesCompat.getDrawable(this.f12149a.getResources(), R.drawable.proximity_sensor_img_simple, null));
            }
        }
    }

    public final void d() {
        ComponentActivity componentActivity = this.f12149a;
        if (componentActivity == null || componentActivity.isFinishing()) {
            return;
        }
        Log.d("ProximitySensorLock", "Finish activity, exiting.", new Object[0]);
        this.f12149a.finish();
    }

    public final void f() {
        this.d = 0;
        this.e = 0;
        B3 b32 = this.f12154i;
        if (b32 != null) {
            b32.removeMessages(1);
        }
        ComponentActivity componentActivity = this.f12149a;
        if (componentActivity != null) {
            componentActivity.runOnUiThread(new D3(this, 0));
        }
    }

    public final void g() {
        boolean zEquals = Boolean.TRUE.equals(this.f12152g);
        if (zEquals && this.f12151f) {
            k();
            j();
            d();
        } else if (zEquals && C2802g.d()) {
            k();
            h();
        } else {
            j();
        }
        this.f12155j = true;
    }

    public final void h() {
        ComponentActivity componentActivity;
        if (!c() || this.f12151f || this.f12154i == null || (componentActivity = this.f12149a) == null) {
            return;
        }
        componentActivity.runOnUiThread(new C3(this));
    }

    public final void i() {
        if (c() && this.f12150c == null) {
            Log.d("ProximitySensorLock", "startWatching proximity sensor " + this.f12149a, new Object[0]);
            this.f12155j = false;
            this.f12156k = false;
            SensorManager sensorManager = (SensorManager) this.f12149a.getApplicationContext().getSystemService("sensor");
            Sensor defaultSensor = sensorManager.getDefaultSensor(33171095);
            this.f12150c = defaultSensor;
            if (defaultSensor == null) {
                this.f12150c = sensorManager.getDefaultSensor(8);
            }
            sensorManager.registerListener(this, this.f12150c, 0, this.f12154i);
            this.f12154i.removeMessages(2);
            this.f12154i.sendEmptyMessageDelayed(2, 300L);
        }
    }

    public final void j() {
        f();
        if (this.f12150c == null) {
            return;
        }
        Log.d("ProximitySensorLock", "stopWatching proximity sensor " + this.f12149a, new Object[0]);
        ((SensorManager) this.f12149a.getApplicationContext().getSystemService("sensor")).unregisterListener(this);
        this.f12150c = null;
        HandlerThread handlerThread = this.f12153h;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f12153h = null;
        }
        this.f12154i = null;
        this.f12155j = false;
        this.f12156k = false;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onCreate(@NonNull LifecycleOwner lifecycleOwner) {
        Log.d("ProximitySensorLock", "onCreate", new Object[0]);
        if (c.c()) {
            i();
            return;
        }
        Log.d("ProximitySensorLock", "startWatching CTA not agree!", new Object[0]);
        A3 a32 = new A3(this);
        this.f12158m = a32;
        c.d(a32);
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        Log.d("ProximitySensorLock", "onDestroy", new Object[0]);
        A3 a32 = this.f12158m;
        if (a32 != null) {
            c.e(a32);
        }
        j();
        this.f12155j = false;
        this.f12156k = false;
        this.f12149a = null;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onResume(@NonNull LifecycleOwner lifecycleOwner) {
        Log.d("ProximitySensorLock", "onResume enabled " + c() + ", mFromVolumeKey " + this.f12151f + ", mProximityNear " + this.f12152g + ", isOnLockScreen=" + C2802g.d(), new Object[0]);
        if (c()) {
            this.f12156k = true;
            if (this.f12152g == null) {
                return;
            }
            g();
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        boolean z4 = this.f12152g == null;
        boolean z7 = sensorEvent.values[0] > 3.0f;
        StringBuilder sb2 = new StringBuilder("onSensorChanged near ");
        boolean z10 = !z7;
        sb2.append(z10);
        sb2.append(", values ");
        sb2.append(sensorEvent.values[0]);
        sb2.append(", max ");
        sb2.append(sensorEvent.sensor.getMaximumRange());
        Log.d("ProximitySensorLock", sb2.toString(), new Object[0]);
        synchronized (this) {
            this.f12152g = Boolean.valueOf(z10);
            notifyAll();
        }
        B3 b32 = this.f12154i;
        if (b32 == null) {
            return;
        }
        try {
            boolean zHasMessages = b32.hasMessages(2);
            this.f12154i.removeMessages(2);
            if (this.f12149a != null && this.f12156k) {
                if (z4 && zHasMessages) {
                    g();
                    return;
                }
                if (this.f12151f || !this.f12155j) {
                    return;
                }
                if (!z7) {
                    k();
                    h();
                    return;
                }
                i iVar = new i();
                iVar.f3746a = "key_pocket_mode_keyguard_exit";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("keyguard_exit_unlock", "attr_operate_state");
                iVar.d();
                f();
            }
        } catch (NullPointerException unused) {
            Log.e("ProximitySensorLock", "the sensor has stopped watching, workerHandler stopped", new Object[0]);
        }
    }
}
