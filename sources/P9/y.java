package P9;

import P9.r;
import android.media.Image;
import com.android.camera.log.Log;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.engine.FrameData;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements FrameData.FrameStatusCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f7920a;

    public y(A a10) {
        this.f7920a = a10;
    }

    @Override // com.xiaomi.engine.FrameData.FrameStatusCallback
    public final void onFrameImageClosed(Image image) {
        Log.d("SingleCameraProcessor", "onFrameImageClosed: " + image, new Object[0]);
        r.e eVar = this.f7920a.f7713j;
        if (eVar != null) {
            eVar.d(image);
        }
        ImagePool.getInstance().releaseImage(image);
    }
}
