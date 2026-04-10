package com.android.camera.module.video;

import A.C0537b0;
import A.C0655z;
import A.N3;
import A.RunnableC0532a0;
import A.W1;
import A.Z;
import V3.c1;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemProperties;
import b0.C1292d;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import j4.C2792a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f15768h = SystemProperties.get("camera.volume.overhigh.threshold", "86");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0537b0 f15769a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f15770c;
    public int b = 160;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15771f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15772g = false;
    public final IntentFilter d = new IntentFilter("android.intent.action.HEADSET_PLUG");
    public final a e = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (Z3.a.h()) {
                int i10 = j.this.b;
                if (i10 == 180 || i10 == 164) {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.a0();
                }
                if (intent.getAction().equals("android.intent.action.HEADSET_PLUG") && intent.hasExtra("state")) {
                    Log.d("DecibelController", "Headset_state get  = " + intent.getIntExtra("state", 0), new Object[0]);
                    if (intent.getIntExtra("state", 0) == 0) {
                        Log.d("DecibelController", "Headset_state  onReceive    STATE = 0", new Object[0]);
                        boolean z7 = C3593b.f29847h;
                        if (C3593b.C0436b.f29857a.e.O2() && com.android.camera.data.data.o.T()) {
                            C3593b.d0();
                            return;
                        }
                        return;
                    }
                    if (intent.getIntExtra("state", 0) == 1) {
                        Log.d("DecibelController", "Headset_state  onReceive    STATE = 1", new Object[0]);
                        boolean z10 = C3593b.f29847h;
                        if (C3593b.C0436b.f29857a.e.O2() && com.android.camera.data.data.o.T()) {
                            C3593b.d0();
                        }
                    }
                }
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SuppressLint({"StaticFieldLeak"})
        public static final j f15774a = new j();
    }

    public final void a(float[] fArr) {
        ((C1292d) Z.a.a().v(C1292d.class)).getClass();
        C1292d.k();
        c1.impl().ifPresent(new C0655z(fArr, 22));
        if (Math.max(fArr[0], fArr[1]) > Float.parseFloat(f15768h)) {
            V3.B.impl().ifPresent(new W1(fArr, 10));
        }
    }

    public final void b() {
        C0537b0 c0537b0 = this.f15769a;
        if (c0537b0 != null) {
            Log.d("AudioCalculateDecibels", "doRelease", new Object[0]);
            Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new Z(c0537b0, 0));
            this.f15769a = null;
        }
        if (C2792a.c()) {
            C2792a.i("50");
        }
    }

    public final void c() {
        int i10;
        int i11;
        int i12 = 0;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean z7 = true;
        boolean z10 = c3593b.e.O2() && (com.android.camera.data.data.o.T() || this.b == 164);
        if (!c3593b.e.O4() || ((i11 = this.b) != 180 && i11 != 164)) {
            z7 = false;
        }
        if (z10 || z7) {
            int i13 = this.b;
            if ((i13 == 180 || i13 == 164) && this.f15769a == null) {
                C0537b0 c0537b0 = new C0537b0(this.f15770c);
                this.f15769a = c0537b0;
                Log.d("AudioCalculateDecibels", "E: init WorkerHandler", new Object[0]);
                synchronized (c0537b0.f257k) {
                    try {
                        if (c0537b0.f256j == null) {
                            c0537b0.f255i.start();
                            c0537b0.f256j = new C0537b0.b(c0537b0.f255i.getLooper());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.f15769a.f254h = this;
            }
            C0537b0 c0537b02 = this.f15769a;
            if (c0537b02 == null || !((i10 = this.b) == 180 || i10 == 164)) {
                if (C2792a.c()) {
                    C2792a.i("50");
                }
            } else {
                Log.d("AudioCalculateDecibels", "doStart", new Object[0]);
                Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0532a0(c0537b02, i12));
                N3.c(this.b, false);
            }
        }
    }
}
