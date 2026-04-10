package A3;

import A.b4;
import android.content.Context;
import android.widget.ImageView;
import com.android.camera.R;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.log.Log;
import java.util.concurrent.ConcurrentHashMap;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f781a;
    public final /* synthetic */ S3.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f782c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ o2(S3.a aVar, Object obj, Object obj2, Object obj3, int i10) {
        this.f781a = i10;
        this.b = aVar;
        this.f782c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f781a) {
            case 0:
                r2 r2Var = (r2) this.b;
                r2Var.getClass();
                if (!Eh.a.d()) {
                    Log.d("FML", "check networkError", new Object[0]);
                    b4.c((Context) this.f782c, R.string.fhb, false);
                    r2Var.f806l = null;
                } else {
                    AlertDialog alertDialog = r2Var.f806l;
                    A.P.i((alertDialog == null || !alertDialog.g()) ? "pref_camera_download_hint_check_on_wifi_checked_key" : "pref_camera_download_hint_check_on_wifi_shown_key", false);
                    r2Var.f806l = null;
                    r2.T("attr_feature_install_wifi_confirm");
                    StringBuilder sb2 = new StringBuilder("check confirm:");
                    String str = (String) this.d;
                    sb2.append(str);
                    sb2.append("_");
                    if (r2Var.f802h == null) {
                        r2Var.f802h = new ConcurrentHashMap<>();
                    }
                    sb2.append(r2Var.f802h.get(str));
                    Log.d("FML", sb2.toString(), new Object[0]);
                    if (r2Var.S(str)) {
                        ((Runnable) this.e).run();
                    }
                }
                break;
            default:
                FragmentTopConfig fragmentTopConfig = (FragmentTopConfig) this.b;
                if (fragmentTopConfig.isAdded()) {
                    fragmentTopConfig.Yf((ImageView) this.f782c, ((r2.g) this.d).f27820c, (r2.h) this.e);
                }
                break;
        }
    }
}
