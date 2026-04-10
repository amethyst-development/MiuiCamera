package W1;

import A3.C0671c2;
import android.content.res.AssetFileDescriptor;
import android.graphics.Rect;
import android.view.View;
import com.android.camera.fragment.clone.VideoViewHolder;
import com.android.camera.videoplayer.ui.VideoPlayerView;
import java.lang.ref.WeakReference;
import o5.C3093i;
import s0.C3294f;
import v5.C3485a;
import v5.InterfaceC3486b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements B5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f9759a = new Rect();
    public final InterfaceC3486b<C3093i> b;

    public static class a extends com.android.camera.videoplayer.ui.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<VideoViewHolder> f9760a;

        public a(WeakReference<VideoViewHolder> weakReference) {
            this.f9760a = weakReference;
        }

        @Override // com.android.camera.videoplayer.ui.a.e
        public final void a() {
            VideoViewHolder videoViewHolder = this.f9760a.get();
            if (videoViewHolder != null) {
                videoViewHolder.f13918c.setVisibility(4);
            }
        }

        @Override // com.android.camera.videoplayer.ui.a.e
        public final void e() {
            VideoViewHolder videoViewHolder = this.f9760a.get();
            if (videoViewHolder != null) {
                videoViewHolder.f13918c.setVisibility(0);
            }
        }
    }

    public b(InterfaceC3486b<C3093i> interfaceC3486b) {
        this.b = interfaceC3486b;
    }

    public abstract String a();

    public abstract void b(int i10, VideoViewHolder videoViewHolder);

    @Override // B5.a
    public void c(int i10, View view) {
        AssetFileDescriptor assetFileDescriptor;
        VideoViewHolder videoViewHolder = (VideoViewHolder) view.getTag();
        C3093i c3093i = new C3093i(i10, view);
        VideoPlayerView videoPlayerView = videoViewHolder.f13917a.get();
        W1.a aVar = (W1.a) this;
        InterfaceC3486b<C3093i> interfaceC3486b = this.b;
        if (videoPlayerView != null && (assetFileDescriptor = aVar.f9758c) != null) {
            ((C3485a) interfaceC3486b).f(c3093i, videoPlayerView, assetFileDescriptor);
            return;
        }
        C3485a c3485a = (C3485a) interfaceC3486b;
        boolean z4 = C3485a.f29089f;
        if (z4) {
            C0671c2.G("a", ">> stopAnyPlayback, mCurrentPlayerState " + c3485a.e);
        }
        u5.b bVar = c3485a.f29090a;
        bVar.c();
        if (z4) {
            C0671c2.G("a", "stopAnyPlayback, mCurrentPlayerState " + c3485a.e);
        }
        bVar.b();
        c3485a.i();
        bVar.d();
        if (z4) {
            C0671c2.G("a", "<< stopAnyPlayback, mCurrentPlayerState " + c3485a.e);
        }
    }

    @Override // B5.a
    public final int e(View view) {
        Rect rect = this.f9759a;
        view.getLocalVisibleRect(rect);
        if (C3294f.f28108n) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                int width = view.getWidth();
                int i10 = rect.left;
                if (i10 > 0) {
                    return ((width - i10) * 100) / width;
                }
                int i11 = rect.right;
                if (i11 <= 0 || i11 >= width) {
                    return 100;
                }
                return (i11 * 100) / width;
            }
        }
        int height = view.getHeight();
        int i12 = rect.top;
        if (i12 > 0) {
            return ((height - i12) * 100) / height;
        }
        int i13 = rect.bottom;
        if (i13 <= 0 || i13 >= height) {
            return 100;
        }
        return (i13 * 100) / height;
    }
}
