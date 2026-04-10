package P7;

import M7.d;
import T7.b;
import We.k;
import android.util.Log;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.jvm.internal.l;
import okhttp3.Interceptor;
import okhttp3.Response;
import vj.h;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f7577a;

    public a(b networkMonitor) {
        l.f(networkMonitor, "networkMonitor");
        this.f7577a = networkMonitor;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws d {
        Object objA;
        d dVar;
        l.f(chain, "chain");
        try {
            objA = chain.proceed(chain.request());
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        if (!(objA instanceof k.a)) {
            We.l.b(objA);
            return (Response) objA;
        }
        Throwable thA = k.a(objA);
        l.c(thA);
        if (thA instanceof SocketTimeoutException) {
            dVar = new d(4, thA);
        } else if (thA instanceof UnknownHostException) {
            dVar = new d(5, thA);
        } else if (thA instanceof ConnectException) {
            dVar = new d(6, thA);
        } else if (thA instanceof h) {
            int i10 = ((h) thA).f29683a;
            dVar = (500 > i10 || i10 >= 600) ? new d(7, thA) : new d(8, thA);
        } else {
            dVar = !this.f7577a.a() ? new d(3, thA) : new d(9, thA);
        }
        Log.e("CloudConfig", "request net work failed, errorCode: " + dVar.f5183a + ", cause:\n " + dVar.b);
        throw dVar;
    }
}
