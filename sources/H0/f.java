package H0;

import A.Q;
import android.annotation.SuppressLint;
import com.android.camera.log.Log;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import io.reactivex.Observable;
import io.reactivex.SingleEmitter;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import l4.j;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final j b;
    public volatile boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public DualVideoRecordModule.c f3255f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<a> f3253a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3254c = 0;
    public int d = 0;

    public f(j jVar) {
        this.b = jVar;
    }

    public final synchronized boolean a() {
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean b() {
        boolean z4;
        if (this.e) {
            z4 = this.f3253a.stream().anyMatch(new b(0));
        }
        return z4;
    }

    @SuppressLint({"CheckResult"})
    public final synchronized void c(final SingleEmitter<Boolean> singleEmitter) {
        if (this.e) {
            Log.d("MultiRecorderManager", "stopRecorder: ", new Object[0]);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            this.e = false;
            ArrayList arrayList = (ArrayList) this.f3253a.clone();
            this.f3253a.clear();
            Observable.zip((List) arrayList.stream().map(new D7.f(this, 1)).collect(Collectors.toList()), new c()).subscribe(new Consumer() { // from class: H0.d
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    SingleEmitter singleEmitter2;
                    if (((Boolean) obj).booleanValue() && (singleEmitter2 = singleEmitter) != null && !singleEmitter2.isDisposed()) {
                        singleEmitter2.onSuccess(Boolean.TRUE);
                    }
                    Log.d("MultiRecorderManager", Q.d(System.currentTimeMillis(), jCurrentTimeMillis, new StringBuilder("stopRecorder: time spent(ms): ")), new Object[0]);
                }
            });
        }
    }
}
