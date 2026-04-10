package f0;

import A.C0581k;
import A.C0644w3;
import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import android.util.Pair;
import android.util.Range;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import b0.C1293d0;
import b0.W0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.DumpTrace;
import d6.C2215h;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import kotlin.jvm.internal.C2855c;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w9.C3596a;

/* JADX INFO: loaded from: classes.dex */
public class q0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static float[] f21911r = new float[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21912a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f21913c;
    public HashMap<Integer, Range<Float>> d;
    public Range<Float> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f21915g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f21916h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f21917i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f21918j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f21919k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f21920l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f21921m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f21922n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f21923o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f21924p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f21925q;

    public q0(s0 s0Var) {
        super(s0Var);
        this.f21915g = 2.83f;
        this.f21916h = 1.4f;
        this.f21917i = 2.0f;
        this.f21918j = 3.36f;
        this.f21919k = 3.75f;
        this.f21920l = false;
        this.f21921m = false;
        this.f21922n = false;
    }

    public static final float i(float[] fArr, float f10, boolean z4) {
        if (fArr == null) {
            return -1.0f;
        }
        int length = fArr.length - 1;
        float f11 = fArr[length];
        if (!z4) {
            if (f10 > f11) {
                float f12 = 0.8f * f10;
                if (f12 > f11) {
                    return -1.0f;
                }
                if (f12 < f11) {
                    return f11;
                }
            }
            while (length > 0) {
                if (f10 >= fArr[length]) {
                    break;
                }
                length--;
            }
            length = -1;
        } else {
            if (f10 >= f11) {
                return -1.0f;
            }
            length = 0;
            while (length < fArr.length) {
                if (f10 <= fArr[length]) {
                    break;
                }
                length++;
            }
            length = -1;
        }
        if (length == -1) {
            return -1.0f;
        }
        int length2 = fArr.length - 1;
        if (!z4) {
            length2 = length > 0 ? length - 1 : 0;
        } else if (length < length2) {
            length2 = length + 1;
        }
        return fArr[length2];
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0195  */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(com.android.camera.data.data.t tVar) {
        Range<Float> range;
        Float[] fArr;
        com.android.camera.data.data.t tVar2 = tVar;
        this.f21912a = tVar2.b;
        C0996g c0996g = tVar2.f12822c;
        this.b = c0996g.e;
        int i10 = tVar2.f12821a;
        this.f21925q = i10;
        this.f21920l = false;
        this.f21921m = false;
        this.f21923o = false;
        this.f21924p = false;
        this.f21922n = i10 == 171 && C0998h.w1(c0996g);
        this.e = null;
        this.f21914f = false;
        if (com.android.camera.data.data.v.Z()) {
            f21911r = com.android.camera.data.data.h.P(this.f21925q, false);
        }
        if (i10 == 162) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.M1()) {
                this.d = new HashMap<>();
                int[] iArrL = F3.f.T().f2680a.L();
                if (iArrL != null) {
                    for (int i11 : iArrL) {
                        if (i11 != -1) {
                            if (C3290b.Y()) {
                                C0996g c0996gO = F3.f.T().O(i11);
                                if (c0996gO == null) {
                                    range = null;
                                } else {
                                    if (c0996gO.f7403v1 == null) {
                                        c0996gO.f7403v1 = new Range<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
                                        d6.J<CameraCharacteristics.Key<float[]>> j10 = C2215h.f20966S;
                                        if (c0996gO.B0(j10.b())) {
                                            float[] fArr2 = (float[]) d6.K.g(c0996gO.d, j10, d6.K.f20871a);
                                            if (fArr2 != null && fArr2.length == 2) {
                                                c0996gO.f7403v1 = Range.create(Float.valueOf(fArr2[0]), Float.valueOf(fArr2[1]));
                                            }
                                        }
                                    }
                                    range = c0996gO.f7403v1;
                                }
                                if (range == null && ((Float) range.getUpper()).floatValue() != 0.0f) {
                                    this.d.put(Integer.valueOf(i11), range);
                                }
                            } else {
                                C0996g c0996gO2 = F3.f.T().O(i11);
                                if (c0996gO2 != null) {
                                    if (c0996gO2.f7395u1 == null) {
                                        c0996gO2.f7395u1 = new Range<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
                                        d6.J<CameraCharacteristics.Key<float[]>> j11 = C2215h.f20961R;
                                        if (c0996gO2.B0(j11.b())) {
                                            float[] fArr3 = (float[]) d6.K.g(c0996gO2.d, j11, d6.K.f20871a);
                                            if (fArr3 != null && fArr3.length == 2) {
                                                c0996gO2.f7395u1 = Range.create(Float.valueOf(fArr3[0]), Float.valueOf(fArr3[1]));
                                            }
                                        }
                                    }
                                    range = c0996gO2.f7395u1;
                                }
                                if (range == null) {
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 171) {
            return;
        }
        this.f21923o = c0996g.p0();
        C0998h.p3(c0996g);
        HashMap<Integer, Float> mapG = c0996g.G();
        b0 b0Var = (b0) Z.a.i().v(b0.class);
        boolean z7 = this.f21922n;
        Float fValueOf = Float.valueOf(0.0f);
        if (z7) {
            C3596a c3596a = b0Var.f21786a;
            this.f21913c = c3596a == null ? 1.0f : c3596a.f29874g;
        } else if (c0996g.u0()) {
            this.f21913c = C0998h.l(c0996g);
        } else {
            this.f21924p = true;
            this.f21913c = mapG.getOrDefault(1, fValueOf).floatValue();
        }
        if (this.f21913c >= 1.0f) {
            this.f21915g = mapG.getOrDefault(1, fValueOf).floatValue();
            this.f21916h = mapG.getOrDefault(4, fValueOf).floatValue();
            this.f21917i = mapG.getOrDefault(2, fValueOf).floatValue();
            this.f21918j = mapG.getOrDefault(5, fValueOf).floatValue();
            this.f21919k = mapG.getOrDefault(3, fValueOf).floatValue();
        } else if (C0998h.w1(c0996g)) {
            C3596a c3596a2 = b0Var.f21786a;
            this.f21913c = c3596a2 != null ? c3596a2.f29874g : 1.0f;
        } else {
            this.f21913c = C0998h.L(c0996g);
        }
        if (com.android.camera.data.data.h.Q0(this.f21925q)) {
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.G4()) {
                return;
            }
            float f10 = this.f21913c;
            b0Var.getClass();
            boolean z10 = C3593b.f29847h;
            SparseArray<Float[]> sparseArrayX0 = c3593b.e.X0();
            if (sparseArrayX0 != null && (fArr = sparseArrayX0.get(171)) != null) {
                C2855c c2855cP = Ae.b.p(fArr);
                float f11 = -1.0f;
                float fFloatValue = 0.0f;
                while (c2855cP.hasNext()) {
                    Float f12 = (Float) c2855cP.next();
                    kotlin.jvm.internal.l.c(f12);
                    float fAbs = (float) Math.abs(f10 - f12.floatValue());
                    if (fAbs < f11 || f11 < 0.0f) {
                        fFloatValue = f12.floatValue();
                        f11 = fAbs;
                    }
                }
                f10 = fFloatValue;
            }
            this.f21913c = f10;
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean checkValueValid(int i10, String str) {
        if (i10 != 171) {
            return super.checkValueValid(i10, str);
        }
        if (com.android.camera.data.data.m.g()) {
            return ((b0) Z.a.i().v(b0.class)).j().length > 0;
        }
        if (com.android.camera.data.data.v.Z() || ((k0) Z.a.i().v(k0.class)).isSupportMode(i10)) {
            return true;
        }
        return com.android.camera.data.data.h.W0(i10) && !com.android.camera.data.data.v.D();
    }

    public void g(int i10) {
        Log.d("ComponentRunningZoom", "clear = " + DumpTrace.getCallers(15));
        Z.a.i().r((C3294f.t() || C3294f.w()) ? com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_zoom_running_key") : "pref_camera_zoom_running_key");
    }

    @Override // com.android.camera.data.data.c
    public final Pair<Integer, String> getComponentValueJudgeSelect(int i10, String str) {
        str.getClass();
        switch (str) {
            case "DEFAULT":
                if (i10 == 171 && Z.a.a().g("pref_ultra_wide_bokeh_enabled", false)) {
                    W0 w0A = Z.a.a();
                    w0A.f();
                    w0A.m("pref_ultra_wide_bokeh_enabled", false);
                    w0A.b();
                    break;
                }
                break;
            case "ULTRA_TELE":
                return F3.f.T().f2680a.G() ? new Pair<>(0, Float.toString(Wb.g.e())) : new Pair<>(0, "2.0");
            case "TELE":
                return F3.f.T().f2680a.y() ? new Pair<>(0, Float.toString(Wb.g.d())) : new Pair<>(0, "2.0");
        }
        return super.getComponentValueJudgeSelect(i10, str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c6  */
    @Override // com.android.camera.data.data.c
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getDefaultValue(int i10) {
        String strValueOf = "1.0";
        if (!j()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.z3()) {
                boolean z7 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.getClass();
                if (C3593b.u()) {
                    switch (i10) {
                        case 161:
                        case 162:
                        case 169:
                        case 183:
                        case 190:
                            return !com.android.camera.data.data.h.c1(i10) ? "1.0" : (com.android.camera.data.data.v.P(i10) && this.b == F3.f.T().A()) ? Float.toString(Wb.g.f9889a) : com.android.camera.data.data.h.A0(i10) ? Float.toString(((Float) Wb.g.f9890c.getLower()).floatValue()) : "1.0";
                        case 163:
                            if (com.android.camera.data.data.j.X()) {
                                c3593b.z();
                            }
                            if (!com.android.camera.data.data.h.A0(i10)) {
                                return Float.toString(((Float) Wb.g.f9890c.getLower()).floatValue());
                            }
                            k0 k0Var = (k0) Z.a.i().v(k0.class);
                            return (k0Var.isSupportMode(i10) && j()) ? k0Var.getDefaultValue(i10) : "1.0";
                        case 164:
                        case 180:
                            return !com.android.camera.data.data.h.A0(i10) ? Float.toString(((Float) Wb.g.f9890c.getLower()).floatValue()) : this.b == F3.f.T().A() ? Float.toString(Wb.g.f9889a) : this.b == F3.f.T().j() ? Float.toString(Wb.g.d()) : this.b == F3.f.T().s() ? Float.toString(Wb.g.e()) : "1.0";
                        case 167:
                            if (com.android.camera.data.data.j.X()) {
                                c3593b.z();
                            }
                            if (!com.android.camera.data.data.h.A0(i10)) {
                            }
                            break;
                        case 171:
                            if (this.f21913c > 0.0f && !Z.a.a().g("pref_ultra_wide_bokeh_enabled", false)) {
                                strValueOf = String.valueOf(this.f21913c);
                                if (this.f21924p) {
                                    SparseArray<Float[]> sparseArrayX0 = c3593b.e.X0();
                                    Float[] fArr = sparseArrayX0 == null ? null : sparseArrayX0.get(171);
                                    if (fArr != null && fArr.length > 1) {
                                        strValueOf = String.valueOf(fArr[1]);
                                    }
                                }
                            }
                            if (this.f21922n || !com.android.camera.data.data.v.d0() || !com.android.camera.data.data.v.D()) {
                                return strValueOf;
                            }
                            String strE = com.android.camera.data.data.v.e();
                            strE.getClass();
                            switch (strE) {
                                case "1":
                                    return Float.toString(this.f21917i);
                                case "2":
                                    return Float.toString(this.f21919k);
                                case "3":
                                    return Float.toString(this.f21916h);
                                case "4":
                                    return Float.toString(this.f21918j);
                                default:
                                    return strValueOf;
                            }
                        case 173:
                            if (!com.android.camera.data.data.m.h(i10)) {
                                return "1.0";
                            }
                            if (!com.android.camera.data.data.h.c1(i10)) {
                            }
                            break;
                        case 175:
                            if (Z.a.i().B()) {
                                C1293d0 c1293d0 = (C1293d0) Z.a.a().v(C1293d0.class);
                                return (c1293d0 == null || !c1293d0.t()) ? (c1293d0 == null || !c1293d0.s()) ? (c1293d0 == null || !c1293d0.u()) ? "1.0" : Float.toString(1.0f) : Float.toString(Wb.g.d()) : Float.toString(Wb.g.e());
                            }
                            C1293d0 c1293d02 = (C1293d0) Z.a.a().v(C1293d0.class);
                            return (c1293d02 != null && c1293d02.t() && this.b == F3.f.T().s()) ? Float.toString(Wb.g.e()) : (c1293d02 != null && c1293d02.s() && this.b == F3.f.T().j()) ? Float.toString(Wb.g.d()) : "1.0";
                        case 184:
                        case 186:
                        case 203:
                            if (!com.android.camera.data.data.h.A0(i10)) {
                            }
                            break;
                        case 188:
                            return Float.toString(((Float) Optional.ofNullable(com.android.camera.data.data.h.P(i10, false)).map(new C0581k(21)).orElse(Float.valueOf(1.0f))).floatValue());
                        case 224:
                            return Float.toString(2.0f);
                        case 225:
                        case 229:
                            c3593b.b();
                            return Float.toString(1.5f);
                        default:
                            return "1.0";
                    }
                }
            }
        }
        if (i10 != 171 || !j()) {
            return "1.0";
        }
        float f10 = this.f21913c;
        return f10 > 0.0f ? String.valueOf(f10) : "1.0";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.accessibility_zoom_button;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public String getKey(int i10) {
        return (C3294f.t() || C3294f.w()) ? com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_zoom_running_key") : i10 == 167 ? "pref_camera_zoom_retain_key" : (i10 == 180 || i10 == 224) ? C0644w3.i("pref_camera_zoom_retain_key_", i10) : "pref_camera_zoom_running_key";
    }

    @Override // com.android.camera.data.data.c
    public String getTag() {
        return "ComponentRunningZoom";
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x027c A[PHI: r7
      0x027c: PHI (r7v17 java.lang.String) = (r7v16 java.lang.String), (r7v16 java.lang.String), (r7v19 java.lang.String), (r7v20 java.lang.String) binds: [B:132:0x0254, B:140:0x028a, B:142:0x0298, B:136:0x0278] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<Integer, String> h(Range<Float> range, float[] fArr, int i10, String str) {
        float fE;
        String string;
        int i11 = 3;
        int i12 = 0;
        if (range == null || ((Float) range.getLower()).floatValue() == ((Float) range.getUpper()).floatValue()) {
            return new Pair<>(1, str);
        }
        str.getClass();
        fE = 0.0f;
        string = null;
        switch (str) {
            case "DEFAULT":
                string = "1.0f";
                break;
            case "ULTRA_TELE":
                if (this.f21914f && j()) {
                    if (F3.f.T().f2680a.G()) {
                        fE = Wb.g.e();
                    } else {
                        i12 = 1;
                    }
                    if (!range.contains(Float.valueOf(fE))) {
                        i12 = 1;
                    } else {
                        string = Float.toString(fE);
                    }
                    break;
                }
                break;
            case "ULTRA_WIDE":
                if (this.f21914f) {
                    if (j()) {
                        if (F3.f.T().f2680a.K()) {
                            fE = Wb.g.f9889a;
                        } else {
                            i12 = 1;
                        }
                        if (range.contains(Float.valueOf(fE))) {
                            string = Float.toString(fE);
                            break;
                        }
                    } else if (F3.f.T().f2680a.a()) {
                        float f10 = Wb.g.f9889a;
                        float[] fArrN0 = C0998h.n0(F3.f.T().R());
                        string = String.valueOf(fArrN0.length != 0 ? fArrN0[1] : 0.6f);
                        break;
                    }
                }
                break;
            case "UP":
                String componentValue = super.getComponentValue(i10);
                float fI = i(fArr, Float.parseFloat(componentValue), true);
                if (fI <= 0.0f) {
                    fI = Float.parseFloat(componentValue) * 1.2f;
                }
                string = formatFloatToString(fI);
                break;
            case "MAX":
                string = String.valueOf(range.getUpper());
                break;
            case "MIN":
                string = String.valueOf(range.getLower());
                break;
            case "DOWN":
                String componentValue2 = super.getComponentValue(i10);
                float fI2 = i(fArr, Float.parseFloat(componentValue2), false);
                if (fI2 <= 0.0f) {
                    fI2 = Float.parseFloat(componentValue2) * 0.8f;
                }
                string = formatFloatToString(fI2);
                break;
            case "MAIN":
                if (range.contains(Float.valueOf(1.0f))) {
                    string = Float.toString(1.0f);
                    break;
                }
                break;
            case "TELE":
                if (this.f21914f && j()) {
                    if (F3.f.T().f2680a.y()) {
                        fE = Wb.g.d();
                    } else if (F3.f.T().f2680a.G()) {
                        fE = Wb.g.e();
                    } else {
                        i12 = 1;
                    }
                    if (range.contains(Float.valueOf(fE))) {
                        string = Float.toString(fE);
                        break;
                    }
                }
                break;
            default:
                if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_ADD)) {
                    String[] strArrSplit = str.split("_");
                    string = formatFloatToString(Float.parseFloat(strArrSplit.length == 2 ? strArrSplit[1] : "5f") + Float.parseFloat(super.getComponentValue(i10)));
                    break;
                } else {
                    if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_SUB)) {
                        String[] strArrSplit2 = str.split("_");
                        string = formatFloatToString(Float.parseFloat(super.getComponentValue(i10)) - Float.parseFloat(strArrSplit2.length == 2 ? strArrSplit2[1] : "5f"));
                    } else if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_MULTIPLY)) {
                        String[] strArrSplit3 = str.split("_");
                        string = formatFloatToString(Float.parseFloat(strArrSplit3.length == 2 ? strArrSplit3[1] : "3f") * Float.parseFloat(super.getComponentValue(i10)));
                    } else if (!str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_DIVIDE)) {
                        string = str;
                    } else {
                        String[] strArrSplit4 = str.split("_");
                        string = formatFloatToString(Float.parseFloat(super.getComponentValue(i10)) / Float.parseFloat(strArrSplit4.length == 2 ? strArrSplit4[1] : "3f"));
                    }
                    break;
                }
                break;
        }
        if (i12 != 1) {
            float fFloatValue = Float.valueOf(string).floatValue();
            if (fFloatValue > ((Float) range.getUpper()).floatValue()) {
                string = String.valueOf(range.getUpper());
                i11 = !str.equals(com.android.camera.data.data.c.VALUE_SELECT_MAX) ? 2 : i12;
            } else if (fFloatValue < ((Float) range.getLower()).floatValue()) {
                string = String.valueOf(range.getLower());
                if (str.equals(com.android.camera.data.data.c.VALUE_SELECT_MIN)) {
                }
            }
        }
        return new Pair<>(Integer.valueOf(i11), string);
    }

    public final boolean j() {
        return this.f21912a == 0;
    }

    public final boolean k() {
        if (com.android.camera.data.data.m.a() <= 1) {
            if (com.android.camera.data.data.m.a() == 1) {
                return com.android.camera.data.data.v.e().equals(ExifInterface.GPS_MEASUREMENT_3D);
            }
            return false;
        }
        String strE = com.android.camera.data.data.v.e();
        strE.getClass();
        switch (strE) {
            case "1":
                return this.f21915g > this.f21917i;
            case "2":
                return this.f21915g > this.f21919k;
            case "3":
                return this.f21915g > this.f21916h;
            case "4":
                return this.f21915g > this.f21918j;
            default:
                return false;
        }
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void reset(int i10) {
        setComponentValue(i10, getDefaultValue(i10));
    }

    @Override // com.android.camera.data.data.c
    public final void resetComponentValue(int i10) {
        if (i10 == 171 && Z.a.f().I()) {
            this.mParentDataItem.q(getKey(i10), getDefaultValue(i10));
        }
    }
}
