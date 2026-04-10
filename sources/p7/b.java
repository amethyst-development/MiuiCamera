package p7;

import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import com.market.pm.api.MarketInstallObserver;
import n7.AbstractC3005a;
import o7.InterfaceC3098a;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements AbstractC3005a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Uri f27464a;
    public final /* synthetic */ MarketInstallObserver b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f27465c;
    public final /* synthetic */ c d;

    public b(c cVar, Uri uri, MarketInstallObserver marketInstallObserver, Bundle bundle) {
        this.d = cVar;
        this.f27464a = uri;
        this.b = marketInstallObserver;
        this.f27465c = bundle;
    }

    @Override // n7.AbstractC3005a.b
    public final void run() throws RemoteException {
        MarketInstallObserver marketInstallObserver = this.b;
        c cVar = this.d;
        InterfaceC3098a interfaceC3098a = cVar.f27466i;
        if (interfaceC3098a == null) {
            return;
        }
        try {
            interfaceC3098a.E(this.f27464a, marketInstallObserver, this.f27465c);
        } catch (RemoteException e) {
            Log.w(cVar.f26676a, "fail install package", e);
            marketInstallObserver.send(2, null);
            throw e;
        }
    }
}
