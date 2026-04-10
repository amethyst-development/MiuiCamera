package Tf;

import A.C0535a3;
import Bf.InterfaceC0748a;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0757j;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.N;
import Bf.P;
import Bf.T;
import Bf.d0;
import ag.C1199f;
import androidx.exifinterface.media.ExifInterface;
import java.util.Iterator;
import rg.AbstractC3250C;
import rg.o0;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class u {
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(InterfaceC0767u interfaceC0767u, int i10) {
        String strB;
        boolean z4 = (i10 & 1) != 0;
        boolean z7 = (i10 & 2) != 0;
        kotlin.jvm.internal.l.f(interfaceC0767u, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (z7) {
            if (interfaceC0767u instanceof InterfaceC0757j) {
                strB = "<init>";
            } else {
                strB = interfaceC0767u.getName().b();
                kotlin.jvm.internal.l.e(strB, "name.asString()");
            }
            sb2.append(strB);
        }
        sb2.append("(");
        P pB0 = interfaceC0767u.b0();
        if (pB0 != null) {
            AbstractC3250C type = pB0.getType();
            kotlin.jvm.internal.l.e(type, "it.type");
            sb2.append((n) Ag.a.x(type, z.f8679k, Ag.e.b));
        }
        Iterator<d0> it = interfaceC0767u.e().iterator();
        while (it.hasNext()) {
            AbstractC3250C type2 = it.next().getType();
            kotlin.jvm.internal.l.e(type2, "parameter.type");
            sb2.append((n) Ag.a.x(type2, z.f8679k, Ag.e.b));
        }
        sb2.append(")");
        if (z4) {
            if (interfaceC0767u instanceof InterfaceC0757j) {
                sb2.append(ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
            } else {
                AbstractC3250C returnType = interfaceC0767u.getReturnType();
                kotlin.jvm.internal.l.c(returnType);
                C1199f c1199f = yf.j.e;
                if (yf.j.D(returnType, m.a.d)) {
                    AbstractC3250C returnType2 = interfaceC0767u.getReturnType();
                    kotlin.jvm.internal.l.c(returnType2);
                    if (o0.f(returnType2) || (interfaceC0767u instanceof N)) {
                    }
                }
                AbstractC3250C returnType3 = interfaceC0767u.getReturnType();
                kotlin.jvm.internal.l.c(returnType3);
                sb2.append((n) Ag.a.x(returnType3, z.f8679k, Ag.e.b));
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static final String b(InterfaceC0748a interfaceC0748a) {
        kotlin.jvm.internal.l.f(interfaceC0748a, "<this>");
        if (dg.i.o(interfaceC0748a)) {
            return null;
        }
        InterfaceC0758k interfaceC0758kD = interfaceC0748a.d();
        InterfaceC0752e interfaceC0752e = interfaceC0758kD instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0758kD : null;
        if (interfaceC0752e == null || interfaceC0752e.getName().b) {
            return null;
        }
        InterfaceC0748a interfaceC0748aA = interfaceC0748a.a();
        T t10 = interfaceC0748aA instanceof T ? (T) interfaceC0748aA : null;
        if (t10 == null) {
            return null;
        }
        return C0535a3.D(interfaceC0752e, a(t10, 3));
    }
}
