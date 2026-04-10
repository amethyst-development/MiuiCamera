package R6;

import b7.InterfaceC1356b;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f8238a = new c();

    public static class a extends p {
        public static final a b = new a();

        @Override // R6.p
        public final p a(Annotation annotation) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            e eVar = new e();
            eVar.b = clsAnnotationType;
            eVar.f8240c = annotation;
            return eVar;
        }

        @Override // R6.p
        public final G1.l b() {
            return new G1.l(2);
        }

        @Override // R6.p
        public final InterfaceC1356b c() {
            return p.f8238a;
        }

        @Override // R6.p
        public final boolean d(Annotation annotation) {
            return false;
        }
    }

    public static class b extends p {
        public final HashMap<Class<?>, Annotation> b;

        public b(Class cls, Annotation annotation, Class cls2, Annotation annotation2) {
            HashMap<Class<?>, Annotation> map = new HashMap<>();
            this.b = map;
            map.put(cls, annotation);
            map.put(cls2, annotation2);
        }

        @Override // R6.p
        public final p a(Annotation annotation) {
            this.b.put(annotation.annotationType(), annotation);
            return this;
        }

        @Override // R6.p
        public final G1.l b() {
            G1.l lVar = new G1.l(2);
            for (Annotation annotation : this.b.values()) {
                if (((HashMap) lVar.b) == null) {
                    lVar.b = new HashMap();
                }
                Annotation annotation2 = (Annotation) ((HashMap) lVar.b).put(annotation.annotationType(), annotation);
                if (annotation2 != null) {
                    annotation2.equals(annotation);
                }
            }
            return lVar;
        }

        @Override // R6.p
        public final InterfaceC1356b c() {
            HashMap<Class<?>, Annotation> map = this.b;
            if (map.size() != 2) {
                return new G1.l(map, 2);
            }
            Iterator<Map.Entry<Class<?>, Annotation>> it = map.entrySet().iterator();
            Map.Entry<Class<?>, Annotation> next = it.next();
            Map.Entry<Class<?>, Annotation> next2 = it.next();
            return new f(next.getKey(), next.getValue(), next2.getKey(), next2.getValue());
        }

        @Override // R6.p
        public final boolean d(Annotation annotation) {
            return this.b.containsKey(annotation.annotationType());
        }
    }

    public static class c implements InterfaceC1356b, Serializable {
        @Override // b7.InterfaceC1356b
        public final <A extends Annotation> A get(Class<A> cls) {
            return null;
        }

        @Override // b7.InterfaceC1356b
        public final int size() {
            return 0;
        }
    }

    public static class d implements InterfaceC1356b, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f8239a;
        public final Annotation b;

        public d(Class<?> cls, Annotation annotation) {
            this.f8239a = cls;
            this.b = annotation;
        }

        @Override // b7.InterfaceC1356b
        public final <A extends Annotation> A get(Class<A> cls) {
            if (this.f8239a == cls) {
                return (A) this.b;
            }
            return null;
        }

        @Override // b7.InterfaceC1356b
        public final int size() {
            return 1;
        }
    }

    public static class e extends p {
        public Class<?> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Annotation f8240c;

        @Override // R6.p
        public final p a(Annotation annotation) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            Class<?> cls = this.b;
            if (cls != clsAnnotationType) {
                return new b(cls, this.f8240c, clsAnnotationType, annotation);
            }
            this.f8240c = annotation;
            return this;
        }

        @Override // R6.p
        public final G1.l b() {
            Annotation annotation = this.f8240c;
            HashMap map = new HashMap(4);
            map.put(this.b, annotation);
            return new G1.l(map, 2);
        }

        @Override // R6.p
        public final InterfaceC1356b c() {
            return new d(this.b, this.f8240c);
        }

        @Override // R6.p
        public final boolean d(Annotation annotation) {
            return annotation.annotationType() == this.b;
        }
    }

    public static class f implements InterfaceC1356b, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f8241a;
        public final Class<?> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Annotation f8242c;
        public final Annotation d;

        public f(Class<?> cls, Annotation annotation, Class<?> cls2, Annotation annotation2) {
            this.f8241a = cls;
            this.f8242c = annotation;
            this.b = cls2;
            this.d = annotation2;
        }

        @Override // b7.InterfaceC1356b
        public final <A extends Annotation> A get(Class<A> cls) {
            if (this.f8241a == cls) {
                return (A) this.f8242c;
            }
            if (this.b == cls) {
                return (A) this.d;
            }
            return null;
        }

        @Override // b7.InterfaceC1356b
        public final int size() {
            return 2;
        }
    }

    public abstract p a(Annotation annotation);

    public abstract G1.l b();

    public abstract InterfaceC1356b c();

    public abstract boolean d(Annotation annotation);
}
