package T7;

import We.n;
import We.s;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8510a;
    public final CopyOnWriteArraySet<InterfaceC2906a<s>> b = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f8511c = Ag.a.w(new a());

    public static final class a extends Lambda implements InterfaceC2906a<ConnectivityManager> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final ConnectivityManager invoke() {
            b bVar = b.this;
            Object systemService = bVar.f8510a.getSystemService("connectivity");
            l.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            connectivityManager.registerDefaultNetworkCallback(new T7.a(bVar));
            return connectivityManager;
        }
    }

    public b(Context context) {
        this.f8510a = context.getApplicationContext();
    }

    public final boolean a() {
        n nVar = this.f8511c;
        try {
            NetworkCapabilities networkCapabilities = ((ConnectivityManager) nVar.getValue()).getNetworkCapabilities(((ConnectivityManager) nVar.getValue()).getActiveNetwork());
            if (networkCapabilities != null) {
                return networkCapabilities.hasCapability(16);
            }
            return false;
        } catch (SecurityException e) {
            Log.e("CloudConfig", "Unable to validate active network", e);
            return false;
        }
    }
}
