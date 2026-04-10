package q7;

import A.D3;
import E2.x;
import Ub.a;
import android.content.Context;
import android.os.Bundle;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.xiaomi.camera.upgrade.UpgradeBean;
import r7.C3228a;
import v7.h;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends h.b<Boolean> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27664c;

    public l(String str) {
        this.f27664c = str;
    }

    @Override // v7.h.c
    public final Boolean a() throws Throwable {
        Context context = k.f27645c.get();
        boolean z4 = false;
        if (context == null) {
            k.d(4);
        } else {
            try {
                C3228a c3228aX0 = C3228a.x0(context, k.f27652l);
                boolean zT = c3228aX0.t();
                k.f27651k = c3228aX0.f27871j;
                z4 = zT;
            } catch (Exception e) {
                k.d(4);
                e.printStackTrace();
            }
        }
        x.e("MarketUpdateAgent", "User agreement passed: " + z4);
        if (z4) {
            Context context2 = k.f27645c.get();
            if (context2 == null) {
                k.d(4);
            } else if (v7.i.b(context2)) {
                v7.i.c(context2);
                String str = this.f27664c;
                d dVarC = k.c(context2, str);
                k.e = dVarC;
                if (dVarC == null) {
                    k.d(5);
                } else {
                    C3228a c3228aX02 = C3228a.x0(context2, k.f27652l);
                    Bundle bundle = new Bundle();
                    bundle.putString("packageName", str);
                    try {
                        Bundle bundleP = c3228aX02.p(bundle);
                        if (bundleP == null) {
                            k.d(4);
                        } else {
                            v7.h.b(new D3(bundleP, 1));
                        }
                    } catch (Exception e2) {
                        x.e("MarketUpdateAgent", "Check update failed, error:  " + e2.getMessage());
                    }
                }
            } else {
                k.d(3);
            }
        }
        return Boolean.valueOf(z4);
    }

    @Override // v7.h.b, v7.h.c
    public final void b(Throwable th2) {
        super.b(th2);
        k.b = false;
    }

    @Override // v7.h.c
    public final void c(Object obj) {
        k.b = false;
        if (((Boolean) obj).booleanValue()) {
            return;
        }
        if (!k.f27651k) {
            x.e("MarketUpdateAgent", "Check update failed, bind service failed");
            return;
        }
        a.C0111a c0111a = k.f27647g;
        if (c0111a == null || c0111a.isDisposed()) {
            return;
        }
        c0111a.f8785a.onSuccess(new UpgradeBean(-1, null, null, 0L, 0L, AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED));
    }
}
