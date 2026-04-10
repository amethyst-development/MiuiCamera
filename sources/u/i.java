package u;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import m.C2932d;
import m.C2938j;
import m.p;
import o.C3067c;
import p.AbstractC3123a;
import p.m;
import p.o;
import q.C3169a;
import r.C3200b;
import r.C3201c;
import r.C3202d;
import r.C3207i;
import s.C3284a;
import s.C3285b;
import s.j;

/* JADX INFO: loaded from: classes.dex */
public final class i extends u.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final HashMap f28654A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final LongSparseArray<String> f28655B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final m f28656C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C2938j f28657D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final C2932d f28658E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    @Nullable
    public AbstractC3123a<Integer, Integer> f28659F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    @Nullable
    public AbstractC3123a<Integer, Integer> f28660G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    @Nullable
    public AbstractC3123a<Float, Float> f28661H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    @Nullable
    public AbstractC3123a<Float, Float> f28662I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    public o f28663J;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final StringBuilder f28664v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RectF f28665w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Matrix f28666x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final a f28667y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final b f28668z;

    public class a extends Paint {
    }

    public class b extends Paint {
    }

    public i(C2938j c2938j, e eVar) {
        C3285b c3285b;
        C3285b c3285b2;
        C3284a c3284a;
        C3284a c3284a2;
        super(c2938j, eVar);
        this.f28664v = new StringBuilder(2);
        this.f28665w = new RectF();
        this.f28666x = new Matrix();
        a aVar = new a(1);
        aVar.setStyle(Paint.Style.FILL);
        this.f28667y = aVar;
        b bVar = new b(1);
        bVar.setStyle(Paint.Style.STROKE);
        this.f28668z = bVar;
        this.f28654A = new HashMap();
        this.f28655B = new LongSparseArray<>();
        this.f28657D = c2938j;
        this.f28658E = eVar.b;
        m mVar = new m((List) eVar.f28637q.b);
        this.f28656C = mVar;
        mVar.a(this);
        b(mVar);
        j jVar = eVar.f28638r;
        if (jVar != null && (c3284a2 = jVar.f28083a) != null) {
            AbstractC3123a<Integer, Integer> abstractC3123aA = c3284a2.a();
            this.f28659F = abstractC3123aA;
            abstractC3123aA.a(this);
            b(this.f28659F);
        }
        if (jVar != null && (c3284a = jVar.b) != null) {
            AbstractC3123a<Integer, Integer> abstractC3123aA2 = c3284a.a();
            this.f28660G = abstractC3123aA2;
            abstractC3123aA2.a(this);
            b(this.f28660G);
        }
        if (jVar != null && (c3285b2 = jVar.f28084c) != null) {
            AbstractC3123a<Float, Float> abstractC3123aA3 = c3285b2.a();
            this.f28661H = abstractC3123aA3;
            abstractC3123aA3.a(this);
            b(this.f28661H);
        }
        if (jVar == null || (c3285b = jVar.d) == null) {
            return;
        }
        AbstractC3123a<Float, Float> abstractC3123aA4 = c3285b.a();
        this.f28662I = abstractC3123aA4;
        abstractC3123aA4.a(this);
        b(this.f28662I);
    }

    public static void p(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void q(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // u.b, o.InterfaceC3068d
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        super.a(rectF, matrix, z4);
        C2932d c2932d = this.f28658E;
        rectF.set(0.0f, 0.0f, c2932d.f23912j.width(), c2932d.f23912j.height());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: z.c<T> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // u.b, r.InterfaceC3204f
    public final <T> void g(T t10, @Nullable z.c<T> cVar) {
        super.g(t10, cVar);
        PointF pointF = p.f23965a;
        if (t10 == 1) {
            AbstractC3123a<Integer, Integer> abstractC3123a = this.f28659F;
            if (abstractC3123a != null) {
                abstractC3123a.j(cVar);
                return;
            }
            if (cVar == 0) {
                if (abstractC3123a != null) {
                    m(abstractC3123a);
                }
                this.f28659F = null;
                return;
            } else {
                o oVar = new o(null, cVar);
                this.f28659F = oVar;
                oVar.a(this);
                b(this.f28659F);
                return;
            }
        }
        if (t10 == 2) {
            AbstractC3123a<Integer, Integer> abstractC3123a2 = this.f28660G;
            if (abstractC3123a2 != null) {
                abstractC3123a2.j(cVar);
                return;
            }
            if (cVar == 0) {
                if (abstractC3123a2 != null) {
                    m(abstractC3123a2);
                }
                this.f28660G = null;
                return;
            } else {
                o oVar2 = new o(null, cVar);
                this.f28660G = oVar2;
                oVar2.a(this);
                b(this.f28660G);
                return;
            }
        }
        if (t10 == p.f23972k) {
            AbstractC3123a<Float, Float> abstractC3123a3 = this.f28661H;
            if (abstractC3123a3 != null) {
                abstractC3123a3.j(cVar);
                return;
            }
            if (cVar == 0) {
                if (abstractC3123a3 != null) {
                    m(abstractC3123a3);
                }
                this.f28661H = null;
                return;
            } else {
                o oVar3 = new o(null, cVar);
                this.f28661H = oVar3;
                oVar3.a(this);
                b(this.f28661H);
                return;
            }
        }
        if (t10 != p.f23973l) {
            if (t10 == p.f23985x) {
                if (cVar == 0) {
                    o oVar4 = this.f28663J;
                    if (oVar4 != null) {
                        m(oVar4);
                    }
                    this.f28663J = null;
                    return;
                }
                o oVar5 = new o(null, cVar);
                this.f28663J = oVar5;
                oVar5.a(this);
                b(this.f28663J);
                return;
            }
            return;
        }
        AbstractC3123a<Float, Float> abstractC3123a4 = this.f28662I;
        if (abstractC3123a4 != null) {
            abstractC3123a4.j(cVar);
            return;
        }
        if (cVar == 0) {
            if (abstractC3123a4 != null) {
                m(abstractC3123a4);
            }
            this.f28662I = null;
        } else {
            o oVar6 = new o(null, cVar);
            this.f28662I = oVar6;
            oVar6.a(this);
            b(this.f28662I);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x035d A[PHI: r18
      0x035d: PHI (r18v2 android.graphics.Typeface) = (r18v1 android.graphics.Typeface), (r18v10 android.graphics.Typeface) binds: [B:89:0x02ed, B:91:0x02fd] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // u.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(Canvas canvas, Matrix matrix, int i10) {
        float f10;
        C3169a c3169a;
        int i11;
        C3200b.a aVar;
        Canvas canvas2;
        float f11;
        float f12;
        String str;
        Typeface typefaceCreateFromAsset;
        float f13;
        C2932d c2932d;
        int i12;
        String str2;
        C2938j c2938j;
        List list;
        b bVar;
        int i13;
        b bVar2;
        a aVar2;
        C2932d c2932d2;
        String str3;
        String str4;
        C2938j c2938j2;
        canvas.save();
        C2938j c2938j3 = this.f28657D;
        if (c2938j3.b.f23909g.size() <= 0) {
            canvas.setMatrix(matrix);
        }
        C3200b c3200bF = this.f28656C.f();
        C2932d c2932d3 = this.f28658E;
        C3201c c3201c = (C3201c) c2932d3.e.get(c3200bF.b);
        if (c3201c == null) {
            canvas.restore();
            return;
        }
        AbstractC3123a<Integer, Integer> abstractC3123a = this.f28659F;
        a aVar3 = this.f28667y;
        if (abstractC3123a != null) {
            aVar3.setColor(abstractC3123a.f().intValue());
        } else {
            aVar3.setColor(c3200bF.f27783h);
        }
        AbstractC3123a<Integer, Integer> abstractC3123a2 = this.f28660G;
        b bVar3 = this.f28668z;
        if (abstractC3123a2 != null) {
            bVar3.setColor(abstractC3123a2.f().intValue());
        } else {
            bVar3.setColor(c3200bF.f27784i);
        }
        AbstractC3123a<Integer, Integer> abstractC3123a3 = this.f28611t.f27368j;
        int iIntValue = ((abstractC3123a3 == null ? 100 : abstractC3123a3.f().intValue()) * 255) / 100;
        aVar3.setAlpha(iIntValue);
        bVar3.setAlpha(iIntValue);
        AbstractC3123a<Float, Float> abstractC3123a4 = this.f28661H;
        if (abstractC3123a4 != null) {
            bVar3.setStrokeWidth(abstractC3123a4.f().floatValue());
        } else {
            bVar3.setStrokeWidth(y.g.c() * c3200bF.f27785j * y.g.d(matrix));
        }
        boolean z4 = c2938j3.b.f23909g.size() > 0;
        int i14 = c3200bF.e;
        boolean z7 = c3200bF.f27786k;
        C3200b.a aVar4 = c3200bF.d;
        float f14 = c3200bF.f27781f;
        int i15 = i14;
        String str5 = c3200bF.f27779a;
        b bVar4 = bVar3;
        float f15 = c3200bF.f27780c;
        String str6 = c3201c.b;
        String str7 = c3201c.f27788a;
        if (z4) {
            o oVar = this.f28663J;
            float fFloatValue = (oVar == null ? f15 : ((Float) oVar.f()).floatValue()) / 100.0f;
            a aVar5 = aVar3;
            float fD = y.g.d(matrix);
            float fC = y.g.c() * f14;
            List listAsList = Arrays.asList(str5.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
            int size = listAsList.size();
            int i16 = 0;
            while (i16 < size) {
                String str8 = (String) listAsList.get(i16);
                List list2 = listAsList;
                boolean z10 = z7;
                float fC2 = 0.0f;
                int i17 = 0;
                while (i17 < str8.length()) {
                    C3200b c3200b = c3200bF;
                    C3202d c3202d = c2932d3.f23909g.get(C3202d.a(str8.charAt(i17), str7, str6));
                    if (c3202d == null) {
                        c2938j2 = c2938j3;
                        c2932d2 = c2932d3;
                        str3 = str7;
                        str4 = str6;
                    } else {
                        c2932d2 = c2932d3;
                        str3 = str7;
                        str4 = str6;
                        c2938j2 = c2938j3;
                        fC2 = (float) ((c3202d.f27790c * ((double) fFloatValue) * ((double) y.g.c()) * ((double) fD)) + ((double) fC2));
                    }
                    i17++;
                    c2932d3 = c2932d2;
                    c3200bF = c3200b;
                    str7 = str3;
                    str6 = str4;
                    c2938j3 = c2938j2;
                }
                C2938j c2938j4 = c2938j3;
                C3200b c3200b2 = c3200bF;
                C2932d c2932d4 = c2932d3;
                String str9 = str7;
                String str10 = str6;
                canvas.save();
                int iOrdinal = aVar4.ordinal();
                if (iOrdinal == 1) {
                    f13 = 0.0f;
                    canvas.translate(-fC2, 0.0f);
                } else if (iOrdinal != 2) {
                    f13 = 0.0f;
                } else {
                    f13 = 0.0f;
                    canvas.translate((-fC2) / 2.0f, 0.0f);
                }
                canvas.translate(f13, (i16 * fC) - (((size - 1) * fC) / 2.0f));
                int i18 = 0;
                while (i18 < str8.length()) {
                    String str11 = str9;
                    String str12 = str10;
                    C2932d c2932d5 = c2932d4;
                    C3202d c3202d2 = c2932d5.f23909g.get(C3202d.a(str8.charAt(i18), str11, str12));
                    if (c3202d2 == null) {
                        c2932d = c2932d5;
                        i12 = size;
                        str2 = str8;
                        i13 = i15;
                        bVar = bVar4;
                        c2938j = c2938j4;
                    } else {
                        HashMap map = this.f28654A;
                        if (map.containsKey(c3202d2)) {
                            list = (List) map.get(c3202d2);
                            c2932d = c2932d5;
                            i12 = size;
                            str2 = str8;
                            c2938j = c2938j4;
                        } else {
                            ArrayList arrayList = c3202d2.f27789a;
                            int size2 = arrayList.size();
                            c2932d = c2932d5;
                            ArrayList arrayList2 = new ArrayList(size2);
                            i12 = size;
                            int i19 = 0;
                            while (i19 < size2) {
                                arrayList2.add(new C3067c(c2938j4, this, (t.o) arrayList.get(i19)));
                                i19++;
                                arrayList = arrayList;
                                str8 = str8;
                                size2 = size2;
                            }
                            str2 = str8;
                            c2938j = c2938j4;
                            map.put(c3202d2, arrayList2);
                            list = arrayList2;
                        }
                        int i20 = 0;
                        while (i20 < list.size()) {
                            Path path = ((C3067c) list.get(i20)).getPath();
                            path.computeBounds(this.f28665w, false);
                            Matrix matrix2 = this.f28666x;
                            matrix2.set(matrix);
                            List list3 = list;
                            C3200b c3200b3 = c3200b2;
                            c3200b2 = c3200b3;
                            matrix2.preTranslate(0.0f, (-c3200b3.f27782g) * y.g.c());
                            matrix2.preScale(fFloatValue, fFloatValue);
                            path.transform(matrix2);
                            if (z10) {
                                aVar2 = aVar5;
                                q(path, aVar2, canvas);
                                bVar2 = bVar4;
                                q(path, bVar2, canvas);
                            } else {
                                bVar2 = bVar4;
                                aVar2 = aVar5;
                                q(path, bVar2, canvas);
                                q(path, aVar2, canvas);
                            }
                            i20++;
                            aVar5 = aVar2;
                            bVar4 = bVar2;
                            list = list3;
                        }
                        bVar = bVar4;
                        float fC3 = y.g.c() * ((float) c3202d2.f27790c) * fFloatValue * fD;
                        i13 = i15;
                        float fFloatValue2 = i13 / 10.0f;
                        AbstractC3123a<Float, Float> abstractC3123a5 = this.f28662I;
                        if (abstractC3123a5 != null) {
                            fFloatValue2 += abstractC3123a5.f().floatValue();
                        }
                        canvas.translate((fFloatValue2 * fD) + fC3, 0.0f);
                    }
                    i18++;
                    i15 = i13;
                    bVar4 = bVar;
                    c2938j4 = c2938j;
                    c2932d4 = c2932d;
                    size = i12;
                    str8 = str2;
                    str10 = str12;
                    str9 = str11;
                }
                str7 = str9;
                C2932d c2932d6 = c2932d4;
                canvas.restore();
                i16++;
                str6 = str10;
                c2938j3 = c2938j4;
                listAsList = list2;
                z7 = z10;
                c3200bF = c3200b2;
                c2932d3 = c2932d6;
            }
        } else {
            float fD2 = y.g.d(matrix);
            Typeface typeface = null;
            if (c2938j3.getCallback() == null) {
                f10 = fD2;
                c3169a = null;
            } else {
                if (c2938j3.f23935l == null) {
                    f10 = fD2;
                    c2938j3.f23935l = new C3169a(c2938j3.getCallback());
                } else {
                    f10 = fD2;
                }
                c3169a = c2938j3.f23935l;
            }
            if (c3169a != null) {
                C3207i<String> c3207i = c3169a.f27590a;
                c3207i.f27795a = str7;
                c3207i.b = str6;
                HashMap map2 = c3169a.b;
                typeface = (Typeface) map2.get(c3207i);
                if (typeface != null) {
                    i11 = i15;
                    aVar = aVar4;
                } else {
                    i11 = i15;
                    HashMap map3 = c3169a.f27591c;
                    Typeface typeface2 = (Typeface) map3.get(str7);
                    if (typeface2 != null) {
                        aVar = aVar4;
                        typefaceCreateFromAsset = typeface2;
                    } else {
                        aVar = aVar4;
                        typefaceCreateFromAsset = Typeface.createFromAsset(c3169a.d, "fonts/" + str7 + c3169a.e);
                        map3.put(str7, typefaceCreateFromAsset);
                    }
                    boolean zContains = str6.contains("Italic");
                    boolean zContains2 = str6.contains("Bold");
                    int i21 = (zContains && zContains2) ? 3 : zContains ? 2 : zContains2 ? 1 : 0;
                    if (typefaceCreateFromAsset.getStyle() != i21) {
                        typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i21);
                    }
                    map2.put(c3207i, typefaceCreateFromAsset);
                    typeface = typefaceCreateFromAsset;
                }
                Typeface typeface3 = typeface;
                if (typeface3 != null) {
                    aVar3.setTypeface(typeface3);
                    o oVar2 = this.f28663J;
                    aVar3.setTextSize(y.g.c() * (oVar2 == null ? f15 : ((Float) oVar2.f()).floatValue()));
                    bVar4.setTypeface(aVar3.getTypeface());
                    bVar4.setTextSize(aVar3.getTextSize());
                    float fC4 = y.g.c() * f14;
                    List listAsList2 = Arrays.asList(str5.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
                    int size3 = listAsList2.size();
                    int i22 = 0;
                    while (i22 < size3) {
                        String str13 = (String) listAsList2.get(i22);
                        float fMeasureText = bVar4.measureText(str13);
                        int iOrdinal2 = aVar.ordinal();
                        if (iOrdinal2 == 1) {
                            canvas2 = canvas;
                            f11 = 0.0f;
                            canvas2.translate(-fMeasureText, 0.0f);
                        } else if (iOrdinal2 != 2) {
                            canvas2 = canvas;
                            f11 = 0.0f;
                        } else {
                            canvas2 = canvas;
                            f11 = 0.0f;
                            canvas2.translate((-fMeasureText) / 2.0f, 0.0f);
                        }
                        canvas2.translate(f11, (i22 * fC4) - (((size3 - 1) * fC4) / 2.0f));
                        int length = 0;
                        while (length < str13.length()) {
                            int iCodePointAt = str13.codePointAt(length);
                            int iCharCount = Character.charCount(iCodePointAt) + length;
                            while (iCharCount < str13.length()) {
                                int iCodePointAt2 = str13.codePointAt(iCharCount);
                                if (Character.getType(iCodePointAt2) != 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 19) {
                                    break;
                                }
                                iCharCount += Character.charCount(iCodePointAt2);
                                iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                            }
                            long j10 = iCodePointAt;
                            LongSparseArray<String> longSparseArray = this.f28655B;
                            if (longSparseArray.containsKey(j10)) {
                                str = longSparseArray.get(j10);
                                f12 = fC4;
                            } else {
                                StringBuilder sb2 = this.f28664v;
                                sb2.setLength(0);
                                int iCharCount2 = length;
                                while (iCharCount2 < iCharCount) {
                                    float f16 = fC4;
                                    int iCodePointAt3 = str13.codePointAt(iCharCount2);
                                    sb2.appendCodePoint(iCodePointAt3);
                                    iCharCount2 += Character.charCount(iCodePointAt3);
                                    fC4 = f16;
                                }
                                f12 = fC4;
                                String string = sb2.toString();
                                longSparseArray.put(j10, string);
                                str = string;
                            }
                            length += str.length();
                            if (z7) {
                                p(str, aVar3, canvas2);
                                p(str, bVar4, canvas2);
                            } else {
                                p(str, bVar4, canvas2);
                                p(str, aVar3, canvas2);
                            }
                            float fMeasureText2 = aVar3.measureText(str, 0, 1);
                            int i23 = i11;
                            float fFloatValue3 = i23 / 10.0f;
                            AbstractC3123a<Float, Float> abstractC3123a6 = this.f28662I;
                            if (abstractC3123a6 != null) {
                                fFloatValue3 += abstractC3123a6.f().floatValue();
                            }
                            canvas2.translate((fFloatValue3 * f10) + fMeasureText2, 0.0f);
                            i11 = i23;
                            fC4 = f12;
                        }
                        canvas.setMatrix(matrix);
                        i22++;
                        fC4 = fC4;
                    }
                }
            }
        }
        canvas.restore();
    }
}
