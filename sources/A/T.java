package A;

import android.graphics.Bitmap;
import com.android.camera.Camera;
import com.android.camera.log.Log;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class T implements Consumer<Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f152a;
    public final /* synthetic */ Camera b;

    public T(Camera camera, long j10) {
        this.b = camera;
        this.f152a = j10;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.functions.Consumer
    public final void accept(Bitmap bitmap) throws Exception {
        Bitmap bitmap2 = bitmap;
        if (bitmap2 == null || bitmap2.isRecycled() || this.b.f11988k0.f27132p.L) {
            this.b.f11996o0.setVisibility(8);
        } else {
            this.b.oj(bitmap2);
        }
        Log.d("ActivityBase", M.e(System.currentTimeMillis() - this.f152a, "ms", new StringBuilder("showBlurCover: show... cost time = ")), new Object[0]);
    }
}
