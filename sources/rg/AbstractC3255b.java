package rg;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import ag.C1199f;
import hg.C2718b;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import yf.m;

/* JADX INFO: renamed from: rg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3255b extends AbstractC3261h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3255b(qg.l lVar) {
        super(lVar);
        if (lVar != null) {
        } else {
            o(0);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void o(int i10) {
        String str = (i10 == 1 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i10 == 2) {
            objArr[0] = "classifier";
        } else if (i10 != 3 && i10 != 4) {
            objArr[0] = "storageManager";
        }
        if (i10 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i10 != 1) {
            if (i10 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        r4 = true;
     */
    @Override // rg.AbstractC3267n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(InterfaceC0755h interfaceC0755h) {
        boolean z4;
        if (!(interfaceC0755h instanceof InterfaceC0752e)) {
            return false;
        }
        InterfaceC0752e first = c();
        kotlin.jvm.internal.l.f(first, "first");
        if (kotlin.jvm.internal.l.a(first.getName(), interfaceC0755h.getName())) {
            InterfaceC0758k interfaceC0758kD = first.d();
            InterfaceC0758k interfaceC0758kD2 = interfaceC0755h.d();
            while (true) {
                if (interfaceC0758kD != null && interfaceC0758kD2 != null) {
                    if (!(interfaceC0758kD instanceof Bf.B)) {
                        if (!(interfaceC0758kD2 instanceof Bf.B)) {
                            if (!(interfaceC0758kD instanceof Bf.E)) {
                                if ((interfaceC0758kD2 instanceof Bf.E) || !kotlin.jvm.internal.l.a(interfaceC0758kD.getName(), interfaceC0758kD2.getName())) {
                                    break;
                                }
                                interfaceC0758kD = interfaceC0758kD.d();
                                interfaceC0758kD2 = interfaceC0758kD2.d();
                            } else if (!(interfaceC0758kD2 instanceof Bf.E) || !kotlin.jvm.internal.l.a(((Bf.E) interfaceC0758kD).c(), ((Bf.E) interfaceC0758kD2).c())) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        z4 = interfaceC0758kD2 instanceof Bf.B;
                        break;
                    }
                } else {
                    break;
                }
            }
            z4 = false;
        } else {
            z4 = false;
        }
        return z4;
    }

    @Override // rg.AbstractC3261h
    public final AbstractC3250C h() {
        InterfaceC0752e interfaceC0752eC = c();
        if (interfaceC0752eC == null) {
            yf.j.a(107);
            throw null;
        }
        C1199f c1199f = yf.j.e;
        if (yf.j.b(interfaceC0752eC, m.a.f30481a) || yf.j.b(interfaceC0752eC, m.a.b)) {
            return null;
        }
        return j().e();
    }

    @Override // rg.AbstractC3261h
    public final Collection i() {
        InterfaceC0758k interfaceC0758kD = c().d();
        if (interfaceC0758kD instanceof InterfaceC0752e) {
            Ag.f fVar = new Ag.f();
            InterfaceC0752e interfaceC0752e = (InterfaceC0752e) interfaceC0758kD;
            fVar.add(interfaceC0752e.m());
            interfaceC0752e.p0();
            return fVar;
        }
        List listEmptyList = Collections.emptyList();
        if (listEmptyList != null) {
            return listEmptyList;
        }
        o(3);
        throw null;
    }

    @Override // rg.a0
    public final yf.j j() {
        yf.j jVarE = C2718b.e(c());
        if (jVarE != null) {
            return jVarE;
        }
        o(1);
        throw null;
    }

    /* JADX DEBUG: Method merged with bridge method: c()LBf/h; */
    @Override // rg.a0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public abstract InterfaceC0752e c();
}
