package x5;

import A3.C0671c2;
import com.android.camera.videoplayer.ui.VideoPlayerView;
import com.android.camera.videoplayer.ui.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends d {
    public static final boolean e = u5.a.f28738a;
    public u5.c d;

    @Override // x5.d
    public final void e(WeakReference weakReference) {
        VideoPlayerView videoPlayerView = (VideoPlayerView) weakReference.get();
        if (videoPlayerView == null) {
            return;
        }
        VideoPlayerView.i();
        synchronized (videoPlayerView.f17201t) {
            videoPlayerView.f17195n.c();
        }
        a.f currentState = videoPlayerView.getCurrentState();
        if (e) {
            C0671c2.G("e", "resultOfPrepare " + currentState);
        }
        int iOrdinal = currentState.ordinal();
        if (iOrdinal != 0) {
            switch (iOrdinal) {
                case 2:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                case 3:
                    this.d = u5.c.d;
                    return;
                case 9:
                    this.d = u5.c.f28758t;
                    return;
                default:
                    return;
            }
        }
        throw new RuntimeException("unhandled state " + currentState);
    }

    @Override // x5.d
    public final u5.c f() {
        return this.d;
    }

    @Override // x5.d
    public final u5.c g() {
        return u5.c.f28743c;
    }
}
