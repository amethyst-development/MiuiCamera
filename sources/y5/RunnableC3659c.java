package y5;

import A3.C0671c2;
import android.util.Pair;
import com.android.camera.videoplayer.ui.VideoPlayerView;

/* JADX INFO: renamed from: y5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC3659c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoPlayerView f30245a;

    public RunnableC3659c(VideoPlayerView videoPlayerView) {
        this.f30245a = videoPlayerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z4 = VideoPlayerView.f17193x;
        if (z4) {
            C0671c2.G(this.f30245a.f17194m, ">> run notifyTextureAvailable");
        }
        synchronized (this.f30245a.f17201t) {
            try {
                VideoPlayerView videoPlayerView = this.f30245a;
                C3657a c3657a = videoPlayerView.f17195n;
                if (c3657a != null) {
                    c3657a.h(videoPlayerView.getSurfaceTexture());
                } else {
                    C3658b c3658b = videoPlayerView.f17201t;
                    c3658b.getClass();
                    c3658b.f30243a = new Pair<>(null, null);
                    if (z4) {
                        C0671c2.G(this.f30245a.f17194m, "mMediaPlayer null, cannot set surface texture");
                    }
                }
                C3658b c3658b2 = this.f30245a.f17201t;
                c3658b2.b = true;
                if (c3658b2.a()) {
                    if (z4) {
                        C0671c2.G(this.f30245a.f17194m, "notify ready for playback");
                    }
                    this.f30245a.f17201t.notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z4) {
            C0671c2.G(this.f30245a.f17194m, "<< run notifyTextureAvailable");
        }
    }
}
