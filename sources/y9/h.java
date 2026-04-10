package y9;

import A.C0644w3;
import A.H1;
import A.Q;
import A.U1;
import A.X;
import O1.x;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import android.widget.RelativeLayout;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.Locale;
import tb.C3377a;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;
import tv.danmaku.ijk.media.player.misc.IjkMediaFormat;
import tv.danmaku.ijk.media.player.misc.IjkTrackInfo;

/* JADX INFO: loaded from: classes4.dex */
public class h extends f implements IMediaPlayer.OnPreparedListener, IMediaPlayer.OnErrorListener, IMediaPlayer.OnInfoListener, IMediaPlayer.OnVideoSizeChangedListener, IMediaPlayer.OnCompletionListener {
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IjkMediaPlayer f30328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f30329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f30330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final StringBuilder f30331i = new StringBuilder();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RelativeLayout f30332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RelativeLayout f30333k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public RelativeLayout f30334l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public RelativeLayout f30335m;

    public interface a {
        boolean onError(int i10, int i11);
    }

    public interface b {
        void onPrepared();
    }

    public interface c {
        void onVideoRenderStart();
    }

    public interface d {
        void onVideoSizeChanged(int i10, int i11);
    }

    public h(x xVar) {
        this.f30329g = xVar;
        this.e = "SVP_R(" + C3377a.d((String) xVar.b) + ")";
    }

    public void a(IjkMediaPlayer ijkMediaPlayer) {
        ijkMediaPlayer.setOption(1, "rtsp_transport", "udp");
        ijkMediaPlayer.setOption(4, "mediacodec", 1L);
        ijkMediaPlayer.setOption(4, "mediacodec-auto-rotate", 1L);
        ijkMediaPlayer.setOption(4, "mediacodec-handle-resolution-change", 1L);
        ijkMediaPlayer.setOption(4, "mediacodec-hevc", 1L);
        ijkMediaPlayer.setOption(4, "start-on-prepared", 1L);
        ijkMediaPlayer.setOption(4, "packet-buffering", 0L);
        ijkMediaPlayer.setOption(1, "fflags", "nobuffer");
        ijkMediaPlayer.setOption(1, "flush_packets", 1L);
        ijkMediaPlayer.setOption(4, "infbuf", 1L);
        ijkMediaPlayer.setOption(4, "framedrop", 1L);
        ijkMediaPlayer.setOption(2, "skip_loop_filter", 0L);
        ijkMediaPlayer.setOption(1, "probsize", "200");
        ijkMediaPlayer.setOption(1, "analyzeduration", "2000");
    }

    @JacocoForceIgnore
    public final String b() {
        String str;
        String str2;
        long bitRate = this.f30328f.getBitRate();
        long videoCachedBytes = this.f30328f.getVideoCachedBytes();
        long videoCachedPackets = this.f30328f.getVideoCachedPackets();
        long videoCachedDuration = this.f30328f.getVideoCachedDuration();
        StringBuilder sb2 = this.f30331i;
        sb2.setLength(0);
        if (this.f30328f.isPlaying()) {
            X.n(sb2, "video_decoder : ", this.f30328f.getMediaInfo().mVideoDecoder, "\n");
            IjkTrackInfo[] trackInfo = this.f30328f.getTrackInfo();
            if (trackInfo != null) {
                IMediaFormat format = trackInfo[0].getFormat();
                String string = format.getString(IjkMediaFormat.KEY_IJK_CODEC_NAME_UI);
                sb2.append("codec : ");
                sb2.append(string);
                sb2.append("\n");
                String string2 = format.getString(IjkMediaFormat.KEY_IJK_CODEC_PROFILE_LEVEL_UI);
                sb2.append("profile_level : ");
                sb2.append(string2);
                sb2.append("\n");
                String string3 = format.getString(IjkMediaFormat.KEY_IJK_CODEC_PIXEL_FORMAT_UI);
                sb2.append("pixel_format : ");
                sb2.append(string3);
                sb2.append("\n");
                String string4 = format.getString(IjkMediaFormat.KEY_IJK_RESOLUTION_UI);
                sb2.append("resolution : ");
                sb2.append(string4);
                sb2.append("\n");
                float videoOutputFramesPerSecond = this.f30328f.getVideoOutputFramesPerSecond();
                float videoDecodeFramesPerSecond = this.f30328f.getVideoDecodeFramesPerSecond();
                sb2.append("fps output/decode: ");
                sb2.append(String.format(Locale.US, "%.2f / %.2f", Float.valueOf(videoDecodeFramesPerSecond), Float.valueOf(videoOutputFramesPerSecond)));
                sb2.append("\n");
            }
        }
        sb2.append("bit_rate : ");
        Locale locale = Locale.US;
        sb2.append(String.format(locale, "%.2f kbs", Float.valueOf(bitRate / 10000.0f)));
        sb2.append("\n");
        sb2.append("v-cache : ");
        if (videoCachedDuration >= 1000) {
            str = String.format(locale, "%.2f sec", Float.valueOf(videoCachedDuration / 1000.0f));
        } else {
            str = videoCachedDuration + " msec";
        }
        if (videoCachedBytes >= 100000) {
            str2 = String.format(locale, "%.2f MB", Float.valueOf((videoCachedBytes / 1000.0f) / 1000.0f));
        } else if (videoCachedBytes >= 100) {
            str2 = String.format(locale, "%.1f KB", Float.valueOf(videoCachedBytes / 1000.0f));
        } else {
            str2 = videoCachedBytes + " B";
        }
        sb2.append(str + ", " + str2 + " " + videoCachedPackets + " packets ");
        sb2.append("\n");
        return sb2.toString();
    }

    public void c() {
        StringBuilder sb2 = new StringBuilder("player onInfo: video render start :");
        Log.d(this.e, Q.d(System.currentTimeMillis(), this.f30330h, sb2), new Object[0]);
    }

    public final void d() {
        String str = (String) this.f30329g.f5962a;
        if (str != null) {
            this.f30330h = System.currentTimeMillis();
            e();
            HandlerThread handlerThread = new HandlerThread("StreamPlayer");
            this.f30324a = handlerThread;
            handlerThread.start();
            this.b = new Handler(this.f30324a.getLooper(), null);
            this.f30325c = new Handler(Looper.getMainLooper());
            this.b.post(new Be.d(12, this, str));
        }
    }

    public void e() {
        HandlerThread handlerThread;
        IjkMediaPlayer ijkMediaPlayer;
        if (this.f30325c == null || (handlerThread = this.f30324a) == null || (ijkMediaPlayer = this.f30328f) == null) {
            return;
        }
        this.b.post(new U1(4, this, ijkMediaPlayer, handlerThread));
        this.f30328f = null;
    }

    public final void f(Surface surface) {
        IjkMediaPlayer ijkMediaPlayer = this.f30328f;
        if (ijkMediaPlayer != null) {
            ijkMediaPlayer.setSurface(surface);
        }
        this.d = surface;
    }

    public final void g() {
        if (this.f30328f != null) {
            this.f30330h = System.currentTimeMillis();
            Log.d(this.e, "player start", new Object[0]);
            this.f30328f.start();
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
    public final void onCompletion(IMediaPlayer iMediaPlayer) {
        Log.d(this.e, "player onCompletion", new Object[0]);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
    public final boolean onInfo(IMediaPlayer iMediaPlayer, int i10, int i11) {
        if (i10 != 3) {
            String str = this.e;
            if (i10 == 703) {
                Log.d(str, C0644w3.i("download rate:", i11), new Object[0]);
            } else if (i10 == 10004) {
                Log.d(str, Q.d(System.currentTimeMillis(), this.f30330h, new StringBuilder("player onInfo: video decode start :")), new Object[0]);
            }
        } else {
            this.f30325c.post(new H1(this, 25));
        }
        return false;
    }

    public void onPrepared(IMediaPlayer iMediaPlayer) {
        StringBuilder sb2 = new StringBuilder("player onPrepared:");
        Log.d(this.e, Q.d(System.currentTimeMillis(), this.f30330h, sb2), new Object[0]);
    }
}
