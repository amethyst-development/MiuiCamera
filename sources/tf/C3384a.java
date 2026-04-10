package tf;

import Bf.InterfaceC0755h;
import Bf.Z;
import We.h;
import Xe.m;
import java.util.ArrayList;
import java.util.List;
import kf.C2850a;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.P;
import rg.Y;
import rg.a0;
import rg.g0;
import rg.h0;
import sf.C3345q;
import sf.EnumC3346r;
import sf.InterfaceC3332d;
import vf.C3521M;
import vf.InterfaceC3544n;

/* JADX INFO: renamed from: tf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3384a {

    /* JADX INFO: renamed from: tf.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0404a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28540a;

        static {
            int[] iArr = new int[EnumC3346r.values().length];
            try {
                EnumC3346r enumC3346r = EnumC3346r.f28343a;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EnumC3346r enumC3346r2 = EnumC3346r.f28343a;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EnumC3346r enumC3346r3 = EnumC3346r.f28343a;
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f28540a = iArr;
        }
    }

    public static final C3521M a(InterfaceC3332d interfaceC3332d, List arguments, boolean z4, List annotations) {
        InterfaceC0755h descriptor;
        Y y10;
        g0 p10;
        l.f(interfaceC3332d, "<this>");
        l.f(arguments, "arguments");
        l.f(annotations, "annotations");
        InterfaceC3544n interfaceC3544n = interfaceC3332d instanceof InterfaceC3544n ? (InterfaceC3544n) interfaceC3332d : null;
        if (interfaceC3544n == null || (descriptor = interfaceC3544n.getDescriptor()) == null) {
            throw new C2850a("Cannot create type for an unsupported classifier: " + interfaceC3332d + " (" + interfaceC3332d.getClass() + ')');
        }
        a0 a0VarI = descriptor.i();
        l.e(a0VarI, "descriptor.typeConstructor");
        List<Z> parameters = a0VarI.getParameters();
        l.e(parameters, "typeConstructor.parameters");
        if (parameters.size() != arguments.size()) {
            throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
        }
        if (annotations.isEmpty()) {
            Y.b.getClass();
            y10 = Y.f27991c;
        } else {
            Y.b.getClass();
            y10 = Y.f27991c;
        }
        List<Z> parameters2 = a0VarI.getParameters();
        l.e(parameters2, "typeConstructor.parameters");
        List list = arguments;
        ArrayList arrayList = new ArrayList(m.y(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                m.E();
                throw null;
            }
            C3345q c3345q = (C3345q) obj;
            C3521M c3521m = c3345q.b;
            AbstractC3250C abstractC3250C = c3521m != null ? c3521m.f29489a : null;
            EnumC3346r enumC3346r = c3345q.f28341a;
            int i12 = enumC3346r == null ? -1 : C0404a.f28540a[enumC3346r.ordinal()];
            if (i12 == -1) {
                Z z7 = parameters2.get(i10);
                l.e(z7, "parameters[index]");
                p10 = new P(z7);
            } else if (i12 == 1) {
                l.c(abstractC3250C);
                p10 = new h0(1, abstractC3250C);
            } else if (i12 == 2) {
                l.c(abstractC3250C);
                p10 = new h0(2, abstractC3250C);
            } else {
                if (i12 != 3) {
                    throw new h();
                }
                l.c(abstractC3250C);
                p10 = new h0(3, abstractC3250C);
            }
            arrayList.add(p10);
            i10 = i11;
        }
        return new C3521M(C3251D.e(y10, a0VarI, arrayList, z4, null), null);
    }
}
