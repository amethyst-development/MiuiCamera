package og;

import Bf.B;
import Eg.J;
import Vf.l;
import Wf.a;
import ag.C1196c;
import bg.AbstractC1377b;
import bg.C1379d;
import bg.C1381f;
import bg.C1385j;
import bg.InterfaceC1391p;
import hg.C2718b;
import java.io.InputStream;
import ng.q;
import qg.l;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends q implements yf.b {

    public static final class a {
        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static c a(C1196c fqName, l storageManager, B module, InputStream inputStream) {
            Vf.l lVar;
            kotlin.jvm.internal.l.f(fqName, "fqName");
            kotlin.jvm.internal.l.f(storageManager, "storageManager");
            kotlin.jvm.internal.l.f(module, "module");
            try {
                Wf.a aVar = Wf.a.f9922f;
                Wf.a aVarA = a.C0133a.a(inputStream);
                Wf.a ourVersion = Wf.a.f9922f;
                kotlin.jvm.internal.l.f(ourVersion, "ourVersion");
                int i10 = aVarA.f10173c;
                int i11 = ourVersion.f10173c;
                int i12 = ourVersion.b;
                int i13 = aVarA.b;
                boolean z4 = true;
                if (i13 == 0) {
                    if (i12 != 0 || i10 != i11) {
                        z4 = false;
                    }
                } else if (i13 != i12 || i10 > i11) {
                }
                if (z4) {
                    C1381f c1381f = new C1381f();
                    Wf.b.a(c1381f);
                    l.a aVar2 = Vf.l.f9250k;
                    aVar2.getClass();
                    C1379d c1379d = new C1379d(inputStream);
                    InterfaceC1391p interfaceC1391p = (InterfaceC1391p) aVar2.a(c1379d, c1381f);
                    try {
                        c1379d.a(0);
                        AbstractC1377b.b(interfaceC1391p);
                        lVar = (Vf.l) interfaceC1391p;
                    } catch (C1385j e) {
                        e.f11526a = interfaceC1391p;
                        throw e;
                    }
                } else {
                    lVar = null;
                }
                J.b(inputStream, null);
                if (lVar != null) {
                    return new c(fqName, storageManager, module, lVar, aVarA);
                }
                throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + ourVersion + ", actual " + aVarA + ". Please update Kotlin");
            } finally {
            }
        }
    }

    @Override // Ef.K, Ef.AbstractC0813p
    public final String toString() {
        return "builtins package fragment for " + this.e + " from " + C2718b.j(this);
    }
}
