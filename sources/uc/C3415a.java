package uc;

import kotlin.jvm.internal.Lambda;
import zc.AbstractC3772a;
import zc.C3778g;

/* JADX INFO: renamed from: uc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3415a extends Lambda implements lf.l {
    public static final C3415a b = new C3415a(1, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3415a f28783c = new C3415a(1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28784a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3415a(int i10, int i11) {
        super(i10);
        this.f28784a = i11;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f28784a) {
            case 0:
                Ac.a it = (Ac.a) obj;
                kotlin.jvm.internal.l.f(it, "it");
                return Boolean.valueOf(it instanceof AbstractC3772a ? ((AbstractC3772a) it).f30680i : it instanceof C3778g ? ((C3778g) it).f30715r : false);
            default:
                Ac.a view = (Ac.a) obj;
                kotlin.jvm.internal.l.f(view, "view");
                return Boolean.valueOf(((view instanceof AbstractC3772a) && !view.getId().equals("src_image_view") && ((AbstractC3772a) view).d) || ((view instanceof C3778g) && view.b().length() > 0 && ((C3778g) view).f30713p));
        }
    }
}
