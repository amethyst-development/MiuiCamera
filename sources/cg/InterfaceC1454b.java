package cg;

import Bf.E;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import Bf.Z;
import P9.B;
import Xe.H;
import ag.C1197d;
import ag.C1199f;
import java.util.ArrayList;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: cg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC1454b {

    /* JADX INFO: renamed from: cg.b$a */
    public static final class a implements InterfaceC1454b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f11841a = new a();

        @Override // cg.InterfaceC1454b
        public final String a(InterfaceC0755h interfaceC0755h, C1456d c1456d) {
            if (interfaceC0755h instanceof Z) {
                C1199f name = ((Z) interfaceC0755h).getName();
                kotlin.jvm.internal.l.e(name, "classifier.name");
                return c1456d.O(name, false);
            }
            C1197d c1197dG = dg.i.g(interfaceC0755h);
            kotlin.jvm.internal.l.e(c1197dG, "getFqName(classifier)");
            return c1456d.o(B.j(c1197dG.e()));
        }
    }

    /* JADX INFO: renamed from: cg.b$b, reason: collision with other inner class name */
    public static final class C0198b implements InterfaceC1454b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0198b f11842a = new C0198b();

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:12:? */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [Bf.h] */
        /* JADX WARN: Type inference failed for: r1v1, types: [Bf.k] */
        /* JADX WARN: Type inference failed for: r1v2, types: [Bf.k] */
        @Override // cg.InterfaceC1454b
        public final String a(InterfaceC0755h interfaceC0755h, C1456d c1456d) {
            if (interfaceC0755h instanceof Z) {
                C1199f name = ((Z) interfaceC0755h).getName();
                kotlin.jvm.internal.l.e(name, "classifier.name");
                return c1456d.O(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(interfaceC0755h.getName());
                interfaceC0755h = interfaceC0755h.d();
            } while (interfaceC0755h instanceof InterfaceC0752e);
            return B.j(new H(arrayList));
        }
    }

    /* JADX INFO: renamed from: cg.b$c */
    public static final class c implements InterfaceC1454b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f11843a = new c();

        public static String b(InterfaceC0755h interfaceC0755h) {
            String strJ;
            C1199f name = interfaceC0755h.getName();
            kotlin.jvm.internal.l.e(name, "descriptor.name");
            String strI = B.i(name);
            if (interfaceC0755h instanceof Z) {
                return strI;
            }
            InterfaceC0758k interfaceC0758kD = interfaceC0755h.d();
            kotlin.jvm.internal.l.e(interfaceC0758kD, "descriptor.containingDeclaration");
            if (interfaceC0758kD instanceof InterfaceC0752e) {
                strJ = b((InterfaceC0755h) interfaceC0758kD);
            } else if (interfaceC0758kD instanceof E) {
                C1197d c1197dI = ((E) interfaceC0758kD).c().i();
                kotlin.jvm.internal.l.e(c1197dI, "descriptor.fqName.toUnsafe()");
                strJ = B.j(c1197dI.e());
            } else {
                strJ = null;
            }
            if (strJ == null || strJ.equals("")) {
                return strI;
            }
            return strJ + NameUtil.PERIOD + strI;
        }

        @Override // cg.InterfaceC1454b
        public final String a(InterfaceC0755h interfaceC0755h, C1456d c1456d) {
            return b(interfaceC0755h);
        }
    }

    String a(InterfaceC0755h interfaceC0755h, C1456d c1456d);
}
