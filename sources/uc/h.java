package uc;

import kotlin.jvm.internal.Lambda;
import zc.C3777f;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends Lambda implements lf.l {
    public static final h b = new h(1, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f28796c = new h(1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28797a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i10, int i11) {
        super(i10);
        this.f28797a = i11;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f28797a) {
            case 0:
                Ac.a it = (Ac.a) obj;
                kotlin.jvm.internal.l.f(it, "it");
                return Boolean.valueOf(((it instanceof C3777f) && it.getId().equals("custom_signature")) || kotlin.jvm.internal.l.a(it.b(), "type_custom_signature"));
            default:
                Ac.a it2 = (Ac.a) obj;
                kotlin.jvm.internal.l.f(it2, "it");
                return Boolean.valueOf(it2 instanceof zc.o);
        }
    }
}
