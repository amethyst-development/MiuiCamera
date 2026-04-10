package Ub;

import A.C0535a3;
import A.N2;
import android.app.Application;
import android.os.Looper;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.xiaomi.camera.upgrade.UpgradeBean;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.MainThreadDisposable;
import io.reactivex.disposables.Disposables;
import kotlin.jvm.internal.l;
import q7.j;
import q7.k;
import v7.i;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends Single<UpgradeBean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f8784a;
    public final boolean b;

    /* JADX INFO: renamed from: Ub.a$a, reason: collision with other inner class name */
    public static final class C0111a extends MainThreadDisposable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SingleObserver<? super UpgradeBean> f8785a;

        public C0111a(SingleObserver<? super UpgradeBean> observer) {
            l.f(observer, "observer");
            this.f8785a = observer;
        }

        public final void a(int i10, j jVar) {
            if (isDisposed()) {
                return;
            }
            SingleObserver<? super UpgradeBean> singleObserver = this.f8785a;
            if (i10 != 0) {
                singleObserver.onSuccess(new UpgradeBean(i10, null, null, 0L, 0L, AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED));
            } else {
                l.c(jVar);
                String updateLog = jVar.f27642a;
                l.e(updateLog, "updateLog");
                String versionName = jVar.b;
                l.e(versionName, "versionName");
                singleObserver.onSuccess(new UpgradeBean(i10, updateLog, versionName, jVar.f27643c, jVar.d, 976));
            }
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void onDispose() {
            k.f27647g = null;
        }
    }

    public a(Application context, boolean z4) {
        l.f(context, "context");
        this.f8784a = context;
        this.b = z4;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super UpgradeBean> observer) {
        l.f(observer, "observer");
        if (!l.a(Looper.myLooper(), Looper.getMainLooper())) {
            observer.onSubscribe(Disposables.empty());
            observer.onError(new IllegalStateException(N2.g("Expected to be called on the main thread but was ", Thread.currentThread().getName())));
            return;
        }
        C0535a3.B(this.f8784a);
        C0111a c0111a = new C0111a(observer);
        boolean z4 = this.b;
        boolean z7 = k.f27644a;
        i.f29145a = z4;
        k.f27647g = c0111a;
        observer.onSubscribe(c0111a);
        synchronized (k.class) {
            k.e(C0535a3.i().getPackageName());
        }
    }
}
