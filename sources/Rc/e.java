package Rc;

import A.B2;
import A.H1;
import A.N2;
import A.R2;
import A.RunnableC0568h1;
import A.RunnableC0621s0;
import A.X;
import A3.C0665b0;
import A3.D2;
import A3.G0;
import A3.K;
import A3.L1;
import Bg.l;
import Eg.E0;
import Oc.h;
import P9.p;
import Rc.g;
import S3.g;
import Te.a;
import V3.B;
import V3.InterfaceC1077j0;
import V3.InterfaceC1079k0;
import V3.InterfaceC1083m0;
import V3.L0;
import V3.c1;
import Xb.C1115e;
import Xb.I;
import Xb.t;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Size;
import android.view.TextureView;
import androidx.core.math.MathUtils;
import b0.C1306k;
import b3.C1345e;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.data.data.s;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.module.C1540c;
import com.android.camera.module.J;
import com.faceunity.core.camera.FUCameraConstants;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.gl.MIGL;
import com.xiaomi.microfilm.milive.b;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milive.data.EffectItem;
import com.xiaomi.milive.data.LiveMasterProcessing;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import com.xiaomi.milive.data.VideoSegmentBean;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import d0.C2190c;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.Stack;
import java.util.function.Consumer;
import k3.o;
import n9.C3012E;
import o5.C3090f;
import p4.C3134a;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Rc.a, b.InterfaceC0272b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final float[] f8267n = {0.33f, 0.5f, 1.0f, 2.0f, 3.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityBase f8268a;
    public Oc.h b;
    public Oc.h d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Handler f8270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g.a f8271g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Oc.c f8273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LiveMasterProcessing f8274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8276l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8269c = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8272h = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f8277m = new a();

    public class a {
        public a() {
        }

        public final void a(long j10, float f10) {
            L0 l0A;
            long j11 = e.this.d.f6249o;
            c1 c1VarA = c1.a();
            String strD = Ti.b.d(MathUtils.clamp((100 + j11) - ((long) ((j10 * 1.0f) / f10)), 0L, j11));
            if (c1VarA != null) {
                c1VarA.updateRecordingTime(strD);
            }
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.f4() || (l0A = L0.a()) == null) {
                return;
            }
            l0A.tg(strD, null);
        }
    }

    public e(ActivityBase activityBase) {
        this.f8268a = activityBase;
    }

    @Override // V3.InterfaceC1077j0
    public final void A0(String str) {
        Log.d("LiveMasterConfigChanges", N2.g("setAudioPath: ", str), new Object[0]);
    }

    @Override // Rc.a
    public final void Ab(boolean z4) {
        Oc.c cVar = this.f8273i;
        if (cVar != null) {
            l.u(CameraSchedulers.sSDKScheduler, new Oc.b(cVar, z4, 0));
        }
    }

    @Override // Rc.g
    public final void B() {
        Oc.c cVar = this.f8273i;
        if (cVar != null) {
            cVar.c();
            return;
        }
        Oc.c cVar2 = new Oc.c(this.f8268a);
        this.f8273i = cVar2;
        cVar2.e = this;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0086  */
    @Override // Y3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B8(int i10, int i11, int i12) {
        String string;
        this.f8275k = i10;
        this.f8276l = i11;
        Oc.h hVar = this.d;
        ActivityBase activityBase = this.f8268a;
        if (hVar == null) {
            WeakReference<ActivityBase> weakReference = new WeakReference<>(activityBase);
            C2190c c2190c = (C2190c) Z.a.g().v(C2190c.class);
            h.b bVar = new h.b();
            bVar.f6260a = weakReference;
            bVar.f6261c = this;
            bVar.f6262f = this.f8270f;
            bVar.d = this.f8277m;
            bVar.b = 30;
            bVar.e = c2190c.a(activityBase.hashCode());
            Oc.h hVar2 = new Oc.h(bVar);
            this.b = hVar2;
            this.d = hVar2;
        }
        Oc.h hVar3 = this.d;
        hVar3.getClass();
        Log.d(hVar3.f6230a, B2.e(i10, i11, "initPreview size ", "x"), new Object[0]);
        if (hVar3.f6239g != Math.max(i10, i11) || hVar3.f6241h != Math.min(i10, i11)) {
            if (C3294f.f28108n) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3593b.T()) {
                    hVar3.f6239g = Math.min(i10, i11);
                    hVar3.f6241h = Math.max(i10, i11);
                } else {
                    hVar3.f6239g = Math.max(i10, i11);
                    hVar3.f6241h = Math.min(i10, i11);
                }
            }
        }
        hVar3.f6257x = false;
        long j10 = 60000;
        setMaxDuration(60000L);
        EffectController.b bVarD = EffectController.q().d(activityBase);
        String str = bVarD != null ? bVarD.b : "";
        if (TextUtils.isEmpty(str)) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Oc.a.b);
            sb2.append(str);
            String str2 = File.separator;
            X.o(sb2, str2, str, str2, str);
            sb2.append(FUMediaConstants.IMAGE_FORMAT_PNG);
            string = sb2.toString();
        }
        Oc.h hVar4 = this.d;
        if (hVar4 != null) {
            hVar4.getClass();
            Log.d(hVar4.f6230a, N2.g("setFilterPath = ", string), new Object[0]);
            hVar4.f6247m = string;
        }
        setRecordSpeed(Integer.parseInt(s.b()));
        String[] strArrA = s.a();
        String str3 = strArrA[0].isEmpty() ? "" : strArrA[0];
        if (!TextUtils.isEmpty(str3) && !strArrA[2].isEmpty()) {
            j10 = Long.parseLong(strArrA[2]);
        }
        h0(j10, str3, false);
    }

    @Override // Gc.a
    public final void D2(EffectItem effectItem) {
        if (effectItem != null && effectItem.getType() != 3 && (com.android.camera.data.data.h.U() & 255) != 0) {
            B.impl().ifPresent(new L1(((com.android.camera.data.data.d) ((ArrayList) ((C1306k) Z.a.a().v(C1306k.class)).getItems()).get(0)).f12804p, 1));
        }
        Oc.h hVar = this.d;
        if (hVar != null) {
            hVar.d(effectItem);
        }
    }

    @Override // Rc.g
    public final void G() {
        T0.c cVar;
        Oc.h hVar = this.b;
        if (hVar == null || (cVar = hVar.f6229Z) == null) {
            return;
        }
        cVar.d();
        hVar.f6229Z = null;
    }

    @Override // Gc.b
    public final int Kg() {
        Oc.h hVar = this.d;
        if (hVar != null) {
            return hVar.d.size();
        }
        return 0;
    }

    @Override // Rc.a
    public final void M4(TextureView textureView, int i10) {
        if (this.f8273i == null) {
            Oc.c cVar = new Oc.c(this.f8268a);
            this.f8273i = cVar;
            cVar.e = this;
        }
        VideoSegmentBean videoSegment = this.f8274j.getCurrentWorkspaceItem().getVideoSegment();
        if (videoSegment == null || videoSegment.getClipList().size() == 0 || textureView.getSurfaceTexture() == null) {
            return;
        }
        String[] strArrA = s.a();
        this.f8273i.g(this.f8275k, this.f8276l, textureView.getWidth(), textureView.getHeight(), null, !strArrA[0].isEmpty() ? strArrA[0] : "", i10, textureView.getSurfaceTexture());
        this.f8273i.f6216u = videoSegment.getClipList();
        this.f8273i.d();
    }

    @Override // Rc.a
    public final void Q7() {
        Oc.c cVar = this.f8273i;
        if (cVar == null || cVar.f6213r == null) {
            return;
        }
        Log.d(cVar.f6199a, "destructPlayer: ", new Object[0]);
        XmsContext.getInstance().cancelExport(a.C0103a.f8632a.e);
        cVar.f6213r.removeAllClips();
        XmsContext.getInstance().releaseGraphicBuffer(1);
    }

    @Override // Rc.g
    public final void S() {
        C1540c.a();
    }

    @Override // Rc.g
    public final void T() {
        Oc.h hVar = this.d;
        if (hVar != null) {
            hVar.f6244j = true;
        }
    }

    @Override // Y3.b
    public final void W() {
        Log.d("LiveMasterConfigChanges", "prepare", new Object[0]);
        this.f8270f = new Handler(Looper.getMainLooper());
        if (this.f8274j == null) {
            this.f8274j = (LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class);
        }
        l.u(CameraSchedulers.sSDKScheduler, new A3.B2(this, 5));
    }

    @Override // Rc.g
    public final void Z() {
        J j10 = this.f8268a.Si().f18266i;
        if (j10 != null && (j10 instanceof MiLiveMasterModule)) {
            Log.d("LiveMasterConfigChanges", "forcePauseRecording: " + hashCode(), new Object[0]);
            final LiveWorkspaceItem currentWorkspaceItem = this.f8274j.getCurrentWorkspaceItem();
            this.d.f(currentWorkspaceItem);
            this.f8274j.setWorkSpaceRecording(true);
            final String strD = Ti.b.d(MathUtils.clamp(currentWorkspaceItem.getTotalDuration(), 0L, 60000L));
            c1.impl().ifPresent(new Consumer() { // from class: Rc.d
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    c1 c1Var = (c1) obj;
                    e eVar = this.f8265a;
                    eVar.getClass();
                    VideoSegmentBean videoSegment = currentWorkspaceItem.getVideoSegment();
                    String musicPath = videoSegment.getMusicPath();
                    String musicName = videoSegment.getMusicName();
                    long maxDuration = videoSegment.getMaxDuration();
                    if (!TextUtils.isEmpty(musicPath)) {
                        s.e(maxDuration, musicPath, musicName);
                        c1Var.alertTopMasterMusicHint(0, true);
                        eVar.h0(0L, musicPath, false);
                        eVar.d.j(maxDuration);
                    }
                    c1Var.updateRecordingTime(strD);
                }
            });
            ((MiLiveMasterModule) j10).prepareWorkSpaceRecording();
        }
    }

    @Override // com.xiaomi.microfilm.milive.b.InterfaceC0272b
    public final void a1(int i10) {
        if (i10 == -1) {
            this.f8274j.updateState(15);
        } else {
            if (i10 != 3) {
                return;
            }
            this.f8274j.updateState(14);
        }
    }

    @Override // Rc.g
    public final long d1() {
        Oc.h hVar = this.d;
        if (hVar != null) {
            return hVar.f6249o;
        }
        return 60000L;
    }

    @Override // Rc.g
    public final void e() {
        if (this.d == null || isRecording()) {
            return;
        }
        if (!Wb.f.c("camera.debug.dump_milive", false)) {
            t.c(Oc.a.f6192m);
        }
        LiveWorkspaceItem currentWorkspaceItem = this.f8274j.getCurrentWorkspaceItem();
        VideoSegmentBean videoSegment = currentWorkspaceItem.getVideoSegment();
        String folderPath = currentWorkspaceItem.getFolderPath();
        if (videoSegment == null || videoSegment.getClipList().size() == 0) {
            t.j(folderPath);
        }
        U.a.a(this.f8268a.Zh());
        C1540c.b();
        Log.d(this.d.f6230a, "setOrientation: ", new Object[0]);
        Oc.h hVar = this.d;
        hVar.f6245k = folderPath;
        ActivityBase activityBase = hVar.f6237f.get();
        if ((hVar.f6255u != 1 && hVar.f6255u != 8) || hVar.f6245k == null || hVar.f6247m == null || hVar.f6246l == null || hVar.f6232b0 == null || activityBase == null || !hVar.f6234c0) {
            return;
        }
        hVar.f6231a0 = hVar.f6245k + File.separator + new SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.ENGLISH).format(new Date()) + FUMediaConstants.VIDEO_FORMAT_MP4;
        LogK.i(hVar.f6230a, "startRecording path = " + hVar.f6231a0 + ",mFilterBitmapPath = " + hVar.f6247m + ",mAudioPath = " + hVar.f6246l + ",mCurSpeed = " + hVar.f6248n);
        hVar.d.clear();
        ((C2190c) Z.a.g().v(C2190c.class)).b(hVar.d, activityBase.hashCode());
        hVar.b.t(new RunnableC0568h1(3, hVar, activityBase));
        hVar.f6254t = System.currentTimeMillis();
    }

    @Override // Y3.c
    public final SurfaceTexture e3() {
        Oc.h hVar = this.d;
        if (hVar == null) {
            Log.e("LiveMasterConfigChanges", "genInputSurfaceTexture null", new Object[0]);
            return null;
        }
        Log.d(hVar.f6230a, "genInputSurfaceTexture videoRecordTime", new Object[0]);
        if (hVar.d.isEmpty()) {
            hVar.i(0);
            Oc.f fVar = hVar.f6253s;
            if (fVar != null) {
                fVar.cancel();
            }
        } else if (((C2190c) Z.a.g().v(C2190c.class)).b) {
            hVar.i(8);
        } else {
            hVar.i(3);
        }
        return null;
    }

    @Override // V3.InterfaceC1083m0
    public final float getRecordSpeed() {
        return this.e;
    }

    @Override // V3.InterfaceC1083m0
    public final long getStartRecordingTime() {
        Oc.h hVar = this.d;
        if (hVar != null) {
            return hVar.f6254t;
        }
        return 0L;
    }

    @Override // V3.InterfaceC1083m0
    public final long getTotalRecordingTime() {
        LiveWorkspaceItem currentWorkspaceItem = this.f8274j.getCurrentWorkspaceItem();
        if (this.d != null) {
            return currentWorkspaceItem.getTotalDuration();
        }
        return 0L;
    }

    @Override // Rc.g
    public final void h0(long j10, String str, boolean z4) {
        boolean zBooleanValue = ((Boolean) j.impl().map(new C0665b0(1)).orElse(Boolean.FALSE)).booleanValue();
        Oc.c cVar = this.f8273i;
        if (cVar != null && zBooleanValue) {
            cVar.f6205j = str;
            cVar.f6206k = j10;
            VideoSegmentBean videoSegment = this.f8274j.getCurrentWorkspaceItem().getVideoSegment();
            videoSegment.setMusic(str);
            videoSegment.setMusicName(s.a()[1]);
        }
        if (z4) {
            return;
        }
        Oc.h hVar = this.d;
        if (hVar != null) {
            hVar.h(str);
        }
        Oc.h hVar2 = this.d;
        if (hVar2 != null) {
            if (j10 == 0 || j10 > 60000) {
                hVar2.f6249o = 60000L;
            } else {
                hVar2.f6249o = j10;
            }
        }
    }

    @Override // Rc.g
    public final boolean i1() {
        Oc.h hVar = this.d;
        return hVar != null && hVar.f6234c0;
    }

    @Override // Gc.b
    public final boolean isRecording() {
        return s() == 2;
    }

    @Override // Gc.b
    public final boolean isRecordingPaused() {
        return s() == 3;
    }

    @Override // Rc.g
    public final void j() {
        Oc.h hVar = this.d;
        if (hVar != null) {
            String str = hVar.f6230a;
            Log.d(str, "pauseRecording", new Object[0]);
            Oc.f fVar = hVar.f6253s;
            if (fVar != null) {
                fVar.cancel();
            }
            LogK.i(str, "pauseRecording");
            hVar.i(6);
            hVar.b.t(new G0(4));
            C1540c.a();
        }
    }

    @Override // Rc.a
    public final void j5(SurfaceTexture surfaceTexture) {
        Oc.c cVar = this.f8273i;
        if (cVar != null) {
            cVar.f();
            this.f8273i.e(surfaceTexture);
        }
    }

    @Override // Rc.a
    public final void k() {
        Oc.c cVar = this.f8273i;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // Rc.g
    public final void m(g.a aVar) {
        this.f8271g = aVar;
    }

    @Override // Rc.a
    public final void m7(boolean z4) {
        j.impl().ifPresent(new K(this, z4, 2));
    }

    @Override // Rc.g
    public final void n() {
        if (this.d == null || !isRecordingPaused()) {
            return;
        }
        LiveWorkspaceItem currentWorkspaceItem = this.f8274j.getCurrentWorkspaceItem();
        this.d.f6245k = currentWorkspaceItem.getFolderPath();
        C1540c.b();
        Oc.h hVar = this.d;
        ActivityBase activityBase = hVar.f6237f.get();
        if (hVar.f6245k == null || hVar.f6247m == null || hVar.f6246l == null || hVar.f6232b0 == null || activityBase == null || !hVar.f6234c0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("resumeRecording path = ");
        sb2.append(hVar.f6245k);
        sb2.append(",mFilterBitmapPath = ");
        sb2.append(hVar.f6247m);
        sb2.append(",mAudioPath = ");
        sb2.append(hVar.f6246l);
        sb2.append(",mCurSpeed = ");
        sb2.append(hVar.f6248n);
        sb2.append(",segments = ");
        Stack<d0.k> stack = hVar.d;
        sb2.append(Arrays.toString(stack.toArray()));
        LogK.i(hVar.f6230a, sb2.toString());
        hVar.i(7);
        ((C2190c) Z.a.g().v(C2190c.class)).b(stack, activityBase.hashCode());
        hVar.b.t(new Fc.h(1, hVar, activityBase));
        hVar.f6254t = System.currentTimeMillis();
    }

    @Override // Rc.g
    public final void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, o oVar) {
        Oc.h hVar = this.d;
        if (hVar != null) {
            hVar.getClass();
            if (oVar.equals(o.f23227a) || oVar.equals(o.b)) {
                hVar.f6240g0 = 0;
            }
        }
    }

    @Override // Y3.b
    public final void onOrientationChanged(int i10, int i11, int i12) {
        int iMax;
        int iMin;
        if (this.f8269c == i11 || isRecording()) {
            return;
        }
        this.f8269c = i11;
        if (this.d == null || !C3294f.z()) {
            return;
        }
        Oc.h hVar = this.d;
        if (C3294f.f28108n) {
            iMax = Math.min(hVar.f6239g, hVar.f6241h);
            iMin = Math.max(hVar.f6239g, hVar.f6241h);
        } else {
            iMax = Math.max(hVar.f6239g, hVar.f6241h);
            iMin = Math.min(hVar.f6239g, hVar.f6241h);
        }
        if (iMax == hVar.f6239g && iMin == hVar.f6241h) {
            return;
        }
        hVar.f6239g = iMax;
        hVar.f6241h = iMin;
        Log.d(hVar.f6230a, "resetVideoSize size " + hVar.f6239g + "x" + hVar.f6241h, new Object[0]);
    }

    @Override // Rc.g
    public final void onSurfaceTextureUpdated(Q0.b bVar) {
        Rect rect;
        int iB;
        C3090f c3090f;
        XmsTimeline xmsTimeline;
        C3090f c3090f2;
        int i10 = 1;
        C3090f c3090f3 = this.f8268a.f11988k0;
        final Oc.h hVar = this.b;
        if (hVar == null || c3090f3 == null) {
            return;
        }
        if (hVar.f6234c0 && (c3090f2 = hVar.b) != null && hVar.f6240g0 > 2) {
            c3090f2.requestRender();
        }
        int i11 = hVar.f6240g0;
        if (i11 <= 2) {
            hVar.f6240g0 = i11 + 1;
            return;
        }
        if (bVar == null) {
            return;
        }
        int i12 = bVar.f7951a;
        if (i12 == 8) {
            Q0.e eVar = (Q0.e) bVar;
            rect = eVar.b;
            hVar.e.a(eVar.d, eVar.f7955c, rect);
            iB = hVar.e.d.b();
        } else if (i12 == 6) {
            Q0.g gVar = (Q0.g) bVar;
            rect = gVar.b;
            iB = gVar.f7961c;
        } else {
            rect = null;
            iB = 0;
        }
        final ActivityBase activityBase = hVar.f6237f.get();
        if (activityBase == null || (c3090f = activityBase.f11988k0) == null) {
            return;
        }
        c3090f.h();
        if (rect == null || rect.isEmpty()) {
            return;
        }
        hVar.f6256w.lock();
        Te.a aVar = a.C0103a.f8632a;
        XmsTimeline xmsTimeline2 = aVar.d;
        boolean zBooleanValue = ((Boolean) j.impl().map(new C0665b0(i10)).orElse(Boolean.FALSE)).booleanValue();
        if (aVar.f8631g || xmsTimeline2 == null || (!((xmsTimeline = aVar.e) == null || xmsTimeline.getStatus() == 0) || zBooleanValue)) {
            hVar.f6235d0 = true;
            hVar.f6256w.unlock();
            return;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        hVar.c();
        T0.c cVar = hVar.f6229Z;
        if (cVar == null || !hVar.f6257x) {
            hVar.f6257x = true;
            hVar.f6235d0 = true;
            if (cVar != null) {
                cVar.d();
            }
            hVar.f6229Z = new T0.c(null, iWidth, iHeight, 0);
            xmsTimeline2.setPreviewProfile(Math.min(iWidth, iHeight), Math.max(iWidth, iHeight), hVar.f6243i);
        }
        if (hVar.f6235d0) {
            hVar.f6235d0 = false;
            XmsTimeline xmsTimeline3 = aVar.d;
            if (xmsTimeline3 == null || hVar.f6232b0 == null) {
                hVar.f6235d0 = true;
            } else {
                float[] fArr = new float[16];
                hVar.b.f27132p.f1155q.b(fArr);
                xmsTimeline3.stopPreview();
                if (hVar.f6232b0.getVideoClip(0) != null) {
                    hVar.f6232b0.removeAllClips();
                    XmsContext.getInstance().releaseGraphicBuffer(0);
                }
                Log.d(hVar.f6230a, "startSdkPreview: ", new Object[0]);
                EffectItem currentEffect = hVar.f6233c.getCurrentEffect();
                hVar.f6232b0.appendPreviewClip(iB, true, fArr);
                hVar.d(currentEffect);
                hVar.f6234c0 = true;
            }
        }
        if (hVar.f6255u == 0) {
            if (hVar.f6233c.isInWorkSpaceRecording()) {
                hVar.f(hVar.f6233c.getCurrentWorkspaceItem());
            } else {
                hVar.i(hVar.d.isEmpty() ? 1 : 3);
            }
        }
        if (hVar.f6234c0) {
            Rect rect2 = activityBase.B().e;
            boolean z4 = C3593b.f29847h;
            int i13 = C3593b.C0436b.f29857a.o0() ? 0 : C3294f.f28100f - rect2.bottom;
            int iMin = Math.min(rect2.width(), rect2.height());
            int iMax = Math.max(rect2.width(), rect2.height());
            xmsTimeline2.feedPreview(0, 0, i13, iMin, iMax, hVar.f6255u == 2);
            if (hVar.f6244j) {
                hVar.f6244j = false;
                MIGL.glBindFramebuffer(0);
                final int i14 = iMin & (-2);
                final int i15 = iMax & (-2);
                final ByteBuffer byteBufferOrder = ByteBuffer.allocate(i14 * i15 * 4).order(ByteOrder.nativeOrder());
                GLES20.glReadPixels(0, i13, i14, i15, 6408, 5121, byteBufferOrder);
                l.u(Schedulers.io(), new Runnable(hVar, activityBase, i14, i15, byteBufferOrder) { // from class: Oc.d

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ ActivityBase f6219a;
                    public final /* synthetic */ int b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ int f6220c;
                    public final /* synthetic */ ByteBuffer d;

                    {
                        this.f6219a = activityBase;
                        this.b = i14;
                        this.f6220c = i15;
                        this.d = byteBufferOrder;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ActivityBase activityBase2 = this.f6219a;
                        int i16 = this.b;
                        int i17 = this.f6220c;
                        ByteBuffer byteBuffer = this.d;
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i16, i17, Bitmap.Config.ARGB_8888);
                        bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                        Matrix matrix = new Matrix();
                        matrix.postScale(-1.0f, 1.0f);
                        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, i16, i17, matrix, true);
                        int i18 = (activityBase2.f11995o + 180) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                        l.u(Schedulers.io(), new e(bitmapCreateBitmap, i18, activityBase2));
                        byte[] bArrF = C1115e.f(com.android.camera.data.data.h.r().f146a, bitmapCreateBitmap2);
                        MiLiveMasterModule miLiveMasterModule = (MiLiveMasterModule) activityBase2.Si().f18266i;
                        P9.o oVar = new P9.o(miLiveMasterModule != null ? miLiveMasterModule.getActualCameraId() : 0, -4, null, System.currentTimeMillis());
                        oVar.a(0, bArrF);
                        oVar.f7791s0 = E0.e();
                        oVar.l(EffectController.q().c());
                        oVar.m(EffectController.q().w());
                        Size size = new Size(i16, i17);
                        p pVar = new p();
                        pVar.f7806C = "";
                        R2 r22 = R2.NORMAL;
                        pVar.f7819Q = 87;
                        pVar.f7828Z = false;
                        pVar.f7830a0 = (byte) 0;
                        pVar.f7831b0 = false;
                        pVar.f7842i = size;
                        pVar.f7844j = size;
                        pVar.f7812I = size;
                        pVar.f7813J = 256;
                        Location locationC = q3.b.j().f27599a.c();
                        String strB = C1345e.b(Global.getApplication(), locationC);
                        boolean zE = C1345e.e(Global.getApplication());
                        pVar.f7832c = false;
                        pVar.f7862w = i18;
                        pVar.f7863x = !I.b(Global.getContext());
                        pVar.f7819Q = com.android.camera.data.data.h.r().f146a;
                        pVar.f7852n = P0.d.f6481y;
                        int i19 = P0.d.f6479w;
                        pVar.f7848l = i19;
                        pVar.f7854o = P0.d.f6464V;
                        pVar.f7856q = P0.d.f6466Y;
                        pVar.f7855p = P0.d.f6465W;
                        pVar.f7857r = 0;
                        pVar.f7859t = 0;
                        pVar.f7858s = 0;
                        pVar.f7861v = Z.a.f().K() ? FUCameraConstants.FRONT_CAMERA_ORIENTATION : 90;
                        v9.f fVar = new v9.f();
                        fVar.b(false);
                        fVar.f(true);
                        fVar.f29209f = false;
                        fVar.c("off");
                        fVar.e(32779);
                        fVar.a();
                        fVar.f29228y = miLiveMasterModule != null ? miLiveMasterModule.getModuleIndex() : -1;
                        pVar.f7815M = fVar;
                        C3012E c3012e = C3012E.f26691a;
                        pVar.f7806C = C3012E.d();
                        pVar.f7805B = locationC;
                        pVar.f7807D = strB;
                        pVar.f7808E = zE;
                        pVar.f7853n0 = r9.d.b();
                        oVar.f7788r = pVar;
                        oVar.l(EffectController.q().c());
                        oVar.m(EffectController.q().x(false, pVar.a()) || pVar.f7848l != i19);
                        ((Camera) activityBase2).f12112g1.p(oVar, null, null, null, null);
                    }
                });
                activityBase.f11988k0.y(De.a.f1934i);
            }
        }
        if (hVar.f6255u == 7) {
            hVar.i(2);
        }
        hVar.f6256w.unlock();
    }

    @Override // Y3.b
    public final void q7() {
        Log.d("LiveMasterConfigChanges", "initResource", new Object[0]);
        String str = X.g.f9968a;
        if (t.h(str) && t.h(Oc.a.f6183a) && t.h(Oc.a.d) && t.h(Oc.a.f6188i)) {
            return;
        }
        t.j(str, Oc.a.f6183a, Oc.a.f6188i, Oc.a.f6190k, Oc.a.f6191l);
    }

    @Override // Rc.a
    public final void r(String str) {
        Oc.c cVar = this.f8273i;
        if (cVar != null) {
            cVar.b(str);
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        S3.g gVar = g.a.f8386a;
        gVar.a(Rc.a.class, this);
        gVar.a(InterfaceC1083m0.class, this);
        gVar.a(Gc.a.class, this);
        gVar.a(InterfaceC1079k0.class, this);
        gVar.a(InterfaceC1077j0.class, this);
        gVar.a(Gc.b.class, this);
    }

    @Override // Y3.b
    public final void reset() {
        Oc.h hVar = this.d;
        if (hVar != null) {
            Log.d(hVar.f6230a, "reset", new Object[0]);
            hVar.d.clear();
            hVar.i(1);
        }
        Oc.c cVar = this.f8273i;
        if (cVar != null) {
            cVar.f6214s = false;
            cVar.f6211p = null;
        }
    }

    @Override // Rc.g
    public final int s() {
        switch (this.f8272h) {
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
        this.d.j(j10);
    }

    @Override // V3.InterfaceC1083m0
    public final void setRecordSpeed(int i10) {
        float f10 = (i10 < 0 || i10 >= 5) ? 1.0f : f8267n[i10];
        this.e = f10;
        Oc.h hVar = this.d;
        if (hVar != null) {
            hVar.getClass();
            LogK.i(hVar.f6230a, "setSpeed = " + f10);
            hVar.f6248n = f10;
        }
    }

    @Override // Gc.a
    public final void sg() {
        Oc.h hVar = this.d;
        if (hVar != null) {
            hVar.d(this.f8274j.getCurrentEffect());
        }
    }

    @Override // Rc.a
    public final void t() {
        Oc.c cVar = this.f8273i;
        if (cVar != null) {
            cVar.c();
        }
    }

    @Override // Rc.a
    public final void u(C3134a c3134a) {
        Oc.c cVar = this.f8273i;
        if (cVar != null) {
            cVar.h(c3134a);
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
        gVar.b(Rc.a.class, this);
        Log.d("LiveMasterConfigChanges", "release", new Object[0]);
        a.C0103a.f8632a.f8631g = true;
        Single.just(Boolean.TRUE).observeOn(CameraSchedulers.sSDKScheduler).map(new D2(this, 2)).map(new c(this, 0)).subscribe(new Gd.c(1));
        Handler handler = this.f8270f;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // Gc.b
    public final boolean v() {
        return this.d != null && ((float) (System.currentTimeMillis() - this.d.f6254t)) > (this.e * 1000.0f) + 100.0f;
    }

    @Override // Rc.g
    public final void x() {
        Oc.h hVar = this.d;
        if (hVar != null) {
            ActivityBase activityBase = hVar.f6237f.get();
            if (hVar.f6255u == 3 && !hVar.d.empty() && activityBase != null) {
                hVar.f6238f0 = hVar.f6233c.getCurrentWorkspaceItem();
                d0.k kVarPop = hVar.d.pop();
                ((C2190c) Z.a.g().v(C2190c.class)).b(hVar.d, activityBase.hashCode());
                hVar.f6238f0.deleteLastClip();
                long totalDuration = hVar.f6238f0.getTotalDuration();
                a aVar = hVar.f6251q;
                if (aVar != null) {
                    long j10 = hVar.f6249o + 100;
                    aVar.a(Math.min(j10 - totalDuration, j10), 1.0f);
                }
                Log.d(hVar.f6230a, "deletePreSegment = " + hVar.d.size(), new Object[0]);
                if (!TextUtils.isEmpty(kVarPop.getPath())) {
                    try {
                        Files.deleteIfExists(Paths.get(kVarPop.getPath(), new String[0]));
                    } catch (IOException e) {
                        Log.e(hVar.f6230a, X.h(e, new StringBuilder("deletePreSegment error: ")), new Object[0]);
                    }
                }
            }
            if (!this.d.d.isEmpty() || this.f8271g == null) {
                return;
            }
            this.f8274j.getCurrentWorkspaceItem().removeSelf(false);
            MiLiveMasterModule miLiveMasterModule = MiLiveMasterModule.this;
            Log.d(miLiveMasterModule.TAG, "onRecorderCancel", new Object[0]);
            miLiveMasterModule.resetToIdle();
        }
    }

    @Override // Rc.g
    public final void x0(boolean z4) {
        Oc.h hVar = this.d;
        if (hVar != null) {
            if (hVar.f6255u == 2 || hVar.f6255u == 3) {
                LogK.i(hVar.f6230a, "stopRecording");
                Oc.f fVar = hVar.f6253s;
                if (fVar != null) {
                    fVar.cancel();
                }
                if (hVar.f6255u == 2) {
                    hVar.i(5);
                    hVar.b.t(new RunnableC0621s0(hVar, 8));
                } else if (hVar.d.isEmpty()) {
                    hVar.i(1);
                } else if (z4) {
                    hVar.b.t(new H1(hVar, 8));
                } else {
                    hVar.i(8);
                    hVar.g();
                }
            }
            C1540c.b();
            this.f8274j.setWorkSpaceRecording(false);
        }
    }

    @Override // V3.InterfaceC1077j0
    public final void zf() {
        Oc.h hVar = this.d;
        if (hVar != null) {
            hVar.h("");
            Oc.h hVar2 = this.d;
            hVar2.getClass();
            hVar2.f6249o = 60000L;
            s.e(0L, null, null);
            if (this.f8268a.f11991m) {
                C1540c.a();
            } else {
                U.a.a(this.f8268a.Zh());
            }
        }
    }
}
