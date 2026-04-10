package T7;

import A.E1;
import android.net.ConnectivityManager;
import android.net.Network;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f8509a;

    public a(b bVar) {
        this.f8509a = bVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        l.f(network, "network");
        super.onAvailable(network);
        ((ExecutorService) W7.b.b.getValue()).execute(new E1(this.f8509a, 7));
    }
}
