package v3;

import A.B2;
import A.C0589l2;
import A.C0644w3;
import A.C0649x3;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfiguration;
import android.text.TextUtils;
import android.util.Size;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogP;
import d6.C2215h;
import d6.J;
import d6.K;
import e6.C2260d;
import f0.b0;
import f0.u0;
import j6.C2796a;
import j6.C2797b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import mb.C2973a;
import r9.C3231b;
import s0.C3290b;
import s0.C3294f;
import s3.InterfaceC3314j;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: v3.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3470n {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Size f28978A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Size f28979B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Size f28980C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f28981D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Size f28982E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public Size f28983F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public a f28984G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public HashMap f28985H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Size f28986a;
    public Size b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Size f28987c;
    public Size d;
    public Size e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Size f28988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Size f28989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Size f28990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Size f28991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Size f28992j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Size f28993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Size f28994l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Size f28995m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Size f28996n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Size f28997o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Size f28998p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Size f28999q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Size f29000r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Size f29001s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Size f29002t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Size f29003u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Size f29004v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Size f29005w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Size f29006x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Size f29007y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Size f29008z;

    /* JADX INFO: renamed from: v3.n$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29009a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29010c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f29011f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f29012g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f29013h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f29014i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f29015j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int[] f29016k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f29017l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f29018m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f29019n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f29020o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public C0996g f29021p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public AbstractC0984a f29022q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f29023r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f29024s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f29025t;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: v3.n$b */
    public static final class b {

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public static final b f29026V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public static final b f29027W;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public static final b f29028Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public static final b f29029Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f29030a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public static final b f29031a0;
        public static final b b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public static final /* synthetic */ b[] f29032b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f29033c;
        public static final b d;
        public static final b e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f29034f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f29035g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final b f29036h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f29037i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final b f29038j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final b f29039k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f29040l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final b f29041m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final b f29042n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final b f29043o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f29044p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f29045q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final b f29046r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final b f29047s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final b f29048t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final b f29049u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final b f29050w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final b f29051x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final b f29052y;

        static {
            b bVar = new b("PictureSize", 0);
            f29030a = bVar;
            b bVar2 = new b("PreviewSize", 1);
            b = bVar2;
            b bVar3 = new b("UltraWidePictureSize", 2);
            f29033c = bVar3;
            b bVar4 = new b("RawSizeOfUltraWide", 3);
            d = bVar4;
            b bVar5 = new b("FakeSatUltraWidePictureSize", 4);
            e = bVar5;
            b bVar6 = new b("FakeSatUltraWideOutputSize", 5);
            f29034f = bVar6;
            b bVar7 = new b("WidePictureSize", 6);
            f29035g = bVar7;
            b bVar8 = new b("RawSizeOfWide", 7);
            f29036h = bVar8;
            b bVar9 = new b("FakeSatWidePictureSize", 8);
            f29037i = bVar9;
            b bVar10 = new b("FakeSatWideOutputSize", 9);
            f29038j = bVar10;
            b bVar11 = new b("BinningSrData", 10);
            f29039k = bVar11;
            b bVar12 = new b("TelePictureSize", 11);
            f29040l = bVar12;
            b bVar13 = new b("RawSizeOfTele", 12);
            f29041m = bVar13;
            b bVar14 = new b("FakeSatTelePictureSize", 13);
            f29042n = bVar14;
            b bVar15 = new b("FakeSatTeleOutputSize", 14);
            f29043o = bVar15;
            b bVar16 = new b("UltraTelePictureSize", 15);
            f29044p = bVar16;
            b bVar17 = new b("RawSizeOfUltraTele", 16);
            f29045q = bVar17;
            b bVar18 = new b("FakeSatUltraTelePictureSize", 17);
            f29046r = bVar18;
            b bVar19 = new b("FakeSatUltraTeleOutputSize", 18);
            f29047s = bVar19;
            b bVar20 = new b("MacroPictureSize", 19);
            f29048t = bVar20;
            b bVar21 = new b("RawSizeOfMacro", 20);
            f29049u = bVar21;
            b bVar22 = new b("FrontWidePictureSize", 21);
            f29050w = bVar22;
            b bVar23 = new b("FrontUltraWidePictureSize", 22);
            f29051x = bVar23;
            b bVar24 = new b("YuvTuningBufferSize", 23);
            f29052y = bVar24;
            b bVar25 = new b("RawTuningBufferSize", 24);
            f29026V = bVar25;
            b bVar26 = new b("SensorRawImageSize", 25);
            f29027W = bVar26;
            b bVar27 = new b("AlgorithmPreviewSize", 26);
            f29028Y = bVar27;
            b bVar28 = new b("AlgorithmPreviewFormat", 27);
            f29029Z = bVar28;
            b bVar29 = new b("LivePhotoVideoSize", 28);
            f29031a0 = bVar29;
            f29032b0 = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14, bVar15, bVar16, bVar17, bVar18, bVar19, bVar20, bVar21, bVar22, bVar23, bVar24, bVar25, bVar26, bVar27, bVar28, bVar29};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f29032b0.clone();
        }
    }

    public static Size a(InterfaceC3314j interfaceC3314j) {
        C0996g capabilities = interfaceC3314j.getCapabilities();
        if (capabilities.f7302i0 == null) {
            J<CameraCharacteristics.Key<int[]>> j10 = C2215h.g2;
            boolean zB0 = capabilities.B0(j10.b());
            CameraCharacteristics cameraCharacteristics = capabilities.d;
            capabilities.f7302i0 = C0996g.b(zB0 ? C0996g.c((int[]) K.g(cameraCharacteristics, j10, K.f20871a)) : (Size[]) cameraCharacteristics.get(CameraCharacteristics.JPEG_AVAILABLE_THUMBNAIL_SIZES));
        }
        ArrayList<Size> arrayList = capabilities.f7302i0;
        double width = ((double) interfaceC3314j.L().getWidth()) / ((double) interfaceC3314j.L().getHeight());
        Size size = null;
        if (arrayList == null || arrayList.isEmpty()) {
            Log.w("LoadStreamSizeBase", "null thumbnail size list", new Object[0]);
        } else {
            double d = 0.0d;
            for (Size size2 : arrayList) {
                if (size2.getWidth() != 0 && size2.getHeight() != 0) {
                    double width2 = ((double) size2.getWidth()) / ((double) size2.getHeight());
                    double dAbs = Math.abs(width2 - width);
                    double d10 = d - width;
                    if (dAbs <= Math.abs(d10) || dAbs <= 0.001d) {
                        if (size == null || dAbs < Math.abs(d10) || size2.getWidth() > size.getWidth()) {
                            size = size2;
                            d = width2;
                        }
                    }
                }
            }
            if (size == null) {
                Log.w("LoadStreamSizeBase", "No thumbnail size match the aspect ratio", new Object[0]);
                for (Size size3 : arrayList) {
                    if (size == null || size3.getWidth() > size.getWidth()) {
                        size = size3;
                    }
                }
            }
        }
        return size;
    }

    public static Size c(Size size) {
        int width;
        int height;
        if (size.getWidth() > C3294f.f28102h || size.getWidth() < 720) {
            int iMin = C3294f.f28102h;
            int iMin2 = C3294f.f28103i;
            boolean z4 = C3593b.f29847h;
            int[] iArrF0 = C3593b.C0436b.f29857a.e.f0();
            if (iArrF0 != null && iArrF0.length == 2) {
                iMin = Math.min(iArrF0[0], C3294f.f28102h);
                iMin2 = Math.min(iArrF0[1], C3294f.f28103i);
            }
            int i10 = iMin2;
            width = iMin;
            height = i10;
        } else {
            width = size.getWidth();
            height = size.getHeight();
        }
        return new Size(width, height);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Size d(int i10, int i11, List list, float f10, Size size, boolean z4) {
        boolean z7;
        boolean z10;
        String str;
        Size size2;
        Log.d("LoadStreamSizeBase", "getOptimalPreviewSize downgrade = false, cameraId = " + i11 + ", targetRatio = " + f10 + ", maxSize = " + size, new Object[0]);
        Size size3 = null;
        if (list == null) {
            Log.w("LoadStreamSizeBase", "null preview size list", new Object[0]);
            return null;
        }
        boolean z11 = C3593b.f29847h;
        int iY5 = C3593b.C0436b.f29857a.e.y5();
        if (iY5 == 0) {
            z7 = false;
        } else {
            boolean z12 = i11 == F3.f.T().m();
            if (C3294f.f28104j < 1080) {
                iY5 &= -15;
            }
            if ((iY5 & (z12 ? 2 : 1)) != 0) {
                z7 = true;
            }
        }
        Point point = new Point(C3294f.f28104j, z7 ? Math.min(C3294f.f28105k, 1920) : C3294f.f28105k);
        double d = f10;
        int iRound = Math.round(1080 * ((float) (d + 0.02d)));
        boolean z13 = C3290b.b() || C3294f.f28109o || C3290b.N() || C3290b.P();
        if (C3294f.f28104j > C3294f.f28105k) {
            u0 u0Var = (u0) Z.a.i().v(u0.class);
            boolean z14 = u0Var != null && u0Var.b() == 3;
            point.x = z14 ? C3294f.f28104j : 1080;
            if (z14) {
                iRound = C3294f.f28105k;
            }
            point.y = iRound;
        } else {
            int i12 = point.x;
            if (i12 > 1080) {
                if (!z13) {
                    iRound = (int) Math.ceil(((double) (point.y * 1080)) / ((double) i12));
                }
                point.y = iRound;
                point.x = 1080;
            }
        }
        Log.d("LoadStreamSizeBase", "getOptimalPreviewSize point " + point + ", width 1080", new Object[0]);
        if (size != null) {
            if (point.x > size.getHeight() || point.y > size.getWidth()) {
                double d10 = ((double) point.y) / ((double) point.x);
                int iMin = Math.min(size.getWidth(), size.getHeight());
                point.x = iMin;
                point.y = (int) (d10 * ((double) iMin));
            }
            z10 = false;
        } else {
            z10 = z7;
        }
        Integer numValueOf = Integer.valueOf(i10);
        Integer numValueOf2 = Integer.valueOf(i11);
        if (Math.abs(f10 - 1.0f) < 0.02d) {
            str = "1x1";
        } else if (Math.abs(f10 - 1.1273487f) < 0.02d) {
            str = "9x8";
        } else if (Math.abs(f10 - 1.5f) < 0.02d) {
            str = "3x2";
        } else if (Math.abs(f10 - 1.1523179f) < 0.02d) {
            str = "7x6";
        } else {
            double d11 = d - 1.7777777777777777d;
            if (Math.abs(d - 1.3333333333333333d) > Math.abs(d11)) {
                double d12 = d - 2.2777777777777777d;
                if (Math.abs(d12) > Math.abs(d - 2.3333333333333335d)) {
                    str = "21x9";
                } else {
                    double d13 = d - 2.2222222222222223d;
                    if (Math.abs(d13) > Math.abs(d12)) {
                        str = "20.5x9";
                    } else {
                        double d14 = d - 2.1666666666666665d;
                        if (Math.abs(d14) > Math.abs(d13)) {
                            str = "20x9";
                        } else {
                            double d15 = d - 2.0d;
                            if (Math.abs(d15) > Math.abs(d14)) {
                                str = "19.5x9";
                            } else if (Math.abs(d11) > Math.abs(d15)) {
                                str = "18x9";
                            } else if (Math.abs(d - 2.0833333333333335d) < Math.abs(d11)) {
                                str = "18.75x9";
                            } else {
                                double d16 = d - 1.6666666666666667d;
                                str = Math.abs(d - 1.6d) < Math.abs(d16) ? "16x10" : Math.abs(d16) < Math.abs(d11) ? "15x9" : "16x9";
                            }
                        }
                    }
                }
            } else {
                str = "4x3";
            }
        }
        Object[] objArr = {"BestPreviewSize", numValueOf, numValueOf2, str, Boolean.FALSE, size, Boolean.valueOf(z4), Integer.valueOf(point.x), Integer.valueOf(point.y), Boolean.valueOf(z10)};
        L3.c cVar = L3.c.b;
        StringBuilder sb2 = new StringBuilder();
        for (int i13 = 0; i13 < 10; i13++) {
            sb2.append(objArr[i13]);
            sb2.append("_");
        }
        String string = sb2.toString();
        L3.c cVarC = L3.c.c();
        String string2 = ((String) cVarC.a("", string)).toString();
        if (TextUtils.isEmpty(string2)) {
            size2 = null;
        } else {
            try {
                size2 = Size.parseSize(string2);
            } catch (Exception unused) {
                cVarC.remove(string);
                size2 = null;
            }
        }
        if (size2 != null && list.contains(size2)) {
            Locale locale = Locale.ENGLISH;
            Log.d("LoadStreamSizeBase", "CameraCache key: " + string + ", find best PreviewSize " + size2, new Object[0]);
            return size2;
        }
        ArrayList<Size> arrayList = C0649x3.f426a;
        Iterator it = list.iterator();
        Size size4 = null;
        double d17 = Double.MAX_VALUE;
        double d18 = Double.MAX_VALUE;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Size size5 = (Size) it.next();
            double width = ((double) size5.getWidth()) / ((double) size5.getHeight());
            Log.d("LoadStreamSizeBase", "getOptimalPreviewSize: height:" + size5.getHeight() + " width: " + size5.getWidth() + " ratio:" + width, new Object[0]);
            if (((size != null && Math.min(size.getWidth(), size.getHeight()) <= 500) || Math.min(size5.getWidth(), size5.getHeight()) >= 500) && Math.abs(width - d) <= 0.02d) {
                if (!z10 || (point.x > size5.getHeight() && point.y > size5.getWidth())) {
                    int iAbs = Math.abs(point.y - size5.getWidth()) + Math.abs(point.x - size5.getHeight());
                    if (iAbs == 0) {
                        C3593b.C0436b.f29857a.e.getClass();
                        size4 = size5;
                        size3 = size4;
                        break;
                    }
                    if (size5.getHeight() <= point.x && size5.getWidth() <= point.y) {
                        double d19 = iAbs;
                        if (d19 < d17) {
                            d17 = d19;
                            size4 = size5;
                        }
                    }
                    double d20 = iAbs;
                    if (d20 < d18) {
                        C3593b.C0436b.f29857a.e.getClass();
                        d18 = d20;
                        size3 = size5;
                    }
                } else {
                    Log.e("LoadStreamSizeBase", "getOptimalPreviewSize: " + size5 + " | " + point, new Object[0]);
                }
            }
        }
        if (size4 == null) {
            size4 = size3;
        }
        if (size4 == null) {
            Log.w("LoadStreamSizeBase", String.format(Locale.ENGLISH, "no preview size match the aspect ratio: %.2f", Float.valueOf(f10)), new Object[0]);
            Iterator it2 = list.iterator();
            double d21 = Double.MAX_VALUE;
            while (it2.hasNext()) {
                Size size6 = (Size) it2.next();
                double dAbs = Math.abs(point.y - size6.getWidth()) + Math.abs(point.x - size6.getHeight());
                if (dAbs < d21) {
                    size4 = size6;
                    d21 = dAbs;
                }
            }
        }
        if (size4 != null) {
            Locale locale2 = Locale.ENGLISH;
            Log.i("LoadStreamSizeBase", B2.e(size4.getWidth(), size4.getHeight(), "best preview size: ", "x"), new Object[0]);
            cVarC.b(string, size4.toString());
        }
        return size4;
    }

    public static Size e(List<Size> list, double d, int i10, int i11) {
        Size size = null;
        if (list == null) {
            Log.e("LoadStreamSizeBase", "null size list", new Object[0]);
            return null;
        }
        Size size2 = null;
        for (Size size3 : list) {
            if (Math.abs((((double) size3.getWidth()) / ((double) size3.getHeight())) - d) <= 0.02d && (size2 == null || size3.getWidth() > size2.getWidth())) {
                if (size3.getWidth() <= i10 && size3.getHeight() <= i11) {
                    size2 = size3;
                }
            }
        }
        if (size2 != null) {
            return size2;
        }
        Log.w("LoadStreamSizeBase", "No picture size match the aspect ratio", new Object[0]);
        ArrayList<Size> arrayList = new ArrayList();
        double d10 = Double.MAX_VALUE;
        for (Size size4 : list) {
            double dAbs = Math.abs((((double) size4.getWidth()) / ((double) size4.getHeight())) - d);
            if (dAbs < d10) {
                arrayList.clear();
                arrayList.add(size4);
                d10 = dAbs;
            } else if (dAbs == d10) {
                arrayList.add(size4);
            }
        }
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MAX_VALUE;
        for (Size size5 : arrayList) {
            int iAbs = Math.abs(size5.getWidth() - i10);
            int iAbs2 = Math.abs(size5.getHeight() - i11);
            if (iAbs < i12 || (iAbs == i12 && iAbs2 < i13)) {
                size = size5;
                i12 = iAbs;
                i13 = iAbs2;
            }
        }
        return size;
    }

    public final Size b(List<Size> list) {
        Rect rectD = C0998h.d(this.f28984G.f29021p);
        Log.d("LoadStreamSizeBase", "getLimitSize: maxSize = " + rectD.width() + "x" + rectD.height(), new Object[0]);
        int iHeight = rectD.height() * rectD.width();
        a aVar = this.f28984G;
        C0649x3.g(list, 0, iHeight, aVar.d, aVar.f29017l, aVar.f29021p);
        return C0649x3.c(this.f28984G.d, C0649x3.f426a);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Size f(@NonNull Size size, boolean z4, int i10) {
        Size sizeK;
        boolean z7;
        int[] iArr;
        C0996g c0996g = this.f28984G.f29021p;
        if (!com.android.camera.data.data.j.T()) {
            if (!z4) {
                if (this.f28984G.d == 171 && C0998h.q2(c0996g) && !this.f28984G.f29020o) {
                    List<Size> listI = i(i10);
                    String strS = com.android.camera.data.data.j.s(this.f28984G.d);
                    boolean z10 = this.f28984G.f29023r;
                    c0996g.getClass();
                    J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f20881A1;
                    Size sizeE0 = null;
                    if (c0996g.B0(j10.b()) || c0996g.B0(C2215h.f20925J1.b())) {
                        z7 = z10 && c0996g.B0(d6.s.f21221E.b());
                        HashMap<Boolean, int[]> map = c0996g.f7361p6;
                        if (map.containsKey(Boolean.valueOf(z7))) {
                            iArr = map.get(Boolean.valueOf(z7));
                        } else {
                            if (z7) {
                                j10 = C2215h.f20925J1;
                            }
                            int[] iArr2 = (int[]) K.g(c0996g.d, j10, 47806);
                            map.put(Boolean.valueOf(z7), iArr2);
                            iArr = iArr2;
                        }
                    } else {
                        iArr = null;
                    }
                    Size[] sizeArrC = C0996g.c(iArr);
                    if (sizeArrC == null || sizeArrC.length < 3) {
                        Log.d("CameraCapabilities", "could not get optimal picture size", new Object[0]);
                    } else {
                        sizeE0 = C0996g.E0(strS, sizeArrC);
                        if (sizeE0 == null) {
                            Log.d("CameraCapabilities", "not supported picture size in portrait, ratio ".concat(strS), new Object[0]);
                        }
                    }
                    size = sizeE0 != null ? sizeE0 : C0649x3.c(this.f28984G.d, listI);
                } else if (j()) {
                    size = b(i(i10));
                } else {
                    a aVar = this.f28984G;
                    boolean zA = C3464h.a(aVar.f29021p, aVar.f29010c, aVar.f29014i);
                    List<Size> listI2 = i(i10);
                    if (com.android.camera.data.data.j.X() || zA) {
                        size = C0649x3.c(this.f28984G.d, listI2);
                        if (com.android.camera.data.data.j.X() && !Z.a.i().B() && C0998h.u2(c0996g) && (sizeK = C0998h.K(c0996g)) != null) {
                        }
                    } else {
                        boolean z11 = C3593b.f29847h;
                        C3593b c3593b = C3593b.C0436b.f29857a;
                        if (c3593b.Y0()) {
                            int iN1 = c3593b.e.n1();
                            a aVar2 = this.f28984G;
                            C0649x3.g(listI2, 1, iN1, aVar2.d, aVar2.f29017l, aVar2.f29021p);
                            size = C0649x3.c(this.f28984G.d, C0649x3.f426a);
                            Log.d("LoadStreamSizeBase", C0644w3.j("updateSize: isLimitMaxWidth output size to: ", size), new Object[0]);
                        }
                        if (com.android.camera.data.data.j.X()) {
                        }
                    }
                }
            }
            if (this.f28984G.f29012g) {
                this.f28978A = (Size) this.f28985H.get(b.f29030a);
                Size size2 = this.f28991i;
                if (size2 != null) {
                    this.f28978A = size2;
                }
            }
            return size;
        }
        int iMin = Math.min(size.getWidth(), size.getHeight());
        boolean z12 = C3593b.f29847h;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        c3593b2.getClass();
        z7 = (C3594c.f29863i || c3593b2.e.P1()) && this.f28984G.f29020o;
        List<Size> listI3 = i(i10);
        ArrayList<Size> arrayList = C0649x3.f426a;
        if (listI3 == null || listI3.isEmpty()) {
            sizeK = new Size(0, 0);
        } else {
            int width = 0;
            for (Size size3 : listI3) {
                if (size3.getWidth() == size3.getHeight() && (iMin <= 0 || iMin >= size3.getWidth() || z7)) {
                    if (width < size3.getWidth()) {
                        width = size3.getWidth();
                    }
                }
            }
            sizeK = new Size(width, width);
        }
        if (Hg.g.s(sizeK)) {
            Log.w("LoadStreamSizeBase", B2.e(iMin, iMin, "updateSize: Could not find a proper squared Jpeg size, defaults to: ", "x"), new Object[0]);
            sizeK = new Size(iMin, iMin);
        } else if (C3594c.f29863i && this.f28984G.f29011f && sizeK.getHeight() > iMin) {
            Log.w("LoadStreamSizeBase", B2.e(iMin, iMin, "updateSize: force reset HEIF output size to: ", "x"), new Object[0]);
            sizeK = new Size(iMin, iMin);
        }
        size = sizeK;
        if (this.f28984G.f29012g) {
        }
        return size;
    }

    public void g() {
    }

    @JacocoForceIgnore
    public final Size h() {
        Size size;
        a aVar = this.f28984G;
        int i10 = aVar.f29018m;
        if (i10 == 1) {
            size = aVar.f29019n ? this.f29003u : this.f29001s;
        } else if (i10 == 2) {
            size = aVar.f29019n ? this.f29002t : this.f28998p;
        } else if (i10 == 3) {
            size = this.f29000r;
        } else if (i10 != 4) {
            Log.e("LoadStreamSizeBase", C0644w3.i("getSatPictureSize: unexpected satMasterCameraId ", i10), new Object[0]);
            size = this.f28998p;
        } else {
            size = this.f28999q;
        }
        Locale locale = Locale.ENGLISH;
        Log.d("LoadStreamSizeBase", "getSatPictureSize: activeCameraId = " + i10 + ", size = " + size, new Object[0]);
        return size;
    }

    public final List<Size> i(int i10) {
        C0996g c0996g = this.f28984G.f29021p;
        if (!C2796a.c(i10)) {
            return c0996g.b0(256, c0996g.b);
        }
        if (C3594c.f29863i && this.f28984G.f29011f) {
            return c0996g.b0(35, c0996g.b);
        }
        if (c0996g != null) {
            J<CameraCharacteristics.Key<StreamConfiguration[]>> j10 = C2215h.f20924J0;
            if (c0996g.B0(j10.b())) {
                if (c0996g.f7262c2 == null) {
                    StreamConfiguration[] streamConfigurationArr = (StreamConfiguration[]) K.g(c0996g.d, j10, 57005);
                    c0996g.f7262c2 = new ArrayList();
                    if (streamConfigurationArr != null) {
                        HashSet hashSet = new HashSet(streamConfigurationArr.length);
                        for (StreamConfiguration streamConfiguration : streamConfigurationArr) {
                            if (streamConfiguration.isOutput()) {
                                hashSet.add(streamConfiguration.getSize());
                            }
                        }
                        c0996g.f7262c2.addAll(hashSet);
                    }
                    Locale locale = Locale.ENGLISH;
                    LogP.i("CameraCapabilities", "mSupportHeicOutputStream.size()=" + c0996g.f7262c2.size());
                }
                return c0996g.f7262c2;
            }
        }
        return c0996g.b0(i10, c0996g.b);
    }

    public final boolean j() {
        if (!this.f28984G.f29020o && !com.android.camera.data.data.j.X()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.l2()) {
                return true;
            }
        }
        return false;
    }

    public final void k(@NonNull List<Size> list, @NonNull Size size, double d) {
        if (this.f28984G.f29020o) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
        }
        if (com.android.camera.data.data.o.S()) {
            if (size == null) {
                throw new IllegalArgumentException("limitSize can not be null!");
            }
            if (list == null || list.isEmpty()) {
                Log.w("LoadStreamSizeBase", "null preview size list", new Object[0]);
            } else {
                int iE = Wb.f.e("algo_upgrade_index", 0);
                int size2 = list.size() - 1;
                int i10 = 0;
                while (true) {
                    if (size2 < 0) {
                        break;
                    }
                    Size size3 = list.get(size2);
                    if (Math.abs((((double) size3.getWidth()) / ((double) size3.getHeight())) - d) <= 0.02d && size3.getHeight() >= size.getHeight()) {
                        StringBuilder sbB = C0589l2.b(i10, iE, "getOcrAlgoSize: upgradeCount=", ", upgradeIndex=", ", size=");
                        sbB.append(size3);
                        Log.d("LoadStreamSizeBase", sbB.toString(), new Object[0]);
                        if (i10 >= iE) {
                            size = size3;
                            break;
                        }
                        i10++;
                    }
                    size2--;
                }
                Log.d("LoadStreamSizeBase", C0644w3.j("getOcrAlgoSize: ocrSize = ", size), new Object[0]);
            }
        }
        this.f28985H.put(b.f29028Y, size);
        this.f28985H.put(b.f29029Z, 35);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        b bVar;
        b bVar2;
        Size size;
        C0996g c0996g;
        int[] iArr;
        C0996g c0996gR;
        C0996g c0996gO;
        int i10;
        int i11;
        if (this.f28984G.f29016k == null) {
            return;
        }
        int i12 = 0;
        Log.d("LoadStreamSizeBase", V1.A.g(new StringBuilder("updateSize: [SAT]camera list: "), this.f28984G.f29016k), new Object[0]);
        int[] iArr2 = this.f28984G.f29016k;
        int length = iArr2.length;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            bVar = b.f29038j;
            bVar2 = b.f29037i;
            if (i13 >= length) {
                break;
            }
            int i15 = iArr2[i13];
            if (i15 == F3.f.T().A()) {
                C0996g c0996gW = F3.f.T().W();
                if (c0996gW != null) {
                    C0998h.M3(this.f28984G.e, c0996gW);
                    List<Size> listB0 = c0996gW.b0(this.f28984G.f29013h, c0996gW.b);
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    if (c3593b.e.h1() > 0) {
                        int iH1 = c3593b.e.h1();
                        a aVar = this.f28984G;
                        C0649x3.g(listB0, 1, iH1, aVar.f29013h, aVar.f29017l, aVar.f29021p);
                        this.f29001s = C0649x3.c(this.f28984G.f29013h, C0649x3.f426a);
                    } else {
                        a aVar2 = this.f28984G;
                        this.f29001s = C0649x3.e(listB0, aVar2.f29013h, aVar2.f29017l, aVar2.f29021p);
                    }
                    this.f28985H.put(b.f29033c, this.f29001s);
                    Log.d("LoadStreamSizeBase", "updateSize: [SAT]ultra wide picture size: " + this.f29001s, new Object[i12]);
                    if (this.f28984G.b) {
                        Size sizeF = C0649x3.f(this.f28984G.f29013h, c0996gW.b0(32, c0996gW.b));
                        this.f28996n = sizeF;
                        this.f28985H.put(b.d, sizeF);
                        Log.d("LoadStreamSizeBase", "updateSize: [SAT]ultra wide raw size: " + this.f28996n, new Object[i12]);
                    }
                    if (C0998h.Q0(c0996gW)) {
                        ArrayList arrayListB0 = C0998h.b0(c0996gW);
                        a aVar3 = this.f28984G;
                        Size sizeE = C0649x3.e(arrayListB0, aVar3.f29013h, aVar3.f29017l, aVar3.f29021p);
                        this.f28986a = sizeE;
                        this.f28985H.put(b.e, sizeE);
                        ArrayList arrayListA0 = C0998h.a0(c0996gW);
                        a aVar4 = this.f28984G;
                        Size sizeE2 = C0649x3.e(arrayListA0, aVar4.f29013h, aVar4.f29017l, aVar4.f29021p);
                        this.b = sizeE2;
                        this.f28985H.put(b.f29034f, sizeE2);
                        Locale locale = Locale.ENGLISH;
                        Log.d("LoadStreamSizeBase", "updateSize: [SAT]ultra wide fake size: " + this.f28986a + " -> " + this.b, new Object[i12]);
                        i11 = 1;
                    } else {
                        i11 = i12;
                    }
                    i14 |= i11;
                    iArr = iArr2;
                }
            } else if (i15 == F3.f.T().x()) {
                C0996g c0996gY = F3.f.T().Y();
                if (c0996gY != null) {
                    C0998h.M3(this.f28984G.e, c0996gY);
                    List<Size> listB02 = c0996gY.b0(this.f28984G.f29013h, c0996gY.b);
                    StringBuilder sb2 = new StringBuilder("updateSize: [SAT]wide picture size: ");
                    C3593b c3593b2 = C3593b.C0436b.f29857a;
                    if (c3593b2.Y0()) {
                        int iN1 = c3593b2.e.n1();
                        a aVar5 = this.f28984G;
                        iArr = iArr2;
                        C0649x3.g(listB02, 1, iN1, aVar5.d, aVar5.f29017l, aVar5.f29021p);
                        Size sizeC = C0649x3.c(this.f28984G.d, C0649x3.f426a);
                        this.f28998p = sizeC;
                        sb2.append(sizeC);
                        sb2.append(", width limit: ");
                        sb2.append(iN1);
                    } else {
                        iArr = iArr2;
                        a aVar6 = this.f28984G;
                        Size sizeE3 = C0649x3.e(listB02, aVar6.d, aVar6.f29017l, aVar6.f29021p);
                        this.f28998p = sizeE3;
                        sb2.append(sizeE3);
                    }
                    this.f28985H.put(b.f29035g, this.f28998p);
                    Log.d("LoadStreamSizeBase", sb2.toString(), new Object[0]);
                    if (this.f28984G.b) {
                        Size sizeF2 = C0649x3.f(this.f28984G.d, c0996gY.b0(32, c0996gY.b));
                        this.f28995m = sizeF2;
                        this.f28985H.put(b.f29036h, sizeF2);
                        Log.d("LoadStreamSizeBase", "updateSize: [SAT]wide raw size: " + this.f28995m, new Object[0]);
                    }
                    if (C0998h.Q0(c0996gY)) {
                        ArrayList arrayListB02 = C0998h.b0(c0996gY);
                        a aVar7 = this.f28984G;
                        Size sizeE4 = C0649x3.e(arrayListB02, aVar7.d, aVar7.f29017l, aVar7.f29021p);
                        this.f28987c = sizeE4;
                        this.f28985H.put(bVar2, sizeE4);
                        ArrayList arrayListA02 = C0998h.a0(c0996gY);
                        a aVar8 = this.f28984G;
                        Size sizeE5 = C0649x3.e(arrayListA02, aVar8.d, aVar8.f29017l, aVar8.f29021p);
                        this.d = sizeE5;
                        this.f28985H.put(bVar, sizeE5);
                        Locale locale2 = Locale.ENGLISH;
                        Log.d("LoadStreamSizeBase", "updateSize: [SAT]wide fake size: " + this.f28987c + " -> " + this.d, new Object[0]);
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    C2260d c2260dF = C0998h.f(c0996gY);
                    C2260d c2260dF2 = C0998h.f(c0996gY);
                    b bVar3 = b.f29039k;
                    if (c2260dF2 == null || !c2260dF2.f21609a) {
                        this.f28985H.put(bVar3, null);
                    } else {
                        Log.d("LoadStreamSizeBase", "updateSize: " + c2260dF.toString(), new Object[0]);
                        List<Size> listB03 = c0996gY.b0(this.f28984G.f29013h, c0996gY.b);
                        a aVar9 = this.f28984G;
                        C0649x3.g(listB03, 1, c2260dF.b, aVar9.d, aVar9.f29017l, aVar9.f29021p);
                        int i16 = this.f28984G.d;
                        ArrayList<Size> arrayList = C0649x3.f426a;
                        Size sizeC2 = C0649x3.c(i16, arrayList);
                        a aVar10 = this.f28984G;
                        C0649x3.g(listB03, 1, c2260dF.f21610c, aVar10.d, aVar10.f29017l, aVar10.f29021p);
                        C0649x3.c(this.f28984G.d, arrayList);
                        c2260dF.e = sizeC2;
                        this.f28985H.put(bVar3, c2260dF);
                        Log.d("LoadStreamSizeBase", "updateSize: [SAT]wide binning sr size: " + sizeC2 + "->binningSrOutputSize", new Object[0]);
                    }
                    i14 |= i10;
                } else {
                    iArr = iArr2;
                    i10 = 0;
                    i14 |= i10;
                }
            } else {
                iArr = iArr2;
                if (i15 == F3.f.T().j()) {
                    C0996g c0996gV = F3.f.T().V();
                    if (c0996gV != null) {
                        C0998h.M3(this.f28984G.e, c0996gV);
                        List<Size> listB04 = c0996gV.b0(this.f28984G.f29013h, c0996gV.b);
                        a aVar11 = this.f28984G;
                        Size sizeE6 = C0649x3.e(listB04, aVar11.d, aVar11.f29017l, aVar11.f29021p);
                        this.f29000r = sizeE6;
                        this.f28985H.put(b.f29040l, sizeE6);
                        Log.d("LoadStreamSizeBase", "updateSize: [SAT]tele picture size: " + this.f29000r, new Object[0]);
                        if (this.f28984G.b) {
                            Size sizeF3 = C0649x3.f(this.f28984G.d, c0996gV.b0(32, c0996gV.b));
                            this.f28994l = sizeF3;
                            this.f28985H.put(b.f29041m, sizeF3);
                            Log.d("LoadStreamSizeBase", "updateSize: [SAT]tele raw size: " + this.f28994l, new Object[0]);
                        }
                        if (C0998h.Q0(c0996gV)) {
                            ArrayList arrayListB03 = C0998h.b0(c0996gV);
                            a aVar12 = this.f28984G;
                            Size sizeE7 = C0649x3.e(arrayListB03, aVar12.d, aVar12.f29017l, aVar12.f29021p);
                            this.e = sizeE7;
                            this.f28985H.put(b.f29042n, sizeE7);
                            ArrayList arrayListA03 = C0998h.a0(c0996gV);
                            a aVar13 = this.f28984G;
                            Size sizeE8 = C0649x3.e(arrayListA03, aVar13.d, aVar13.f29017l, aVar13.f29021p);
                            this.f28988f = sizeE8;
                            this.f28985H.put(b.f29043o, sizeE8);
                            Locale locale3 = Locale.ENGLISH;
                            Log.d("LoadStreamSizeBase", "updateSize: [SAT]tele fake size: " + this.e + " -> " + this.f28988f, new Object[0]);
                            i10 = 1;
                        }
                    }
                    i10 = 0;
                } else if (i15 == F3.f.T().s()) {
                    C0996g c0996gX = F3.f.T().X();
                    if (c0996gX != null) {
                        C0998h.M3(this.f28984G.e, c0996gX);
                        List<Size> listB05 = c0996gX.b0(this.f28984G.f29013h, c0996gX.b);
                        C3593b.C0436b.f29857a.e.getClass();
                        a aVar14 = this.f28984G;
                        Size sizeE9 = C0649x3.e(listB05, aVar14.d, aVar14.f29017l, aVar14.f29021p);
                        this.f28999q = sizeE9;
                        this.f28985H.put(b.f29044p, sizeE9);
                        Log.d("LoadStreamSizeBase", "updateSize: [SAT]ultra tele picture size: " + this.f28999q, new Object[0]);
                        if (this.f28984G.b) {
                            Size sizeF4 = C0649x3.f(this.f28984G.d, c0996gX.b0(32, c0996gX.b));
                            this.f28993k = sizeF4;
                            this.f28985H.put(b.f29045q, sizeF4);
                            Log.d("LoadStreamSizeBase", "updateSize: [SAT]ultra tele raw size: " + this.f28993k, new Object[0]);
                        }
                        if (C0998h.Q0(c0996gX)) {
                            ArrayList arrayListB04 = C0998h.b0(c0996gX);
                            a aVar15 = this.f28984G;
                            Size sizeE10 = C0649x3.e(arrayListB04, aVar15.d, aVar15.f29017l, aVar15.f29021p);
                            this.f28989g = sizeE10;
                            this.f28985H.put(b.f29046r, sizeE10);
                            ArrayList arrayListA04 = C0998h.a0(c0996gX);
                            a aVar16 = this.f28984G;
                            Size sizeE11 = C0649x3.e(arrayListA04, aVar16.d, aVar16.f29017l, aVar16.f29021p);
                            this.f28990h = sizeE11;
                            this.f28985H.put(b.f29047s, sizeE11);
                            Locale locale4 = Locale.ENGLISH;
                            Log.d("LoadStreamSizeBase", "updateSize: [SAT]ultra tele fake size: " + this.f28989g + " -> " + this.f28990h, new Object[0]);
                            i10 = 1;
                        }
                    }
                    i10 = 0;
                } else if (i15 == F3.f.T().h() && C3593b.C0436b.f29857a.e.R6()) {
                    F3.f fVarT = F3.f.T();
                    synchronized (fVarT) {
                        c0996gO = fVarT.O(fVarT.h());
                    }
                    if (c0996gO != null) {
                        C0998h.M3(this.f28984G.e, c0996gO);
                        List<Size> listB06 = c0996gO.b0(this.f28984G.f29013h, c0996gO.b);
                        a aVar17 = this.f28984G;
                        Size sizeE12 = C0649x3.e(listB06, aVar17.d, aVar17.f29017l, aVar17.f29021p);
                        this.f28997o = sizeE12;
                        this.f28985H.put(b.f29048t, sizeE12);
                        Log.d("LoadStreamSizeBase", "updateSize: [SAT]macro picture size: " + this.f28997o, new Object[0]);
                        if (this.f28984G.b) {
                            Size sizeF5 = C0649x3.f(this.f28984G.d, c0996gO.b0(32, c0996gO.b));
                            this.f28992j = sizeF5;
                            this.f28985H.put(b.f29049u, sizeF5);
                            Log.d("LoadStreamSizeBase", "updateSize: [SAT]macro raw size: " + this.f28992j, new Object[0]);
                        }
                    }
                } else if (i15 == F3.f.T().m()) {
                    C0996g c0996gS = F3.f.T().S();
                    if (c0996gS != null) {
                        C0998h.M3(this.f28984G.e, c0996gS);
                        List<Size> listB07 = c0996gS.b0(this.f28984G.f29013h, c0996gS.b);
                        StringBuilder sb3 = new StringBuilder("updateFrontSatSize: [SAT]front wide picture size: ");
                        C3593b c3593b3 = C3593b.C0436b.f29857a;
                        if (c3593b3.Y0()) {
                            int iN12 = c3593b3.e.n1();
                            a aVar18 = this.f28984G;
                            C0649x3.g(listB07, 1, iN12, aVar18.d, aVar18.f29017l, aVar18.f29021p);
                            Size sizeC3 = C0649x3.c(this.f28984G.d, C0649x3.f426a);
                            this.f29002t = sizeC3;
                            sb3.append(sizeC3);
                            sb3.append(", width limit: ");
                            sb3.append(iN12);
                        } else {
                            a aVar19 = this.f28984G;
                            Size sizeE13 = C0649x3.e(listB07, aVar19.d, aVar19.f29017l, aVar19.f29021p);
                            this.f29002t = sizeE13;
                            sb3.append(sizeE13);
                        }
                        this.f28985H.put(b.f29050w, this.f29002t);
                        Log.d("LoadStreamSizeBase", sb3.toString(), new Object[0]);
                    }
                } else if (i15 == F3.f.T().p() && (c0996gR = F3.f.T().R()) != null) {
                    C0998h.M3(this.f28984G.e, c0996gR);
                    List<Size> listB08 = c0996gR.b0(this.f28984G.f29013h, c0996gR.b);
                    C3593b c3593b4 = C3593b.C0436b.f29857a;
                    if (c3593b4.e.h1() > 0) {
                        int iH12 = c3593b4.e.h1();
                        a aVar20 = this.f28984G;
                        C0649x3.g(listB08, 1, iH12, aVar20.d, aVar20.f29017l, aVar20.f29021p);
                        this.f29003u = C0649x3.c(this.f28984G.d, C0649x3.f426a);
                    } else {
                        a aVar21 = this.f28984G;
                        this.f29003u = C0649x3.e(listB08, aVar21.d, aVar21.f29017l, aVar21.f29021p);
                    }
                    this.f28985H.put(b.f29051x, this.f29003u);
                    Log.d("LoadStreamSizeBase", "updateFrontSatUWSize: [SAT]front ultra wide picture size: " + this.f29003u, new Object[0]);
                }
                i14 |= i10;
            }
            i13++;
            iArr2 = iArr;
            i12 = 0;
        }
        if (i14 == 0 && (c0996g = this.f28984G.f29021p) != null && c0996g.k0()) {
            ArrayList arrayListB05 = C0998h.b0(this.f28984G.f29021p);
            a aVar22 = this.f28984G;
            Size sizeE14 = C0649x3.e(arrayListB05, aVar22.d, aVar22.f29017l, aVar22.f29021p);
            this.f28987c = sizeE14;
            this.f28985H.put(bVar2, sizeE14);
            ArrayList arrayListA05 = C0998h.a0(this.f28984G.f29021p);
            a aVar23 = this.f28984G;
            Size sizeE15 = C0649x3.e(arrayListA05, aVar23.d, aVar23.f29017l, aVar23.f29021p);
            this.d = sizeE15;
            this.f28985H.put(bVar, sizeE15);
            Locale locale5 = Locale.ENGLISH;
            Log.d("LoadStreamSizeBase", "updateSize: [SAT]fake wide size: " + this.f28987c + " -> " + this.d, new Object[0]);
        }
        this.f28985H.put(b.f29030a, h());
        Log.d("LoadStreamSizeBase", "updateSize: [SAT]picture size: " + h(), new Object[0]);
        a aVar24 = this.f28984G;
        if (aVar24.b) {
            int i17 = aVar24.f29018m;
            if (i17 == 1) {
                size = this.f28996n;
            } else if (i17 == 2) {
                size = this.f28995m;
            } else if (i17 == 3) {
                size = this.f28994l;
            } else if (i17 != 4) {
                Log.e("LoadStreamSizeBase", C0644w3.i("getSatRawSize: unexpected satMasterCameraId ", i17), new Object[0]);
                size = this.f28998p;
            } else {
                size = this.f28993k;
            }
            Locale locale6 = Locale.ENGLISH;
            Log.d("LoadStreamSizeBase", "getSatRawSize: activeCameraId = " + i17 + ", size = " + size, new Object[0]);
            this.f29007y = size;
            StringBuilder sb4 = new StringBuilder("updateSize: [SAT]raw size: ");
            sb4.append(this.f29007y);
            Log.d("LoadStreamSizeBase", sb4.toString(), new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m() {
        a aVar = this.f28984G;
        boolean z4 = aVar.f29010c;
        if (aVar.f29009a == 0) {
            if (com.android.camera.data.data.j.b0(aVar.d, aVar.f29021p) || (C0998h.D2(this.f28984G.f29021p) && com.android.camera.data.data.j.Q(this.f28984G.d))) {
                C0996g c0996g = this.f28984G.f29021p;
                List<Size> listB0 = c0996g.b0(32, c0996g.b);
                a aVar2 = this.f28984G;
                int i10 = aVar2.d;
                if (i10 == 167) {
                    C0996g c0996g2 = aVar2.f29021p;
                    Size size = null;
                    if (c0996g2.f7218V5 == null) {
                        J<CameraCharacteristics.Key<StreamConfiguration[]>> j10 = C2215h.f21131x;
                        StreamConfiguration[] streamConfigurationArr = c0996g2.B0(j10.b()) ? (StreamConfiguration[]) K.g(c0996g2.d, j10, 47806) : null;
                        if (streamConfigurationArr == null || streamConfigurationArr.length == 0) {
                            streamConfigurationArr = new StreamConfiguration[0];
                        }
                        c0996g2.f7218V5 = streamConfigurationArr;
                    }
                    StreamConfiguration[] streamConfigurationArr2 = c0996g2.f7218V5;
                    if (streamConfigurationArr2.length != 0) {
                        int length = streamConfigurationArr2.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                break;
                            }
                            StreamConfiguration streamConfiguration = streamConfigurationArr2[i11];
                            if (streamConfiguration.getFormat() == 32) {
                                size = streamConfiguration.getSize();
                                break;
                            }
                            i11++;
                        }
                    }
                    if (size != null) {
                        this.f29007y = size;
                    } else if (listB0 == null || listB0.size() == 0) {
                        Log.w("LoadStreamSizeBase", "updateSize: The supported raw size list return from hal is null!", new Object[0]);
                    } else {
                        a aVar3 = this.f28984G;
                        C0649x3.g(listB0, 0, 0, aVar3.d, aVar3.f29017l, aVar3.f29021p);
                        this.f29007y = C0649x3.b(1.3333333f, C0649x3.f426a);
                    }
                } else if (aVar2.f29012g) {
                    this.f29007y = C0649x3.f(this.f28984G.d, aVar2.f29021p.d0(32));
                    Log.d("LoadStreamSizeBase", "updateSize : The best sensor raw image size for cup capture " + this.f29007y, new Object[0]);
                } else if (i10 == 173 && C0998h.a1(aVar2.f29021p)) {
                    this.f29007y = C0649x3.f(this.f28984G.d, this.f28984G.f29021p.d0(32));
                } else {
                    this.f29007y = C0649x3.f(this.f28984G.d, listB0);
                }
                Log.d("LoadStreamSizeBase", "updateSize: The best sensor raw image size: " + this.f29007y, new Object[0]);
            } else {
                a aVar4 = this.f28984G;
                if (aVar4.b) {
                    C0996g c0996g3 = aVar4.f29021p;
                    List<Size> listB02 = c0996g3.b0(32, c0996g3.b);
                    a aVar5 = this.f28984G;
                    Size sizeE = C0649x3.e(listB02, aVar5.d, aVar5.f29017l, aVar5.f29021p);
                    this.f28985H.put(b.f29027W, sizeE);
                    Log.d("LoadStreamSizeBase", "updateSize: raw buffer size: " + sizeE, new Object[0]);
                }
            }
        }
        a aVar6 = this.f28984G;
        boolean zA = C3464h.a(aVar6.f29021p, aVar6.f29010c, aVar6.f29014i);
        a aVar7 = this.f28984G;
        if (aVar7.f29010c && aVar7.d == 171) {
            q();
            return;
        }
        p();
        if (zA) {
            float fB = C2973a.b(com.android.camera.data.data.j.s(this.f28984G.d));
            Size size2 = (Size) this.f28985H.get(b.f29030a);
            int width = size2.getWidth() / 2;
            int height = size2.getHeight() / 2;
            Size sizeD = C0649x3.d(this.f28984G.f29021p.d0(35), fB, width * height);
            this.f28991i = sizeD;
            if (Hg.g.s(sizeD)) {
                this.f28991i = new Size(width, height);
                Log.e("LoadStreamSizeBase", "don't support mBinningPictureSize:" + this.f28991i + ", please config!", new Object[0]);
            }
            if (this.f28984G.f29022q == null || !C3593b.C0436b.f29857a.R()) {
                this.f28978A = this.f28991i;
                Log.w("LoadStreamSizeBase", "updateSize: binning algorithmOutputSize: " + this.f28978A, new Object[0]);
            }
            Log.d("LoadStreamSizeBase", "updateSize: binning size: " + this.f28991i, new Object[0]);
            if (com.android.camera.data.data.m.j()) {
                int width2 = size2.getWidth() / 4;
                int height2 = size2.getHeight() / 4;
                Size sizeD2 = C0649x3.d(this.f28984G.f29021p.d0(35), fB, width2 * height2);
                this.f28982E = sizeD2;
                if (Hg.g.s(sizeD2)) {
                    this.f28982E = new Size(width2, height2);
                    Log.e("LoadStreamSizeBase", "don't support mBinningPictureSizeTo16:" + this.f28982E + ", please config!", new Object[0]);
                }
                if (this.f28984G.f29022q == null || !C3593b.C0436b.f29857a.R()) {
                    this.f28983F = this.f28982E;
                    Log.w("LoadStreamSizeBase", "updateSize: binning algorithmOutputSize: " + this.f28983F, new Object[0]);
                }
                Log.d("LoadStreamSizeBase", "updateSize: binning size To16: " + this.f28982E, new Object[0]);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportMIVI2", type = 0)
    public final void n(@NonNull Size size, int i10, InterfaceC3314j interfaceC3314j, int i11) {
        C0996g c0996gF;
        Locale locale = Locale.ENGLISH;
        Log.d("LoadStreamSizeBase", "updateOutputSize: E. satCameraId = " + i10 + ", size = " + size, new Object[0]);
        if (C3594c.f29863i && interfaceC3314j.r() != null) {
            if (-1 != i10) {
                c0996gF = F3.f.T().O(C3231b.c(i10, interfaceC3314j.x0()));
            } else {
                c0996gF = interfaceC3314j.r().F();
            }
            C0996g c0996g = c0996gF;
            if (c0996g != null) {
                List<Size> listB0 = c0996g.b0(256, c0996g.b);
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.Y0()) {
                    C0649x3.g(listB0, 1, c3593b.e.n1(), i11, interfaceC3314j.G0(), c0996g);
                    size = C0649x3.c(i11, C0649x3.f426a);
                } else {
                    size = C0649x3.c(i11, listB0);
                }
            }
        }
        if (com.android.camera.data.data.j.T()) {
            int iMin = Math.min(size.getWidth(), size.getHeight());
            this.f28979B = new Size(iMin, iMin);
        } else {
            this.f28979B = size;
        }
        Log.d("LoadStreamSizeBase", "updateOutputSize: X. size = " + this.f28979B, new Object[0]);
    }

    public void o() {
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void p() {
        Size sizeE;
        int iN1;
        Size sizeK;
        a aVar = this.f28984G;
        C0996g c0996g = aVar.f29021p;
        boolean z4 = aVar.f29010c;
        int i10 = z4 ? 35 : 256;
        boolean zA = C3464h.a(c0996g, z4, aVar.f29014i);
        List<Size> listB0 = c0996g.b0(i10, c0996g.b);
        if (com.android.camera.data.data.j.X() || zA) {
            a aVar2 = this.f28984G;
            sizeE = C0649x3.e(listB0, aVar2.d, aVar2.f29017l, aVar2.f29021p);
        } else {
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.Y0()) {
                int iN12 = c3593b.e.n1();
                a aVar3 = this.f28984G;
                C0649x3.g(listB0, 1, iN12, aVar3.d, aVar3.f29017l, aVar3.f29021p);
                sizeE = C0649x3.c(this.f28984G.d, C0649x3.f426a);
                Log.d("LoadStreamSizeBase", C0644w3.j("updateSize: isLimitMaxWidth pictureSize: ", sizeE), new Object[0]);
            }
        }
        if (com.android.camera.data.data.j.X() && C0998h.u2(c0996g) && (sizeK = C0998h.K(c0996g)) != null) {
            sizeE = sizeK;
        }
        boolean z10 = C3593b.f29847h;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        if (c3593b2.e.s3()) {
            a aVar4 = this.f28984G;
            if (aVar4.f29020o && (!C3594c.f29863i || !aVar4.f29011f)) {
                sizeE = new Size(sizeE.getWidth() / 2, sizeE.getHeight() / 2);
            }
        }
        if (this.f28984G.f29010c && !C0998h.u3(c0996g) && com.android.camera.data.data.j.X()) {
            sizeE = new Size(sizeE.getWidth() / 2, sizeE.getHeight() / 2);
        }
        if (j()) {
            sizeE = b(listB0);
        }
        if (this.f28984G.d == 173 && (iN1 = c3593b2.e.n1()) != 0) {
            a aVar5 = this.f28984G;
            C0649x3.g(listB0, 1, iN1, aVar5.d, aVar5.f29017l, aVar5.f29021p);
            sizeE = C0649x3.c(this.f28984G.d, C0649x3.f426a);
        }
        this.f28985H.put(b.f29030a, sizeE);
    }

    public final void q() {
        boolean zS;
        boolean zW1;
        boolean zG;
        int iA;
        int iZ;
        if (C0998h.q2(this.f28984G.f29021p)) {
            a aVar = this.f28984G;
            C0996g c0996g = aVar.f29021p;
            zS = c0996g != null ? (aVar.f29023r && C0998h.B1(c0996g)) ? s() : t() : false;
            Log.e("LoadStreamSizeBase", "updatePortraitOptimalSize: could not get logical capabilities", new Object[0]);
        } else {
            zS = false;
        }
        b bVar = b.f29030a;
        if (!zS) {
            a aVar2 = this.f28984G;
            int i10 = aVar2.f29010c ? 35 : 256;
            if (!aVar2.f29020o) {
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                zW1 = c3593b.e.w1();
                zG = Z.a.a().g("pref_ultra_wide_bokeh_enabled", false);
                iA = zG ? F3.f.T().A() : c3593b.e.W2() ? this.f28984G.f29025t : F3.f.T().j();
            } else if (aVar2.f29024s) {
                iA = F3.f.T().p();
                zW1 = true;
                zG = false;
            } else {
                zW1 = false;
                zG = false;
                iA = -1;
            }
            Log.d("LoadStreamSizeBase", "updateSize: isBigSmall = " + zW1 + " isUW = " + zG + " id = " + iA, new Object[0]);
            C0996g c0996g2 = this.f28984G.f29021p;
            List<Size> listB0 = c0996g2.b0(i10, c0996g2.b);
            if (this.f28984G.f29020o) {
                iZ = 0;
            } else {
                boolean z7 = C3593b.f29847h;
                iZ = C3593b.C0436b.f29857a.e.z();
            }
            a aVar3 = this.f28984G;
            C0649x3.g(listB0, 1, iZ, aVar3.d, aVar3.f29017l, aVar3.f29021p);
            Size sizeC = C0649x3.c(this.f28984G.d, C0649x3.f426a);
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            if (c3593b2.e.s3() && this.f28984G.f29020o) {
                sizeC = new Size(sizeC.getWidth() / 2, sizeC.getHeight() / 2);
            }
            Size sizeC2 = null;
            if (-1 == iA) {
                this.f28985H.put(bVar, sizeC);
                this.f29004v = null;
            } else {
                Size size = zW1 ? sizeC : null;
                if (!this.f28984G.f29020o) {
                    c3593b2.e.getClass();
                }
                a aVar4 = this.f28984G;
                int i11 = aVar4.e;
                int i12 = aVar4.d;
                C0996g c0996gO = F3.f.T().O(iA);
                if (c0996gO != null) {
                    C0998h.M3(i11, c0996gO);
                    List<Size> listB02 = c0996gO.b0(i10, c0996gO.b);
                    if (size != null) {
                        ArrayList arrayList = new ArrayList(0);
                        for (int i13 = 0; i13 < listB02.size(); i13++) {
                            Size size2 = listB02.get(i13);
                            if (Hg.g.f(size2, size) <= 0) {
                                arrayList.add(size2);
                            }
                        }
                        listB02 = arrayList;
                    }
                    Log.d("LoadStreamSizeBase", "getPictureSize: matchSizes = " + listB02, new Object[0]);
                    sizeC2 = C0649x3.c(i12, listB02);
                }
                Log.d("LoadStreamSizeBase", "getPictureSize: cameraId = " + iA + " size = " + sizeC2, new Object[0]);
                if (zG || zW1 || iA == F3.f.T().A()) {
                    this.f28985H.put(bVar, sizeC);
                    this.f29004v = sizeC2;
                } else {
                    this.f28985H.put(bVar, sizeC2);
                    this.f29004v = sizeC;
                }
            }
            Log.d("LoadStreamSizeBase", String.format(Locale.ENGLISH, "updateSize: mainSize = %s subSize = %s", this.f28985H.get(bVar), this.f29004v), new Object[0]);
        }
        C0996g c0996g3 = this.f28984G.f29021p;
        if (c0996g3.f7296h2 == null) {
            c0996g3.f7296h2 = new Size(0, 0);
            J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f21064l0;
            if (c0996g3.B0(j10.b())) {
                int[] iArr = (int[]) K.g(c0996g3.d, j10, K.f20871a);
                if (iArr != null && iArr.length >= 2 && iArr[0] > 0 && iArr[1] > 0) {
                    c0996g3.f7296h2 = new Size(iArr[0], iArr[1]);
                }
            }
        }
        Size size3 = c0996g3.f7296h2;
        int i14 = C2797b.f22997m;
        if (size3 == null || Hg.g.s(size3)) {
            a aVar5 = this.f28984G;
            int iM = (aVar5.d == 171 && C0998h.w1(aVar5.f29021p)) ? ((b0) Z.a.i().v(b0.class)).f21786a.f29876i : C0998h.m(this.f28984G.f29021p);
            Size size4 = (Size) this.f28985H.get(bVar);
            size3 = iM == 1 ? new Size(size4.getWidth() / 2, size4.getHeight() / 2) : size4;
        }
        this.f29008z = size3;
        this.f29008z = new Size(this.f29008z.getWidth() * i14, this.f29008z.getHeight() * i14);
        Log.d("LoadStreamSizeBase", String.format(Locale.ENGLISH, "scale = %s mainSize = %s subSize = %s depthSize = %s", Integer.valueOf(i14), this.f28985H.get(bVar), this.f29004v, this.f29008z), new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "isMiviBokehSuperNightSupported", type = 2)
    public final boolean r(C0996g c0996g, String str, boolean z4) {
        if (c0996g != null && str != null) {
            Size sizeD = z4 ? C0998h.D(c0996g, str, 32) : C0998h.F(c0996g, str, 32);
            Size sizeH = z4 ? C0998h.H(c0996g, str, 32) : C0998h.J(c0996g, str, 32);
            if (sizeD != null && sizeH != null) {
                this.f29005w = sizeD;
                this.f29006x = sizeH;
                return true;
            }
        }
        return false;
    }

    public boolean s() {
        boolean zR;
        int iC = C0998h.C(this.f28984G.f29021p);
        int iG = C0998h.G(this.f28984G.f29021p);
        Log.d("LoadStreamSizeBase", B2.e(iC, iG, "updatePortraitOptimalSize1x: masterId = ", ", slaveId = "), new Object[0]);
        if (iC <= -1 || iG <= -1) {
            return false;
        }
        String strS = com.android.camera.data.data.j.s(this.f28984G.d);
        Size sizeD = C0998h.D(this.f28984G.f29021p, strS, 35);
        Size sizeH = C0998h.H(this.f28984G.f29021p, strS, 35);
        if (C0998h.X0(this.f28984G.f29021p)) {
            zR = r(this.f28984G.f29021p, strS, true);
            Log.d("LoadStreamSizeBase", "updatePortraitOptimalSize1x: mainRawSize = " + this.f29005w + ", subRawSize = " + this.f29006x, new Object[0]);
        } else {
            zR = true;
        }
        if (sizeD == null || sizeH == null || !zR) {
            Log.e("LoadStreamSizeBase", "updatePortraitOptimalSize1x: could not get master or slave capabilities", new Object[0]);
            return false;
        }
        HashMap map = this.f28985H;
        b bVar = b.f29030a;
        map.put(bVar, sizeD);
        this.f29004v = sizeH;
        Log.d("LoadStreamSizeBase", "updatePortraitOptimalSize1x: mainYuvSize = " + this.f28985H.get(bVar) + ", subYuvSize = " + this.f29004v, new Object[0]);
        return true;
    }

    public boolean t() {
        boolean zR;
        boolean z4;
        int iE = C0998h.E(this.f28984G.f29021p);
        int I10 = C0998h.I(this.f28984G.f29021p);
        Log.d("LoadStreamSizeBase", B2.e(iE, I10, "updatePortraitOptimalSize: masterId = ", ", slaveId = "), new Object[0]);
        String strS = com.android.camera.data.data.j.s(this.f28984G.d);
        boolean z7 = true;
        if (iE <= -1 || I10 <= -1 || !C0998h.X0(this.f28984G.f29021p)) {
            zR = true;
        } else {
            zR = r(this.f28984G.f29021p, strS, false);
            Log.d("LoadStreamSizeBase", "updatePortraitOptimalSize: mainRawSize = " + this.f29005w + ", subRawSize = " + this.f29006x, new Object[0]);
        }
        b bVar = b.f29030a;
        if (iE <= -1) {
            z4 = false;
        } else {
            Size sizeF = C0998h.F(this.f28984G.f29021p, strS, 35);
            if (sizeF == null || !zR) {
                Log.e("LoadStreamSizeBase", "updatePortraitOptimalSize: could not get master capabilities", new Object[0]);
                z4 = false;
            } else {
                this.f28985H.put(bVar, sizeF);
                z4 = true;
            }
        }
        if (I10 <= -1) {
            z7 = z4;
        } else {
            Size sizeJ = C0998h.J(this.f28984G.f29021p, strS, 35);
            if (sizeJ == null || !zR) {
                Log.e("LoadStreamSizeBase", "updatePortraitOptimalSize: could not get slave capabilities", new Object[0]);
                z7 = z4;
            } else {
                this.f29004v = sizeJ;
            }
        }
        Log.d("LoadStreamSizeBase", "updatePortraitOptimalSize: mainYuvSize = " + this.f28985H.get(bVar) + ", subYuvSize = " + this.f29004v, new Object[0]);
        return z7;
    }

    @JacocoIgnore(ignore = false, key = "supportMtkIspHidl", type = 0)
    public final void u(boolean z4) {
        Size sizeF0 = C0998h.f0(1, this.f28984G.f29021p);
        this.f28985H.put(b.f29052y, sizeF0);
        Log.d("LoadStreamSizeBase", "updateSize: yuv tuning buffer size: " + sizeF0, new Object[0]);
        if (z4) {
            Size sizeF02 = C0998h.f0(2, this.f28984G.f29021p);
            this.f28985H.put(b.f29026V, sizeF02);
            Log.d("LoadStreamSizeBase", "updateSize: raw tuning buffer size: " + sizeF02, new Object[0]);
        }
    }
}
