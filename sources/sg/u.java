package sg;

import Bf.InterfaceC0758k;
import cg.AbstractC1455c;
import rg.a0;

/* JADX INFO: loaded from: classes6.dex */
public final class u {
    public static final String a(a0 a0Var) {
        StringBuilder sb2 = new StringBuilder();
        b("type: " + a0Var, sb2);
        b("hashCode: " + a0Var.hashCode(), sb2);
        b("javaClass: " + a0Var.getClass().getCanonicalName(), sb2);
        for (InterfaceC0758k interfaceC0758kC = a0Var.c(); interfaceC0758kC != null; interfaceC0758kC = interfaceC0758kC.d()) {
            b("fqName: ".concat(AbstractC1455c.f11844a.w(interfaceC0758kC)), sb2);
            b("javaClass: " + interfaceC0758kC.getClass().getCanonicalName(), sb2);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static final void b(String str, StringBuilder sb2) {
        kotlin.jvm.internal.l.f(str, "<this>");
        sb2.append(str);
        sb2.append('\n');
    }
}
