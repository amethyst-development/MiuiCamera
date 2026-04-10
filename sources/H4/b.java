package H4;

import b0.D;
import c5.C1426a;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Ib.a {
    @Override // Ib.f
    public final String a() {
        return "key_common";
    }

    @Override // Ib.a
    public final void d(Ib.g params) {
        kotlin.jvm.internal.l.f(params, "params");
        D d = (D) Z.a.a().v(D.class);
        if (d != null) {
            String componentValue = d.getComponentValue(224);
            params.a(C1426a.e(componentValue), "attr_flash_mode");
            params.a(C1426a.g(componentValue), "attr_torch_value");
        }
        params.a("click", "attr_trigger_mode");
    }
}
