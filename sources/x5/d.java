package x5;

import A3.C0671c2;
import com.android.camera.videoplayer.ui.VideoPlayerView;
import java.lang.ref.WeakReference;
import v5.C3485a;
import v5.InterfaceC3487c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f30003c = u5.a.f28738a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f30004a;
    public final InterfaceC3487c b;

    public d(VideoPlayerView videoPlayerView, InterfaceC3487c interfaceC3487c) {
        this.f30004a = new WeakReference(videoPlayerView);
        this.b = interfaceC3487c;
    }

    @Override // x5.c
    public final void a() throws InterruptedException {
        boolean z4 = f30003c;
        if (z4) {
            C0671c2.G("d", ">> runMessage, ".concat(getClass().getSimpleName()));
        }
        e(this.f30004a);
        if (z4) {
            C0671c2.G("d", "<< runMessage, ".concat(getClass().getSimpleName()));
        }
    }

    @Override // x5.c
    public final void b() {
        ((C3485a) this.b).g((VideoPlayerView) this.f30004a.get(), g());
    }

    @Override // x5.c
    public final void c() {
        ((C3485a) this.b).g((VideoPlayerView) this.f30004a.get(), f());
    }

    public final u5.c d() {
        C3485a c3485a = (C3485a) this.b;
        if (C3485a.f29089f) {
            C0671c2.G("a", "getCurrentPlayerState, mCurrentPlayerState " + c3485a.e);
        }
        return c3485a.e;
    }

    public abstract void e(WeakReference weakReference) throws InterruptedException;

    public abstract u5.c f();

    public abstract u5.c g();

    public String toString() {
        return getClass().getSimpleName();
    }
}
