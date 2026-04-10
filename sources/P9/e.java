package P9;

import V0.c;
import android.media.Image;
import android.media.ImageReader;
import com.android.camera.log.Log;
import com.xiaomi.camera.imagecodec.ImagePool;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f7701a;

    public e(g gVar) {
        this.f7701a = gVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        Log.d("DualCameraProcessor", V1.A.c(imageAcquireNextImage.getTimestamp(), "onImageAvailable: rawImage received: "), new Object[0]);
        ImagePool imagePool = ImagePool.getInstance();
        g gVar = this.f7701a;
        gVar.getClass();
        Image imageK = r9.e.k(imagePool, imageAcquireNextImage, 2, true);
        imageAcquireNextImage.close();
        gVar.d(new v9.c(imageK, 1, r9.e.j(), c.a.f8872a.a()));
    }
}
