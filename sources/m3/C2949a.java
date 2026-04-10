package m3;

import A.C0644w3;
import A.N2;
import A.O;
import A.S;
import A.ThreadFactoryC0575i3;
import A.X3;
import A3.H;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.view.SurfaceView;
import android.widget.Button;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import java.util.Formatter;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: m3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2949a implements Player.Listener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f24022k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ExoPlayer f24023a;
    public com.android.camera.litegallery.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FragmentActivity f24024c;
    public SurfaceView d;
    public Button e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f24025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Handler f24026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ScheduledExecutorService f24027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ScheduledFuture<?> f24028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public X3 f24029j;

    static {
        String str = com.android.camera.litegallery.b.f15543a;
        f24022k = "LGal_".concat("ExoPlayerManager");
    }

    public static boolean b(com.android.camera.litegallery.a aVar) {
        return ((Boolean) Optional.ofNullable(aVar).map(new H(28)).orElse(Boolean.FALSE)).booleanValue() || aVar.b == 10;
    }

    public final void a(com.android.camera.litegallery.a aVar, boolean z4) {
        String str = f24022k;
        Log.d(str, "handlePlayVideo", new Object[0]);
        Uri uri = aVar.f15538c;
        if (!z4 || b(aVar)) {
            c();
            return;
        }
        aVar.f15540g = false;
        Log.d(str, N2.d(uri, "playVideo uri: "), new Object[0]);
        SurfaceView surfaceView = this.d;
        surfaceView.setVisibility(0);
        ExoPlayer exoPlayerBuild = new ExoPlayer.Builder(this.f24024c).build();
        this.f24023a = exoPlayerBuild;
        exoPlayerBuild.setVideoSurfaceView(surfaceView);
        this.f24023a.setMediaItem(MediaItem.fromUri(uri));
        this.f24023a.prepare();
        this.f24023a.setVolume(0.0f);
        this.f24023a.addListener(this);
        this.f24023a.play();
        e(true);
    }

    public final void c() {
        if (this.b == null) {
            return;
        }
        Log.d(f24022k, "showCover", new Object[0]);
        this.d.setVisibility(4);
        ImageView imageView = this.f24025f;
        imageView.setVisibility(0);
        com.android.camera.litegallery.b.g(this.b, imageView);
        d(0L);
        e(false);
    }

    public final void d(long j10) {
        if (j10 < 0) {
            j10 = 0;
        }
        StringBuilder sb2 = new StringBuilder();
        Formatter formatter = new Formatter(sb2, Locale.getDefault());
        String str = com.android.camera.litegallery.b.f15543a;
        long j11 = j10 == com.google.android.exoplayer2.C.TIME_UNSET ? 0L : j10;
        String str2 = j11 < 0 ? "-" : "";
        long jAbs = Math.abs(j11) / 1000;
        long j12 = jAbs % 60;
        long j13 = (jAbs / 60) % 60;
        long j14 = jAbs / 3600;
        sb2.setLength(0);
        String string = j14 > 0 ? formatter.format("%s%d:%02d:%02d", str2, Long.valueOf(j14), Long.valueOf(j13), Long.valueOf(j12)).toString() : formatter.format("%s%02d:%02d", str2, Long.valueOf(j13), Long.valueOf(j12)).toString();
        Log.d(f24022k, "showTimeline: " + j10 + ", " + string, new Object[0]);
        Button button = this.e;
        button.setVisibility(0);
        button.setText(string);
    }

    public final void e(boolean z4) {
        boolean zB = b(this.b);
        FragmentActivity fragmentActivity = this.f24024c;
        Drawable drawable = zB ? fragmentActivity.getDrawable(u.gallery_video_button_unable) : z4 ? fragmentActivity.getDrawable(u.gallery_video_button_pause) : fragmentActivity.getDrawable(u.gallery_video_button_play);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        this.e.setCompoundDrawables(drawable, null, null, null);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onEvents(Player player, Player.Events events) {
        ScheduledFuture<?> scheduledFuture;
        String str = f24022k;
        Log.d(str, "onEvents: events" + events.size(), new Object[0]);
        if (events.contains(10)) {
            Log.d(str, "onEvents: event: EVENT_PLAYER_ERROR", new Object[0]);
            release();
            c();
        }
        if (events.contains(0)) {
            Log.d(str, "onEvents: event: EVENT_TIMELINE_CHANGED", new Object[0]);
        }
        if (events.contains(4)) {
            int playbackState = player.getPlaybackState();
            Log.d(str, C0644w3.i("onEvents: event: EVENT_PLAYBACK_STATE_CHANGED: ", playbackState), new Object[0]);
            if (playbackState == 3) {
                this.f24025f.setVisibility(4);
            }
        }
        if (events.contains(5)) {
            Log.d(str, O.b("onEvents: event: EVENT_PLAY_WHEN_READY_CHANGED: ", player.getPlayWhenReady()), new Object[0]);
        }
        if (events.contains(7)) {
            Log.d(str, O.b("onEvents: event: EVENT_IS_PLAYING_CHANGED: ", player.isPlaying()), new Object[0]);
        }
        if (events.containsAny(4, 5, 7)) {
            int playbackState2 = player.getPlaybackState();
            boolean playWhenReady = player.getPlayWhenReady();
            if (player.isPlaying()) {
                ScheduledExecutorService scheduledExecutorService = this.f24027h;
                if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
                    this.f24027h = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC0575i3("ExoCountdown", 5));
                    Log.d(str, "onEvents play: executor init again", new Object[0]);
                }
                int currentPosition = (int) (player.getCurrentPosition() % 1000);
                ScheduledFuture<?> scheduledFuture2 = this.f24028i;
                if (scheduledFuture2 == null || scheduledFuture2.isCancelled()) {
                    this.f24028i = this.f24027h.scheduleAtFixedRate(this.f24029j, currentPosition >= 500 ? currentPosition : 1000L, 1000L, TimeUnit.MILLISECONDS);
                } else {
                    Log.w(str, "onEvents play: future already init", new Object[0]);
                }
                Log.d(str, C0644w3.i("onEvents play: delay: ", currentPosition), new Object[0]);
            } else if (playbackState2 == 4) {
                ScheduledFuture<?> scheduledFuture3 = this.f24028i;
                if (scheduledFuture3 != null) {
                    Log.d(str, O.b("onEvents end: cancel: ", scheduledFuture3.cancel(true)), new Object[0]);
                }
                release();
                c();
            } else if (!playWhenReady && (scheduledFuture = this.f24028i) != null) {
                Log.d(str, O.b("onEvents pause: cancel: ", scheduledFuture.cancel(true)), new Object[0]);
            }
        }
        if (events.contains(8)) {
            Log.d(str, C0644w3.i("onEvents: event: EVENT_REPEAT_MODE_CHANGED: ", player.getRepeatMode()), new Object[0]);
        }
        if (events.contains(12)) {
            Log.d(str, "onEvents: event: EVENT_PLAYBACK_PARAMETERS_CHANGED", new Object[0]);
        }
    }

    public final void release() {
        String str = f24022k;
        Log.d(str, "release", new Object[0]);
        ExoPlayer exoPlayer = this.f24023a;
        if (exoPlayer != null) {
            try {
                exoPlayer.release();
            } catch (Exception e) {
                Log.e(str, S.h(e, new StringBuilder("release e: ")), new Object[0]);
            }
        }
        ScheduledFuture<?> scheduledFuture = this.f24028i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f24028i = null;
        }
        ScheduledExecutorService scheduledExecutorService = this.f24027h;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.f24027h = null;
        }
    }
}
