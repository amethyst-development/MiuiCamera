package m3;

import A.b4;
import com.android.camera.litegallery.FragmentGallery2;
import com.android.camera.litegallery.GalleryAdapter;
import com.android.camera.litegallery.GalleryContainerManager;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: m3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2951c extends kotlin.jvm.internal.k implements InterfaceC2906a<We.s> {
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final We.s invoke() {
        com.android.camera.litegallery.a aVarE;
        FragmentGallery2 fragmentGallery2 = (FragmentGallery2) this.receiver;
        if (g.c(fragmentGallery2.f15468a, fragmentGallery2.Zc())) {
            GalleryContainerManager galleryContainerManagerD = GalleryContainerManager.d();
            if (fragmentGallery2.Zc() != -1) {
                GalleryAdapter galleryAdapter = fragmentGallery2.f15471g;
                kotlin.jvm.internal.l.c(galleryAdapter);
                aVarE = galleryAdapter.e(fragmentGallery2.Zc());
            } else {
                aVarE = null;
            }
            galleryContainerManagerD.n(aVarE, fragmentGallery2.getActivity());
        } else {
            b4.c(fragmentGallery2.getActivity(), x.gallery_item_processing_toast, false);
        }
        return We.s.f9920a;
    }
}
