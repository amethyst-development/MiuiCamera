package w;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.util.ab;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import m.C2932d;
import org.apache.xmlbeans.XmlErrorCodes;
import r.C3201c;
import r.C3202d;
import r.C3206h;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import u.e;
import x.AbstractC3610b;
import x.C3611c;
import y.C3648c;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC3610b.a f29812a = AbstractC3610b.a.a("w", "h", IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");
    public static final AbstractC3610b.a b = AbstractC3610b.a.a(TtmlNode.ATTR_ID, "layers", "w", "h", TtmlNode.TAG_P, "u");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC3610b.a f29813c = AbstractC3610b.a.a(XmlErrorCodes.LIST);
    public static final AbstractC3610b.a d = AbstractC3610b.a.a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0045. Please report as an issue. */
    public static C2932d a(C3611c c3611c) throws IOException {
        float f10;
        HashMap map;
        ArrayList arrayList;
        SparseArrayCompat<C3202d> sparseArrayCompat;
        float f11;
        int i10;
        float f12;
        float f13;
        int i11;
        float f14;
        int i12;
        HashMap map2;
        float f15;
        float fC = y.g.c();
        LongSparseArray<u.e> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList2 = new ArrayList();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        SparseArrayCompat<C3202d> sparseArrayCompat2 = new SparseArrayCompat<>();
        C2932d c2932d = new C2932d();
        c3611c.b();
        float fG = 0.0f;
        int iH = 0;
        int iH2 = 0;
        float fG2 = 0.0f;
        float fG3 = 0.0f;
        while (c3611c.e()) {
            switch (c3611c.l(f29812a)) {
                case 0:
                    map2 = map5;
                    iH = c3611c.h();
                    map5 = map2;
                    break;
                case 1:
                    map2 = map5;
                    iH2 = c3611c.h();
                    map5 = map2;
                    break;
                case 2:
                    f15 = fC;
                    map2 = map5;
                    fG2 = (float) c3611c.g();
                    fC = f15;
                    map5 = map2;
                    break;
                case 3:
                    f15 = fC;
                    map2 = map5;
                    fG = ((float) c3611c.g()) - 0.01f;
                    fC = f15;
                    map5 = map2;
                    break;
                case 4:
                    f15 = fC;
                    map2 = map5;
                    fG3 = (float) c3611c.g();
                    fC = f15;
                    map5 = map2;
                    break;
                case 5:
                    f10 = fC;
                    map = map5;
                    arrayList = arrayList3;
                    sparseArrayCompat = sparseArrayCompat2;
                    f11 = fG;
                    i10 = iH2;
                    f12 = fG2;
                    String[] strArrSplit = c3611c.i().split(ab.f20373a);
                    int i13 = Integer.parseInt(strArrSplit[0]);
                    int i14 = Integer.parseInt(strArrSplit[1]);
                    int i15 = Integer.parseInt(strArrSplit[2]);
                    if (i13 < 4 || (i13 <= 4 && (i14 < 4 || (i14 <= 4 && i15 < 0)))) {
                        c2932d.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    fC = f10;
                    fG2 = f12;
                    arrayList3 = arrayList;
                    fG = f11;
                    map5 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    iH2 = i10;
                    break;
                case 6:
                    f10 = fC;
                    map = map5;
                    arrayList = arrayList3;
                    sparseArrayCompat = sparseArrayCompat2;
                    f11 = fG;
                    i10 = iH2;
                    f12 = fG2;
                    c3611c.a();
                    int i16 = 0;
                    while (c3611c.e()) {
                        u.e eVarA = s.a(c3611c, c2932d);
                        if (eVarA.e == e.a.b) {
                            i16++;
                        }
                        arrayList2.add(eVarA);
                        longSparseArray.put(eVarA.d, eVarA);
                        if (i16 > 4) {
                            C3648c.b("You have " + i16 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    c3611c.c();
                    fC = f10;
                    fG2 = f12;
                    arrayList3 = arrayList;
                    fG = f11;
                    map5 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    iH2 = i10;
                    break;
                case 7:
                    arrayList = arrayList3;
                    f11 = fG;
                    int i17 = iH2;
                    f12 = fG2;
                    c3611c.a();
                    while (c3611c.e()) {
                        ArrayList arrayList4 = new ArrayList();
                        LongSparseArray longSparseArray2 = new LongSparseArray();
                        c3611c.b();
                        HashMap map6 = map5;
                        String strI = null;
                        String strI2 = null;
                        int iH3 = 0;
                        int iH4 = 0;
                        while (c3611c.e()) {
                            SparseArrayCompat<C3202d> sparseArrayCompat3 = sparseArrayCompat2;
                            int iL = c3611c.l(b);
                            if (iL != 0) {
                                int i18 = i17;
                                if (iL != 1) {
                                    if (iL == 2) {
                                        iH3 = c3611c.h();
                                    } else if (iL == 3) {
                                        iH4 = c3611c.h();
                                    } else if (iL == 4) {
                                        strI2 = c3611c.i();
                                    } else if (iL != 5) {
                                        c3611c.m();
                                        c3611c.n();
                                        f13 = fC;
                                    } else {
                                        c3611c.i();
                                    }
                                    sparseArrayCompat2 = sparseArrayCompat3;
                                    i17 = i18;
                                } else {
                                    c3611c.a();
                                    while (c3611c.e()) {
                                        u.e eVarA2 = s.a(c3611c, c2932d);
                                        longSparseArray2.put(eVarA2.d, eVarA2);
                                        arrayList4.add(eVarA2);
                                        fC = fC;
                                    }
                                    f13 = fC;
                                    c3611c.c();
                                }
                                fC = f13;
                                sparseArrayCompat2 = sparseArrayCompat3;
                                i17 = i18;
                            } else {
                                strI = c3611c.i();
                                sparseArrayCompat2 = sparseArrayCompat3;
                            }
                        }
                        int i19 = i17;
                        float f16 = fC;
                        SparseArrayCompat<C3202d> sparseArrayCompat4 = sparseArrayCompat2;
                        c3611c.d();
                        if (strI2 != null) {
                            map4.put(strI, new m.m(iH3, iH4, strI, strI2));
                        } else {
                            map3.put(strI, arrayList4);
                        }
                        fC = f16;
                        map5 = map6;
                        sparseArrayCompat2 = sparseArrayCompat4;
                        i17 = i19;
                    }
                    i10 = i17;
                    f10 = fC;
                    map = map5;
                    sparseArrayCompat = sparseArrayCompat2;
                    c3611c.c();
                    fC = f10;
                    fG2 = f12;
                    arrayList3 = arrayList;
                    fG = f11;
                    map5 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    iH2 = i10;
                    break;
                case 8:
                    f11 = fG;
                    int i20 = iH2;
                    f12 = fG2;
                    c3611c.b();
                    while (c3611c.e()) {
                        if (c3611c.l(f29813c) != 0) {
                            c3611c.m();
                            c3611c.n();
                        } else {
                            c3611c.a();
                            while (c3611c.e()) {
                                AbstractC3610b.a aVar = k.f29800a;
                                c3611c.b();
                                String strI3 = null;
                                String strI4 = null;
                                String strI5 = null;
                                while (c3611c.e()) {
                                    int iL2 = c3611c.l(k.f29800a);
                                    if (iL2 != 0) {
                                        ArrayList arrayList5 = arrayList3;
                                        if (iL2 == 1) {
                                            strI4 = c3611c.i();
                                        } else if (iL2 == 2) {
                                            strI5 = c3611c.i();
                                        } else if (iL2 != 3) {
                                            c3611c.m();
                                            c3611c.n();
                                        } else {
                                            c3611c.g();
                                        }
                                        arrayList3 = arrayList5;
                                    } else {
                                        strI3 = c3611c.i();
                                    }
                                }
                                c3611c.d();
                                map5.put(strI4, new C3201c(strI3, strI4, strI5));
                                arrayList3 = arrayList3;
                            }
                            c3611c.c();
                        }
                    }
                    arrayList = arrayList3;
                    c3611c.d();
                    i10 = i20;
                    f10 = fC;
                    map = map5;
                    sparseArrayCompat = sparseArrayCompat2;
                    fC = f10;
                    fG2 = f12;
                    arrayList3 = arrayList;
                    fG = f11;
                    map5 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    iH2 = i10;
                    break;
                case 9:
                    f11 = fG;
                    i11 = iH2;
                    f12 = fG2;
                    c3611c.a();
                    while (c3611c.e()) {
                        AbstractC3610b.a aVar2 = j.f29799a;
                        ArrayList arrayList6 = new ArrayList();
                        c3611c.b();
                        double dG = 0.0d;
                        String strI6 = null;
                        String strI7 = null;
                        char cCharAt = 0;
                        while (c3611c.e()) {
                            int iL3 = c3611c.l(j.f29799a);
                            if (iL3 == 0) {
                                cCharAt = c3611c.i().charAt(0);
                            } else if (iL3 == 1) {
                                c3611c.g();
                            } else if (iL3 == 2) {
                                dG = c3611c.g();
                            } else if (iL3 == 3) {
                                strI6 = c3611c.i();
                            } else if (iL3 == 4) {
                                strI7 = c3611c.i();
                            } else if (iL3 != 5) {
                                c3611c.m();
                                c3611c.n();
                            } else {
                                c3611c.b();
                                while (c3611c.e()) {
                                    if (c3611c.l(j.b) != 0) {
                                        c3611c.m();
                                        c3611c.n();
                                    } else {
                                        c3611c.a();
                                        while (c3611c.e()) {
                                            arrayList6.add((t.o) C3575g.a(c3611c, c2932d));
                                        }
                                        c3611c.c();
                                    }
                                }
                                c3611c.d();
                            }
                        }
                        c3611c.d();
                        C3202d c3202d = new C3202d(arrayList6, cCharAt, dG, strI6, strI7);
                        sparseArrayCompat2.put(c3202d.hashCode(), c3202d);
                    }
                    c3611c.c();
                    i10 = i11;
                    f10 = fC;
                    map = map5;
                    arrayList = arrayList3;
                    sparseArrayCompat = sparseArrayCompat2;
                    fC = f10;
                    fG2 = f12;
                    arrayList3 = arrayList;
                    fG = f11;
                    map5 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    iH2 = i10;
                    break;
                case 10:
                    c3611c.a();
                    while (c3611c.e()) {
                        c3611c.b();
                        String strI8 = null;
                        float fG4 = 0.0f;
                        float fG5 = 0.0f;
                        while (c3611c.e()) {
                            int iL4 = c3611c.l(d);
                            if (iL4 != 0) {
                                f14 = fG;
                                if (iL4 == 1) {
                                    i12 = iH2;
                                    fG2 = fG2;
                                    fG4 = (float) c3611c.g();
                                } else if (iL4 != 2) {
                                    c3611c.m();
                                    c3611c.n();
                                } else {
                                    i12 = iH2;
                                    fG2 = fG2;
                                    fG5 = (float) c3611c.g();
                                }
                                fG = f14;
                                iH2 = i12;
                            } else {
                                f14 = fG;
                                strI8 = c3611c.i();
                            }
                            fG = f14;
                        }
                        c3611c.d();
                        arrayList3.add(new C3206h(strI8, fG4, fG5));
                        iH2 = iH2;
                        fG2 = fG2;
                        fG = fG;
                    }
                    f11 = fG;
                    i11 = iH2;
                    f12 = fG2;
                    c3611c.c();
                    i10 = i11;
                    f10 = fC;
                    map = map5;
                    arrayList = arrayList3;
                    sparseArrayCompat = sparseArrayCompat2;
                    fC = f10;
                    fG2 = f12;
                    arrayList3 = arrayList;
                    fG = f11;
                    map5 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    iH2 = i10;
                    break;
                default:
                    c3611c.m();
                    c3611c.n();
                    f10 = fC;
                    map = map5;
                    arrayList = arrayList3;
                    sparseArrayCompat = sparseArrayCompat2;
                    f11 = fG;
                    i10 = iH2;
                    f12 = fG2;
                    fC = f10;
                    fG2 = f12;
                    arrayList3 = arrayList;
                    fG = f11;
                    map5 = map;
                    sparseArrayCompat2 = sparseArrayCompat;
                    iH2 = i10;
                    break;
            }
        }
        float f17 = fC;
        c2932d.f23912j = new Rect(0, 0, (int) (iH * f17), (int) (iH2 * f17));
        c2932d.f23913k = fG2;
        c2932d.f23914l = fG;
        c2932d.f23915m = fG3;
        c2932d.f23911i = arrayList2;
        c2932d.f23910h = longSparseArray;
        c2932d.f23907c = map3;
        c2932d.d = map4;
        c2932d.f23909g = sparseArrayCompat2;
        c2932d.e = map5;
        c2932d.f23908f = arrayList3;
        return c2932d;
    }
}
