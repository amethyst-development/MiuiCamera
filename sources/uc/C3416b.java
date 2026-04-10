package uc;

import kotlin.jvm.internal.Lambda;
import zc.C3774c;
import zc.C3778g;

/* JADX INFO: renamed from: uc.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3416b extends Lambda implements lf.l {
    public static final C3416b b = new C3416b(1, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3416b f28785c = new C3416b(1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28786a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3416b(int i10, int i11) {
        super(i10);
        this.f28786a = i11;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f28786a) {
            case 0:
                Ac.a it = (Ac.a) obj;
                kotlin.jvm.internal.l.f(it, "it");
                return Boolean.valueOf(it instanceof C3778g);
            default:
                Ac.a it2 = (Ac.a) obj;
                kotlin.jvm.internal.l.f(it2, "it");
                return Boolean.valueOf(it2 instanceof C3774c);
        }
    }
}
