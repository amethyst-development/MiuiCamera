package o3;

import A.C0559f2;
import A.C0644w3;
import A3.C0;
import A3.H2;
import V3.InterfaceC1059a0;
import V3.InterfaceC1063c0;
import V3.L;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.annotation.UiThread;
import androidx.fragment.app.FragmentActivity;
import b0.C1292d;
import b0.C1298g;
import b0.J;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.features.mode.cinematic.FragmentCinematic;
import com.android.camera.features.mode.cinematic.FragmentCinematicDollyPanel;
import com.android.camera.features.mode.cinematic.FragmentCinematicDollyProcess;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentBottomReviewDone;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.features.mode.street.ui.FragmentEquipStreet;
import com.android.camera.features.mode.street.ui.FragmentStreet;
import com.android.camera.features.mode.street.ui.FragmentStreetSlide;
import com.android.camera.features.mode.street.ui.FragmentStreetWorkspace;
import com.android.camera.features.mode.street.ui.FragmentViewfinder;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.FragmentBeauty;
import com.android.camera.fragment.FragmentBottomIntentDone;
import com.android.camera.fragment.FragmentDeviceSlider;
import com.android.camera.fragment.FragmentGallery;
import com.android.camera.fragment.FragmentMainContent;
import com.android.camera.fragment.FragmentMasterFilter;
import com.android.camera.fragment.FragmentModuleContent;
import com.android.camera.fragment.FragmentPanelBackground;
import com.android.camera.fragment.FragmentPanelDemo;
import com.android.camera.fragment.FragmentPanorama;
import com.android.camera.fragment.FragmentReferenceLine;
import com.android.camera.fragment.FragmentSwitchButtons;
import com.android.camera.fragment.FragmentTimerCapture;
import com.android.camera.fragment.FragmentWideSelfie;
import com.android.camera.fragment.aiwatermark.FragmentAIWatermark;
import com.android.camera.fragment.aiwatermark.FragmentSuperMoon;
import com.android.camera.fragment.aiwatermark.FragmentWatermark;
import com.android.camera.fragment.ambilight.FragmentAmbilight;
import com.android.camera.fragment.beauty.VideoBokehLevelFragment;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.clone.FragmentCloneGallery;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.clone.FragmentCloneUseGuide;
import com.android.camera.fragment.clone.FragmentSlowShutterUseGuide;
import com.android.camera.fragment.clone.FragmentTimeFreezeProcess;
import com.android.camera.fragment.clone.FragmentTimeFreezeUseGuide;
import com.android.camera.fragment.dialog.TopMenuNewbieDialogFragment;
import com.android.camera.fragment.dialog.ZoomFingerNewbieDialogFragment;
import com.android.camera.fragment.diraudio.FragmentAudioGain;
import com.android.camera.fragment.diraudio.FragmentDirectionAudio;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomUseGuide;
import com.android.camera.fragment.dual.FragmentDualMenu;
import com.android.camera.fragment.dual.FragmentZoomPanel;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.fragment.fastmotion.FragmentFastMotion;
import com.android.camera.fragment.fastmotion.FragmentFastMotionProExtra;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.android.camera.fragment.film.FragmentFilmGallery;
import com.android.camera.fragment.film.FragmentFilmPreview;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.android.camera.fragment.fnumber.FragmentFNumberAdjust;
import com.android.camera.fragment.fullscreen.FragmentFullScreen;
import com.android.camera.fragment.halo.FragmentHaloNew;
import com.android.camera.fragment.halo.FragmentHaloOld;
import com.android.camera.fragment.lighting.FragmentLightView;
import com.android.camera.fragment.manually.FragmentManually;
import com.android.camera.fragment.manually.FragmentManuallyExtra;
import com.android.camera.fragment.manually.FragmentProPanel;
import com.android.camera.fragment.mode.more.FragmentMoreModePopup;
import com.android.camera.fragment.mode.more.FragmentMoreModeTab;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.fragment.modeselector.FragmentZoomView;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenu1;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenu2;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenu3;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.fragment.smartComposition.FragmentSmartComposition;
import com.android.camera.fragment.softlight.FragmentSoftlight;
import com.android.camera.fragment.subtitle.FragmentSubtitle;
import com.android.camera.fragment.top.FragmentTopBar;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompter;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompterAdjust;
import com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview;
import com.android.camera.fragment.zoomring.FragmentStreetZoomRing;
import com.android.camera.fragment.zoomring.FragmentZoomRing;
import com.android.camera.guide.FragmentNewBieGuide;
import com.android.camera.guide.FragmentSecondScreenNewBieGuide;
import com.android.camera.log.Log;
import com.android.camera.ui.lut.FragmentLut;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.cv.FragmentManualPictureStyleLegacy;
import com.android.camera2.compat.theme.custom.cv.cvlens.FragmentCvLens;
import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;
import com.android.camera2.compat.theme.custom.mm.manually.FragmentManualWorkspace;
import com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig;
import com.google.android.exoplayer2.audio.WavUtil;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.mlkit.common.MlKitException;
import com.iqiyi.android.qigsaw.core.common.SplitElfFile;
import com.iqiyi.android.qigsaw.core.splitreport.SplitInstallError;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCR;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocPreview;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocShot;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentIDCard;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import com.xiaomi.microfilm.ui.FragmentMicroFilm;
import com.xiaomi.microfilm.vlog.vv.FragmentSlowMotionView;
import com.xiaomi.microfilm.vlog.vv.FragmentVVFeature;
import com.xiaomi.microfilm.vlog.vv.FragmentVVGallery;
import com.xiaomi.microfilm.vlog.vv.FragmentVVPreview;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProPreview;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;
import com.xiaomi.milive.ui.FragmentKaleidoscope;
import com.xiaomi.milive.ui.FragmentLiveMasterProcess;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import com.xiaomi.milive.ui.FragmentLiveSpeed;
import com.xiaomi.milive.ui.FragmentLiveTemplate;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import com.xiaomi.mimoji.common.fragment.other.FragmentMimojiFullScreen;
import com.xiaomi.mimoji.gif.FragmentGifEdit;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import f0.C2294G;
import f0.C2296I;
import f0.C2300b;
import f0.C2321x;
import f0.d0;
import f0.f0;
import f0.p0;
import h2.C2674a;
import h2.C2675b;
import h2.C2676c;
import i7.RunnableC2761a;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import okio.Utf8;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import w7.C3593b;

/* JADX INFO: renamed from: o3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3080c {
    public final SparseArray<List<Integer>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3083f f27055c;
    public HashMap d;
    public final InterfaceC1063c0 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC1059a0 f27056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WeakReference<FragmentActivity> f27057g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f27060j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27054a = "Delegate@" + hashCode();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseArray<Set<Integer>> f27058h = new SparseArray<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseArray<Set<Integer>> f27059i = new SparseArray<>();

    /* JADX INFO: renamed from: o3.c$a */
    public class a {
        public final List<p3.g> b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f27061a = "OptRequest@" + hashCode();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayDeque f27062c = new ArrayDeque();

        public a(List<p3.g> list) {
            this.b = list;
        }

        @UiThread
        public final boolean a(FragmentActivity fragmentActivity, c2.c cVar) {
            boolean z4;
            int i10;
            Iterator<p3.g> it;
            BaseFragmentV2 fragmentCineManually;
            BaseFragmentV2 baseFragmentV2;
            FragmentBottomMenuBase cvLensBottomMenu;
            BaseFragmentV2 baseFragmentV22;
            BaseFragmentV2 fragmentBottomMenu1;
            BaseFragmentV2 shineBottomMenu;
            BaseFragmentV2 baseFragmentV23;
            BaseFragmentV2 baseFragmentV24;
            String name;
            BaseFragment baseFragment;
            int i11 = 0;
            if (this.b.isEmpty()) {
                return false;
            }
            if (fragmentActivity == null || fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
                Log.w(this.f27061a, "process skip caz activity is null or is finishing or destroyed!", new Object[0]);
                return false;
            }
            int i12 = 1;
            int size = this.b.size() - 1;
            while (true) {
                if (size < 0) {
                    z4 = false;
                    break;
                }
                p3.g gVar = this.b.get(size);
                if (gVar.c()) {
                    gVar.f27429f = true;
                    z4 = true;
                    break;
                }
                size--;
            }
            Log.v(this.f27061a, "apply start, async " + z4);
            F3.d dVar = new F3.d(3, this, fragmentActivity, cVar);
            if (z4) {
                Iterator<p3.g> it2 = this.b.iterator();
                while (it2.hasNext()) {
                    p3.g next = it2.next();
                    if (next.c()) {
                        C3081d c3081d = next.f27427a;
                        int i13 = c3081d.b;
                        int i14 = c3081d.f27064c;
                        int i15 = c3081d.d;
                        List<Integer> listB = C3080c.this.b(i13);
                        int iIntValue = listB.isEmpty() ? 240 : ((Integer) H2.g(i12, listB)).intValue();
                        p pVar = next.f27427a.f27067h;
                        ViewGroup viewGroup = (ViewGroup) fragmentActivity.findViewById(((C2674a) C3080c.this.f27056f).a(i13));
                        if (i15 != 240) {
                            i14 = i15;
                        }
                        C2676c c2676c = (C2676c) C3080c.this.e;
                        c2676c.getClass();
                        if (i14 == -8) {
                            fragmentCineManually = new FragmentCineManually();
                        } else if (i14 == -7) {
                            fragmentCineManually = new FragmentCineManuallyExtra();
                        } else if (i14 == -4) {
                            fragmentCineManually = new FragmentFriendHost();
                        } else if (i14 == -3) {
                            fragmentCineManually = new FragmentFriendDisplay();
                        } else if (i14 == -2) {
                            fragmentCineManually = new FragmentStreetWorkspace();
                        } else if (i14 == 218) {
                            fragmentCineManually = new FragmentLiveMasterReview();
                        } else if (i14 == 219) {
                            fragmentCineManually = new FragmentLiveMasterProcess();
                        } else if (i14 == 4082) {
                            fragmentCineManually = new FragmentAIWatermark();
                        } else if (i14 != 4083) {
                            switch (i14) {
                                case SplitInstallError.MD5_ERROR /* -13 */:
                                    fragmentCineManually = new FragmentVlogProPreview();
                                    break;
                                case SplitInstallError.SIGNATURE_MISMATCH /* -12 */:
                                    fragmentCineManually = new FragmentVlogProProcess();
                                    break;
                                case SplitInstallError.APK_FILE_ILLEGAL /* -11 */:
                                    fragmentCineManually = new FragmentCinemasterProcess();
                                    break;
                                default:
                                    if (i14 != 4094) {
                                        if (i14 != 4095) {
                                            switch (i14) {
                                                case 177:
                                                    fragmentCineManually = new FragmentDualMenu();
                                                    break;
                                                case 178:
                                                    fragmentCineManually = new FragmentPanelDemo();
                                                    break;
                                                case 179:
                                                    boolean z7 = C3593b.f29847h;
                                                    C3593b.C0436b.f29857a.e.getClass();
                                                    fragmentCineManually = new FragmentNewBieGuide();
                                                    break;
                                                case 180:
                                                    boolean z10 = C3593b.f29847h;
                                                    C3593b.C0436b.f29857a.E();
                                                    fragmentCineManually = new FragmentEquipStreet();
                                                    break;
                                                case 181:
                                                    fragmentCineManually = new FragmentSecondScreenNewBieGuide();
                                                    break;
                                                default:
                                                    if (i14 != 194) {
                                                        if (i14 != 204) {
                                                            if (i14 != 208) {
                                                                if (i14 != 215) {
                                                                    if (i14 != 254) {
                                                                        if (i14 != 3813) {
                                                                            if (i14 != 4080) {
                                                                                if (i14 != 4086) {
                                                                                    if (i14 != 1048565) {
                                                                                        if (i14 != 268435451) {
                                                                                            switch (i14) {
                                                                                                case 268435442:
                                                                                                    fragmentCineManually = new FragmentReferenceLine();
                                                                                                    break;
                                                                                                case 268435443:
                                                                                                    fragmentCineManually = new FragmentSlowMotionView();
                                                                                                    break;
                                                                                                case 268435444:
                                                                                                    fragmentCineManually = new FragmentTimeBackflowProcess();
                                                                                                    break;
                                                                                                case 268435445:
                                                                                                    fragmentCineManually = new FragmentCosmeticMirror();
                                                                                                    break;
                                                                                                case 268435446:
                                                                                                    fragmentCineManually = new FragmentBottomReviewDone();
                                                                                                    break;
                                                                                                case 268435447:
                                                                                                    fragmentCineManually = new FragmentOCR();
                                                                                                    break;
                                                                                                case 268435448:
                                                                                                    fragmentCineManually = new FragmentOCRContent();
                                                                                                    break;
                                                                                                case 268435449:
                                                                                                    fragmentCineManually = new FragmentTimerCapture();
                                                                                                    break;
                                                                                                default:
                                                                                                    switch (i14) {
                                                                                                        case 4088:
                                                                                                            fragmentCineManually = new FragmentLightView();
                                                                                                            break;
                                                                                                        case 4089:
                                                                                                            fragmentCineManually = new FragmentDocPreview();
                                                                                                            break;
                                                                                                        case 4090:
                                                                                                            fragmentCineManually = new FragmentDocShot();
                                                                                                            break;
                                                                                                        case 4091:
                                                                                                            fragmentCineManually = new FragmentFNumberAdjust();
                                                                                                            break;
                                                                                                        case 4092:
                                                                                                            fragmentCineManually = new FragmentPanelBackground();
                                                                                                            break;
                                                                                                        default:
                                                                                                            switch (i14) {
                                                                                                                case 65520:
                                                                                                                    fragmentCineManually = new FragmentMimojiBottomList();
                                                                                                                    break;
                                                                                                                case SplitElfFile.SectionHeader.SHN_ABS /* 65521 */:
                                                                                                                    fragmentCineManually = new FragmentFu2Edit();
                                                                                                                    break;
                                                                                                                case SplitElfFile.SectionHeader.SHN_COMMON /* 65522 */:
                                                                                                                    fragmentCineManually = new FragmentFu2Emoticon();
                                                                                                                    break;
                                                                                                                case 65523:
                                                                                                                    fragmentCineManually = new FragmentMimojiFullScreen();
                                                                                                                    break;
                                                                                                                case 65524:
                                                                                                                    fragmentCineManually = new FragmentGifEdit();
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    switch (i14) {
                                                                                                                        case 65531:
                                                                                                                            fragmentCineManually = new FragmentVVGallery();
                                                                                                                            break;
                                                                                                                        case 65532:
                                                                                                                            fragmentCineManually = new FragmentVVPreview();
                                                                                                                            break;
                                                                                                                        case Utf8.REPLACEMENT_CODE_POINT /* 65533 */:
                                                                                                                            fragmentCineManually = new FragmentVVProcess();
                                                                                                                            break;
                                                                                                                        case WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE /* 65534 */:
                                                                                                                            fragmentCineManually = new FragmentSubtitle();
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            switch (i14) {
                                                                                                                                case 1048560:
                                                                                                                                    fragmentCineManually = new FragmentIDCard();
                                                                                                                                    break;
                                                                                                                                case 1048561:
                                                                                                                                    fragmentCineManually = new FragmentLiveReview();
                                                                                                                                    break;
                                                                                                                                case 1048562:
                                                                                                                                    fragmentCineManually = new FragmentModuleContent();
                                                                                                                                    break;
                                                                                                                                case 1048563:
                                                                                                                                    fragmentCineManually = new FragmentCloneProcess();
                                                                                                                                    break;
                                                                                                                                default:
                                                                                                                                    switch (i14) {
                                                                                                                                        case 1048574:
                                                                                                                                            fragmentCineManually = new FragmentWatermark();
                                                                                                                                            break;
                                                                                                                                        case 1048575:
                                                                                                                                            fragmentCineManually = new FragmentWatermarkPreview();
                                                                                                                                            break;
                                                                                                                                        default:
                                                                                                                                            switch (i14) {
                                                                                                                                                case 16777200:
                                                                                                                                                    fragmentCineManually = new FragmentAmbilight();
                                                                                                                                                    break;
                                                                                                                                                case 16777201:
                                                                                                                                                    fragmentCineManually = new FragmentFastMotion();
                                                                                                                                                    break;
                                                                                                                                                case 16777202:
                                                                                                                                                    fragmentCineManually = new FragmentFastMotionProExtra();
                                                                                                                                                    break;
                                                                                                                                                case 16777203:
                                                                                                                                                    fragmentCineManually = new FragmentFilmGallery();
                                                                                                                                                    break;
                                                                                                                                                case 16777204:
                                                                                                                                                    fragmentCineManually = new FragmentFilmPreview();
                                                                                                                                                    break;
                                                                                                                                                case 16777205:
                                                                                                                                                    fragmentCineManually = new FragmentFilmDreamProcess();
                                                                                                                                                    break;
                                                                                                                                                case 16777206:
                                                                                                                                                    fragmentCineManually = MiThemeCompat.getImpl().getOperationManual().getFastMotionFragment();
                                                                                                                                                    break;
                                                                                                                                                default:
                                                                                                                                                    switch (i14) {
                                                                                                                                                        case 16777210:
                                                                                                                                                            fragmentCineManually = new FragmentTimeFreezeUseGuide();
                                                                                                                                                            break;
                                                                                                                                                        case 16777211:
                                                                                                                                                            fragmentCineManually = new FragmentDollyZoomProcess();
                                                                                                                                                            break;
                                                                                                                                                        case 16777212:
                                                                                                                                                            fragmentCineManually = new FragmentDollyZoomUseGuide();
                                                                                                                                                            break;
                                                                                                                                                        case 16777213:
                                                                                                                                                            fragmentCineManually = new FragmentSlowShutterUseGuide();
                                                                                                                                                            break;
                                                                                                                                                        default:
                                                                                                                                                            switch (i14) {
                                                                                                                                                                case 183:
                                                                                                                                                                    fragmentCineManually = new FragmentZoomToggle();
                                                                                                                                                                    break;
                                                                                                                                                                case 184:
                                                                                                                                                                    fragmentCineManually = new FragmentZoomPanel();
                                                                                                                                                                    break;
                                                                                                                                                                case 185:
                                                                                                                                                                    fragmentCineManually = new FragmentDeviceSlider();
                                                                                                                                                                    break;
                                                                                                                                                                default:
                                                                                                                                                                    switch (i14) {
                                                                                                                                                                        case 197:
                                                                                                                                                                            fragmentCineManually = new FragmentStreet();
                                                                                                                                                                            break;
                                                                                                                                                                        case 198:
                                                                                                                                                                            fragmentCineManually = new FragmentGallery();
                                                                                                                                                                            break;
                                                                                                                                                                        case 199:
                                                                                                                                                                            fragmentCineManually = new FragmentExtraTopConfig();
                                                                                                                                                                            break;
                                                                                                                                                                        default:
                                                                                                                                                                            switch (i14) {
                                                                                                                                                                                case 241:
                                                                                                                                                                                    fragmentCineManually = new FragmentBottomAction();
                                                                                                                                                                                    break;
                                                                                                                                                                                case 242:
                                                                                                                                                                                    fragmentCineManually = new FragmentModeSelector();
                                                                                                                                                                                    break;
                                                                                                                                                                                case 243:
                                                                                                                                                                                    fragmentCineManually = new FragmentMainContent();
                                                                                                                                                                                    break;
                                                                                                                                                                                case IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE /* 244 */:
                                                                                                                                                                                    fragmentCineManually = new FragmentTopBar();
                                                                                                                                                                                    break;
                                                                                                                                                                                default:
                                                                                                                                                                                    switch (i14) {
                                                                                                                                                                                        case 246:
                                                                                                                                                                                            fragmentCineManually = new FragmentZoomView();
                                                                                                                                                                                            break;
                                                                                                                                                                                        case 247:
                                                                                                                                                                                            fragmentCineManually = new FragmentManually();
                                                                                                                                                                                            break;
                                                                                                                                                                                        case 248:
                                                                                                                                                                                            fragmentCineManually = !com.android.camera.data.data.m.q() ? new FragmentHaloOld() : new FragmentHaloNew();
                                                                                                                                                                                            break;
                                                                                                                                                                                        case 249:
                                                                                                                                                                                            fragmentCineManually = new FragmentSwitchButtons();
                                                                                                                                                                                            break;
                                                                                                                                                                                        default:
                                                                                                                                                                                            fragmentCineManually = null;
                                                                                                                                                                                            break;
                                                                                                                                                                                    }
                                                                                                                                                                                    break;
                                                                                                                                                                            }
                                                                                                                                                                            break;
                                                                                                                                                                    }
                                                                                                                                                                    break;
                                                                                                                                                            }
                                                                                                                                                            break;
                                                                                                                                                    }
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                    break;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                    }
                                                                                                                    break;
                                                                                                            }
                                                                                                            break;
                                                                                                    }
                                                                                                    break;
                                                                                            }
                                                                                        } else {
                                                                                            fragmentCineManually = new FragmentSuperMoon();
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        fragmentCineManually = new FragmentCloneUseGuide();
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    fragmentCineManually = new FragmentFullScreen();
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                fragmentCineManually = new FragmentPanorama();
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            fragmentCineManually = new FragmentSmartComposition();
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        fragmentCineManually = new FragmentManuallyExtra();
                                                                        break;
                                                                    }
                                                                } else {
                                                                    fragmentCineManually = new FragmentLiveTemplate();
                                                                    break;
                                                                }
                                                            } else {
                                                                fragmentCineManually = new FragmentStreetSlide();
                                                                break;
                                                            }
                                                        } else {
                                                            fragmentCineManually = new FragmentCinematic();
                                                            break;
                                                        }
                                                    } else {
                                                        fragmentCineManually = new FragmentMicroFilm();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        } else {
                                            fragmentCineManually = new FragmentCvLens();
                                            break;
                                        }
                                    } else {
                                        fragmentCineManually = new FragmentWideSelfie();
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            fragmentCineManually = new FragmentBottomIntentDone();
                        }
                        C2676c.a(fragmentCineManually, i14);
                        BaseFragmentV2 baseFragmentV25 = fragmentCineManually;
                        if (fragmentCineManually == null) {
                            switch (i14) {
                                case -5:
                                    name = FragmentSoftlight.class.getName();
                                    break;
                                case 176:
                                    name = FragmentPolaroidReview.class.getName();
                                    break;
                                case 192:
                                    name = TopMenuNewbieDialogFragment.class.getName();
                                    break;
                                case 193:
                                    name = FragmentAudioGain.class.getName();
                                    break;
                                case 195:
                                    name = FragmentKaleidoscope.class.getName();
                                    break;
                                case 196:
                                    name = MiThemeCompat.getImpl().getOperationManual().getPictureStyleFragmentByName();
                                    break;
                                case 200:
                                    name = FragmentDirectionAudio.class.getName();
                                    break;
                                case 202:
                                    name = FragmentProPanel.class.getName();
                                    break;
                                case 203:
                                    name = FragmentManualWorkspace.class.getName();
                                    break;
                                case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                                    name = FragmentLut.class.getName();
                                    break;
                                case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                                    name = FragmentViewfinder.class.getName();
                                    break;
                                case 212:
                                    name = FragmentCinematicDollyPanel.class.getName();
                                    break;
                                case 213:
                                    name = FragmentCinematicDollyProcess.class.getName();
                                    break;
                                case 236:
                                    name = FragmentVideoPrompter.class.getName();
                                    break;
                                case 238:
                                    name = FragmentVideoPrompterAdjust.class.getName();
                                    break;
                                case 251:
                                    name = FragmentBeauty.class.getName();
                                    break;
                                case 255:
                                    name = MiThemeCompat.getImpl().getFragmentOverlay().getTopMenuFragment();
                                    break;
                                case 3537:
                                    name = ZoomFingerNewbieDialogFragment.class.getName();
                                    break;
                                case 3814:
                                    name = FragmentTopEditor.class.getName();
                                    break;
                                case 4018:
                                    name = VideoBokehLevelFragment.class.getName();
                                    break;
                                case 4085:
                                    name = FragmentZoomRing.class.getName();
                                    break;
                                case 4087:
                                    name = FragmentStreetZoomRing.class.getName();
                                    break;
                                case 4093:
                                    name = FragmentLiveSpeed.class.getName();
                                    break;
                                case 65525:
                                    name = FragmentMoreModeTab.class.getName();
                                    break;
                                case 65526:
                                    name = FragmentMoreModePopup.class.getName();
                                    break;
                                case 65527:
                                    name = FragmentMoreModeTab.class.getName();
                                    break;
                                case 65529:
                                    name = FragmentBottomPopupTips.class.getName();
                                    break;
                                case 1048564:
                                    name = FragmentCloneGallery.class.getName();
                                    break;
                                case 16777207:
                                    name = FragmentMasterFilter.class.getName();
                                    break;
                                case 16777208:
                                    name = FragmentVVFeature.class.getName();
                                    break;
                                case 16777209:
                                    name = FragmentTimeFreezeProcess.class.getName();
                                    break;
                                case 16777214:
                                    name = FragmentManualPictureStyleLegacy.class.getName();
                                    break;
                                default:
                                    name = null;
                                    break;
                            }
                            if (name == null) {
                                Log.w("CameraFragmentFactory", "construct: fragmentClassName is null.", new Object[i11]);
                            } else {
                                Camera camera = c2676c.f22306a;
                                if (camera.getSupportFragmentManager().isDestroyed()) {
                                    Log.w("CameraFragmentFactory", "construct: fragment manager is destroyed.", new Object[i11]);
                                } else {
                                    baseFragment = (BaseFragment) camera.getSupportFragmentManager().getFragmentFactory().instantiate(camera.getClassLoader(), name);
                                    C2676c.a(baseFragment, i14);
                                    baseFragmentV25 = baseFragment;
                                }
                            }
                            baseFragment = null;
                            C2676c.a(baseFragment, i14);
                            baseFragmentV25 = baseFragment;
                        }
                        if (baseFragmentV25 == null) {
                            C0559f2 c0559f2 = new C0559f2(c2676c, 8);
                            if (i14 == -6) {
                                it = it2;
                                FragmentBottomMenu1 fragmentBottomMenu12 = new FragmentBottomMenu1(c0559f2);
                                fragmentBottomMenu12.Ac(((f0) Z.a.i().v(f0.class)).f21835a, SessionDescription.SUPPORTED_SDP_VERSION, X3.f.class);
                                cvLensBottomMenu = fragmentBottomMenu12;
                            } else if (i14 == 214) {
                                it = it2;
                                FragmentBottomMenu3 fragmentBottomMenu3 = new FragmentBottomMenu3(c0559f2);
                                fragmentBottomMenu3.d = new U1.k();
                                cvLensBottomMenu = fragmentBottomMenu3;
                            } else if (i14 == 216) {
                                it = it2;
                                FragmentBottomMenu2 fragmentBottomMenu2 = new FragmentBottomMenu2(c0559f2);
                                fragmentBottomMenu2.d = R.string.f_s;
                                cvLensBottomMenu = fragmentBottomMenu2;
                            } else if (i14 == 232) {
                                it = it2;
                                FragmentBottomMenu3 fragmentBottomMenu32 = new FragmentBottomMenu3(c0559f2);
                                fragmentBottomMenu32.d = new U1.j();
                                cvLensBottomMenu = fragmentBottomMenu32;
                            } else if (i14 == 239) {
                                it = it2;
                                FragmentBottomMenu1 fragmentBottomMenu13 = new FragmentBottomMenu1(c0559f2);
                                d0 d0Var = (d0) Z.a.i().v(d0.class);
                                fragmentBottomMenu13.Ac(d0Var.f21814m0, d0Var.A(), X3.e.class);
                                cvLensBottomMenu = fragmentBottomMenu13;
                            } else if (i14 != 65530) {
                                if (i14 == 234) {
                                    FragmentBottomMenu3 fragmentBottomMenu33 = new FragmentBottomMenu3(c0559f2);
                                    fragmentBottomMenu33.d = new U1.m();
                                    shineBottomMenu = fragmentBottomMenu33;
                                } else if (i14 != 235) {
                                    switch (i14) {
                                        case 224:
                                            shineBottomMenu = MiThemeCompat.getImpl().getOperationPopUpNewStyle().getShineBottomMenu(c0559f2);
                                            break;
                                        case 225:
                                            FragmentBottomMenu1 fragmentBottomMenu14 = new FragmentBottomMenu1(c0559f2);
                                            C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
                                            fragmentBottomMenu14.Ac(c2300b.d, c2300b.f21779a, X3.g.class);
                                            shineBottomMenu = fragmentBottomMenu14;
                                            break;
                                        case 226:
                                            FragmentBottomMenu2 fragmentBottomMenu22 = new FragmentBottomMenu2(c0559f2);
                                            fragmentBottomMenu22.d = ((J) Z.a.a().v(J.class)).getDisplayTitleString();
                                            shineBottomMenu = fragmentBottomMenu22;
                                            break;
                                        case 227:
                                            FragmentBottomMenu2 fragmentBottomMenu23 = new FragmentBottomMenu2(c0559f2);
                                            fragmentBottomMenu23.d = Z.a.i().f21934D ? R.string.fs9 : R.string.fs8;
                                            shineBottomMenu = fragmentBottomMenu23;
                                            break;
                                        case 228:
                                            FragmentBottomMenu1 fragmentBottomMenu15 = new FragmentBottomMenu1(c0559f2);
                                            C2294G c2294g = (C2294G) Z.a.i().v(C2294G.class);
                                            fragmentBottomMenu15.Ac(c2294g.f21763a, c2294g.b, X3.b.class);
                                            baseFragmentV24 = fragmentBottomMenu15;
                                            it = it2;
                                            baseFragmentV22 = baseFragmentV24;
                                            C2676c.a(baseFragmentV22, 245);
                                            fragmentBottomMenu1 = baseFragmentV22;
                                            break;
                                        case 229:
                                            FragmentBottomMenu2 fragmentBottomMenu24 = new FragmentBottomMenu2(c0559f2);
                                            ((C2296I) Z.a.i().v(C2296I.class)).getClass();
                                            fragmentBottomMenu24.d = O9.f.fastmotion_pro_adjust_name;
                                            baseFragmentV24 = fragmentBottomMenu24;
                                            it = it2;
                                            baseFragmentV22 = baseFragmentV24;
                                            C2676c.a(baseFragmentV22, 245);
                                            fragmentBottomMenu1 = baseFragmentV22;
                                            break;
                                        case 230:
                                            FragmentBottomMenu2 fragmentBottomMenu25 = new FragmentBottomMenu2(c0559f2);
                                            fragmentBottomMenu25.d = R.string.fi9;
                                            baseFragmentV24 = fragmentBottomMenu25;
                                            it = it2;
                                            baseFragmentV22 = baseFragmentV24;
                                            C2676c.a(baseFragmentV22, 245);
                                            fragmentBottomMenu1 = baseFragmentV22;
                                            break;
                                        default:
                                            switch (i14) {
                                                case 3809:
                                                    FragmentBottomMenu3 fragmentBottomMenu34 = new FragmentBottomMenu3(c0559f2);
                                                    fragmentBottomMenu34.d = new U1.h();
                                                    baseFragmentV24 = fragmentBottomMenu34;
                                                    it = it2;
                                                    baseFragmentV22 = baseFragmentV24;
                                                    C2676c.a(baseFragmentV22, 245);
                                                    fragmentBottomMenu1 = baseFragmentV22;
                                                    break;
                                                case 3810:
                                                    FragmentBottomMenu2 fragmentBottomMenu26 = new FragmentBottomMenu2(c0559f2);
                                                    fragmentBottomMenu26.d = ((C1292d) Z.a.a().v(C1292d.class)).getDisplayTitleString();
                                                    baseFragmentV24 = fragmentBottomMenu26;
                                                    it = it2;
                                                    baseFragmentV22 = baseFragmentV24;
                                                    C2676c.a(baseFragmentV22, 245);
                                                    fragmentBottomMenu1 = baseFragmentV22;
                                                    break;
                                                case 3811:
                                                    FragmentBottomMenu2 fragmentBottomMenu27 = new FragmentBottomMenu2(c0559f2);
                                                    ((C1298g) Z.a.a().v(C1298g.class)).getClass();
                                                    fragmentBottomMenu27.d = O9.f.pre_audio_gain_adjust;
                                                    baseFragmentV24 = fragmentBottomMenu27;
                                                    it = it2;
                                                    baseFragmentV22 = baseFragmentV24;
                                                    C2676c.a(baseFragmentV22, 245);
                                                    fragmentBottomMenu1 = baseFragmentV22;
                                                    break;
                                                case 3812:
                                                    List<com.android.camera.data.data.d> listG = ((p0) Z.a.i().v(p0.class)).g();
                                                    if (listG != null) {
                                                        FragmentBottomMenu2 fragmentBottomMenu28 = new FragmentBottomMenu2(c0559f2);
                                                        fragmentBottomMenu28.d = listG.get(i11).f12799k;
                                                        baseFragmentV23 = fragmentBottomMenu28;
                                                        it = it2;
                                                        baseFragmentV22 = baseFragmentV23;
                                                        C2676c.a(baseFragmentV22, 245);
                                                        fragmentBottomMenu1 = baseFragmentV22;
                                                    } else {
                                                        it = it2;
                                                        fragmentBottomMenu1 = new FragmentBottomMenu1(c0559f2);
                                                    }
                                                    break;
                                                default:
                                                    it = it2;
                                                    fragmentBottomMenu1 = null;
                                                    break;
                                            }
                                            break;
                                    }
                                    baseFragmentV2 = fragmentBottomMenu1;
                                } else {
                                    FragmentBottomMenu2 fragmentBottomMenu29 = new FragmentBottomMenu2(c0559f2);
                                    fragmentBottomMenu29.d = ((C2321x) Z.a.i().v(C2321x.class)).getDisplayTitleString();
                                    shineBottomMenu = fragmentBottomMenu29;
                                }
                                baseFragmentV23 = shineBottomMenu;
                                it = it2;
                                baseFragmentV22 = baseFragmentV23;
                                C2676c.a(baseFragmentV22, 245);
                                fragmentBottomMenu1 = baseFragmentV22;
                                baseFragmentV2 = fragmentBottomMenu1;
                            } else {
                                it = it2;
                                cvLensBottomMenu = MiThemeCompat.getImpl().getOperationPopUpNewStyle().getCvLensBottomMenu(c0559f2, (com.android.camera.data.data.c) L.impl().map(new C2675b(0)).orElse(null));
                            }
                            baseFragmentV22 = cvLensBottomMenu;
                            C2676c.a(baseFragmentV22, 245);
                            fragmentBottomMenu1 = baseFragmentV22;
                            baseFragmentV2 = fragmentBottomMenu1;
                        } else {
                            it = it2;
                            baseFragmentV2 = baseFragmentV25;
                        }
                        if (baseFragmentV2 == null) {
                            throw new IllegalArgumentException(C0644w3.i("Invalid fragment id : ", i14));
                        }
                        baseFragmentV2.setContainerType(i13);
                        baseFragmentV2.setSupportAsyncInflater(c2676c.b());
                        baseFragmentV2.setLastFragmentInfo(iIntValue);
                        baseFragmentV2.setUIType(pVar);
                        i10 = 1;
                        baseFragmentV2.setRegisterAuto(true);
                        baseFragmentV2.asyncInflater(fragmentActivity, viewGroup, new RunnableC2761a(1, this, baseFragmentV2, next, dVar));
                    } else {
                        i10 = i12;
                        it = it2;
                    }
                    i12 = i10;
                    it2 = it;
                    i11 = 0;
                }
            } else {
                dVar.run();
            }
            return z4;
        }
    }

    public C3080c(Camera camera, InterfaceC1063c0 interfaceC1063c0, InterfaceC1059a0 interfaceC1059a0) {
        this.f27057g = new WeakReference<>(camera);
        this.f27055c = new C3083f(camera, interfaceC1059a0, new HashMap());
        ((C2676c) interfaceC1063c0).getClass();
        SparseArray<List<Integer>> sparseArray = new SparseArray<>();
        Integer numValueOf = Integer.valueOf(PsExtractor.VIDEO_STREAM_MASK);
        sparseArray.put(10, Collections.singletonList(numValueOf));
        sparseArray.put(1, Arrays.asList(Integer.valueOf(IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE), 241));
        sparseArray.put(2, Collections.singletonList(242));
        sparseArray.put(5, Collections.singletonList(243));
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        c3593b.a1();
        sparseArray.put(4, Collections.singletonList(183));
        sparseArray.put(6, Collections.singletonList(numValueOf));
        sparseArray.put(7, Collections.singletonList(numValueOf));
        sparseArray.put(8, Collections.singletonList(numValueOf));
        sparseArray.put(20, Collections.singletonList(numValueOf));
        sparseArray.put(21, Collections.singletonList(numValueOf));
        sparseArray.put(22, Collections.singletonList(numValueOf));
        sparseArray.put(13, Collections.singletonList(numValueOf));
        this.b = sparseArray;
        this.e = interfaceC1063c0;
        this.f27056f = interfaceC1059a0;
    }

    public static ArrayList a(HashMap map) {
        ArrayList arrayList = new ArrayList();
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll((List) it.next());
        }
        return arrayList;
    }

    public final List<Integer> b(int i10) {
        SparseArray<List<T.c>> sparseArray = this.f27055c.f27070c;
        List<T.c> arrayList = sparseArray.get(i10);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            sparseArray.put(i10, arrayList);
        }
        return (List) arrayList.stream().map(new C0(26)).filter(new L0.L(5)).collect(Collectors.toList());
    }

    public final void c(List<p3.g> list, Runnable runnable) {
        if (list == null || list.isEmpty()) {
            throw new RuntimeException("need operation info");
        }
        WeakReference<FragmentActivity> weakReference = this.f27057g;
        weakReference.get();
        boolean z4 = true;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                z4 = false;
                break;
            } else if (list.get(size).c()) {
                break;
            } else {
                size--;
            }
        }
        c2.c cVar = new c2.c(6, this, runnable);
        if (z4 && ((C2676c) this.e).b()) {
            a aVar = new a(list);
            if (aVar.a(weakReference.get(), cVar)) {
                this.f27060j = aVar;
                return;
            }
            return;
        }
        a aVar2 = this.f27060j;
        if (aVar2 == null) {
            new a(list).a(weakReference.get(), cVar);
            return;
        }
        List<p3.g> list2 = aVar2.b;
        list2.addAll(list);
        Log.d(aVar2.f27061a, "appendTask " + list + ", mOperations " + list2, new Object[0]);
    }
}
