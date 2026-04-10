package P5;

import android.media.ImageWriter;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class F0 implements ImageWriter.OnImageReleasedListener {
    @Override // android.media.ImageWriter.OnImageReleasedListener
    public final void onImageReleased(ImageWriter imageWriter) {
        Log.d("MiCameraSurfaceManager", "The enqueued imaged has be consumed", new Object[0]);
    }
}
