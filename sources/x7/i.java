package x7;

import A.C0644w3;
import Cg.p;
import android.os.Build;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends j {
    @Override // x7.j, x7.InterfaceC3625d
    public final StringBuilder a(StringBuilder sb2) {
        int iE = Wb.f.e("ro.boot.camera.poco", -1);
        if (iE <= -1) {
            String PRODUCT = Build.PRODUCT;
            kotlin.jvm.internal.l.e(PRODUCT, "PRODUCT");
            iE = p.Q(PRODUCT, "_p", false) ? 2 : Wb.f.e("ro.boot.camera.config", 1);
        }
        Log.d("DeviceExchangeManager", C0644w3.i("this is ro.boot.camera.poco ", iE), new Object[0]);
        sb2.append(iE != 0 ? iE != 2 ? "" : "_pre" : "_pro");
        return sb2;
    }
}
