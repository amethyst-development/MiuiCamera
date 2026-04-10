package y9;

import A.B2;
import O1.x;
import com.android.camera.log.Log;
import tb.C3377a;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f30323n;

    public e(String str) {
        super(new x(str));
        this.f30323n = "SVP(" + C3377a.d(str) + ")";
    }

    @Override // y9.h
    public final void c() {
        super.c();
        this.f30325c.post(new vb.d(this, 1));
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [android.widget.RelativeLayout, y9.h$a] */
    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public final boolean onError(IMediaPlayer iMediaPlayer, int i10, int i11) {
        Log.d(this.f30323n, B2.e(i10, i11, "onError: what = ", ", extra = "), new Object[0]);
        ?? r32 = this.f30332j;
        if (r32 != 0) {
            return r32.onError(i10, i11);
        }
        return false;
    }

    @Override // y9.h, tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public final void onPrepared(IMediaPlayer iMediaPlayer) {
        super.onPrepared(iMediaPlayer);
        this.f30325c.post(new gd.h(this, 8));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(IMediaPlayer iMediaPlayer, final int i10, final int i11, int i12, int i13) {
        this.f30325c.post(new Runnable() { // from class: y9.d
            /* JADX WARN: Type inference failed for: r0v1, types: [android.widget.RelativeLayout, y9.h$d] */
            @Override // java.lang.Runnable
            public final void run() {
                ?? r02 = this.f30321a.f30335m;
                if (r02 != 0) {
                    r02.onVideoSizeChanged(i10, i11);
                }
            }
        });
    }
}
