package com.xiaomi.cam.watermark;

import A.C0589l2;
import A.N2;
import Eg.J;
import We.h;
import We.j;
import Xe.k;
import Xe.m;
import Xe.q;
import Xe.u;
import Xe.w;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.core.view.ViewCompat;
import com.android.camera.log.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import n9.C3017b;
import n9.C3018c;
import n9.C3019d;
import n9.C3020e;
import n9.C3021f;
import n9.C3022g;
import n9.C3023h;
import n9.C3024i;
import rf.C3246d;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: com.xiaomi.cam.watermark.a$a, reason: collision with other inner class name */
    public static final class C0262a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Integer> f18237a;
        public final C3246d b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C3246d f18238c;
        public final C3246d d;
        public final int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final j<Integer, Integer> f18239f;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: com.xiaomi.cam.watermark.a$a$a, reason: collision with other inner class name */
        public static final class EnumC0263a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final EnumC0263a f18240a;
            public static final EnumC0263a b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final EnumC0263a f18241c;
            public static final /* synthetic */ EnumC0263a[] d;

            static {
                EnumC0263a enumC0263a = new EnumC0263a("RED", 0);
                f18240a = enumC0263a;
                EnumC0263a enumC0263a2 = new EnumC0263a("GREEN", 1);
                b = enumC0263a2;
                EnumC0263a enumC0263a3 = new EnumC0263a("BLUE", 2);
                f18241c = enumC0263a3;
                d = new EnumC0263a[]{enumC0263a, enumC0263a2, enumC0263a3};
            }

            public EnumC0263a() {
                throw null;
            }

            public static EnumC0263a valueOf(String str) {
                return (EnumC0263a) Enum.valueOf(EnumC0263a.class, str);
            }

            public static EnumC0263a[] values() {
                return (EnumC0263a[]) d.clone();
            }
        }

        public C0262a(List<Integer> pixels) {
            j<Integer, Integer> jVar;
            l.f(pixels, "pixels");
            this.f18237a = pixels;
            Iterator<T> it = pixels.iterator();
            int i10 = 0;
            int i11 = 255;
            int i12 = 255;
            int i13 = 255;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                int i17 = (iIntValue >> 16) & 255;
                int i18 = (iIntValue >> 8) & 255;
                int i19 = iIntValue & 255;
                i11 = i17 < i11 ? i17 : i11;
                i14 = i17 > i14 ? i17 : i14;
                i12 = i18 < i12 ? i18 : i12;
                i15 = i18 > i15 ? i18 : i15;
                i13 = i19 < i13 ? i19 : i13;
                if (i19 > i16) {
                    i16 = i19;
                }
            }
            int[] iArr = {i11, i14, i12, i15, i13, i16};
            int i20 = iArr[0];
            C3246d c3246d = new C3246d(i20, iArr[1], 1);
            this.b = c3246d;
            int i21 = iArr[2];
            C3246d c3246d2 = new C3246d(i21, iArr[3], 1);
            this.f18238c = c3246d2;
            int i22 = iArr[4];
            C3246d c3246d3 = new C3246d(i22, iArr[5], 1);
            this.d = c3246d3;
            this.e = (c3246d3.b - i22) * (c3246d2.b - i21) * (c3246d.b - i20);
            List<Integer> list = this.f18237a;
            if (list.isEmpty()) {
                jVar = new j<>(0, 0);
            } else {
                Iterator<T> it2 = list.iterator();
                int i23 = 0;
                int i24 = 0;
                while (it2.hasNext()) {
                    int iIntValue2 = ((Number) it2.next()).intValue();
                    i10 += (iIntValue2 >> 16) & 255;
                    i23 += (iIntValue2 >> 8) & 255;
                    i24 += iIntValue2 & 255;
                }
                int size = list.size();
                jVar = new j<>(Integer.valueOf(size), Integer.valueOf(((i10 / size) << 16) | ViewCompat.MEASURED_STATE_MASK | ((i23 / size) << 8) | (i24 / size)));
            }
            this.f18239f = jVar;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f18242a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f18243c;
        public static final b d;
        public static final /* synthetic */ b[] e;

        static {
            b bVar = new b("ASCEND", 0);
            f18242a = bVar;
            b bVar2 = new b("DESCEND", 1);
            b = bVar2;
            b bVar3 = new b("CONVEX", 2);
            f18243c = bVar3;
            b bVar4 = new b("CONCAVE", 3);
            d = bVar4;
            e = new b[]{bVar, bVar2, bVar3, bVar4};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) e.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f18244a;
        public static final c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ c[] f18245c;

        static {
            c cVar = new c("HORIZONTAL", 0);
            f18244a = cVar;
            c cVar2 = new c("VERTICAL", 1);
            b = cVar2;
            f18245c = new c[]{cVar, cVar2};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f18245c.clone();
        }
    }

    public static final float a(a aVar, int i10) {
        return ((i10 & 255) * 0.114f) + (((i10 >> 8) & 255) * 0.587f) + (((i10 >> 16) & 255) * 0.299f);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: B */
    /* JADX DEBUG: Multi-variable search result rejected for r5v13, resolved type: A */
    /* JADX WARN: Multi-variable type inference failed */
    public static List b(a aVar, Bitmap bitmap, int i10, b bVar) {
        byte[] byteArray;
        Iterable iterableN0;
        List listN0;
        j jVar;
        l.f(bitmap, "bitmap");
        double width = ((double) bitmap.getWidth()) / ((double) bitmap.getHeight());
        int iSqrt = (int) Math.sqrt(((double) 4900) / width);
        int i11 = (int) (((double) iSqrt) * width);
        StringBuilder sbB = C0589l2.b(bitmap.getWidth(), bitmap.getHeight(), "calculateScaleSize: ", "x", " -> ");
        sbB.append(i11);
        sbB.append(" x ");
        sbB.append(iSqrt);
        Ag.a.l("ColorExtractor", sbB.toString());
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i11, iSqrt, false);
        l.e(bitmapCreateScaledBitmap, "createScaledBitmap(bitma…dth, scaledHeight, false)");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
                J.b(byteArrayOutputStream, null);
                l.e(byteArray, "{\n        ByteArrayOutpu…teArray()\n        }\n    }");
            } finally {
            }
        } catch (IOException e) {
            Log.e("ColorExtractor", N2.g("getBytes: ", e.getMessage()), new Object[0]);
            byteArray = new byte[0];
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
        l.e(bitmapDecodeByteArray, "decodeByteArray(jpeg, 0, jpeg.size)");
        int[] iArr = new int[i11 * iSqrt];
        bitmapDecodeByteArray.getPixels(iArr, 0, i11, 0, 0, i11, iSqrt);
        bitmapDecodeByteArray.recycle();
        List<Integer> listS = k.S(iArr);
        if (listS.isEmpty()) {
            return w.f10168a;
        }
        ArrayList arrayListC = m.C(new C0262a(listS));
        while (arrayListC.size() < i10) {
            if (arrayListC.size() > 1) {
                q.M(arrayListC, new C3020e());
            }
            C0262a c0262a = (C0262a) arrayListC.remove(0);
            List<Integer> list = c0262a.f18237a;
            if (list.size() < 2) {
                jVar = null;
            } else {
                C3246d c3246d = c0262a.b;
                int i12 = c3246d.b;
                int i13 = c3246d.f27963a;
                C3246d c3246d2 = c0262a.f18238c;
                int i14 = c3246d2.b;
                int i15 = c3246d2.f27963a;
                C3246d c3246d3 = c0262a.d;
                int iMax = Math.max(i12 - i13, Math.max(i14 - i15, c3246d3.b - c3246d3.f27963a));
                int iOrdinal = (iMax == c3246d.b - i13 ? C0262a.EnumC0263a.f18240a : iMax == c3246d2.b - i15 ? C0262a.EnumC0263a.b : C0262a.EnumC0263a.f18241c).ordinal();
                if (iOrdinal == 0) {
                    listN0 = u.n0(list, new C3017b());
                } else if (iOrdinal == 1) {
                    listN0 = u.n0(list, new C3018c());
                } else {
                    if (iOrdinal != 2) {
                        throw new h();
                    }
                    listN0 = u.n0(list, new C3019d());
                }
                int size = listN0.size() / 2;
                jVar = new j(new C0262a(listN0.subList(0, size)), new C0262a(listN0.subList(size, listN0.size())));
            }
            if (jVar == null) {
                break;
            }
            arrayListC.add(jVar.f9910a);
            arrayListC.add(jVar.b);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListC.iterator();
        while (it.hasNext()) {
            j<Integer, Integer> jVar2 = ((C0262a) it.next()).f18239f;
            if (jVar2 != null) {
                arrayList.add(jVar2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((Number) ((j) obj).f9910a).intValue() > 0) {
                arrayList2.add(obj);
            }
        }
        int iOrdinal2 = bVar.ordinal();
        if (iOrdinal2 == 0) {
            iterableN0 = u.n0(arrayList2, new C3021f(aVar));
        } else if (iOrdinal2 == 1) {
            iterableN0 = u.n0(arrayList2, new C3023h(aVar));
        } else if (iOrdinal2 == 2) {
            iterableN0 = c(u.n0(arrayList2, new C3022g(aVar)));
        } else {
            if (iOrdinal2 != 3) {
                throw new h();
            }
            iterableN0 = c(u.n0(arrayList2, new C3024i(aVar)));
        }
        List listO0 = u.o0(iterableN0, i10);
        ArrayList arrayList3 = new ArrayList(m.y(listO0, 10));
        Iterator it2 = listO0.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf(((Number) ((j) it2.next()).b).intValue()));
        }
        return arrayList3;
    }

    public static ArrayList c(List list) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            int i11 = i10 * 2;
            if (i11 >= size) {
                i11 = ((size * 2) - 1) - i11;
            }
            arrayList.add(list.get(i11));
        }
        return arrayList;
    }
}
