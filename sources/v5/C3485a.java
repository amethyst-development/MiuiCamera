package v5;

import A3.C0671c2;
import android.content.res.AssetFileDescriptor;
import com.android.camera.fragment.BaseFragmentUseGuide;
import com.android.camera.videoplayer.ui.VideoPlayerView;
import com.android.camera.videoplayer.ui.a;
import java.util.Arrays;
import java.util.List;
import o5.C3093i;
import u5.d;
import u5.e;
import x5.C3621a;
import x5.f;
import x5.g;
import x5.h;
import x5.i;
import x5.j;

/* JADX INFO: renamed from: v5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3485a implements InterfaceC3486b<C3093i>, InterfaceC3487c, a.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f29089f = u5.a.f28738a;
    public final BaseFragmentUseGuide.b b;
    public C3093i d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u5.b f29090a = new u5.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public VideoPlayerView f29091c = null;
    public u5.c e = u5.c.b;

    public C3485a(BaseFragmentUseGuide.b bVar) {
        this.b = bVar;
    }

    @Override // com.android.camera.videoplayer.ui.a.e
    public final void a() {
    }

    @Override // com.android.camera.videoplayer.ui.a.e
    public final void b(int i10, int i11) {
    }

    @Override // com.android.camera.videoplayer.ui.a.e
    public final void c(int i10, int i11) {
        if (f29089f) {
            C0671c2.G("a", "onErrorMainThread, what " + i10 + ", extra " + i11);
        }
        this.e = u5.c.f28758t;
    }

    @Override // com.android.camera.videoplayer.ui.a.e
    public final void d() {
        this.e = u5.c.f28757s;
    }

    @Override // com.android.camera.videoplayer.ui.a.e
    public final void e() {
    }

    public final void f(C3093i c3093i, VideoPlayerView videoPlayerView, AssetFileDescriptor assetFileDescriptor) {
        boolean z4 = f29089f;
        if (z4) {
            C0671c2.G("a", ">> playNewVideo, videoPlayer " + videoPlayerView + ", mCurrentPlayer " + this.f29091c + ", assetFileDescriptor " + assetFileDescriptor);
        }
        if (z4) {
            C0671c2.G("a", "playNewVideo, currentItemMetaData " + c3093i);
        }
        u5.b bVar = this.f29090a;
        bVar.c();
        VideoPlayerView videoPlayerView2 = this.f29091c;
        boolean z7 = videoPlayerView2 == videoPlayerView;
        boolean z10 = videoPlayerView2 != null && videoPlayerView2.getAssetFileDescriptorDataSource() == assetFileDescriptor;
        if (z4) {
            C0671c2.G("a", "playNewVideo, isAlreadyPlayingTheFile " + z10);
        }
        if (z4) {
            C0671c2.G("a", "playNewVideo, currentPlayerIsActive " + z7);
        }
        if (z7) {
            u5.c cVar = this.e;
            boolean z11 = cVar == u5.c.f28744f || cVar == u5.c.e;
            if (z4) {
                C0671c2.G("a", "isInPlaybackState, " + z11);
            }
            if (!z11 || !z10) {
                h(c3093i, videoPlayerView, assetFileDescriptor);
            } else if (z4) {
                C0671c2.G("a", "playNewVideo, videoPlayer " + videoPlayerView + " is already in state " + this.e);
            }
        } else {
            h(c3093i, videoPlayerView, assetFileDescriptor);
        }
        bVar.d();
        if (z4) {
            C0671c2.G("a", "<< playNewVideo, videoPlayer " + videoPlayerView + ", assetFileDescriptor " + assetFileDescriptor);
        }
    }

    public final void g(VideoPlayerView videoPlayerView, u5.c cVar) {
        boolean z4 = f29089f;
        if (z4) {
            C0671c2.G("a", ">> setVideoPlayerState, playerMessageState " + cVar + ", videoPlayer " + videoPlayerView);
        }
        this.e = cVar;
        if (z4) {
            C0671c2.G("a", "<< setVideoPlayerState, playerMessageState " + cVar + ", videoPlayer " + videoPlayerView);
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE, IF, IGET, INVOKE, CONSTRUCTOR, INVOKE, INVOKE, INVOKE, IGET, INVOKE] complete} */
    public final void h(C3093i c3093i, VideoPlayerView videoPlayerView, AssetFileDescriptor assetFileDescriptor) {
        synchronized (videoPlayerView.f17202u) {
            videoPlayerView.f17202u.add(this);
        }
        boolean z4 = f29089f;
        if (z4) {
            C0671c2.G("a", "startNewPlayback, mCurrentPlayerState " + this.e);
        }
        u5.b bVar = this.f29090a;
        bVar.b();
        i();
        if (z4) {
            C0671c2.G("a", "setNewViewForPlayback, currentItemMetaData " + c3093i + ", videoPlayer " + videoPlayerView);
        }
        bVar.a(new e(c3093i, videoPlayerView, this));
        if (z4) {
            C0671c2.G("a", "startPlayback");
        }
        List listAsList = Arrays.asList(new x5.b(videoPlayerView, this), new h(videoPlayerView, assetFileDescriptor, this), new x5.e(videoPlayerView, this), new i(videoPlayerView, this));
        d dVar = bVar.b;
        boolean z7 = u5.b.e;
        if (z7) {
            C0671c2.G("b", ">> addMessages, lock " + listAsList);
        }
        try {
            try {
                dVar.a();
                bVar.f28739a.addAll(listAsList);
                dVar.b.signal();
                if (z7) {
                    C0671c2.G("b", "<< addMessages, unlock " + listAsList);
                }
                if (!dVar.f28760a.isHeldByCurrentThread()) {
                    return;
                }
            } catch (InterruptedException unused) {
                C0671c2.g("b", "Interrupted when addMessage.");
                if (z7) {
                    C0671c2.G("b", "<< addMessages, unlock " + listAsList);
                }
                if (!dVar.f28760a.isHeldByCurrentThread()) {
                    return;
                }
            }
            dVar.b();
        } catch (Throwable th2) {
            if (z7) {
                C0671c2.G("b", "<< addMessages, unlock " + listAsList);
            }
            if (dVar.f28760a.isHeldByCurrentThread()) {
                dVar.b();
            }
            throw th2;
        }
    }

    public final void i() {
        if (f29089f) {
            C0671c2.G("a", "stopResetReleaseClearCurrentPlayer, mCurrentPlayerState " + this.e + ", mCurrentPlayer " + this.f29091c);
        }
        int iOrdinal = this.e.ordinal();
        u5.b bVar = this.f29090a;
        switch (iOrdinal) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                bVar.a(new j(this.f29091c, this));
            case 9:
            case 10:
            case 19:
            case 20:
            case 21:
            case 23:
                bVar.a(new g(this.f29091c, this));
            case 13:
            case 14:
                bVar.a(new f(this.f29091c, this));
            case 11:
            case 12:
                bVar.a(new C3621a(this.f29091c, this));
                return;
            case 15:
            case 16:
            case 17:
            case 18:
            default:
                return;
            case 22:
                throw new RuntimeException("unhandled " + this.e);
        }
    }
}
