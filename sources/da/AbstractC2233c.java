package da;

import Ab.a;
import Bg.l;
import androidx.annotation.NonNull;
import ca.HandlerThreadC1434a;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: da.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2233c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21508a = c();
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21509c;
    public final WeakReference<InterfaceC2231a<T>> d;

    public AbstractC2233c(String str, a.C0001a c0001a) {
        this.f21509c = str;
        this.d = new WeakReference<>(c0001a);
    }

    @NonNull
    public static HandlerThreadC1434a.b b() {
        return ((HandlerThreadC1434a) Thread.currentThread()).f11746a;
    }

    @NonNull
    public abstract C2232b<T> a();

    public abstract String c();

    public void d(G2.d dVar) {
        Log.d(this.f21508a, "postCallback", new Object[0]);
        l.u(CameraSchedulers.sMainThreadScheduler, dVar);
    }
}
