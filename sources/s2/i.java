package s2;

import com.android.camera.log.Log;
import java.util.Timer;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f28141a;
    public Timer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f28142c;
    public long d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f28143f;

    public final void a() {
        this.f28143f = (System.currentTimeMillis() - this.e) + this.f28143f;
        Log.d("MusicOperation", "stopTimer mMusicPlayElapsedTime=" + this.f28143f, new Object[0]);
        Timer timer = this.b;
        if (timer != null) {
            timer.cancel();
            this.b = null;
        }
    }
}
