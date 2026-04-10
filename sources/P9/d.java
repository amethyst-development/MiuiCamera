package P9;

import V0.c;
import android.media.Image;
import android.media.ImageReader;
import com.android.camera.log.LogK;
import com.xiaomi.camera.imagecodec.ImagePool;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f7700a;

    public d(g gVar) {
        this.f7700a = gVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        long timestamp = imageAcquireNextImage.getTimestamp();
        LogK.i("DualCameraProcessor", "onImageAvailable: effectImage received: " + timestamp);
        L3.l.g().c("algo_process_" + timestamp);
        L3.l.g().m("algo_reprocess_" + timestamp);
        ImagePool imagePool = ImagePool.getInstance();
        g gVar = this.f7700a;
        gVar.getClass();
        Image imageK = r9.e.k(imagePool, imageAcquireNextImage, 2, true);
        imageAcquireNextImage.close();
        gVar.d(new v9.c(imageK, 0, r9.e.j(), c.a.f8872a.a()));
        gVar.B(timestamp);
    }
}
