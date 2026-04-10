package La;

import La.c;
import android.os.SystemClock;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends a {
    @Override // La.c
    public final Ka.e q() {
        return null;
    }

    @Override // La.c
    public final c.d s(int i10, boolean z4, long j10) {
        if (j10 == 0 && this.f4872p <= 0) {
            this.f4872p = SystemClock.elapsedRealtimeNanos() / 1000;
            Log.d("CircularAudioEncoderV2", "mCurrentPresentationTimeUs = 0，use SystemClock mCurrentPresentationTimeUs = " + this.f4872p, new Object[0]);
        }
        Log.d("CircularAudioEncoderV2", "Audio.snapshot filterId = " + i10 + ", snapshotTimeUs: " + j10, new Object[0]);
        return super.s(i10, z4, j10);
    }
}
