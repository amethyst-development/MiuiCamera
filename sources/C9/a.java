package C9;

import A.N2;
import A3.C0671c2;
import D7.g;
import D7.i;
import M7.e;
import We.s;
import android.content.Context;
import com.android.camera.base.activity.BaseActivity;
import com.android.camera.base.activity.BaseActivityViewModelFactory;
import com.android.camera.log.Log;
import e0.q;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import z9.C3766a;
import zd.d;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1702a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f1702a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f1702a) {
            case 0:
                b bVar = (b) this.b;
                bVar.getClass();
                if (F9.b.b("pref_last_request_time_dynamic")) {
                    Log.d("CloudDynamicInfoDataSource", "getDynamic: start request MODULE_KEY > camera_dynamic", new Object[0]);
                    D7.b.b("camera_dynamic");
                }
                Context context = bVar.f1703a;
                if (context == null) {
                    l.n("context");
                    throw null;
                }
                C3766a.a(context);
                Ti.b bVar2 = D7.b.f1877a;
                if (D7.b.e == null) {
                    D7.b.f1877a.b(5, "request error, call initialize first");
                    new e();
                } else {
                    g gVar = D7.b.e;
                    l.c(gVar);
                    i<G7.i> iVarC = gVar.c("camera_dynamic", true, false);
                    if (iVarC.a()) {
                        Object obj = iVarC.a() ? iVarC.f1905a : null;
                        l.c(obj);
                        G7.i iVar = (G7.i) obj;
                        C3766a.b bVar3 = D7.b.f1879f;
                        if (bVar3 != null) {
                            bVar3.a(iVar.f3080a, C0671c2.F(iVar));
                        }
                    }
                }
                q qVarF = Z.a.f();
                qVarF.f();
                qVarF.p(System.currentTimeMillis(), "pref_last_request_time_dynamic");
                qVarF.b();
                return s.f9920a;
            case 1:
                return ((K4.q) this.b).invoke("pref_camera_handle_button");
            case 2:
                int i10 = BaseActivity.f12764j;
                BaseActivity baseActivity = (BaseActivity) this.b;
                return new BaseActivityViewModelFactory(baseActivity.e, baseActivity);
            default:
                return N2.g("updateMinorCategoryIcon   ", ((d) this.b).f30765a);
        }
    }
}
