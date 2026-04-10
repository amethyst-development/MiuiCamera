package Ih;

import java.lang.ref.SoftReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<Class<?>, d<?>> f3827a;
    public static final e b;

    public class a extends c<StringBuilder> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // Ih.l.c
        public final StringBuilder a() {
            return new StringBuilder();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // Ih.l.c
        public final void b(StringBuilder sb2) {
            sb2.setLength(0);
        }
    }

    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c<T> f3828a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public d f3829c;
        public final a d;

        public class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ e f3830a;

            public a(e eVar) {
                this.f3830a = eVar;
            }

            public final void finalize() throws Throwable {
                try {
                    e eVar = this.f3830a;
                    d dVar = eVar.f3829c;
                    if (dVar != null) {
                        int i10 = eVar.b;
                        synchronized (l.f3827a) {
                            dVar.a(-i10);
                        }
                        eVar.f3829c = null;
                    }
                } finally {
                    super.finalize();
                }
            }
        }

        public b(c<T> cVar, int i10) {
            d<?> dVar;
            a aVar = new a((e) this);
            this.d = aVar;
            if (i10 < 1) {
                this.b = aVar.hashCode();
                throw new IllegalArgumentException("manager cannot be null and size cannot less then 1");
            }
            this.f3828a = cVar;
            this.b = i10;
            T tA = cVar.a();
            Class<?> cls = tA.getClass();
            HashMap<Class<?>, d<?>> map = l.f3827a;
            synchronized (map) {
                try {
                    dVar = map.get(cls);
                    if (dVar == null) {
                        dVar = new d<>(cls, i10);
                        map.put(cls, dVar);
                    } else {
                        dVar.a(i10);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f3829c = dVar;
            b(tA);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x001a, code lost:
        
            r0.f3832c = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x001d, code lost:
        
            r3 = r4;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final T a() {
            T tA;
            d dVar = this.f3829c;
            if (dVar == null) {
                throw new IllegalStateException("Cannot acquire object after close()");
            }
            synchronized (dVar) {
                int i10 = dVar.f3832c;
                SoftReference<T>[] softReferenceArr = dVar.b;
                while (true) {
                    tA = null;
                    if (i10 == 0) {
                        break;
                    }
                    i10--;
                    SoftReference<T> softReference = softReferenceArr[i10];
                    if (softReference != null) {
                        T t10 = softReference.get();
                        softReferenceArr[i10] = null;
                        if (t10 != null) {
                            break;
                        }
                    }
                }
            }
            if (tA == null) {
                tA = this.f3828a.a();
            }
            this.f3828a.getClass();
            return tA;
        }

        public final void b(T t10) {
            int i10;
            if (this.f3829c == null) {
                throw new IllegalStateException("Cannot release object after close()");
            }
            this.f3828a.b(t10);
            d dVar = this.f3829c;
            synchronized (dVar) {
                try {
                    int i11 = dVar.f3832c;
                    SoftReference<T>[] softReferenceArr = dVar.b;
                    if (i11 < dVar.d) {
                        softReferenceArr[i11] = new SoftReference<>(t10);
                        dVar.f3832c = i11 + 1;
                        return;
                    }
                    while (i10 < i11) {
                        SoftReference<T> softReference = softReferenceArr[i10];
                        i10 = (softReference == null || softReference.get() == null) ? 0 : i10 + 1;
                        softReferenceArr[i10] = new SoftReference<>(t10);
                        return;
                    }
                    this.f3828a.getClass();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static abstract class c<T> {
        public abstract T a();

        public void b(T t10) {
        }
    }

    public static class d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f3831a;
        public volatile SoftReference<T>[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile int f3832c = 0;
        public volatile int d;

        public d(Class<T> cls, int i10) {
            this.f3831a = cls;
            this.d = i10;
            this.b = new SoftReference[i10];
        }

        public final synchronized void a(int i10) {
            try {
                int i11 = i10 + this.d;
                if (i11 <= 0) {
                    HashMap<Class<?>, d<?>> map = l.f3827a;
                    synchronized (map) {
                        map.remove(this.f3831a);
                    }
                    return;
                }
                this.d = i11;
                SoftReference<T>[] softReferenceArr = this.b;
                int i12 = this.f3832c;
                if (i11 > softReferenceArr.length) {
                    SoftReference<T>[] softReferenceArr2 = new SoftReference[i11];
                    System.arraycopy(softReferenceArr, 0, softReferenceArr2, 0, i12);
                    this.b = softReferenceArr2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static class e<T> extends b<T> {
    }

    static {
        new HashMap();
        f3827a = new HashMap<>();
        b = new e(new a(), 4);
    }
}
