package Xb;

import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/* JADX INFO: renamed from: Xb.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1118h implements Observer<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1119i f10119a;

    public C1118h(C1119i c1119i) {
        this.f10119a = c1119i;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.f10119a.b.onComplete();
    }

    @Override // io.reactivex.Observer
    @JacocoForceIgnore
    public final void onError(Throwable th2) {
        this.f10119a.b.onError(th2);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.Observer
    public final void onNext(Long l8) {
        C1119i c1119i = this.f10119a;
        long j10 = c1119i.f10123g;
        long j11 = c1119i.f10121c;
        long j12 = j10 % j11;
        long j13 = j11 - (j12 + 1);
        Log.e("CameraTimer", "notifyNumber: " + c1119i.f10123g + " | " + j12 + " | " + j13, new Object[0]);
        c1119i.b.onNext(Long.valueOf(j13));
        c1119i.f10123g = c1119i.f10123g + 1;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        C1119i c1119i = this.f10119a;
        c1119i.f10120a = disposable;
        c1119i.b.onSubscribe(disposable);
        Log.d("CameraTimer", "onSubscribe", new Object[0]);
    }
}
