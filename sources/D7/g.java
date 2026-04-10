package D7;

import D7.b;
import D7.i;
import Eg.C0833f;
import Eg.F;
import L7.a;
import We.n;
import We.s;
import Xe.w;
import af.C1192i;
import af.C1193j;
import af.InterfaceC1188e;
import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Lambda;
import lf.l;
import lf.p;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G7.f f1890a;
    public final n b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ConcurrentHashMap<String, b> f1891a = new ConcurrentHashMap<>();
        public final ConcurrentHashMap<String, CopyOnWriteArrayList<e>> b = new ConcurrentHashMap<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ConcurrentHashMap<String, G7.i> f1892c = new ConcurrentHashMap<>();

        /* JADX INFO: renamed from: D7.g$a$a, reason: collision with other inner class name */
        public static final class C0020a extends Lambda implements l<String, CopyOnWriteArrayList<e>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0020a f1893a = new C0020a(1);

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.l
            public final CopyOnWriteArrayList<e> invoke(String str) {
                String it = str;
                kotlin.jvm.internal.l.f(it, "it");
                return new CopyOnWriteArrayList<>();
            }
        }

        public final void a(String module, e eVar) {
            kotlin.jvm.internal.l.f(module, "module");
            this.b.computeIfAbsent(module, new f(C0020a.f1893a, 0)).add(eVar);
        }

        public final void b(String module, b bVar) {
            kotlin.jvm.internal.l.f(module, "module");
            ConcurrentHashMap<String, b> concurrentHashMap = this.f1891a;
            b bVar2 = concurrentHashMap.get(module);
            StringBuilder sb2 = new StringBuilder("update request status, current: ");
            sb2.append(bVar2 != null ? Integer.valueOf(bVar2.f1894a) : null);
            sb2.append(", expectPrev: ");
            int i10 = bVar.b;
            sb2.append(i10);
            sb2.append(" status: ");
            sb2.append(bVar.f1894a);
            Log.i("CloudConfig", sb2.toString());
            if (bVar2 == null || (bVar2.f1894a & i10) != 0) {
                concurrentHashMap.put(module, bVar);
            }
        }
    }

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1894a;
        public final int b;

        public static final class a extends b {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final a f1895c = new a(8, 2);
        }

        /* JADX INFO: renamed from: D7.g$b$b, reason: collision with other inner class name */
        public static final class C0021b extends b {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final C0021b f1896c = new C0021b(4, 2);
        }

        public static final class c extends b {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final c f1897c = new c(1, 1);
        }

        public static final class d extends b {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final d f1898c = new d(2, 9);
        }

        public b(int i10, int i11) {
            this.f1894a = i10;
            this.b = i11;
        }
    }

    public static final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f1899a;
        public final G7.f b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f1900c;
        public final boolean d;

        public c(a requestCookieStore, G7.f dataManager, String module, boolean z4) {
            kotlin.jvm.internal.l.f(requestCookieStore, "requestCookieStore");
            kotlin.jvm.internal.l.f(dataManager, "dataManager");
            kotlin.jvm.internal.l.f(module, "module");
            this.f1899a = requestCookieStore;
            this.b = dataManager;
            this.f1900c = module;
            this.d = z4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            i<G7.i> iVarA = this.b.a(this.f1900c, true, this.d);
            synchronized ("CloudRequestTaskLock") {
                try {
                    a aVar = this.f1899a;
                    String module = this.f1900c;
                    aVar.getClass();
                    kotlin.jvm.internal.l.f(module, "module");
                    Iterable iterable = (CopyOnWriteArrayList) aVar.b.get(module);
                    if (iterable == null) {
                        iterable = w.f10168a;
                    }
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        ((e) it.next()).onRequestResult(iVarA);
                    }
                    a aVar2 = this.f1899a;
                    String module2 = this.f1900c;
                    aVar2.getClass();
                    kotlin.jvm.internal.l.f(module2, "module");
                    aVar2.b.remove(module2);
                    if (iVarA.a()) {
                        a aVar3 = this.f1899a;
                        String module3 = this.f1900c;
                        G7.i iVar = (G7.i) (iVarA.a() ? iVarA.f1905a : null);
                        aVar3.getClass();
                        kotlin.jvm.internal.l.f(module3, "module");
                        if (iVar != null) {
                            aVar3.f1892c.put(module3, iVar);
                        }
                        this.f1899a.b(this.f1900c, b.C0021b.f1896c);
                    } else {
                        this.f1899a.b(this.f1900c, b.a.f1895c);
                    }
                    s sVar = s.f9920a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @InterfaceC1448e(c = "com.miui.camerainfra.cloudconfig.RequestManager$requestSync$1", f = "RequestManager.kt", l = {100}, m = "invokeSuspend")
    public static final class d extends AbstractC1452i implements p<F, InterfaceC1188e<? super i<? extends G7.i>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1901a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1902c;

        public static final class a implements e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ C1193j f1903a;

            public a(C1193j c1193j) {
                this.f1903a = c1193j;
            }

            @Override // D7.e
            public final void onRequestResult(i<G7.i> iVar) {
                this.f1903a.resumeWith(iVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, InterfaceC1188e<? super d> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.f1902c = str;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return g.this.new d(this.f1902c, interfaceC1188e);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super i<? extends G7.i>> interfaceC1188e) {
            return ((d) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) throws Throwable {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.f1901a;
            if (i10 == 0) {
                We.l.b(obj);
                g gVar = g.this;
                String str = this.f1902c;
                this.f1901a = 1;
                C1193j c1193j = new C1193j(Ae.b.m(this));
                gVar.b().a(str, new a(c1193j));
                obj = c1193j.a();
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(obj);
            }
            return obj;
        }
    }

    public g() {
        S7.a aVar = G7.g.f3076a;
        Ti.b bVar = D7.b.f1877a;
        b.a aVar2 = D7.b.f1880g;
        kotlin.jvm.internal.l.c(aVar2);
        Application application = aVar2.f1881a;
        b.a aVar3 = D7.b.f1880g;
        kotlin.jvm.internal.l.c(aVar3);
        this.f1890a = new G7.f(application, aVar3.b);
        this.b = Ag.a.w(h.f1904a);
    }

    public final Object a(Class cls, String module, String str, boolean z4) {
        kotlin.jvm.internal.l.f(module, "module");
        S7.a aVar = G7.g.f3076a;
        if (!z4) {
            return G7.g.a(cls, module, str);
        }
        a.C0067a c0067a = new a.C0067a(module, str);
        ConcurrentHashMap<a.C0067a, Object> concurrentHashMap = G7.g.f3077c;
        Object obj = concurrentHashMap.get(c0067a);
        if (obj != null) {
            return obj;
        }
        Object objA = G7.g.a(cls, module, str);
        if (objA == null) {
            return null;
        }
        concurrentHashMap.put(c0067a, objA);
        return objA;
    }

    public final a b() {
        return (a) this.b.getValue();
    }

    public final i<G7.i> c(String str, boolean z4, boolean z7) {
        if (TextUtils.isEmpty(str)) {
            return new i<>(new i.a(new IllegalArgumentException("module is empty")));
        }
        G7.f fVar = this.f1890a;
        if (z7) {
            return fVar.a(str, true, true);
        }
        a aVarB = b();
        aVarB.getClass();
        b bVar = aVarB.f1891a.get(str);
        b.c cVar = b.c.f1897c;
        if (bVar == null) {
            bVar = cVar;
        }
        b.d dVar = b.d.f1898c;
        if (bVar.equals(dVar)) {
            if (z4) {
                return (i) C0833f.c(C1192i.f10857a, new d(str, null));
            }
            return fVar.a(str, false, false);
        }
        b.C0021b c0021b = b.C0021b.f1896c;
        if (bVar.equals(c0021b)) {
            a aVarB2 = b();
            aVarB2.getClass();
            G7.i iVar = aVarB2.f1892c.get(str);
            kotlin.jvm.internal.l.c(iVar);
            return new i<>(iVar);
        }
        boolean zEquals = bVar.equals(cVar);
        b.a aVar = b.a.f1895c;
        if (!(zEquals ? true : bVar.equals(aVar))) {
            throw new We.h();
        }
        b().b(str, dVar);
        i<G7.i> iVarA = fVar.a(str, z4, false);
        boolean zA = iVarA.a();
        Object obj = iVarA.f1905a;
        if (zA) {
            G7.i iVar2 = (G7.i) obj;
            a aVarB3 = b();
            aVarB3.getClass();
            if (iVar2 != null) {
                aVarB3.f1892c.put(str, iVar2);
            }
            b().b(str, c0021b);
        }
        if ((obj instanceof i.a ? ((i.a) obj).f1906a : null) != null) {
            b().b(str, aVar);
        }
        return iVarA;
    }
}
