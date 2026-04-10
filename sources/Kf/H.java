package Kf;

import ag.C1199f;
import ig.EnumC2777c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f4427a;
    public static final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f4428c;
    public static final LinkedHashMap d;
    public static final Set<C1199f> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Set<String> f4429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a.C0066a f4430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f4431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final LinkedHashMap f4432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ArrayList f4433j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final LinkedHashMap f4434k;

    public static final class a {

        /* JADX INFO: renamed from: Kf.H$a$a, reason: collision with other inner class name */
        public static final class C0066a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final C1199f f4435a;
            public final String b;

            public C0066a(C1199f c1199f, String signature) {
                kotlin.jvm.internal.l.f(signature, "signature");
                this.f4435a = c1199f;
                this.b = signature;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0066a)) {
                    return false;
                }
                C0066a c0066a = (C0066a) obj;
                return kotlin.jvm.internal.l.a(this.f4435a, c0066a.f4435a) && kotlin.jvm.internal.l.a(this.b, c0066a.b);
            }

            public final int hashCode() {
                return this.b.hashCode() + (this.f4435a.hashCode() * 31);
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("NameAndSignature(name=");
                sb2.append(this.f4435a);
                sb2.append(", signature=");
                return androidx.appcompat.widget.a.h(sb2, this.b, ')');
            }
        }

        public static final C0066a a(String internalName, String str, String str2, String str3) {
            ArrayList arrayList = H.f4427a;
            C1199f c1199fF = C1199f.f(str);
            String jvmDescriptor = str + '(' + str2 + ')' + str3;
            kotlin.jvm.internal.l.f(internalName, "internalName");
            kotlin.jvm.internal.l.f(jvmDescriptor, "jvmDescriptor");
            return new C0066a(c1199fF, internalName + NameUtil.PERIOD + jvmDescriptor);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4436a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f4437c;
        public static final /* synthetic */ b[] d;

        static {
            b bVar = new b("ONE_COLLECTION_PARAMETER", 0);
            f4436a = bVar;
            b bVar2 = new b("OBJECT_PARAMETER_NON_GENERIC", 1);
            b = bVar2;
            b bVar3 = new b("OBJECT_PARAMETER_GENERIC", 2);
            f4437c = bVar3;
            d = new b[]{bVar, bVar2, bVar3};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) d.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {
        public static final c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f4438c;
        public static final c d;
        public static final a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ c[] f4439f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f4440a;

        public static final class a extends c {
        }

        static {
            c cVar = new c("NULL", 0, null);
            b = cVar;
            c cVar2 = new c("INDEX", 1, -1);
            f4438c = cVar2;
            c cVar3 = new c("FALSE", 2, Boolean.FALSE);
            d = cVar3;
            a aVar = new a("MAP_GET_OR_DEFAULT", 3, null);
            e = aVar;
            f4439f = new c[]{cVar, cVar2, cVar3, aVar};
        }

        public c(String str, int i10, Object obj) {
            this.f4440a = obj;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f4439f.clone();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v30, resolved type: A */
    /* JADX DEBUG: Multi-variable search result rejected for r3v32, resolved type: B */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Object, java.util.Map] */
    static {
        Set<String> setV = Xe.k.V(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(Xe.m.y(setV, 10));
        for (String str : setV) {
            String strC = EnumC2777c.BOOLEAN.c();
            kotlin.jvm.internal.l.e(strC, "BOOLEAN.desc");
            arrayList.add(a.a("java/util/Collection", str, "Ljava/util/Collection;", strC));
        }
        f4427a = arrayList;
        ArrayList arrayList2 = new ArrayList(Xe.m.y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a.C0066a) it.next()).b);
        }
        b = arrayList2;
        ArrayList arrayList3 = f4427a;
        ArrayList arrayList4 = new ArrayList(Xe.m.y(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((a.C0066a) it2.next()).f4435a.b());
        }
        String strConcat = "java/util/".concat("Collection");
        EnumC2777c enumC2777c = EnumC2777c.BOOLEAN;
        String strC2 = enumC2777c.c();
        kotlin.jvm.internal.l.e(strC2, "BOOLEAN.desc");
        a.C0066a c0066aA = a.a(strConcat, "contains", "Ljava/lang/Object;", strC2);
        c cVar = c.d;
        We.j jVar = new We.j(c0066aA, cVar);
        String strConcat2 = "java/util/".concat("Collection");
        String strC3 = enumC2777c.c();
        kotlin.jvm.internal.l.e(strC3, "BOOLEAN.desc");
        We.j jVar2 = new We.j(a.a(strConcat2, "remove", "Ljava/lang/Object;", strC3), cVar);
        String strConcat3 = "java/util/".concat("Map");
        String strC4 = enumC2777c.c();
        kotlin.jvm.internal.l.e(strC4, "BOOLEAN.desc");
        We.j jVar3 = new We.j(a.a(strConcat3, "containsKey", "Ljava/lang/Object;", strC4), cVar);
        String strConcat4 = "java/util/".concat("Map");
        String strC5 = enumC2777c.c();
        kotlin.jvm.internal.l.e(strC5, "BOOLEAN.desc");
        We.j jVar4 = new We.j(a.a(strConcat4, "containsValue", "Ljava/lang/Object;", strC5), cVar);
        String strConcat5 = "java/util/".concat("Map");
        String strC6 = enumC2777c.c();
        kotlin.jvm.internal.l.e(strC6, "BOOLEAN.desc");
        We.j jVar5 = new We.j(a.a(strConcat5, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strC6), cVar);
        We.j jVar6 = new We.j(a.a("java/util/".concat("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), c.e);
        a.C0066a c0066aA2 = a.a("java/util/".concat("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        c cVar2 = c.b;
        We.j jVar7 = new We.j(c0066aA2, cVar2);
        We.j jVar8 = new We.j(a.a("java/util/".concat("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), cVar2);
        String strConcat6 = "java/util/".concat("List");
        EnumC2777c enumC2777c2 = EnumC2777c.INT;
        String strC7 = enumC2777c2.c();
        kotlin.jvm.internal.l.e(strC7, "INT.desc");
        a.C0066a c0066aA3 = a.a(strConcat6, "indexOf", "Ljava/lang/Object;", strC7);
        c cVar3 = c.f4438c;
        We.j jVar9 = new We.j(c0066aA3, cVar3);
        String strConcat7 = "java/util/".concat("List");
        String strC8 = enumC2777c2.c();
        kotlin.jvm.internal.l.e(strC8, "INT.desc");
        Map mapL = Xe.G.L(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, new We.j(a.a(strConcat7, "lastIndexOf", "Ljava/lang/Object;", strC8), cVar3));
        f4428c = mapL;
        LinkedHashMap linkedHashMap = new LinkedHashMap(Xe.F.H(mapL.size()));
        for (Map.Entry entry : mapL.entrySet()) {
            linkedHashMap.put(((a.C0066a) entry.getKey()).b, entry.getValue());
        }
        d = linkedHashMap;
        LinkedHashSet linkedHashSetB = Xe.I.B(f4428c.keySet(), f4427a);
        ArrayList arrayList5 = new ArrayList(Xe.m.y(linkedHashSetB, 10));
        Iterator it3 = linkedHashSetB.iterator();
        while (it3.hasNext()) {
            arrayList5.add(((a.C0066a) it3.next()).f4435a);
        }
        e = Xe.u.w0(arrayList5);
        ArrayList arrayList6 = new ArrayList(Xe.m.y(linkedHashSetB, 10));
        Iterator it4 = linkedHashSetB.iterator();
        while (it4.hasNext()) {
            arrayList6.add(((a.C0066a) it4.next()).b);
        }
        f4429f = Xe.u.w0(arrayList6);
        EnumC2777c enumC2777c3 = EnumC2777c.INT;
        String strC9 = enumC2777c3.c();
        kotlin.jvm.internal.l.e(strC9, "INT.desc");
        a.C0066a c0066aA4 = a.a("java/util/List", "removeAt", strC9, "Ljava/lang/Object;");
        f4430g = c0066aA4;
        String strConcat8 = "java/lang/".concat("Number");
        String strC10 = EnumC2777c.BYTE.c();
        kotlin.jvm.internal.l.e(strC10, "BYTE.desc");
        We.j jVar10 = new We.j(a.a(strConcat8, "toByte", "", strC10), C1199f.f("byteValue"));
        String strConcat9 = "java/lang/".concat("Number");
        String strC11 = EnumC2777c.SHORT.c();
        kotlin.jvm.internal.l.e(strC11, "SHORT.desc");
        We.j jVar11 = new We.j(a.a(strConcat9, "toShort", "", strC11), C1199f.f("shortValue"));
        String strConcat10 = "java/lang/".concat("Number");
        String strC12 = enumC2777c3.c();
        kotlin.jvm.internal.l.e(strC12, "INT.desc");
        We.j jVar12 = new We.j(a.a(strConcat10, "toInt", "", strC12), C1199f.f("intValue"));
        String strConcat11 = "java/lang/".concat("Number");
        String strC13 = EnumC2777c.LONG.c();
        kotlin.jvm.internal.l.e(strC13, "LONG.desc");
        We.j jVar13 = new We.j(a.a(strConcat11, "toLong", "", strC13), C1199f.f("longValue"));
        String strConcat12 = "java/lang/".concat("Number");
        String strC14 = EnumC2777c.FLOAT.c();
        kotlin.jvm.internal.l.e(strC14, "FLOAT.desc");
        We.j jVar14 = new We.j(a.a(strConcat12, "toFloat", "", strC14), C1199f.f("floatValue"));
        String strConcat13 = "java/lang/".concat("Number");
        String strC15 = EnumC2777c.DOUBLE.c();
        kotlin.jvm.internal.l.e(strC15, "DOUBLE.desc");
        We.j jVar15 = new We.j(a.a(strConcat13, "toDouble", "", strC15), C1199f.f("doubleValue"));
        We.j jVar16 = new We.j(c0066aA4, C1199f.f("remove"));
        String strConcat14 = "java/lang/".concat("CharSequence");
        String strC16 = enumC2777c3.c();
        kotlin.jvm.internal.l.e(strC16, "INT.desc");
        String strC17 = EnumC2777c.CHAR.c();
        kotlin.jvm.internal.l.e(strC17, "CHAR.desc");
        Map mapL2 = Xe.G.L(jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, new We.j(a.a(strConcat14, "get", strC16, strC17), C1199f.f("charAt")));
        f4431h = mapL2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(Xe.F.H(mapL2.size()));
        for (Map.Entry entry2 : mapL2.entrySet()) {
            linkedHashMap2.put(((a.C0066a) entry2.getKey()).b, entry2.getValue());
        }
        f4432i = linkedHashMap2;
        Set setKeySet = f4431h.keySet();
        ArrayList arrayList7 = new ArrayList(Xe.m.y(setKeySet, 10));
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            arrayList7.add(((a.C0066a) it5.next()).f4435a);
        }
        f4433j = arrayList7;
        Set<Map.Entry> setEntrySet = f4431h.entrySet();
        ArrayList<We.j> arrayList8 = new ArrayList(Xe.m.y(setEntrySet, 10));
        for (Map.Entry entry3 : setEntrySet) {
            arrayList8.add(new We.j(((a.C0066a) entry3.getKey()).f4435a, entry3.getValue()));
        }
        int iH = Xe.F.H(Xe.m.y(arrayList8, 10));
        if (iH < 16) {
            iH = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iH);
        for (We.j jVar17 : arrayList8) {
            linkedHashMap3.put((C1199f) jVar17.b, (C1199f) jVar17.f9910a);
        }
        f4434k = linkedHashMap3;
    }
}
