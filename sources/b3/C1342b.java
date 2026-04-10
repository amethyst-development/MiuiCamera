package b3;

import androidx.annotation.NonNull;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import java.util.concurrent.Callable;
import java.util.function.Consumer;

/* JADX INFO: renamed from: b3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1342b {
    @NonNull
    public static void a(Callable callable, @NonNull Consumer consumer) {
        Observable.fromCallable(callable).subscribeOn(CameraSchedulers.sCameraWorkScheduler).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Lc.a(consumer, 4), new C1341a(0));
    }
}
