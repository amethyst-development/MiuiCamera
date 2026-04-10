package x5;

import A3.C0671c2;
import android.util.Pair;
import com.android.camera.videoplayer.ui.VideoPlayerView;
import java.lang.ref.WeakReference;
import y5.C3657a;
import y5.C3658b;

/* JADX INFO: renamed from: x5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3621a extends d {
    @Override // x5.d
    public final void e(WeakReference weakReference) {
        VideoPlayerView videoPlayerView = (VideoPlayerView) weakReference.get();
        if (videoPlayerView == null) {
            return;
        }
        boolean z4 = VideoPlayerView.f17193x;
        if (z4) {
            C0671c2.G(videoPlayerView.f17194m, ">> clearPlayerInstance");
        }
        VideoPlayerView.i();
        synchronized (videoPlayerView.f17201t) {
            try {
                C3658b c3658b = videoPlayerView.f17201t;
                c3658b.getClass();
                c3658b.f30243a = new Pair<>(null, null);
                C3657a c3657a = videoPlayerView.f17195n;
                if (c3657a != null) {
                    c3657a.a();
                    videoPlayerView.f17195n = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z4) {
            C0671c2.G(videoPlayerView.f17194m, "<< clearPlayerInstance");
        }
    }

    @Override // x5.d
    public final u5.c f() {
        return u5.c.f28752n;
    }

    @Override // x5.d
    public final u5.c g() {
        return u5.c.f28751m;
    }
}
