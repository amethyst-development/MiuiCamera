package x5;

import com.android.camera.videoplayer.ui.VideoPlayerView;
import java.lang.ref.WeakReference;
import y5.C3657a;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends d {
    @Override // x5.d
    public final void e(WeakReference weakReference) {
        VideoPlayerView videoPlayerView = (VideoPlayerView) weakReference.get();
        if (videoPlayerView == null) {
            return;
        }
        VideoPlayerView.i();
        synchronized (videoPlayerView.f17201t) {
            try {
                C3657a c3657a = videoPlayerView.f17195n;
                if (c3657a != null) {
                    c3657a.d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // x5.d
    public final u5.c f() {
        return u5.c.f28748j;
    }

    @Override // x5.d
    public final u5.c g() {
        return u5.c.f28747i;
    }
}
