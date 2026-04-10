package Tf;

import Uf.a;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import bg.AbstractC1383h;
import ig.C2776b;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements pg.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2776b f8662a;
    public final C2776b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f8663c;

    public m() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public m(r kotlinClass, Vf.k packageProto, Zf.f nameResolver, pg.i iVar) {
        kotlin.jvm.internal.l.f(kotlinClass, "kotlinClass");
        kotlin.jvm.internal.l.f(packageProto, "packageProto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        C2776b c2776bB = C2776b.b(kotlinClass.d());
        Uf.a aVarB = kotlinClass.b();
        aVarB.getClass();
        C2776b c2776bD = null;
        String str = aVarB.f8794a == a.EnumC0112a.MULTIFILE_CLASS_PART ? aVarB.f8796f : null;
        if (str != null && str.length() > 0) {
            c2776bD = C2776b.d(str);
        }
        this.f8662a = c2776bB;
        this.b = c2776bD;
        this.f8663c = kotlinClass;
        AbstractC1383h.e<Vf.k, Integer> packageModuleName = Yf.a.f10339m;
        kotlin.jvm.internal.l.e(packageModuleName, "packageModuleName");
        Integer num = (Integer) Xf.e.a(packageProto, packageModuleName);
        if (num != null) {
            nameResolver.getString(num.intValue());
        }
    }

    public final C1195b b() {
        C1196c c1196c;
        C2776b c2776b = this.f8662a;
        String str = c2776b.f22780a;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            c1196c = C1196c.f10863c;
            if (c1196c == null) {
                C2776b.a(7);
                throw null;
            }
        } else {
            c1196c = new C1196c(str.substring(0, iLastIndexOf).replace('/', NameUtil.PERIOD));
        }
        String strE = c2776b.e();
        kotlin.jvm.internal.l.e(strE, "className.internalName");
        return new C1195b(c1196c, C1199f.f(Cg.p.k0('/', strE, strE)));
    }

    public final String toString() {
        return m.class.getSimpleName() + ": " + this.f8662a;
    }
}
