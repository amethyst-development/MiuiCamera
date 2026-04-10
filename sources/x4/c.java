package x4;

import Ib.f;
import Ib.g;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements f<b> {
    @Override // Ib.f
    public final String a() {
        return "key_beauty_click";
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        b bVar = (b) obj;
        l.f(params, "params");
        params.a(bVar.f30002c, "attr_trigger_mode");
        params.a(bVar.f30001a, "attr_feature_name");
        String str = bVar.b;
        if (str != null) {
            params.a(str.toString(), "attr_value");
        }
    }

    @Override // Ib.f
    public final Class<b> c() {
        return b.class;
    }
}
