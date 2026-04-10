package com.android.camera;

import A.C0607p0;
import A.C0612q0;
import A.RunnableC0616r0;
import A.S;
import Bg.l;
import Wb.f;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import j6.C2797b;
import java.lang.ref.WeakReference;
import java.util.Optional;

/* JADX INFO: loaded from: classes.dex */
public class BatteryDetector implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final boolean f12065j = f.c("camera.debug.lowPower", false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentFilter f12066a;
    public Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BroadcastReceiver f12067c;
    public WeakReference<b> d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12071i;

    @JacocoForceIgnore
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SuppressLint({"StaticFieldLeak"})
        public static final BatteryDetector f12072a = new BatteryDetector(0);
    }

    public interface b {
        void V(int i10);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.android.camera.BatteryDetector.<init>():void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ BatteryDetector(int i10) {
        this();
    }

    public final boolean a(int i10) {
        return this.f12068f <= i10 || f12065j;
    }

    public final void b(int i10) {
        Log.d("BatteryDetector", S.g(5, Mf.f.g(i10, "onBatteryNotification action=", " caller = ")), new Object[0]);
        Optional.ofNullable(this.d).map(new C0607p0(0)).ifPresent(new C0612q0(i10, 0));
    }

    public final void c() {
        if (C2797b.f22994j) {
            return;
        }
        int i10 = this.f12068f;
        int i11 = this.f12071i != 1 ? (i10 > 5 || !C2797b.f23001q) ? 0 : 1 : 1;
        if (i10 <= 2) {
            i11 |= 4;
        }
        if (this.f12069g <= -50) {
            i11 |= 8;
        }
        b(i11);
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onPause(@NonNull LifecycleOwner lifecycleOwner) {
        Log.d("BatteryDetector", "unregisterReceiver", new Object[0]);
        this.d = null;
        if (this.b != null) {
            l.u(CameraSchedulers.sSDKScheduler, new RunnableC0616r0(this, 0));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private BatteryDetector() {
        this.f12066a = new IntentFilter();
        this.e = false;
        this.f12068f = 100;
        this.f12070h = 1;
    }
}
