package Z6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.util.HashMap;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, J6.n<?>> f10436a;

    @K6.a
    public static class a extends AbstractC1130a<boolean[]> {
        static {
            a7.o.e.getClass();
            a7.o.n(Boolean.class);
        }

        @Override // J6.n
        public final boolean d(J6.C c6, Object obj) {
            return ((boolean[]) obj).length == 0;
        }

        @Override // J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            boolean[] zArr = (boolean[]) obj;
            int i10 = 0;
            if (zArr.length == 1 && p(c6)) {
                int length = zArr.length;
                while (i10 < length) {
                    abstractC3745f.n(zArr[i10]);
                    i10++;
                }
                return;
            }
            abstractC3745f.K(zArr);
            int length2 = zArr.length;
            while (i10 < length2) {
                abstractC3745f.n(zArr[i10]);
                i10++;
            }
            abstractC3745f.p();
        }

        @Override // X6.h
        public final X6.h<?> o(U6.h hVar) {
            return this;
        }

        @Override // Z6.AbstractC1130a
        public final J6.n<?> q(InterfaceC0893c interfaceC0893c, Boolean bool) {
            return new a(this, interfaceC0893c, bool);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, z6.f, J6.C] */
        @Override // Z6.AbstractC1130a
        public final void r(boolean[] zArr, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            for (boolean z4 : zArr) {
                abstractC3745f.n(z4);
            }
        }
    }

    @K6.a
    public static class b extends Q<char[]> {
        @Override // J6.n
        public final boolean d(J6.C c6, Object obj) {
            return ((char[]) obj).length == 0;
        }

        @Override // J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            char[] cArr = (char[]) obj;
            boolean zR = c6.f3931a.r(J6.B.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS);
            if (!zR) {
                abstractC3745f.Q(cArr, 0, cArr.length);
                return;
            }
            int length = cArr.length;
            abstractC3745f.K(cArr);
            int length2 = cArr.length;
            for (int i10 = 0; i10 < length2; i10++) {
                abstractC3745f.Q(cArr, i10, 1);
            }
            abstractC3745f.p();
        }

        @Override // J6.n
        public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
            H6.c cVarE;
            char[] cArr = (char[]) obj;
            boolean zR = c6.f3931a.r(J6.B.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS);
            if (zR) {
                cVarE = hVar.e(abstractC3745f, hVar.d(cArr, EnumC3751l.START_ARRAY));
                int length = cArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    abstractC3745f.Q(cArr, i10, 1);
                }
            } else {
                cVarE = hVar.e(abstractC3745f, hVar.d(cArr, EnumC3751l.VALUE_STRING));
                abstractC3745f.Q(cArr, 0, cArr.length);
            }
            hVar.f(abstractC3745f, cVarE);
        }
    }

    @K6.a
    public static class c extends AbstractC1130a<double[]> {
        static {
            a7.o oVar = a7.o.e;
            Class cls = Double.TYPE;
            oVar.getClass();
            a7.o.n(cls);
        }

        @Override // J6.n
        public final boolean d(J6.C c6, Object obj) {
            return ((double[]) obj).length == 0;
        }

        @Override // J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            double[] dArr = (double[]) obj;
            int i10 = 0;
            if (dArr.length == 1 && p(c6)) {
                int length = dArr.length;
                while (i10 < length) {
                    abstractC3745f.u(dArr[i10]);
                    i10++;
                }
                return;
            }
            int length2 = dArr.length;
            abstractC3745f.getClass();
            AbstractC3745f.b(dArr.length, length2);
            abstractC3745f.K(dArr);
            while (i10 < length2) {
                abstractC3745f.u(dArr[i10]);
                i10++;
            }
            abstractC3745f.p();
        }

        @Override // X6.h
        public final X6.h<?> o(U6.h hVar) {
            return this;
        }

        @Override // Z6.AbstractC1130a
        public final J6.n<?> q(InterfaceC0893c interfaceC0893c, Boolean bool) {
            return new c(this, interfaceC0893c, bool);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, z6.f, J6.C] */
        @Override // Z6.AbstractC1130a
        public final void r(double[] dArr, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            for (double d : dArr) {
                abstractC3745f.u(d);
            }
        }
    }

    @K6.a
    public static class d extends h<float[]> {
        static {
            a7.o oVar = a7.o.e;
            Class cls = Float.TYPE;
            oVar.getClass();
            a7.o.n(cls);
        }

        @Override // J6.n
        public final boolean d(J6.C c6, Object obj) {
            return ((float[]) obj).length == 0;
        }

        @Override // J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            float[] fArr = (float[]) obj;
            int i10 = 0;
            if (fArr.length == 1 && p(c6)) {
                int length = fArr.length;
                while (i10 < length) {
                    abstractC3745f.v(fArr[i10]);
                    i10++;
                }
                return;
            }
            abstractC3745f.K(fArr);
            int length2 = fArr.length;
            while (i10 < length2) {
                abstractC3745f.v(fArr[i10]);
                i10++;
            }
            abstractC3745f.p();
        }

        @Override // Z6.AbstractC1130a
        public final J6.n<?> q(InterfaceC0893c interfaceC0893c, Boolean bool) {
            return new d(this, interfaceC0893c, bool);
        }

        @Override // Z6.AbstractC1130a
        public final void r(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            for (float f10 : (float[]) obj) {
                abstractC3745f.v(f10);
            }
        }
    }

    @K6.a
    public static class e extends AbstractC1130a<int[]> {
        static {
            a7.o oVar = a7.o.e;
            Class cls = Integer.TYPE;
            oVar.getClass();
            a7.o.n(cls);
        }

        @Override // J6.n
        public final boolean d(J6.C c6, Object obj) {
            return ((int[]) obj).length == 0;
        }

        @Override // J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            int[] iArr = (int[]) obj;
            int i10 = 0;
            if (iArr.length == 1 && p(c6)) {
                int length = iArr.length;
                while (i10 < length) {
                    abstractC3745f.w(iArr[i10]);
                    i10++;
                }
                return;
            }
            int length2 = iArr.length;
            abstractC3745f.getClass();
            AbstractC3745f.b(iArr.length, length2);
            abstractC3745f.K(iArr);
            while (i10 < length2) {
                abstractC3745f.w(iArr[i10]);
                i10++;
            }
            abstractC3745f.p();
        }

        @Override // X6.h
        public final X6.h<?> o(U6.h hVar) {
            return this;
        }

        @Override // Z6.AbstractC1130a
        public final J6.n<?> q(InterfaceC0893c interfaceC0893c, Boolean bool) {
            return new e(this, interfaceC0893c, bool);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, z6.f, J6.C] */
        @Override // Z6.AbstractC1130a
        public final void r(int[] iArr, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            for (int i10 : iArr) {
                abstractC3745f.w(i10);
            }
        }
    }

    @K6.a
    public static class f extends h<long[]> {
        static {
            a7.o oVar = a7.o.e;
            Class cls = Long.TYPE;
            oVar.getClass();
            a7.o.n(cls);
        }

        @Override // J6.n
        public final boolean d(J6.C c6, Object obj) {
            return ((long[]) obj).length == 0;
        }

        @Override // J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            long[] jArr = (long[]) obj;
            int i10 = 0;
            if (jArr.length == 1 && p(c6)) {
                int length = jArr.length;
                while (i10 < length) {
                    abstractC3745f.x(jArr[i10]);
                    i10++;
                }
                return;
            }
            int length2 = jArr.length;
            abstractC3745f.getClass();
            AbstractC3745f.b(jArr.length, length2);
            abstractC3745f.K(jArr);
            while (i10 < length2) {
                abstractC3745f.x(jArr[i10]);
                i10++;
            }
            abstractC3745f.p();
        }

        @Override // Z6.AbstractC1130a
        public final J6.n<?> q(InterfaceC0893c interfaceC0893c, Boolean bool) {
            return new f(this, interfaceC0893c, bool);
        }

        @Override // Z6.AbstractC1130a
        public final void r(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            for (long j10 : (long[]) obj) {
                abstractC3745f.x(j10);
            }
        }
    }

    @K6.a
    public static class g extends h<short[]> {
        static {
            a7.o oVar = a7.o.e;
            Class cls = Short.TYPE;
            oVar.getClass();
            a7.o.n(cls);
        }

        @Override // J6.n
        public final boolean d(J6.C c6, Object obj) {
            return ((short[]) obj).length == 0;
        }

        @Override // J6.n
        public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            short[] sArr = (short[]) obj;
            int i10 = 0;
            if (sArr.length == 1 && p(c6)) {
                int length = sArr.length;
                while (i10 < length) {
                    abstractC3745f.w(sArr[i10]);
                    i10++;
                }
                return;
            }
            abstractC3745f.K(sArr);
            int length2 = sArr.length;
            while (i10 < length2) {
                abstractC3745f.w(sArr[i10]);
                i10++;
            }
            abstractC3745f.p();
        }

        @Override // Z6.AbstractC1130a
        public final J6.n<?> q(InterfaceC0893c interfaceC0893c, Boolean bool) {
            return new g(this, interfaceC0893c, bool);
        }

        @Override // Z6.AbstractC1130a
        public final void r(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
            for (short s9 : (short[]) obj) {
                abstractC3745f.w(s9);
            }
        }
    }

    public static abstract class h<T> extends AbstractC1130a<T> {
        @Override // X6.h
        public final X6.h<?> o(U6.h hVar) {
            return this;
        }
    }

    static {
        HashMap<String, J6.n<?>> map = new HashMap<>();
        f10436a = map;
        map.put(boolean[].class.getName(), new a(boolean[].class));
        map.put(byte[].class.getName(), new C1135f(byte[].class));
        map.put(char[].class.getName(), new b(char[].class));
        map.put(short[].class.getName(), new g(short[].class));
        map.put(int[].class.getName(), new e(int[].class));
        map.put(long[].class.getName(), new f(long[].class));
        map.put(float[].class.getName(), new d(float[].class));
        map.put(double[].class.getName(), new c(double[].class));
    }
}
