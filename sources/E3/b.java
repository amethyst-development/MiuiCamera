package E3;

import A.RunnableC0532a0;
import La.c;
import O1.C0968b;
import P9.o;
import V3.F;
import V3.H0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1098u0;
import V3.N0;
import V3.S0;
import V3.b1;
import V3.c1;
import V3.x1;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import b0.L;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.features.mode.street.ui.FragmentStreetWorkspace;
import com.android.camera.fragment.FragmentGallery;
import com.android.camera.litegallery.GalleryOnItemTouchListener;
import com.android.camera.log.Log;
import com.android.camera.module.DollyZoomModule;
import com.android.camera.module.FriendModule;
import com.android.camera.module.pano.PanoramaModule;
import com.android.camera.module.video.SlowMotionModule;
import com.android.camera.ui.DragLayout;
import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra;
import com.android.camera2.compat.theme.custom.mm.top.C1596a0;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.U0;
import com.android.camera2.compat.theme.custom.mm.top.Y0;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.vlogpro.mode.VlogProModule;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import java.util.ArrayList;
import java.util.function.Consumer;
import s3.InterfaceC3314j;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2131a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f2131a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.street.ui.FragmentStreetWorkspace.Li(com.android.camera.features.mode.street.ui.FragmentStreetWorkspace, V3.x1):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.DollyZoomModule.r9(com.android.camera.module.DollyZoomModule, V3.F):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f2131a) {
            case 0:
                ((InterfaceC1065d0) obj).B3(((c) this.b).d.needReset());
                return;
            case 1:
                FragmentPolaroidReview fragmentPolaroidReview = (FragmentPolaroidReview) this.b;
                fragmentPolaroidReview.f13199q.post(new Be.f(2, fragmentPolaroidReview, (Bitmap) obj));
                return;
            case 2:
                La.c cVar = (La.c) this.b;
                c.d dVar = (c.d) obj;
                if (cVar.n() == dVar.b) {
                    synchronized (dVar) {
                        try {
                            if (dVar.f4890c == null) {
                                dVar.f4890c = cVar.f4868l;
                                Log.d(cVar.f4860a, "notifyVideoFomatChanged " + dVar, new Object[0]);
                                dVar.notifyAll();
                            }
                        } finally {
                        }
                        break;
                    }
                    return;
                }
                return;
            case 3:
                ((C0968b) this.b).invoke(obj);
                return;
            case 4:
                ((C0968b) this.b).invoke(obj);
                return;
            case 5:
                ((x1) obj).ng(com.android.camera.data.data.j.j(((FragmentStreetWorkspace) this.b).mCurrentMode), 11);
                return;
            case 6:
                FragmentLiveBaseMusic fragmentLiveBaseMusic = (FragmentLiveBaseMusic) this.b;
                fragmentLiveBaseMusic.getClass();
                if (((Rc.h) obj).isShowing()) {
                    fragmentLiveBaseMusic.ke();
                    return;
                } else {
                    fragmentLiveBaseMusic.We(fragmentLiveBaseMusic.f19194h);
                    return;
                }
            case 7:
                ((C0968b) this.b).invoke(obj);
                return;
            case 8:
                ((o) this.b).f7770i = ((InterfaceC3314j) obj).r().A();
                return;
            case 9:
                ((K2.g) this.b).invoke(obj);
                return;
            case 10:
                ((N0) obj).resetData((com.android.camera.data.data.c) this.b);
                return;
            case 11:
                ((C0968b) this.b).invoke(obj);
                return;
            case 12:
                GalleryOnItemTouchListener galleryOnItemTouchListener = (GalleryOnItemTouchListener) obj;
                RecyclerView recyclerView = ((FragmentGallery) this.b).f13352a;
                if (galleryOnItemTouchListener.b) {
                    galleryOnItemTouchListener.b = false;
                    galleryOnItemTouchListener.b(recyclerView, false);
                    galleryOnItemTouchListener.f15509c = -1;
                    return;
                }
                return;
            case 13:
                ((DollyZoomModule) this.b).lambda$onInactive$7((F) obj);
                return;
            case 14:
                ((FriendModule) this.b).lambda$onShutterButtonFocus$5((S3.d) obj);
                return;
            case 15:
                ((H0) obj).D1(PanoramaModule.this.mDirection);
                return;
            case 16:
                ((SlowMotionModule) this.b).lambda$useBackUpdateMotionRect$1((S0) obj);
                return;
            case 17:
                ((FragmentFriendDisplay) this.b).lambda$initRemoteUI$4((b1) obj);
                return;
            case 18:
                ((FragmentCineManuallyExtra) this.b).lambda$initPortraitCineExtraListLayout$4((FrameLayout.LayoutParams) obj);
                return;
            case 19:
                TopBarUtils.lambda$getMotionCaptureBuilder$39((L) this.b, (c1) obj);
                return;
            case 20:
                ((C0968b) this.b).invoke(obj);
                return;
            case 21:
                ((U0) this.b).invoke(obj);
                return;
            case 22:
                ((U0) this.b).invoke(obj);
                return;
            case 23:
                ((Y0) this.b).invoke(obj);
                return;
            case 24:
                ((C1596a0) this.b).invoke(obj);
                return;
            case 25:
                ((C0968b) this.b).invoke(obj);
                return;
            case 26:
                DualVideoModuleBase.lambda$getZoomGroupForTrack$36((StringBuilder) this.b, (String) obj);
                return;
            case 27:
                ((VlogProModule) this.b).lambda$onReviewCancelClicked$4((FragmentActivity) obj);
                return;
            case 28:
                DragLayout.c cVar2 = (DragLayout.c) obj;
                if (cVar2 != null) {
                    cVar2.T6((RunnableC0532a0) this.b);
                    return;
                }
                return;
            default:
                ((InterfaceC1098u0) obj).d9((ArrayList) this.b);
                return;
        }
    }
}
