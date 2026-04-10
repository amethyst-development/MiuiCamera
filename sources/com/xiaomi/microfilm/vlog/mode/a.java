package com.xiaomi.microfilm.vlog.mode;

import O1.f;
import V3.InterfaceC1096t0;
import V3.L;
import V3.O0;
import androidx.fragment.app.FragmentActivity;
import b0.D;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror;
import com.android.camera.fragment.manually.FragmentManuallyExtra;
import com.android.camera.litegallery.GalleryContainerManager;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18856a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f18856a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.b;
        switch (this.f18856a) {
            case 0:
                ((LiveModuleSubVV) obj2).lambda$startVideoRecording$6((FragmentActivity) obj);
                break;
            case 1:
                ((MiLiveMasterModule) obj2).lambda$prepareWorkSpaceRecording$0((O0) obj);
                break;
            case 2:
                ((MimojiVideoModule) obj2).lambda$onReviewCancelClicked$19((FragmentActivity) obj);
                break;
            case 3:
                d2.b bVar = (d2.b) obj2;
                ((L) obj).Df(bVar.f20621g, bVar.f20622h);
                break;
            case 4:
                ((f) obj2).invoke(obj);
                break;
            case 5:
                FragmentCosmeticMirror.Ac((FragmentCosmeticMirror) obj2, (D) obj);
                break;
            case 6:
                FragmentManuallyExtra fragmentManuallyExtra = (FragmentManuallyExtra) obj2;
                fragmentManuallyExtra.getClass();
                fragmentManuallyExtra.b = ((InterfaceC1096t0) obj).getSelectComponentData();
                break;
            default:
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) obj;
                String str = GalleryContainerManager.f15485s;
                GalleryContainerManager galleryContainerManager = (GalleryContainerManager) obj2;
                galleryContainerManager.getClass();
                aVar.f(true);
                galleryContainerManager.j(aVar, false);
                galleryContainerManager.h(aVar);
                break;
        }
    }
}
