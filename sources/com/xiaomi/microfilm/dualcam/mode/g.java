package com.xiaomi.microfilm.dualcam.mode;

import C3.C0774b;
import L0.X;
import V3.InterfaceC1088p;
import V3.J;
import V3.L;
import V3.c1;
import android.view.DisplayCutout;
import androidx.fragment.app.FragmentActivity;
import b0.D;
import com.android.camera.R;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentBottomReviewDone;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.fragment.modeselector.FragmentZoomView;
import com.android.camera.litegallery.GalleryContainerManager;
import com.google.android.exoplayer2.C;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import java.util.LinkedList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18751a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f18751a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.b;
        switch (this.f18751a) {
            case 0:
                ((DualVideoModuleBase) obj2).lambda$checkDisplayOrientation$16((X) obj);
                break;
            case 1:
                ((MiLiveModule) obj2).lambda$resetZoomPreview$11((J) obj);
                break;
            case 2:
                ((LiveModuleSubVV) obj2).lambda$onReviewCancelClicked$8((FragmentActivity) obj);
                break;
            case 3:
                ((MiLiveMasterModule) obj2).lambda$resumeVideoRecording$5((X3.e) obj);
                break;
            case 4:
                d2.g gVar = (d2.g) obj2;
                ((L) obj).Df(gVar.e, gVar.f20634f);
                break;
            case 5:
                ((C0774b) obj2).invoke(obj);
                break;
            case 6:
                FragmentBottomReviewDone.Ac((FragmentBottomReviewDone) obj2, (InterfaceC1088p) obj);
                break;
            case 7:
                FragmentCosmeticMirror.ud((FragmentCosmeticMirror) obj2, (D) obj);
                break;
            case 8:
                k3.r rVar = (k3.r) obj2;
                rVar.getClass();
                rVar.f23246q = ((DisplayCutout) obj).getBoundingRectRight();
                break;
            case 9:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((c1) obj).alertRecommendModeSwitchTipHint(0, ((FragmentModeSelector) obj2).getString(R.string.grt), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                break;
            case 10:
                FragmentZoomView fragmentZoomView = (FragmentZoomView) obj2;
                fragmentZoomView.getClass();
                fragmentZoomView.ab(((a4.c) obj).F());
                break;
            default:
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) obj;
                String str = GalleryContainerManager.f15485s;
                GalleryContainerManager galleryContainerManager = (GalleryContainerManager) obj2;
                galleryContainerManager.getClass();
                aVar.f(false);
                galleryContainerManager.k(aVar);
                break;
        }
    }
}
