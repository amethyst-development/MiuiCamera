package vf;

import Bf.C0764q;
import Bf.InterfaceC0758k;
import Hf.C0873d;
import Yf.a;
import Zf.d;
import ag.C1199f;
import ag.C1200g;
import bg.AbstractC1383h;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kf.C2850a;
import pg.C3164d;
import vf.AbstractC3534d;

/* JADX INFO: renamed from: vf.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3535e {

    /* JADX INFO: renamed from: vf.e$a */
    public static final class a extends AbstractC3535e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Field f29521a;

        public a(Field field) {
            kotlin.jvm.internal.l.f(field, "field");
            this.f29521a = field;
        }

        @Override // vf.AbstractC3535e
        public final String a() {
            StringBuilder sb2 = new StringBuilder();
            Field field = this.f29521a;
            String name = field.getName();
            kotlin.jvm.internal.l.e(name, "field.name");
            sb2.append(Kf.A.a(name));
            sb2.append("()");
            Class<?> type = field.getType();
            kotlin.jvm.internal.l.e(type, "field.type");
            sb2.append(C0873d.b(type));
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: vf.e$b */
    public static final class b extends AbstractC3535e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f29522a;
        public final Method b;

        public b(Method getterMethod, Method method) {
            kotlin.jvm.internal.l.f(getterMethod, "getterMethod");
            this.f29522a = getterMethod;
            this.b = method;
        }

        @Override // vf.AbstractC3535e
        public final String a() {
            return E2.x.b(this.f29522a);
        }
    }

    /* JADX INFO: renamed from: vf.e$c */
    public static final class c extends AbstractC3535e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Bf.M f29523a;
        public final Vf.m b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a.c f29524c;
        public final Xf.c d;
        public final Xf.g e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f29525f;

        public c(Bf.M m4, Vf.m proto, a.c cVar, Xf.c nameResolver, Xf.g typeTable) {
            String string;
            Tf.m mVar;
            String string2;
            kotlin.jvm.internal.l.f(proto, "proto");
            kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
            kotlin.jvm.internal.l.f(typeTable, "typeTable");
            this.f29523a = m4;
            this.b = proto;
            this.f29524c = cVar;
            this.d = nameResolver;
            this.e = typeTable;
            if ((cVar.b & 4) == 4) {
                string2 = nameResolver.getString(cVar.e.f10350c).concat(nameResolver.getString(cVar.e.d));
            } else {
                d.a aVarB = Zf.h.b(proto, nameResolver, typeTable, true);
                if (aVarB == null) {
                    throw new C2850a("No field signature for property: " + m4);
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Kf.A.a(aVarB.f10609a));
                InterfaceC0758k interfaceC0758kD = m4.d();
                kotlin.jvm.internal.l.e(interfaceC0758kD, "descriptor.containingDeclaration");
                if (kotlin.jvm.internal.l.a(m4.getVisibility(), C0764q.d) && (interfaceC0758kD instanceof C3164d)) {
                    AbstractC1383h.e<Vf.b, Integer> classModuleName = Yf.a.f10335i;
                    kotlin.jvm.internal.l.e(classModuleName, "classModuleName");
                    Integer num = (Integer) Xf.e.a(((C3164d) interfaceC0758kD).e, classModuleName);
                    String string3 = num != null ? nameResolver.getString(num.intValue()) : "main";
                    Cg.g gVar = C1200g.f10870a;
                    gVar.getClass();
                    String strReplaceAll = gVar.f1797a.matcher(string3).replaceAll("_");
                    kotlin.jvm.internal.l.e(strReplaceAll, "replaceAll(...)");
                    string = "$".concat(strReplaceAll);
                } else if (!kotlin.jvm.internal.l.a(m4.getVisibility(), C0764q.f1228a) || !(interfaceC0758kD instanceof Bf.E) || (mVar = ((pg.n) m4).f27560c0) == null || mVar.b == null) {
                    string = "";
                } else {
                    StringBuilder sb3 = new StringBuilder("$");
                    String strE = mVar.f8662a.e();
                    kotlin.jvm.internal.l.e(strE, "className.internalName");
                    sb3.append(C1199f.f(Cg.p.k0('/', strE, strE)).b());
                    string = sb3.toString();
                }
                sb2.append(string);
                sb2.append("()");
                sb2.append(aVarB.b);
                string2 = sb2.toString();
            }
            this.f29525f = string2;
        }

        @Override // vf.AbstractC3535e
        public final String a() {
            return this.f29525f;
        }
    }

    /* JADX INFO: renamed from: vf.e$d */
    public static final class d extends AbstractC3535e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC3534d.e f29526a;
        public final AbstractC3534d.e b;

        public d(AbstractC3534d.e eVar, AbstractC3534d.e eVar2) {
            this.f29526a = eVar;
            this.b = eVar2;
        }

        @Override // vf.AbstractC3535e
        public final String a() {
            return this.f29526a.b;
        }
    }

    public abstract String a();
}
