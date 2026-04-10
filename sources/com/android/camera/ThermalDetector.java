package com.android.camera;

import A.C0593m1;
import A.C0644w3;
import A.S3;
import A.T3;
import Bg.l;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.LifecycleOwner;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import j6.C2797b;
import java.lang.ref.WeakReference;
import java.util.Optional;

/* JADX INFO: loaded from: classes.dex */
public class ThermalDetector implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12733a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f12734c;
    public Context d;
    public final IntentFilter e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f12735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference<c> f12737h;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent != null && TextUtils.equals(intent.getAction(), "action_temp_state_change")) {
                int intExtra = intent.getIntExtra("temp_state", -1);
                Log.d("ThermalDetector", C0644w3.i("onReceive stage = ", intExtra), new Object[0]);
                int i10 = intExtra % 10;
                if (C2797b.f22994j || ThermalDetector.this.f12734c == i10) {
                    return;
                }
                ThermalDetector.this.f12734c = i10;
                ThermalDetector thermalDetector = ThermalDetector.this;
                thermalDetector.b(thermalDetector.f12734c);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SuppressLint({"StaticFieldLeak"})
        public static final ThermalDetector f12739a = new ThermalDetector(0);
    }

    public interface c {
        void f0(int i10);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:1) call: com.android.camera.ThermalDetector.<init>():void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ ThermalDetector(int i10) {
        this();
    }

    public static boolean a() {
        return b.f12739a.f12733a / 1000 >= 46;
    }

    public final void b(int i10) {
        Log.d("ThermalDetector", C0644w3.i("onThermalNotification stage=", i10), new Object[0]);
        if (i10 == -1) {
            return;
        }
        Optional.ofNullable(this.f12737h).map(new C0593m1(1)).ifPresent(new T3(i10, 0));
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onPause(@NonNull LifecycleOwner lifecycleOwner) {
        Log.d("ThermalDetector", "unregisterReceiver", new Object[0]);
        this.f12737h = null;
        if (this.d != null) {
            l.u(CameraSchedulers.sSDKScheduler, new S3(this, 0));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private ThermalDetector() {
        this.f12734c = 0;
        this.f12736g = false;
        this.e = new IntentFilter("action_temp_state_change");
        this.f12735f = new a();
    }
}
