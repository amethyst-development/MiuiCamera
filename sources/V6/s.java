package V6;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final L6.o f9001c;
    public final ConcurrentHashMap<String, String> d;
    public final HashMap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9002f;

    public s(L6.o oVar, J6.i iVar, ConcurrentHashMap concurrentHashMap, HashMap map) {
        super(iVar, oVar.b.f4760a);
        this.f9001c = oVar;
        this.d = concurrentHashMap;
        this.e = map;
        this.f9002f = oVar.k(J6.p.ACCEPT_CASE_INSENSITIVE_VALUES);
    }

    @Override // U6.f
    public final String a(Object obj) {
        return f(obj.getClass());
    }

    @Override // U6.f
    public final String b() {
        TreeSet treeSet = new TreeSet();
        for (Map.Entry entry : this.e.entrySet()) {
            if (((J6.i) entry.getValue()).x()) {
                treeSet.add(entry.getKey());
            }
        }
        return treeSet.toString();
    }

    @Override // U6.f
    public final String c(Class cls, Object obj) {
        return obj == null ? f(cls) : f(obj.getClass());
    }

    @Override // U6.f
    public final J6.i d(J6.g gVar, String str) {
        if (this.f9002f) {
            str = str.toLowerCase();
        }
        return (J6.i) this.e.get(str);
    }

    public final String f(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        String name = cls.getName();
        ConcurrentHashMap<String, String> concurrentHashMap = this.d;
        String strY = concurrentHashMap.get(name);
        if (strY == null) {
            Class<?> cls2 = this.f9000a.k(cls).f3983a;
            L6.o oVar = this.f9001c;
            oVar.getClass();
            if (oVar.k(J6.p.USE_ANNOTATIONS)) {
                strY = oVar.d().Y(oVar.j(cls2).e);
            }
            if (strY == null) {
                String name2 = cls2.getName();
                int iLastIndexOf = name2.lastIndexOf(46);
                if (iLastIndexOf >= 0) {
                    name2 = name2.substring(iLastIndexOf + 1);
                }
                strY = name2;
            }
            concurrentHashMap.put(name, strY);
        }
        return strY;
    }

    public final String toString() {
        return String.format("[%s; id-to-type=%s]", s.class.getName(), this.e);
    }
}
