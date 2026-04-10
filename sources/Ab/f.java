package Ab;

import A.E2;
import A3.C2;
import Bg.l;
import android.os.Handler;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f implements Disposable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f901a = new AtomicBoolean();
    public final Handler b;

    public f(Handler handler) {
        this.b = handler;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (this.f901a.compareAndSet(false, true)) {
            Handler handler = this.b;
            if (handler != null) {
                handler.post(new C2(this, 1));
            } else {
                l.u(CameraSchedulers.sMainThreadScheduler, new E2(this, 3));
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.f901a.get();
    }
}
