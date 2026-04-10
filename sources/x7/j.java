package x7;

import A.C0644w3;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes3.dex */
public class j implements InterfaceC3625d {
    @Override // x7.InterfaceC3625d
    public StringBuilder a(StringBuilder sb2) {
        int iE = Wb.f.e("ro.boot.camera.config", 1);
        Log.d("DeviceExchangeManager", C0644w3.i("this is ro.boot.camera.config ", iE), new Object[0]);
        sb2.append(iE != 0 ? iE != 2 ? "" : "_pre" : "_pro");
        return sb2;
    }
}
