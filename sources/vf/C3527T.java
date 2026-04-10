package vf;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0767u;
import Bf.d0;
import ag.C1199f;
import cg.AbstractC1455c;
import cg.C1456d;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: vf.T, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3527T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1456d f29500a = AbstractC1455c.f11844a;

    /* JADX INFO: renamed from: vf.T$a */
    public static final class a extends Lambda implements lf.l<d0, CharSequence> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f29501a = new a(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final CharSequence invoke(d0 d0Var) {
            C1456d c1456d = C3527T.f29500a;
            AbstractC3250C type = d0Var.getType();
            kotlin.jvm.internal.l.e(type, "it.type");
            return C3527T.d(type);
        }
    }

    public static void a(InterfaceC0749b interfaceC0749b, StringBuilder sb2) {
        Bf.P pG = X.g(interfaceC0749b);
        Bf.P pB0 = interfaceC0749b.b0();
        if (pG != null) {
            AbstractC3250C type = pG.getType();
            kotlin.jvm.internal.l.e(type, "receiver.type");
            sb2.append(d(type));
            sb2.append(".");
        }
        boolean z4 = (pG == null || pB0 == null) ? false : true;
        if (z4) {
            sb2.append("(");
        }
        if (pB0 != null) {
            AbstractC3250C type2 = pB0.getType();
            kotlin.jvm.internal.l.e(type2, "receiver.type");
            sb2.append(d(type2));
            sb2.append(".");
        }
        if (z4) {
            sb2.append(")");
        }
    }

    public static String b(InterfaceC0767u descriptor) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fun ");
        a(descriptor, sb2);
        C1199f name = descriptor.getName();
        kotlin.jvm.internal.l.e(name, "descriptor.name");
        sb2.append(f29500a.O(name, true));
        List<d0> listE = descriptor.e();
        kotlin.jvm.internal.l.e(listE, "descriptor.valueParameters");
        Xe.u.Y(listE, sb2, ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) != 0 ? "" : ")", -1, "...", (124 & 64) != 0 ? null : a.f29501a);
        sb2.append(": ");
        AbstractC3250C returnType = descriptor.getReturnType();
        kotlin.jvm.internal.l.c(returnType);
        sb2.append(d(returnType));
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static String c(Bf.M descriptor) {
        kotlin.jvm.internal.l.f(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(descriptor.w() ? "var " : "val ");
        a(descriptor, sb2);
        C1199f name = descriptor.getName();
        kotlin.jvm.internal.l.e(name, "descriptor.name");
        sb2.append(f29500a.O(name, true));
        sb2.append(": ");
        AbstractC3250C type = descriptor.getType();
        kotlin.jvm.internal.l.e(type, "descriptor.type");
        sb2.append(d(type));
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static String d(AbstractC3250C type) {
        kotlin.jvm.internal.l.f(type, "type");
        return f29500a.Y(type);
    }
}
