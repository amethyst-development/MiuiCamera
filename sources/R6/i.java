package R6;

import J6.AbstractC0891a;
import R6.F;
import R6.p;
import R6.t;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends u {
    public final a7.o d;
    public final t.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8229f;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F f8230a;
        public final Field b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p f8231c = p.a.b;

        public a(F f10, Field field) {
            this.f8230a = f10;
            this.b = field;
        }
    }

    public i(AbstractC0891a abstractC0891a, a7.o oVar, t.a aVar, boolean z4) {
        super(abstractC0891a);
        this.d = oVar;
        this.e = abstractC0891a == null ? null : aVar;
        this.f8229f = z4;
    }

    public final Map e(F f10, J6.i iVar) {
        t.a aVar;
        Class<?> clsA;
        a aVar2;
        J6.i iVarQ = iVar.q();
        if (iVarQ == null) {
            return null;
        }
        Map mapE = e(new F.a(this.d, iVarQ.j()), iVarQ);
        Class<?> cls = iVar.f3983a;
        for (Field field : cls.getDeclaredFields()) {
            if (!field.isSynthetic() && !Modifier.isStatic(field.getModifiers())) {
                if (mapE == null) {
                    mapE = new LinkedHashMap();
                }
                a aVar3 = new a(f10, field);
                if (this.f8229f) {
                    aVar3.f8231c = a(p.a.b, field.getDeclaredAnnotations());
                }
                mapE.put(field.getName(), aVar3);
            }
        }
        if (mapE != null && (aVar = this.e) != null && (clsA = aVar.a(cls)) != null) {
            Iterator it = b7.i.l(clsA, cls, true).iterator();
            while (it.hasNext()) {
                for (Field field2 : ((Class) it.next()).getDeclaredFields()) {
                    if (!field2.isSynthetic() && !Modifier.isStatic(field2.getModifiers()) && (aVar2 = (a) mapE.get(field2.getName())) != null) {
                        aVar2.f8231c = a(aVar2.f8231c, field2.getDeclaredAnnotations());
                    }
                }
            }
        }
        return mapE;
    }
}
