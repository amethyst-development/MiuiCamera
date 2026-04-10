package kg;

import A.N;
import Xe.u;
import Xe.w;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f23346c = new a();
    public static final int d;
    public static final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f23347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f23348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f23349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f23350i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f23351j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f23352k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f23353l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f23354m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f23355n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f23356o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f23357p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f23358q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ArrayList f23359r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ArrayList f23360s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<c> f23361a;
    public final int b;

    public static final class a {

        /* JADX INFO: renamed from: kg.d$a$a, reason: collision with other inner class name */
        public static final class C0329a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f23362a;
            public final String b;

            public C0329a(int i10, String str) {
                this.f23362a = i10;
                this.b = str;
            }
        }
    }

    static {
        a.C0329a c0329a;
        int i10 = d;
        int i11 = i10 << 1;
        e = i10;
        int i12 = i10 << 2;
        f23347f = i11;
        int i13 = i10 << 3;
        f23348g = i12;
        int i14 = i10 << 4;
        f23349h = i13;
        int i15 = i10 << 5;
        f23350i = i14;
        f23351j = i15;
        d = i10 << 7;
        int i16 = (i10 << 6) - 1;
        f23352k = i16;
        int i17 = i10 | i11 | i12;
        f23353l = i17;
        f23354m = new d(i16);
        f23355n = new d(i14 | i15);
        new d(i10);
        new d(i11);
        new d(i12);
        f23356o = new d(i17);
        new d(i13);
        f23357p = new d(i14);
        f23358q = new d(i15);
        new d(i11 | i14 | i15);
        Field[] fields = d.class.getFields();
        kotlin.jvm.internal.l.e(fields, "T::class.java.fields");
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            a.C0329a c0329a2 = null;
            if (!it.hasNext()) {
                break;
            }
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            d dVar = obj instanceof d ? (d) obj : null;
            if (dVar != null) {
                String name = field2.getName();
                kotlin.jvm.internal.l.e(name, "field.name");
                c0329a2 = new a.C0329a(dVar.b, name);
            }
            if (c0329a2 != null) {
                arrayList2.add(c0329a2);
            }
        }
        f23359r = arrayList2;
        Field[] fields2 = d.class.getFields();
        kotlin.jvm.internal.l.e(fields2, "T::class.java.fields");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (kotlin.jvm.internal.l.a(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                kotlin.jvm.internal.l.e(name2, "field.name");
                c0329a = new a.C0329a(iIntValue, name2);
            } else {
                c0329a = null;
            }
            if (c0329a != null) {
                arrayList5.add(c0329a);
            }
        }
        f23360s = arrayList5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends kg.c> */
    /* JADX WARN: Multi-variable type inference failed */
    public d(int i10, List<? extends c> excludes) {
        kotlin.jvm.internal.l.f(excludes, "excludes");
        this.f23361a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i10 &= ~((c) it.next()).a();
        }
        this.b = i10;
    }

    public final boolean a(int i10) {
        return (this.b & i10) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!d.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        d dVar = (d) obj;
        return kotlin.jvm.internal.l.a(this.f23361a, dVar.f23361a) && this.b == dVar.b;
    }

    public final int hashCode() {
        return (this.f23361a.hashCode() * 31) + this.b;
    }

    public final String toString() {
        Object next;
        Iterator it = f23359r.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((a.C0329a) next).f23362a == this.b) {
                break;
            }
        }
        a.C0329a c0329a = (a.C0329a) next;
        String strA0 = c0329a != null ? c0329a.b : null;
        if (strA0 == null) {
            ArrayList<a.C0329a> arrayList = f23360s;
            ArrayList arrayList2 = new ArrayList();
            for (a.C0329a c0329a2 : arrayList) {
                String str = a(c0329a2.f23362a) ? c0329a2.b : null;
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            strA0 = u.a0(arrayList2, " | ", null, null, null, 62);
        }
        StringBuilder sbI = N.i("DescriptorKindFilter(", strA0, ", ");
        sbI.append(this.f23361a);
        sbI.append(')');
        return sbI.toString();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r2v0 int), (wrap:Xe.w:0x0000: SGET  A[WRAPPED] (LINE:7) Xe.w.a Xe.w) A[MD:(int, java.util.List<? extends kg.c>):void (m)] (LINE:8) call: kg.d.<init>(int, java.util.List):void type: THIS */
    public /* synthetic */ d(int i10) {
        this(i10, w.f10168a);
    }
}
