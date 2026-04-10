package A;

import Ub.a;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.android.camera.ProximitySensorLock;

/* JADX INFO: loaded from: classes.dex */
public final class D3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22a;
    public final /* synthetic */ Object b;

    public /* synthetic */ D3(Object obj, int i10) {
        this.f22a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.f22a) {
            case 0:
                ProximitySensorLock proximitySensorLock = (ProximitySensorLock) this.b;
                View view = proximitySensorLock.b;
                if (view != null && (viewGroup = (ViewGroup) view.getParent()) != null) {
                    viewGroup.removeView(proximitySensorLock.b);
                }
                break;
            default:
                Bundle bundle = (Bundle) this.b;
                int i10 = bundle.getInt("status", 1);
                q7.j jVar = new q7.j();
                if (i10 == 0) {
                    jVar.f27642a = bundle.getString("changeLog");
                    jVar.f27643c = bundle.getInt("versionCode");
                    jVar.b = bundle.getString("versionName");
                    jVar.d = bundle.getInt("apkSize");
                }
                a.C0111a c0111a = q7.k.f27647g;
                if (c0111a != null) {
                    c0111a.a(i10, jVar);
                }
                E2.x.e("MarketUpdateAgent", "Check update success, status:  " + i10);
                break;
        }
    }
}
