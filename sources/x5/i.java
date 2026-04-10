package x5;

import A3.C0671c2;
import android.util.Log;
import com.android.camera.videoplayer.ui.VideoPlayerView;
import java.lang.ref.WeakReference;
import y5.C3658b;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends d {
    public static final boolean e = u5.a.f28738a;
    public u5.c d;

    @Override // x5.d
    public final void e(WeakReference weakReference) throws InterruptedException {
        VideoPlayerView videoPlayerView = (VideoPlayerView) weakReference.get();
        if (videoPlayerView == null) {
            return;
        }
        u5.c cVarD = d();
        if (e) {
            C0671c2.g("i", "currentState " + cVarD);
        }
        switch (cVarD.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                throw new RuntimeException("unhandled current state " + cVarD);
            case 5:
                boolean z4 = VideoPlayerView.f17193x;
                if (z4) {
                    C0671c2.G(videoPlayerView.f17194m, ">> start");
                }
                synchronized (videoPlayerView.f17201t) {
                    try {
                        if (videoPlayerView.f17201t.a()) {
                            videoPlayerView.f17195n.i();
                        } else {
                            if (z4) {
                                C0671c2.G(videoPlayerView.f17194m, "start, >> wait");
                            }
                            C3658b c3658b = videoPlayerView.f17201t;
                            if (!c3658b.f30244c) {
                                c3658b.wait();
                                if (z4) {
                                    C0671c2.G(videoPlayerView.f17194m, "start, << wait");
                                }
                                if (videoPlayerView.f17201t.a()) {
                                    videoPlayerView.f17195n.i();
                                } else if (z4) {
                                    Log.w(videoPlayerView.f17194m, C0671c2.c("start, movie is not ready, Player become STARTED state, but it will actually don't play"));
                                }
                            } else if (z4) {
                                Log.w(videoPlayerView.f17194m, C0671c2.c("start, movie is not ready. Video size will not become available"));
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                if (z4) {
                    C0671c2.G(videoPlayerView.f17194m, "<< start");
                }
                this.d = u5.c.f28744f;
                return;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new RuntimeException("unhandled current state " + cVarD);
            case 23:
                this.d = u5.c.f28758t;
                return;
            default:
                return;
        }
    }

    @Override // x5.d
    public final u5.c f() {
        return this.d;
    }

    @Override // x5.d
    public final u5.c g() {
        u5.c cVarD = d();
        if (e) {
            C0671c2.g("i", "stateBefore, currentState " + cVarD);
        }
        switch (cVarD.ordinal()) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
                throw new RuntimeException("unhandled current state " + cVarD);
            case 4:
                return u5.c.e;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new RuntimeException("unhandled current state " + cVarD);
            case 23:
                return u5.c.f28758t;
            default:
                return null;
        }
    }
}
