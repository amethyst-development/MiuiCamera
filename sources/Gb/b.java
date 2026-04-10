package Gb;

import Ib.f;
import Ib.g;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements f<a> {
    @Override // Ib.f
    public final String a() {
        return "ai_watermark";
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        a aVar = (a) obj;
        l.f(params, "params");
        params.a(String.valueOf(aVar.f3085a), "ai_watermark_type");
        params.a(aVar.b, "ai_watermark_key");
        params.a(aVar.f3086c, "ai_watermark_move");
        params.a(aVar.d, "ai_watermark_orientation");
    }

    @Override // Ib.f
    public final Class<a> c() {
        return a.class;
    }
}
