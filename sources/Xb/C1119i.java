package Xb;

import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Xb.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1119i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Disposable f10120a;
    public Observer<Long> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10121c;
    public s4.f d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f10122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10124h;

    public final void a() {
        Log.d("CameraTimer", "dispose", new Object[0]);
        Disposable disposable = this.f10120a;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.f10120a.dispose();
        this.f10120a = null;
    }

    public final void b(Observer<Long> observer) {
        this.b = observer;
        int i10 = this.f10121c + 1;
        this.f10121c = i10;
        this.f10122f = ((long) i10) * ((long) this.e);
        this.f10123g = 0L;
        Log.d("CameraTimer", "start: " + this.f10121c + " | " + this.e + " | " + this.f10124h, new Object[0]);
        Log.d("CameraTimer", "resume", new Object[0]);
        long j10 = this.f10122f - this.f10123g;
        if (j10 <= 0) {
            return;
        }
        Observable<Long> observableObserveOn = Observable.interval(0L, 1L, TimeUnit.SECONDS).take(j10).delay(this.f10124h, TimeUnit.MILLISECONDS).observeOn(CameraSchedulers.sMainThreadScheduler);
        Action c1117g = this.d;
        if (c1117g == null) {
            c1117g = new C1117g();
        }
        observableObserveOn.doOnDispose(c1117g).subscribe(new C1118h(this));
    }
}
