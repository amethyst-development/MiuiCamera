package Ag;

import A.B2;
import A.C0594m2;
import A.M2;
import Cg.p;
import Eg.E;
import J6.z;
import We.j;
import af.InterfaceC1191h;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.camera2.params.LensShadingMap;
import android.util.Pair;
import android.view.Gravity;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.api.am;
import java.lang.reflect.Array;
import lf.l;
import rf.C3247e;
import ri.C3283b;
import ri.InterfaceC3282a;

/* JADX INFO: loaded from: classes6.dex */
public class d implements F7.a, InterfaceC3282a {
    public static final void d(l lVar, Object obj, InterfaceC1191h interfaceC1191h) {
        z zVarF = f(lVar, obj, null);
        if (zVarF != null) {
            E.a(interfaceC1191h, zVarF);
        }
    }

    public static final z f(l lVar, Object obj, z zVar) {
        try {
            lVar.invoke(obj);
        } catch (Throwable th2) {
            if (zVar == null || zVar.getCause() == th2) {
                return new z(C0594m2.e(obj, "Exception in undelivered element handler for "), th2);
            }
            M2.c(zVar, th2);
        }
        return zVar;
    }

    public static final long h(long j10) {
        long j11 = (j10 << 1) + 1;
        int i10 = Dg.a.d;
        int i11 = Dg.b.f1986a;
        return j11;
    }

    public static final long i(long j10) {
        long j11 = j10 << 1;
        int i10 = Dg.a.d;
        int i11 = Dg.b.f1986a;
        return j11;
    }

    public static byte[] j(int i10, int i11, byte[] bArr) {
        if (i11 <= 0 || i10 < 0 || i11 > bArr.length - i10) {
            throw new IllegalArgumentException(B2.e(i10, i11, "WRONG ARGUMENT: from =", ", length = "));
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    public static final j k(float f10, float f11, float f12, float f13, float f14, float f15) {
        double d = f13 - f10;
        double d10 = 2;
        double d11 = f14 - f11;
        double dPow = Math.pow(d11, d10) + Math.pow(d, d10);
        if (dPow > ((float) Math.pow(f12 + f15, d10)) || dPow < ((float) Math.pow(f12 - f15, d10))) {
            return null;
        }
        double dAtan2 = Math.atan2(d11, d);
        double dAcos = Math.acos((((double) ((f12 * f12) - (f15 * f15))) + dPow) / (Math.sqrt(dPow) * ((double) (2 * f12))));
        double d12 = f10;
        double d13 = f12;
        double d14 = dAtan2 - dAcos;
        double d15 = f11;
        Point point = new Point((int) ((Math.cos(d14) * d13) + d12), (int) K2.j.a(d14, d13, d15));
        double d16 = dAtan2 + dAcos;
        return (dAcos >= -1.0E-8d && dAcos <= 1.0E-8d) ? new j(point, point) : new j(point, new Point((int) ((Math.cos(d16) * d13) + d12), (int) K2.j.a(d16, d13, d15)));
    }

    public static int l(byte[] bArr) {
        if (bArr.length != 4) {
            throw new IllegalArgumentException("bytes can not covert to a integer value!");
        }
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            i10 += (bArr[i11] & 255) << (i11 * 8);
        }
        return i10;
    }

    public static boolean m(byte[] bArr) {
        boolean z4 = bArr != null && bArr.length > 4 && l(j(0, 4, bArr)) == 128;
        if (!z4) {
            Log.e("PortraitDepthMap", "Illegal depthmap format", new Object[0]);
        }
        return z4;
    }

    public static final boolean n(Throwable th2) {
        Class<?> superclass = th2.getClass();
        while (!kotlin.jvm.internal.l.a(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    public static Pair o(Object obj) {
        String string;
        if (obj == null) {
            return new Pair("<null>", 0);
        }
        if (obj.getClass().isArray()) {
            StringBuilder sb2 = new StringBuilder("[");
            int length = Array.getLength(obj);
            int iIntValue = 0;
            for (int i10 = 0; i10 < length; i10++) {
                Pair pairO = o(Array.get(obj, i10));
                sb2.append((String) pairO.first);
                iIntValue += ((Integer) pairO.second).intValue();
                if (i10 != length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append(']');
            return new Pair(sb2.toString(), Integer.valueOf(iIntValue));
        }
        if (obj instanceof LensShadingMap) {
            LensShadingMap lensShadingMap = (LensShadingMap) obj;
            StringBuilder sb3 = new StringBuilder("LensShadingMap{");
            String[] strArr = {"R", "G_even", "G_odd", am.f19820a};
            int rowCount = lensShadingMap.getRowCount();
            int columnCount = lensShadingMap.getColumnCount();
            for (int i11 = 0; i11 < 4; i11++) {
                sb3.append(strArr[i11]);
                sb3.append(":(");
                for (int i12 = 0; i12 < rowCount; i12++) {
                    sb3.append("[");
                    for (int i13 = 0; i13 < columnCount; i13++) {
                        sb3.append(lensShadingMap.getGainFactor(i11, i13, i12));
                        if (i13 < columnCount - 1) {
                            sb3.append(", ");
                        }
                    }
                    sb3.append("]");
                    if (i12 < rowCount - 1) {
                        sb3.append(", ");
                    }
                }
                sb3.append(")");
                if (i11 < 3) {
                    sb3.append(", ");
                }
            }
            sb3.append("}");
            string = sb3.toString();
        } else if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            string = "Pair: " + o(pair.first) + " / " + o(pair.second);
        } else {
            string = obj.toString();
        }
        return new Pair(string, Integer.valueOf(string.length()));
    }

    public static final long p(int i10, Dg.c unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        return unit.compareTo(Dg.c.d) <= 0 ? i(Bg.l.i(i10, unit, Dg.c.b)) : q(i10, unit);
    }

    public static final long q(long j10, Dg.c unit) {
        kotlin.jvm.internal.l.f(unit, "unit");
        Dg.c cVar = Dg.c.b;
        long jI = Bg.l.i(4611686018426999999L, cVar, unit);
        if ((-jI) <= j10 && j10 <= jI) {
            return i(Bg.l.i(j10, unit, cVar));
        }
        Dg.c targetUnit = Dg.c.f1987c;
        kotlin.jvm.internal.l.f(targetUnit, "targetUnit");
        return h(C3247e.t(targetUnit.f1991a.convert(j10, unit.f1991a), -4611686018427387903L, 4611686018427387903L));
    }

    @Override // ri.InterfaceC3282a
    public void a(C3283b c3283b) {
        int[][] iArr = c3283b.f28074n;
        if (iArr == null) {
            Rect rect = c3283b.f28075o;
            c3283b.f28066f = rect.height();
            c3283b.f28067g = rect.width();
            c3283b.f28068h = rect.height();
            return;
        }
        int i10 = c3283b.f28064a;
        int i11 = c3283b.f28065c;
        int i12 = 0;
        int iMax = 0;
        for (int[] iArr2 : iArr) {
            int i13 = iArr2[0];
            int i14 = iArr2[1];
            if (i13 > i10) {
                i13 = i10;
            }
            iMax = Math.max(i13, iMax);
            i12 += i14;
        }
        c3283b.f28066f = i12;
        if (i12 <= i11) {
            i11 = i12;
        }
        c3283b.f28068h = i11;
        int iMax2 = Math.max(iMax, c3283b.b);
        c3283b.e = iMax2;
        c3283b.f28067g = iMax2;
    }

    @Override // ri.InterfaceC3282a
    public boolean b(int i10, C3283b c3283b) {
        int i11 = c3283b.f28066f;
        return i11 > i10 || i11 > c3283b.f28065c;
    }

    @Override // ri.InterfaceC3282a
    public int c(C3283b c3283b) {
        int absoluteGravity = Gravity.getAbsoluteGravity(c3283b.f28069i, c3283b.f28079s) & 7;
        if (absoluteGravity == 1) {
            Rect rect = c3283b.f28077q;
            Rect rect2 = c3283b.f28076p;
            Rect rect3 = c3283b.f28078r;
            int i10 = c3283b.f28067g;
            int iCenterX = rect.centerX() - (i10 / 2);
            int i11 = iCenterX + i10;
            int i12 = rect2.right - rect3.right;
            if (i11 > i12) {
                iCenterX = i12 - i10;
            }
            int i13 = rect2.left + rect3.left;
            if (iCenterX < i13) {
                iCenterX = i13;
            }
            if (iCenterX + i10 > i12) {
                i10 = i12 - iCenterX;
            }
            c3283b.f28067g = i10;
            return iCenterX;
        }
        if (absoluteGravity == 5) {
            Rect rect4 = c3283b.f28077q;
            Rect rect5 = c3283b.f28076p;
            Rect rect6 = c3283b.f28078r;
            int i14 = c3283b.f28067g;
            int i15 = rect4.right;
            int i16 = rect5.right - rect6.right;
            if (i15 > i16) {
                i15 = i16;
            }
            int i17 = i15 - i14;
            int i18 = rect5.left + rect6.left;
            if (i17 < i18) {
                i17 = i18;
            }
            if (i17 + i14 > i16) {
                i14 = i16 - i17;
            }
            c3283b.f28067g = i14;
            return i17;
        }
        Rect rect7 = c3283b.f28077q;
        Rect rect8 = c3283b.f28076p;
        Rect rect9 = c3283b.f28078r;
        int i19 = c3283b.f28067g;
        int i20 = rect7.left;
        int i21 = rect8.left + rect9.left;
        if (i20 < i21) {
            i20 = i21;
        }
        int i22 = i20 + i19;
        int i23 = rect8.right - rect9.right;
        if (i22 > i23) {
            i22 = i23;
        }
        int i24 = i22 - i19;
        if (i24 >= i21) {
            return i24;
        }
        c3283b.f28067g = i22 - i21;
        return i21;
    }

    @Override // F7.a
    public boolean e(String str, String cloudValue) {
        kotlin.jvm.internal.l.f(cloudValue, "cloudValue");
        return p.Q(cloudValue, str, false);
    }

    @Override // ri.InterfaceC3282a
    public int g(C3283b c3283b) {
        if ((c3283b.f28069i & 112) != 48) {
            Rect rect = c3283b.f28077q;
            Rect rect2 = c3283b.f28076p;
            Rect rect3 = c3283b.f28078r;
            int i10 = c3283b.f28068h;
            int i11 = rect.bottom;
            int i12 = rect2.top;
            int i13 = rect3.top;
            int i14 = i12 + i13;
            if (i11 < i14) {
                i11 = i14;
            }
            int i15 = i11 + i10;
            int i16 = rect2.bottom;
            int i17 = i16 - rect3.bottom;
            if (i15 < i17) {
                return i11;
            }
            int i18 = rect.top;
            int i19 = i18 - i12;
            if (i16 - i18 < i19) {
                int iMin = Math.min(i10, i19 - i13);
                if (iMin < c3283b.d) {
                    iMin = Math.min(i10, (rect2.height() - rect3.top) - rect3.bottom);
                }
                c3283b.f28068h = iMin;
                return rect.top - iMin;
            }
            int iMin2 = i17 - i11;
            if (iMin2 < c3283b.d) {
                iMin2 = Math.min(i10, (rect2.height() - rect3.top) - rect3.bottom);
                i11 = (rect2.bottom - rect3.bottom) - iMin2;
            }
            c3283b.f28068h = iMin2;
            return i11;
        }
        Rect rect4 = c3283b.f28077q;
        Rect rect5 = c3283b.f28076p;
        Rect rect6 = c3283b.f28078r;
        int i20 = c3283b.f28068h;
        int i21 = rect4.top;
        int i22 = rect5.top;
        int i23 = rect6.top;
        int i24 = i22 + i23;
        if (i21 >= i24) {
            i24 = i21;
        }
        int i25 = i24 + i20;
        int i26 = rect5.bottom;
        int i27 = i26 - rect6.bottom;
        if (i25 < i27) {
            return i24;
        }
        int i28 = i21 - i22;
        if (i26 - i21 >= i28) {
            int iMin3 = i27 - i24;
            if (iMin3 < c3283b.d) {
                iMin3 = Math.min(i20, (rect5.height() - rect6.top) - rect6.bottom);
                i24 = (rect5.bottom - rect6.bottom) - iMin3;
            }
            c3283b.f28068h = iMin3;
            return i24;
        }
        int iMin4 = Math.min(i20, i28 - i23);
        if (iMin4 < c3283b.d) {
            iMin4 = Math.min(i20, (rect5.height() - rect6.top) - rect6.bottom);
        }
        int i29 = rect4.top - iMin4;
        c3283b.f28068h = iMin4;
        return i29;
    }
}
