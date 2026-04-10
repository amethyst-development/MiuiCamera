package v3;

import A.C0548d1;
import A.C0644w3;
import A.M;
import A.M2;
import A.O;
import A3.C0704l;
import C3.Y;
import P5.T;
import V3.InterfaceC1087o0;
import V3.O0;
import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.location.Location;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.opengl.EGLContext;
import android.os.SystemClock;
import android.util.Size;
import cc.C1439d;
import com.android.camera.AutoLockManager;
import com.android.camera.R;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.C1540c;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.J;
import com.android.camera.module.K;
import com.google.android.exoplayer2.util.MimeTypes;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.Callable;
import l4.E;
import s3.C3305a;
import u3.C3407c;
import w7.C3593b;

/* JADX INFO: renamed from: v3.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3468l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<J> f28966a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3407c f28967c;
    public long d;
    public CountDownTimerC3469m e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f28968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f28969g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Disposable f28970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f28971i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f28972j;
    public final ArrayList<b> b = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f28973k = new a();

    /* JADX INFO: renamed from: v3.l$a */
    public class a implements C3407c.a {
        public a() {
        }

        @Override // u3.e.a
        public final void a(u3.e eVar, boolean z4) {
            C3468l c3468l;
            WeakReference<J> weakReference;
            K moduleCallback;
            Log.v("LiveMediaManager", "onStopped: encoder=" + eVar + " muxerStopped:" + z4);
            if (!z4 || (weakReference = (c3468l = C3468l.this).f28966a) == null || weakReference.get() == null || (moduleCallback = c3468l.f28966a.get().getModuleCallback()) == null) {
                return;
            }
            synchronized (c3468l) {
                try {
                    if (!c3468l.b.isEmpty()) {
                        b bVarRemove = c3468l.b.remove(0);
                        Log.d("LiveMediaManager", "executeSaveTask: " + bVarRemove.f28975a, new Object[0]);
                        Location locationC = q3.b.j().f27599a.c();
                        if (locationC == null) {
                            locationC = q3.b.j().f27599a.e();
                        }
                        int iB = r9.d.b();
                        if (bVarRemove.f28976c == null) {
                            E.a aVar = new E.a();
                            aVar.f23474r = bVarRemove.f28975a;
                            aVar.f23476t = bVarRemove.b;
                            aVar.f23477u = true;
                            aVar.f23517l = locationC;
                            aVar.f23479w = iB;
                            moduleCallback.L2().f(aVar.a());
                        } else {
                            E.a aVar2 = new E.a();
                            aVar2.f23509a = bVarRemove.f28976c;
                            aVar2.f23474r = bVarRemove.f28975a;
                            aVar2.f23476t = bVarRemove.b;
                            aVar2.f23477u = true;
                            aVar2.f23478v = false;
                            aVar2.f23517l = locationC;
                            aVar2.f23479w = iB;
                            aVar2.f23475s = null;
                            aVar2.f23480x = null;
                            moduleCallback.L2().e(aVar2.a(), false);
                        }
                    }
                    Camera2Module camera2Module = (Camera2Module) c3468l.f28966a.get();
                    if (camera2Module != null) {
                        camera2Module.doLaterReleaseIfNeed();
                    }
                } finally {
                }
            }
        }

        @Override // u3.C3407c.b
        public final void b(Uri uri, String str, ContentValues contentValues) {
            C3468l c3468l = C3468l.this;
            c3468l.getClass();
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("save_cover", Boolean.FALSE);
            b bVar = new b();
            bVar.f28975a = str;
            bVar.b = contentValues;
            bVar.f28976c = uri;
            synchronized (c3468l) {
                c3468l.b.add(bVar);
            }
        }

        @Override // u3.C3407c.b
        @JacocoForceIgnore
        public final void c(String str, ContentValues contentValues) {
            C3468l c3468l = C3468l.this;
            c3468l.getClass();
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("save_cover", Boolean.FALSE);
            b bVar = new b();
            bVar.f28975a = str;
            bVar.b = contentValues;
            synchronized (c3468l) {
                c3468l.b.add(bVar);
            }
        }

        @Override // u3.e.a
        public final void d() {
            Log.v("LiveMediaManager", "onStoppedError");
            O0 o0A = O0.a();
            if (o0A != null) {
                o0A.we();
            }
        }

        @Override // u3.C3407c.b
        public final void onStop() {
            C3468l.this.c(true);
            C1439d.f().r();
        }
    }

    /* JADX INFO: renamed from: v3.l$b */
    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f28975a;
        public ContentValues b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uri f28976c;
    }

    public C3468l(CaptureModule captureModule) {
        this.f28966a = new WeakReference<>(captureModule);
    }

    public final void a() {
        Disposable disposable = this.f28970h;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.f28970h.dispose();
        this.f28972j = true;
        this.f28970h = null;
    }

    @JacocoForceIgnore
    public final void b(final boolean z4) {
        final J j10 = this.f28966a.get();
        if (j10 == null) {
            this.f28971i = false;
            this.f28972j = false;
            return;
        }
        Log.d("LiveMediaManager", "onStartRecorderFail: is main thread: " + Xb.G.c(), new Object[0]);
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Runnable() { // from class: v3.k
            /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                C3468l c3468l = this.f28964a;
                J j11 = j10;
                boolean z7 = z4;
                c3468l.f28971i = false;
                c3468l.f28972j = false;
                if (j11.getCameraManager().x0()) {
                    boolean z10 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.z3()) {
                        j11.getZoomManager().x2(false);
                    }
                }
                InterfaceC1087o0.impl().ifPresent(new C0704l(c3468l.f28968f, 3));
                O0.impl().ifPresent(new C0548d1(z7, 10));
            }
        });
        j10.getUserEventMgr().enableCameraControls(true);
        C1540c.a();
        C3407c c3407c = this.f28967c;
        c3407c.b.d();
        c3407c.c(2);
        c3407c.g();
    }

    public final void c(boolean z4) {
        WeakReference<J> weakReference = this.f28966a;
        J j10 = weakReference.get();
        if (j10 != null) {
            if (!z4) {
                j10.playCameraSound(2);
            } else {
                if (weakReference.get().getModuleState().isPaused()) {
                    return;
                }
                j10.playCameraSound(3);
            }
        }
    }

    @SuppressLint({"CheckResult"})
    public final void d() {
        final J j10 = this.f28966a.get();
        if (j10 == null) {
            return;
        }
        S3.b.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.d(14));
        j10.getModuleCallback().Fb().a(ya.g.class);
        j10.getCameraManager().a1(true);
        Log.v("LiveMediaManager", "startVideoRecording");
        Locale locale = Locale.ENGLISH;
        M2.g("LiveMediaManager", "startVideoRecording: mode=normal");
        C1540c.b();
        if (this.f28967c == null) {
            this.f28967c = new C3407c();
        }
        Size size = ((Camera2Module) this.f28966a.get()).mLoadStreamSizeBase.f28980C;
        Log.d("LiveMediaManager", C0644w3.j("startVideoRecording params size ", size), new Object[0]);
        final ContentValues contentValuesE = com.android.camera.module.video.D.e(size.getWidth(), size.getHeight(), com.android.camera.module.video.D.h(Global.getContext().getString(R.string.gvc)));
        a();
        this.f28971i = true;
        this.f28970h = Observable.fromCallable(new Callable() { // from class: v3.i
            /* JADX WARN: Removed duplicated region for block: B:32:0x0102  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0043  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object call() {
                Ge.a aVar;
                boolean z4;
                String str;
                boolean zB;
                MediaCodecInfo[] mediaCodecInfoArr;
                int i10;
                C3468l c3468l = this.f28961a;
                c3468l.getClass();
                Log.d("LiveMediaManager", "startVideoRecording: init start >>>", new Object[0]);
                J j11 = j10;
                Ge.a aVarD = j11.getModuleCallback().Cf().f27132p.d();
                if (aVarD == Ge.a.b) {
                    boolean z7 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    boolean zC = Wb.f.c("debug.config.video.p3.encode.support", false);
                    Log.d("LiveMediaManager", O.b("isDisplayP3VideoEncodingEnabled: ", zC), new Object[0]);
                    aVar = !zC ? Ge.a.f3097a : aVarD;
                }
                C3407c c3407c = c3468l.f28967c;
                int i11 = ((C3305a) j11.getAppStateMgr()).f28147c;
                EGLContext eGLContext = j11.getModuleCallback().Cf().f27132p.f1146h;
                c3407c.getClass();
                if (5 == com.android.camera.data.data.h.S()) {
                    MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                    int i12 = 0;
                    boolean z10 = false;
                    while (i12 < codecInfos.length && !z10) {
                        MediaCodecInfo mediaCodecInfo = codecInfos[i12];
                        if (mediaCodecInfo.isEncoder()) {
                            mediaCodecInfoArr = codecInfos;
                            Log.d("LiveMediaRecorder", "codec.name = " + mediaCodecInfo.getName(), new Object[0]);
                            if (mediaCodecInfo.getName().toLowerCase(Locale.ENGLISH).contains("hevc")) {
                                i10 = 1;
                                z10 = true;
                            }
                            i12 += i10;
                            codecInfos = mediaCodecInfoArr;
                        } else {
                            mediaCodecInfoArr = codecInfos;
                        }
                        i10 = 1;
                        i12 += i10;
                        codecInfos = mediaCodecInfoArr;
                    }
                    z4 = true;
                    Log.d("LiveMediaRecorder", O.b("isH265EncodingSupported(): ", z10), new Object[0]);
                    if (z10) {
                        str = MimeTypes.VIDEO_H265;
                    }
                    zB = c3407c.b(contentValuesE, i11, eGLContext, aVarD, aVar, str, c3468l.f28973k, true, 1.0f);
                    Log.d("LiveMediaManager", "startVideoRecording: init end <<<", new Object[0]);
                    boolean zH = c3468l.f28967c.h(c3468l.f28969g, com.android.camera.data.data.h.G0(j11.getModuleIndex()));
                    Log.d("LiveMediaManager", M.f("startVideoRecording: init success: ", "、start success: ", zB, zH), new Object[0]);
                    if (zB || !zH) {
                        z4 = false;
                    }
                    return Boolean.valueOf(z4);
                }
                z4 = true;
                str = MimeTypes.VIDEO_H264;
                zB = c3407c.b(contentValuesE, i11, eGLContext, aVarD, aVar, str, c3468l.f28973k, true, 1.0f);
                Log.d("LiveMediaManager", "startVideoRecording: init end <<<", new Object[0]);
                boolean zH2 = c3468l.f28967c.h(c3468l.f28969g, com.android.camera.data.data.h.G0(j11.getModuleIndex()));
                Log.d("LiveMediaManager", M.f("startVideoRecording: init success: ", "、start success: ", zB, zH2), new Object[0]);
                if (zB) {
                    z4 = false;
                }
                return Boolean.valueOf(z4);
            }
        }).subscribeOn(Schedulers.single()).observeOn(CameraSchedulers.sMainThreadScheduler).doOnDispose(new Action() { // from class: v3.j
            @Override // io.reactivex.functions.Action
            public final void run() {
                this.f28963a.b(true);
            }
        }).doOnComplete(new Y(this, 2)).unsubscribeOn(Schedulers.single()).subscribe(new T(1, this, j10));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        J j10 = this.f28966a.get();
        if (j10 == null || !this.f28968f) {
            return;
        }
        Locale locale = Locale.ENGLISH;
        M2.g("LiveMediaManager", "stopVideoRecording>> " + Boolean.TRUE);
        G4.a.f("long_press_record", Long.valueOf((SystemClock.uptimeMillis() - this.d) / 1000), null, "icon");
        j10.getModuleCallback().Fb().d(ya.g.class);
        j10.getCameraManager().a1(false);
        BaseModule baseModule = (BaseModule) j10;
        baseModule.lockScreenOrientation(false);
        if (j10.getCameraManager().u0()) {
            j10.getCameraManager().q0();
            baseModule.resetEvValue(false);
            if (j10.getCameraManager().I0() != null) {
                j10.getCameraManager().I0().v0(true);
            }
        }
        this.f28968f = false;
        C3407c c3407c = this.f28967c;
        boolean zI = c3407c != null ? c3407c.i(this.d) : true;
        Global.getContext().sendBroadcast(new Intent("com.android.camera.action.stop_video_recording"));
        j10.listenPhoneState(false);
        CountDownTimerC3469m countDownTimerC3469m = this.e;
        if (countDownTimerC3469m != null) {
            countDownTimerC3469m.cancel();
        }
        if (j10.getCameraManager().x0()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.z3()) {
                j10.getZoomManager().x2(false);
            }
        }
        if (j10.getModuleCallback() != null) {
            j10.getModuleCallback().setClickEnable(true);
        }
        O0 o0A = O0.a();
        if (o0A != null) {
            o0A.onFinish();
            if (!zI) {
                o0A.we();
            }
        }
        InterfaceC1087o0.impl().ifPresent(new C0704l(this.f28968f, 3));
        C1540c.a();
        j10.keepScreenOnAwhile();
        AutoLockManager.a().b();
    }
}
