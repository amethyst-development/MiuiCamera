package K4;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends Ib.a {
    @Override // Ib.f
    public final String a() {
        return "key_settings";
    }

    @Override // Ib.a
    public final void d(Ib.g params) {
        kotlin.jvm.internal.l.f(params, "params");
        for (Map.Entry entry : u.e.entrySet()) {
            params.a(((e) entry.getValue()).f4231c.invoke(), ((e) entry.getValue()).b);
        }
    }
}
