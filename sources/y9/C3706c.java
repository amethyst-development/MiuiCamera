package y9;

import A.B2;
import A.N2;
import A.U3;
import O1.x;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView;
import com.xiaomi.microfilm.vlog.vv.s;
import dc.RunnableC2236a;
import java.nio.ByteBuffer;
import tb.C3377a;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import v3.RunnableC3478v;

/* JADX INFO: renamed from: y9.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3706c extends h implements IMediaPlayer.RtpHdrExtListener, IMediaPlayer.RpcResultListener {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f30313n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public StreamTextureView f30314o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f30315p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Handler f30316q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public g f30317r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final StringBuilder f30318s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f30319t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RunnableC2236a f30320u;

    /* JADX INFO: renamed from: y9.c$a */
    public interface a {
        void onMaxConnectionsReached();

        void onRemoteCameraParam(String str);

        void onRemoteRecodingState(boolean z4);

        void onStreamingServerExit();
    }

    public C3706c(String str) {
        super(new x(str));
        this.f30316q = new Handler(Looper.getMainLooper());
        this.f30318s = new StringBuilder();
        this.f30320u = new RunnableC2236a(this, 10);
        this.f30313n = "SVP(" + C3377a.d(str) + ")";
        this.f30319t = false;
    }

    @Override // y9.h
    public final void a(IjkMediaPlayer ijkMediaPlayer) {
        super.a(ijkMediaPlayer);
        this.f30328f.setRtpHdrExtListener(this);
        this.f30328f.setRpcResultListener(this);
    }

    @Override // y9.h
    public final void c() {
        super.c();
        i();
        Handler handler = this.f30316q;
        handler.postDelayed(this.f30320u, 1000L);
        handler.post(new RunnableC3705b(this, 0));
    }

    @Override // y9.h
    public final void e() {
        i();
        super.e();
    }

    public final void h(String str) {
        String str2 = this.f30313n;
        Log.d(str2, N2.g("notifyRemoteEvent: ", str), new Object[0]);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            IjkMediaPlayer ijkMediaPlayer = this.f30328f;
            if (ijkMediaPlayer != null) {
                ijkMediaPlayer.asyncRpc(str);
            }
        } catch (Exception e) {
            Log.e(str2, "notifyEvent: ", e);
        }
    }

    public final void i() {
        this.f30316q.removeCallbacks(this.f30320u);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [android.widget.RelativeLayout, y9.h$a] */
    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
    public final boolean onError(IMediaPlayer iMediaPlayer, int i10, int i11) {
        String str = this.f30313n;
        Log.d(str, B2.e(i10, i11, "onError: what = ", ", extra = "), new Object[0]);
        i();
        if (this.f30332j == null || this.f30319t) {
            return false;
        }
        Log.d(str, B2.e(i10, i11, "onError1: what = ", ", extra = "), new Object[0]);
        return this.f30332j.onError(i10, i11);
    }

    @Override // y9.h, tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
    public final void onPrepared(IMediaPlayer iMediaPlayer) {
        super.onPrepared(iMediaPlayer);
        this.f30316q.post(new RunnableC3478v(this, 1));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.RpcResultListener
    public final void onRpcResult(IMediaPlayer iMediaPlayer, String str) {
        Log.d(this.f30313n, N2.g("onRpcResult:", str), new Object[0]);
        boolean zContains = str.contains("BYE");
        Handler handler = this.f30316q;
        if (zContains && nb.h.a(str) == 0) {
            i();
            handler.post(new s(this, 14));
        } else if (str.contains("maximum connections reached") && nb.h.a(str) == 0) {
            this.f30319t = true;
            i();
            handler.post(new U3(this, 23));
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.RtpHdrExtListener
    public final void onRtpHdrExtAvailable(IMediaPlayer iMediaPlayer, ByteBuffer byteBuffer, int i10) {
        if (byteBuffer != null && byteBuffer.limit() >= 5) {
            byteBuffer.position(5);
            if (this.f30317r == null) {
                this.f30317r = new g();
            }
            g gVar = this.f30317r;
            gVar.getClass();
            while (byteBuffer.hasRemaining()) {
                byte b = byteBuffer.get();
                if (b == 1) {
                    if (byteBuffer.get() == 1) {
                        gVar.d = byteBuffer.get() == 1;
                    }
                } else if (b == 2 && byteBuffer.get() == 1) {
                    gVar.b = byteBuffer.get();
                    gVar.f30327c = byteBuffer.get();
                }
            }
            this.f30316q.post(new miuix.appcompat.internal.app.widget.a(this, 4));
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(IMediaPlayer iMediaPlayer, final int i10, final int i11, int i12, int i13) {
        this.f30316q.post(new Runnable() { // from class: y9.a
            /* JADX WARN: Type inference failed for: r0v1, types: [android.widget.RelativeLayout, y9.h$d] */
            @Override // java.lang.Runnable
            public final void run() {
                ?? r02 = this.f30310a.f30335m;
                if (r02 != 0) {
                    r02.onVideoSizeChanged(i10, i11);
                }
            }
        });
    }
}
