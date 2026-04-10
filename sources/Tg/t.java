package Tg;

import Rg.f;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import lf.InterfaceC2906a;
import rf.C3247e;

/* JADX INFO: loaded from: classes6.dex */
public class t implements Rg.d, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8702a;
    public final g<?> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8703c;
    public int d = -1;
    public final String[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<Annotation>[] f8704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f8705g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f8706h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f8707i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f8708j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f8709k;

    public t(String str, g<?> gVar, int i10) {
        this.f8702a = str;
        this.b = gVar;
        this.f8703c = i10;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i12 = this.f8703c;
        this.f8704f = new List[i12];
        this.f8705g = new boolean[i12];
        this.f8706h = Xe.x.f10169a;
        We.g gVar2 = We.g.b;
        this.f8707i = Ag.a.v(gVar2, new q(this, 0));
        this.f8708j = Ag.a.v(gVar2, new InterfaceC2906a() { // from class: Tg.r
            @Override // lf.InterfaceC2906a
            public final Object invoke() {
                ArrayList arrayList;
                Rg.d[] dVarArr;
                Pg.a<?>[] aVarArrTypeParametersSerializers = this.f8700a.b.typeParametersSerializers();
                if (aVarArrTypeParametersSerializers != null) {
                    arrayList = new ArrayList(aVarArrTypeParametersSerializers.length);
                    for (Pg.a<?> aVar : aVarArrTypeParametersSerializers) {
                        arrayList.add(aVar.getDescriptor());
                    }
                } else {
                    arrayList = null;
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (dVarArr = (Rg.d[]) arrayList.toArray(new Rg.d[0])) == null) ? o.f8697a : dVarArr;
            }
        });
        this.f8709k = Ag.a.v(gVar2, new s(this, 0));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // Tg.d
    public final Set<String> a() {
        return this.f8706h.keySet();
    }

    @Override // Rg.d
    public final boolean b() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    @Override // Rg.d
    public final int c(String name) {
        kotlin.jvm.internal.l.f(name, "name");
        Integer num = (Integer) this.f8706h.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    @Override // Rg.d
    public final Rg.d d(int i10) {
        return ((Pg.a[]) this.f8707i.getValue())[i10].getDescriptor();
    }

    @Override // Rg.d
    public final int e() {
        return this.f8703c;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [We.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [We.f, java.lang.Object] */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            Rg.d dVar = (Rg.d) obj;
            if (this.f8702a.equals(dVar.h()) && Arrays.equals((Rg.d[]) this.f8708j.getValue(), (Rg.d[]) ((t) obj).f8708j.getValue())) {
                int iE = dVar.e();
                int i10 = this.f8703c;
                if (i10 == iE) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (kotlin.jvm.internal.l.a(d(i11).h(), dVar.d(i11).h()) && kotlin.jvm.internal.l.a(d(i11).getKind(), dVar.d(i11).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // Rg.d
    public final String f(int i10) {
        return this.e[i10];
    }

    @Override // Rg.d
    public final List<Annotation> g(int i10) {
        List<Annotation> list = this.f8704f[i10];
        return list == null ? Xe.w.f10168a : list;
    }

    @Override // Rg.d
    public final List<Annotation> getAnnotations() {
        return Xe.w.f10168a;
    }

    @Override // Rg.d
    public final Rg.e getKind() {
        return f.a.f8287a;
    }

    @Override // Rg.d
    public final String h() {
        return this.f8702a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [We.f, java.lang.Object] */
    public int hashCode() {
        return ((Number) this.f8709k.getValue()).intValue();
    }

    @Override // Rg.d
    public final boolean i(int i10) {
        return this.f8705g[i10];
    }

    @Override // Rg.d
    public boolean isInline() {
        return false;
    }

    public final void j(String str, boolean z4) {
        int i10 = this.d + 1;
        this.d = i10;
        String[] strArr = this.e;
        strArr[i10] = str;
        this.f8705g[i10] = z4;
        this.f8704f[i10] = null;
        if (i10 == this.f8703c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                map.put(strArr[i11], Integer.valueOf(i11));
            }
            this.f8706h = map;
        }
    }

    public final String toString() {
        return Xe.u.a0(C3247e.v(0, this.f8703c), ", ", this.f8702a.concat("("), ")", new p(this, 0), 24);
    }
}
