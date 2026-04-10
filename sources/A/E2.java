package A;

import Ab.a;
import Te.a;
import android.provider.Settings;
import android.text.Layout;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.android.camera.b;
import com.android.camera.fragment.FragmentTimerCapture;
import com.android.camera.fragment.beauty.BeautyJsonParamsFragment;
import com.android.camera.fragment.dual.FragmentZoomPanel;
import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompter;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.FastmotionTextureVideoView;
import com.android.camera.ui.ModeSelectView;
import com.android.camera.ui.ZoomViewMM;
import com.android.camera2.compat.theme.custom.mm.aid.FriendStreamTextureView;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.faceunity.core.faceunity.FUSceneKit;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoEncoderAsync;
import com.xiaomi.Video2GifEditer.EffectMediaPlayer;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.engine.MiCameraAlgo;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import mc.C2974a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26a;
    public final /* synthetic */ Object b;

    public /* synthetic */ E2(Object obj, int i10) {
        this.f26a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.fragment.app.Fragment.Aa(androidx.fragment.app.Fragment):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.work.impl.workers.ConstraintTrackingWorker.a(androidx.work.impl.workers.ConstraintTrackingWorker):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoEncoderAsync.a(com.miui.extravideoxmalgo.xaiomiAlogMedia.XiaomiAlgoEncoderAsync):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.Ii(com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList.Zh(com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList):void */
    @Override // java.lang.Runnable
    public final void run() {
        EffectMediaPlayer effectMediaPlayer;
        int i10 = 3;
        int i11 = 4;
        boolean z4 = false;
        switch (this.f26a) {
            case 0:
                F2 f22 = (F2) this.b;
                f22.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    f22.f31a = Settings.System.getInt(f22.f33f, "screen_brightness_mode");
                    f22.b();
                    break;
                } catch (Settings.SettingNotFoundException | SecurityException e) {
                    Log.w("CameraBrightness", "adjustBrightness: ", e);
                }
                Log.d("CameraBrightness", W.a(jCurrentTimeMillis, "ms", new StringBuilder("adjustBrightness: cost=")), new Object[0]);
                return;
            case 1:
                b.C0201b c0201b = (b.C0201b) this.b;
                synchronized (c0201b.d) {
                    Log.i("LocalParallelService", "starting mivi engine", new Object[0]);
                    L3.l.g().m("initMiviEngine");
                    MiCameraAlgo.init(Global.getApplication());
                    L3.l.g().c("initMiviEngine");
                    c0201b.e = true;
                    c0201b.d.notifyAll();
                    break;
                }
                return;
            case 2:
                A3.G2 g2 = (A3.G2) this.b;
                A3.K2 k22 = g2.d;
                if (k22 != null) {
                    try {
                        k22.f521a0.lock();
                        Log.d("VlogProRecorder", "release X", new Object[0]);
                        if (k22.f519Z == 3 || k22.f519Z == 4) {
                            A3.K2.b(k22.f542y);
                        }
                        k22.i();
                        k22.c();
                        if (k22.f526h != null) {
                            XmsContext.getInstance().removeTimeline(k22.f526h);
                            k22.f526h = null;
                        }
                        XmsContext.getInstance().setPreviewRecordCallback(null);
                        Log.d("VlogProRecorder", "release E", new Object[0]);
                        k22.f521a0.unlock();
                        g2.d = null;
                    } catch (Throwable th2) {
                        k22.f521a0.unlock();
                        throw th2;
                    }
                }
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new H1(g2, i10));
                return;
            case 3:
                Log.d("CameraOpenObservable", "onDispose: listener: " + ((a.C0001a) ((Ab.f) this.b)).hashCode(), new Object[0]);
                return;
            case 4:
                Be.k.this.i();
                return;
            case 5:
                FragmentVideoPrompter fragmentVideoPrompter = (FragmentVideoPrompter) this.b;
                Layout layout = fragmentVideoPrompter.f15005g;
                if (layout != null) {
                    fragmentVideoPrompter.b.scrollTo(0, fragmentVideoPrompter.Td() * (layout.getLineForOffset(fragmentVideoPrompter.f15023u) - 1));
                }
                if (fragmentVideoPrompter.f14992V) {
                    fragmentVideoPrompter.Ac();
                    return;
                }
                return;
            case 6:
                Fc.m mVar = ((Fc.l) this.b).e;
                if (mVar != null) {
                    ReentrantLock reentrantLock = mVar.f2891v;
                    try {
                        reentrantLock.lock();
                        Log.d(mVar.f2873a, "release", new Object[0]);
                        Fc.j jVar = mVar.b;
                        if (jVar != null) {
                            jVar.c();
                            mVar.b = null;
                        }
                        mVar.e.f11988k0.t(new S3(mVar, i11));
                        mVar.e(0);
                        mVar.e = null;
                        MiLiveModule.unloadLibs(mVar.hashCode());
                        reentrantLock.unlock();
                        return;
                    } catch (Throwable th3) {
                        reentrantLock.unlock();
                        throw th3;
                    }
                }
                return;
            case 7:
                Rc.e eVar = (Rc.e) this.b;
                eVar.getClass();
                a.C0103a.f8632a.a();
                Oc.h hVar = eVar.d;
                if (hVar != null) {
                    hVar.c();
                    return;
                }
                return;
            case 8:
                FragmentLiveMasterReview fragmentLiveMasterReview = (FragmentLiveMasterReview) this.b;
                fragmentLiveMasterReview.f19293k.setVisibility(0);
                fragmentLiveMasterReview.f19287h.setVisibility(8);
                return;
            case 9:
                LogU.i(((FragmentMimojiBottomList) this.b).TAG, "delete onClick negative");
                return;
            case 10:
                ((FragmentZoomPanel) this.b).b.sendAccessibilityEvent(128);
                return;
            case 11:
                ((Fragment) this.b).lambda$performCreateView$0();
                return;
            case 12:
                FragmentTimerCapture fragmentTimerCapture = (FragmentTimerCapture) this.b;
                if (fragmentTimerCapture.getBaseModule().isPresent()) {
                    int moduleIndex = fragmentTimerCapture.getBaseModule().get().getModuleIndex();
                    if (!s4.i.s(moduleIndex) && moduleIndex != 187 && moduleIndex != 191) {
                        z4 = true;
                    }
                }
                fragmentTimerCapture.Zc(400L, true, z4);
                return;
            case 13:
                ((View) this.b).sendAccessibilityEvent(128);
                return;
            case 14:
                BeautyJsonParamsFragment beautyJsonParamsFragment = (BeautyJsonParamsFragment) this.b;
                if (beautyJsonParamsFragment.isAdded()) {
                    if (Xb.I.b(beautyJsonParamsFragment.getContext())) {
                        beautyJsonParamsFragment.f13600W.scroll(-1, 0);
                        return;
                    } else {
                        beautyJsonParamsFragment.f13600W.scroll(1, 0);
                        return;
                    }
                }
                return;
            case 15:
                FastmotionTextureVideoView.i iVar = ((FastmotionTextureVideoView) this.b).f16192k;
                return;
            case 16:
                ((ModeSelectView) this.b).f16424h = true;
                return;
            case 17:
                int i12 = ZoomViewMM.f16787s0;
                ((ZoomViewMM) this.b).getClass();
                return;
            case 18:
                ((FriendStreamTextureView.DisplayActionOnVideoListener) this.b).onStreamingReConnect();
                return;
            case 19:
                ((MainTopBar) this.b).lambda$collapseMenuIndicator$31();
                return;
            case 20:
                ((DefaultAnalyticsCollector) this.b).releaseInternal();
                return;
            case 21:
                ((DashMediaSource) this.b).lambda$new$0();
                return;
            case 22:
                ((XiaomiAlgoEncoderAsync) this.b).lambda$stop$0();
                return;
            case 23:
                com.xiaomi.continuity.channel.b bVar = (com.xiaomi.continuity.channel.b) this.b;
                synchronized (bVar) {
                    C2974a.a("ContinuityChannel.Manager", "binderDied need notify app.size=" + bVar.f18623c.size(), new Object[0]);
                    Iterator it = bVar.f18623c.iterator();
                    while (it.hasNext()) {
                        bVar.b.post((Runnable) it.next());
                        break;
                    }
                }
                return;
            case 24:
                ((DualVideoModuleBase) this.b).lambda$notifyFirstFrameArrived$69();
                return;
            case 25:
                ((MiLiveModule) this.b).lambda$startPreview$0();
                return;
            case 26:
                ConstraintTrackingWorker.startWork$lambda$0((ConstraintTrackingWorker) this.b);
                return;
            case 27:
                gd.g gVar = (gd.g) this.b;
                if (!Tc.t.a(gVar.f22262w) || (effectMediaPlayer = gVar.f22251k) == null) {
                    gVar.h();
                    return;
                } else {
                    effectMediaPlayer.ResumePreView();
                    gVar.k(false);
                    return;
                }
            case 28:
                hd.f fVar = (hd.f) this.b;
                fVar.getClass();
                FUSceneKit.getInstance().addScene(fVar.f22447e0.b, new W1.f(fVar));
                return;
            default:
                ((FragmentMoreModeBase) this.b).Td();
                return;
        }
    }
}
