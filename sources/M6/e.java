package M6;

import J6.AbstractC0891a;
import N6.C0963c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import y6.InterfaceC3687k;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J6.f f5141a;
    public final J6.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R6.q f5142c;
    public final LinkedHashMap d = new LinkedHashMap();
    public ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap<String, u> f5143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashSet<String> f5144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashSet<String> f5145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x f5146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public N6.s f5147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public t f5148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public R6.k f5150m;

    public e(R6.q qVar, J6.g gVar) {
        this.f5142c = qVar;
        this.b = gVar;
        this.f5141a = gVar.f3950c;
    }

    public final Map<String, List<J6.x>> a(Collection<u> collection) {
        AbstractC0891a abstractC0891aD = this.f5141a.d();
        HashMap map = null;
        if (abstractC0891aD != null) {
            for (u uVar : collection) {
                List<J6.x> listD = abstractC0891aD.D(uVar.a());
                if (listD != null && !listD.isEmpty()) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(uVar.f5171c.f4041a, listD);
                }
            }
        }
        return map == null ? Collections.emptyMap() : map;
    }

    public final void b(Collection<u> collection) throws J6.k {
        J6.f fVar = this.f5141a;
        fVar.getClass();
        if (fVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
            Iterator<u> it = collection.iterator();
            while (it.hasNext()) {
                try {
                    it.next().j(fVar);
                } catch (IllegalArgumentException e) {
                    c(e);
                    throw null;
                }
            }
        }
        t tVar = this.f5148k;
        if (tVar != null) {
            try {
                tVar.getClass();
                tVar.b.g(fVar.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            } catch (IllegalArgumentException e2) {
                c(e2);
                throw null;
            }
        }
        R6.k kVar = this.f5150m;
        if (kVar != null) {
            try {
                kVar.g(fVar.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            } catch (IllegalArgumentException e4) {
                c(e4);
                throw null;
            }
        }
    }

    public final void c(IllegalArgumentException illegalArgumentException) throws J6.k {
        try {
            this.b.R(this.f5142c, illegalArgumentException.getMessage(), new Object[0]);
            throw null;
        } catch (J6.e e) {
            if (e.getCause() == null) {
                e.initCause(illegalArgumentException);
            }
            throw e;
        }
    }

    public final void d(String str) {
        if (this.f5144g == null) {
            this.f5144g = new HashSet<>();
        }
        this.f5144g.add(str);
    }

    public final void e(u uVar) {
        LinkedHashMap linkedHashMap = this.d;
        J6.x xVar = uVar.f5171c;
        u uVar2 = (u) linkedHashMap.put(xVar.f4041a, uVar);
        if (uVar2 == null || uVar2 == uVar) {
            return;
        }
        throw new IllegalArgumentException("Duplicate property '" + xVar.f4041a + "' for " + this.f5142c.f3941a);
    }

    public final c f() throws J6.k {
        Collection<u> collectionValues = this.d.values();
        b(collectionValues);
        Map<String, List<J6.x>> mapA = a(collectionValues);
        Boolean boolB = this.f5142c.e().b(InterfaceC3687k.a.b);
        J6.f fVar = this.f5141a;
        C0963c c0963c = new C0963c(boolB == null ? fVar.k(J6.p.ACCEPT_CASE_INSENSITIVE_PROPERTIES) : boolB.booleanValue(), collectionValues, mapA, fVar.b.f4762f);
        c0963c.d();
        boolean zK = fVar.k(J6.p.DEFAULT_VIEW_INCLUSION);
        boolean z4 = !zK;
        if (zK) {
            Iterator<u> it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().t()) {
                    z4 = true;
                    break;
                }
            }
        }
        boolean z7 = z4;
        if (this.f5147j != null) {
            c0963c = c0963c.j(new N6.u(this.f5147j, J6.w.f4033h));
        }
        return new c(this, this.f5142c, c0963c, this.f5143f, this.f5144g, this.f5149l, this.f5145h, z7);
    }
}
