package l4;

import A.W3;
import V3.c1;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.android.camera.fragment.presentation.MainScreenSelfieFragment;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.LogC;
import com.android.camera.ui.d0;
import java.util.function.Consumer;
import o3.k.a;
import v3.C3479w;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23618a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w(Object obj, int i10) {
        this.f23618a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.b;
        switch (this.f23618a) {
            case 0:
                W3 w32 = (W3) obj;
                x xVar = (x) obj2;
                if (w32 == null) {
                    xVar.getClass();
                } else {
                    LogC.v("SimpleFileSaveRequest", "previewThumbnailHash: " + xVar.f23487y + ", current thumbnail hash: " + w32.hashCode(), new Object[0]);
                    if (xVar.f23487y <= 0 || w32.hashCode() == xVar.f23487y) {
                        w32.q(null);
                    }
                }
                break;
            case 1:
                String str = GalleryContainerManager.f15485s;
                GalleryContainerManager galleryContainerManager = (GalleryContainerManager) obj2;
                galleryContainerManager.getClass();
                galleryContainerManager.m(new Dd.c(10, galleryContainerManager, (LongSparseArray) obj));
                break;
            case 2:
                View view = (View) obj;
                o3.k kVar = (o3.k) obj2;
                kVar.getClass();
                view.animate().cancel();
                view.setTranslationX(0.0f);
                view.setTranslationY(kVar.f27075a);
                view.setAlpha(kVar.f27076c);
                view.setScaleX(1.0f);
                view.setScaleY(1.0f);
                view.setRotationX(0.0f);
                view.setRotationY(0.0f);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                viewPropertyAnimatorAnimate.translationX(0.0f);
                viewPropertyAnimatorAnimate.translationY(kVar.b);
                viewPropertyAnimatorAnimate.alpha(kVar.d);
                viewPropertyAnimatorAnimate.scaleX(1.0f);
                viewPropertyAnimatorAnimate.scaleY(1.0f);
                viewPropertyAnimatorAnimate.rotationX(0.0f);
                viewPropertyAnimatorAnimate.rotationY(0.0f);
                viewPropertyAnimatorAnimate.setDuration(kVar.e);
                viewPropertyAnimatorAnimate.setInterpolator(kVar.f27078g);
                viewPropertyAnimatorAnimate.setUpdateListener(null);
                viewPropertyAnimatorAnimate.setListener(kVar.new a(view));
                viewPropertyAnimatorAnimate.start();
                break;
            case 3:
                ((d0) obj).mi((Bitmap) obj2);
                break;
            case 4:
                ((MainScreenSelfieFragment) obj2).f14533c.setImageDrawable((Drawable) obj);
                break;
            default:
                C3479w c3479w = (C3479w) obj2;
                c3479w.getClass();
                ((c1) obj).alertSuperNightSeTip(8);
                c3479w.f29078j = false;
                break;
        }
    }
}
