package uc;

import kotlin.jvm.internal.Lambda;
import zc.C3773b;
import zc.C3776e;

/* JADX INFO: renamed from: uc.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3417c extends Lambda implements lf.l {
    public static final C3417c b = new C3417c(1, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3417c f28787c = new C3417c(1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28788a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3417c(int i10, int i11) {
        super(i10);
        this.f28788a = i11;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f28788a) {
            case 0:
                Ac.a it = (Ac.a) obj;
                kotlin.jvm.internal.l.f(it, "it");
                return Boolean.valueOf(it instanceof C3773b);
            default:
                Ac.a it2 = (Ac.a) obj;
                kotlin.jvm.internal.l.f(it2, "it");
                return Boolean.valueOf(it2 instanceof C3776e);
        }
    }
}
