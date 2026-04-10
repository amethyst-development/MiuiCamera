package A;

import P5.C0996g;
import android.util.Size;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import mb.C2973a;
import w7.C3593b;

/* JADX INFO: renamed from: A.x3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0649x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList<Size> f426a = new ArrayList<>();
    public static final float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f427c;
    public static final b d;
    public static final c e;

    /* JADX INFO: renamed from: A.x3$a */
    public class a implements Comparator<Size> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(Size size, Size size2) {
            Size size3 = size;
            Size size4 = size2;
            if (size3 != null && size4 != null) {
                return Long.compare(Hg.g.a(size4), Hg.g.a(size3));
            }
            if (size4 == size3) {
                return 0;
            }
            return size3 == null ? 1 : -1;
        }
    }

    /* JADX INFO: renamed from: A.x3$b */
    public class b implements Comparator<Size> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(Size size, Size size2) {
            Size size3 = size;
            Size size4 = size2;
            if (size3 != null && size4 != null) {
                return Integer.compare(size4.getWidth(), size3.getWidth());
            }
            if (size4 == size3) {
                return 0;
            }
            return size3 == null ? 1 : -1;
        }
    }

    /* JADX INFO: renamed from: A.x3$c */
    public class c implements Comparator<Size> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(Size size, Size size2) {
            Size size3 = size;
            Size size4 = size2;
            if (size3 != null && size4 != null) {
                return Integer.compare(size4.getHeight(), size3.getHeight());
            }
            if (size4 == size3) {
                return 0;
            }
            return size3 == null ? 1 : -1;
        }
    }

    static {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        float[] fArr = {1.3333333f, 1.5f, 1.7777777f, 1.0f, 2.0f, 2.1666667f, 2.1111112f, 2.0833333f, 2.3722222f, 2.2222223f, 2.3333333f, 2.2777777f, 1.1273487f, 1.1523179f, 1.6f, 1.6666667f, 0.6106557f, 0.6327434f};
        b = fArr;
        c3593b.e.getClass();
        f427c = new a();
        d = new b();
        e = new c();
        Arrays.sort(fArr);
    }

    @JacocoForceIgnore
    public C0649x3() {
    }

    public static Size a(List list, float f10, int i10) {
        Size size;
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.addAll(list);
        arrayList.sort(f427c);
        Iterator it = arrayList.iterator();
        while (true) {
            size = null;
            if (!it.hasNext()) {
                break;
            }
            Size size2 = (Size) it.next();
            float fAbs = Math.abs(Hg.g.o(size2) - f10);
            long jA = Hg.g.a(size2);
            if (C3593b.C0436b.f29857a.e.x1()) {
                long j10 = i10;
                if (((j10 <= 0 || jA <= j10) ? size2 : null) == null) {
                    continue;
                }
            }
            if (fAbs < 0.02d) {
                long j11 = i10;
                if (j11 <= 0 || jA <= j11) {
                    size = size2;
                }
            }
        }
        if (size == null) {
            return new Size(0, 0);
        }
        Locale locale = Locale.ENGLISH;
        Log.w("PictureSizeMg", C0644w3.j("find normal accuracy size: ", size), new Object[0]);
        return size;
    }

    public static Size b(float f10, List list) {
        Size sizeA;
        if (list.isEmpty()) {
            return new Size(0, 0);
        }
        float[] fArr = b;
        int length = fArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                sizeA = null;
                break;
            }
            float f11 = fArr[i10];
            if (Math.abs(f10 - f11) < 0.02d) {
                sizeA = a(list, f11, 0);
                break;
            }
            i10++;
        }
        return (sizeA == null || Hg.g.s(sizeA)) ? (Size) list.get(0) : sizeA;
    }

    public static Size c(int i10, List list) {
        return (list == null || list.isEmpty()) ? new Size(0, 0) : b(C2973a.b(com.android.camera.data.data.j.s(i10)), list);
    }

    public static Size d(List<Size> list, float f10, int i10) {
        float f11;
        if (list.isEmpty()) {
            return new Size(0, 0);
        }
        float[] fArr = b;
        int length = fArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                f11 = -1.0f;
                break;
            }
            f11 = fArr[i11];
            if (Math.abs(f10 - f11) < 0.02d) {
                break;
            }
            i11++;
        }
        return f11 == -1.0f ? new Size(0, 0) : a(list, f10, i10);
    }

    public static Size e(List<Size> list, int i10, int i11, C0996g c0996g) {
        g(list, 0, 0, i10, i11, c0996g);
        return c(i10, f426a);
    }

    public static Size f(int i10, List list) {
        if (list == null || list.isEmpty()) {
            return new Size(0, 0);
        }
        float fB = C2973a.b(com.android.camera.data.data.j.s(i10));
        Size size = (Size) list.get(0);
        Iterator it = list.iterator();
        float f10 = 10.0f;
        while (it.hasNext()) {
            Size size2 = (Size) it.next();
            float fAbs = Math.abs(Hg.g.o(size2) - fB);
            if (fAbs < f10) {
                size = size2;
                f10 = fAbs;
            } else if (fAbs == f10 && Hg.g.a(size2) > Hg.g.a(size)) {
                size = size2;
            }
        }
        return (size == null || Hg.g.s(size)) ? (Size) list.get(0) : size;
    }

    public static void g(List<Size> list, int i10, int i11, int i12, int i13, C0996g c0996g) {
        String strG;
        List<Size> listSubList = list;
        ArrayList<Size> arrayList = f426a;
        arrayList.clear();
        if (listSubList == null || list.size() == 0) {
            throw new IllegalArgumentException("The supported picture size list return from hal is null!");
        }
        list.sort(i10 != 1 ? i10 != 2 ? f427c : e : d);
        if (i11 != 0) {
            int size = list.size();
            int i14 = 0;
            for (Size size2 : list) {
                if ((i10 != 1 ? i10 != 2 ? Hg.g.a(size2) : size2.getHeight() : size2.getWidth()) <= i11) {
                    break;
                } else {
                    i14++;
                }
            }
            listSubList = list.subList(i14, size);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (float f10 : b) {
            Size sizeA = a(listSubList, f10, 0);
            if (!Hg.g.s(sizeA)) {
                arrayList.add(sizeA);
                linkedHashMap.put(Float.valueOf(f10), sizeA);
            }
        }
        if (arrayList.size() == 0) {
            throw new IllegalArgumentException("Not find the desire picture sizes!");
        }
        b0.U u10 = (b0.U) Z.a.a().v(b0.U.class);
        u10.getClass();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (1 == i13) {
            c3593b.getClass();
            strG = "4x3";
        } else {
            c3593b.e.getClass();
            strG = P9.B.g(-1898253120, "\uf4f4\uf4b8\uf4f3");
        }
        HashMap map = u10.f11227a;
        Integer numValueOf = Integer.valueOf(i12);
        if (linkedHashMap.get(Float.valueOf(C2973a.b(strG))) == null) {
            strG = "16x9";
        }
        map.put(numValueOf, strG);
        u10.m(i12, i13, c0996g);
    }
}
