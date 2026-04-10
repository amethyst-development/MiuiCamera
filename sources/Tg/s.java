package Tg;

import java.util.Arrays;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8701a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s(Object obj, int i10) {
        this.f8701a = i10;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f8701a) {
            case 0:
                t tVar = (t) this.b;
                Rg.d[] typeParams = (Rg.d[]) tVar.f8708j.getValue();
                kotlin.jvm.internal.l.f(tVar, "<this>");
                kotlin.jvm.internal.l.f(typeParams, "typeParams");
                int iHashCode = (tVar.h().hashCode() * 31) + Arrays.hashCode(typeParams);
                int iE = tVar.e();
                int i10 = 1;
                while (true) {
                    int iHashCode2 = 0;
                    if (iE > 0) {
                        int i11 = iE - 1;
                        int i12 = i10 * 31;
                        String strH = tVar.d(tVar.e() - iE).h();
                        if (strH != null) {
                            iHashCode2 = strH.hashCode();
                        }
                        i10 = i12 + iHashCode2;
                        iE = i11;
                    } else {
                        int iE2 = tVar.e();
                        int iHashCode3 = 1;
                        while (true) {
                            if (!(iE2 > 0)) {
                                return Integer.valueOf((((iHashCode * 31) + i10) * 31) + iHashCode3);
                            }
                            int i13 = iE2 - 1;
                            int i14 = iHashCode3 * 31;
                            Rg.e kind = tVar.d(tVar.e() - iE2).getKind();
                            iHashCode3 = i14 + (kind != null ? kind.hashCode() : 0);
                            iE2 = i13;
                        }
                    }
                }
                break;
            default:
                nd.e eVar = (nd.e) this.b;
                eVar.d();
                eVar.i();
                eVar.f26761h.set(false);
                return null;
        }
    }
}
