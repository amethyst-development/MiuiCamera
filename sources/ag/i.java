package ag;

import Xe.F;
import Xe.I;
import Xe.m;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.jam.xml.JamXmlElements;
import org.apache.xmlbeans.impl.schema.SoapEncSchemaTypeSystem;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1196c f10875a;
    public static final C1196c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C1196c f10876c;
    public static final C1196c d;
    public static final C1196c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1196c f10877f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C1196c f10878g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1195b f10879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C1195b f10880i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C1195b f10881j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C1195b f10882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C1195b f10883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C1195b f10884m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C1195b f10885n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Set<C1195b> f10886o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Set<C1195b> f10887p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C1195b f10888q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C1195b f10889r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C1195b f10890s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C1195b f10891t;

    static {
        C1196c c1196c = new C1196c("kotlin");
        f10875a = c1196c;
        C1196c c1196cC = c1196c.c(C1199f.f("reflect"));
        b = c1196cC;
        C1196c c1196cC2 = c1196c.c(C1199f.f("collections"));
        f10876c = c1196cC2;
        C1196c c1196cC3 = c1196c.c(C1199f.f("ranges"));
        d = c1196cC3;
        c1196c.c(C1199f.f("jvm")).c(C1199f.f("internal"));
        C1196c c1196cC4 = c1196c.c(C1199f.f(JamXmlElements.ANNOTATION));
        e = c1196cC4;
        C1196c c1196cC5 = c1196c.c(C1199f.f("internal"));
        c1196cC5.c(C1199f.f("ir"));
        C1196c c1196cC6 = c1196c.c(C1199f.f("coroutines"));
        f10877f = c1196cC6;
        f10878g = c1196c.c(C1199f.f("enums"));
        Xe.k.V(new C1196c[]{c1196c, c1196cC2, c1196cC3, c1196cC4, c1196cC, c1196cC5, c1196cC6});
        j.a("Nothing");
        j.a("Unit");
        j.a("Any");
        j.a("Enum");
        j.a("Annotation");
        f10879h = j.a(SoapEncSchemaTypeSystem.SOAP_ARRAY);
        C1195b c1195bA = j.a("Boolean");
        C1195b c1195bA2 = j.a("Char");
        C1195b c1195bA3 = j.a("Byte");
        C1195b c1195bA4 = j.a("Short");
        C1195b c1195bA5 = j.a("Int");
        C1195b c1195bA6 = j.a("Long");
        C1195b c1195bA7 = j.a("Float");
        C1195b c1195bA8 = j.a("Double");
        f10880i = j.f(c1195bA3);
        f10881j = j.f(c1195bA4);
        f10882k = j.f(c1195bA5);
        f10883l = j.f(c1195bA6);
        j.a("CharSequence");
        f10884m = j.a("String");
        j.a("Throwable");
        j.a("Cloneable");
        j.e("KProperty");
        j.e("KMutableProperty");
        j.e("KProperty0");
        j.e("KMutableProperty0");
        j.e("KProperty1");
        j.e("KMutableProperty1");
        j.e("KProperty2");
        j.e("KMutableProperty2");
        f10885n = j.e("KFunction");
        j.e("KClass");
        j.e("KCallable");
        j.a("Comparable");
        j.a("Number");
        j.a("Function");
        Set<C1195b> setV = Xe.k.V(new C1195b[]{c1195bA, c1195bA2, c1195bA3, c1195bA4, c1195bA5, c1195bA6, c1195bA7, c1195bA8});
        f10886o = setV;
        int iH = F.H(m.y(setV, 10));
        if (iH < 16) {
            iH = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
        for (Object obj : setV) {
            C1199f c1199fI = ((C1195b) obj).i();
            l.e(c1199fI, "id.shortClassName");
            linkedHashMap.put(obj, j.d(c1199fI));
        }
        j.c(linkedHashMap);
        Set<C1195b> setV2 = Xe.k.V(new C1195b[]{f10880i, f10881j, f10882k, f10883l});
        f10887p = setV2;
        int iH2 = F.H(m.y(setV2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iH2 >= 16 ? iH2 : 16);
        for (Object obj2 : setV2) {
            C1199f c1199fI2 = ((C1195b) obj2).i();
            l.e(c1199fI2, "id.shortClassName");
            linkedHashMap2.put(obj2, j.d(c1199fI2));
        }
        j.c(linkedHashMap2);
        I.C(I.B(f10886o, f10887p), f10884m);
        C1196c c1196c2 = f10877f;
        C1199f c1199fF = C1199f.f("Continuation");
        if (c1196c2 == null) {
            C1195b.a(3);
            throw null;
        }
        C1196c.j(c1199fF);
        j.b("Iterator");
        j.b("Iterable");
        j.b("Collection");
        j.b("List");
        j.b("ListIterator");
        j.b("Set");
        C1195b c1195bB = j.b("Map");
        j.b("MutableIterator");
        j.b("CharIterator");
        j.b("MutableIterable");
        j.b("MutableCollection");
        f10888q = j.b("MutableList");
        j.b("MutableListIterator");
        f10889r = j.b("MutableSet");
        C1195b c1195bB2 = j.b("MutableMap");
        f10890s = c1195bB2;
        c1195bB.d(C1199f.f("Entry"));
        c1195bB2.d(C1199f.f("MutableEntry"));
        j.a("Result");
        C1196c c1196c3 = d;
        C1199f c1199fF2 = C1199f.f("IntRange");
        if (c1196c3 == null) {
            C1195b.a(3);
            throw null;
        }
        C1196c.j(c1199fF2);
        C1196c.j(C1199f.f("LongRange"));
        C1196c.j(C1199f.f("CharRange"));
        C1196c c1196c4 = e;
        C1199f c1199fF3 = C1199f.f("AnnotationRetention");
        if (c1196c4 == null) {
            C1195b.a(3);
            throw null;
        }
        C1196c.j(c1199fF3);
        C1196c.j(C1199f.f("AnnotationTarget"));
        f10891t = new C1195b(f10878g, C1199f.f("EnumEntries"));
    }
}
