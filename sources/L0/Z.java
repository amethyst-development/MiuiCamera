package L0;

import A.C0622s1;
import A3.m2;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.Optional;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4552a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObservableEmitter<Integer> f4553c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f4554f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4555g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.android.camera.ui.e0 f4557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f4558j = new Object();
    public Timer e = new Timer();
    public final Disposable d = Observable.create(new m2(this)).observeOn(CameraSchedulers.sCameraWorkScheduler).subscribe(new E2.q(this, 2));

    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            ObservableEmitter<Integer> observableEmitter = Z.this.f4553c;
            if (observableEmitter == null || observableEmitter.isDisposed()) {
                return;
            }
            synchronized (Z.this.f4558j) {
                Z.this.f4553c.onNext(3);
            }
        }
    }

    public Z(com.android.camera.ui.e0 e0Var) {
        long j10 = 33;
        this.f4552a = j10;
        this.b = j10 / 2;
        this.f4557i = e0Var;
    }

    public final void a(long j10) {
        a aVar = this.f4554f;
        if (aVar != null) {
            aVar.cancel();
            this.f4554f = null;
        }
        this.f4554f = new a();
        synchronized (this.f4558j) {
            try {
                Timer timer = this.e;
                if (timer != null) {
                    timer.schedule(this.f4554f, j10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        if (this.f4555g) {
            this.f4555g = false;
            this.f4556h = false;
            Optional.ofNullable(this.f4557i).ifPresent(new C0622s1(17));
        }
        a(this.f4552a);
    }
}
