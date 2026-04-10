package q7;

import E2.w;
import E2.x;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import com.market.pm.api.MarketInstallObserver;
import p7.C3142a;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static volatile e b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f27637a;

    static {
        try {
            bc.f.p();
        } catch (Throwable unused) {
        }
    }

    public final void a(Uri uri, w wVar) throws C3142a {
        Context context = this.f27637a;
        p7.c cVarX0 = p7.c.x0(context, "com.xiaomi.mipicks");
        if (cVarX0 == null) {
            cVarX0 = p7.c.x0(context, "com.xiaomi.discover");
        }
        if (cVarX0 == null) {
            throw new C3142a("Not found MarketInstallerService");
        }
        Bundle bundle = new Bundle();
        bundle.putString("extra_ref", null);
        bundle.putString("extra_app_client_id", null);
        bundle.putString("extra_nonce", null);
        bundle.putString("extra_app_signature", null);
        bundle.putString("extra_caller_package_name", context.getPackageName());
        try {
            cVarX0.E(uri, new MarketInstallObserver(wVar), bundle);
        } catch (RemoteException e) {
            x.e("MarketInstaller", e.getLocalizedMessage());
        }
    }
}
