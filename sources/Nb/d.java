package Nb;

import Eg.V;
import Ib.f;
import Ib.g;
import kotlin.jvm.internal.l;
import t4.C3365a;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5748a;

    @Override // Ib.f
    public final String a() {
        switch (this.f5748a) {
            case 0:
                return "key_multi_link_click";
            default:
                return "key_timer_burst_taken";
        }
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        switch (this.f5748a) {
            case 0:
                c cVar = (c) obj;
                l.f(params, "params");
                params.a(cVar.f5747a, "attr_feature_name");
                params.a(cVar.b, "attr_value");
                break;
            default:
                C3365a c3365a = (C3365a) obj;
                l.f(params, "params");
                params.a(Integer.valueOf(c3365a.f28519a), "param_total_count");
                params.a(Float.valueOf(c3365a.b), "param_interval_timer");
                params.a(Integer.valueOf(c3365a.f28520c), "param_taken_count");
                params.a(V.c(c3365a.d), "attr_auto_hibernation");
                params.a(Integer.valueOf(c3365a.e), "attr_auto_hibernation_count");
                break;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f5748a) {
            case 0:
                return c.class;
            default:
                return C3365a.class;
        }
    }
}
