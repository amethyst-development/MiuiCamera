package A;

import P5.AbstractC0985a0;
import Te.a;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CaptureResult;
import android.media.MediaPlayer;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.helper.widget.Carousel;
import com.android.camera.Camera;
import com.android.camera.features.mode.pixel.PixelModule;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.fragment.BaseFragmentUseGuide;
import com.android.camera.fragment.beauty.BeautyJsonParamsFragment;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.FilmDreamModule;
import com.android.camera.module.VideoModule;
import com.android.camera.ui.SeekBarCompat;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import com.xiaomi.camera.mivi.qcom.ICameraImageReceiver;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.idm.api.IDMBase;
import com.xiaomi.idm.api.IDMBase$mConnection$1;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.vlog.vv.FragmentVVFeature;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import com.xiaomi.renderengine.log.LogRE;
import io.reactivex.FlowableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f115a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ O1(Qc.x xVar, MediaPlayer mediaPlayer) {
        this.f115a = 11;
        this.b = xVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.constraintlayout.helper.widget.Carousel.a(androidx.constraintlayout.helper.widget.Carousel):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.pixel.PixelModule.Ei(com.android.camera.features.mode.pixel.PixelModule):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.BaseFragmentUseGuide.wc(com.android.camera.fragment.BaseFragmentUseGuide):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.film.FragmentFilmDreamProcess.Ac(com.android.camera.fragment.film.FragmentFilmDreamProcess):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.film.FragmentTimeBackflowProcess.Ac(com.android.camera.fragment.film.FragmentTimeBackflowProcess):void */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SurfaceTexture surfaceTexture;
        boolean z4;
        Boolean bool = null;
        int i10 = 1;
        int i11 = 0;
        switch (this.f115a) {
            case 0:
                Camera camera = (Camera) this.b;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                FrameLayout frameLayout = camera.f11981e0;
                if (frameLayout != null) {
                    Object tag = frameLayout.getTag();
                    if (tag instanceof Boolean) {
                        bool = (Boolean) tag;
                        if (bool.booleanValue()) {
                            camera.f11981e0.removeView(camera.f11982f0);
                        } else {
                            camera.f11981e0.removeView(camera.f11983g0);
                        }
                    } else {
                        LogK.w(camera.f12097W0, "mPreviewLayout has no TAG for adding mPureSurfaceView or mSurfaceView");
                    }
                }
                String str = camera.f12097W0;
                Locale locale = Locale.ENGLISH;
                LogK.d(str, "mPreviewLayout need use ".concat(bool.booleanValue() ? "mPureSurfaceView" : "mSurfaceView"));
                if (camera.f11965N0) {
                    long dismissPureBlurDelayTime = camera.Si().f18266i != null ? camera.Si().f18266i.getDismissPureBlurDelayTime() : 0L;
                    if (dismissPureBlurDelayTime < 1) {
                        camera.G3();
                    } else {
                        camera.f12015y0.postDelayed(new L0(camera, i10), dismissPureBlurDelayTime);
                    }
                    camera.f11965N0 = bool.booleanValue();
                    return;
                }
                return;
            case 1:
                A3.K2 k22 = (A3.K2) this.b;
                ReentrantLock reentrantLock = k22.f521a0;
                reentrantLock.lock();
                A3.t2 t2Var = k22.f524f;
                if (t2Var != null && (surfaceTexture = t2Var.d) != null && !surfaceTexture.isReleased()) {
                    t2Var.d.updateTexImage();
                }
                reentrantLock.unlock();
                return;
            case 2:
                B3.b bVar = (B3.b) this.b;
                FlowableEmitter<CaptureResult> flowableEmitter = bVar.f1063c;
                if (flowableEmitter != null) {
                    flowableEmitter.onComplete();
                }
                Disposable disposable = bVar.d;
                if (disposable != null && !disposable.isDisposed()) {
                    bVar.d.dispose();
                }
                Iterator it = bVar.b.iterator();
                while (it.hasNext()) {
                    ((B3.d) it.next()).getClass();
                }
                return;
            case 3:
                ((PixelModule) this.b).lambda$handledUltraPixelResult$0();
                return;
            case 4:
                FragmentPolaroidReview fragmentPolaroidReview = (FragmentPolaroidReview) this.b;
                Optional.ofNullable(fragmentPolaroidReview.getActivity()).ifPresent(new T0(fragmentPolaroidReview, 5));
                return;
            case 5:
                LogRE.d("GlHandlerThread", "getEglCore: " + ((Ge.k) this.b).f3147c);
                return;
            case 6:
                Hc.c cVar = (Hc.c) this.b;
                Hc.g gVar = cVar.f3435f;
                if (gVar != null) {
                    ReentrantLock reentrantLock2 = gVar.f3487t;
                    try {
                        reentrantLock2.lock();
                        Log.d(gVar.f3471a, "release", new Object[0]);
                        a.C0103a.f8632a.f();
                        XmsContext.getInstance().setPreviewRecordCallback(null, true);
                        XmsContext.getInstance().unRegisterMessageHandler();
                        T0.c cVar2 = gVar.f3466C;
                        if (cVar2 != null) {
                            cVar2.d();
                            gVar.f3466C = null;
                        }
                        gVar.c(0);
                        reentrantLock2.unlock();
                        cVar.f3435f.f3481n = null;
                    } catch (Throwable th2) {
                        reentrantLock2.unlock();
                        throw th2;
                    }
                }
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Hc.b(i11));
                return;
            case 7:
                int i12 = WmSettingFragment.f15131B0;
                WmSettingFragment wmSettingFragment = (WmSettingFragment) this.b;
                wmSettingFragment.getClass();
                wmSettingFragment.f15132A0.launch(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                return;
            case 8:
                ((Ge.f) this.b).h();
                return;
            case 9:
                AbstractC0985a0 abstractC0985a0 = (AbstractC0985a0) this.b;
                AtomicInteger atomicInteger = abstractC0985a0.L;
                if ((atomicInteger.get() & abstractC0985a0.A()) != abstractC0985a0.A()) {
                    int i13 = atomicInteger.get();
                    int i14 = AbstractC0985a0.f6966X;
                    z4 = (i13 & i14) == i14;
                }
                Log.d(abstractC0985a0.f7441a, abstractC0985a0.f6983R + "shouldHandleCaptureFinished: " + z4, new Object[0]);
                if (!z4 || abstractC0985a0.f6973G) {
                    return;
                }
                abstractC0985a0.f6973G = true;
                abstractC0985a0.C();
                return;
            case 10:
                P5.O0 o02 = (P5.O0) this.b;
                o02.getClass();
                OfflineSessionManager.getInstance().tryCloseOfflineSession(o02.f7456s);
                return;
            case 11:
                Qc.x xVar = (Qc.x) this.b;
                FragmentLiveBaseMusic.a aVar = xVar.f8090f;
                if (aVar == null || xVar.b == null) {
                    return;
                }
                FragmentLiveBaseMusic fragmentLiveBaseMusic = FragmentLiveBaseMusic.this;
                Log.d(fragmentLiveBaseMusic.Zc(), "OnSeekCompleteListener", new Object[0]);
                Handler handler = fragmentLiveBaseMusic.f19197k.f8092h;
                if (handler != null) {
                    handler.post(new A3.F(aVar, 10));
                    return;
                }
                return;
            case 12:
                FragmentMimojiBottomList.ah((FragmentMimojiBottomList) this.b);
                return;
            case 13:
                ((Optional) this.b).ifPresent(new C(28));
                return;
            case 14:
                ((Carousel) this.b).lambda$updateItems$0();
                return;
            case 15:
                LogU.i(((FragmentFilmDreamProcess) this.b).TAG, "showExitConfirm onClick negative");
                return;
            case 16:
                FragmentTimeBackflowProcess.Ac((FragmentTimeBackflowProcess) this.b);
                return;
            case 17:
                ((BaseFragmentUseGuide) this.b).lambda$onResume$0();
                return;
            case 18:
                BeautyJsonParamsFragment beautyJsonParamsFragment = (BeautyJsonParamsFragment) this.b;
                if (beautyJsonParamsFragment.isAdded()) {
                    beautyJsonParamsFragment.d0();
                    return;
                }
                return;
            case 19:
                FragmentTopMenu fragmentTopMenu = (FragmentTopMenu) this.b;
                if (fragmentTopMenu.isAdded()) {
                    fragmentTopMenu.f14801p.sendAccessibilityEvent(128);
                    return;
                }
                return;
            case 20:
                ((FilmDreamModule) this.b).lambda$setFrameAvailable$1();
                return;
            case 21:
                ((VideoModule) this.b).lambda$prepareRecordingUI$19();
                return;
            case 22:
                int i15 = SeekBarCompat.f16518p0;
                ((SeekBarCompat) this.b).b();
                return;
            case 23:
                ((BaseWorkspaceFragment) this.b).lambda$deleteActiveItem$10();
                return;
            case 24:
                ((View) this.b).sendAccessibilityEvent(128);
                return;
            case 25:
                ((SphericalGLSurfaceView) this.b).lambda$onDetachedFromWindow$0();
                return;
            case 26:
                ((ICameraImageReceiver) this.b).releaseAll();
                return;
            case 27:
                IDMBase$mConnection$1.m43onServiceConnected$lambda1((IDMBase) this.b);
                return;
            case 28:
                ((DualVideoModuleBase) this.b).lambda$tryAnimBlackCover$61();
                return;
            default:
                FragmentVVFeature.wc((FragmentVVFeature) this.b);
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ O1(Object obj, int i10) {
        this.f115a = i10;
        this.b = obj;
    }
}
