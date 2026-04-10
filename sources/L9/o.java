package L9;

import A.P;
import A.b4;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import androidx.appcompat.app.AppCompatDelegate;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4845a;
    public final /* synthetic */ Context b;

    public /* synthetic */ o(Context context, int i10) {
        this.f4845a = i10;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4845a) {
            case 0:
                Object systemService = Global.getApplication().getSystemService(ConnectivityManager.class);
                kotlin.jvm.internal.l.e(systemService, "getSystemService(...)");
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                boolean zHasCapability = networkCapabilities != null ? networkCapabilities.hasCapability(12) : false;
                Context context = this.b;
                if (!zHasCapability) {
                    Log.d("downloadWatermarkDialog", "check networkError", new Object[0]);
                    b4.c(context, J9.b.download_network_error, false);
                    q.f4847a = null;
                } else {
                    AlertDialog alertDialog = q.f4847a;
                    P.i((alertDialog == null || !alertDialog.g()) ? "pref_camera_download_hint_check_on_wifi_checked_key" : "pref_camera_download_hint_check_on_wifi_shown_key", false);
                    i.e(context, 0);
                    q.f4847a = null;
                }
                break;
            default:
                AppCompatDelegate.syncRequestedAndStoredLocales(this.b);
                break;
        }
    }
}
