package B3;

import B3.i;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.WorkerThread;
import io.reactivex.FlowableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class b<M extends i> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f1061g = Wb.f.c("camera.debug.asdInterceptor", false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FlowableEmitter<CaptureResult> f1063c;
    public Disposable d;
    public boolean e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1062a = new ArrayList();
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f1064f = new AtomicBoolean(false);

    @WorkerThread
    public final void a(j jVar) {
        this.f1062a.add(jVar);
    }
}
