package A3;

import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.Locale;

/* JADX INFO: renamed from: A3.b2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0667b2 implements Observer<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f647a;
    public final /* synthetic */ C0675d2 b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public C0667b2(C0675d2 c0675d2, long j10) {
        this.b = c0675d2;
        this.f647a = j10;
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        Log.d("LiveSubVVImpl", "onFinish", new Object[0]);
    }

    @Override // io.reactivex.Observer
    @JacocoForceIgnore
    public final void onError(Throwable th2) {
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // io.reactivex.Observer
    public final void onNext(Long l8) {
        long jLongValue = this.f647a - (l8.longValue() * 100);
        C0675d2 c0675d2 = this.b;
        c0675d2.getClass();
        c0675d2.f666m.updateRecordingTime(String.format(Locale.ENGLISH, "%.1fS", Float.valueOf(Math.abs(jLongValue / 1000.0f))));
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        this.b.b = disposable;
    }
}
