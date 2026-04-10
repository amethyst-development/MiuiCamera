package Hc;

import A.B2;
import A.C;
import A.H1;
import A.N2;
import A.O1;
import A.RunnableC0553e1;
import A.RunnableC0567h0;
import A.RunnableC0650y;
import A.X;
import Bg.l;
import Gc.e;
import Hc.g;
import P5.AbstractC0984a;
import S3.g;
import Te.a;
import V1.A;
import V3.InterfaceC1077j0;
import V3.InterfaceC1079k0;
import V3.InterfaceC1083m0;
import V3.InterfaceC1088p;
import V3.L0;
import V3.c1;
import Xb.C1113c;
import Xb.t;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.camera.ActivityBase;
import com.android.camera.data.data.s;
import com.android.camera.effect.EffectController;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.C1540c;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.gl.MIGL;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.milab.videosdk.XmsAudioTrack;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import d0.C2188a;
import d0.C2190c;
import d0.k;
import f6.j;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Stack;
import o5.C3090f;
import rc.C3240f;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Gc.c {
    public final ActivityBase b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3434c;
    public g d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f3435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f3437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e.a f3438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f3439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f3440k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f3433a = {0.33f, 0.5f, 1.0f, 2.0f, 3.0f};
    public int e = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3441l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f3442m = new a();

    public class a {
        public a() {
        }

        public final void a(long j10, float f10) {
            L0 l0A;
            c1 c1VarA = c1.a();
            String strE = Ti.b.e((long) ((j10 * 1.0f) / f10));
            if (c1VarA != null) {
                c1VarA.updateRecordingTime(strE);
            }
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.f4() || (l0A = L0.a()) == null) {
                return;
            }
            l0A.tg(strE, null);
        }
    }

    public c(ActivityBase activityBase) {
        this.b = activityBase;
        this.f3434c = activityBase.getApplicationContext();
    }

    @Override // V3.InterfaceC1077j0
    public final void A0(String str) {
        this.f3439j = str;
        g gVar = this.f3435f;
        if (gVar != null) {
            gVar.b(str);
        }
    }

    @Override // Gc.e
    public final void B() {
        XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
        if (xmsTimeline == null || xmsTimeline.getStatus() == 0) {
            return;
        }
        xmsTimeline.stop();
        InterfaceC1088p.impl().ifPresent(new C(28));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0084  */
    @Override // Y3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B8(int i10, int i11, int i12) {
        g gVar = this.f3435f;
        ActivityBase activityBase = this.b;
        if (gVar == null) {
            WeakReference<ActivityBase> weakReference = new WeakReference<>(activityBase);
            C2190c c2190c = (C2190c) Z.a.g().v(C2190c.class);
            g.b bVar = new g.b();
            bVar.f3495a = weakReference;
            bVar.f3497f = this.f3437h;
            bVar.d = this.f3442m;
            bVar.b = 30;
            bVar.f3496c = Oc.a.f6184c;
            bVar.e = c2190c.a(activityBase.hashCode());
            g gVar2 = new g(bVar);
            this.d = gVar2;
            this.f3435f = gVar2;
        }
        g gVar3 = this.f3435f;
        gVar3.getClass();
        Log.d(gVar3.f3471a, B2.e(i10, i11, "initPreview size ", "x"), new Object[0]);
        if (gVar3.f3473f != Math.max(i10, i11) || gVar3.f3474g != Math.min(i10, i11)) {
            if (C3294f.f28108n) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    gVar3.f3473f = Math.min(i10, i11);
                    gVar3.f3474g = Math.max(i10, i11);
                } else {
                    gVar3.f3473f = Math.max(i10, i11);
                    gVar3.f3474g = Math.min(i10, i11);
                }
            }
        }
        gVar3.f3491x = false;
        this.f3435f.f3481n = this;
        setMaxDuration(Integer.parseInt(((C2188a) Z.a.g().v(C2188a.class)).getComponentValue(183)));
        EffectController.b bVarD = EffectController.q().d(activityBase);
        String str = bVarD != null ? bVarD.b : "";
        if (TextUtils.isEmpty(str)) {
            this.f3440k = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Oc.a.b);
            sb2.append(str);
            String str2 = File.separator;
            X.o(sb2, str2, str, str2, str);
            sb2.append(FUMediaConstants.IMAGE_FORMAT_PNG);
            this.f3440k = sb2.toString();
        }
        g gVar4 = this.f3435f;
        if (gVar4 != null) {
            String str3 = this.f3440k;
            gVar4.getClass();
            Log.d(gVar4.f3471a, N2.g("setFilterPath = ", str3), new Object[0]);
            gVar4.f3478k = str3;
        }
        setRecordSpeed(Integer.valueOf(s.b()).intValue());
        String[] strArrA = s.a();
        A0(strArrA[0].isEmpty() ? "" : strArrA[0]);
    }

    @Override // Gc.e
    @JacocoForceIgnore
    public final void G() {
        g gVar = this.d;
        if (gVar != null) {
            T0.c cVar = gVar.f3466C;
            if (cVar != null) {
                cVar.d();
                gVar.f3466C = null;
            }
            U0.a aVar = gVar.f3488u;
            if (aVar != null) {
                aVar.b();
                gVar.f3488u = null;
            }
        }
    }

    @Override // Gc.b
    public final int Kg() {
        g gVar = this.f3435f;
        if (gVar != null) {
            return gVar.d.size();
        }
        return 0;
    }

    @Override // Gc.e
    public final void S() {
        C1540c.a();
    }

    @Override // Gc.e
    public final void T(e.a aVar) {
        this.f3438i = aVar;
    }

    @Override // Y3.b
    public final void W() {
        Log.d("MiLiveProConfigChangesI", "prepare", new Object[0]);
        this.f3437h = new Handler(Looper.getMainLooper());
        l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0567h0(this, 3));
    }

    @Override // Gc.b
    public final boolean b7() {
        g gVar = this.f3435f;
        if (gVar != null) {
            return gVar.f3469F;
        }
        return true;
    }

    @Override // Gc.e
    public final void e() {
        if (this.f3435f == null || isRecording()) {
            return;
        }
        t.c(Oc.a.f6184c);
        if (!Wb.f.c("camera.debug.dump_milive", false)) {
            t.c(Oc.a.f6192m);
        }
        U.a.a(this.b.Zh());
        C1540c.b();
        this.f3435f.getClass();
        g gVar = this.f3435f;
        ActivityBase activityBase = gVar.b.get();
        if ((gVar.f3486s != 1 && gVar.f3486s != 8) || gVar.f3476i == null || gVar.f3478k == null || gVar.f3477j == null || gVar.f3468E == null || activityBase == null) {
            return;
        }
        gVar.f3467D = gVar.f3476i + new SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.ENGLISH).format(new Date()) + FUMediaConstants.VIDEO_FORMAT_MP4;
        LogK.i(gVar.f3471a, "startRecording path = " + gVar.f3467D + ",mFilterBitmapPath = " + gVar.f3478k + ",mAudioPath = " + gVar.f3477j + ",mCurSpeed = " + gVar.f3479l);
        gVar.d.clear();
        ((C2190c) Z.a.g().v(C2190c.class)).b(gVar.d, activityBase.hashCode());
        gVar.f3472c.t(new A3.B2(gVar, 2));
        gVar.d(gVar.f3482o);
    }

    @Override // Y3.c
    public final SurfaceTexture e3() {
        g gVar = this.f3435f;
        if (gVar == null) {
            Log.e("MiLiveProConfigChangesI", "genInputSurfaceTexture null", new Object[0]);
            return null;
        }
        StringBuilder sb2 = new StringBuilder("genInputSurfaceTexture videoRecordTime=");
        Stack<k> stack = gVar.d;
        sb2.append(com.xiaomi.microfilm.milive.b.a(stack));
        Log.d(gVar.f3471a, sb2.toString(), new Object[0]);
        if (stack.isEmpty()) {
            gVar.c(0);
            e eVar = gVar.f3484q;
            if (eVar != null) {
                eVar.cancel();
            }
        } else if (((C2190c) Z.a.g().v(C2190c.class)).b) {
            gVar.c(8);
        } else {
            gVar.c(3);
        }
        return null;
    }

    @Override // V3.InterfaceC1083m0
    public final float getRecordSpeed() {
        return this.f3436g;
    }

    @Override // V3.InterfaceC1083m0
    public final long getStartRecordingTime() {
        g gVar = this.f3435f;
        if (gVar != null) {
            return gVar.f3485r;
        }
        return 0L;
    }

    @Override // V3.InterfaceC1083m0
    public final long getTotalRecordingTime() {
        g gVar = this.f3435f;
        if (gVar != null) {
            return com.xiaomi.microfilm.milive.b.a(gVar.d);
        }
        return 0L;
    }

    @Override // Gc.b
    public final boolean isRecording() {
        return s() == 2;
    }

    @Override // Gc.b
    public final boolean isRecordingPaused() {
        return s() == 3;
    }

    @Override // Gc.e
    public final void j() {
        g gVar = this.f3435f;
        if (gVar != null) {
            if (gVar.f3486s == 2 || gVar.f3486s == 4) {
                Log.d(gVar.f3471a, "pauseRecording", new Object[0]);
                e eVar = gVar.f3484q;
                if (eVar != null) {
                    eVar.cancel();
                }
                LogK.i(gVar.f3471a, "pauseRecording");
                gVar.c(6);
                gVar.f3472c.t(new RunnableC0553e1(3));
                gVar.f3469F = false;
            }
            C1540c.a();
        }
    }

    @Override // Gc.e
    public final void m() {
        g gVar = this.f3435f;
        if (gVar != null) {
            if (gVar.f3486s == 2 || gVar.f3486s == 3) {
                LogK.i(gVar.f3471a, "stopRecording");
                e eVar = gVar.f3484q;
                if (eVar != null) {
                    eVar.cancel();
                }
                if (gVar.f3486s == 2) {
                    gVar.c(5);
                    gVar.f3472c.t(new RunnableC0650y(gVar, 5));
                } else if (gVar.d.isEmpty()) {
                    gVar.c(1);
                } else {
                    gVar.c(8);
                    if (gVar.f3486s == 9 || gVar.f3486s == 8) {
                        gVar.c(1);
                    }
                }
                gVar.f3469F = true;
            }
            C1540c.b();
        }
    }

    @Override // Gc.e
    public final void n() {
        if (this.f3435f == null || !isRecordingPaused()) {
            return;
        }
        C1540c.b();
        g gVar = this.f3435f;
        ActivityBase activityBase = gVar.b.get();
        if (gVar.f3486s != 3 || gVar.f3476i == null || gVar.f3478k == null || gVar.f3477j == null || gVar.f3468E == null || activityBase == null) {
            return;
        }
        LogK.i(gVar.f3471a, "resumeRecording path = " + gVar.f3476i + ",mFilterBitmapPath = " + gVar.f3478k + ",mAudioPath = " + gVar.f3477j + ",mCurSpeed = " + gVar.f3479l + ",segments = " + Arrays.toString(gVar.d.toArray()));
        gVar.c(7);
        ((C2190c) Z.a.g().v(C2190c.class)).b(gVar.d, activityBase.hashCode());
        gVar.f3472c.t(new H1(gVar, 6));
        gVar.d(gVar.f3482o);
    }

    @Override // Y3.b
    public final void onOrientationChanged(int i10, int i11, int i12) {
        int iMax;
        int iMin;
        if (this.e == i11 || isRecording()) {
            return;
        }
        this.e = i11;
        if (this.f3435f == null || !C3294f.z()) {
            return;
        }
        g gVar = this.f3435f;
        if (C3294f.f28108n) {
            iMax = Math.min(gVar.f3473f, gVar.f3474g);
            iMin = Math.max(gVar.f3473f, gVar.f3474g);
        } else {
            iMax = Math.max(gVar.f3473f, gVar.f3474g);
            iMin = Math.min(gVar.f3473f, gVar.f3474g);
        }
        if (iMax == gVar.f3473f && iMin == gVar.f3474g) {
            return;
        }
        gVar.f3473f = iMax;
        gVar.f3474g = iMin;
        Log.d(gVar.f3471a, "resetVideoSize size " + gVar.f3473f + "x" + gVar.f3474g, new Object[0]);
    }

    @Override // P5.AbstractC0984a.j
    @JacocoForceIgnore
    public final boolean onPreviewFrame(Image image, AbstractC0984a abstractC0984a, int i10) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    @Override // Gc.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSurfaceTextureUpdated(Q0.b bVar) {
        Rect rect;
        C3090f c3090f;
        ActivityBase activityBase;
        ActivityBase activityBase2;
        boolean z4;
        Q0.b bVar2 = bVar;
        C3090f c3090f2 = this.b.f11988k0;
        g gVar = this.d;
        if (gVar == null || c3090f2 == null) {
            return;
        }
        O5.d dVar = c3090f2.f27131o;
        if (bVar2 == null) {
            return;
        }
        int i10 = bVar2.f7951a;
        if (i10 == 8) {
            Q0.e eVar = (Q0.e) bVar2;
            rect = eVar.b;
            gVar.e.a(eVar.d, eVar.f7955c, rect);
            bVar2 = gVar.e;
        } else {
            rect = i10 == 6 ? ((Q0.g) bVar2).b : null;
        }
        ActivityBase activityBase3 = gVar.b.get();
        if (activityBase3 == null || (c3090f = activityBase3.f11988k0) == null) {
            return;
        }
        c3090f.h();
        if (rect == null || rect.isEmpty()) {
            return;
        }
        gVar.f3487t.lock();
        Te.a aVar = a.C0103a.f8632a;
        XmsTimeline xmsTimeline = aVar.d;
        if (xmsTimeline == null) {
            gVar.f3487t.unlock();
            return;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (aVar.c(xmsTimeline)) {
            activityBase = activityBase3;
        } else {
            aVar.f8629c.put(xmsTimeline, Boolean.TRUE);
            XmsContext.getInstance().setContext(activityBase3.getApplicationContext());
            XmsContext.getInstance().attachPreviewGLThread();
            XmsContext.getInstance().setPreviewRecordCallback(gVar.f3470G, true);
            xmsTimeline.setPreviewProfile(iWidth, iHeight, gVar.f3475h);
            gVar.f3468E = xmsTimeline.appendVideoTrack();
            XmsAudioTrack xmsAudioTrackAppendAudioTrack = xmsTimeline.appendAudioTrack();
            gVar.f3492y = xmsAudioTrackAppendAudioTrack;
            activityBase = activityBase3;
            xmsAudioTrackAppendAudioTrack.appendPreviewAudioClipWithFps(gVar.f3477j, gVar.f3475h);
            xmsTimeline.createRecordConsumer();
        }
        T0.c cVar = gVar.f3466C;
        if (cVar != null) {
            j jVar = cVar.b;
            if (jVar.f22005c != iWidth || jVar.d != iHeight || !gVar.f3491x) {
                gVar.f3491x = true;
                if (cVar != null) {
                    cVar.d();
                }
                gVar.f3466C = new T0.c(null, iWidth, iHeight, 0);
            }
        }
        if (gVar.f3486s == 0) {
            gVar.c(gVar.d.isEmpty() ? 1 : 3);
        }
        if (gVar.f3486s == 2 || gVar.f3486s == 7 || gVar.f3486s == 4) {
            if (EGL14.eglGetCurrentSurface(12377) == EGL14.EGL_NO_SURFACE) {
                Log.w(gVar.f3471a, "eglSurface is null ", new Object[0]);
                gVar.f3487t.unlock();
                return;
            }
            dVar.b.b(gVar.f3466C);
            dVar.f21996c.d();
            int i11 = bVar2.f7951a;
            if (i11 == 8) {
                dVar.f21996c.e(180.0f, 0.0f, 0.0f, 1.0f);
                float f10 = -rect.width();
                float f11 = (-rect.height()) - rect.top;
                P0.g gVar2 = dVar.f21996c;
                gVar2.h(f10, f11);
                gVar2.e(180.0f, 0.0f, 1.0f, 0.0f);
                gVar2.h(-rect.width(), 0.0f);
                if (C3290b.U()) {
                    gVar2.h(-rect.left, 0.0f);
                    activityBase2 = activityBase;
                    ((Q0.e) bVar2).f7955c = activityBase2.f11988k0.c();
                } else {
                    activityBase2 = activityBase;
                }
            } else {
                activityBase2 = activityBase;
                if (i11 == 6) {
                    int iF = C3294f.f(activityBase2);
                    Rect rectB = C3294f.B(iF, rect, C3294f.j());
                    if (iF == 90) {
                        ((Q0.g) bVar2).b = rectB;
                        dVar.f21996c.e(90.0f, 0.0f, 0.0f, 1.0f);
                        float f12 = -rectB.width();
                        P0.g gVar3 = dVar.f21996c;
                        gVar3.h(0.0f, f12);
                        gVar3.e(180.0f, 1.0f, 0.0f, 0.0f);
                        gVar3.h(0.0f, (-rectB.width()) - rectB.top);
                    } else if (iF == 270) {
                        ((Q0.g) bVar2).b = rectB;
                        dVar.f21996c.e(-90.0f, 0.0f, 0.0f, 1.0f);
                        float f13 = (-rectB.width()) - rectB.left;
                        P0.g gVar4 = dVar.f21996c;
                        gVar4.h(f13, 0.0f);
                        gVar4.e(180.0f, 1.0f, 0.0f, 0.0f);
                        gVar4.h(0.0f, (-rectB.height()) - rectB.top);
                    } else {
                        dVar.f21996c.e(180.0f, 0.0f, 0.0f, 1.0f);
                        float f14 = -rect.width();
                        float f15 = (-rect.height()) - rect.top;
                        P0.g gVar5 = dVar.f21996c;
                        gVar5.h(f14, f15);
                        gVar5.e(180.0f, 0.0f, 1.0f, 0.0f);
                        gVar5.h(-rect.width(), 0.0f);
                        if (C3290b.U()) {
                            gVar5.h(-rect.left, -rect.top);
                        }
                    }
                }
            }
            dVar.b(bVar2);
            GLES20.glFinish();
            dVar.f21996c.c();
            dVar.b.d();
            if (gVar.f3486s == 4) {
                int i12 = gVar.f3466C.b.f22004a;
                long timestamp = activityBase2.getSurfaceTexture().f6264c.getTimestamp();
                int i13 = iWidth / 4;
                int i14 = iHeight / 4;
                if (gVar.f3490w && !C3594c.d) {
                    if (gVar.f3488u instanceof U0.a) {
                        z4 = true;
                    } else {
                        gVar.f3488u = new U0.a();
                        z4 = false;
                    }
                    int[] iArr = gVar.f3489v;
                    String str = gVar.f3471a;
                    if (!z4) {
                        int iGlGenTextures = MIGL.glGenTextures(str);
                        GLES20.glBindTexture(3553, iGlGenTextures);
                        GLES20.glTexImage2D(3553, 0, 6408, i13, i14, 0, 6408, 5121, null);
                        int iGlGenFramebuffers = MIGL.glGenFramebuffers(str);
                        iArr[0] = iGlGenFramebuffers;
                        MIGL.glBindFramebuffer(iGlGenFramebuffers);
                        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iGlGenTextures, 0);
                        MIGL.glBindFramebuffer(0);
                    }
                    String str2 = Oc.a.f6192m;
                    if (!t.h(str2)) {
                        t.j(str2);
                    }
                    MIGL.glBindFramebuffer(iArr[0]);
                    GLES20.glViewport(0, 0, i13, i14);
                    gVar.f3488u.a(i12);
                    String strG = B2.g(str2, String.valueOf(timestamp), "dump.jpg");
                    Log.d(str, N2.g("dump ", strG), new Object[0]);
                    C3240f.b(-1, i13, i14, strG);
                    MIGL.glBindFramebuffer(0);
                }
            } else {
                xmsTimeline.feedPreview(0, 0, 0, iWidth, iHeight, true);
            }
            if (gVar.f3486s == 7 || gVar.f3486s == 4) {
                gVar.c(2);
            }
        }
        gVar.f3487t.unlock();
    }

    @Override // Y3.b
    public final void q7() {
        String str;
        Log.d("MiLiveProConfigChangesI", "initResource", new Object[0]);
        String str2 = X.g.f9968a;
        if (!t.h(str2) || !t.h(Oc.a.f6183a) || !t.h(Oc.a.f6184c) || !t.h(Oc.a.f6186g) || !t.h(Oc.a.f6187h) || !t.h(Oc.a.f6188i)) {
            t.j(str2, Oc.a.f6183a, Oc.a.f6184c, Oc.a.f6186g, Oc.a.f6187h, Oc.a.f6188i);
        }
        if (C3594c.f29867m) {
            str = "mi_music_global.zip";
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.w();
            str = "mi_music_cn.zip";
        }
        try {
            C1113c.m(this.f3434c, "live/".concat(str), Oc.a.f6186g);
        } catch (IOException e) {
            Log.w("MiLiveProConfigChangesI", e);
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        S3.g gVar = g.a.f8386a;
        gVar.a(Gc.c.class, this);
        gVar.a(InterfaceC1083m0.class, this);
        gVar.a(Gc.a.class, this);
        gVar.a(InterfaceC1079k0.class, this);
        gVar.a(InterfaceC1077j0.class, this);
        gVar.a(Gc.b.class, this);
    }

    @Override // Y3.b
    public final void reset() {
        g gVar = this.f3435f;
        if (gVar != null) {
            Log.d(gVar.f3471a, "reset", new Object[0]);
            Stack<k> stack = gVar.d;
            if (stack != null) {
                stack.clear();
            }
            gVar.c(1);
        }
    }

    @Override // Gc.e
    public final int s() {
        switch (this.f3441l) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
            case 7:
                return 4;
            case 8:
                return 5;
            case 9:
                return 6;
            default:
                return 0;
        }
    }

    @Override // V3.InterfaceC1083m0
    public final void setMaxDuration(long j10) {
        g gVar = this.f3435f;
        long j11 = j10 + 500;
        gVar.getClass();
        Log.d(gVar.f3471a, A.c(j11, "setMaxDuration = "), new Object[0]);
        gVar.f3480m = j11;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    @Override // V3.InterfaceC1083m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setRecordSpeed(int i10) {
        float f10;
        if (i10 >= 0) {
            float[] fArr = this.f3433a;
            f10 = i10 >= fArr.length ? 1.0f : fArr[i10];
        }
        this.f3436g = f10;
        g gVar = this.f3435f;
        if (gVar != null) {
            gVar.getClass();
            LogK.i(gVar.f3471a, "setSpeed = " + f10);
            gVar.f3479l = f10;
        }
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        S3.g gVar = g.a.f8386a;
        gVar.b(InterfaceC1077j0.class, this);
        gVar.b(InterfaceC1079k0.class, this);
        gVar.b(Gc.a.class, this);
        gVar.b(InterfaceC1083m0.class, this);
        gVar.b(Gc.b.class, this);
        gVar.b(Gc.c.class, this);
        Log.d("MiLiveProConfigChangesI", "release", new Object[0]);
        XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
        XmsContext.getInstance().cancelExport(xmsTimeline);
        XmsContext.getInstance().stop(xmsTimeline);
        this.b.f11988k0.t(new O1(this, 6));
        Handler handler = this.f3437h;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // Gc.b
    public final boolean v() {
        return this.f3435f != null && ((float) (System.currentTimeMillis() - this.f3435f.f3485r)) > (this.f3436g * 500.0f) + 100.0f;
    }

    @Override // Gc.e
    public final void x() {
        e.a aVar;
        g gVar = this.f3435f;
        if (gVar != null) {
            ActivityBase activityBase = gVar.b.get();
            if (gVar.f3486s == 3 && !gVar.d.empty() && activityBase != null) {
                k kVarPop = gVar.d.pop();
                ((C2190c) Z.a.g().v(C2190c.class)).b(gVar.d, activityBase.hashCode());
                long jA = com.xiaomi.microfilm.milive.b.a(gVar.d);
                a aVar2 = gVar.f3482o;
                if (aVar2 != null) {
                    long j10 = gVar.f3480m;
                    aVar2.a(Math.min(j10 - jA, j10), 1.0f);
                }
                Log.d(gVar.f3471a, "deletePreSegment = " + gVar.d.size(), new Object[0]);
                if (!TextUtils.isEmpty(kVarPop.getPath())) {
                    File file = new File(kVarPop.getPath());
                    if (file.exists() && file.isFile()) {
                        boolean zDelete = file.delete();
                        LogK.i(gVar.f3471a, "deletePreSegment success = " + zDelete);
                    }
                }
            }
            if (!this.f3435f.d.isEmpty() || (aVar = this.f3438i) == null) {
                return;
            }
            MiLiveModule miLiveModule = MiLiveModule.this;
            Log.d(miLiveModule.TAG, "onRecorderCancel", new Object[0]);
            miLiveModule.resetToIdle();
        }
    }

    @Override // V3.InterfaceC1077j0
    public final void zf() {
        this.f3439j = "";
        g gVar = this.f3435f;
        if (gVar != null) {
            gVar.b("");
            s.e(0L, null, null);
            if (this.b.f11991m) {
                C1540c.a();
            } else {
                U.a.a(this.b.Zh());
            }
        }
    }
}
