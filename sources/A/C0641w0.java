package A;

import com.android.camera.log.Log;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.Optional;

/* JADX INFO: renamed from: A.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0641w0 implements Observer<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0646x0 f416a;

    public C0641w0(C0646x0 c0646x0) {
        this.f416a = c0646x0;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th2) {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.Observer
    public final void onNext(Long l8) {
        C0646x0 c0646x0 = this.f416a;
        float f10 = l4.C.f(c0646x0.f422a, c0646x0.f422a.getExternalFilesDir(null).getPath());
        long j10 = c0646x0.d;
        int i10 = (int) (((double) f10) / ((60 * j10) / 8));
        if (((com.android.camera.module.video.e) c0646x0.b).f15758a != 0) {
            Optional<V3.c1> optionalImpl = V3.c1.impl();
            if (optionalImpl.isPresent()) {
                optionalImpl.get().setCalculateTime(i10);
            }
        }
        Log.d("CalculateAvailableSpace", "availableSpace: " + (((f10 / 1000.0f) / 1000.0f) / 1000.0f) + "G.  bitrate: " + ((j10 / 1000) / 1000) + "Mbps. calculateTime: " + i10 + "min", new Object[0]);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
    }
}
