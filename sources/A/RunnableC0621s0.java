package A;

import Te.a;
import android.animation.ObjectAnimator;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.startup.AppInitializer;
import com.android.camera.BatteryDetector;
import com.android.camera.features.mode.cinematic.CinematicModule;
import com.android.camera.features.mode.pro.photo.ProModule;
import com.android.camera.fragment.FragmentFilter;
import com.android.camera.fragment.clone.FragmentTimeFreezeProcess;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface.DownloadView;
import com.android.camera.log.Log;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.SuperMoonModule;
import com.android.camera.ui.zoom.ZoomRatioToggleView;
import com.android.camera2.compat.theme.custom.mm.mimoji.MimojiAvatarAdapterMM;
import com.android.camera2.compat.theme.custom.mm.top.IStrikethrough;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.material.search.SearchView;
import com.xiaomi.camera.data.repos.DataRepoInitializer;
import com.xiaomi.camera.mivi.MIVIParallelService;
import com.xiaomi.microfilm.vlogpro.vp.a;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import com.xiaomi.milive.music.FragmentLiveMasterMusicCut;
import com.xiaomi.milive.music.LiveMusicFrameAdapter;
import com.xiaomi.mimoji.common.module.MimojiModule;
import hf.C2712j;
import j6.C2796a;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import miuix.internal.widget.ArrowActionSheet;

/* JADX INFO: renamed from: A.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0621s0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f378a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC0621s0(Object obj, int i10) {
        this.f378a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.cinematic.CinematicModule.lj(com.android.camera.features.mode.cinematic.CinematicModule):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.LongExposureModule.Li(com.android.camera.module.LongExposureModule):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.mimoji.MimojiAvatarAdapterMM.AvatarViewViewHolder.d(com.android.camera2.compat.theme.custom.mm.mimoji.MimojiAvatarAdapterMM$AvatarViewViewHolder):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView.a(com.android.camera2.compat.theme.custom.mm.top.topbarview.TopBarView):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource.a(com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.camera.mivi.MIVIParallelService.a(com.xiaomi.camera.mivi.MIVIParallelService):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 1;
        boolean zC = false;
        switch (this.f378a) {
            case 0:
                BatteryDetector batteryDetector = (BatteryDetector) this.b;
                if (batteryDetector.e) {
                    return;
                }
                batteryDetector.b.registerReceiver(batteryDetector.f12067c, batteryDetector.f12066a, C2796a.d());
                batteryDetector.e = true;
                return;
            case 1:
                A3.Q0 q02 = (A3.Q0) this.b;
                q02.getClass();
                V3.c1.impl().ifPresent(new A3.P(q02, i10));
                A3.Q0.Fb("gain_break_num_tip");
                return;
            case 2:
                A3.G2 g2 = (A3.G2) this.b;
                com.xiaomi.microfilm.vlogpro.vp.a aVar = g2.f477h;
                int i11 = aVar.f19178f;
                a.b bVarC = aVar.c(i11);
                A3.I2 i22 = g2.f475f;
                String str = bVarC.f19183a;
                i22.e();
                i22.f495a.resetInAndOut();
                i22.f496c.removeClip(i22.f496c.getVideoClip(i11));
                i22.f496c.insertClip(i11, str).setMute();
                i22.f496c.removeAllVideoTransition();
                i22.c();
                XmsContext.getInstance().seekTimeline(i22.f495a, i22.f496c.getVideoClip(i11).getStartPos() + 1, 0);
                Log.d("VlogProPlayer", "reconnectTimeline", new Object[0]);
                i22.f495a.reconnect();
                return;
            case 3:
                ((Be.k) this.b).g();
                return;
            case 4:
                ((Dh.e) this.b).f2009r0.sendAccessibilityEvent(8);
                return;
            case 5:
                Context context = (Context) this.b;
                Context applicationContext = context.getApplicationContext();
                kotlin.jvm.internal.l.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
                ConcurrentHashMap concurrentHashMap = com.xiaomi.camera.cta.requester.c.f18356a;
                AppInitializer.getInstance((Application) applicationContext).initializeComponent(DataRepoInitializer.class);
                com.xiaomi.camera.cta.requester.c.d(new I9.a(context));
                return;
            case 6:
                ((ProModule) this.b).lambda$handledUltraPixelResult$9();
                return;
            case 7:
                L3.p pVar = (L3.p) this.b;
                if (pVar.b.b()) {
                    zC = pVar.b.c();
                } else {
                    pVar.b.a();
                }
                if (zC) {
                    synchronized (pVar.f4754c) {
                        try {
                            if (!pVar.e) {
                                pVar.a(pVar.d);
                            }
                        } finally {
                        }
                        break;
                    }
                    return;
                }
                return;
            case 8:
                Oc.h hVar = (Oc.h) this.b;
                hVar.getClass();
                XmsTimeline xmsTimeline = a.C0103a.f8632a.d;
                if (xmsTimeline == null) {
                    Log.e(hVar.f6230a, "stopRecording: error timeline is remove", new Object[0]);
                    return;
                } else {
                    xmsTimeline.stopPreviewRecording();
                    return;
                }
            case 9:
                P5.Z z4 = (P5.Z) this.b;
                z4.getClass();
                Log.d("MiCamera2", "enableSat: E", new Object[0]);
                P5.K.w0(z4.f6870E, z4.f6862A, true);
                z4.q0();
                Log.d("MiCamera2", "enableSat: X", new Object[0]);
                return;
            case 10:
                FragmentLiveMasterMusicCut fragmentLiveMasterMusicCut = (FragmentLiveMasterMusicCut) this.b;
                LiveMusicFrameAdapter liveMusicFrameAdapter = fragmentLiveMasterMusicCut.d;
                int i12 = fragmentLiveMasterMusicCut.f19204h;
                fragmentLiveMasterMusicCut.f19204h = 1 + i12;
                Qc.b bVar = liveMusicFrameAdapter.f19246h;
                if (bVar != null) {
                    bVar.f8055l = i12;
                    bVar.invalidate();
                }
                if (fragmentLiveMasterMusicCut.f19204h > fragmentLiveMasterMusicCut.f19214r) {
                    fragmentLiveMasterMusicCut.f19204h = 0;
                    ((FragmentLiveBaseMusic) fragmentLiveMasterMusicCut.f19205i).Td(fragmentLiveMasterMusicCut.e, fragmentLiveMasterMusicCut.f19200a);
                }
                fragmentLiveMasterMusicCut.ud();
                return;
            case 11:
                ((View) this.b).sendAccessibilityEvent(128);
                return;
            case 12:
                ((FragmentTimeFreezeProcess) this.b).mf();
                return;
            case 13:
                DownloadView downloadView = (DownloadView) this.b;
                downloadView.f15349a.setImageResource(downloadView.f15350c);
                ObjectAnimator objectAnimator = downloadView.b;
                if (objectAnimator != null) {
                    objectAnimator.end();
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(downloadView.f15349a, "rotation", 0.0f, 360.0f);
                downloadView.b = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setRepeatCount(-1);
                downloadView.b.setInterpolator(new LinearInterpolator());
                downloadView.b.setDuration(1000L);
                downloadView.b.start();
                return;
            case 14:
                FragmentZoomToggle fragmentZoomToggle = (FragmentZoomToggle) this.b;
                boolean z7 = fragmentZoomToggle.f14130h;
                ZoomRatioToggleView zoomRatioToggleView = fragmentZoomToggle.f14127c;
                if (zoomRatioToggleView == null || zoomRatioToggleView.getVisibility() != 0) {
                    return;
                }
                ZoomRatioToggleView zoomRatioToggleView2 = fragmentZoomToggle.f14127c;
                int lensZoomIndex = zoomRatioToggleView2.f17130k0 ? zoomRatioToggleView2.getLensZoomIndex() : com.android.camera.data.data.h.F(zoomRatioToggleView2.f17129k, zoomRatioToggleView2.f17127j, zoomRatioToggleView2.f17112a, z7);
                ZoomRatioToggleView zoomRatioToggleView3 = fragmentZoomToggle.f14127c;
                zoomRatioToggleView3.setZoomSelectedViewPosition(zoomRatioToggleView3.a(lensZoomIndex));
                return;
            case 15:
                int i13 = ArrowActionSheet.f25701g;
                miuix.appcompat.app.h hVar2 = ((ArrowActionSheet) this.b).d;
                throw null;
            case 16:
                ((CinematicModule) this.b).lambda$setOrientationParameter$9();
                return;
            case 17:
                FragmentFilter.ti((FragmentFilter) this.b);
                return;
            case 18:
                ((LongExposureModule) this.b).lambda$onSaveFinish$4();
                return;
            case 19:
                ((SuperMoonModule) this.b).lambda$setFrameAvailable$7();
                return;
            case 20:
                ((MimojiAvatarAdapterMM.AvatarViewViewHolder) this.b).lambda$updateItemDownloadState$0();
                return;
            case 21:
                ((IStrikethrough.IStrikethroughCallable) this.b).onShowEnd();
                return;
            case 22:
                ((TopBarView) this.b).lambda$new$0();
                return;
            case 23:
                ((SsMediaSource) this.b).startLoadingManifest();
                return;
            case 24:
                ((SearchView) this.b).requestFocusAndShowKeyboardIfNeeded();
                return;
            case 25:
                ((MIVIParallelService) this.b).lambda$onCreate$0();
                return;
            case 26:
                MimojiModule.lambda$updateFlashPreference$21((String) this.b);
                return;
            case 27:
                AlertDialog alertDialog = (AlertDialog) this.b;
                if (alertDialog.f24554a.f24472H0) {
                    alertDialog.dismiss();
                    return;
                }
                return;
            case 28:
                ((ActionBarOverlayLayout) this.b).l();
                return;
            default:
                com.android.camera.ui.lut.b bVar2 = (com.android.camera.ui.lut.b) this.b;
                bVar2.getClass();
                File file = new File(bVar2.b);
                if (file.exists()) {
                    C2712j.I(file);
                    return;
                }
                return;
        }
    }
}
