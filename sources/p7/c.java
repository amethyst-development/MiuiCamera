package p7;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.market.pm.api.MarketInstallObserver;
import java.util.List;
import n7.AbstractC3005a;
import o7.InterfaceC3098a;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends AbstractC3005a implements InterfaceC3098a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InterfaceC3098a f27466i;

    public static c x0(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.market.action.INSTALL");
        intent.setPackage(str);
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty()) {
            return new c(context, intent);
        }
        Log.d("MarketInstallerService", "Not found MarketInstallerService from".concat(str));
        return null;
    }

    @Override // o7.InterfaceC3098a
    public final void E(Uri uri, MarketInstallObserver marketInstallObserver, Bundle bundle) throws RemoteException {
        v0(new b(this, uri, marketInstallObserver, bundle));
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return null;
    }

    @Override // n7.AbstractC3005a
    public final void u0(IBinder iBinder) {
        InterfaceC3098a interfaceC3098a;
        int i10 = InterfaceC3098a.AbstractBinderC0369a.f27157a;
        if (iBinder == null) {
            interfaceC3098a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.market.pm.IMarketInstallerService");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3098a)) {
                InterfaceC3098a.AbstractBinderC0369a.C0370a c0370a = new InterfaceC3098a.AbstractBinderC0369a.C0370a();
                c0370a.f27158a = iBinder;
                interfaceC3098a = c0370a;
            } else {
                interfaceC3098a = (InterfaceC3098a) iInterfaceQueryLocalInterface;
            }
        }
        this.f27466i = interfaceC3098a;
    }
}
