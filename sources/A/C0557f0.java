package A;

import android.media.AudioTrack;
import android.os.Process;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.audio.OpusUtil;

/* JADX INFO: renamed from: A.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0557f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioTrack f294a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short[] f295c;
    public boolean d;
    public Thread e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f296f;

    /* JADX INFO: renamed from: A.f0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C0557f0 c0557f0 = C0557f0.this;
            try {
                int i10 = c0557f0.b;
                if (i10 <= 0) {
                    Log.e("MiuiAudioMonitor", "play AudioTrack.getMinBufferSize is error when play audio :", Integer.valueOf(i10));
                    return;
                }
                Log.w("MiuiAudioMonitor", "STAR PLAY AUDIO ...", new Object[0]);
                Process.setThreadPriority(-19);
                if (c0557f0.f294a == null) {
                    c0557f0.f294a = new AudioTrack(3, OpusUtil.SAMPLE_RATE, 4, 2, c0557f0.b, 1);
                }
                while (c0557f0.d) {
                    c0557f0.f294a.play();
                    c0557f0.f294a.write(c0557f0.f295c, 0, c0557f0.b);
                }
            } catch (Exception e) {
                Log.e("MiuiAudioMonitor", "exception when play audio :", e);
            }
        }
    }
}
