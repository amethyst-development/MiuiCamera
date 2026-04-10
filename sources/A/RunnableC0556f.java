package A;

import A3.C0741x1;
import Hc.c;
import Te.a;
import android.os.Trace;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.room.AutoCloser;
import androidx.room.QueryInterceptorStatement;
import androidx.work.impl.background.systemalarm.DelayMetCommandHandler;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.b;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidEdit;
import com.android.camera.fragment.clone.FragmentTimeFreezeProcess;
import com.android.camera.fragment.dialog.FragmentSecondScreenAuthorize;
import com.android.camera.fragment.manually.FragmentManuallyExtra;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.log.Log;
import com.android.camera.log.LogP;
import com.android.camera.module.AmbilightModule;
import com.android.camera.module.BaseModule;
import com.android.camera.module.pano.PanoramaModule;
import com.android.camera.module.video.SlowMotionModule;
import com.android.camera.module.video.VideoCastModule;
import com.android.camera.ui.TextureVideoView;
import com.android.camera2.compat.theme.custom.mm.mimoji.MimojiTimbreAdapterMM;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.miui.extravideoxmalgo.XiaomiAlgoVideoInterpolatorImp.XiaomiAlgoVideoInterpolatorImp;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import com.xiaomi.renderengine.log.LogRE;
import hf.C2712j;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: renamed from: A.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0556f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f293a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC0556f(Object obj, int i10) {
        this.f293a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.timepicker.MaterialTimePicker.Ma(com.google.android.material.timepicker.MaterialTimePicker):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.miui.extravideoxmalgo.XiaomiAlgoVideoInterpolatorImp.XiaomiAlgoVideoInterpolatorImp.a(com.miui.extravideoxmalgo.XiaomiAlgoVideoInterpolatorImp.XiaomiAlgoVideoInterpolatorImp):void */
    @Override // java.lang.Runnable
    public final void run() {
        MimojiTimbreAdapterMM mimojiTimbreAdapterMM;
        switch (this.f293a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                ActivityBase activityBase = (ActivityBase) this.b;
                activityBase.getClass();
                LogP.i("ActivityBase", "dismissBlurCover.");
                activityBase.mj();
                break;
            case 1:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                Camera camera = (Camera) this.b;
                camera.getClass();
                DualScreenManager dualScreenManagerA = DualScreenManager.e.a();
                FragmentManager fragmentManager = camera.getSupportFragmentManager();
                kotlin.jvm.internal.l.f(fragmentManager, "fragmentManager");
                Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("FragmentSecondScreenAuthorize");
                DialogFragment dialogFragment = fragmentFindFragmentByTag instanceof DialogFragment ? (DialogFragment) fragmentFindFragmentByTag : null;
                if (dialogFragment != null) {
                    fragmentManager.beginTransaction().remove(dialogFragment).commitAllowingStateLoss();
                }
                FragmentSecondScreenAuthorize fragmentSecondScreenAuthorize = new FragmentSecondScreenAuthorize();
                fragmentSecondScreenAuthorize.setStyle(2, R.style.h4v);
                fragmentSecondScreenAuthorize.f14015a = new X(dualScreenManagerA);
                fragmentManager.beginTransaction().add(fragmentSecondScreenAuthorize, "FragmentSecondScreenAuthorize").commitAllowingStateLoss();
                break;
            case 2:
                ((A3.G2) this.b).getClass();
                Log.d("VlogProConfigChangeImpl", N2.g("initData sdkVersion: ", a.C0103a.f8632a.b()), new Object[0]);
                break;
            case 3:
                CameraSchedulers.lambda$static$4((Runnable) this.b);
                break;
            case 4:
                Ee.a aVar = (Ee.a) this.b;
                aVar.getClass();
                Trace.beginSection("CoverRenderEngine::init");
                aVar.f2240c = new Ke.a(De.e.b);
                aVar.d = new Ke.a(De.e.f1974a);
                aVar.f2241f = new Ge.h();
                aVar.f2242g = Be.m.b;
                LogRE.d("CoverRenderEngine", "CoverRenderEngine init");
                Trace.endSection();
                break;
            case 5:
                ((FragmentPolaroidEdit) this.b).f13171a.setAlpha(1.0f);
                break;
            case 6:
                Hc.e eVar = (Hc.e) this.b;
                if (eVar.b.f3486s != 5) {
                    Hc.g gVar = eVar.b;
                    if (gVar.f3482o != null) {
                        gVar.c(2);
                        c.a aVar2 = eVar.b.f3482o;
                        if (Hc.c.this.b.Si().f18266i != null && (Hc.c.this.b.Si().f18266i instanceof MiLiveModule)) {
                            ((MiLiveModule) Hc.c.this.b.Si().f18266i).stopVideoRecording(false, true);
                        }
                    }
                    break;
                }
                break;
            case 7:
                C2712j.I(new File(((com.xiaomi.microfilm.vlogpro.vp.a) this.b).f19177c));
                break;
            case 8:
                b.c.f12763a.a().b((BufferFormat) this.b);
                break;
            case 9:
                FragmentMimojiBottomList fragmentMimojiBottomList = (FragmentMimojiBottomList) this.b;
                if (fragmentMimojiBottomList.f19379d0.f8605f == 3 && (mimojiTimbreAdapterMM = fragmentMimojiBottomList.f19388l) != null) {
                    mimojiTimbreAdapterMM.hideProgress();
                    break;
                }
                break;
            case 10:
                ((FragmentMimojiFullScreen) this.b).Fe(8, 0, 0L);
                break;
            case 11:
                FragmentTimeFreezeProcess fragmentTimeFreezeProcess = (FragmentTimeFreezeProcess) this.b;
                if (fragmentTimeFreezeProcess.isAdded() && !fragmentTimeFreezeProcess.f13898r) {
                    if (fragmentTimeFreezeProcess.f13904y.getVisibility() == 0) {
                        fragmentTimeFreezeProcess.f13904y.setVisibility(4);
                    }
                    fragmentTimeFreezeProcess.f13904y.setTag(Boolean.FALSE);
                    fragmentTimeFreezeProcess.f13904y.setText((CharSequence) null);
                    break;
                }
                break;
            case 12:
                AutoCloser.autoCloser$lambda$3((AutoCloser) this.b);
                break;
            case 13:
                QueryInterceptorStatement.execute$lambda$0((QueryInterceptorStatement) this.b);
                break;
            case 14:
                ((DelayMetCommandHandler) this.b).startWork();
                break;
            case 15:
                ((FragmentTopAlert) this.b).lambda$updateLyingDirectHint$27();
                break;
            case 16:
                FragmentTopMenu fragmentTopMenu = (FragmentTopMenu) this.b;
                fragmentTopMenu.f14802p0 = false;
                AlertDialog alertDialog = fragmentTopMenu.f14766W;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    fragmentTopMenu.f14766W = null;
                }
                break;
            case 17:
                ((AmbilightModule) this.b).lambda$notifyFirstFrameArrived$15();
                break;
            case 18:
                PanoramaModule.e eVar2 = (PanoramaModule.e) this.b;
                PanoramaModule panoramaModule = PanoramaModule.this;
                if (!((BaseModule) panoramaModule).mModuleStateMgr.isPaused() && !panoramaModule.isStopping()) {
                    V3.H0.impl().ifPresent(new V1.v(26));
                    if (!panoramaModule.mCaptureDirectionDecided) {
                        Log.d("PanoramaModule", "updatePreviewBitmap: captureDirectionDecided - %s %s", 0, Integer.valueOf(eVar2.d));
                        V3.H0.impl().ifPresent(new E3.b(eVar2, 15));
                        panoramaModule.mCaptureDirectionDecided = true;
                    }
                    V3.H0.impl().ifPresent(new C0741x1(eVar2, 21));
                    break;
                }
                break;
            case 19:
                ((SlowMotionModule) this.b).lambda$onActive$8();
                break;
            case 20:
                ((VideoCastModule) this.b).keepScreenOn();
                break;
            case 21:
                TextureVideoView.d dVar = ((TextureVideoView) this.b).f16649k;
                if (dVar != null) {
                    dVar.onError(1, 0);
                }
                break;
            case 22:
                ((View) this.b).sendAccessibilityEvent(128);
                break;
            case 23:
                ((MaterialTimePicker) this.b).lambda$onViewCreated$0();
                break;
            case 24:
                ((XiaomiAlgoVideoInterpolatorImp) this.b).lambda$doDecodeAndEncode$0();
                break;
            case 25:
                ((J0.a) this.b).a();
                break;
            case 26:
                ((LiveModuleSubVV) this.b).lambda$setFrameAvailable$5();
                break;
            case 27:
                ((MiLiveMasterModule) this.b).lambda$setOrientationParameter$10();
                break;
            case 28:
                ((MimojiVideoModule) this.b).lambda$onReviewDoneClicked$18();
                break;
            default:
                ((FragmentManuallyExtra) this.b).f14324a.sendAccessibilityEvent(128);
                break;
        }
    }
}
