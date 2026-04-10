package b7;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: b7.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1358d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f11426a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f11427c;
    public e d;
    public f e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0188d f11428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f11429g;

    /* JADX INFO: renamed from: b7.d$a */
    public static final class a extends x<boolean[]> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // b7.x
        public final boolean[] a(int i10) {
            return new boolean[i10];
        }
    }

    /* JADX INFO: renamed from: b7.d$b */
    public static final class b extends x<byte[]> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // b7.x
        public final byte[] a(int i10) {
            return new byte[i10];
        }
    }

    /* JADX INFO: renamed from: b7.d$c */
    public static final class c extends x<double[]> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // b7.x
        public final double[] a(int i10) {
            return new double[i10];
        }
    }

    /* JADX INFO: renamed from: b7.d$d, reason: collision with other inner class name */
    public static final class C0188d extends x<float[]> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // b7.x
        public final float[] a(int i10) {
            return new float[i10];
        }
    }

    /* JADX INFO: renamed from: b7.d$e */
    public static final class e extends x<int[]> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // b7.x
        public final int[] a(int i10) {
            return new int[i10];
        }
    }

    /* JADX INFO: renamed from: b7.d$f */
    public static final class f extends x<long[]> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // b7.x
        public final long[] a(int i10) {
            return new long[i10];
        }
    }

    /* JADX INFO: renamed from: b7.d$g */
    public static final class g extends x<short[]> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // b7.x
        public final short[] a(int i10) {
            return new short[i10];
        }
    }

    public static C1357c a(Object obj) {
        return new C1357c(obj.getClass(), Array.getLength(obj), obj);
    }

    public static Object[] b(Object obj, Object[] objArr) {
        int length = objArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (objArr[i10] == obj) {
                if (i10 == 0) {
                    return objArr;
                }
                Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), length);
                System.arraycopy(objArr, 0, objArr2, 1, i10);
                objArr2[0] = obj;
                int i11 = i10 + 1;
                int i12 = length - i11;
                if (i12 > 0) {
                    System.arraycopy(objArr, i11, objArr2, i11, i12);
                }
                return objArr2;
            }
        }
        Object[] objArr3 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), length + 1);
        if (length > 0) {
            System.arraycopy(objArr, 0, objArr3, 1, length);
        }
        objArr3[0] = obj;
        return objArr3;
    }
}
