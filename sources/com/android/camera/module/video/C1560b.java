package com.android.camera.module.video;

import A.B2;
import A.C0589l2;
import A.C0644w3;
import A.O;
import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.media.AudioParaManger;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemProperties;
import b0.C1292d;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.video.C1562d;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import j4.C2792a;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import w7.C3593b;

/* JADX INFO: renamed from: com.android.camera.module.video.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1560b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioManager f15733a;
    public D.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1562d f15734c;
    public Y1.e d;
    public HandlerThread e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HandlerC1559a f15735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u f15737h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15739j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f15741l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f15742m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double f15743n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f15744o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f15745p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f15746q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C0216b f15751v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public AudioParaManger.TuneListener f15752w;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f15738i = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f15747r = new Rect();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f15748s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f15749t = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f15750u = false;

    /* JADX INFO: renamed from: com.android.camera.module.video.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f15753a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(int i10) {
            this.f15753a = i10;
        }

        @Override // java.lang.Runnable
        @JacocoIgnore(ignore = false, key = "isSupportAiAudioEffect", type = 0)
        public final void run() {
            boolean zCreatOzoEffect;
            C1560b c1560b = C1560b.this;
            D.a aVar = c1560b.b;
            if (aVar == null || !c1560b.f15738i || c1560b.f15739j) {
                return;
            }
            AudioParaManger audioParaManger = aVar.f1835a;
            boolean z4 = false;
            if (audioParaManger == null) {
                Log.d("AiAudioParameterManager", "createAudioEffects: failed. mAudioParaManager is null.", new Object[0]);
            } else {
                boolean z7 = D.a.b;
                int i10 = this.f15753a;
                if (z7) {
                    Log.d("AiAudioParameterManager", C0644w3.i("createAudioEffects: E. sessionId = ", i10), new Object[0]);
                    zCreatOzoEffect = audioParaManger.createAudioEffects(i10);
                    Log.d("AiAudioParameterManager", O.b("createAudioEffects: X. ret = ", zCreatOzoEffect), new Object[0]);
                } else if (((Integer) D.a.f1834c.d()).intValue() < 3) {
                    Log.d("AiAudioParameterManager", "creatOzoEffect: mSupportedVersion is not 3.0", new Object[0]);
                } else {
                    Log.d("AiAudioParameterManager", C0644w3.i("creatOzoEffect: E. sessionId = ", i10), new Object[0]);
                    zCreatOzoEffect = audioParaManger.creatOzoEffect(i10);
                    Log.d("AiAudioParameterManager", "creatOzoEffect: X", new Object[0]);
                }
                z4 = zCreatOzoEffect;
            }
            c1560b.f15739j = z4;
        }
    }

    /* JADX INFO: renamed from: com.android.camera.module.video.b$b, reason: collision with other inner class name */
    public static class C0216b implements C1562d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<C1560b> f15754a;

        public C0216b(C1560b c1560b) {
            this.f15754a = new WeakReference<>(c1560b);
        }

        @Override // com.android.camera.module.video.C1562d.a
        public final void b() {
            C1560b c1560b = this.f15754a.get();
            if (c1560b != null && c1560b.f()) {
                V3.B.impl().ifPresent(new O1.p(c1560b, c1560b.f15737h.f15799f || c1560b.f15737h.f15797a, 1));
                int i10 = c1560b.f15736g;
                if (i10 == 164 || i10 == 180) {
                    ((C1292d) Z.a.a().v(C1292d.class)).getClass();
                    C1292d.k();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.camera.module.video.b$c */
    @JacocoIgnore(ignore = false, key = "isSupportAiAudioVersion3", type = 0)
    public static class c implements AudioParaManger.EventListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<C1560b> f15755a;

        public c(C1560b c1560b) {
            this.f15755a = new WeakReference<>(c1560b);
        }

        public final void onAudioLevel(int i10, int i11) {
            LogC.v("AiAudioController", B2.e(i10, i11, "onAudioLevel: left = ", ", right = "), new Object[0]);
            C1560b c1560b = this.f15755a.get();
            int i12 = c1560b.f15736g;
            if (i12 == 180 || i12 == 164) {
                c1560b.f15735f.removeMessages(6);
                Message messageObtain = Message.obtain();
                messageObtain.what = 6;
                messageObtain.arg1 = i10;
                messageObtain.arg2 = i11;
                c1560b.f15735f.sendMessage(messageObtain);
            }
        }

        public final void onMicBlocking(int i10, int i11) {
            C1560b c1560b = this.f15755a.get();
            if (c1560b == null) {
                Log.w("AiAudioController", "onMicBlocking: null AiAudioController", new Object[0]);
                return;
            }
            if (i11 == 1) {
                c1560b.f15740k |= 1 << i10;
            } else {
                c1560b.f15740k &= ~(1 << i10);
            }
            StringBuilder sbB = C0589l2.b(i10, i11, "onMicsBlocking: index = ", ", level = ", ", mMicsState = ");
            sbB.append(c1560b.f15740k);
            LogC.v("AiAudioController", sbB.toString(), new Object[0]);
            c1560b.f15735f.removeMessages(3);
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            messageObtain.obj = Boolean.valueOf(c1560b.f15740k != 0);
            c1560b.f15735f.sendMessage(messageObtain);
        }
    }

    static {
        SystemProperties.get("camera.volume.overhigh.threshold", "89");
    }

    public C1560b(u uVar) {
        this.f15737h = uVar;
    }

    public final void a(Context context, boolean z4) {
        int iRound = Math.round(this.f15744o);
        AudioParaManger audioParaManger = this.b.f1835a;
        if (audioParaManger != null) {
            audioParaManger.setMaxSupportLevel(iRound);
            Log.d("AiAudioParameterManager", "setMaxSupportLevel: " + iRound, new Object[0]);
        }
        if (z4) {
            Log.d("AiAudioController", "initializeRecorder: recording", new Object[0]);
            C1292d c1292d = (C1292d) Z.a.a().v(C1292d.class);
            c1292d.g(context, Z.a.f().K(), this.f15736g, z4, this.f15741l);
            this.f15742m = this.f15741l;
            this.f15749t = c1292d.f11263a;
            int i10 = c1292d.b;
            int i11 = c1292d.f11264c;
            double d = this.f15743n;
            this.b.getClass();
            this.b.getClass();
            double dI = c1292d.i(this.f15743n, iRound);
            boolean z7 = c1292d.d;
            this.f15750u = z7;
            this.f15738i = this.b.a(true, this.f15749t, i10, i11, d, dI, 100.0d, z7);
        } else {
            Log.d("AiAudioController", "initializeRecorder: prerecord", new Object[0]);
            this.f15738i = this.b.a(false, 1, 1, 4, 0.0d, 0.0d, 0.0d, false);
        }
        if (this.f15738i) {
            if (z4) {
                boolean z10 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.Z() && f() && this.b != null) {
                    c cVar = new c(this);
                    D.a aVar = this.b;
                    AudioParaManger.TuneListener tuneListener = this.f15752w;
                    AudioParaManger audioParaManger2 = aVar.f1835a;
                    if (audioParaManger2 == null) {
                        Log.d("AiAudioParameterManager", "createAudioObject: failed. mAudioParaManager is null.", new Object[0]);
                    } else if (D.a.b) {
                        Log.d("AiAudioParameterManager", "createAudioObject: E", new Object[0]);
                        audioParaManger2.createAudioObject(cVar, tuneListener);
                        Log.d("AiAudioParameterManager", "createAudioObject: X", new Object[0]);
                    } else if (((Integer) D.a.f1834c.d()).intValue() < 3) {
                        Log.d("AiAudioParameterManager", "createOzo: mSupportedVersion is not 3.0", new Object[0]);
                    } else {
                        Log.d("AiAudioParameterManager", "createOzo: E", new Object[0]);
                        if (tuneListener == null) {
                            audioParaManger2.createOzo(cVar);
                        } else {
                            Log.d("AiAudioParameterManager", "createOzo: " + tuneListener, new Object[0]);
                            audioParaManger2.createOzo(cVar, tuneListener);
                        }
                        Log.d("AiAudioParameterManager", "createOzo: X", new Object[0]);
                    }
                }
                int i12 = this.f15736g;
                if (i12 == 164 || i12 == 180) {
                    ((C1292d) Z.a.a().v(C1292d.class)).getClass();
                    C1292d.k();
                }
            }
            AudioParaManger audioParaManger3 = this.b.f1835a;
            if (audioParaManger3 != null) {
                audioParaManger3.prepare();
                Log.d("AiAudioParameterManager", "prepare AiAudioParamManager", new Object[0]);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioEffect", type = 0)
    public final void b(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.Z() && f() && !C2792a.g()) {
            Log.d("AiAudioController", C0644w3.i("createAudioEffects: sessionId=", i10), new Object[0]);
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new a(i10));
        }
    }

    public final int[] c() {
        D.a aVar = this.b;
        if (aVar == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("getAudioConfig: ");
        AudioParaManger audioParaManger = aVar.f1835a;
        sb2.append(audioParaManger);
        Log.d("AiAudioParameterManager", sb2.toString(), new Object[0]);
        if (audioParaManger == null || SystemProperties.getInt("ro.vendor.audio.unite.record.type", 0) != 1) {
            return null;
        }
        return audioParaManger.getAudioConfig();
    }

    public final float d() {
        AudioParaManger audioParaManger;
        D.a aVar = this.b;
        if (aVar == null || (audioParaManger = aVar.f1835a) == null) {
            return 0.0f;
        }
        try {
            Log.d("AiAudioParameterManager", "getAudioLatency", new Object[0]);
            return ((Float) AudioParaManger.class.getMethod("getAudioLatency", null).invoke(audioParaManger, null)).floatValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            Log.e("AiAudioParameterManager", "getAudioLatency err =  ", e);
            return 0.0f;
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioVersion3", type = 0)
    public final boolean e() {
        if (this.f15749t != 1) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.d0()) {
                return true;
            }
        } else if (this.f15750u) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
        }
        return false;
    }

    public final boolean f() {
        int i10 = this.f15736g;
        return i10 == 162 || i10 == 180 || i10 == 164 || i10 == 227;
    }

    public final void g(boolean z4) {
        D.a aVar;
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if ((D.a.b() || C2792a.e()) && f() && !C2792a.g() && D.a.b() && this.f15738i) {
            int iRound = Math.round(this.f15744o);
            C1292d c1292d = (C1292d) Z.a.a().v(C1292d.class);
            c1292d.g(Global.getContext(), Z.a.f().K(), this.f15736g, z4, this.f15741l);
            if (!z4 || (aVar = this.b) == null) {
                return;
            }
            this.f15749t = c1292d.f11263a;
            aVar.getClass();
            double dI = c1292d.i(this.f15743n, iRound);
            this.f15750u = c1292d.d;
            D.a aVar2 = this.b;
            int i10 = this.f15749t;
            AudioParaManger audioParaManger = aVar2.f1835a;
            if (audioParaManger != null) {
                audioParaManger.setRecordType(i10);
                Log.d("AiAudioParameterManager", "setRecordType: " + i10, new Object[0]);
            }
            D.a aVar3 = this.b;
            boolean z10 = this.f15750u;
            AudioParaManger audioParaManger2 = aVar3.f1835a;
            if (audioParaManger2 != null) {
                audioParaManger2.setAudioWindNoise(z10);
                Log.d("AiAudioParameterManager", "setAudioWindNoise: " + z10, new Object[0]);
            }
            AudioParaManger audioParaManger3 = this.b.f1835a;
            if (audioParaManger3 != null) {
                LogC.v("AiAudioParameterManager", "setAudioFocusAzimuth: 0.0", new Object[0]);
                audioParaManger3.setAudioFocusAzimuth(0.0d);
            }
            AudioParaManger audioParaManger4 = this.b.f1835a;
            if (audioParaManger4 != null) {
                LogC.v("AiAudioParameterManager", "setAudioFocusElevation: 0.0", new Object[0]);
                audioParaManger4.setAudioFocusElevation(0.0d);
            }
            AudioParaManger audioParaManger5 = this.b.f1835a;
            if (audioParaManger5 != null) {
                audioParaManger5.setAudioFocusWidth(dI);
            }
            AudioParaManger audioParaManger6 = this.b.f1835a;
            if (audioParaManger6 != null) {
                audioParaManger6.setAudioFocusHeight(100.0d);
            }
            Log.d("AiAudioController", "setCurrentAiAudioParameters: support FORTE & NOKIA", new Object[0]);
        }
    }

    public final void h() {
        if (C2792a.g() || !f() || F3.f.T().a0() || com.android.camera.data.data.h.z0(this.f15736g)) {
            return;
        }
        C3593b.C0436b.f29857a.getClass();
        if (D.a.b() && this.f15749t == 2) {
            this.f15735f.removeMessages(1);
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = Double.valueOf(this.f15743n);
            this.f15735f.sendMessage(messageObtain);
        }
    }
}
