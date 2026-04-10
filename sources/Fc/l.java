package Fc;

import A.E2;
import A.N2;
import A.S;
import A.X;
import Fc.m;
import Gc.e;
import P5.AbstractC0984a;
import S3.g;
import V3.InterfaceC1077j0;
import V3.InterfaceC1079k0;
import V3.InterfaceC1083m0;
import V3.L0;
import V3.c1;
import Xb.C1113c;
import Xb.t;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.camera.ActivityBase;
import com.android.camera.data.data.s;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.C1540c;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.recordmediaprocess.OpenGlRender;
import d0.C2188a;
import d0.C2190c;
import f6.C2341f;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Stack;
import o5.C3090f;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements Gc.c {
    public m d;
    public m e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e.a f2862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ActivityBase f2863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f2864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f2865i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f2867k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f2868l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f2869m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2860a = "MiLiveConfigChangesImpl@" + hashCode();
    public final float[] b = {0.33f, 0.5f, 1.0f, 2.0f, 3.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2861c = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2866j = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f2870n = new a();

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

    public l(ActivityBase activityBase) {
        this.f2863g = activityBase;
        this.f2864h = activityBase.getApplicationContext();
    }

    @Override // V3.InterfaceC1077j0
    public final void A0(String str) {
        this.f2868l = str;
        m mVar = this.e;
        if (mVar != null) {
            mVar.d(str);
        }
    }

    @Override // Gc.e
    public final void B() {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0093  */
    @Override // Y3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B8(int i10, int i11, int i12) {
        m mVar = this.e;
        ActivityBase activityBase = this.f2863g;
        if (mVar == null) {
            C2190c c2190c = (C2190c) Z.a.g().v(C2190c.class);
            m.b bVar = new m.b();
            bVar.f2897a = activityBase;
            bVar.e = this;
            bVar.f2901h = this.f2865i;
            bVar.f2899f = this.f2870n;
            bVar.b = 14680064;
            bVar.f2898c = 30;
            bVar.d = Oc.a.f6184c;
            bVar.f2900g = c2190c.a(activityBase.hashCode());
            m mVar2 = new m(bVar);
            this.d = mVar2;
            this.e = mVar2;
        }
        m mVar3 = this.e;
        mVar3.getClass();
        Log.d(mVar3.f2873a, "initPreview size " + i10 + "x" + i11, new Object[0]);
        if (mVar3.f2875f != Math.max(i10, i11) || mVar3.f2876g != Math.min(i10, i11)) {
            if (C3294f.f28108n) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    mVar3.f2875f = Math.min(i10, i11);
                    mVar3.f2876g = Math.max(i10, i11);
                } else {
                    mVar3.f2875f = Math.max(i10, i11);
                    mVar3.f2876g = Math.min(i10, i11);
                }
                mVar3.c();
            }
        }
        setMaxDuration(Integer.parseInt(((C2188a) Z.a.g().v(C2188a.class)).getComponentValue(183)));
        EffectController.b bVarD = EffectController.q().d(activityBase);
        String str = bVarD != null ? bVarD.b : "";
        if (TextUtils.isEmpty(str)) {
            this.f2869m = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Oc.a.b);
            sb2.append(str);
            String str2 = File.separator;
            X.o(sb2, str2, str, str2, str);
            sb2.append(FUMediaConstants.IMAGE_FORMAT_PNG);
            this.f2869m = sb2.toString();
        }
        m mVar4 = this.e;
        if (mVar4 != null) {
            String str3 = this.f2869m;
            Log.d(mVar4.f2873a, N2.g("setFilterPath = ", str3), new Object[0]);
            mVar4.f2882m = str3;
        }
        setRecordSpeed(Integer.valueOf(s.b()).intValue());
        String[] strArrA = s.a();
        A0(strArrA[0].isEmpty() ? "" : strArrA[0]);
    }

    @Override // Gc.e
    @JacocoForceIgnore
    public final void G() {
        m mVar = this.d;
        if (mVar != null) {
            T0.c cVar = mVar.f2879j;
            if (cVar != null) {
                cVar.d();
                mVar.f2879j = null;
            }
            U0.a aVar = mVar.f2892w;
            if (aVar != null) {
                aVar.b();
                mVar.f2892w = null;
            }
        }
    }

    @Override // Gc.b
    public final int Kg() {
        m mVar = this.e;
        if (mVar != null) {
            return mVar.d.size();
        }
        return 0;
    }

    @Override // Gc.e
    public final void S() {
        C1540c.a();
    }

    @Override // Gc.e
    public final void T(e.a aVar) {
        this.f2862f = aVar;
    }

    @Override // Y3.b
    public final void W() {
        Log.d(this.f2860a, "prepare", new Object[0]);
        this.f2865i = new Handler(Looper.getMainLooper());
    }

    @Override // Gc.b
    public final boolean b7() {
        return true;
    }

    @Override // Gc.e
    public final void e() {
        if (this.e == null || isRecording()) {
            return;
        }
        t.c(Oc.a.f6184c);
        if (!Wb.f.c("camera.debug.dump_milive", false)) {
            t.c(Oc.a.f6192m);
        }
        U.a.a(this.f2863g.Zh());
        C1540c.b();
        m mVar = this.e;
        int i10 = (this.f2866j + 90) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        j jVar = mVar.b;
        if (jVar != null) {
            jVar.SetOrientation(i10);
        }
        m mVar2 = this.e;
        if ((mVar2.f2890u != 1 && mVar2.f2890u != 8) || mVar2.f2880k == null || mVar2.f2882m == null || mVar2.f2881l == null || mVar2.f2879j == null) {
            return;
        }
        LogK.i(mVar2.f2873a, "startRecording path = " + mVar2.f2880k + ",mFilterBitmapPath = " + mVar2.f2882m + ",mAudioPath = " + mVar2.f2881l + ",mCurSpeed = " + mVar2.f2883n);
        mVar2.d.clear();
        ((C2190c) Z.a.g().v(C2190c.class)).b(mVar2.d, mVar2.e.hashCode());
        mVar2.b.StartRecording(mVar2.f2880k, mVar2.f2882m, mVar2.f2881l, 0L, mVar2.f2883n, mVar2.f2884o);
        mVar2.e(4);
        mVar2.f(mVar2.f2886q);
    }

    @Override // Y3.c
    @JacocoForceIgnore
    public final SurfaceTexture e3() {
        m mVar = this.e;
        if (mVar == null) {
            Log.e(this.f2860a, "genInputSurfaceTexture null", new Object[0]);
            return null;
        }
        StringBuilder sb2 = new StringBuilder("genInputSurfaceTexture videoRecordTime=");
        Stack<d0.k> stack = mVar.d;
        sb2.append(com.xiaomi.microfilm.milive.b.a(stack));
        Log.d(mVar.f2873a, sb2.toString(), new Object[0]);
        if (stack.isEmpty()) {
            mVar.e(0);
        } else if (((C2190c) Z.a.g().v(C2190c.class)).b) {
            mVar.e(8);
        } else {
            mVar.e(3);
        }
        return null;
    }

    @Override // V3.InterfaceC1083m0
    public final float getRecordSpeed() {
        return this.f2867k;
    }

    @Override // V3.InterfaceC1083m0
    public final long getStartRecordingTime() {
        m mVar = this.e;
        if (mVar != null) {
            return mVar.f2889t;
        }
        return 0L;
    }

    @Override // V3.InterfaceC1083m0
    public final long getTotalRecordingTime() {
        m mVar = this.e;
        if (mVar != null) {
            return com.xiaomi.microfilm.milive.b.a(mVar.d);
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
        m mVar = this.e;
        if (mVar != null) {
            if (mVar.f2890u == 2 || mVar.f2890u == 4) {
                Log.d(mVar.f2873a, "pauseRecording", new Object[0]);
                n nVar = mVar.f2888s;
                if (nVar != null) {
                    nVar.cancel();
                }
                LogK.i(mVar.f2873a, "pauseRecording");
                mVar.e(6);
                mVar.b.StopRecording();
            }
            C1540c.a();
        }
    }

    @Override // Gc.e
    public final void m() {
        m mVar = this.e;
        if (mVar != null) {
            if (mVar.f2890u == 2 || mVar.f2890u == 3) {
                LogK.i(mVar.f2873a, "stopRecording");
                n nVar = mVar.f2888s;
                if (nVar != null) {
                    nVar.cancel();
                }
                if (mVar.f2890u == 2) {
                    mVar.e(5);
                    mVar.b.StopRecording();
                } else if (mVar.d.isEmpty()) {
                    mVar.e(1);
                } else {
                    mVar.e(8);
                    if (mVar.f2890u == 9 || mVar.f2890u == 8) {
                        mVar.e(1);
                    }
                }
            }
            C1540c.b();
        }
    }

    @Override // Gc.e
    public final void n() {
        d0.k kVarPeek;
        if (this.e == null || !isRecordingPaused()) {
            return;
        }
        C1540c.b();
        m mVar = this.e;
        if (mVar.f2890u != 3 || mVar.f2880k == null || mVar.f2882m == null || mVar.f2881l == null) {
            return;
        }
        LogK.i(mVar.f2873a, "resumeRecording path = " + mVar.f2880k + ",mFilterBitmapPath = " + mVar.f2882m + ",mAudioPath = " + mVar.f2881l + ",mCurSpeed = " + mVar.f2883n + ",segments = " + Arrays.toString(mVar.d.toArray()));
        mVar.e(7);
        ((C2190c) Z.a.g().v(C2190c.class)).b(mVar.d, mVar.e.hashCode());
        long jA = mVar.f2884o - com.xiaomi.microfilm.milive.b.a(mVar.d);
        long j10 = jA < 500 ? 500L : jA;
        j jVar = mVar.b;
        String str = mVar.f2880k;
        String str2 = mVar.f2882m;
        String str3 = mVar.f2881l;
        Stack<d0.k> stack = mVar.d;
        jVar.StartRecording(str, str2, str3, (stack == null || stack.isEmpty() || (kVarPeek = stack.peek()) == null) ? 0L : kVarPeek.getNextPos(), mVar.f2883n, j10);
        mVar.f(mVar.f2886q);
    }

    @Override // Y3.b
    public final void onOrientationChanged(int i10, int i11, int i12) {
        int iMax;
        int iMin;
        if (this.f2866j == i11 || isRecording()) {
            return;
        }
        this.f2866j = i11;
        if (this.e == null || !C3294f.z()) {
            return;
        }
        m mVar = this.e;
        if (C3294f.f28108n) {
            iMax = Math.min(mVar.f2875f, mVar.f2876g);
            iMin = Math.max(mVar.f2875f, mVar.f2876g);
        } else {
            iMax = Math.max(mVar.f2875f, mVar.f2876g);
            iMin = Math.min(mVar.f2875f, mVar.f2876g);
        }
        if (iMax == mVar.f2875f && iMin == mVar.f2876g) {
            return;
        }
        mVar.f2875f = iMax;
        mVar.f2876g = iMin;
        Log.d(mVar.f2873a, "resetVideoSize size " + mVar.f2875f + "x" + mVar.f2876g, new Object[0]);
        mVar.c();
    }

    @Override // P5.AbstractC0984a.j
    @JacocoForceIgnore
    public final boolean onPreviewFrame(Image image, AbstractC0984a abstractC0984a, int i10) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0129 A[Catch: all -> 0x0126, TryCatch #0 {all -> 0x0126, blocks: (B:53:0x00b9, B:55:0x0105, B:57:0x010b, B:59:0x0118, B:63:0x0135, B:69:0x01d6, B:71:0x01ea, B:73:0x0222, B:75:0x0226, B:77:0x022a, B:72:0x020b, B:62:0x0129, B:65:0x014d, B:67:0x0168, B:68:0x019f), top: B:82:0x00b9 }] */
    @Override // Gc.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSurfaceTextureUpdated(Q0.b bVar) {
        Rect rect;
        Q0.b bVar2 = bVar;
        C3090f c3090f = this.f2863g.f11988k0;
        m mVar = this.d;
        if (mVar == null || c3090f == null) {
            return;
        }
        O5.d dVar = c3090f.f27131o;
        if (bVar2 == null) {
            return;
        }
        int i10 = bVar2.f7951a;
        if (i10 == 8) {
            Q0.e eVar = (Q0.e) bVar2;
            rect = eVar.b;
            mVar.f2872A.a(eVar.d, eVar.f7955c, rect);
            bVar2 = mVar.f2872A;
        } else {
            rect = i10 == 6 ? ((Q0.g) bVar2).b : null;
        }
        ActivityBase activityBase = mVar.e;
        C3090f c3090f2 = activityBase != null ? activityBase.f11988k0 : null;
        C2341f c2341fH = c3090f2 != null ? c3090f2.h() : null;
        if (c3090f2 == null || c2341fH == null || rect == null || rect.isEmpty()) {
            return;
        }
        if (mVar.f2874c == null) {
            mVar.f2874c = new OpenGlRender();
        }
        T0.c cVar = mVar.f2879j;
        if (cVar == null || cVar.b.f22005c != rect.height() || mVar.f2879j.b.d != rect.width()) {
            T0.c cVar2 = mVar.f2879j;
            if (cVar2 != null) {
                cVar2.d();
            }
            T0.c cVar3 = new T0.c(null, rect.height(), rect.width(), 0);
            mVar.f2879j = cVar3;
            mVar.f2874c.SetCurrentGLContext(cVar3.b.f22004a);
        }
        if (mVar.f2890u == 0) {
            mVar.e(mVar.d.isEmpty() ? 1 : 3);
        }
        if (mVar.f2890u == 2 || mVar.f2890u == 7 || mVar.f2890u == 4) {
            try {
                mVar.f2891v.lock();
                dVar.b.b(mVar.f2879j);
                dVar.f21996c.d();
                dVar.f21996c.h(rect.width() / 2.0f, rect.height() / 2.0f);
                dVar.f21996c.f(1.0f, -1.0f);
                dVar.f21996c.e(-90.0f, 0.0f, 0.0f, 1.0f);
                dVar.f21996c.h((-rect.height()) / 2.0f, (-rect.width()) / 2.0f);
                int i11 = bVar2.f7951a;
                if (i11 == 8) {
                    if (C3294f.z()) {
                        boolean z4 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.getClass();
                        if (C3593b.T()) {
                            dVar.f21996c.h(-rect.left, -rect.top);
                        } else {
                            dVar.f21996c.h(rect.left, -rect.top);
                        }
                        ((Q0.e) bVar2).f7955c = c3090f2.c();
                        ((Q0.e) bVar2).f7958h = C3294f.f(mVar.e);
                    }
                } else if (i11 == 6) {
                    int iF = C3294f.f(mVar.e);
                    int iK = C3294f.k(iF);
                    ((Q0.g) bVar2).b = C3294f.B(iF, rect, C3294f.j());
                    if (C3294f.f28108n) {
                        dVar.f21996c.h(r3.height() / 2.0f, r3.width() / 2.0f);
                        dVar.f21996c.e(iK, 0.0f, 0.0f, 1.0f);
                        dVar.f21996c.h((-r3.width()) / 2.0f, (-r3.height()) / 2.0f);
                        dVar.f21996c.h(r3.left, -r3.top);
                    } else {
                        dVar.f21996c.h(r3.width() / 2.0f, r3.height() / 2.0f);
                        dVar.f21996c.e(iK, 0.0f, 0.0f, 1.0f);
                        dVar.f21996c.h((-r3.width()) / 2.0f, (-r3.height()) / 2.0f);
                        dVar.f21996c.h(-rect.left, -rect.top);
                    }
                }
                dVar.b(bVar2);
                GLES20.glFinish();
                dVar.f21996c.c();
                dVar.b.d();
                if (mVar.f2890u == 4) {
                    mVar.a(mVar.f2879j.b.f22004a, rect.width() / 4, rect.height() / 4, activityBase.getSurfaceTexture().f6264c.getTimestamp());
                } else {
                    mVar.b.NeedProcessTexture(activityBase.getSurfaceTexture().f6264c.getTimestamp() / 1000000, mVar.f2875f, mVar.f2876g);
                }
                if (mVar.f2890u == 7 || mVar.f2890u == 4) {
                    mVar.e(2);
                }
                mVar.f2891v.unlock();
            } catch (Throwable th2) {
                mVar.f2891v.unlock();
                throw th2;
            }
        }
    }

    @Override // Y3.b
    public final void q7() {
        String str;
        String str2 = this.f2860a;
        Log.d(str2, "initResource", new Object[0]);
        String str3 = X.g.f9968a;
        if (!t.h(str3) || !t.h(Oc.a.f6183a) || !t.h(Oc.a.f6184c) || !t.h(Oc.a.f6186g) || !t.h(Oc.a.f6187h) || !t.h(Oc.a.f6188i)) {
            t.j(str3, Oc.a.f6183a, Oc.a.f6184c, Oc.a.f6186g, Oc.a.f6187h, Oc.a.f6188i);
        }
        if (C3594c.f29867m) {
            str = "mi_music_global.zip";
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.w();
            str = "mi_music_cn.zip";
        }
        try {
            C1113c.m(this.f2864h, "live/".concat(str), Oc.a.f6186g);
        } catch (IOException e) {
            Log.w(str2, e);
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
        m mVar = this.e;
        if (mVar != null) {
            Log.d(mVar.f2873a, "reset", new Object[0]);
            if (mVar.f2890u == 8) {
                mVar.e(1);
            }
        }
    }

    @Override // Gc.e
    public final int s() {
        int i10 = this.f2861c;
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 6) {
                            if (i10 != 7) {
                                return 0;
                            }
                        }
                    }
                }
                return 3;
            }
        }
        return i11;
    }

    @Override // V3.InterfaceC1083m0
    public final void setMaxDuration(long j10) {
        m mVar = this.e;
        long j11 = j10 + 300;
        mVar.getClass();
        Log.d(mVar.f2873a, "setMaxDuration = " + j11, new Object[0]);
        mVar.f2884o = j11;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    @Override // V3.InterfaceC1083m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setRecordSpeed(int i10) {
        float f10;
        if (i10 >= 0) {
            float[] fArr = this.b;
            f10 = i10 >= fArr.length ? 1.0f : fArr[i10];
        }
        this.f2867k = f10;
        m mVar = this.e;
        if (mVar != null) {
            LogK.i(mVar.f2873a, S.e(f10, "setSpeed = "));
            mVar.f2883n = f10;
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
        Log.d(this.f2860a, "release", new Object[0]);
        Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new E2(this, 6));
        Handler handler = this.f2865i;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // Gc.b
    public final boolean v() {
        return this.e != null && ((float) (System.currentTimeMillis() - this.e.f2889t)) > (this.f2867k * 500.0f) + 100.0f;
    }

    @Override // Gc.e
    public final void x() {
        e.a aVar;
        m mVar = this.e;
        if (mVar != null) {
            if (mVar.f2890u == 3 && !mVar.d.empty()) {
                d0.k kVarPop = mVar.d.pop();
                ((C2190c) Z.a.g().v(C2190c.class)).b(mVar.d, mVar.e.hashCode());
                long jA = com.xiaomi.microfilm.milive.b.a(mVar.d);
                a aVar2 = mVar.f2886q;
                if (aVar2 != null) {
                    long j10 = mVar.f2884o;
                    aVar2.a(Math.min(j10 - jA, j10), 1.0f);
                }
                Log.d(mVar.f2873a, "deletePreSegment = " + mVar.d.size(), new Object[0]);
                if (!TextUtils.isEmpty(kVarPop.getPath())) {
                    File file = new File(kVarPop.getPath());
                    if (file.exists() && file.isFile()) {
                        boolean zDelete = file.delete();
                        LogK.i(mVar.f2873a, "deletePreSegment success = " + zDelete);
                    }
                }
            }
            if (!this.e.d.isEmpty() || (aVar = this.f2862f) == null) {
                return;
            }
            MiLiveModule miLiveModule = MiLiveModule.this;
            Log.d(miLiveModule.TAG, "onRecorderCancel", new Object[0]);
            miLiveModule.resetToIdle();
        }
    }

    @Override // V3.InterfaceC1077j0
    public final void zf() {
        this.f2868l = "";
        m mVar = this.e;
        if (mVar != null) {
            mVar.d("");
            s.e(0L, null, null);
            if (this.f2863g.f11991m) {
                C1540c.a();
            } else {
                U.a.a(this.f2863g.Zh());
            }
        }
    }
}
