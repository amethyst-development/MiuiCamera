package uc;

import kotlin.jvm.internal.Lambda;
import zc.C3776e;
import zc.C3780i;

/* JADX INFO: renamed from: uc.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3418d extends Lambda implements lf.l {
    public static final C3418d b = new C3418d(1, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C3418d f28789c = new C3418d(1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28790a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3418d(int i10, int i11) {
        super(i10);
        this.f28790a = i11;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f28790a) {
            case 0:
                Ac.a it = (Ac.a) obj;
                kotlin.jvm.internal.l.f(it, "it");
                return Boolean.valueOf(it instanceof C3776e);
            default:
                Ac.a it2 = (Ac.a) obj;
                kotlin.jvm.internal.l.f(it2, "it");
                return Boolean.valueOf(it2 instanceof C3780i);
        }
    }
}
