package A;

import P5.C0987b0;
import Te.a;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.widget.ContentLoadingProgressBar;
import com.android.camera.Camera;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.features.mode.pro.rec.ProRecModule;
import com.android.camera.fragment.FragmentBottomIntentDone;
import com.android.camera.fragment.FragmentMainContent;
import com.android.camera.fragment.beauty.BeautyJsonParamsFragment;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.fastmotion.FragmentFastMotionPro;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.fragment.settings.camcorder.SoundSettingFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogP;
import com.android.camera.log.LogU;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.video.SlowMotionModule;
import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent;
import com.xiaomi.camera.mivi.AidlBGServiceClient;
import com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import com.xiaomi.microfilm.vlogpro.mode.VlogProModule;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milive.music.FragmentLiveMasterMusicCut;
import com.xiaomi.mimoji.common.module.MimojiModule;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.TimeoutException;
import kc.d;
import mc.C2974a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f182a;
    public final /* synthetic */ Object b;

    public /* synthetic */ W2(Object obj, int i10) {
        this.f182a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule.Gi(com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.pro.rec.ProRecModule.qj(com.android.camera.features.mode.pro.rec.ProRecModule):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay.zh(com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.camera.mivi.AidlBGServiceClient.a(java.lang.String):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule.kj(com.xiaomi.microfilm.dualcam.mode.DualVideoGridModule):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.microfilm.milive.FragmentLiveReview.wc(com.xiaomi.microfilm.milive.FragmentLiveReview):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f182a) {
            case 0:
                ((TextView) this.b).setVisibility(8);
                return;
            case 1:
                FragmentLiveReview.wc((FragmentLiveReview) this.b);
                return;
            case 2:
                Hc.d dVar = (Hc.d) this.b;
                dVar.getClass();
                XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
                if (xmsTimeline != null) {
                    Log.d(dVar.f3444a, "stop playerTimeLine: ", new Object[0]);
                    XmsContext.getInstance().stop(xmsTimeline);
                    dVar.o(1);
                    return;
                }
                return;
            case 3:
                Ka.r rVar = (Ka.r) this.b;
                Ke.a aVar = rVar.f4327n;
                if (aVar != null) {
                    aVar.d();
                    rVar.f4327n = null;
                }
                if (rVar.f4324k != null) {
                    synchronized (rVar.f4328o) {
                        rVar.f4324k.e();
                        rVar.f4324k = null;
                        break;
                    }
                    return;
                }
                return;
            case 4:
                L3.l lVar = (L3.l) this.b;
                LogP.i("PerformanceManager", "traceStop");
                lVar.f4743k.b();
                return;
            case 5:
                Optional optional = (Optional) this.b;
                ((V3.B) optional.get()).a6();
                ((V3.B) optional.get()).Ah(false);
                return;
            case 6:
                Oc.c cVar = (Oc.c) this.b;
                cVar.getClass();
                XmsTimeline xmsTimeline2 = a.C0103a.f8632a.e;
                if (xmsTimeline2 == null || cVar.f6215t != 2) {
                    return;
                }
                Log.d(cVar.f6199a, "cancelCompose: ", new Object[0]);
                XmsContext.getInstance().cancelExport(xmsTimeline2);
                return;
            case 7:
                ((C0987b0) this.b).f7041a.K();
                return;
            case 8:
                FragmentLiveMasterMusicCut fragmentLiveMasterMusicCut = (FragmentLiveMasterMusicCut) this.b;
                if (fragmentLiveMasterMusicCut.f19200a != 0) {
                    fragmentLiveMasterMusicCut.f19201c.scrollBy((int) (fragmentLiveMasterMusicCut.e.getScrollX() / (fragmentLiveMasterMusicCut.e.equals(Qc.w.f8083c) ? 1.0f : (FragmentLiveMasterMusicCut.Zc() * 1.0f) / 60000.0f)), 0);
                    return;
                }
                fragmentLiveMasterMusicCut.f19201c.scrollToPosition(0);
                Qc.b bVar = fragmentLiveMasterMusicCut.d.f19246h;
                if (bVar != null) {
                    bVar.f8054k = 0;
                    return;
                }
                return;
            case 9:
                LogU.i(((FragmentBottomAction) this.b).TAG, "showReverseConfirmDialog onClick negative");
                return;
            case 10:
                ((ContentLoadingProgressBar) this.b).lambda$new$1();
                return;
            case 11:
                FragmentFastMotionPro fragmentFastMotionPro = (FragmentFastMotionPro) this.b;
                if (fragmentFastMotionPro.isAdded()) {
                    fragmentFastMotionPro.d.sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 12:
                ((ProRecModule) this.b).lambda$new$0();
                return;
            case 13:
                FragmentBottomIntentDone fragmentBottomIntentDone = (FragmentBottomIntentDone) this.b;
                if (fragmentBottomIntentDone.getView() != null) {
                    fragmentBottomIntentDone.getView().setVisibility(4);
                    return;
                }
                return;
            case 14:
                ((FragmentMainContent) this.b).f13374l.e = true;
                return;
            case 15:
                BeautyJsonParamsFragment.ui((BeautyJsonParamsFragment) this.b);
                return;
            case 16:
                Camera2Module.lambda$setOrientationParameter$39((WeakReference) this.b);
                return;
            case 17:
                ((SlowMotionModule) this.b).lambda$showHighTemperatureTips$14();
                return;
            case 18:
                ((FragmentFriendDisplay) this.b).lambda$startCaptureAnimation$1();
                return;
            case 19:
                ((MainTopBar) this.b).lambda$expandMenuIndicator$30();
                return;
            case 20:
                AidlBGServiceClient.lambda$handleFailedCase$3((String) this.b);
                return;
            case 21:
                ((DualVideoGridModule) this.b).addBottomControl();
                return;
            case 22:
                ((VlogProModule) this.b).lambda$setOrientationParameter$5();
                return;
            case 23:
                ((MimojiModule) this.b).addViewForGestureRecognize();
                return;
            case 24:
                d3.m.impl().ifPresent(new K0((Camera.d) this.b, 28));
                return;
            case 25:
                ((CosmeticMirrorModule) this.b).lambda$onInactive$8();
                return;
            case 26:
                kc.d dVar2 = (kc.d) this.b;
                dVar2.f23307c.removeCallbacks(dVar2.e);
                jc.g gVar = dVar2.f23313k;
                boolean z4 = gVar != null;
                if (z4 || dVar2.f23314l) {
                    try {
                        dVar2.f23308f.unbindService(dVar2.d);
                    } catch (IllegalArgumentException e) {
                        C2974a.b("ServiceConnector.Impl", null, "Failed to unbind: " + e, new Object[0]);
                    }
                }
                if (z4) {
                    dVar2.d(gVar, false);
                    try {
                        gVar.asBinder().unlinkToDeath(dVar2, 0);
                    } catch (NoSuchElementException e2) {
                        C2974a.b("ServiceConnector.Impl", e2, "death recipient already released", new Object[0]);
                    }
                    dVar2.f23313k = null;
                }
                dVar2.f23314l = false;
                dVar2.f23315m = false;
                synchronized (dVar2) {
                    break;
                }
                while (true) {
                    kc.e eVarPoll = dVar2.f23306a.poll();
                    if (eVarPoll == null) {
                        return;
                    }
                    if (!d.a.class.isInstance(eVarPoll)) {
                        eVarPoll = null;
                    }
                    d.a aVar2 = (d.a) eVarPoll;
                    if (aVar2 != null) {
                        try {
                            aVar2.cancel(false);
                        } catch (Throwable th2) {
                            C2974a.b("ServiceConnector.Impl", null, X.j(th2, new StringBuilder("cancelPendingJobs exception :")), new Object[0]);
                            aVar2.d.removeCallbacksAndMessages(aVar2);
                            if (!aVar2.isDone()) {
                                aVar2.completeExceptionally(new TimeoutException());
                            }
                        }
                    }
                }
                break;
            case 27:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((FrameLayout) this.b).setScaleX(1.0f);
                return;
            case 28:
                FragmentOCRContent.Db((FragmentOCRContent) this.b);
                return;
            default:
                int i10 = SoundSettingFragment.f14588g0;
                SoundSettingFragment soundSettingFragment = (SoundSettingFragment) this.b;
                soundSettingFragment.getClass();
                LogU.i("SoundSettingFragment", "onClick PermissionNotAskDialog cancel");
                soundSettingFragment.ri();
                return;
        }
    }
}
