package A;

import A3.C0675d2;
import Fc.l;
import P5.AbstractC0985a0;
import P5.J0;
import Te.a;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.provider.Settings;
import android.util.LongSparseArray;
import androidx.room.QueryInterceptorDatabase;
import androidx.view.FullyDrawnReporter;
import com.android.camera.ActivityBase;
import com.android.camera.AutoLockManager;
import com.android.camera.features.mode.pro.photo.ProModule;
import com.android.camera.features.mode.street.StreetModule;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.android.camera.fragment.dual.FragmentZoomPanel;
import com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.VideoBase;
import com.android.camera.ui.PanoMovingIndicatorView;
import com.android.camera.ui.ZoomViewMM;
import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.mtk.OfflineImageDataZipper;
import com.xiaomi.camera.mivi.qcom.ICameraImageReceiver;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.idm.api.IDMBase;
import com.xiaomi.idm.api.IDMBase$mConnection$1;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import com.xiaomi.mimoji.common.module.MimojiModule;
import com.xiaomi.renderengine.log.LogRE;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import v9.b;

/* JADX INFO: renamed from: A.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0567h0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f310a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0567h0(Qc.x xVar, MediaPlayer mediaPlayer) {
        this.f310a = 10;
        this.b = xVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview.Fb(com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.camera.mivi.qcom.ICameraImageReceiver.a(com.xiaomi.camera.mivi.qcom.ICameraImageReceiver):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.idm.api.IDMBase$mConnection$1.b(com.xiaomi.idm.api.IDMBase):void */
    @Override // java.lang.Runnable
    public final void run() {
        ActivityBase activityBase;
        int i10 = 0;
        switch (this.f310a) {
            case 0:
                AutoLockManager autoLockManager = (AutoLockManager) this.b;
                autoLockManager.getClass();
                Log.v("AutoLockManager", "[WTP]updateScreenOffTimeout: E");
                try {
                    autoLockManager.f12061a = Settings.System.getInt(Global.getApplication().getContentResolver(), "screen_off_timeout");
                    break;
                } catch (Settings.SettingNotFoundException e) {
                    Log.e("AutoLockManager", e.getMessage(), new Object[0]);
                }
                Log.v("AutoLockManager", "[WTP]updateScreenOffTimeout: X");
                return;
            case 1:
                C0675d2 c0675d2 = (C0675d2) this.b;
                SurfaceTexture surfaceTexture = c0675d2.f672s;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                Log.d("LiveSubVVImpl", "set external frame processor to null", new Object[0]);
                c0675d2.f670q.D(null);
                if (c0675d2.f667n != null) {
                    Log.d("LiveSubVVImpl", "release render", new Object[0]);
                    A3.l2 l2Var = c0675d2.f667n;
                    MIGL.glDeleteTextures(l2Var.f768x, "MiGLSurfaceViewRender");
                    int[] iArr = l2Var.f765u;
                    MIGL.glDeleteTextures(iArr, "MiGLSurfaceViewRender");
                    MIGL.glDeleteTextures(l2Var.f761q, "MiGLSurfaceViewRender");
                    MIGL.glDeleteFramebuffers(l2Var.f760p, "MiGLSurfaceViewRender");
                    MIGLUtil.resetArray(l2Var.f768x, iArr, l2Var.f761q, l2Var.f760p);
                    MIGL.glDeleteProgram((List<Integer>) Arrays.asList(Integer.valueOf(l2Var.e), Integer.valueOf(l2Var.f750f), Integer.valueOf(l2Var.f751g)), "MiGLSurfaceViewRender");
                    l2Var.e = 0;
                    l2Var.f750f = 0;
                    l2Var.f751g = 0;
                    return;
                }
                return;
            case 2:
                l.a aVar = Fc.m.this.f2886q;
                if (aVar == null || (activityBase = Fc.l.this.f2863g) == null || activityBase.Si().f18266i == null || !(Fc.l.this.f2863g.Si().f18266i instanceof MiLiveModule)) {
                    return;
                }
                ((MiLiveModule) Fc.l.this.f2863g.Si().f18266i).stopVideoRecording(false, true);
                return;
            case 3:
                Hc.c cVar = (Hc.c) this.b;
                cVar.getClass();
                Te.a aVar2 = a.C0103a.f8632a;
                Log.d("MiLiveProConfigChangesI", N2.g("initData sdkVersion: ", aVar2.b()), new Object[0]);
                Log.d(aVar2.f8628a, "createPlayTimeLine", new Object[0]);
                aVar2.e = XmsContext.getInstance().createTimeline();
                cVar.b.f11988k0.t(new Hc.a(i10));
                return;
            case 4:
                Ie.b bVar = (Ie.b) this.b;
                bVar.getClass();
                LogRE.d("PictureRenderEngine", "release start on PicGL Thread");
                Ce.c cVar2 = bVar.f3757c;
                if (cVar2 != null) {
                    cVar2.e();
                    bVar.f3757c = null;
                }
                synchronized (bVar.d) {
                    bVar.d.forEach(new H(19));
                    bVar.d.clear();
                    break;
                }
                bVar.e.a();
                return;
            case 5:
                ((ProModule) this.b).lambda$prepareNormalCapture$6();
                return;
            case 6:
                FragmentWatermarkPreview.Fb((FragmentWatermarkPreview) this.b);
                return;
            case 7:
                AbstractC0985a0 abstractC0985a0 = (AbstractC0985a0) this.b;
                int i11 = abstractC0985a0.L.get();
                int i12 = AbstractC0985a0.f6966X;
                if ((i11 & i12) != i12) {
                    int i13 = abstractC0985a0.L.get();
                    int i14 = AbstractC0985a0.f6967Y;
                    if ((i13 & i14) != i14) {
                        return;
                    }
                }
                if (abstractC0985a0.f6977K) {
                    return;
                }
                abstractC0985a0.f6977K = true;
                Log.d(abstractC0985a0.f7441a, abstractC0985a0.f6983R + "tryReleaseFinalImageListener: " + abstractC0985a0.f6981P, new Object[0]);
                MIVICaptureManager.releaseData(abstractC0985a0.f6981P);
                abstractC0985a0.f6981P = null;
                return;
            case 8:
                J0.b bVar2 = (J0.b) this.b;
                bVar2.getClass();
                OfflineImageDataZipper.getInstance().removeParallelTaskData(bVar2.f6796a.f6787I);
                P5.J0 j02 = bVar2.f6796a;
                j02.H(j02.b.f6886V, j02.f6787I);
                return;
            case 9:
                P9.n nVar = (P9.n) this.b;
                nVar.getClass();
                Locale locale = Locale.ENGLISH;
                ConcurrentHashMap concurrentHashMap = nVar.d;
                int size = concurrentHashMap.size();
                LongSparseArray<b.a> longSparseArray = nVar.f7723c;
                Log.d("ParallelDataZipper", B2.e(size, longSparseArray.size(), "mCaptureDataArray: ", ", mCaptureDataBeanArray: "), new Object[0]);
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    Log.d("ParallelDataZipper", String.format(Locale.ENGLISH, "printDataForDebug: mCaptureDataArray key: %d values: %s", entry.getKey(), ((v9.b) entry.getValue()).toString()), new Object[0]);
                }
                for (int i15 = 0; i15 < longSparseArray.size(); i15++) {
                    Log.d("ParallelDataZipper", String.format(Locale.ENGLISH, "printDataForDebug: mCaptureDataBeanArray key: %d values: %s", Long.valueOf(longSparseArray.keyAt(i15)), longSparseArray.valueAt(i15)), new Object[0]);
                }
                return;
            case 10:
                Qc.x xVar = (Qc.x) this.b;
                FragmentLiveBaseMusic.a aVar3 = xVar.f8090f;
                if (aVar3 != null) {
                    xVar.f8094j = 11;
                    FragmentLiveBaseMusic.this.ke();
                    return;
                }
                return;
            case 11:
                ((FragmentLiveMasterReview.b) this.b).b.f19304u.updateState(7);
                return;
            case 12:
                FragmentMimojiBottomList.mi((FragmentMimojiBottomList) this.b);
                return;
            case 13:
                ((FragmentCloneProcess) this.b).f13891m0 = false;
                return;
            case 14:
                ((FragmentDollyZoomProcess) this.b).f14071h0 = false;
                return;
            case 15:
                ((Optional) this.b).ifPresent(new C(28));
                return;
            case 16:
                BaseScaleZoomView baseScaleZoomView = ((FragmentZoomPanel) this.b).b;
                baseScaleZoomView.announceForAccessibility(baseScaleZoomView.getContentDescription());
                return;
            case 17:
                FullyDrawnReporter.reportRunnable$lambda$2((FullyDrawnReporter) this.b);
                return;
            case 18:
                QueryInterceptorDatabase.beginTransactionWithListenerNonExclusive$lambda$3((QueryInterceptorDatabase) this.b);
                return;
            case 19:
                ((StreetModule) this.b).lambda$new$1();
                return;
            case 20:
                BaseModule.lambda$onPreviewMetaDataUpdate$15((WeakReference) this.b);
                return;
            case 21:
                ((Camera2Module) this.b).lambda$setFrameAvailable$13();
                return;
            case 22:
                ((VideoBase) this.b).lambda$setOrientationParameter$22();
                return;
            case 23:
                PanoMovingIndicatorView panoMovingIndicatorView = (PanoMovingIndicatorView) this.b;
                if (PanoMovingIndicatorView.a(panoMovingIndicatorView.f16488k) != panoMovingIndicatorView.f16486i) {
                    panoMovingIndicatorView.f16487j = (int) ((panoMovingIndicatorView.f16488k * 0.1f) + (panoMovingIndicatorView.f16487j * 0.9f));
                    panoMovingIndicatorView.f16486i = PanoMovingIndicatorView.a(r0);
                    panoMovingIndicatorView.invalidate();
                    panoMovingIndicatorView.f16483f.postDelayed(panoMovingIndicatorView.f16489l, 10L);
                    return;
                }
                return;
            case 24:
                int i16 = ZoomViewMM.f16787s0;
                ((ZoomViewMM) this.b).g();
                return;
            case 25:
                ((FragmentFriendDisplay) this.b).lambda$onSocketClose$5();
                return;
            case 26:
                ((ICameraImageReceiver) this.b).lambda$new$0();
                return;
            case 27:
                IDMBase$mConnection$1.m42onServiceConnected$lambda0((IDMBase) this.b);
                return;
            case 28:
                ((MiLiveMasterModule) this.b).lambda$startPreview$2();
                return;
            default:
                ((MimojiModule) this.b).lambda$notifyFirstFrameArrived$22();
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0567h0(Object obj, int i10) {
        this.f310a = i10;
        this.b = obj;
    }
}
