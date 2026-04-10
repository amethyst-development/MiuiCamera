package com.market.pm.api;

import A.C0644w3;
import E2.w;
import X0.a;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes3.dex */
public class MarketInstallObserver extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f18056a;

    public MarketInstallObserver(w wVar) {
        super(null);
        this.f18056a = wVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        super.onReceiveResult(i10, bundle);
        w wVar = this.f18056a;
        if (wVar != null) {
            a aVar = (a) wVar.f2127a;
            if (i10 == 0) {
                String string = bundle.getString("packageName");
                Log.d("AppInstaller", C0644w3.i("installForGlobal: installed, returnCode is ", bundle.getInt("returnCode")), new Object[0]);
                aVar.a(string != null ? string : "", true);
                return;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                Log.e("AppInstaller", "installForGlobal: service dead!", new Object[0]);
                String packageName = ((FragmentActivity) wVar.b).getPackageName();
                aVar.a(packageName != null ? packageName : "", false);
                return;
            }
            String string2 = bundle.getString("packageName");
            Log.e("AppInstaller", "installForGlobal: refuse install, packageName is " + string2 + ", refuseCode is " + bundle.getInt("returnCode"), new Object[0]);
            aVar.a(string2 != null ? string2 : "", false);
        }
    }
}
