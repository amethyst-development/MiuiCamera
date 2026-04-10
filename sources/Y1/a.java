package Y1;

import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import com.android.camera.log.Log;
import com.android.camera.module.video.C1560b;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AudioManager.AudioRecordingCallback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f10234c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10235a = new Object();
    public C1560b b;

    /* JADX INFO: renamed from: Y1.a$a, reason: collision with other inner class name */
    public static class C0142a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f10236a = new a();
    }

    @Override // android.media.AudioManager.AudioRecordingCallback
    public final void onRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
        Log.d("AiAudioV3RecordingDetector", "onRecordingConfigChanged", new Object[0]);
        synchronized (this.f10235a) {
            try {
                for (AudioRecordingConfiguration audioRecordingConfiguration : list) {
                    Log.d("AiAudioV3RecordingDetector", "getClientAudioSessionId() " + audioRecordingConfiguration.getClientAudioSessionId() + " - getClientAudioSource() " + audioRecordingConfiguration.getClientAudioSource() + " 5", new Object[0]);
                    if (audioRecordingConfiguration.getClientAudioSource() == 5 && this.b != null) {
                        int clientAudioSessionId = audioRecordingConfiguration.getClientAudioSessionId();
                        Log.d("AiAudioV3RecordingDetector", "Creating Ozo effect, Audio session ID " + clientAudioSessionId, new Object[0]);
                        this.b.b(clientAudioSessionId);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
