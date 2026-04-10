package Uf;

import Kf.B;
import Tf.r;
import Uf.a;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import fg.C2609f;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements r.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final boolean f8804i = com.xiaomi.onetrack.util.a.f20365i.equals(System.getProperty("kotlin.ignore.old.metadata"));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashMap f8805j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f8806a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8807c;
    public String[] d;
    public String[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String[] f8808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a.EnumC0112a f8809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f8810h;

    public static abstract class a implements r.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f8811a = new ArrayList();

        @Override // Tf.r.b
        public final void a() {
            f((String[]) this.f8811a.toArray(new String[0]));
        }

        @Override // Tf.r.b
        public final r.a b(C1195b c1195b) {
            return null;
        }

        @Override // Tf.r.b
        public final void c(Object obj) {
            if (obj instanceof String) {
                this.f8811a.add((String) obj);
            }
        }

        @Override // Tf.r.b
        public final void d(C2609f c2609f) {
        }

        @Override // Tf.r.b
        public final void e(C1195b c1195b, C1199f c1199f) {
        }

        public abstract void f(String[] strArr);
    }

    /* JADX INFO: renamed from: Uf.b$b, reason: collision with other inner class name */
    public class C0113b implements r.a {
        public C0113b() {
        }

        @Override // Tf.r.a
        public final void a() {
        }

        @Override // Tf.r.a
        public final r.a b(C1195b c1195b, C1199f c1199f) {
            return null;
        }

        @Override // Tf.r.a
        public final void c(C1199f c1199f, Object obj) {
            String strB = c1199f.b();
            boolean zEquals = "k".equals(strB);
            b bVar = b.this;
            if (zEquals) {
                if (obj instanceof Integer) {
                    a.EnumC0112a enumC0112a = (a.EnumC0112a) a.EnumC0112a.b.get((Integer) obj);
                    if (enumC0112a == null) {
                        enumC0112a = a.EnumC0112a.UNKNOWN;
                    }
                    bVar.f8809g = enumC0112a;
                    return;
                }
                return;
            }
            if ("mv".equals(strB)) {
                if (obj instanceof int[]) {
                    bVar.f8806a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strB)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    bVar.b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strB)) {
                if (obj instanceof Integer) {
                    bVar.f8807c = ((Integer) obj).intValue();
                }
            } else if ("pn".equals(strB) && (obj instanceof String) && !((String) obj).isEmpty()) {
                bVar.getClass();
            }
        }

        @Override // Tf.r.a
        public final void d(C1199f c1199f, C2609f c2609f) {
        }

        @Override // Tf.r.a
        public final void e(C1199f c1199f, C1195b c1195b, C1199f c1199f2) {
        }

        @Override // Tf.r.a
        public final r.b f(C1199f c1199f) {
            String strB = c1199f.b();
            if ("d1".equals(strB)) {
                return new Uf.c(this);
            }
            if ("d2".equals(strB)) {
                return new Uf.d(this);
            }
            return null;
        }
    }

    public class c implements r.a {
        public c() {
        }

        @Override // Tf.r.a
        public final void a() {
        }

        @Override // Tf.r.a
        public final r.a b(C1195b c1195b, C1199f c1199f) {
            return null;
        }

        @Override // Tf.r.a
        public final void c(C1199f c1199f, Object obj) {
        }

        @Override // Tf.r.a
        public final void d(C1199f c1199f, C2609f c2609f) {
        }

        @Override // Tf.r.a
        public final void e(C1199f c1199f, C1195b c1195b, C1199f c1199f2) {
        }

        @Override // Tf.r.a
        public final r.b f(C1199f c1199f) {
            if ("b".equals(c1199f.b())) {
                return new e(this);
            }
            return null;
        }
    }

    public class d implements r.a {
        public d() {
        }

        @Override // Tf.r.a
        public final void a() {
        }

        @Override // Tf.r.a
        public final r.a b(C1195b c1195b, C1199f c1199f) {
            return null;
        }

        @Override // Tf.r.a
        public final void c(C1199f c1199f, Object obj) {
            String strB = c1199f.b();
            boolean zEquals = "version".equals(strB);
            b bVar = b.this;
            if (zEquals) {
                if (obj instanceof int[]) {
                    bVar.f8806a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strB)) {
                bVar.b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // Tf.r.a
        public final void d(C1199f c1199f, C2609f c2609f) {
        }

        @Override // Tf.r.a
        public final void e(C1199f c1199f, C1195b c1195b, C1199f c1199f2) {
        }

        @Override // Tf.r.a
        public final r.b f(C1199f c1199f) {
            String strB = c1199f.b();
            if ("data".equals(strB) || "filePartClassNames".equals(strB)) {
                return new f(this);
            }
            if ("strings".equals(strB)) {
                return new g(this);
            }
            return null;
        }
    }

    static {
        HashMap map = new HashMap();
        f8805j = map;
        map.put(C1195b.j(new C1196c("kotlin.jvm.internal.KotlinClass")), a.EnumC0112a.CLASS);
        map.put(C1195b.j(new C1196c("kotlin.jvm.internal.KotlinFileFacade")), a.EnumC0112a.FILE_FACADE);
        map.put(C1195b.j(new C1196c("kotlin.jvm.internal.KotlinMultifileClass")), a.EnumC0112a.MULTIFILE_CLASS);
        map.put(C1195b.j(new C1196c("kotlin.jvm.internal.KotlinMultifileClassPart")), a.EnumC0112a.MULTIFILE_CLASS_PART);
        map.put(C1195b.j(new C1196c("kotlin.jvm.internal.KotlinSyntheticClass")), a.EnumC0112a.SYNTHETIC_CLASS);
    }

    @Override // Tf.r.c
    public final void a() {
    }

    @Override // Tf.r.c
    public final r.a b(C1195b c1195b, Gf.b bVar) {
        a.EnumC0112a enumC0112a;
        C1196c c1196cB = c1195b.b();
        if (c1196cB.equals(B.f4390a)) {
            return new C0113b();
        }
        if (c1196cB.equals(B.f4401o)) {
            return new c();
        }
        if (f8804i || this.f8809g != null || (enumC0112a = (a.EnumC0112a) f8805j.get(c1195b)) == null) {
            return null;
        }
        this.f8809g = enumC0112a;
        return new d();
    }
}
