package f0;

import A.C0594m2;
import A.C0644w3;
import P5.C0996g;
import P5.C0998h;
import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Range;
import b0.C1289b0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import d6.C2215h;
import defpackage.C0491;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.IntPredicate;
import w7.C3593b;

/* JADX INFO: renamed from: f0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2308j extends com.android.camera.data.data.c implements com.android.camera.data.data.r<Float, Float>, com.android.camera.data.data.k {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final boolean f21847r0 = Wb.f.c("camera.feature.variableaperture", false);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f21848V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f21849W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public float f21850Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public float f21851Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21852a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f21853a0;
    public int b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f21854b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f21855c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f21856c0;
    public byte[] d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f21857d0;
    public byte e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f21858e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f21859f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f21860f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f21861g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f21862g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f21863h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final boolean f21864h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21865i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final int[] f21866i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f21867j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int[] f21868j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f21869k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f21870k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f21871l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f21872l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f21873m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f21874m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f21875n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f21876n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f21877o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f21878o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Range<Float> f21879p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Float f21880p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f21881q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final ArrayList f21882q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f21883r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f21884s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f21885t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f21886u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f21887w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f21888x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f21889y;

    public C2308j(s0 s0Var) {
        super(s0Var);
        this.e = (byte) 0;
        this.f21859f = (byte) 1;
        this.f21865i = 0;
        this.f21867j = 4.0f;
        this.f21869k = 1.9f;
        this.f21871l = 1.42f;
        this.f21873m = 1.63f;
        this.f21875n = 2.0f;
        this.f21877o = false;
        this.f21879p = new Range<>(Float.valueOf(1.0f), Float.valueOf(2.0f));
        this.f21883r = -1;
        this.f21864h0 = true;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        this.f21866i0 = new int[0];
        C0491 c0491 = c3593b.e;
        c0491.getClass();
        this.f21868j0 = new int[0];
        this.f21870k0 = c0491.A();
        this.f21872l0 = false;
        this.f21874m0 = false;
        this.f21876n0 = false;
        this.f21878o0 = false;
        this.f21882q0 = new ArrayList();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r0v0 int) == (wrap:int:0x0000: IGET (r1v0 f0.j) A[WRAPPED] com.android.camera.data.data.c.mCurrentMode int)) ? true : false */
    public static /* synthetic */ boolean g(int i10, C2308j c2308j) {
        return i10 == c2308j.mCurrentMode;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r0v0 int) == (wrap:int:0x0000: IGET (r1v0 f0.j) A[WRAPPED] com.android.camera.data.data.c.mCurrentMode int)) ? true : false */
    public static /* synthetic */ boolean h(int i10, C2308j c2308j) {
        return i10 == c2308j.mCurrentMode;
    }

    public static String q(float f10) {
        return Float.compare(f10, -1.0f) == 0 ? "AUTO" : A.S.e(f10, "F");
    }

    public static String r(float f10) {
        return Float.compare(f10, -1.0f) == 0 ? "AUTO" : A.S.e(f10, "F");
    }

    public void A(int i10) {
        int i11 = this.f21870k0;
        if (i11 == 1) {
            this.f21863h = C0594m2.g(new StringBuilder(), "", this.f21869k);
            if (com.android.camera.module.L.m(i10) && !((C1289b0) Z.a.a().v(C1289b0.class)).getComponentValue(i10).equals(SessionDescription.SUPPORTED_SDP_VERSION)) {
                this.f21863h = C0594m2.g(new StringBuilder(), "", this.f21867j);
            }
        } else if (i11 == 2) {
            this.f21863h = C0594m2.g(new StringBuilder(), "", this.f21871l);
            if (o(i10)) {
                this.f21863h = "-1.0";
            }
        } else if (i11 == 3) {
            this.f21863h = C0594m2.g(new StringBuilder(), "", this.f21875n);
            if (o(i10)) {
                this.f21863h = "-1.0";
            } else if (i10 == 171 || i10 == 173 || i10 == 214 || com.android.camera.module.L.m(i10)) {
                this.f21863h = C0594m2.g(new StringBuilder(), "", this.f21873m);
            }
        } else {
            this.f21863h = IdManager.DEFAULT_VERSION_NAME;
        }
        if (f21847r0) {
            String str = this.TAG;
            StringBuilder sbG = Mf.f.g(i10, " getDefaultValue module = ", " apertuture = ");
            sbG.append(this.f21863h);
            Log.d(str, sbG.toString(), new Object[0]);
        }
    }

    public void B() {
        C0996g c0996gO = F3.f.T().O(F3.f.T().x());
        int i10 = this.f21870k0;
        if (i10 != 2 && i10 != 3) {
            this.f21857d0 = C0998h.u1(c0996gO);
            return;
        }
        boolean z4 = false;
        if (c0996gO != null) {
            if (c0996gO.f7066B2 == null) {
                d6.J<CameraCharacteristics.Key<float[]>> j10 = C2215h.f21112t3;
                if (c0996gO.B0(j10.b())) {
                    float[] fArr = (float[]) d6.K.g(c0996gO.d, j10, 57005);
                    c0996gO.f7066B2 = Boolean.valueOf(fArr != null && fArr.length > 3);
                } else {
                    c0996gO.f7066B2 = Boolean.FALSE;
                }
            }
            if (c0996gO.f7066B2.booleanValue()) {
                z4 = true;
            }
        }
        this.f21857d0 = z4;
    }

    public final boolean C() {
        return this.f21870k0 == 1;
    }

    public boolean D() {
        int i10;
        return this.f21858e0 && E() && (this.f21864h0 ? F(this.f21861g) : true) && (this.f21870k0 != 1 || (i10 = this.mCurrentMode) != 162 || (i10 == 162 && "off".equals(((b0.F) Z.a.a().v(b0.F.class)).getComponentValue(this.mCurrentMode))));
    }

    public boolean E() {
        if (f21847r0) {
            Log.d(this.TAG, " isWideCamera mActualCameraId = " + this.b, new Object[0]);
        }
        return this.b == this.f21888x || (this.f21884s && this.f21883r == 2);
    }

    public boolean F(float f10) {
        if (f21847r0) {
            Log.d(this.TAG, " isWideCameraZoomRatio =  mWideZoomRange = " + this.f21879p.toString() + " curZoomRatio = " + this.f21861g, new Object[0]);
        }
        Float fValueOf = Float.valueOf(f10);
        return fValueOf.compareTo((Float) this.f21879p.getLower()) >= 0 && fValueOf.compareTo((Float) this.f21879p.getUpper()) < 0;
    }

    public final boolean G(String str) {
        if (this.f21870k0 == 0) {
            boolean z4 = C3593b.f29847h;
            this.f21870k0 = C3593b.C0436b.f29857a.e.A();
        }
        int i10 = this.f21870k0;
        if (i10 == 1) {
            return Float.toString(this.f21869k).equals(str);
        }
        if (i10 == 2) {
            return Float.toString(this.f21871l).equals(str);
        }
        if (i10 == 3) {
            return Float.toString(this.f21873m).equals(str);
        }
        return false;
    }

    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;)V */
    @Override // com.android.camera.data.data.p
    /* JADX INFO: renamed from: H */
    public void c(com.android.camera.data.data.t tVar) {
        boolean z4;
        B();
        int i10 = tVar.f12821a;
        this.mCurrentMode = i10;
        this.f21852a = tVar.b;
        C0996g c0996g = tVar.f12822c;
        this.b = c0996g.e;
        this.f21861g = com.android.camera.data.data.h.J(i10);
        this.f21874m0 = false;
        boolean z7 = f21847r0;
        if (z7) {
            Log.d(this.TAG, "reInit mCameraId = " + this.f21852a + " mActualCameraId = " + this.b + " mCurrentZoomRatio = " + this.f21861g, new Object[0]);
        }
        x(c0996g);
        if (c0996g.f7087E == null) {
            byte[] bArr = (byte[]) d6.K.g(c0996g.d, C2215h.f21118u3, 47806);
            c0996g.f7087E = bArr;
            if (bArr == null || bArr.length < 1) {
                Log.d("CameraCapabilities", "com.xiaomi.lens.info.availableApertureModes invalid ,used default value ", new Object[0]);
                c0996g.f7087E = X.a.f9941a;
            }
        }
        byte[] bArr2 = c0996g.f7087E;
        this.d = bArr2;
        if (bArr2 == null || bArr2.length <= 1) {
            this.d = X.a.f9941a;
            this.e = (byte) 0;
            this.f21859f = (byte) 1;
        } else {
            this.e = bArr2[0];
            this.f21859f = bArr2[1];
        }
        boolean zL = l();
        this.f21872l0 = zL;
        int i11 = this.mCurrentMode;
        if (zL) {
            z(i11);
            y(i11);
            ArrayList arrayList = this.f21882q0;
            arrayList.clear();
            int i12 = this.f21865i;
            if (i12 == 1 || i12 == 4) {
                arrayList.add(Float.valueOf(-1.0f));
                i();
            } else {
                i();
            }
            A(i11);
        } else {
            float[] fArr = this.f21855c;
            if (fArr != null && fArr.length > 0) {
                this.f21881q = fArr[0];
            }
        }
        this.mIsDisplayStringFromResourceId = false;
        final int i13 = this.mCurrentMode;
        boolean z10 = this.f21857d0;
        int[] iArr = this.f21868j0;
        int[] iArr2 = this.f21866i0;
        boolean z11 = z10 && Z.a.f().I() && (Arrays.stream(iArr2).anyMatch(new R3.p(i13, 1)) || Arrays.stream(iArr).anyMatch(new IntPredicate() { // from class: f0.i
            @Override // java.util.function.IntPredicate
            public final boolean test(int i14) {
                return i14 == i13;
            }
        }));
        this.f21858e0 = z11;
        this.f21860f0 = z11 && Arrays.stream(iArr).anyMatch(new IntPredicate() { // from class: f0.g
            @Override // java.util.function.IntPredicate
            public final boolean test(int i14) {
                return C2308j.g(i14, this.f21841a);
            }
        });
        this.f21862g0 = this.f21858e0 && Arrays.stream(iArr2).anyMatch(new IntPredicate() { // from class: f0.h
            @Override // java.util.function.IntPredicate
            public final boolean test(int i14) {
                return C2308j.h(i14, this.f21843a);
            }
        });
        float[] fArr2 = this.f21855c;
        if (fArr2 != null && fArr2.length >= 1) {
            this.f21881q = fArr2[0];
        }
        this.f21888x = F3.f.T().x();
        this.f21885t = F3.f.T().F();
        this.f21886u = F3.f.T().F();
        F3.f.T().g();
        if (z7) {
            Log.d(this.TAG, "intAllCameraAperture  mSatCameraId =  " + this.f21885t + " mVideoSATCameraId = " + this.f21886u + " mMainBackCameraId = " + this.f21888x, new Object[0]);
        }
        int i14 = this.b;
        if (i14 == this.f21885t || i14 == this.f21886u) {
            z4 = true;
        } else {
            boolean z12 = C3593b.f29847h;
            C3593b.C0436b.f29857a.W();
            z4 = false;
        }
        this.f21884s = z4;
        this.f21883r = F(this.f21861g) ? 2 : -1;
        if (this.f21858e0 && this.f21884s) {
            this.f21887w = F3.f.T().A();
            float[] fArrE = C0998h.e(F3.f.T().O(this.f21887w));
            float f10 = 1.8f;
            this.f21853a0 = fArrE != null && fArrE.length > 0 ? fArrE[0] : 1.8f;
            this.f21849W = 1.0f;
            this.f21889y = F3.f.T().j();
            C0996g c0996gO = F3.f.T().O(this.f21889y);
            float[] fArrE2 = C0998h.e(c0996gO);
            if (fArrE2 != null && fArrE2.length > 0) {
                f10 = fArrE2[0];
            }
            this.f21854b0 = f10;
            if (c0996gO != null) {
                if (c0996gO.U5 == null) {
                    d6.J<CameraCharacteristics.Key<Float>> j10 = C2215h.f21120v;
                    Float f11 = c0996gO.B0(j10.b()) ? (Float) d6.K.g(c0996gO.d, j10, d6.K.f20871a) : null;
                    c0996gO.U5 = Float.valueOf(f11 != null ? f11.floatValue() : -1.0f);
                }
                Float f12 = c0996gO.U5;
                fZ = c0996gO.z(f12.floatValue() != -1.0f ? f12.floatValue() : 2.0f);
            }
            this.f21851Z = fZ;
            this.f21879p = Range.create(Float.valueOf(1.0f), Float.valueOf(this.f21851Z));
            this.f21848V = F3.f.T().s();
            float[] fArrE3 = C0998h.e(F3.f.T().O(this.f21848V));
            this.f21856c0 = (fArrE3 == null || fArrE3.length <= 0) ? 3.0f : fArrE3[0];
            this.f21850Y = Wb.g.e();
            if (z7) {
                Log.d(this.TAG, "intAllCameraAperture  mWideMinZoomRatio =  " + this.f21849W + " mTeleMinZoomRatioForAperture =" + this.f21851Z + " mUltraTeleMinZoomRatio = " + this.f21850Y, new Object[0]);
                Log.d(this.TAG, "intAllCameraAperture  mUltraWideCameraAperture =  " + this.f21853a0 + " mTeleCameraAperture =" + this.f21854b0 + " mUltrTeleCameraAperture = " + this.f21856c0, new Object[0]);
            }
        }
        int i15 = this.mCurrentMode;
        if (com.android.camera.data.data.r.d(i15)) {
            I(i15, getComponentValue(i15));
        } else {
            this.f21876n0 = false;
        }
    }

    public void I(int i10, String str) {
        boolean zEquals = X.a.b.equals(str);
        this.f21876n0 = zEquals;
        this.f21878o0 = !zEquals && G(str);
    }

    @Override // com.android.camera.data.data.r
    public final boolean a() {
        return this.f21876n0;
    }

    public String b(int i10) {
        float fU = u(i10);
        return Float.compare(fU, -1.0f) == 0 ? Global.getContext().getString(O9.f.pref_manually_extra_other_parameter_text_show_auto_abbr) : A.S.e(fU, "F");
    }

    @Override // com.android.camera.data.data.c
    public boolean checkValueValid(int i10, String str) {
        if (!this.f21872l0) {
            Log.d(this.TAG, "unsupported Variable aperture", new Object[0]);
            return true;
        }
        if (this.mItems != null && this.mItems.size() != 0) {
            Iterator<com.android.camera.data.data.d> it = this.mItems.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().f12804p)) {
                    return true;
                }
            }
            if (C() && ((i10 == 163 || i10 == 186 || (i10 == 167 && !com.android.camera.data.data.j.X())) && str.equals(X.a.b))) {
                return true;
            }
            if (f21847r0) {
                Log.d(this.TAG, "checkValueValid: invalid value!", new Object[0]);
            }
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    public boolean disableUpdate() {
        return !this.f21858e0;
    }

    @Override // com.android.camera.data.data.r
    public final String e(int i10) {
        float fU = u(i10);
        if (fU == -1.0f) {
            return "-1.0";
        }
        if (this.mItems == null || this.mItems.size() < 2 || fU < Float.parseFloat(this.mItems.get(1).f12804p) || fU > Float.parseFloat(this.mItems.get(this.mItems.size() - 1).f12804p)) {
            return String.valueOf(v());
        }
        if (!C()) {
            return String.valueOf(fU);
        }
        for (int i11 = 0; i11 < this.mItems.size() - 1; i11++) {
            if (fU > Float.parseFloat(this.mItems.get(i11).f12804p)) {
                int i12 = i11 + 1;
                if (fU <= Float.parseFloat(this.mItems.get(i12).f12804p)) {
                    float f10 = (fU - Float.parseFloat(this.mItems.get(i11).f12804p)) / (Float.parseFloat(this.mItems.get(i12).f12804p) - Float.parseFloat(this.mItems.get(i11).f12804p));
                    if (i11 == 0 || f10 >= 0.5f) {
                        return this.mItems.get(i12).f12804p;
                    }
                    if (f10 < 0.5f) {
                        return this.mItems.get(i11).f12804p;
                    }
                } else {
                    continue;
                }
            }
        }
        return String.valueOf(v());
    }

    @Override // com.android.camera.data.data.c
    public final Pair<Integer, String> getComponentValueJudgeSelect(int i10, String str) {
        str.getClass();
        if (str.equals(com.android.camera.data.data.c.VALUE_SELECT_MAX)) {
            return new Pair<>(0, String.valueOf(this.f21855c[0]));
        }
        if (!str.equals(com.android.camera.data.data.c.VALUE_SELECT_MIN)) {
            return super.getComponentValueJudgeSelect(i10, str);
        }
        return new Pair<>(0, String.valueOf(this.f21855c[r3.length - 1]));
    }

    @Override // com.android.camera.data.data.c
    public int getContentDescriptionString() {
        return O9.f.aperture_adjust_title;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        if (TextUtils.isEmpty(this.f21863h)) {
            A(i10);
        }
        return this.f21863h;
    }

    @Override // com.android.camera.data.data.c
    public final String getDisableReasonString(Context context) {
        if (context == null) {
            return null;
        }
        return w();
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public int getDisplayTitleString() {
        return O9.f.aperture_adjust_title;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null && f21847r0) {
            Log.e(this.TAG, "List is empty!", new Object[0]);
        }
        return this.mItems == null ? Collections.emptyList() : this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public String getKey(int i10) {
        return com.android.camera.module.L.m(i10) ? C0644w3.i("pref_camera_aperture_retain_key", i10) : "pref_camera_aperture_retain_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningAperture";
    }

    @Override // com.android.camera.data.data.c
    public String getValueDisplayStringNotFromResource(int i10) {
        return b(i10) + ab.b + w();
    }

    @Override // com.android.camera.data.data.c
    public final int getValueSelectedDrawable(int i10) {
        return p(String.valueOf(u(i10)));
    }

    public final void i() {
        float[] fArr = this.f21855c;
        if (fArr == null || fArr.length <= 1) {
            return;
        }
        int i10 = 0;
        while (true) {
            float[] fArr2 = this.f21855c;
            if (i10 >= fArr2.length) {
                return;
            }
            this.f21882q0.add(Float.valueOf(fArr2[i10]));
            i10++;
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean isShowText() {
        return false;
    }

    public void j(ArrayList arrayList) {
        String strValueOf = String.valueOf(this.f21869k);
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = strValueOf;
        int i10 = O9.c.ic_config_aperture_f19;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12795g = i10;
        dVar.f12802n = q(this.f21869k);
        arrayList.add(dVar);
        String strValueOf2 = String.valueOf(this.f21867j);
        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
        dVar2.d = -1;
        dVar2.e = -1;
        dVar2.f12797i = -1;
        dVar2.f12798j = -1;
        dVar2.f12799k = -1;
        dVar2.f12814z = 0;
        dVar2.f12804p = strValueOf2;
        int i11 = O9.c.ic_config_aperture_f40;
        dVar2.f12793c = i11;
        dVar2.f12794f = i11;
        dVar2.f12795g = i11;
        dVar2.f12802n = q(this.f21867j);
        arrayList.add(dVar2);
    }

    public void k(ArrayList arrayList) {
        float[] fArr = this.f21855c;
        if (fArr == null || fArr.length <= 1) {
            return;
        }
        for (int i10 = 0; i10 < this.f21855c.length; i10++) {
            String str = "" + this.f21855c[i10];
            int iP = p(str);
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = str;
            dVar.f12793c = iP;
            dVar.f12794f = iP;
            dVar.f12795g = iP;
            dVar.f12802n = q(this.f21855c[i10]);
            arrayList.add(dVar);
        }
    }

    public boolean l() {
        float[] fArr;
        int i10 = this.f21870k0;
        if (i10 == 1) {
            float[] fArr2 = this.f21855c;
            if (fArr2 == null || fArr2.length <= 1) {
                return false;
            }
            this.f21869k = fArr2[0];
            this.f21867j = fArr2[1];
        } else if (i10 == 2) {
            float[] fArr3 = this.f21855c;
            if (fArr3 == null || fArr3.length <= 1) {
                return false;
            }
            this.f21871l = fArr3[0];
        } else {
            if (i10 != 3 || (fArr = this.f21855c) == null || fArr.length <= 1) {
                return false;
            }
            this.f21873m = fArr[0];
        }
        return true;
    }

    public final void m(int i10) {
        if ((!this.f21857d0 || this.f21858e0) && this.f21884s && this.f21883r != i10) {
            this.f21883r = i10;
            this.f21881q = i10 != 2 ? t() : this.f21881q;
        }
    }

    public List<com.android.camera.data.data.d> n(int i10) {
        ArrayList arrayList = new ArrayList();
        int i11 = this.f21865i;
        if (i11 == 1) {
            String str = X.a.b;
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = str;
            int i12 = O9.c.ic_config_aperture_auto;
            dVar.f12793c = i12;
            dVar.f12794f = i12;
            dVar.f12795g = i12;
            dVar.f12802n = "AUTO";
            arrayList.add(dVar);
            j(arrayList);
        } else if (i11 == 2) {
            j(arrayList);
        } else if (i11 == 3) {
            k(arrayList);
        } else if (i11 == 4) {
            String str2 = X.a.b;
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12799k = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = str2;
            int i13 = O9.c.ic_config_aperture_auto;
            dVar2.f12793c = i13;
            dVar2.f12794f = i13;
            dVar2.f12795g = i13;
            dVar2.f12802n = "AUTO";
            arrayList.add(dVar2);
            k(arrayList);
        } else if (f21847r0) {
            Log.d(this.TAG, androidx.concurrent.futures.a.e(i10, " is not support adjust Aperture"), new Object[0]);
        }
        return arrayList;
    }

    public final boolean o(int i10) {
        int i11 = this.f21870k0;
        if ((i11 == 2 || i11 == 3) && Z.a.f().O()) {
            return i10 == 163 || i10 == 186 || i10 == 162 || i10 == 227 || i10 == 175;
        }
        return false;
    }

    public final int p(String str) {
        str.getClass();
        switch (str) {
            case "1.8":
                return O9.c.ic_config_aperture_f18;
            case "1.9":
                return O9.c.ic_config_aperture_f19;
            case "2.0":
                return O9.c.ic_config_aperture_v2_f20;
            case "2.2":
                return O9.c.ic_config_aperture_f22;
            case "2.5":
                return O9.c.ic_config_aperture_v2_f25;
            case "2.8":
                return O9.c.ic_config_aperture_v2_f28;
            case "3.0":
                return O9.c.ic_config_aperture_f30;
            case "4.0":
                return this.f21870k0 == 1 ? O9.c.ic_config_aperture_f40 : O9.c.ic_config_aperture_v2_f40;
            case "-1.0":
                return O9.c.ic_config_aperture_auto;
            case "1.42":
                return O9.c.ic_config_aperture_v2_f142;
            case "1.63":
                return O9.c.ic_config_aperture_v2_f163;
            default:
                return -1;
        }
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public void reset(int i10) {
        setComponentValue(i10, getDefaultValue(i10));
    }

    @Override // com.android.camera.data.data.c
    public void resetComponentValue(int i10) {
        setComponentValue(i10, getDefaultValue(i10));
    }

    public final Float s() {
        Float f10 = this.f21880p0;
        return Float.valueOf(f10 == null ? v() : f10.floatValue());
    }

    public final float t() {
        float f10 = this.f21881q;
        if (this.f21884s) {
            int i10 = this.f21883r;
            if (i10 == 1) {
                f10 = this.f21853a0;
            } else if (i10 == 3) {
                f10 = this.f21854b0;
            } else if (i10 != 4) {
                float f11 = this.f21861g;
                if (f11 < this.f21849W) {
                    f10 = this.f21853a0;
                } else if (f11 >= this.f21851Z && f11 < this.f21850Y) {
                    f10 = this.f21854b0;
                } else if (f11 >= this.f21850Y) {
                    f10 = this.f21856c0;
                }
            } else {
                f10 = this.f21856c0;
            }
        } else {
            int i11 = this.b;
            if (i11 == this.f21887w) {
                f10 = this.f21853a0;
            } else if (i11 == this.f21889y) {
                f10 = this.f21854b0;
            } else if (i11 == this.f21848V) {
                f10 = this.f21856c0;
            }
        }
        if (f21847r0) {
            Log.d(this.TAG, A.S.e(f10, "getCurrentInvalidAperture mInvalidAperture = "), new Object[0]);
        }
        return f10;
    }

    public float u(int i10) {
        int i11;
        Float fValueOf = Float.valueOf(C() ? this.f21869k : this.f21871l);
        if (!E()) {
            float fT = t();
            if (Float.compare(this.f21881q, 0.0f) == 0) {
                this.f21881q = fT;
            }
            if (Float.compare(this.f21881q, 0.0f) != 0) {
                fValueOf = Float.valueOf(this.f21881q);
            }
        } else if (!this.f21862g0 || (!((i11 = this.f21870k0) == 2 || i11 == 3) || F(this.f21861g))) {
            try {
                fValueOf = Float.valueOf(super.getComponentValue(i10));
            } catch (NumberFormatException e) {
                Log.w(this.TAG, " getCurrentShowApertureValue " + e.toString(), new Object[0]);
                fValueOf = Float.valueOf(v());
            }
        } else {
            fValueOf = Float.valueOf(-1.0f);
        }
        return fValueOf.floatValue();
    }

    public final float v() {
        int i10 = this.f21870k0;
        return i10 != 2 ? i10 != 3 ? this.f21869k : this.f21873m : this.f21871l;
    }

    public final String w() {
        return (this.f21874m0 || Objects.equals(((Y) Z.a.i().v(Y.class)).getComponentValue(this.mCurrentMode), com.android.camera.data.data.c.VALUE_ON)) ? Global.getContext().getString(O9.f.aperture_near_range_tip) : !E() ? Global.getContext().getString(O9.f.aperture_no_wide_camera_tip) : (!E() || F(this.f21861g)) ? "" : Global.getContext().getString(O9.f.aperture_invalid_zoomratio_tip);
    }

    public void x(C0996g c0996g) {
        int i10 = this.f21870k0;
        if (i10 != 2 && i10 != 3) {
            this.f21855c = C0998h.e(c0996g);
            return;
        }
        if (c0996g.f7079D == null) {
            float[] fArr = (float[]) d6.K.g(c0996g.d, C2215h.f21112t3, 47806);
            c0996g.f7079D = fArr;
            if (fArr != null && fArr.length < 1) {
                Log.d("CameraCapabilities", "com.xiaomi.lens.info.availableApertures invalid ,used default value ", new Object[0]);
                c0996g.f7079D = X.a.f9943f;
            }
        }
        this.f21855c = c0996g.f7079D;
    }

    public final void y(int i10) {
        this.mItems = Collections.unmodifiableList(n(i10));
    }

    public void z(int i10) {
        int i11 = this.f21870k0;
        if (i11 == 1) {
            if (i10 == 162) {
                this.f21865i = 2;
                return;
            } else if (i10 == 163 || i10 == 186) {
                this.f21865i = 1;
                return;
            } else {
                this.f21865i = 0;
                return;
            }
        }
        if (i11 == 2 || i11 == 3) {
            if (i10 == 162 || i10 == 163 || i10 == 186) {
                this.f21865i = 4;
            } else if (i10 != 225) {
                this.f21865i = 0;
            } else {
                this.f21865i = 3;
            }
        }
    }
}
