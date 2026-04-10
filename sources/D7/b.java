package D7;

import A.Q;
import A3.C0671c2;
import A3.H2;
import D7.g;
import D7.i;
import L7.a;
import We.s;
import android.app.Application;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;
import z9.C3766a;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static S7.a f1878c;
    public static volatile g e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile C3766a.b f1879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile a f1880g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ti.b f1877a = new Ti.b();
    public static final CopyOnWriteArraySet<d> b = new CopyOnWriteArraySet<>();
    public static final AtomicBoolean d = new AtomicBoolean();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Application f1881a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f1882c;

        public a(Application application, String packageName, boolean z4) {
            l.f(packageName, "packageName");
            this.f1881a = application;
            this.b = packageName;
            this.f1882c = z4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.a(this.f1881a, aVar.f1881a) && l.a(this.b, aVar.b) && this.f1882c == aVar.f1882c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v2, types: [int] */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4 */
        public final int hashCode() {
            int iB = H2.b(this.f1881a.hashCode() * 31, 31, this.b);
            boolean z4 = this.f1882c;
            ?? r32 = z4;
            if (z4) {
                r32 = 1;
            }
            return iB + r32;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CloudConfigParam(context=");
            sb2.append(this.f1881a);
            sb2.append(", packageName=");
            sb2.append(this.b);
            sb2.append(", isDebug=");
            return Q.g(sb2, this.f1882c, ')');
        }
    }

    /* JADX INFO: renamed from: D7.b$b, reason: collision with other inner class name */
    public static final class C0019b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1883a;
        public final boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C3766a.C0461a f1884c;

        /* JADX INFO: renamed from: D7.b$b$a */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f1885a;
            public boolean b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public C3766a.C0461a f1886c;
        }

        public C0019b(String str, boolean z4, C3766a.C0461a c0461a) {
            this.f1883a = str;
            this.b = z4;
            this.f1884c = c0461a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0019b)) {
                return false;
            }
            C0019b c0019b = (C0019b) obj;
            return l.a(this.f1883a, c0019b.f1883a) && this.b == c0019b.b && l.a(this.f1884c, c0019b.f1884c) && l.a(null, null) && l.a(null, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public final int hashCode() {
            int iHashCode = this.f1883a.hashCode() * 31;
            boolean z4 = this.b;
            ?? r12 = z4;
            if (z4) {
                r12 = 1;
            }
            int i10 = (iHashCode + r12) * 31;
            C3766a.C0461a c0461a = this.f1884c;
            return (i10 + (c0461a == null ? 0 : c0461a.hashCode())) * 961;
        }

        public final String toString() {
            return "Options(packageName=" + this.f1883a + ", debug=" + this.b + ", logger=" + this.f1884c + ", pushReceiver=null, databaseDaoCallback=null)";
        }
    }

    public static Object a(Class cls, String module, String str) {
        l.f(module, "module");
        if (e == null) {
            f1877a.b(5, "get error, call initialize first");
        }
        g gVar = e;
        if (gVar != null) {
            return gVar.a(cls, module, str, true);
        }
        return null;
    }

    public static final void b(String str) {
        g gVar = e;
        if (gVar != null) {
            S7.a aVar = G7.g.f3076a;
            H7.b bVar = G7.g.b;
            bVar.getClass();
            Map<a.C0067a, String> mapSnapshot = bVar.f3322c.f4800a.snapshot();
            l.e(mapSnapshot, "lruCache.snapshot()");
            Set<a.C0067a> setKeySet = mapSnapshot.keySet();
            ArrayList<a.C0067a> arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                if (l.a(((a.C0067a) obj).f4801a, str)) {
                    arrayList.add(obj);
                }
            }
            for (a.C0067a key : arrayList) {
                L7.a aVar2 = bVar.f3322c;
                aVar2.getClass();
                l.f(key, "key");
                aVar2.f4800a.remove(key);
            }
            ConcurrentHashMap<a.C0067a, Object> concurrentHashMap = G7.g.f3077c;
            synchronized (concurrentHashMap) {
                try {
                    Iterator<Map.Entry<a.C0067a, Object>> it = concurrentHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<a.C0067a, Object> next = it.next();
                        l.e(next, "iterator.next()");
                        if (l.a(next.getKey().f4801a, str)) {
                            it.remove();
                        }
                    }
                    s sVar = s.f9920a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            g.a aVarB = gVar.b();
            aVarB.getClass();
            aVarB.b.remove(str);
            g.a aVarB2 = gVar.b();
            aVarB2.getClass();
            aVarB2.f1891a.put(str, g.b.c.f1897c);
        }
    }

    public static void c(String module, final e eVar, int i10) {
        if ((i10 & 2) != 0) {
            eVar = null;
        }
        l.f(module, "module");
        if (e == null) {
            f1877a.b(5, "request error, call initialize first");
            if (eVar != null) {
                eVar.onRequestResult(new i<>(new i.a(new M7.e())));
                return;
            }
            return;
        }
        g gVar = e;
        l.c(gVar);
        e eVar2 = new e() { // from class: D7.a
            @Override // D7.e
            public final void onRequestResult(i iVar) {
                e eVar3 = eVar;
                if (iVar.a()) {
                    Object obj = iVar.a() ? iVar.f1905a : null;
                    l.c(obj);
                    G7.i iVar2 = (G7.i) obj;
                    C3766a.b bVar = b.f1879f;
                    if (bVar != null) {
                        bVar.a(iVar2.f3080a, C0671c2.F(iVar2));
                    }
                }
                if (eVar3 != null) {
                    eVar3.onRequestResult(iVar);
                }
            }
        };
        if (TextUtils.isEmpty(module)) {
            eVar2.onRequestResult(new i(new i.a(new IllegalArgumentException("module is empty"))));
            return;
        }
        g.a aVarB = gVar.b();
        aVarB.getClass();
        g.b bVar = aVarB.f1891a.get(module);
        g.b.c cVar = g.b.c.f1897c;
        if (bVar == null) {
            bVar = cVar;
        }
        if (bVar.equals(g.b.d.f1898c)) {
            gVar.b().a(module, eVar2);
            return;
        }
        if (bVar.equals(g.b.C0021b.f1896c)) {
            g.a aVarB2 = gVar.b();
            aVarB2.getClass();
            eVar2.onRequestResult(new i(aVarB2.f1892c.get(module)));
        } else {
            if (bVar.equals(cVar) ? true : bVar.equals(g.b.a.f1895c)) {
                gVar.b().b(module, g.b.d.f1898c);
                gVar.b().a(module, eVar2);
                ((ExecutorService) W7.b.b.getValue()).execute(new g.c(gVar.b(), gVar.f1890a, module, false));
            }
        }
    }

    public static final Object d(String str, String str2, boolean z4) throws M7.b {
        if (e == null) {
            f1877a.b(5, "get error, call initialize first");
        }
        g gVar = e;
        if (gVar == null) {
            return null;
        }
        Looper looper = X7.d.f10094a;
        if (l.a(Thread.currentThread(), X7.d.f10094a.getThread())) {
            throw new M7.b("Only the IO thread that call safeGet()");
        }
        Object objA = gVar.a(String.class, str, str2, z4);
        if (objA != null) {
            return objA;
        }
        gVar.c(str, false, false);
        return gVar.a(String.class, str, str2, z4);
    }
}
