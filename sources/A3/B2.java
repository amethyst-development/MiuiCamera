package A3;

import A.RunnableC0621s0;
import A.b4;
import Qc.a;
import S3.g;
import Te.a;
import V3.InterfaceC1088p;
import ae.C1182b;
import ae.C1183c;
import android.content.Intent;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.TouchDelegate;
import androidx.room.AutoCloser;
import androidx.room.QueryInterceptorStatement;
import androidx.view.ComputableLiveData;
import androidx.work.impl.background.systemalarm.DelayMetCommandHandler;
import com.android.camera.R;
import com.android.camera.b;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentBottomReviewDone;
import com.android.camera.fragment.FragmentFilter;
import com.android.camera.fragment.beauty.BeautyJsonParamsFragment;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.android.camera.fragment.settings.CameraCommonPreferenceFragment;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.VideoBase;
import com.faceunity.pta_helper.gles.ProgramTexture2d;
import com.google.android.exoplayer2.offline.DownloadHelper;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.milab.videosdk.AudioExtraction;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen;
import com.xiaomi.mimoji.common.module.MimojiModule;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import fd.C2589a;
import j6.C2799d;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantLock;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import ob.f;
import qd.C3192a;
import v3.C3458b;
import w7.C3593b;
import wh.C3607a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f444a;
    public final /* synthetic */ Object b;

    public /* synthetic */ B2(Object obj, int i10) {
        this.f444a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.lifecycle.ComputableLiveData.b(androidx.lifecycle.ComputableLiveData):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.room.AutoCloser.a(androidx.room.AutoCloser):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.room.QueryInterceptorStatement.a(androidx.room.QueryInterceptorStatement):void */
    /* JADX DEBUG: Class process forced to load method for inline: androidx.work.impl.background.systemalarm.DelayMetCommandHandler.a(androidx.work.impl.background.systemalarm.DelayMetCommandHandler):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.top.FragmentTopAlert.Hi(com.android.camera.fragment.top.FragmentTopAlert):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.VideoBase.r9(com.android.camera.module.VideoBase):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.offline.DownloadHelper.g(com.google.android.exoplayer2.offline.DownloadHelper):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.mimoji.common.module.MimojiModule.K8(com.xiaomi.mimoji.common.module.MimojiModule):void */
    /* JADX WARN: Type inference failed for: r2v3, types: [Cd.b[], java.io.Serializable] */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 2;
        int i11 = 1;
        switch (this.f444a) {
            case 0:
                G2 g2 = (G2) this.b;
                g2.a1();
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0621s0(g2, i10));
                return;
            case 1:
                Cd.e eVar = (Cd.e) this.b;
                eVar.getClass();
                Cd.c cVar = eVar.f1715c;
                ReentrantLock reentrantLock = (ReentrantLock) cVar.d;
                try {
                    reentrantLock.lock();
                    cVar.f1712c = new Cd.b[128];
                    cVar.b = 0;
                    cVar.f1711a = 0;
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            case 2:
                Hc.g gVar = (Hc.g) this.b;
                gVar.e();
                XmsTimeline xmsTimeline = a.C0103a.f8632a.d;
                gVar.c(4);
                String str = gVar.f3467D;
                int i12 = gVar.f3474g;
                int i13 = gVar.f3473f;
                xmsTimeline.startRecordPreview(str, i12, i13, gVar.f3475h, i13 * i12 * 10, 1, gVar.f3493z, gVar.f3464A, gVar.f3465B, 0, TextUtils.isEmpty(gVar.f3477j) ? 1 : 2, 0, gVar.f3479l, 2);
                return;
            case 3:
                Ka.r rVar = (Ka.r) this.b;
                rVar.getClass();
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Ka.n(rVar));
                return;
            case 4:
                b.c.f12763a.a().b((BufferFormat) this.b);
                return;
            case 5:
                Rc.e eVar2 = (Rc.e) this.b;
                eVar2.getClass();
                Te.a aVar = a.C0103a.f8632a;
                String strB = aVar.b();
                Qc.a aVar2 = a.b.f8046a;
                aVar2.getClass();
                aVar2.f8043a = new AudioExtraction();
                XmsContext.getInstance().initContext();
                XmsContext.getInstance().setAudioExtractCallback(aVar2.d);
                Log.d("LiveMasterConfigChanges", "initData sdkVersion: " + strB, new Object[0]);
                Log.d(aVar.f8628a, "createPlayTimeLine", new Object[0]);
                aVar.e = XmsContext.getInstance().createTimeline();
                eVar2.f8268a.f11988k0.t(new A.E2(eVar2, 7));
                return;
            case 6:
                b4.c(((FragmentMimojiBottomList) this.b).f19374a, R.string.fhb, false);
                return;
            case 7:
                ((FragmentMimojiFullScreen) this.b).Gd();
                Optional<InterfaceC1088p> optionalImpl = InterfaceC1088p.impl();
                if (optionalImpl.isPresent()) {
                    InterfaceC1088p interfaceC1088p = optionalImpl.get();
                    if (interfaceC1088p instanceof MimojiVideoModule) {
                        interfaceC1088p.onReviewCancelClicked();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                FragmentDollyZoomProcess fragmentDollyZoomProcess = (FragmentDollyZoomProcess) this.b;
                fragmentDollyZoomProcess.Td(true);
                V3.E e = (V3.E) g.a.f8386a.c(V3.E.class);
                if (e != null) {
                    e.onExitClicked();
                }
                fragmentDollyZoomProcess.We();
                return;
            case 9:
                Zc.h hVar = (Zc.h) this.b;
                C1182b c1182b = hVar.f10577p;
                if (c1182b != null) {
                    c1182b.b();
                    C2589a c2589a = c1182b.e;
                    if (c2589a != null) {
                        c2589a.destroy();
                        c1182b.e = null;
                    }
                    Td.c cVar2 = c1182b.f10844a;
                    if (cVar2 != null) {
                        cVar2.c();
                        c1182b.f10844a = null;
                    }
                    ProgramTexture2d programTexture2d = c1182b.b;
                    if (programTexture2d != null) {
                        programTexture2d.release();
                        c1182b.b = null;
                    }
                    hVar.f10577p = null;
                    return;
                }
                return;
            case 10:
                ComputableLiveData.invalidationRunnable$lambda$1((ComputableLiveData) this.b);
                return;
            case 11:
                AutoCloser.executeAutoCloser$lambda$0((AutoCloser) this.b);
                return;
            case 12:
                QueryInterceptorStatement.simpleQueryForString$lambda$4((QueryInterceptorStatement) this.b);
                return;
            case 13:
                ((DelayMetCommandHandler) this.b).stopWork();
                return;
            case 14:
                FragmentFilter.ui((FragmentFilter) this.b);
                return;
            case 15:
                ((BeautyJsonParamsFragment) this.b).f13603a0 = false;
                return;
            case 16:
                ((FragmentTopAlert) this.b).lambda$showCloseConfirm$39();
                return;
            case 17:
                ((Camera2Module) this.b).lambda$prepareNormalCapture$4();
                return;
            case 18:
                ((VideoBase) this.b).lambda$enterSavePowerMode$2();
                return;
            case 19:
                ((DownloadHelper) this.b).lambda$onMediaPrepared$4();
                return;
            case 20:
                ((MiLiveModule) this.b).startPreview();
                return;
            case 21:
                ((MimojiModule) this.b).lambda$setOrientationParameter$19();
                return;
            case 22:
                ((DualScreenManager) this.b).g(C2799d.a(), true);
                return;
            case 23:
                hd.f fVar = (hd.f) this.b;
                fVar.getClass();
                if (!"19".equals(Z.a.g().l("pref_mimoji_model_verion", "v0"))) {
                    hd.f.m();
                }
                Gd.d dVar = Gd.d.f3091h;
                String str2 = Tc.t.f8590f;
                dVar.k(str2);
                C3192a c3192a = fVar.f22468p;
                c3192a.getClass();
                String strF = dVar.f();
                if (TextUtils.isEmpty(strF) || !Xb.t.i(strF)) {
                    c3192a.c();
                }
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.e.getClass();
                try {
                    ud.d.b(str2, fVar.f22475s0);
                    fVar.f22473r0 = true;
                    Xd.a.d.b(C1183c.a().f10853a, C1183c.a().b);
                    return;
                } catch (UnsatisfiedLinkError e2) {
                    Log.e("MIMOJI_MimojiFu2ControlImpl", "initFaceUnity: error " + e2.getMessage(), new Object[0]);
                    fVar.f22473r0 = false;
                    V3.E0.impl().ifPresent(new g5.c(i11));
                    return;
                }
            case 24:
                FragmentBottomReviewDone fragmentBottomReviewDone = (FragmentBottomReviewDone) this.b;
                fragmentBottomReviewDone.e.setVisibility(0);
                fragmentBottomReviewDone.d.setVisibility(0);
                fragmentBottomReviewDone.f13107c.setVisibility(4);
                AnimState animState = new AnimState();
                ViewProperty viewProperty = ViewProperty.ALPHA;
                AnimState animStateAdd = animState.add(viewProperty, 0.0d);
                Folme.useAt(fragmentBottomReviewDone.d).state().fromTo(animStateAdd, new AnimState().add(viewProperty, 0.5d), new AnimConfig().setEase(6, 100.0f)).then(animStateAdd, new AnimConfig().addListeners(new FragmentBottomReviewDone.a(fragmentBottomReviewDone)).setEase(6, 100.0f).setDelay(100L));
                return;
            case 25:
                ob.f fVar2 = (ob.f) this.b;
                f.a aVar3 = fVar2.f27177c;
                if (aVar3 != null) {
                    aVar3.a();
                    fVar2.f27177c = null;
                }
                fVar2.b.shutdown();
                return;
            case 26:
                int i14 = CameraCommonPreferenceFragment.f14565i0;
                CameraCommonPreferenceFragment cameraCommonPreferenceFragment = (CameraCommonPreferenceFragment) this.b;
                cameraCommonPreferenceFragment.f14555Y = true;
                cameraCommonPreferenceFragment.f14570h0.launch(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                return;
            case 27:
                C3458b c3458b = (C3458b) this.b;
                c3458b.b(0, true);
                c3458b.d = true;
                return;
            default:
                C3607a c3607a = (C3607a) this.b;
                c3607a.getClass();
                c3607a.b.setTouchDelegate(new TouchDelegate(new Rect(0, 0, c3607a.b.getWidth(), c3607a.b.getHeight()), c3607a.f29948c));
                return;
        }
    }
}
