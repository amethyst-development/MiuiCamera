package Zf;

import A.C0644w3;
import A.N2;
import A.W;
import Xe.m;
import Xe.u;
import androidx.exifinterface.media.ExifInterface;
import com.xiaomi.onetrack.api.am;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.apache.xmlbeans.impl.schema.SoapEncSchemaTypeSystem;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10607a = u.a0(m.A('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
    public static final LinkedHashMap b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listA = m.A("Boolean", "Z", "Char", "C", "Byte", am.f19820a, "Short", ExifInterface.LATITUDE_SOUTH, "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iK = Ae.b.k(0, listA.size() - 1, 2);
        if (iK >= 0) {
            int i10 = 0;
            while (true) {
                StringBuilder sb2 = new StringBuilder();
                String str = f10607a;
                sb2.append(str);
                sb2.append('/');
                sb2.append((String) listA.get(i10));
                int i11 = i10 + 1;
                linkedHashMap.put(sb2.toString(), listA.get(i11));
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append('/');
                linkedHashMap.put(W.h(sb3, (String) listA.get(i10), SoapEncSchemaTypeSystem.SOAP_ARRAY), "[" + ((String) listA.get(i11)));
                if (i10 == iK) {
                    break;
                } else {
                    i10 += 2;
                }
            }
        }
        linkedHashMap.put(f10607a + "/Unit", ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
        a(linkedHashMap, "Any", "java/lang/Object");
        a(linkedHashMap, "Nothing", "java/lang/Void");
        a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : m.A("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : m.A("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            a(linkedHashMap, N2.g("collections/", str3), "java/util/" + str3);
            a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i12 = 0; i12 < 23; i12++) {
            String strI = C0644w3.i("Function", i12);
            StringBuilder sb4 = new StringBuilder();
            String str4 = f10607a;
            sb4.append(str4);
            sb4.append("/jvm/functions/Function");
            sb4.append(i12);
            a(linkedHashMap, strI, sb4.toString());
            a(linkedHashMap, "reflect/KFunction" + i12, str4 + "/reflect/KFunction");
        }
        for (String str5 : m.A("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            a(linkedHashMap, androidx.concurrent.futures.a.g(str5, ".Companion"), C0644w3.l(new StringBuilder(), f10607a, "/jvm/internal/", str5, "CompanionObject"));
        }
        b = linkedHashMap;
    }

    public static final void a(LinkedHashMap linkedHashMap, String str, String str2) {
        linkedHashMap.put(f10607a + '/' + str, "L" + str2 + ';');
    }

    public static final String b(String classId) {
        l.f(classId, "classId");
        String str = (String) b.get(classId);
        if (str != null) {
            return str;
        }
        return "L" + Cg.m.M(classId, NameUtil.PERIOD, '$') + ';';
    }
}
