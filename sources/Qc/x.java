package Qc;

import A.O1;
import A.RunnableC0567h0;
import A.U3;
import A3.F;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class x implements Handler.Callback, MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnSeekCompleteListener {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final HandlerThread f8087n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8088a;
    public MediaPlayer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f8089c;
    public volatile int d;
    public AudioManager e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FragmentLiveBaseMusic.a f8090f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f8093i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8096l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8094j = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f8097m = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f8091g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f8092h = new Handler(f8087n.getLooper(), this);

    public class a implements AudioManager.OnAudioFocusChangeListener {
        public a() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        @JacocoForceIgnore
        public final void onAudioFocusChange(int i10) {
            MediaPlayer mediaPlayer;
            if (i10 != -3 || (mediaPlayer = x.this.b) == null) {
                return;
            }
            mediaPlayer.setVolume(0.2f, 0.2f);
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("LiveMediaPlayer");
        f8087n = handlerThread;
        handlerThread.start();
    }

    public x(Context context) {
        this.f8089c = 0;
        this.d = 0;
        this.f8088a = context;
        this.f8089c = 0;
        this.d = 0;
    }

    public final void a() {
        if (c()) {
            return;
        }
        this.d = 3;
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.start();
                this.f8089c = 3;
                this.d = 3;
            } catch (IllegalStateException e) {
                Log.e("LiveMediaPlayer", "videoResume error: " + e, new Object[0]);
            }
        }
    }

    public final boolean b() {
        return (this.b == null || this.f8089c == -1 || this.f8089c == 0 || this.f8089c == 1) ? false : true;
    }

    public final boolean c() {
        boolean zIsPlaying;
        if (this.b != null) {
            try {
                Log.d("LiveMediaPlayer", "E LiveMediaPlayer isPlaying()", new Object[0]);
                zIsPlaying = this.b.isPlaying();
                Log.d("LiveMediaPlayer", "X LiveMediaPlayer isPlaying()", new Object[0]);
            } catch (IllegalStateException unused) {
                return false;
            }
        } else {
            zIsPlaying = false;
        }
        return b() && zIsPlaying;
    }

    public final void d(boolean z4) {
        MediaPlayer mediaPlayer = this.b;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
                this.b.reset();
                this.b.release();
                this.b = null;
                this.f8089c = 0;
                if (z4) {
                    this.d = 0;
                }
            } catch (Exception e) {
                Log.w("LiveMediaPlayer", e);
            }
        }
        AudioManager audioManager = this.e;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(this.f8097m);
        }
    }

    public final void e() {
        this.f8094j = 10;
        this.f8092h.removeMessages(1);
        if (b() || this.d == 3) {
            this.f8092h.obtainMessage(3).sendToTarget();
        } else if (this.d == 1 || this.f8089c == 1) {
            this.d = 5;
            this.f8092h.obtainMessage(3).sendToTarget();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(@NonNull Message message) {
        String str;
        int i10 = message.what;
        switch (i10) {
            case 1:
                str = "AUDIO_START";
                break;
            case 2:
                str = "AUDIO_PAUSE";
                break;
            case 3:
                str = "AUDIO_STOP";
                break;
            case 4:
                str = "AUDIO_RESUME";
                break;
            case 5:
                str = "AUDIO_SEEK";
                break;
            case 6:
                str = "AUDIO_MUTE";
                break;
            case 7:
                str = "AUDIO_UNMUTE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        Log.d("LiveMediaPlayer", "handleMessage: ".concat(str), new Object[0]);
        switch (i10) {
            case 1:
                if (!c()) {
                    this.d = 3;
                    if (this.e == null) {
                        this.e = (AudioManager) this.f8088a.getSystemService("audio");
                    }
                    this.e.requestAudioFocus(this.f8097m, 3, 1);
                    d(false);
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    this.b = mediaPlayer;
                    mediaPlayer.setOnPreparedListener(this);
                    this.b.setOnCompletionListener(this);
                    this.b.setOnErrorListener(this);
                    this.b.setOnSeekCompleteListener(this);
                    try {
                        this.b.setDataSource(this.f8093i);
                        this.b.prepareAsync();
                        if (this.f8096l) {
                            this.f8096l = true;
                            MediaPlayer mediaPlayer2 = this.b;
                            if (mediaPlayer2 != null) {
                                mediaPlayer2.setVolume(0.0f, 0.0f);
                            }
                        }
                        this.f8089c = 1;
                        this.d = 1;
                    } catch (IOException e) {
                        Log.e("LiveMediaPlayer", "audioStart: error " + e, new Object[0]);
                    }
                    break;
                }
                return false;
            case 2:
                if (c()) {
                    this.d = 4;
                    MediaPlayer mediaPlayer3 = this.b;
                    if (mediaPlayer3 != null) {
                        try {
                            mediaPlayer3.pause();
                        } catch (IllegalStateException e2) {
                            Log.e("LiveMediaPlayer", "videoPause error: " + e2, new Object[0]);
                        }
                    }
                    this.f8089c = 4;
                    break;
                }
                return false;
            case 3:
                this.d = 5;
                d(true);
                return false;
            case 4:
                a();
                return false;
            case 5:
                long jLongValue = ((Long) message.obj).longValue();
                if (this.b != null && (this.f8089c == 2 || this.f8089c == 3 || this.f8089c == 4 || this.f8089c == 5)) {
                    if (this.f8089c == 4) {
                        this.f8096l = true;
                        MediaPlayer mediaPlayer4 = this.b;
                        if (mediaPlayer4 != null) {
                            mediaPlayer4.setVolume(0.0f, 0.0f);
                        }
                        a();
                    }
                    this.b.seekTo(jLongValue, 2);
                    if (this.f8096l) {
                        this.f8096l = false;
                        MediaPlayer mediaPlayer5 = this.b;
                        if (mediaPlayer5 != null) {
                            mediaPlayer5.setVolume(1.0f, 1.0f);
                        }
                    }
                } else if (this.f8089c == 1) {
                    this.f8095k = (int) jLongValue;
                }
                return false;
            case 6:
                this.f8096l = true;
                MediaPlayer mediaPlayer6 = this.b;
                if (mediaPlayer6 != null) {
                    mediaPlayer6.setVolume(0.0f, 0.0f);
                }
                return false;
            case 7:
                this.f8096l = false;
                MediaPlayer mediaPlayer7 = this.b;
                if (mediaPlayer7 != null) {
                    mediaPlayer7.setVolume(1.0f, 1.0f);
                }
                return false;
            default:
                return false;
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f8089c = 5;
        this.d = 5;
        if (this.f8090f != null) {
            this.f8091g.post(new RunnableC0567h0(this, mediaPlayer));
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
        this.f8089c = -1;
        this.d = -1;
        if (this.f8090f == null) {
            return true;
        }
        this.f8091g.post(new U3(this, mediaPlayer, i10, i11));
        return true;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        if (this.d == 1 && this.f8089c == 1) {
            this.f8089c = 2;
            if (b()) {
                int i10 = this.f8095k;
                if (i10 != 0) {
                    this.b.seekTo(i10);
                    this.f8095k = 0;
                }
                this.b.start();
                this.f8089c = 3;
                this.d = 3;
            }
            if (this.f8090f != null) {
                this.f8091g.post(new F(this, mediaPlayer));
            }
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        if (this.f8090f != null) {
            this.f8091g.post(new O1(this, mediaPlayer));
        }
    }
}
