package P9;

import P9.r;
import android.media.Image;
import android.media.ImageReader;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f7919a;

    public x(A a10) {
        this.f7919a = a10;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        Log.d("SingleCameraProcessor", "onImageAvailable: depthImage received: " + imageAcquireNextImage.getTimestamp(), new Object[0]);
        A a10 = this.f7919a;
        r.e eVar = a10.f7713j;
        if (eVar != null) {
            eVar.c(imageAcquireNextImage, 2, false);
        }
        imageAcquireNextImage.close();
        a10.d.getAndDecrement();
        a10.y();
    }
}
