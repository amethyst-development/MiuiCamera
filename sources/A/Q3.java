package A;

import Ma.b;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.WindowManager;
import com.android.camera.ActivityBase;
import com.android.camera.effect.EffectController;
import com.android.camera.log.Log;
import java.util.LinkedHashSet;
import nb.g;
import s0.C3299k;

/* JADX INFO: loaded from: classes.dex */
public final class Q3 implements EffectController.a {
    public P3 b;
    public nb.g d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ActivityBase f134j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f135k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f136l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f137m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b.C0075b f138n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float[] f139o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f128a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f129c = false;
    public boolean e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ma.b f130f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f131g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f132h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f133i = new LinkedHashSet();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f140p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f141q = 0;

    @SuppressLint({"ClassSimpleName"})
    public Q3(ActivityBase activityBase) {
        int iWidth;
        int iHeight;
        this.f134j = activityBase;
        this.f135k = activityBase.getClass().getSimpleName() + "@" + activityBase.hashCode();
        b.C0075b c0075b = new b.C0075b();
        this.f138n = c0075b;
        c0075b.f5230k = false;
        this.f139o = new float[16];
        Rect rect = new Rect(((WindowManager) activityBase.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds());
        Log.d("StreamingController", B2.f(rect, "WindowBounds: "), new Object[0]);
        int rotation = activityBase.getDisplay().getRotation();
        if (rotation == 0 || rotation == 2) {
            iWidth = rect.width();
            iHeight = rect.height();
        } else {
            iWidth = rect.height();
            iHeight = rect.width();
        }
        boolean z4 = iWidth < iHeight;
        this.f136l = z4;
        Log.d("StreamingController", O.b("Device naturally portrait? ", z4), new Object[0]);
        this.f137m = !C3299k.g();
    }

    public final void a() {
        String stringExtra;
        synchronized (this.f128a) {
            try {
                if (this.d == null) {
                    Log.d("StreamingController", "initialize: bind rcs", new Object[0]);
                    this.f129c = false;
                    Intent intent = this.f134j.getIntent();
                    int intExtra = 1;
                    if (intent != null) {
                        intExtra = intent.getIntExtra("com.xiaomi.camera.rcs.target_ability_level", 1);
                    }
                    String str = "default/0";
                    if (intent != null && (stringExtra = intent.getStringExtra("com.xiaomi.camera.rcs.group_id")) != null && !stringExtra.isEmpty()) {
                        str = stringExtra;
                    }
                    Bundle bundle = new Bundle();
                    String str2 = nb.h.f26751a;
                    bundle.putInt("target_ability_level", intExtra);
                    if (str.isEmpty()) {
                        throw new IllegalArgumentException("group id must not be null");
                    }
                    bundle.putString("group_id", str);
                    this.d = nb.g.c(this.f134j, this, this, this, bundle);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.android.camera.effect.EffectController.a
    public final void b(int... iArr) {
        EffectController effectControllerQ = EffectController.q();
        for (int i10 : iArr) {
            if (i10 == 1) {
                Log.d("StreamingController", C0644w3.i("onEffectChanged: EFFECT_CHANGE_FILTER mEffectId = ", effectControllerQ.k()), new Object[0]);
                return;
            }
        }
    }

    public final void c() {
        synchronized (this.f128a) {
            try {
                if (this.d != null) {
                    Log.d("StreamingController", "release rcs", new Object[0]);
                    this.d.f();
                    this.d = null;
                    this.f129c = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(int i10) {
        Log.d("StreamingController", C0644w3.i("setCameraFacing: ", i10), new Object[0]);
        synchronized (this.f128a) {
            if (this.d != null) {
                try {
                    Bundle bundle = new Bundle();
                    String str = nb.h.f26751a;
                    bundle.putInt("camera_facing", i10);
                    Bundle bundleB = this.d.b(bundle, "com.xiaomi.camera.rcs.setCameraFacing");
                    int i11 = 100;
                    if (bundleB != null) {
                        i11 = bundleB.getInt("errno", 100);
                    }
                    if (i11 != 0) {
                        Log.d("StreamingController", "send payload failed with error code: " + i11, new Object[0]);
                    }
                } catch (g.d e) {
                    Log.d("StreamingController", "send payload failed", e);
                }
            }
            Log.d("StreamingController", "Remote control not ready yet!", new Object[0]);
        }
    }

    public final void e(int i10) {
        Log.d("StreamingController", C0644w3.i("setCapturingMode: ", i10), new Object[0]);
        synchronized (this.f128a) {
            if (this.d != null) {
                try {
                    Bundle bundle = new Bundle();
                    String str = nb.h.f26751a;
                    bundle.putInt("curr_mode", i10);
                    Bundle bundleB = this.d.b(bundle, "com.xiaomi.camera.rcs.setCapturingMode");
                    int i11 = 100;
                    if (bundleB != null) {
                        i11 = bundleB.getInt("errno", 100);
                    }
                    if (i11 != 0) {
                        Log.d("StreamingController", "send payload failed with error code: " + i11, new Object[0]);
                    }
                } catch (g.d e) {
                    Log.d("StreamingController", "send payload failed", e);
                }
            }
            Log.d("StreamingController", "Remote control not ready yet!", new Object[0]);
        }
    }

    public final void f(int i10) {
        Log.d("StreamingController", C0644w3.i("setRecordingState: ", i10), new Object[0]);
        synchronized (this.f128a) {
            if (this.d != null) {
                try {
                    Bundle bundle = new Bundle();
                    String str = nb.h.f26751a;
                    bundle.putInt("com.xiaomi.camera.rcs.recordingState", i10);
                    Bundle bundleB = this.d.b(bundle, "com.xiaomi.camera.rcs.setRecordingState");
                    int i11 = 100;
                    if (bundleB != null) {
                        i11 = bundleB.getInt("errno", 100);
                    }
                    if (i11 != 0) {
                        Log.d("StreamingController", "send payload failed with error code: " + i11, new Object[0]);
                    }
                } catch (g.d e) {
                    Log.d("StreamingController", "send payload failed", e);
                }
            }
            Log.d("StreamingController", "Remote control not ready yet!", new Object[0]);
        }
    }

    public final void g(boolean z4) {
        synchronized (this.f128a) {
            Log.d("StreamingController", "startStreaming: rcs already connected = " + this.f129c, new Object[0]);
            a();
            this.e = z4;
            if (this.f129c) {
                try {
                    this.d.g(new Bundle());
                } catch (g.d e) {
                    Log.d("StreamingController", "startStreaming: failed", e);
                }
            }
        }
    }

    public final void h() {
        synchronized (this.f128a) {
            try {
                this.e = true;
                this.f133i.clear();
                this.f131g = 0;
                if (this.f130f != null) {
                    EffectController.q().G(this);
                    Log.d("StreamingController", "stopStreaming: release render thread", new Object[0]);
                    this.f130f.f();
                    this.f130f = null;
                }
                if (this.d != null) {
                    Log.d("StreamingController", "stopStreaming", new Object[0]);
                    try {
                        this.d.h(new Bundle());
                    } catch (g.d e) {
                        Log.d("StreamingController", "stopStreaming: failed", e);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
