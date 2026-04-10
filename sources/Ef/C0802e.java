package Ef;

import Bf.InterfaceC0749b;
import Bf.d0;
import ag.C1199f;
import java.util.Locale;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: Ef.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0802e extends Lambda implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2340a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0802e(Object obj, int i10) {
        super(1);
        this.f2340a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f2340a) {
            case 0:
                ((sg.g) obj).f((pg.p) this.b);
                return null;
            case 1:
                kg.i it = (kg.i) obj;
                kotlin.jvm.internal.l.f(it, "it");
                return it.b((C1199f) this.b, Jf.b.e);
            case 2:
                InterfaceC0749b it2 = (InterfaceC0749b) obj;
                kotlin.jvm.internal.l.f(it2, "it");
                AbstractC3250C type = it2.e().get(((d0) this.b).getIndex()).getType();
                kotlin.jvm.internal.l.e(type, "it.valueParameters[p.index].type");
                return type;
            default:
                String it3 = (String) obj;
                kotlin.jvm.internal.l.e(it3, "it");
                String country = ((Locale) this.b).getCountry();
                kotlin.jvm.internal.l.e(country, "locale.country");
                return Boolean.valueOf(Cg.m.H(it3, country, false));
        }
    }
}
