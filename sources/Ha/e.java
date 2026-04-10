package Ha;

import Ha.d;
import android.media.MediaCodec;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.e f3378a;

    public e(d.e eVar) {
        this.f3378a = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaCodec mediaCodec = this.f3378a.f3377h.f3348f;
        if (mediaCodec != null) {
            mediaCodec.signalEndOfInputStream();
        }
    }
}
