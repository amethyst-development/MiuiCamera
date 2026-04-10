package x5;

import A3.C0671c2;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Looper;
import android.util.Pair;
import com.android.camera.videoplayer.ui.VideoPlayerView;
import java.lang.ref.WeakReference;
import y5.C3657a;
import y5.C3658b;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends d {
    @Override // x5.d
    public final void e(WeakReference weakReference) {
        VideoPlayerView videoPlayerView = (VideoPlayerView) weakReference.get();
        if (videoPlayerView == null) {
            return;
        }
        boolean z4 = VideoPlayerView.f17193x;
        if (z4) {
            C0671c2.G(videoPlayerView.f17194m, ">> createNewPlayerInstance");
        }
        if (z4) {
            C0671c2.G(videoPlayerView.f17194m, "createNewPlayerInstance main Looper " + Looper.getMainLooper());
        }
        if (z4) {
            C0671c2.G(videoPlayerView.f17194m, "createNewPlayerInstance my Looper " + Looper.myLooper());
        }
        VideoPlayerView.i();
        synchronized (videoPlayerView.f17201t) {
            try {
                C3657a c3657a = new C3657a(new MediaPlayer());
                videoPlayerView.f17195n = c3657a;
                if (com.android.camera.videoplayer.ui.a.f17208m) {
                    C0671c2.G(c3657a.f17209a, "setLooping true");
                }
                c3657a.e.setLooping(true);
                C3658b c3658b = videoPlayerView.f17201t;
                c3658b.getClass();
                c3658b.f30243a = new Pair<>(null, null);
                C3658b c3658b2 = videoPlayerView.f17201t;
                c3658b2.f30244c = false;
                if (C3658b.d) {
                    C0671c2.G("b", "isSurfaceTextureAvailable " + c3658b2.b);
                }
                if (c3658b2.b) {
                    SurfaceTexture surfaceTexture = videoPlayerView.getSurfaceTexture();
                    if (z4) {
                        C0671c2.G(videoPlayerView.f17194m, "texture " + surfaceTexture);
                    }
                    videoPlayerView.f17195n.h(surfaceTexture);
                } else if (z4) {
                    C0671c2.G(videoPlayerView.f17194m, "texture not available");
                }
                C3657a c3657a2 = videoPlayerView.f17195n;
                c3657a2.getClass();
                c3657a2.f17212g = new WeakReference(videoPlayerView);
                C3657a c3657a3 = videoPlayerView.f17195n;
                c3657a3.getClass();
                c3657a3.f17213h = new WeakReference(videoPlayerView);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z4) {
            C0671c2.G(videoPlayerView.f17194m, "<< createNewPlayerInstance");
        }
    }

    @Override // x5.d
    public final u5.c f() {
        return u5.c.f28754p;
    }

    @Override // x5.d
    public final u5.c g() {
        return u5.c.f28753o;
    }
}
