package tg;

import A3.H2;
import Bf.InterfaceC0758k;
import Bf.M;
import Xe.w;
import ag.C1199f;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import rg.a0;

/* JADX INFO: renamed from: tg.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3393i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3393i f28580a = new C3393i();
    public static final C3387c b = C3387c.f28542a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3385a f28581c = new C3385a(C1199f.i(String.format("<Error class: %s>", Arrays.copyOf(new Object[]{"unknown class"}, 1))));
    public static final C3390f d = c(EnumC3392h.CYCLIC_SUPERTYPES, new String[0]);
    public static final C3390f e = c(EnumC3392h.ERROR_PROPERTY_TYPE, new String[0]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set<M> f28582f = Jg.i.z(new C3388d());

    public static final C3389e a(int i10, String... strArr) {
        H2.j(i10, "kind");
        return b(i10, (String[]) Arrays.copyOf(strArr, strArr.length), false);
    }

    public static final C3389e b(int i10, String[] formatParams, boolean z4) {
        H2.j(i10, "kind");
        l.f(formatParams, "formatParams");
        if (!z4) {
            return new C3389e(i10, (String[]) Arrays.copyOf(formatParams, formatParams.length));
        }
        String[] formatParams2 = (String[]) Arrays.copyOf(formatParams, formatParams.length);
        l.f(formatParams2, "formatParams");
        return new C3394j(i10, (String[]) Arrays.copyOf(formatParams2, formatParams2.length));
    }

    public static final C3390f c(EnumC3392h kind, String... strArr) {
        l.f(kind, "kind");
        w wVar = w.f10168a;
        String[] formatParams = (String[]) Arrays.copyOf(strArr, strArr.length);
        l.f(formatParams, "formatParams");
        return e(kind, wVar, d(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length)), (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static C3391g d(EnumC3392h kind, String... formatParams) {
        l.f(kind, "kind");
        l.f(formatParams, "formatParams");
        return new C3391g(kind, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static C3390f e(EnumC3392h kind, List list, a0 a0Var, String... formatParams) {
        l.f(kind, "kind");
        l.f(formatParams, "formatParams");
        return new C3390f(a0Var, a(7, a0Var.toString()), kind, list, false, (String[]) Arrays.copyOf(formatParams, formatParams.length));
    }

    public static final boolean f(InterfaceC0758k interfaceC0758k) {
        return interfaceC0758k != null && ((interfaceC0758k instanceof C3385a) || (interfaceC0758k.d() instanceof C3385a) || interfaceC0758k == b);
    }
}
