package G7;

import D7.b;
import D7.c;
import L7.a;
import P8.y;
import We.n;
import android.app.Application;
import android.content.Context;
import androidx.annotation.RestrictTo;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S7.a f3076a = D7.b.f1878c;
    public static final H7.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap<a.C0067a, Object> f3077c;
    public static final y d;
    public static Boolean e;

    static {
        b.a aVar = D7.b.f1880g;
        l.c(aVar);
        Application application = aVar.f1881a;
        S7.a aVar2 = D7.b.f1878c;
        H7.b bVar = H7.b.e;
        if (bVar == null) {
            Context applicationContext = application.getApplicationContext();
            l.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            bVar = new H7.b((Application) applicationContext, aVar2);
            H7.b.e = bVar;
        }
        b = bVar;
        f3077c = new ConcurrentHashMap<>();
        d = new y(new y.a());
    }

    public static Object a(Class cls, String module, String str) {
        l.f(module, "module");
        boolean zEquals = cls.equals(String.class);
        H7.b bVar = b;
        if (zEquals) {
            bVar.getClass();
            a.C0067a c0067a = new a.C0067a(module, str);
            L7.a aVar = bVar.f3322c;
            aVar.getClass();
            return aVar.f4800a.get(c0067a);
        }
        try {
            bVar.getClass();
            a.C0067a c0067a2 = new a.C0067a(module, str);
            L7.a aVar2 = bVar.f3322c;
            aVar2.getClass();
            String str2 = aVar2.f4800a.get(c0067a2);
            if (str2 == null) {
                return null;
            }
            y yVar = d;
            yVar.getClass();
            return yVar.b(cls, Q8.c.f8026a, null).fromJson(str2);
        } catch (Exception e2) {
            S7.a aVar3 = f3076a;
            if (aVar3 == null) {
                return null;
            }
            aVar3.a("convert item[" + module + NameUtil.COLON + str + "] json error\n", 5, e2);
            return null;
        }
    }

    public static void b(String moduleKey, String itemKey, String content, boolean z4) {
        l.f(moduleKey, "moduleKey");
        l.f(itemKey, "itemKey");
        l.f(content, "content");
        String str = "pref_debug_mode_" + moduleKey + NameUtil.USCORE + itemKey;
        if (e == null) {
            e = Boolean.valueOf(c.a.f1888a.f1887a.getBoolean("pref_debug_mode", false));
        }
        Boolean bool = e;
        l.c(bool);
        if (bool.equals(Boolean.TRUE)) {
            if (z4) {
                content = c.a.f1888a.f1887a.getString(str, content);
                l.c(content);
            } else {
                c.a.f1888a.f1887a.edit().putString(str, content).apply();
            }
        }
        if (content.length() > 0) {
            H7.b bVar = b;
            bVar.getClass();
            a.C0067a c0067a = new a.C0067a(moduleKey, itemKey);
            L7.a aVar = bVar.f3322c;
            aVar.getClass();
            aVar.f4800a.put(c0067a, content);
        }
    }

    public static void c(I7.a... pendingUpdate) {
        l.f(pendingUpdate, "pendingUpdate");
        I7.a[] pendingUpdate2 = (I7.a[]) Arrays.copyOf(pendingUpdate, pendingUpdate.length);
        H7.b bVar = b;
        bVar.getClass();
        l.f(pendingUpdate2, "pendingUpdate");
        try {
            ArrayList arrayList = new ArrayList();
            for (I7.a aVar : pendingUpdate2) {
                if (l.a(aVar.f3732f, SessionDescription.SUPPORTED_SDP_VERSION)) {
                    arrayList.add(aVar);
                }
            }
            boolean zIsEmpty = arrayList.isEmpty();
            n nVar = bVar.d;
            if (!zIsEmpty) {
                K7.a aVar2 = (K7.a) nVar.getValue();
                I7.a[] aVarArr = (I7.a[]) arrayList.toArray(new I7.a[0]);
                I7.a[] rules = (I7.a[]) Arrays.copyOf(aVarArr, aVarArr.length);
                aVar2.getClass();
                l.f(rules, "rules");
                if (rules.length != 0) {
                    J7.a aVar3 = K7.a.f4256c;
                    if (aVar3 == null) {
                        aVar3 = (J7.a) aVar2.b.getValue();
                    }
                    if (K7.a.f4256c == null) {
                        K7.a.f4256c = aVar3;
                    }
                    for (I7.a aVar4 : rules) {
                        J7.a aVar5 = K7.a.f4256c;
                        l.c(aVar5);
                        aVar5.delete(aVar4.f3730a);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (I7.a aVar6 : pendingUpdate2) {
                if (l.a(aVar6.f3732f, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                    arrayList2.add(aVar6);
                }
            }
            K7.a aVar7 = (K7.a) nVar.getValue();
            I7.a[] aVarArr2 = (I7.a[]) arrayList2.toArray(new I7.a[0]);
            I7.a[] pendingInsert = (I7.a[]) Arrays.copyOf(aVarArr2, aVarArr2.length);
            aVar7.getClass();
            l.f(pendingInsert, "pendingInsert");
            J7.a aVar8 = K7.a.f4256c;
            if (aVar8 == null) {
                aVar8 = (J7.a) aVar7.b.getValue();
            }
            if (K7.a.f4256c == null) {
                K7.a.f4256c = aVar8;
            }
            J7.a aVar9 = K7.a.f4256c;
            l.c(aVar9);
            aVar9.c((I7.a[]) Arrays.copyOf(pendingInsert, pendingInsert.length));
        } catch (Exception e2) {
            S7.a aVar10 = bVar.b;
            if (aVar10 != null) {
                aVar10.a("[CacheManager::update] failed", 5, e2);
            }
        }
    }
}
