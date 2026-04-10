package u5;

import A3.C0671c2;
import com.android.camera.videoplayer.ui.VideoPlayerView;
import java.lang.ref.WeakReference;
import o5.C3093i;
import v5.C3485a;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends x5.d {
    public final C3093i d;
    public final VideoPlayerView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3485a f28761f;

    public e(C3093i c3093i, VideoPlayerView videoPlayerView, C3485a c3485a) {
        super(videoPlayerView, c3485a);
        this.d = c3093i;
        this.e = videoPlayerView;
        this.f28761f = c3485a;
    }

    @Override // x5.d
    public final void e(WeakReference weakReference) {
        if (((VideoPlayerView) weakReference.get()) == null) {
            return;
        }
        boolean z4 = C3485a.f29089f;
        C3485a c3485a = this.f28761f;
        if (z4) {
            c3485a.getClass();
            C0671c2.G("a", ">> onPlayerItemChanged");
        }
        c3485a.f29091c = this.e;
        c3485a.d = this.d;
        c3485a.b.getClass();
        if (z4) {
            C0671c2.G("a", "<< onPlayerItemChanged");
        }
    }

    @Override // x5.d
    public final c f() {
        return c.b;
    }

    @Override // x5.d
    public final c g() {
        return c.f28742a;
    }

    @Override // x5.d
    public final String toString() {
        return e.class.getSimpleName() + ", mCurrentPlayer " + this.e;
    }
}
