package A3;

import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.inceptionmediaprocess.EffectNotifier;

/* JADX INFO: loaded from: classes2.dex */
public final class W0 implements EffectNotifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V0 f614a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            W0.this.f614a.f608t.updateState(5);
        }
    }

    public W0(V0 v02) {
        this.f614a = v02;
    }

    @Override // com.xiaomi.inceptionmediaprocess.EffectNotifier
    @JacocoForceIgnore
    public final void OnReceiveFailed() {
        Log.d("FilmDreamImpl", "OnReceiveFailed:yes", new Object[0]);
        V0 v02 = this.f614a;
        v02.getClass();
        v02.f603o.hh();
    }

    @Override // com.xiaomi.inceptionmediaprocess.EffectNotifier
    @JacocoForceIgnore
    public final void OnReceiveFinish() {
        Log.d("FilmDreamImpl", "OnReceiveFinish:yes", new Object[0]);
        V0 v02 = this.f614a;
        v02.getClass();
        v02.f603o.hh();
    }

    @Override // com.xiaomi.inceptionmediaprocess.EffectNotifier
    public final void OnReceiveFirstFrame() {
        Log.d("FilmDreamImpl", "OnReceiveFirstFrame:", new Object[0]);
        this.f614a.f606r.post(new a());
    }
}
