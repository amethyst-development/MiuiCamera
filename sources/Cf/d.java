package Cf;

import Bf.InterfaceC0752e;
import Bf.U;
import ag.C1196c;
import ag.C1199f;
import cg.AbstractC1455c;
import fg.AbstractC2610g;
import hg.C2718b;
import java.util.Map;
import rg.AbstractC3250C;
import rg.J;
import tg.C3393i;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f1725a;
    public final Map<C1199f, AbstractC2610g<?>> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U f1726c;

    public d(J j10, Map map, U u10) {
        if (j10 == null) {
            d(0);
            throw null;
        }
        if (map == null) {
            d(1);
            throw null;
        }
        this.f1725a = j10;
        this.b = map;
        this.f1726c = u10;
    }

    public static /* synthetic */ void d(int i10) {
        String str = (i10 == 3 || i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "valueArguments";
        } else if (i10 == 2) {
            objArr[0] = "source";
        } else if (i10 == 3 || i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i10 == 3) {
            objArr[1] = "getType";
        } else if (i10 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // Cf.c
    public final Map<C1199f, AbstractC2610g<?>> b() {
        Map<C1199f, AbstractC2610g<?>> map = this.b;
        if (map != null) {
            return map;
        }
        d(4);
        throw null;
    }

    @Override // Cf.c
    public final C1196c c() {
        InterfaceC0752e interfaceC0752eD = C2718b.d(this);
        if (interfaceC0752eD == null) {
            return null;
        }
        if (C3393i.f(interfaceC0752eD)) {
            interfaceC0752eD = null;
        }
        if (interfaceC0752eD != null) {
            return C2718b.c(interfaceC0752eD);
        }
        return null;
    }

    @Override // Cf.c
    public final U getSource() {
        U u10 = this.f1726c;
        if (u10 != null) {
            return u10;
        }
        d(5);
        throw null;
    }

    @Override // Cf.c
    public final AbstractC3250C getType() {
        J j10 = this.f1725a;
        if (j10 != null) {
            return j10;
        }
        d(3);
        throw null;
    }

    public final String toString() {
        return AbstractC1455c.f11844a.x(this, null);
    }
}
