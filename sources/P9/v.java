package P9;

import P9.r;
import V0.c;
import android.media.Image;
import android.media.ImageReader;
import com.android.camera.log.LogK;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.engine.BufferFormat;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
public final class v implements ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BufferFormat f7917a;
    public final /* synthetic */ A b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public v(A a10, BufferFormat bufferFormat) {
        this.b = a10;
        this.f7917a = bufferFormat;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage = imageReader.acquireNextImage();
        long timestamp = imageAcquireNextImage.getTimestamp();
        L3.l.g().c("algo_process_" + timestamp);
        L3.l.g().m("algo_reprocess_" + timestamp);
        LogK.i("SingleCameraProcessor", "onImageAvailable: effectImage received: " + timestamp);
        ImagePool imagePool = ImagePool.getInstance();
        A a10 = this.b;
        a10.getClass();
        Image imageK = r9.e.k(imagePool, imageAcquireNextImage, 2, true);
        imageAcquireNextImage.close();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.U() && this.f7917a.getBufferFormat() == 32) {
            r.e eVar = a10.f7713j;
            if (eVar != null) {
                eVar.c(imageK, 0, true);
            }
        } else {
            a10.d(new v9.c(imageK, 0, r9.e.j(), c.a.f8872a.a()));
        }
        a10.B(timestamp);
    }
}
