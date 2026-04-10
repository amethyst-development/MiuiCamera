package P9;

import P9.r;
import android.media.Image;
import android.media.ImageReader;
import com.android.camera.log.LogK;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f7702a;

    public f(g gVar) {
        this.f7702a = gVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        LogK.i("DualCameraProcessor", "onImageAvailable: depthImage received: " + imageAcquireNextImage.getTimestamp());
        g gVar = this.f7702a;
        r.e eVar = gVar.f7713j;
        if (eVar != null) {
            eVar.c(imageAcquireNextImage, 2, false);
        }
        imageAcquireNextImage.close();
        gVar.d.getAndDecrement();
        gVar.y();
    }
}
