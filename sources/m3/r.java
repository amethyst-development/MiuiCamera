package m3;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.request.RequestOptions;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f24046a;
    public static final RequestOptions b;

    static {
        String str = com.android.camera.litegallery.b.f15543a;
        f24046a = "LGal_".concat("GlideManager");
        b = new RequestOptions().dontTransform().format(DecodeFormat.PREFER_ARGB_8888).encodeQuality(90).downsample(DownsampleStrategy.FIT_CENTER).skipMemoryCache(true).diskCacheStrategy(DiskCacheStrategy.NONE).priority(Priority.LOW);
    }
}
