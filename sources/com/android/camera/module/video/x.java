package com.android.camera.module.video;

import A.B2;
import A.C0589l2;
import A.C0594m2;
import A.C0644w3;
import A.N2;
import A.O;
import A.RunnableC0616r0;
import A.RunnableC0648x2;
import Hb.a;
import P5.C0996g;
import P5.C0998h;
import Xb.E;
import Xb.G;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.location.Location;
import android.media.AudioParaManger;
import android.media.AudioRecord;
import android.media.CamcorderProfile;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaRecorder;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.WorkerThread;
import b0.Y;
import c0.C1409a;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.L;
import com.android.camera.module.VideoModule;
import com.android.camera.module.video.j;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.util.MimeTypes;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import d6.C2215h;
import d6.J;
import d6.K;
import defpackage.C0491;
import f0.C2295H;
import f0.C2297J;
import f0.s0;
import io.reactivex.schedulers.Schedulers;
import j4.C2792a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p4.C3134a;
import q4.C3178b;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import vb.p;
import vb.q;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements p.b, p.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public vb.p f15811a;
    public CountDownLatch b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15812c;
    public final B e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u f15813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WeakReference<a> f15814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Surface f15815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a.C0047a f15816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public VideoModule.c f15817j;
    public final Object d = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public File f15818k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Xb.A f15819l = new Xb.A();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicInteger f15820m = new AtomicInteger(-1);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final E2.p f15821n = new E2.p(this, 2);

    public interface a {
        void enableCameraControls(boolean z4);

        void playCameraSound(int i10);

        void showConfirmMessage(int i10, int i11);
    }

    public interface b {
    }

    public x(B b4, u uVar, a.C0047a c0047a) {
        this.e = b4;
        this.f15813f = uVar;
        this.f15816i = c0047a;
    }

    public static int f(int i10, B b4) {
        int i11 = D.i(i10);
        if (i11 > 0) {
            return i11;
        }
        int i12 = b4.f15706j.videoFrameRate;
        Log.d("RecorderController", C0644w3.i("getVideoFrameRate: profile videoFrameRate = ", i12), new Object[0]);
        return i12;
    }

    public static MediaCodecInfo k() {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i10 = 0; i10 < codecCount; i10++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i10);
            if (codecInfoAt.isEncoder()) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    if (str.equalsIgnoreCase(MimeTypes.VIDEO_H264)) {
                        return codecInfoAt;
                    }
                }
            }
        }
        return null;
    }

    @Override // vb.p.b
    public final void a(int i10) {
        if (!this.f15813f.f15799f) {
            Log.w("RecorderController", C0644w3.i("onInfo: ignore event ", i10), new Object[0]);
        }
        switch (i10) {
            case 800:
                VideoModule.this.stopVideoRecording(false);
                break;
            case IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE /* 801 */:
                this.f15817j.a();
                break;
            case IMediaPlayer.MEDIA_INFO_METADATA_UPDATE /* 802 */:
                boolean z4 = this.f15812c;
                Log.d("RecorderController", O.b("max file size is approaching. split: ", z4), new Object[0]);
                if (z4) {
                    int iIncrementAndGet = this.e.f15708l.incrementAndGet();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    B b4 = this.e;
                    b4.f15711o = D.c(iIncrementAndGet, b4.f15711o, jCurrentTimeMillis);
                    B b10 = this.e;
                    ContentValues contentValuesF = D.f(b10, b10.f15712p, iIncrementAndGet, b10.f15711o, b10.f15704h, b10.i(), true, true);
                    String asString = contentValuesF.getAsString("_data");
                    Log.d("RecorderController", N2.g("nextVideoPath: ", asString), new Object[0]);
                    vb.p pVar = this.f15811a;
                    if (TextUtils.isEmpty(asString)) {
                        Log.w("VideoUtil", "setNextOutputFile, filePath is empty", new Object[0]);
                    } else {
                        try {
                            pVar.e(new File(asString));
                            this.e.f15709m = contentValuesF;
                        } catch (IOException e) {
                            Log.e("VideoUtil", e.getMessage(), e);
                            return;
                        }
                    }
                }
                break;
            case 803:
                Log.d("RecorderController", "next output file started", new Object[0]);
                VideoModule videoModule = VideoModule.this;
                C3134a c3134a = videoModule.mUserRecordSetting.f15705i;
                if (c3134a.f27439a != null) {
                    videoModule.saveVideo(false, false, c3134a);
                    videoModule.mUserRecordSetting.f15710n = null;
                }
                B b11 = this.e;
                b11.f15710n = b11.f15709m;
                b11.f15709m = null;
                break;
            default:
                Log.w("RecorderController", C0644w3.i("onInfo what : ", i10), new Object[0]);
                break;
        }
    }

    public final void b() {
        synchronized (this.d) {
            try {
                if (this.f15815h == null) {
                    this.f15815h = MediaCodec.createPersistentInputSurface();
                    Log.d("RecorderController", "createRecordSurface: " + this.f15815h, new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041 A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:4:0x0007, B:6:0x000c, B:8:0x0012, B:10:0x001e, B:12:0x0036, B:13:0x003b, B:22:0x0062, B:24:0x0099, B:16:0x0041, B:18:0x0047, B:20:0x0053, B:21:0x005b, B:23:0x0078), top: B:28:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:4:0x0007, B:6:0x000c, B:8:0x0012, B:10:0x001e, B:12:0x0036, B:13:0x003b, B:22:0x0062, B:24:0x0099, B:16:0x0041, B:18:0x0047, B:20:0x0053, B:21:0x005b, B:23:0x0078), top: B:28:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        synchronized (this.d) {
            try {
                if (this.f15811a != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.f15811a.reset();
                    Log.d("RecorderController", "createRecorder: reset cost: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                } else if (L.f()) {
                    boolean z4 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (c3593b.e.P3()) {
                        vb.r rVar = new vb.r();
                        vb.n nVar = new vb.n();
                        rVar.f29364a = nVar;
                        this.f15811a = rVar;
                        nVar.f29329t = l4.C.f23454h;
                        if (L.f()) {
                            c3593b.e.getClass();
                        }
                        rVar.h();
                    } else if (!L.f()) {
                        boolean z7 = C3593b.f29847h;
                        if (C3593b.C0436b.f29857a.e.O3()) {
                            this.f15811a = new vb.s();
                        } else {
                            this.f15811a = new vb.v();
                        }
                    }
                    Log.d("RecorderController", "initializeRecorder: createRecorder " + this.f15811a, new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @SuppressLint({"InlinedApi"})
    public final int d(int i10) {
        B b4 = this.e;
        if (!b4.i() && !b4.h()) {
            int i11 = b4.b;
            if (i11 != 6) {
                return ((i11 == 5) && i10 == 24) ? 1 : 2;
            }
            if (i10 == 24) {
                return 4;
            }
            return i10 == 60 ? 16 : 8;
        }
        if (i10 == 24) {
            return 32;
        }
        if (i10 == 48) {
            return 128;
        }
        if (i10 == 60) {
            return 256;
        }
        return i10 == 120 ? 512 : 64;
    }

    public final Surface e() {
        Surface surface;
        synchronized (this.d) {
            surface = this.f15815h;
        }
        return surface;
    }

    public final void g(C1560b c1560b, boolean z4, Context context) {
        if (c1560b != null) {
            vb.p pVar = this.f15811a;
            if (pVar instanceof vb.v) {
                MediaRecorder mediaRecorder = ((vb.v) pVar).f29368a;
                c1560b.f15736g = L.f15593a;
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if ((D.a.b() || C2792a.e()) && c1560b.f()) {
                    D.a aVar = new D.a();
                    aVar.f1835a = null;
                    if (D.a.b() || C2792a.e()) {
                        aVar.f1835a = new AudioParaManger(mediaRecorder, context);
                    }
                    c1560b.b = aVar;
                    c1560b.a(context, z4);
                    return;
                }
                return;
            }
            pVar.o();
            AudioParaManger.TuneListener tuneListenerG = this.f15811a.g();
            c1560b.f15736g = L.f15593a;
            c1560b.f15752w = tuneListenerG;
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if ((D.a.b() || C2792a.e()) && c1560b.f()) {
                D.a aVar2 = new D.a();
                aVar2.f1835a = null;
                if (D.a.b() || C2792a.e()) {
                    aVar2.f1835a = new AudioParaManger((AudioRecord) null, context);
                }
                c1560b.b = aVar2;
                c1560b.a(context, z4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d7 A[Catch: all -> 0x00bd, Exception -> 0x012c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x012c, blocks: (B:27:0x00a1, B:39:0x00cb, B:45:0x00d7), top: B:84:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a8 A[Catch: all -> 0x0127, TryCatch #5 {all -> 0x0127, blocks: (B:47:0x0114, B:56:0x013f, B:59:0x0150, B:60:0x0159, B:62:0x015d, B:63:0x0163, B:64:0x017c, B:74:0x01f2, B:76:0x01f6, B:77:0x0216, B:80:0x022d, B:70:0x01a2, B:72:0x01a8, B:73:0x01b6), top: B:92:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f6 A[Catch: all -> 0x0127, TryCatch #5 {all -> 0x0127, blocks: (B:47:0x0114, B:56:0x013f, B:59:0x0150, B:60:0x0159, B:62:0x015d, B:63:0x0163, B:64:0x017c, B:74:0x01f2, B:76:0x01f6, B:77:0x0216, B:80:0x022d, B:70:0x01a2, B:72:0x01a8, B:73:0x01b6), top: B:92:0x0048 }] */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final p h(boolean z4, C1560b c1560b, Context context, int i10, boolean z7) {
        long j10;
        Object obj;
        p pVar;
        long j11;
        vb.q qVarL;
        p pVar2;
        vb.q qVar;
        ContentValues contentValues;
        G.b();
        Log.d("RecorderController", "initializeRecorder>>startRecorder = " + z4, new Object[0]);
        B b4 = this.e;
        if (b4 != null && b4.i() && z7) {
            Log.d("RecorderController", "initializeRecorder: 8KCamcorder not support preCreate", new Object[0]);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        p pVar3 = new p();
        Object obj2 = this.d;
        synchronized (obj2) {
            try {
                try {
                    if (this.b != null) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        try {
                            j10 = jCurrentTimeMillis;
                        } catch (InterruptedException e) {
                            e = e;
                            j10 = jCurrentTimeMillis;
                        }
                        try {
                            this.b.await(1000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException e2) {
                            e = e2;
                            Log.w("RecorderController", e);
                        }
                        Log.d("RecorderController", C0594m2.d(jCurrentTimeMillis2, new StringBuilder("waitLastStopDone: waitTime=")), new Object[0]);
                    } else {
                        j10 = jCurrentTimeMillis;
                    }
                    b();
                    c();
                    pVar3.f15785c = true;
                    this.f15811a.d(this.f15815h);
                    g(c1560b, z4, context);
                    try {
                        qVarL = l(i10, c1560b.e(), c1560b.c(), c1560b.d());
                        try {
                            this.f15811a.j(qVarL);
                            if (z4) {
                                try {
                                    C3593b.C0436b.f29857a.getClass();
                                    if (!D.a.b() && !C2792a.e()) {
                                        c1560b.g(true);
                                    }
                                    try {
                                        if (this.e.f15705i.f27441f != null) {
                                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                                            B b10 = this.e;
                                            b10.f15711o = D.c(b10.f15708l.get(), this.e.f15711o, jCurrentTimeMillis3);
                                            B b11 = this.e;
                                            int i11 = b11.f15712p;
                                            int i12 = b11.f15708l.get();
                                            B b12 = this.e;
                                            obj = obj2;
                                            pVar = pVar3;
                                            j11 = j10;
                                            qVar = qVarL;
                                            try {
                                                b11.f15710n = D.f(b11, i11, i12, b12.f15711o, b12.f15704h, b12.i(), z4, true);
                                                B b13 = this.e;
                                                b13.f15705i.d = b13.f15710n;
                                            } catch (Exception e4) {
                                                e = e4;
                                                qVarL = qVar;
                                                String strA = "";
                                                if (e instanceof FileNotFoundException) {
                                                    strA = C3178b.a(this.e.f15705i.d());
                                                    this.f15815h = null;
                                                }
                                                Log.e("RecorderController", "prepare failed for " + this.e.f15705i.d() + ";" + strA, e);
                                                StringBuilder sb2 = new StringBuilder("prepare failed with param: ");
                                                sb2.append(qVarL);
                                                Log.e("RecorderController", sb2.toString(), new Object[0]);
                                                pVar2 = pVar;
                                                pVar2.f15785c = false;
                                                j();
                                            }
                                        } else {
                                            obj = obj2;
                                            pVar = pVar3;
                                            j11 = j10;
                                            qVar = qVarL;
                                        }
                                        this.e.f15705i.k(this.f15811a, z4);
                                        B b14 = this.e;
                                        contentValues = b14.f15710n;
                                        if (contentValues != null) {
                                            if (z4) {
                                                b14.f15714r = contentValues.getAsString("_data");
                                            } else {
                                                if (this.f15818k == null) {
                                                    this.f15818k = context.getCacheDir();
                                                }
                                                this.e.f15714r = new File(this.f15818k, this.e.f15710n.getAsString("_display_name")).getPath();
                                            }
                                        }
                                        i();
                                        this.e.f15705i.f27443h = this.f15811a.k();
                                        qVarL = qVar;
                                        pVar2 = pVar;
                                    } catch (Exception e7) {
                                        e = e7;
                                        obj = obj2;
                                        pVar = pVar3;
                                        j11 = j10;
                                        qVar = qVarL;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    obj = obj2;
                                    pVar = pVar3;
                                    j11 = j10;
                                    String strA2 = "";
                                    if (e instanceof FileNotFoundException) {
                                    }
                                    Log.e("RecorderController", "prepare failed for " + this.e.f15705i.d() + ";" + strA2, e);
                                    StringBuilder sb22 = new StringBuilder("prepare failed with param: ");
                                    sb22.append(qVarL);
                                    Log.e("RecorderController", sb22.toString(), new Object[0]);
                                    pVar2 = pVar;
                                    pVar2.f15785c = false;
                                    j();
                                    if (pVar2.f15785c) {
                                    }
                                    Log.d("RecorderController", C0594m2.d(j11, new StringBuilder("initializeRecorder<<time=")), new Object[0]);
                                    return pVar2;
                                }
                            } else {
                                if (this.e.f15705i.f27441f != null) {
                                }
                                this.e.f15705i.k(this.f15811a, z4);
                                B b142 = this.e;
                                contentValues = b142.f15710n;
                                if (contentValues != null) {
                                }
                                i();
                                this.e.f15705i.f27443h = this.f15811a.k();
                                qVarL = qVar;
                                pVar2 = pVar;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            obj = obj2;
                            pVar = pVar3;
                            j11 = j10;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        obj = obj2;
                        pVar = pVar3;
                        j11 = j10;
                        qVarL = null;
                    }
                    if (pVar2.f15785c) {
                        Log.d("RecorderController", "initializeRecorder: recordSurface = " + E.c(this.f15815h), new Object[0]);
                        pVar2.f15784a = this.f15811a;
                        pVar2.b = qVarL;
                    }
                    Log.d("RecorderController", C0594m2.d(j11, new StringBuilder("initializeRecorder<<time=")), new Object[0]);
                    return pVar2;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
        throw th;
    }

    public final void i() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f15811a.prepare();
        this.f15811a.m(this);
        this.f15811a.b(this);
        this.f15811a.p(this);
        Log.d("RecorderController", C0594m2.d(jCurrentTimeMillis, new StringBuilder("prepareRecorder: prepare cost: ")), new Object[0]);
    }

    public final void j() {
        vb.p pVar;
        Log.v("RecorderController", "releaseRecorder");
        synchronized (this.d) {
            pVar = this.f15811a;
            this.f15811a = null;
        }
        if (pVar != null) {
            this.e.a();
            Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0648x2(pVar, 19));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x065b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vb.q l(int i10, boolean z4, int[] iArr, float f10) {
        boolean z7;
        int i11;
        HashMap mapI0;
        String str;
        int iB;
        MediaCodecInfo mediaCodecInfoK;
        int i12;
        boolean z10;
        boolean z11;
        q.a aVar = new q.a();
        boolean z12 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zV3 = c3593b.e.V3();
        B b4 = this.e;
        boolean z13 = zV3 && (b4.h() || b4.i());
        vb.q qVar = aVar.f29363a;
        qVar.f29361y = z13;
        ArrayList arrayList = new ArrayList();
        boolean zO = Xe.u.O(y.b, b4.f15704h);
        c3593b.w();
        boolean z14 = b4.j() || zO;
        qVar.f29340a = z14;
        qVar.f29359w = z4;
        qVar.f29360x = iArr;
        qVar.f29339B = f10;
        if (com.android.camera.data.data.h.G0(i10)) {
            if (z14) {
                qVar.f29342f = 5;
            }
        } else if (z14) {
            qVar.f29342f = 1;
        }
        CamcorderProfile camcorderProfile = b4.f15706j;
        qVar.f29348l = camcorderProfile.fileFormat;
        qVar.f29343g = camcorderProfile.videoCodec;
        Log.d("RecorderController", "setupRecorder: videoSize = " + b4.f15701c, new Object[0]);
        qVar.f29347k = new Size(b4.f15701c.getWidth(), b4.f15701c.getHeight());
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP == null) {
            Log.d("RecorderController", "setupRecorderParameter: cameraCapabilities is null", new Object[0]);
            return null;
        }
        int i13 = c0996gP.e;
        int iF = f(i13, b4);
        qVar.f29346j = iF;
        this.f15816i.f3430a.f3414h = iF;
        Log.d("RecorderController", C0644w3.i("setupRecorder: videoFrameRate = ", iF), new Object[0]);
        CamcorderProfile camcorderProfile2 = b4.f15706j;
        int i14 = camcorderProfile2.videoCodec;
        boolean z15 = 7 == i14;
        if (z15) {
            iB = C.b(camcorderProfile2, iF);
            int iD = d(iF);
            aVar.a(256, iD);
            Locale locale = Locale.ENGLISH;
            z7 = z15;
            Log.d("RecorderController", O.c(C0589l2.b(b4.f15706j.quality, iF, "setupRecorder(TrueColor): quality = ", ", framerate = ", ", bitrate = "), iB, iD, ", profile = 256, level = "), new Object[0]);
        } else {
            z7 = z15;
            if (5 == i14) {
                int iA = C.a(camcorderProfile2, iF);
                Log.d("RecorderController", C0644w3.i("setupRecorder: H265 bitrate = ", iA), new Object[0]);
                int i15 = !b4.i() ? 262144 : 1048576;
                int iV = c3593b.e.V();
                if (com.android.camera.data.data.j.H() && C0998h.i0(c0996gP) == 10) {
                    aVar.a(2, i15);
                    Log.d("RecorderController", "setupRecorder: cclock HEVCProfileMain10 & " + i15, new Object[0]);
                } else if (iV != -1 && C0998h.E3(c0996gP) && (com.android.camera.data.data.h.v0() || com.android.camera.data.data.h.t0())) {
                    aVar.a(iV, i15);
                    Locale locale2 = Locale.ENGLISH;
                    Log.d("RecorderController", B2.e(iV, i15, "setupRecorder: profile = ", ", level = "), new Object[0]);
                } else if (C0998h.D3(c0996gP) && com.android.camera.data.data.h.v0()) {
                    aVar.a(4096, i15);
                    Log.d("RecorderController", "setupRecorder: HEVCProfileMain10HDR10 & " + i15, new Object[0]);
                } else if (C0998h.F3(c0996gP) && com.android.camera.data.data.h.t0()) {
                    aVar.a(2, i15);
                    Log.d("RecorderController", "setupRecorder: HEVCProfileMain10 & " + i15, new Object[0]);
                } else if (C0998h.G3(c0996gP) && com.android.camera.data.data.h.u0()) {
                    aVar.a(2, i15);
                    Log.d("RecorderController", "setupRecorder: hdr10pro HEVCProfileMain10 & " + i15, new Object[0]);
                } else {
                    if (com.android.camera.data.data.o.X(i10) && C0998h.i0(c0996gP) == 10) {
                        if (com.android.camera.data.data.v.x(i10)) {
                            if (c0996gP.f7323k5 == null) {
                                J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.K3;
                                if (c0996gP.B0(j10.b())) {
                                    i12 = iA;
                                    Boolean bool = (Boolean) K.g(c0996gP.d, j10, K.f20871a);
                                    c0996gP.f7323k5 = Boolean.valueOf(bool != null && bool.booleanValue());
                                } else {
                                    i12 = iA;
                                    c0996gP.f7323k5 = Boolean.FALSE;
                                }
                            } else {
                                i12 = iA;
                            }
                            if (!c0996gP.f7323k5.booleanValue()) {
                            }
                        } else {
                            i12 = iA;
                        }
                        aVar.a(2, i15);
                        Log.d("RecorderController", "setupRecorder: hdr10pro HEVCProfileMain10 & " + i15, new Object[0]);
                    }
                    iB = i12;
                }
                i12 = iA;
                iB = i12;
            } else {
                int i16 = camcorderProfile2.videoBitRate;
                if (!C3594c.f29863i || (mediaCodecInfoK = k()) == null) {
                    i11 = i16;
                    mapI0 = C3593b.C0436b.f29857a.e.i0();
                    Locale locale3 = Locale.ENGLISH;
                    str = b4.b + ":" + b4.f15722z + "::";
                    if (mapI0.containsKey(str)) {
                        iB = i11;
                    } else {
                        Map map = (Map) mapI0.get(str);
                        int i17 = map.containsKey("videoBitRate") ? Integer.parseInt((String) map.get("videoBitRate")) : i11;
                        if (map.containsKey("sampleRate")) {
                            b4.f15706j.audioSampleRate = Integer.parseInt((String) map.get("sampleRate"));
                        }
                        iB = i17;
                    }
                    Log.d("RecorderController", C0644w3.i("setupRecorder: H264 bitrate = ", iB), new Object[0]);
                } else {
                    MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = mediaCodecInfoK.getCapabilitiesForType(MimeTypes.VIDEO_H264).profileLevels;
                    int length = codecProfileLevelArr.length;
                    int i18 = 0;
                    while (i18 < length) {
                        MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArr[i18];
                        i11 = i16;
                        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr2 = codecProfileLevelArr;
                        if (4096 == codecProfileLevel.level && 8 == codecProfileLevel.profile) {
                            aVar.a(8, 4096);
                            break;
                        }
                        i18++;
                        i16 = i11;
                        codecProfileLevelArr = codecProfileLevelArr2;
                    }
                    i11 = i16;
                    mapI0 = C3593b.C0436b.f29857a.e.i0();
                    Locale locale32 = Locale.ENGLISH;
                    str = b4.b + ":" + b4.f15722z + "::";
                    if (mapI0.containsKey(str)) {
                    }
                    Log.d("RecorderController", C0644w3.i("setupRecorder: H264 bitrate = ", iB), new Object[0]);
                }
            }
        }
        qVar.f29344h = iB;
        if (z14) {
            qVar.d = 320000;
            CamcorderProfile camcorderProfile3 = b4.f15706j;
            qVar.b = camcorderProfile3.audioChannels;
            qVar.e = camcorderProfile3.audioSampleRate;
            qVar.f29341c = camcorderProfile3.audioCodec;
        }
        if (b4.d) {
            if (i10 == 208) {
                b4.f15707k = Integer.parseInt("10000");
                ((C2295H) Z.a.i().v(C2295H.class)).getClass();
                b4.f15713q = Integer.parseInt(SessionDescription.SUPPORTED_SDP_VERSION) * 60000;
                Log.i("RecorderController", "setupRecorder: MODE_FILM_EXPOSUREDELAY. timeBetweenTimeLapseFrameCaptureMs = " + b4.f15707k + ", timeLapseDuration = " + b4.f15713q, new Object[0]);
            } else {
                C3593b c3593b2 = C3593b.C0436b.f29857a;
                if (c3593b2.q0() || c3593b2.r0()) {
                    b4.f15707k = Integer.parseInt(Z.a.i().l("pref_new_video_time_lapse_frame_interval_key", ((C2297J) Z.a.i().v(C2297J.class)).getDefaultValue(160)));
                    s0 s0VarI = Z.a.i();
                    ((C2295H) Z.a.i().v(C2295H.class)).getClass();
                    b4.f15713q = Integer.parseInt(s0VarI.l("pref_new_video_time_lapse_duration_key", SessionDescription.SUPPORTED_SDP_VERSION)) * 60000;
                    Log.i("RecorderController", "setupRecorder: timeBetweenTimeLapseFrameCaptureMs = " + b4.f15707k + ", timeLapseDuration " + b4.f15713q, new Object[0]);
                }
            }
            int i19 = b4.f15707k;
            if (i19 != 0) {
                qVar.f29349m = 1000.0d / ((double) i19);
            }
        } else if (!b4.j()) {
            if (172 == i10) {
                C3593b c3593b3 = C3593b.C0436b.f29857a;
                c3593b3.w();
                int i20 = b4.f15702f;
                qVar.f29346j = i20;
                int iD2 = ((i20 / b4.d()) / 2) * iB;
                if (b4.f15702f == 480 && b4.b == 6) {
                    iD2 = Math.min(iD2, Wb.f.e("camcorder.480fps.bitrate.max", 120000000));
                    Log.d("RecorderController", "setupRecorder: set enc-entropy-mode to CAVLC", new Object[0]);
                    arrayList.add("vendor.qti-ext-enc-entropy-mode.value=0");
                }
                if (b4.f15702f == 960 && b4.b == 5) {
                    c3593b3.e.getClass();
                }
                Log.d("RecorderController", C0644w3.i("setupRecorder: bitRate = ", iD2), new Object[0]);
                Log.d("RecorderController", "setupRecorder: setVideoEncodingBitRate_960 = " + iD2, new Object[0]);
                qVar.f29344h = iD2;
            }
            qVar.f29349m = b4.f15702f;
        } else if (iF > 0) {
            qVar.f29346j = iF;
            qVar.f29349m = iF;
            if (i10 == 162 && b4.f(i13)) {
                int i21 = b4.f15702f;
                qVar.f29346j = i21;
                qVar.f29344h = ((i21 / b4.d()) / 2) * iB;
            }
        }
        Log.d("RecorderController", "setupRecorder: maxDuration = " + b4.f15700a, new Object[0]);
        qVar.f29351o = b4.f15700a;
        Location locationC = q3.b.j().f27599a.c();
        if (locationC != null) {
            qVar.f29350n = new Pair<>(Float.valueOf((float) locationC.getLatitude()), Float.valueOf((float) locationC.getLongitude()));
        }
        int iE = Wb.f.e("camera.debug.video_max_size", 0);
        long j11 = D.j(iE, b4.f15715s);
        if (j11 > 0) {
            Log.v("RecorderController", "setupRecorder: maxFileSize = " + j11);
            qVar.f29352p = j11;
            if (j11 > 3670016000L) {
                arrayList.add("param-use-64bit-offset=1");
            }
        }
        C3593b c3593b4 = C3593b.C0436b.f29857a;
        if (!c3593b4.e.E2() || (iE <= 0 && j11 != 3670016000L)) {
            this.f15812c = false;
        } else {
            this.f15812c = true;
        }
        String str2 = b4.f15704h;
        if (Xe.u.O(y.b, str2) || Xe.u.O(y.f15822a, str2)) {
            c3593b4.w();
            if ("slow_motion_480".equals(b4.f15704h)) {
                arrayList.add("video-param-i-frames-interval=0.033");
            } else {
                String str3 = new DecimalFormat("0.000", new DecimalFormatSymbols(Locale.ENGLISH)).format(8.0d / ((double) ((Integer) b4.f15703g.getUpper()).intValue()));
                Log.d("RecorderController", N2.g("video-param-i-frames-interval=", str3), new Object[0]);
                arrayList.add("video-param-i-frames-interval=" + str3);
            }
        }
        if (i10 == 217) {
            Log.d("RecorderController", "video-param-i-frames-interval=0", new Object[0]);
            arrayList.add("video-param-i-frames-interval=0");
            qVar.f29344h = 80000000;
        }
        if (z7 || com.android.camera.data.data.j.H()) {
            arrayList.add("video-param-encoding-bframe=1");
        } else {
            arrayList.add("video-param-encoding-bframe=0");
        }
        C0491 c0491 = c3593b4.e;
        if (z7) {
            c0491.getClass();
        }
        if (com.android.camera.data.data.j.H()) {
            arrayList.add("video-param-encoding-file-type=4");
            z10 = true;
            qVar.f29356t = true;
        } else {
            z10 = true;
        }
        if (com.android.camera.data.data.o.X(i10)) {
            arrayList.add("video-param-encoding-file-type=5");
            qVar.f29357u = z10;
        }
        C1409a c1409a = (C1409a) Z.a.a().v(C1409a.class);
        if (c1409a.k(2) || c1409a.k(1) || b4.i() || b4.h()) {
            Log.d("RecorderController", "HDRstatus isHdr10PlusOn = " + c1409a.k(2) + ", isHdr10On = " + c1409a.k(1) + "，isVhdrOn = " + com.android.camera.data.data.j.c0(i10) + ",8k = " + b4.i(), new Object[0]);
            arrayList.add("vendor.mtk.venc.nal.length.prefer=1");
            arrayList.add("vendor.mtk.venc.nal.length.bytes=4");
        }
        if (c0996gP.w() == 0) {
            boolean z16 = C3593b.f29847h;
            if (c0491.O3() && c0491.d5() && c0491.Y2() && com.android.camera.data.data.o.J()) {
                z11 = true;
                if (com.android.camera.data.data.h.A(i10, true)) {
                    int i22 = b4.f15716t;
                    if (i22 == 0 || i22 == 180) {
                        arrayList.add("video-param-mirror-state=2");
                    } else {
                        arrayList.add("video-param-mirror-state=1");
                    }
                }
            } else {
                z11 = true;
            }
        }
        qVar.f29353q = b4.f15716t;
        qVar.f29355s = c1409a.k(2);
        qVar.f29354r = arrayList;
        qVar.f29358v = com.android.camera.data.data.o.A(i10);
        c0491.getClass();
        qVar.f29362z = false;
        String str4 = l4.C.b;
        qVar.f29338A = (str4 == null || !str4.equals(l4.C.e)) ? false : z11;
        return qVar;
    }

    public final vb.q m() {
        int iB;
        MediaCodecInfo mediaCodecInfoK;
        boolean z4;
        q.a aVar = new q.a();
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zV3 = c3593b.e.V3();
        vb.q qVar = aVar.f29363a;
        qVar.f29361y = zV3;
        ArrayList arrayList = new ArrayList();
        B b4 = this.e;
        boolean zO = Xe.u.O(y.b, b4.f15704h);
        c3593b.w();
        boolean z10 = b4.j() || zO;
        qVar.f29340a = z10;
        CamcorderProfile camcorderProfile = b4.f15706j;
        qVar.f29348l = camcorderProfile.fileFormat;
        qVar.f29343g = camcorderProfile.videoCodec;
        Log.d("RecorderController", "setupRecorder: videoSize = " + b4.f15701c, new Object[0]);
        qVar.f29347k = new Size(b4.f15701c.getWidth(), b4.f15701c.getHeight());
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP == null) {
            Log.d("RecorderController", "setupRecorderParameter: cameraCapabilities is null", new Object[0]);
            return null;
        }
        int iF = f(c0996gP.e, b4);
        qVar.f29346j = iF;
        this.f15816i.f3430a.f3414h = iF;
        Log.d("RecorderController", C0644w3.i("setupRecorder: videoFrameRate = ", iF), new Object[0]);
        C0491 c0491 = c3593b.e;
        if (c0491.h5() && com.android.camera.data.data.h.b1()) {
            iB = C.b(b4.f15706j, iF);
            int iD = d(iF);
            aVar.a(256, iD);
            Locale locale = Locale.ENGLISH;
            Log.d("RecorderController", O.c(C0589l2.b(b4.f15706j.quality, iF, "setupRecorder(TrueColor): quality = ", ", framerate = ", ", bitrate = "), iB, iD, ", profile = 256, level = "), new Object[0]);
        } else {
            CamcorderProfile camcorderProfile2 = b4.f15706j;
            if (5 == camcorderProfile2.videoCodec) {
                Size size = C.b;
                int iA = C.a(camcorderProfile2, camcorderProfile2.videoFrameRate);
                Log.d("RecorderController", C0644w3.i("setupRecorder: H265 bitrate = ", iA), new Object[0]);
                int iV = c0491.V();
                if (iV != -1 && C0998h.E3(c0996gP) && (com.android.camera.data.data.h.v0() || com.android.camera.data.data.h.t0())) {
                    aVar.a(iV, 262144);
                    Locale locale2 = Locale.ENGLISH;
                    Log.d("RecorderController", K2.j.g(iV, "setupRecorder: profile = ", ", level = 262144"), new Object[0]);
                } else if (C0998h.D3(c0996gP) && com.android.camera.data.data.h.v0()) {
                    aVar.a(4096, 262144);
                    Log.d("RecorderController", "setupRecorder: HEVCProfileMain10HDR10 & 262144", new Object[0]);
                } else if (C0998h.F3(c0996gP) && com.android.camera.data.data.h.t0()) {
                    aVar.a(2, 262144);
                    Log.d("RecorderController", "setupRecorder: HEVCProfileMain10 & 262144", new Object[0]);
                } else if (C0998h.G3(c0996gP) && com.android.camera.data.data.h.u0()) {
                    aVar.a(2, 262144);
                    Log.d("RecorderController", "setupRecorder: hdr10pro HEVCProfileMain10 & 262144", new Object[0]);
                }
                iB = iA;
            } else {
                iB = camcorderProfile2.videoBitRate;
                if (C3594c.f29863i && (mediaCodecInfoK = k()) != null) {
                    MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr = mediaCodecInfoK.getCapabilitiesForType(MimeTypes.VIDEO_H264).profileLevels;
                    int length = codecProfileLevelArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        }
                        MediaCodecInfo.CodecProfileLevel codecProfileLevel = codecProfileLevelArr[i10];
                        if (4096 == codecProfileLevel.level && 8 == codecProfileLevel.profile) {
                            aVar.a(8, 4096);
                            break;
                        }
                        i10++;
                    }
                }
                Log.d("RecorderController", C0644w3.i("setupRecorder: H264 bitrate = ", iB), new Object[0]);
            }
        }
        qVar.f29344h = iB;
        if (z10) {
            qVar.d = 320000;
            CamcorderProfile camcorderProfile3 = b4.f15706j;
            qVar.b = camcorderProfile3.audioChannels;
            qVar.e = camcorderProfile3.audioSampleRate;
            qVar.f29341c = camcorderProfile3.audioCodec;
        }
        if (!b4.j()) {
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            c3593b2.w();
            int i11 = b4.f15702f;
            qVar.f29346j = i11;
            int iD2 = ((i11 / b4.d()) / 2) * iB;
            if (b4.f15702f == 480 && b4.b == 6) {
                iD2 = Math.min(iD2, Wb.f.e("camcorder.480fps.bitrate.max", 120000000));
                Log.d("RecorderController", "setupRecorder: set enc-entropy-mode to CAVLC", new Object[0]);
                arrayList.add("vendor.qti-ext-enc-entropy-mode.value=0");
            }
            if (b4.f15702f == 960 && b4.b == 5) {
                c3593b2.e.getClass();
            }
            Log.d("RecorderController", C0644w3.i("setupRecorder: bitRate = ", iD2), new Object[0]);
            qVar.f29344h = iD2;
            qVar.f29349m = b4.f15702f;
        } else if (iF > 0) {
            qVar.f29346j = iF;
            qVar.f29349m = iF;
            qVar.f29344h = ((b4.f15702f / b4.d()) / 2) * iB;
        }
        Log.d("RecorderController", "setupRecorder: maxDuration = " + b4.f15700a, new Object[0]);
        qVar.f29351o = b4.f15700a;
        int iE = Wb.f.e("camera.debug.video_max_size", 0);
        long j10 = D.j(iE, b4.f15715s);
        if (j10 > 0) {
            Log.v("RecorderController", "setupRecorder: maxFileSize = " + j10);
            qVar.f29352p = j10;
            if (j10 > 3670016000L) {
                arrayList.add("param-use-64bit-offset=1");
            }
        }
        C3593b c3593b3 = C3593b.C0436b.f29857a;
        if (!c3593b3.e.E2() || (iE <= 0 && j10 != 3670016000L)) {
            z4 = true;
            this.f15812c = false;
        } else {
            z4 = true;
            this.f15812c = true;
        }
        c3593b3.w();
        String str = new DecimalFormat("0.000", new DecimalFormatSymbols(Locale.ENGLISH)).format(8.0d / ((double) ((Integer) b4.f15703g.getUpper()).intValue()));
        Log.d("RecorderController", N2.g("video-param-i-frames-interval=", str), new Object[0]);
        arrayList.add("video-param-i-frames-interval=" + str);
        qVar.f29353q = b4.f15716t;
        qVar.f29355s = ((C1409a) Z.a.a().v(C1409a.class)).k(2);
        qVar.f29354r = arrayList;
        String str2 = l4.C.b;
        if (str2 == null || !str2.equals(l4.C.e)) {
            z4 = false;
        }
        qVar.f29338A = z4;
        return qVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(int i10, B b4) {
        boolean z4;
        B b10 = this.e;
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.X3()) {
            e0.q qVarF = Z.a.f();
            z4 = com.android.camera.data.data.j.w(qVarF.B(qVarF.f21573r));
        }
        boolean z10 = c3593b.e.Y3() && com.android.camera.data.data.m.e(b4.b);
        if (z4 || z10) {
            int iF = f(i10, b4);
            int i11 = b4.b;
            c3593b.e.getClass();
            Log.d("ThermalHelper", "notifyThermalRecordStart: quality = " + i11 + ", fps = " + iF, new Object[0]);
            Intent intent = new Intent();
            intent.setPackage("com.miui.powerkeeper");
            intent.setAction("record_start");
            intent.putExtra("quality", i11);
            intent.putExtra("fps", iF);
            Global.getApplication().sendBroadcast(intent);
            Log.v("RecorderController", "notifyThermalRecordStart");
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            vb.p pVar = this.f15811a;
            if (pVar == null) {
                return false;
            }
            pVar.start();
            e0.q qVarF2 = Z.a.f();
            if (com.android.camera.data.data.j.M(qVarF2.B(qVarF2.f21573r)) && ((Y) Z.a.a().v(Y.class)).k()) {
                b10.f15720x = SystemClock.elapsedRealtimeNanos();
                b10.f15721y = 0L;
                this.f15819l.c(this.f15821n, Schedulers.io(), 13000L);
            }
            Log.d("RecorderController", "startRecorder: videoFile = " + b4.f15705i + " uri = " + b4.f15705i.f27439a + " cost = " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            u uVar = this.f15813f;
            uVar.f15803j = true;
            uVar.f15801h = false;
            if (com.android.camera.data.data.o.T() && !D.a.b() && com.android.camera.data.data.j.q()) {
                String str = j.f15768h;
                j.b.f15774a.c();
            }
            return true;
        } catch (IllegalStateException e) {
            LogK.e("RecorderController", "could not start recorder: " + e.getMessage());
            if (com.android.camera.data.data.o.T()) {
                C3593b.C0436b.f29857a.getClass();
                if (!D.a.b() && com.android.camera.data.data.j.q()) {
                    String str2 = j.f15768h;
                    j.b.f15774a.c();
                }
            }
            a aVar = this.f15814g.get();
            if (aVar != null) {
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0616r0(aVar, 22));
            }
            return false;
        }
    }

    @Override // vb.p.a
    public final void onError(int i10, int i11) {
        Locale locale = Locale.ENGLISH;
        LogK.e("RecorderController", "MediaRecorder error. what=" + i10 + " extra=" + i11);
        this.f15817j.d(i10);
    }
}
