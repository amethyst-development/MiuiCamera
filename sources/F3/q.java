package F3;

import com.android.camera.module.loader.camera2.FocusTask;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements ObservableOnSubscribe<FocusTask> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f2703a;

    public q(r rVar) {
        this.f2703a = rVar;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<FocusTask> observableEmitter) throws Exception {
        this.f2703a.f2721R = observableEmitter;
    }
}
