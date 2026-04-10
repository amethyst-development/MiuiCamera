package A;

import A.X;
import A3.C0714o0;
import P5.AbstractC0984a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1091q0;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import b0.C1314o;
import b3.C1344d;
import b3.C1345e;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.fragment.FragmentMainContent;
import com.android.camera.fragment.beauty.BaseBeautyMakeupFragment;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.clone.FragmentCloneGallery;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.dialog.TrueColourNewbieDialogFragment;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryPreference;
import com.android.camera.log.LogC;
import com.android.camera.module.BaseModule;
import com.android.camera.module.video.SlowMotionModule;
import com.android.camera.ui.AutoFocusGridView;
import com.android.camera.ui.FaceView;
import com.android.camera2.compat.theme.custom.mm.cinemaster.CinemasterClient;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import com.android.camera2.compat.theme.custom.mm.top.VideoQualityTextView;
import com.xiaomi.fenshen.FenShenCam;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.IntSupplier;
import s0.C3290b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43a;
    public final /* synthetic */ Object b;

    public /* synthetic */ H0(Object obj, int i10) {
        this.f43a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        String str;
        String str2 = null;
        switch (this.f43a) {
            case 0:
                Camera camera = (Camera) this.b;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.Si().f18266i.notifyFirstFrameArrived(1);
                break;
            case 1:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                j10.getUserEventMgr().updatePreferenceTrampoline((int[]) this.b);
                AbstractC0984a abstractC0984aR = j10.getCameraManager().r();
                if (abstractC0984aR != null) {
                    abstractC0984aR.q0();
                }
                break;
            case 2:
                ((y2.g) obj).ji(Arrays.toString(((C3.m0) this.b).f1539j.toArray()));
                break;
            case 3:
                FragmentPolaroidReview.wc((FragmentPolaroidReview) this.b, (FragmentActivity) obj);
                break;
            case 4:
                final com.xiaomi.cam.watermark.b bVar = (com.xiaomi.cam.watermark.b) obj;
                final WmGalleryPreference wmGalleryPreference = (WmGalleryPreference) this.b;
                C1345e.a(bVar, C1345e.e(wmGalleryPreference.getContext()));
                C1344d.a aVar = wmGalleryPreference.f15119p;
                if (aVar != null) {
                    bVar.N(aVar.f11348a, "1/1000", aVar.b, 200);
                }
                String str3 = wmGalleryPreference.f15120q;
                if (str3 != null && (str = wmGalleryPreference.f15121r) != null) {
                    bVar.Y(str3, str);
                }
                bVar.a0(System.currentTimeMillis());
                if (bVar.y()) {
                    bVar.f18248f.o().forEach(new BiConsumer() { // from class: I2.h
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object obj2, Object obj3) {
                            String str4 = (String) obj2;
                            String str5 = (String) obj3;
                            WmGalleryPreference wmGalleryPreference2 = wmGalleryPreference;
                            wmGalleryPreference2.getClass();
                            String strSubstring = str4.substring(str4.lastIndexOf(95) + 1);
                            com.xiaomi.cam.watermark.b bVar2 = bVar;
                            bVar2.W(strSubstring, str5);
                            C1344d.a aVar2 = wmGalleryPreference2.f15119p;
                            if (aVar2 != null && str5.equals("exif")) {
                                bVar2.T(aVar2.f11348a, 200, strSubstring, "1/1000", aVar2.b);
                                return;
                            }
                            if (str5.equals("time")) {
                                bVar2.X(System.currentTimeMillis(), strSubstring);
                            } else if (str5.equals("custom_text")) {
                                bVar2.S(wmGalleryPreference2.f15108c, strSubstring, bVar2.f18248f.n(strSubstring));
                            }
                        }
                    });
                }
                wmGalleryPreference.l(bVar, false);
                break;
            case 5:
                M0.i iVar = (M0.i) obj;
                L0.X x2 = (L0.X) this.b;
                x2.getClass();
                iVar.b = (L0.A) x2.b.b(true).stream().filter(new L0.M(iVar.f5079a, 0)).findAny().map(new C0714o0(6)).orElse(L0.A.UNDEFINED);
                iVar.a((M0.h) x2.b.b(true).stream().filter(new Ka.j(iVar.f5079a, 2)).findAny().map(new C0607p0(12)).orElse(M0.h.f5077a));
                break;
            case 6:
                ((O1.s) this.b).invoke(obj);
                break;
            case 7:
                int i10 = FragmentBottomAction.f13776r0;
                ((InterfaceC1091q0) obj).onShot((X.h) this.b);
                break;
            case 8:
                V3.B b = (V3.B) obj;
                FragmentCloneGallery fragmentCloneGallery = (FragmentCloneGallery) this.b;
                FenShenCam.Mode mode = fragmentCloneGallery.f13857c;
                if (mode != null) {
                    if (mode == FenShenCam.Mode.PHOTO) {
                        str2 = "value_clone_click_start_photo";
                    } else if (mode == FenShenCam.Mode.VIDEO) {
                        str2 = "value_clone_click_start_video";
                    } else if (mode == FenShenCam.Mode.MCOPY) {
                        str2 = "value_clone_click_start_freeze_frame";
                    }
                    Ib.i iVar2 = new Ib.i();
                    iVar2.f3746a = "key_clone";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar2.b = gVar;
                    iVar2.c(str2, "attr_operate_state");
                    iVar2.d();
                    b.Gb(fragmentCloneGallery.f13857c.name(), true);
                    fragmentCloneGallery.exclusiveRequest(true);
                }
                break;
            case 9:
                ((InterfaceC1065d0) obj).H2(2, ((FragmentCloneProcess) this.b).getB(), 20);
                break;
            case 10:
                View view = (View) obj;
                TrueColourNewbieDialogFragment trueColourNewbieDialogFragment = (TrueColourNewbieDialogFragment) this.b;
                trueColourNewbieDialogFragment.getClass();
                view.setOnClickListener(trueColourNewbieDialogFragment);
                M.i.h(view);
                break;
            case 11:
                ((C1314o) this.b).invoke(obj);
                break;
            case 12:
                FragmentMainContent fragmentMainContent = (FragmentMainContent) this.b;
                fragmentMainContent.getClass();
                int cameraDisplayOrientation = ((BaseModule) obj).getCameraDisplayOrientation();
                FaceView faceView = fragmentMainContent.f13368f;
                if (faceView != null && fragmentMainContent.f13372j != null) {
                    faceView.setCameraDisplayOrientation(cameraDisplayOrientation);
                    fragmentMainContent.f13372j.setCameraDisplayOrientation(cameraDisplayOrientation);
                }
                AutoFocusGridView autoFocusGridView = fragmentMainContent.f13373k;
                if (autoFocusGridView != null) {
                    autoFocusGridView.setCameraDisplayOrientation(cameraDisplayOrientation);
                }
                break;
            case 13:
                final BaseBeautyMakeupFragment baseBeautyMakeupFragment = (BaseBeautyMakeupFragment) this.b;
                baseBeautyMakeupFragment.getClass();
                ((V3.G0) obj).bb(true, new IntSupplier() { // from class: com.android.camera.fragment.beauty.c
                    @Override // java.util.function.IntSupplier
                    public final int getAsInt() {
                        BaseBeautyMakeupFragment baseBeautyMakeupFragment2 = baseBeautyMakeupFragment;
                        baseBeautyMakeupFragment2.getClass();
                        if (C3290b.U()) {
                            return X.f(R.dimen.d4u);
                        }
                        Resources resources = baseBeautyMakeupFragment2.getResources();
                        return (int) (resources.getDimension(R.dimen.bbo) + resources.getDimension(R.dimen.dhr) + C3290b.i());
                    }
                });
                break;
            case 14:
                ((FragmentActivity) obj).startActivity((Intent) this.b);
                break;
            case 15:
                ((SlowMotionModule) this.b).lambda$slowMotionSuperClickEvent$7((V3.S0) obj);
                break;
            case 16:
                ((com.android.camera2.compat.theme.common.a) this.b).invoke(obj);
                break;
            case 17:
                ((FragmentCinemasterProcess) this.b).lambda$onRemoteCameraStateChanged$17((CinemasterClient) obj);
                break;
            case 18:
                ((X0.c) this.b).invoke(obj);
                break;
            case 19:
                ((com.android.camera2.compat.theme.custom.mm.top.H0) this.b).invoke(obj);
                break;
            case 20:
                ((O1.s) this.b).invoke(obj);
                break;
            case 21:
                ((com.android.camera2.compat.theme.custom.mm.top.B0) this.b).invoke(obj);
                break;
            case 22:
                VideoQualityTextView.lambda$setTexts$0((String[]) this.b, (TextView) obj);
                break;
            case 23:
                ((DualVideoModuleBase) this.b).lambda$initDualVideoController$27((V3.B0) obj);
                break;
            case 24:
                ((LiveModuleSubVV) this.b).lambda$onReviewDoneClicked$7((FragmentActivity) obj);
                break;
            case 25:
                ((MiLiveMasterModule) this.b).lambda$resetToIdle$16((V3.B) obj);
                break;
            case 26:
                ((MimojiVideoModule) this.b).lambda$startVideoRecording$13((S3.e) obj);
                break;
            case 27:
                ((O1.s) this.b).invoke(obj);
                break;
            default:
                W3 w32 = (W3) obj;
                l4.h hVar = (l4.h) this.b;
                if (w32 == null) {
                    hVar.getClass();
                } else {
                    LogC.v("ImageSaveRequest", "previewThumbnailHash: " + hVar.f23487y + ", current thumbnail hash: " + w32.hashCode(), new Object[0]);
                    if (hVar.f23487y <= 0 || w32.hashCode() == hVar.f23487y) {
                        w32.q(null);
                    }
                }
                break;
        }
    }
}
