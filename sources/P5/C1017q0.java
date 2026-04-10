package P5;

import A.B2;
import A.C0570h3;
import A.C0589l2;
import A.C0644w3;
import P5.AbstractC0984a;
import P5.a1;
import android.graphics.Rect;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.media.ImageReader;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.android.camera.b;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera2.compat.MiCameraCompat;
import com.xiaomi.camera.imagecodec.OutputConfiguration;
import com.xiaomi.camera.isp.IspInterfaceIO;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.engine.CameraOperationMode;
import com.xiaomi.engine.PreProcessData;
import d6.C2215h;
import e6.C2260d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import r9.C3230a;
import r9.C3231b;
import r9.C3232c;
import w7.C3593b;
import w7.C3594c;
import x9.EnumC3628c;

/* JADX INFO: renamed from: P5.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1017q0 extends AbstractC1013o0<P9.o> {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f7495B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f7496C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f7497D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f7498E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f7499F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f7500G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f7501H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f7502I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f7503J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int[] f7504K;
    public int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f7505M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f7506N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public e6.t f7507O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int[] f7508P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    @NonNull
    public v9.d f7509Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f7510R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public Surface f7511S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public Surface f7512T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f7513U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f7514V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f7515W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f7516X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f7517Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f7518Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f7519a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int[] f7520b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f7521c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f7522d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f7523e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public a1 f7524f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public byte[] f7525g0;

    public static int[] z() {
        if (Z.a.f().K()) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.R() != null) {
                return c3593b.e.R();
            }
        }
        boolean z7 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.G();
    }

    public final void A() {
        String str = this.f7441a;
        Log.d(str, "initFeatureSetting: E", new Object[0]);
        Z z4 = this.b;
        H h10 = z4.f6871F.f6521a;
        Size size = h10.f6712n;
        Size size2 = h10.f6693j;
        Log.d(str, "initFeatureSetting: rawInputSize = " + size + ", yuvInputSize = " + size2, new Object[0]);
        Size size3 = z4.f6871F.f6521a.f6693j;
        int width = size3 == null ? size2.getWidth() : size3.getWidth();
        int height = size3 == null ? size2.getHeight() : size3.getHeight();
        if (width != size2.getWidth() || height != size2.getHeight()) {
            Log.d(str, C0644w3.j("initFeatureSetting: outputSize = ", size3), new Object[0]);
        }
        OutputConfiguration outputConfiguration = new OutputConfiguration(width, height, z4.f6871F.f6521a.f6634V);
        b.C0201b c0201bA = b.c.f12763a.a();
        CaptureResult captureResult = this.f7488w;
        if (c0201bA != null && captureResult != null) {
            com.android.camera.b.b().queryFeatureSetting(new IspInterfaceIO(new Size(size2.getWidth(), size2.getHeight()), new Size(size.getWidth(), size.getHeight()), outputConfiguration), C3230a.b(captureResult), null, false);
        }
        Log.d(str, "initFeatureSetting: X", new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperResolution", type = 0)
    public final void B(boolean z4) {
        byte[] bArr;
        b.C0201b c0201bA = b.c.f12763a.a();
        String str = this.f7441a;
        if (z4) {
            int[] iArrD = M.d(this.f7488w);
            Log.d(str, V1.A.g(new StringBuilder("prepareSR: hdr settings = "), iArrD), new Object[0]);
            byte[] bArrG = M.g(this.f7488w);
            CaptureResult captureResult = this.f7488w;
            if (captureResult == null) {
                Log.w("CaptureResultUtil", "getHdrSrRequestExpandRules, capture result is null", new Object[0]);
                bArr = new byte[0];
            } else {
                bArr = (byte[]) d6.K.j(captureResult, d6.I.f20753T, 57005);
            }
            if (bArr != null) {
                Log.d(str, "prepareSR: evExpandRules =" + Arrays.toString(bArr), new Object[0]);
            } else {
                Log.d(str, "prepareSR: no evExpandRules", new Object[0]);
            }
            e6.h hVar = new e6.h(z(), bArrG, z4, bArr);
            Log.d(str, "prepareSR: hdr ev values = " + hVar, new Object[0]);
            this.f7496C = hVar.b;
            int[] iArr = hVar.f21619c;
            this.f7504K = iArr;
            if (iArrD == null || iArrD.length < iArr.length) {
                Log.d(str, "prepareSR: illegal hdr settings", new Object[0]);
                this.f7520b0 = null;
            } else {
                this.f7520b0 = iArrD;
            }
            int[] iArr2 = this.f7504K;
            this.f7516X = iArr2[0];
            int iCount = (int) Arrays.stream(iArr2).filter(new com.android.camera2.compat.theme.custom.mm.cinemaster.e(this, 2)).count();
            this.f7517Y = iCount;
            this.f7497D = iCount + 1;
            return;
        }
        if (this.f7509Q.d() != 2 && this.f7509Q.d() != 3) {
            int iE = Wb.f.e("camera.sr.framecount", com.android.camera.data.data.o.s());
            this.f7496C = iE;
            this.f7497D = iE;
            if (c0201bA != null && c0201bA.d() > 1) {
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.e.D0() != -1) {
                    int iD0 = c3593b.e.D0();
                    this.f7496C = iD0;
                    this.f7497D = iD0;
                }
            }
            Log.d(str, "prepareSR: captureNum=" + this.f7496C, new Object[0]);
            return;
        }
        this.f7510R = true;
        if (this.f7509Q.a() == 3) {
            int iC = this.f7509Q.c() + this.f7509Q.b();
            this.f7496C = iC;
            this.f7497D = iC;
            Log.d(str, "prepareFusion: captureNum = " + this.f7496C, new Object[0]);
            return;
        }
        if (this.f7509Q.a() != 1) {
            Log.d(str, "prepareFusion: unknown type: " + this.f7509Q, new Object[0]);
        } else {
            int iB = this.f7509Q.b();
            this.f7496C = iB;
            this.f7497D = iB;
            Log.d(str, "prepareFusion: captureNum = " + this.f7496C, new Object[0]);
        }
    }

    public final void C(CaptureRequest.Builder builder, int i10) {
        if (this.f7509Q.d() != 2 || this.f7509Q.a() != 3 || this.f7511S == null || this.f7512T == null) {
            return;
        }
        if (i10 < this.f7509Q.b()) {
            builder.removeTarget(this.f7512T);
            builder.addTarget(this.f7511S);
            MiCameraCompat.instance().applyMultiFrameCount(builder, this.f7509Q.b());
            MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f7509Q.b());
            MiCameraCompat.instance().applyMfnrEnable(builder, false);
            MiCameraCompat.instance().applySuperResolution(builder, true);
            return;
        }
        builder.removeTarget(this.f7511S);
        builder.addTarget(this.f7512T);
        MiCameraCompat.instance().applyMultiFrameCount(builder, this.f7509Q.c());
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f7509Q.c());
        MiCameraCompat.instance().applyMfnrEnable(builder, true);
        MiCameraCompat.instance().applySuperResolution(builder, false);
    }

    @Override // P5.AbstractC1001i0
    public final long c() {
        return this.f7491z;
    }

    @Override // P5.AbstractC1001i0
    public final String f() {
        return "ShotParallelBurst";
    }

    @Override // P5.AbstractC1001i0
    public final boolean h() {
        return this.f7499F == this.f7496C;
    }

    @Override // P5.AbstractC1001i0
    @JacocoIgnore(ignore = false, key = "isFastShutterCallbackSupported", type = 0)
    public final void i() {
        AbstractC0984a.i iVar = this.f7444g;
        if (iVar != null) {
            iVar.onCaptureShutter(new W0(true, this.f7450m, false, false, this.f7455r));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v21, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v22, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v24, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01db  */
    @Override // P5.AbstractC1001i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k() {
        byte bByteValue;
        int i10;
        int[] iArr;
        int i11;
        a1 a1Var;
        C1497p c1497p;
        this.f7490y = true;
        H h10 = this.b.f6871F.f6521a;
        Log.d(this.f7441a, "prepare: configs " + h10, new Object[0]);
        Log.d(this.f7441a, "prepare: rawCallbackType = " + this.f7518Z, new Object[0]);
        boolean z4 = h10.f6616Q0;
        this.f7452o = h10.f6683h;
        this.f7513U = this.b.n2(this.f7488w);
        Z z7 = this.b;
        if (!Wb.g.k(z7, C0998h.e0(z7.f6870E), z7.f6871F.f6521a.f6658b0) || M.h(this.f7488w) != 1) {
            CaptureResult captureResult = this.f7488w;
            List<String> list = M.f6804a;
            if (captureResult == null) {
                Log.w("CaptureResultUtil", "getHdrSrDetectedScene, capture result is null", new Object[0]);
            } else {
                Byte b = (Byte) d6.K.j(captureResult, d6.I.f20747R, 57005);
                if (b != null) {
                    bByteValue = b.byteValue();
                }
                i10 = bByteValue != 1 ? 1 : 0;
            }
            bByteValue = 0;
            if (bByteValue != 1) {
            }
        }
        Log.d(this.f7441a, C0644w3.i("prepare: hdrSrStatus = ", i10), new Object[0]);
        if (Z.a.f().K() && 16 == this.f7518Z) {
            this.f7503J = 17;
            C3593b.C0436b.f29857a.e.getClass();
            this.f7496C = 1;
            this.f7497D = 1;
        } else if (32778 == this.d || 8 == (i11 = this.f7518Z) || 32 == i11 || 48 == i11 || 16 == i11 || 64 == i11 || ((a1Var = this.f7524f0) != null && a1Var.b().f7009Q)) {
            int i12 = this.f7518Z;
            if (8 == i12) {
                this.f7503J = 12;
            } else if (32 == i12) {
                this.f7503J = 15;
            } else if (48 == i12) {
                this.f7503J = 23;
            } else if (64 == i12) {
                this.f7503J = 27;
            } else {
                this.f7503J = 10;
            }
            f0.t0 t0Var = (f0.t0) Z.a.i().v(f0.t0.class);
            Z z10 = this.b;
            if (t0Var != null) {
                this.f7507O = t0Var.d;
            } else {
                byte[] bArrI = z10.f6871F.f6521a.f6748u1;
                if (bArrI == null) {
                    bArrI = M.i(this.f7488w);
                }
                String strA = Wb.f.a("camera.debug.superlowlight");
                boolean z11 = C3593b.f29847h;
                this.f7507O = e6.t.a(bArrI, strA, C3593b.C0436b.f29857a.e.P0(Z.a.f().K()));
            }
            String str = this.f7441a;
            Log.d(str, "prepareSuperNight: " + this.f7507O.toString(), new Object[0]);
            int i13 = this.f7507O.f21646a;
            this.f7496C = i13;
            this.f7497D = i13;
            this.f7522d0 = z10.f6871F.f6521a.f6739s1;
            CaptureResult captureResult2 = this.f7488w;
            if (captureResult2 == null) {
                Log.w("CaptureResultUtil", "getSuperNightCheckerAepLine, capture result is null", new Object[0]);
                iArr = new int[0];
            } else {
                iArr = (int[]) d6.K.j(captureResult2, d6.I.f20789e1, 47806);
            }
            this.f7508P = iArr;
            Log.d(str, V1.A.g(new StringBuilder("prepareSuperNight, mSuperNightAepLineValue: "), this.f7508P), new Object[0]);
            if (C3232c.c(this.f7503J)) {
                A();
            }
        } else {
            a1 a1Var2 = this.f7524f0;
            if (a1Var2 != null) {
                a1.a aVar = a1Var2.f6992g;
                if (aVar.f7017a) {
                    int i14 = aVar.b;
                    if (i14 != -1) {
                        this.f7503J = i14;
                        this.f7501H = aVar.f7027n;
                        this.f7502I = aVar.f7028o;
                        this.f7506N = aVar.f7037x;
                        String str2 = this.f7441a;
                        Log.d(str2, "prepareHDR: singleFrameHDR = " + this.f7506N, new Object[0]);
                        this.f7519a0 = aVar.f7033t;
                        Log.d(str2, "prepareHDR: isZslHdrEnable = " + this.f7519a0, new Object[0]);
                        this.f7520b0 = aVar.f7034u;
                        this.f7496C = aVar.f7018c;
                        this.f7497D = aVar.d;
                        this.f7504K = aVar.f7030q;
                        this.f7495B = aVar.f7038y;
                        this.L = aVar.f7031r;
                        this.f7505M = aVar.f7032s;
                        StringBuilder sb2 = new StringBuilder("prepareHdr: scene = ");
                        sb2.append(this.L);
                        sb2.append(",adrc = ");
                        sb2.append(this.f7505M);
                        sb2.append(",EvValue = ");
                        int[] iArr2 = this.f7504K;
                        sb2.append(iArr2 != null ? Arrays.toString(iArr2) : null);
                        Log.d(str2, sb2.toString(), new Object[0]);
                        this.f7516X = aVar.f7035v;
                        this.f7517Y = aVar.f7036w;
                        v9.d dVar = aVar.f7019f;
                        this.f7510R = dVar != null && (dVar.d() == 2 || aVar.f7019f.d() == 3);
                        this.f7509Q = aVar.f7019f;
                        this.f7525g0 = aVar.f6994A;
                        if (this.f7503J == 26) {
                            b.C0201b c0201bA = b.c.f12763a.a();
                            if (c0201bA != null) {
                                int iD = c0201bA.d();
                                boolean z12 = C3593b.f29847h;
                                C3593b.C0436b.f29857a.e.getClass();
                                if (iD >= 1) {
                                    this.f7503J = 7;
                                    this.f7496C = 1;
                                    this.f7497D = 1;
                                    Log.i(str2, "prepareHDR switch to quick shot hht(1 -> 1)", new Object[0]);
                                } else {
                                    A();
                                }
                            }
                        }
                    } else {
                        x(h10, i10);
                    }
                } else if (h10.f6593K0.a()) {
                    x(h10, i10);
                } else if (z4) {
                    this.f7503J = 3;
                    B(false);
                } else {
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    c3593b.getClass();
                    if (C3594c.f29863i) {
                        c3593b.e.getClass();
                    }
                    CaptureResult captureResult3 = this.f7488w;
                    Integer num = captureResult3 != null ? (Integer) captureResult3.get(CaptureResult.SENSOR_SENSITIVITY) : null;
                    boolean z13 = this.b.f6871F.f6521a.f6655a1;
                    Log.d(this.f7441a, "prepare: iso = " + num + " isHwMFNREnabled = " + z13, new Object[0]);
                    if (c3593b.e.j6()) {
                        this.f7500G = true;
                    } else {
                        this.f7500G = num != null && num.intValue() >= 800;
                    }
                    if (this.f7500G) {
                        if ((com.android.camera.module.L.f15593a == 188) == false || !z13) {
                            if (c3593b.e.j6()) {
                                this.f7503J = 7;
                                b.C0201b c0201bA2 = b.c.f12763a.a();
                                String str3 = this.f7441a;
                                if (num == null) {
                                    this.f7496C = 1;
                                    this.f7497D = 1;
                                    Log.i(str3, "iso null, switch to quick shot hht(1 -> 1)", new Object[0]);
                                } else {
                                    Z z14 = this.b;
                                    if (c0201bA2 != null && !z14.f6871F.f6521a.f6681g1) {
                                        int iIntValue = num.intValue();
                                        boolean z15 = C3593b.f29847h;
                                        if (iIntValue < c3593b.e.n6()) {
                                            int iD2 = c0201bA2.d();
                                            c3593b.e.getClass();
                                            if (iD2 >= 1) {
                                                this.f7496C = 1;
                                                this.f7497D = 1;
                                                Log.i(str3, "switch to quick shot hht(1 -> 1)", new Object[0]);
                                            }
                                        }
                                    } else if (c0201bA2 != null) {
                                        H h11 = z14.f6871F.f6521a;
                                        if (h11.f6681g1 || (c1497p = h11.f6579G1) == null || c1497p.f() || c0201bA2.i()) {
                                            int iC = L.c(z14.f6870E, this.f7488w);
                                            if (iC > 0) {
                                                this.f7496C = iC;
                                                this.f7497D = iC;
                                                Log.i(str3, K2.j.g(iC, "getHHTFrameNumber hht(", " -> 1)"), new Object[0]);
                                            } else {
                                                this.f7496C = 5;
                                                this.f7497D = 5;
                                                Log.i(str3, "default hht(5 -> 1)", new Object[0]);
                                            }
                                        } else {
                                            this.f7496C = 3;
                                            this.f7497D = 3;
                                            Log.i(str3, "switch to quick shot hht(3 -> 1)", new Object[0]);
                                        }
                                    }
                                }
                            } else if (!c3593b.e.Q1() && Z.a.f().K()) {
                                this.f7503J = 2;
                                this.f7496C = 5;
                                this.f7497D = 5;
                            }
                        }
                    }
                    if (this.f7503J == 0) {
                        this.f7496C = 1;
                        this.f7497D = 1;
                    }
                }
            }
        }
        Z z16 = this.b;
        H h12 = z16.f6871F.f6521a;
        boolean z17 = h12.f6560C2;
        String str4 = this.f7441a;
        if (z17) {
            C0996g c0996g = z16.f6870E;
            if (c0996g != null) {
                if (h12.f6689i0) {
                    boolean z18 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.h7()) {
                        Log.d(str4, "flash disable anchor", new Object[0]);
                    } else if (c0996g.i() == 0) {
                        int i15 = this.f7503J;
                        if (i15 == 3) {
                            Log.d(str4, "legacy SR disable anchor frame", new Object[0]);
                        } else if (i15 == 1) {
                            Log.d(str4, "legacy HDR enable anchor frame", new Object[0]);
                        } else if (i15 == 10 || i15 == 12) {
                            Log.d(str4, "legacy super night disable anchor frame", new Object[0]);
                        } else if (i15 == 15) {
                        }
                    } else {
                        boolean zI = Z.a.f().I();
                        int i16 = !zI ? 1 : 0;
                        boolean z19 = C3594c.f29863i;
                        boolean z20 = !z19;
                        int i17 = this.f7503J;
                        if (i17 == 15) {
                            zA0 = C0998h.A0(i16, 12, c0996g);
                            Log.d(str4, A.O.b("super night se anchor frame ", zA0), new Object[0]);
                        } else if (i17 == 3) {
                            zA0 = C0998h.A0(i16, 2, c0996g);
                            Log.d(str4, A.O.b("SR anchor frame ", zA0), new Object[0]);
                        } else if (i17 == 1 || i17 == 20 || C3232c.b(i17)) {
                            zA0 = zI ? C0998h.A0(i16, 5, c0996g) : C0998h.A0(i16, 102, c0996g);
                            Log.d(str4, A.O.b("HDR anchor frame ", zA0), new Object[0]);
                        } else {
                            int i18 = this.f7503J;
                            if (i18 == 10 || i18 == 12) {
                                zA0 = C0998h.A0(i16, this.f7522d0 != 0 ? 11 : 6, c0996g);
                                Log.d(str4, A.O.b("super night anchor frame ", zA0), new Object[0]);
                            } else if (i18 == 17) {
                                zA0 = C0998h.A0(i16, 100, c0996g);
                                Log.d(str4, A.O.b("cup capture anchor frame ", zA0), new Object[0]);
                            } else if (z19 && this.f7510R) {
                                zA0 = C0998h.A0(i16, 10, c0996g);
                                Log.d(str4, A.O.b("back fusion anchor frame ", zA0), new Object[0]);
                            } else {
                                Log.d(str4, "default anchor frame true", new Object[0]);
                                zA0 = z20;
                            }
                        }
                    }
                }
            }
            this.f7450m = zA0;
            this.f7453p = zA0;
            int iD3 = d(this.f7503J);
            this.f7451n = iD3;
            this.f7523e0 = false;
            String str5 = this.f7441a;
            Locale locale = Locale.ENGLISH;
            int i19 = this.f7503J;
            int i20 = this.f7496C;
            boolean z21 = this.f7500G;
            boolean z22 = this.f7450m;
            StringBuilder sbB = C0589l2.b(i19, i20, "prepare: algo=", " captureNum=", " doMFNR=");
            sbB.append(z21);
            sbB.append(" doSR=");
            sbB.append(z4);
            sbB.append(" anchor=");
            sbB.append(z22);
            sbB.append(" soundTime=");
            sbB.append(iD3);
            Log.d(str5, sbB.toString(), new Object[0]);
        }
        Log.d(str4, "anchor frame do not enable", new Object[0]);
        zA0 = false;
        this.f7450m = zA0;
        this.f7453p = zA0;
        int iD32 = d(this.f7503J);
        this.f7451n = iD32;
        this.f7523e0 = false;
        String str52 = this.f7441a;
        Locale locale2 = Locale.ENGLISH;
        int i192 = this.f7503J;
        int i202 = this.f7496C;
        boolean z212 = this.f7500G;
        boolean z222 = this.f7450m;
        StringBuilder sbB2 = C0589l2.b(i192, i202, "prepare: algo=", " captureNum=", " doMFNR=");
        sbB2.append(z212);
        sbB2.append(" doSR=");
        sbB2.append(z4);
        sbB2.append(" anchor=");
        sbB2.append(z222);
        sbB2.append(" soundTime=");
        sbB2.append(iD32);
        Log.d(str52, sbB2.toString(), new Object[0]);
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        Rect rect = this.f7487v;
        String str = this.f7441a;
        Z z4 = this.b;
        try {
            C1015p0 c1015p0 = new C1015p0(this);
            CaptureRequest.Builder builderY = y();
            ArrayList arrayList = new ArrayList();
            Log.d(str, "startSessionCapture mSequenceNum:" + this.f7496C, new Object[0]);
            for (int i10 = 0; i10 < this.f7496C; i10++) {
                if (C3594c.f29863i) {
                    if (this.f7513U) {
                        MiCameraCompat.instance().applyIspFrameIndex(builderY, i10);
                    }
                    C0996g c0996g = z4.f6870E;
                    C0996g c0996g2 = z4.f6870E;
                    if (C0998h.i(c0996g) == F3.f.T().A()) {
                        MiCameraCompat.instance().copyFpcDataFromCaptureResultToRequest(this.f7488w, builderY);
                    }
                    if (this.b.q2() || this.b.U()) {
                        Rect[] rectArr = (Rect[]) d6.K.j(this.f7488w, d6.I.l1, 47806);
                        if (rectArr != null) {
                            Log.d(str, "set mtk face", new Object[0]);
                            MiCameraCompat.instance().applyFaceRectangles(builderY, rectArr);
                        } else {
                            Log.d(str, "get mtk face = null", new Object[0]);
                        }
                        MiCameraCompat.instance().applyNotificationTrigger(builderY, true);
                        Rect rect2 = (Rect) d6.K.j(this.f7488w, d6.I.f20821n0, 47806);
                        if (rect2 != null) {
                            Log.d(str, "sat set mtkCrop = " + rect2, new Object[0]);
                            MiCameraCompat.instance().applyPostProcessCropRegion(builderY, rect2);
                        } else {
                            Log.d(str, "sat get mtkCrop = null", new Object[0]);
                        }
                    } else if (C0998h.i(c0996g2) == F3.f.T().A() || this.f7503J == 3) {
                        Rect rectG = Ch.j.g(rect, z4.f6871F.f6521a.f6658b0);
                        if (C0998h.J3(c0996g2)) {
                            float f10 = (C3593b.C0436b.f29857a.A1() && C0998h.i(c0996g2) == F3.f.T().A()) ? z4.f6871F.f6521a.f6658b0 : 1.0f;
                            Log.d(str, "isZoomRatioSupported, uw/sr set zoomRatio = " + f10, new Object[0]);
                            d6.K.b(builderY, CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(f10), false);
                        } else if (C3593b.C0436b.f29857a.A1() && C0998h.i(c0996g2) == F3.f.T().A()) {
                            Log.d(str, "supportMtkCropRegion: uw/sr set crop = " + rectG, new Object[0]);
                            d6.K.b(builderY, CaptureRequest.SCALER_CROP_REGION, rectG, false);
                        } else {
                            Log.d(str, "uw/sr set crop = " + rect, new Object[0]);
                            d6.K.b(builderY, CaptureRequest.SCALER_CROP_REGION, rect, false);
                        }
                        Log.d(str, "uw/sr set mtkCrop = " + rectG, new Object[0]);
                        MiCameraCompat.instance().applyPostProcessCropRegion(builderY, rectG);
                    }
                }
                w(builderY, i10, this.f7503J);
                if (this.f7510R) {
                    C(builderY, i10);
                }
                arrayList.add(builderY.build());
            }
            int i11 = C0998h.i(z4.f6870E);
            BufferFormat bufferFormat = this.f7485A;
            if (bufferFormat == null) {
                bufferFormat = new BufferFormat(this.f7486u.getWidth(), this.f7486u.getHeight(), 35);
            }
            PreProcessData preProcessDataR = r(builderY.build(), bufferFormat, i11);
            if (preProcessDataR != null) {
                u(preProcessDataR);
            }
            LogK.i(str, "startSessionCapture request number:" + arrayList.size());
            L3.l.g().c("algo_prepare_capture");
            L3.l.g().m("algo_device_capture");
            L3.l.g().c("shot_prepare_capture");
            L3.l.g().m("shot_device_capture");
            this.f7489x = z4.q().captureBurst(arrayList, c1015p0, this.f7442c) + "_" + hashCode();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                O0.a.a("capture burst for camera " + z4.f6950a, (CaptureRequest) it.next());
            }
            C0570h3.a(z4.hashCode(), this.f7496C);
        } catch (CameraAccessException e) {
            Log.e(str, "Failed to captureBurst, CameraAccessException", e);
            z4.c0(e.getReason());
        } catch (IllegalArgumentException e2) {
            Log.e(str, "Failed to captureBurst, IllegalArgument", e2);
            z4.c0(257);
        } catch (IllegalStateException e4) {
            Log.e(str, "Failed to captureBurst, IllegalState", e4);
            z4.c0(256);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:252:0x0669 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v13, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v54, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v55, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(CaptureRequest.Builder builder, int i10, int i11) {
        int[] iArr;
        int[] iArr2;
        boolean zU3;
        int[] iArr3;
        Surface surface;
        Surface surface2;
        if (i11 == 1) {
            CaptureResult captureResult = this.f7488w;
            List<String> list = M.f6804a;
            if (captureResult == null) {
                Log.w("CaptureResultUtil", "getHdrCapturePreCollectEnable, capture result is null", new Object[0]);
                iArr = new int[0];
            } else {
                iArr = (int[]) d6.K.j(captureResult, d6.I.f20715F1, 47806);
            }
            if (i10 > this.f7496C) {
                throw new RuntimeException(C0644w3.i("wrong request index ", i10));
            }
            if (iArr != null && iArr.length <= i10) {
                throw new IllegalArgumentException("wrong HdrCapturePreCollectEnable");
            }
            MiCameraCompat.instance().applyMultiFrameIndex(builder, i10 + 1);
            MiCameraCompat.instance().applyMultiFrameCount(builder, this.f7496C);
            MiCameraCompat.instance().applyIspFrameIndex(builder, i10);
            MiCameraCompat.instance().applyIspFrameCount(builder, this.f7496C);
            int[] iArr4 = this.f7504K;
            int i12 = iArr4 != null ? iArr4[i10] : 0;
            if (this.f7501H) {
                MiCameraCompat.instance().applyHdrBracketMode(builder, (byte) (i12 < 0 ? 1 : 0));
            } else {
                MiCameraCompat.instance().applyHdrBracketMode(builder, (byte) 1);
            }
            if (C3232c.b(this.f7503J)) {
                MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f7496C);
                Integer num = (Integer) d6.K.g(this.b.f6870E.d, C2215h.f20994X3, 47806);
                if (num != null && num.intValue() == 0) {
                    MiCameraCompat.instance().applyMtkProcessRaw(builder, 0);
                }
            } else if (this.f7503J == 20) {
                MiCameraCompat.instance().applyMultiFrameInputNum(builder, 1);
            } else {
                MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f7496C);
            }
            boolean zO = M.o(this.f7488w);
            boolean z4 = C3594c.f29863i;
            if (!z4 || zO) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.e.getClass();
                if (zO) {
                    boolean z10 = i10 == 0;
                    d6.K.b(builder, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.valueOf(z10), false);
                    K.a(builder, (z4 && z10) ? false : true);
                }
            } else {
                K.a(builder, true);
            }
            if (this.L == 0) {
                C0996g c0996g = this.b.f6870E;
                if (c0996g.f7359p4 == null) {
                    d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21008a3;
                    if (c0996g.B0(j10.b())) {
                        Byte b = (Byte) d6.K.g(c0996g.d, j10, 47806);
                        c0996g.f7359p4 = Byte.valueOf(b == null ? (byte) 0 : b.byteValue());
                    } else {
                        c0996g.f7359p4 = (byte) 0;
                    }
                }
                if (c0996g.f7359p4.byteValue() == 1) {
                    MiCameraCompat.instance().applyNoiseReduction(builder, i10 == 0);
                }
            }
            d6.K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(i12), false);
            if (iArr != null) {
                d6.K.e(builder, d6.s.f21230F3, Integer.valueOf(iArr[i10]));
            }
            MiCameraCompat.instance().applyHdrParameter(builder, Integer.valueOf(this.L), Integer.valueOf(this.f7505M));
            MiCameraCompat.instance().applyMiHDRSR(builder, false);
            MiCameraCompat.instance().applyZslHdrEnabled(builder, this.f7519a0);
            MiCameraCompat.instance().applySuperNightRawEnabled(builder, false);
            if (C0998h.N2(this.b.f6870E) && this.f7525g0 != null) {
                MiCameraCompat.instance().applySnapshotReqInfo(builder, this.f7525g0);
            }
            boolean z11 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            Object[] objArr = !c3593b.e.w5() ? !c3593b.e.U3() || ((iArr2 = this.f7520b0) != null ? iArr2[i10] != 1 : i12 != 0) : (iArr3 = this.f7520b0) != null ? iArr3[i10] != 1 : i12 != 0;
            int i13 = this.f7457t;
            if (i13 == 1 || i13 == 2) {
                zU3 = true;
            } else if (i13 == 3) {
                zU3 = c3593b.e.f5();
            } else {
                if (i13 == 4) {
                    c3593b.e.getClass();
                } else if (i13 == -1 && (C0998h.i(this.b.f6870E) == F3.f.T().x() || C0998h.i(this.b.f6870E) == F3.f.T().A())) {
                    zU3 = c3593b.e.U3();
                }
                zU3 = false;
            }
            boolean zL1 = (C0998h.i(this.b.f6870E) == F3.f.T().m() || C0998h.i(this.b.f6870E) == F3.f.T().p()) ? c3593b.e.L1() : false;
            if (objArr != false && this.b.f6959m && c3593b.e.x6() && this.b.f6871F.f6521a.f6686h2) {
                Log.d(this.f7441a, "Mfhdr quickshot enabled，disable mfnr", new Object[0]);
                objArr = false;
            }
            if (L.g(this.b.f6870E, this.f7488w) || !((objArr == true && zU3 && this.b.q2() && this.f7496C < 4) || ((objArr == true && zL1 && this.f7496C <= 4) || this.f7506N || ((objArr == true && zU3 && c3593b.e.U3()) || (objArr == true && this.f7501H))))) {
                Log.d(this.f7441a, C0644w3.i("applyHdrParameter disable mfnr EV = ", i12), new Object[0]);
                MiCameraCompat.instance().applyMfnrEnable(builder, false);
            } else {
                Log.d(this.f7441a, C0644w3.i("applyHdrParameter enable mfnr EV = ", i12), new Object[0]);
                MiCameraCompat.instance().applyMfnrEnable(builder, true);
            }
            if (C0998h.V1(this.b.f6870E)) {
                MiCameraCompat.instance().applyHdrBokeh(builder, this.f7501H);
            }
            if (c3593b.B1()) {
                MiCameraCompat.instance().applyIspFrameCount(builder, this.f7496C);
                MiCameraCompat.instance().applyIspFrameIndex(builder, i10);
                int i14 = this.f7503J;
                if (20 == i14) {
                    Log.d(this.f7441a, "enable isp tuning capture hint for HDR reprocess", new Object[0]);
                    MiCameraCompat.instance().applyIspPackedRawSupport(builder, 1);
                    MiCameraCompat.instance().applyIspMetaType(builder, (byte) 1);
                    MiCameraCompat.instance().applyIspPackedRawEnable(builder, 1);
                    if (this.f7495B == 1) {
                        MiCameraCompat.instance().applyIspTuningHint(builder, 5007);
                    } else {
                        MiCameraCompat.instance().applyIspTuningHint(builder, 5005);
                    }
                } else if (C3232c.b(i14)) {
                    Log.d(this.f7441a, "enable isp tuning capture hint for HDR/MFNR reprocess", new Object[0]);
                    MiCameraCompat.instance().applyIspPackedRawSupport(builder, 1);
                    MiCameraCompat.instance().applyIspMetaType(builder, (byte) 1);
                    int i15 = this.f7503J;
                    if (i15 == 26) {
                        if (this.f7495B == 1) {
                            MiCameraCompat.instance().applyIspTuningHint(builder, 5007);
                        } else {
                            MiCameraCompat.instance().applyIspTuningHint(builder, 5005);
                        }
                    } else if (i15 == 25) {
                        MiCameraCompat.instance().applyIspTuningHint(builder, 1);
                    }
                } else {
                    int i16 = this.f7495B;
                    if (i16 == 0) {
                        Log.d(this.f7441a, "enable isp tuning capture hint for HDR", new Object[0]);
                        MiCameraCompat.instance().applyIspTuningHint(builder, 5005);
                    } else if (i16 == 1) {
                        Log.d(this.f7441a, "enable isp tuning capture hint for LLHDR", new Object[0]);
                        MiCameraCompat.instance().applyIspTuningHint(builder, 5007);
                    }
                }
            }
            int i17 = this.b.f6871F.f6521a.f6680g0;
            c3593b.e.getClass();
            if (c3593b.e.p1() > 0 && this.b.f6960n) {
                Log.d(this.f7441a, "prepareHDR: if isHdrDegradeMFNREnabled needed set HDR false ", new Object[0]);
                MiCameraCompat.instance().applyHDR(builder, false);
                MiCameraCompat.instance().applyIspTuningHint(builder, 0);
            }
            String str = this.f7441a;
            Z z12 = this.b;
            C0996g c0996g2 = z12.f6870E;
            if (C0998h.J0(c0996g2)) {
                ImageReader imageReader = z12.f6868D.f6527f;
                if (imageReader != null) {
                    Log.d(str, "disableRtStreamTargetForHDRIfNeed: disable QR stream", new Object[0]);
                    builder.removeTarget(imageReader.getSurface());
                }
                if (C0998h.H0(c0996g2)) {
                    Surface surface3 = z12.f6868D.f6535n;
                    if (surface3 != null) {
                        Log.e(str, C0644w3.i("disableRtStreamTargetForHDRIfNeed: disable realtime stream,requestIndex:", i10), new Object[0]);
                        builder.removeTarget(surface3);
                    }
                } else {
                    int[] iArr5 = this.f7504K;
                    if (iArr5 == null || iArr5.length <= i10) {
                        Log.d(str, "disableRtStreamTargetForHDRIfNeed: mHdrCheckerEvValue exception!", new Object[0]);
                    } else if (C0998h.I0(c0996g2)) {
                        int i18 = this.f7504K[i10];
                        if (i18 != 0) {
                            Log.e(str, C0644w3.i("disableRtStreamTargetForHDRIfNeed: EV not 0 : ", i18), new Object[0]);
                            if (this.f7523e0) {
                                builder.addTarget(z12.f6868D.f6535n);
                            }
                        } else {
                            Surface surface4 = z12.f6868D.f6535n;
                            if (this.f7523e0 && surface4 != null) {
                                Log.e(str, C0644w3.i("disableRtStreamTargetForHDRIfNeed: disable realtime stream, ev : ", i18), new Object[0]);
                                builder.removeTarget(surface4);
                            }
                        }
                    }
                }
            } else {
                Log.d(str, "disableRtStreamTargetForHDRIfNeed: checkNeedDisableRtStreamForHDR false", new Object[0]);
            }
        } else if (i11 == 2) {
            MiCameraCompat.instance().applySwMfnrEnable(builder, this.f7500G);
            MiCameraCompat.instance().applyMfnrEnable(builder, false);
        } else if (i11 == 3) {
            MiCameraCompat.instance().applyMultiFrameIndex(builder, i10 + 1);
            MiCameraCompat.instance().applyMultiFrameCount(builder, this.f7496C);
            MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f7497D);
            MiCameraCompat.instance().applyMfnrEnable(builder, false);
            MiCameraCompat.instance().applyHDR(builder, false);
            MiCameraCompat.instance().applySuperResolution(builder, true);
            MiCameraCompat.instance().applyLiveShot(builder, com.android.camera.data.data.j.L() ? 1 : 0);
            CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
            Boolean bool = (Boolean) builder.get(key);
            boolean z13 = C3593b.f29847h;
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            if (!c3593b2.e.l5() || Boolean.FALSE.equals(bool)) {
                K.a(builder, true);
                K.f(builder, true);
            }
            boolean z14 = C3594c.f29863i;
            String str2 = this.f7441a;
            if (z14 && c3593b2.B1()) {
                Log.d(str2, "enable isp tuning capture hint for MFSR", new Object[0]);
                MiCameraCompat.instance().applyIspTuningHint(builder, 5006);
                MiCameraCompat.instance().applyNoiseReduction(builder, false);
                MiCameraCompat.instance().applyHighQualityReprocess(builder, false);
                MiCameraCompat.instance().applyIspFrameCount(builder, this.f7496C);
                MiCameraCompat.instance().applyIspFrameIndex(builder, i10);
            }
            if (this.f7504K == null || !this.f7502I) {
                MiCameraCompat.instance().applyMiHDRSR(builder, false);
            } else {
                MiCameraCompat.instance().applyMiHDRSR(builder, true);
                MiCameraCompat.instance().applyHDR(builder, false);
                if (this.f7504K[i10] == this.f7516X) {
                    c3593b2.e.getClass();
                    MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f7496C - this.f7517Y);
                    MiCameraCompat.instance().applySuperResolution(builder, true);
                } else {
                    c3593b2.e.getClass();
                    MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f7517Y);
                    MiCameraCompat.instance().applySuperResolution(builder, false);
                }
                d6.K.b(builder, CaptureRequest.CONTROL_AE_LOCK, Boolean.TRUE, false);
                Locale locale = Locale.ENGLISH;
                Log.d(str2, B2.e(i10, this.f7504K[i10], "HdrSrEv[", "]="), new Object[0]);
                d6.K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f7504K[i10]), false);
                MiCameraCompat.instance().applyHdrBracketMode(builder, (byte) 1);
            }
            if (this.f7503J == 3) {
                Boolean bool2 = (Boolean) builder.get(key);
                if (c3593b2.e.l5() && !Boolean.FALSE.equals(bool2)) {
                    Z z15 = this.b;
                    C0996g c0996g3 = z15.f6870E;
                    if (C0998h.c(c0996g3)) {
                        ImageReader imageReader2 = z15.f6868D.f6527f;
                        if (imageReader2 != null) {
                            builder.removeTarget(imageReader2.getSurface());
                        }
                        if ((i10 != 0 || !C0998h.b(c0996g3)) && (surface = z15.f6868D.f6535n) != null) {
                            builder.removeTarget(surface);
                        }
                    }
                }
            }
        } else if (i11 == 7) {
            Log.i(this.f7441a, "HHT algo in applyAlgoParameter", new Object[0]);
            MiCameraCompat.instance().applySwMfnrEnable(builder, this.f7500G);
            MiCameraCompat.instance().applyMfnrEnable(builder, false);
            MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f7496C);
            MiCameraCompat.instance().applyHHT(builder, true);
            MiCameraCompat.instance().applyHDR(builder, false);
        } else if (i11 == 10 || i11 == 12 || i11 == 15) {
            if (i10 > this.f7496C) {
                throw new RuntimeException(C0644w3.i("wrong request index ", i10));
            }
            Locale locale2 = Locale.ENGLISH;
            String str3 = this.f7441a;
            Log.d(str3, B2.e(i10, this.f7507O.b[i10], "applySuperNightParameter: request[", "].ev = "), new Object[0]);
            if (C3594c.f29863i) {
                K.a(builder, true);
            } else if (Z.a.f().K()) {
                MiCameraCompat.instance().applyHdrBracketMode(builder, (byte) 1);
            }
            boolean zC = C3232c.c(this.f7503J);
            Z z16 = this.b;
            if (zC) {
                Log.d(str3, "apply raw super night params", new Object[0]);
                d6.K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f7507O.b[i10]), false);
                MiCameraCompat.instance().applyIspMetaType(builder, (byte) 1);
                MiCameraCompat.instance().applySuperNightRawEnabled(builder, true);
                Integer num2 = (Integer) d6.K.g(z16.f6870E.d, C2215h.f20994X3, 47806);
                if (num2 == null || num2.intValue() != 0) {
                    MiCameraCompat.instance().applyMtkProcessRaw(builder, 1);
                } else {
                    MiCameraCompat.instance().applyMtkProcessRaw(builder, 0);
                }
                int[] iArr6 = this.f7508P;
                MiCameraCompat.instance().applyIspTuningHint(builder, (iArr6 == null || iArr6.length < 2 || iArr6[0] != 1) ? 5008 : iArr6[1]);
                if (this.f7503J == 15) {
                    Log.d(str3, "disable zsl for supernight se", new Object[0]);
                    d6.K.b(builder, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE, false);
                }
            } else {
                d6.K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f7507O.b[i10]), false);
                MiCameraCompat.instance().applyIspTuningHint(builder, 5003);
                if (16 == this.f7518Z) {
                    Integer num3 = (Integer) d6.K.h(builder, d6.s.f21289S0, 47806);
                    if (this.f7522d0 != 0) {
                        MiCameraCompat.instance().applyMiviNightMotionMode(builder, this.f7522d0);
                        MiCameraCompat.instance().applyMiviSuperNightMode(builder, 0);
                    } else if (num3 != null && (num3.intValue() == 0 || 10 == num3.intValue())) {
                        Log.w(str3, "force set mivi super night mode from " + num3 + " to 1", new Object[0]);
                        MiCameraCompat.instance().applyMiviSuperNightMode(builder, 1);
                    }
                }
            }
            MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f7497D);
            MiCameraCompat.instance().applySwMfnrEnable(builder, false);
            MiCameraCompat.instance().applyMfnrEnable(builder, false);
            MiCameraCompat.instance().applyMultiFrameIndex(builder, i10 + 1);
            MiCameraCompat.instance().applyMultiFrameCount(builder, this.f7496C);
            if (this.f7503J == 10 && C0998h.P2(z16.f6870E) && this.f7507O.b[i10] == 0) {
                MiCameraCompat.instance().applySuperNightScene(builder, false);
                MiCameraCompat.instance().applyMfnrEnable(builder, true);
                MiCameraCompat.instance().applySuperNightMfnr(builder, true);
            }
            f0.t0 t0Var = (f0.t0) Z.a.i().v(f0.t0.class);
            if (((t0Var != null && t0Var.f21970m && i10 == 0) || this.f7522d0 != 0) && (surface2 = z16.f6868D.f6535n) != null) {
                builder.removeTarget(surface2);
                Log.d(str3, "Remove preview surface required for night capture", new Object[0]);
            }
        } else if (i11 != 20) {
            if (i11 != 23) {
                if (i11 != 17) {
                    if (i11 != 18) {
                        switch (i11) {
                        }
                    } else {
                        int i19 = this.b.f6871F.f6521a.Y2;
                        if (2 == i19) {
                            d6.K.e(builder, d6.s.f21376j2, -1L);
                        }
                        Log.d(this.f7441a, A.O.c(new StringBuilder("applyPureViewParameter mSequenceNum:"), this.f7496C, i19, " capture type:"), new Object[0]);
                        MiCameraCompat.instance().applyMultiFrameIndex(builder, i10 + 1);
                        MiCameraCompat.instance().applyMultiFrameCount(builder, this.f7496C);
                        MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f7496C);
                        MiCameraCompat.instance().applyPureViewEnabled(builder, true);
                        MiCameraCompat.instance().applySwMfnrEnable(builder, false);
                        MiCameraCompat.instance().applyMfnrEnable(builder, false);
                        MiCameraCompat.instance().applySuperResolution(builder, false);
                        d6.K.d(builder, d6.s.f21417q3, Integer.valueOf(i19));
                    }
                } else {
                    if (i10 > this.f7496C) {
                        throw new IllegalArgumentException(C0644w3.i("wrong request index ", i10));
                    }
                    boolean z17 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e.getClass();
                    int[] iArr7 = {0};
                    Locale locale3 = Locale.ENGLISH;
                    Log.d(this.f7441a, B2.e(i10, iArr7[i10], "applyFrontCupParameter: request[", "].ev = "), new Object[0]);
                    K.a(builder, true);
                    d6.K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(iArr7[i10]), false);
                    MiCameraCompat.instance().applyMultiFrameInputNum(builder, this.f7497D);
                    MiCameraCompat.instance().applySwMfnrEnable(builder, false);
                    MiCameraCompat.instance().applyMfnrEnable(builder, false);
                    MiCameraCompat.instance().applyHdrBracketMode(builder, (byte) 1);
                }
            }
        }
        if (C3594c.f29863i) {
            MiCameraCompat.instance().copyAiSceneFromCaptureResultToRequest(this.f7488w, builder);
        } else if (this.b.q2()) {
            K.w0(this.b.f6870E, builder, false);
            K.p0(this.b.f6870E, builder, false);
        }
    }

    public final void x(H h10, int i10) {
        this.f7501H = h10.f6668d1 || h10.f6672e1;
        boolean z4 = this.b.f6871F.f6521a.f6680g0 != 0;
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean z10 = c3593b.e.g() && z4;
        if (h10.f6593K0.b() && i10 == 1) {
            Log.d(this.f7441a, "prepare: HdrSR", new Object[0]);
            this.f7503J = 3;
            boolean z11 = !z10;
            this.f7502I = z11;
            B(z11);
            return;
        }
        if (i10 != 1) {
            this.f7503J = 7;
            this.f7496C = 1;
            this.f7497D = 1;
            Log.d(this.f7441a, "checkHdrLegacy hdr reset to hht", new Object[0]);
            return;
        }
        c3593b.q1();
        c3593b.H1();
        this.f7503J = 1;
        Z z12 = this.b;
        this.f7506N = z12.u1(z12.f6870E);
        boolean z13 = this.b.f6871F.f6521a.f6680g0 != 0;
        if ((c3593b.e.g() && z13) || (c3593b.e.p1() > 0 && this.b.f6960n)) {
            Log.d(this.f7441a, "prepareHDR: user mfnr capture since ev changed or support HdrDegradeMFNR! ", new Object[0]);
            this.f7506N = true;
        }
        Log.d(this.f7441a, "prepareHDR: singleFrameHDR = " + this.f7506N, new Object[0]);
        this.f7519a0 = M.o(this.f7488w);
        Log.d(this.f7441a, "prepareHDR: isZslHdrEnable = " + this.f7519a0, new Object[0]);
        int[] iArrD = M.d(this.f7488w);
        Log.d(this.f7441a, V1.A.g(new StringBuilder("prepareHDR: requestSettings = "), iArrD), new Object[0]);
        if (this.f7506N) {
            this.f7520b0 = null;
            this.f7496C = 1;
            this.f7497D = 1;
            if (c3593b.e.g() && z13) {
                this.f7504K = new int[]{this.b.f6871F.f6521a.f6680g0};
            } else {
                this.f7504K = new int[]{0};
            }
            if (this.f7503J == 26) {
                this.f7503J = 7;
            }
        } else {
            e6.h hVar = new e6.h(M.g(this.f7488w), z());
            this.f7495B = hVar.f21618a;
            int i11 = hVar.b;
            this.f7496C = i11;
            this.f7497D = i11;
            int[] iArr = hVar.f21619c;
            this.f7504K = iArr;
            if (iArrD == null || iArrD.length < iArr.length) {
                Log.d(this.f7441a, "prepareHDR: illegal hdr settings", new Object[0]);
                this.f7520b0 = null;
            } else {
                this.f7520b0 = iArrD;
            }
        }
        this.L = M.f(this.f7488w);
        this.f7505M = M.e(this.f7488w);
        String str = this.f7441a;
        StringBuilder sb2 = new StringBuilder("prepareHdr: scene = ");
        sb2.append(this.L);
        sb2.append(",adrc = ");
        sb2.append(this.f7505M);
        sb2.append(",EvValue = ");
        int[] iArr2 = this.f7504K;
        sb2.append(iArr2 != null ? Arrays.toString(iArr2) : null);
        Log.d(str, sb2.toString(), new Object[0]);
    }

    public final CaptureRequest.Builder y() throws IllegalStateException, CameraAccessException {
        C0996g c0996g;
        Surface surfaceQ;
        boolean z4;
        Size size;
        int i10;
        boolean z7;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int[] iArr;
        String strB;
        CaptureRequest.Builder builder;
        C0996g c0996g2;
        int i17;
        C0996g c0996g3;
        C0996g c0996g4;
        C0996g c0996g5;
        Z z10 = this.b;
        CaptureRequest.Builder builderA = z10.f6916v.a(EnumC3628c.b, z10.f6871F.b);
        Z z11 = this.b;
        int i18 = 17;
        if (z11.f6871F.f6521a.f6729q1) {
            Surface surfaceN = z11.f6868D.n(5);
            if (17 == this.f7503J) {
                surfaceN = this.b.f6868D.n(15);
                this.f7486u = this.b.f6871F.f6521a.f6703l;
            }
            Size sizeD = Xb.E.d(surfaceN);
            Log.d(this.f7441a, String.format(Locale.ENGLISH, "[QCFA] add surface %s to capture request, size is: %s", surfaceN, sizeD), new Object[0]);
            builderA.addTarget(surfaceN);
            if (17 != this.f7503J) {
                this.f7485A = p(sizeD);
            }
            z7 = false;
        } else {
            if (z11.q2() || this.b.U()) {
                int iG = this.b.G();
                this.f7457t = iG;
                int i19 = this.f7503J;
                int i20 = 15 == i19 ? 32 : 35;
                if (10 == i19 && 16 == this.f7518Z) {
                    Surface surfaceO = this.b.f6868D.o(iG);
                    builderA.addTarget(surfaceO);
                    size = Xb.E.d(surfaceO);
                    Log.d(this.f7441a, String.format(Locale.ENGLISH, "[SAT] add raw surface %s to capture request, size is: %s", surfaceO, size), new Object[0]);
                    Z z12 = this.b;
                    Size sizeD2 = Xb.E.d(z12.f6868D.k(this.f7457t, z12.r2()));
                    if (sizeD2 != null && (sizeD2.getWidth() != size.getWidth() || sizeD2.getHeight() != size.getHeight())) {
                        size = new Size(sizeD2.getWidth(), sizeD2.getHeight());
                        Log.d(this.f7441a, C0644w3.j("[SAT]override output size to ", sizeD2), new Object[0]);
                    }
                    this.f7514V = this.b.H();
                    i10 = 1 == this.f7457t ? 3 : 513;
                } else {
                    if (this.f7513U) {
                        Z z13 = this.b;
                        surfaceQ = z13.f6868D.h(iG, z13.r2());
                        size = this.b.d2();
                        MiCameraCompat.instance().applyIspFrameCount(builderA, this.f7496C);
                    } else {
                        if ((i19 == 1 || i19 == 20 || C3232c.b(i19)) && !this.f7502I && com.android.camera.data.data.o.N() && (c0996g = this.b.f6870E) != null && 3 == C0998h.c0(c0996g)) {
                            Z z14 = this.b;
                            surfaceQ = z14.f6868D.q(this.f7457t, z14.r2());
                            z4 = true;
                        } else {
                            surfaceQ = null;
                            z4 = false;
                        }
                        H h10 = this.b.f6871F.f6521a;
                        C2260d c2260d = h10.f6760x;
                        if (c2260d != null && c2260d.f21609a && this.f7503J == 3 && 2 == this.f7457t && h10.f6658b0 >= 2.0f) {
                            Log.d(this.f7441a, "[SAT] add binning sr surface ", new Object[0]);
                            surfaceQ = this.b.f6868D.n(31);
                        }
                        if (surfaceQ == null) {
                            Z z15 = this.b;
                            surfaceQ = z15.f6868D.k(this.f7457t, z15.r2());
                        }
                        Size sizeD3 = Xb.E.d(surfaceQ);
                        if (z4) {
                            size = new Size(sizeD3.getWidth() / 4, sizeD3.getHeight());
                            String str = this.f7441a;
                            Locale locale = Locale.ENGLISH;
                            Log.d(str, C0644w3.j("[SAT]hdr fusion mode, size is: ", size), new Object[0]);
                        } else {
                            size = sizeD3;
                        }
                    }
                    if (C0998h.Q0(this.b.F())) {
                        MiCameraCompat.instance().applyRemosaicEnabled(builderA, this.f7513U);
                    }
                    int i21 = this.f7503J;
                    if (i21 == 15) {
                        Z z16 = this.b;
                        surfaceQ = z16.f6871F.f6521a.f6682g3 ? z16.f6868D.n(34) : z16.f6868D.n(15);
                        size = Xb.E.d(surfaceQ);
                    } else if (20 == i21 || C3232c.b(i21)) {
                        surfaceQ = this.b.f6868D.n(15);
                    }
                    String str2 = this.f7441a;
                    Locale locale2 = Locale.ENGLISH;
                    Log.d(str2, String.format(locale2, "[SAT] add main surface %s to capture request, size is: %s", surfaceQ, size), new Object[0]);
                    this.f7514V = this.b.H();
                    builderA.addTarget(surfaceQ);
                    int i22 = (surfaceQ == this.b.f6868D.n(0) || (this.b.f6868D.n(11) != null && surfaceQ == this.b.f6868D.n(11))) ? 3 : 513;
                    if (this.f7510R) {
                        Surface surfaceN2 = this.b.f6868D.n(3);
                        Log.d(this.f7441a, String.format(locale2, "[SAT] add ultra tele surface %s to capture request, size is: %s", surfaceN2, Xb.E.d(surfaceN2)), new Object[0]);
                        this.f7515W = F3.f.T().s();
                        this.f7512T = surfaceN2;
                        this.f7511S = surfaceQ;
                        builderA.addTarget(surfaceN2);
                        MiCameraCompat.instance().applySatFusionEnabled(builderA, true);
                        MiCameraCompat.instance().applySatFusionType(builderA, this.f7509Q.d());
                        i10 = 516;
                    } else {
                        MiCameraCompat.instance().applySatFusionEnabled(builderA, false);
                        MiCameraCompat.instance().applySatFusionType(builderA, v9.d.b.d());
                        i10 = i22;
                    }
                }
                int i23 = this.f7503J;
                if (15 == i23 || 27 == i23) {
                    this.f7485A = o(CameraOperationMode.SESSION_OPERATION_MODE_RAW_SUPER_NIGHT_SE, size, i20, i10);
                    this.f7486u = this.b.f6871F.f6521a.f6688i;
                } else if (C3232c.b(i23) || 20 == this.f7503J) {
                    this.f7485A = o(CameraOperationMode.SESSION_OPERATION_MODE_RAW_SUPER_NIGHT_SE, size, i20, i10);
                } else {
                    C0996g c0996g6 = this.b.f6870E;
                    if (c0996g6 != null && C0998h.U0(c0996g6) && C0998h.W1(c0996g6) && this.b.f6950a == F3.f.T().F() && !com.android.camera.data.data.o.N() && (1 == (i11 = this.f7503J) || C3232c.b(i11) || 20 == this.f7503J || this.f7502I)) {
                        this.f7485A = o(61190, size, i20, i10);
                    } else {
                        this.f7485A = q(size, i20, i10);
                    }
                }
                z7 = true;
            } else {
                Log.d(this.f7441a, "algoType = " + this.f7503J, new Object[0]);
                for (Surface surface : Y5.d.c(this.b.f6868D.m())) {
                    int i24 = this.f7503J;
                    if (12 != i24) {
                        if (15 == i24 || 20 == i24 || C3232c.b(i24) || 23 == (i13 = this.f7503J)) {
                            break;
                        }
                        if (10 == i13 && 16 == this.f7518Z) {
                            if (surface == this.b.f6868D.n(15)) {
                                Log.d(this.f7441a, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, Xb.E.b(surface) + "-" + Xb.E.d(surface)), new Object[0]);
                                builderA.addTarget(surface);
                                i18 = 17;
                            }
                        } else if (27 == i13 && 64 == this.f7518Z) {
                            if (surface == this.b.f6868D.n(15)) {
                                Log.d(this.f7441a, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, Xb.E.b(surface) + "-" + Xb.E.d(surface)), new Object[0]);
                                builderA.addTarget(surface);
                                i18 = 17;
                            }
                        } else if (i18 == i13 && 16 == this.f7518Z) {
                            if (surface == this.b.f6868D.n(15)) {
                                Log.d(this.f7441a, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, Xb.E.b(surface) + "-" + Xb.E.d(surface)), new Object[0]);
                                builderA.addTarget(surface);
                                i18 = 17;
                            }
                        } else if (this.b.f6868D.n(15) != surface && this.b.f6868D.n(16) != surface && this.b.f6868D.n(i18) != surface && this.b.f6868D.n(34) != surface && ((1 != (i14 = this.f7503J) && !C3232c.b(i14) && 20 != this.f7503J) || !this.f7501H || (surface != this.b.f6868D.n(32) && surface != this.b.f6868D.n(33)))) {
                            Log.d(this.f7441a, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, Xb.E.b(surface) + "-" + Xb.E.d(surface)), new Object[0]);
                            builderA.addTarget(surface);
                            i18 = 17;
                        }
                    } else if (surface == this.b.f6868D.n(15) || surface == this.b.f6868D.n(16)) {
                        Log.d(this.f7441a, String.format(Locale.ENGLISH, "add surface %s to capture request, size is: %s", surface, Xb.E.b(surface) + "-" + Xb.E.d(surface)), new Object[0]);
                        builderA.addTarget(surface);
                        i18 = 17;
                    }
                }
                this.f7486u = this.b.f6871F.f6521a.f6688i;
                z7 = false;
            }
            if (!C3594c.f29863i && (i12 = this.d) != 36865 && i12 != 36867) {
                Surface surface2 = this.b.f6868D.f6535n;
                Log.d(this.f7441a, String.format(Locale.ENGLISH, "add preview surface %s to capture request, size is: %s", surface2, Xb.E.d(surface2)), new Object[0]);
                this.f7523e0 = true;
                builderA.addTarget(surface2);
            }
        }
        if (this.b.f6871F.f6521a.f6666c3) {
            MiCameraCompat.instance().applyHighQualityQuickShot(builderA, (byte) 1);
            if (this.b.f6871F.f6521a.f6624S0) {
                MiCameraCompat.instance().applyLimitMfnrNumFrames(builderA, (byte) 1);
            } else {
                MiCameraCompat.instance().applyLimitMfnrNumFrames(builderA, (byte) 0);
            }
        }
        boolean z17 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.B1()) {
            int i25 = this.f7503J;
            if (15 == i25 && !z7) {
                Z z18 = this.b;
                Surface surfaceN3 = z18.f6871F.f6521a.f6682g3 ? z18.f6868D.n(34) : z18.f6868D.n(15);
                if (surfaceN3 == null) {
                    Log.e(this.f7441a, "could not find raw surface for supernight se", new Object[0]);
                }
                Size sizeD4 = Xb.E.d(surfaceN3);
                int iA = C3231b.a(this.b.f6950a);
                if (iA == 0) {
                    iA = 1;
                }
                this.f7485A = o(CameraOperationMode.SESSION_OPERATION_MODE_RAW_SUPER_NIGHT_SE, sizeD4, 32, iA);
                this.f7486u = this.b.f6871F.f6521a.f6688i;
                builderA.addTarget(surfaceN3);
                Log.i(this.f7441a, C0644w3.j("add raw surface for supernight se, size is ", sizeD4), new Object[0]);
            } else if (23 == i25 && !z7) {
                Surface surfaceN4 = this.b.f6868D.n(1);
                if (surfaceN4 == null) {
                    Log.e(this.f7441a, "could not find yuv surface for supernight se", new Object[0]);
                }
                Size sizeD5 = Xb.E.d(surfaceN4);
                int iA2 = C3231b.a(this.b.f6950a);
                if (iA2 == 0) {
                    iA2 = 1;
                }
                this.f7485A = o(CameraOperationMode.SESSION_OPERATION_MODE_SUPER_NIGHT, sizeD5, 35, iA2);
                this.f7486u = this.b.f6871F.f6521a.f6688i;
                builderA.addTarget(surfaceN4);
                Log.i(this.f7441a, C0644w3.j("add yuv surface for supernight se, size is ", sizeD5), new Object[0]);
            } else if (20 == i25 && !z7) {
                Surface surfaceN5 = this.b.f6868D.n(15);
                if (surfaceN5 == null) {
                    Log.e(this.f7441a, "could not find raw surface for hdr reprocess", new Object[0]);
                }
                Z z19 = this.b;
                this.f7486u = z19.f6871F.f6521a.f6688i;
                this.f7485A = o(Z.a.f().K() ? 32773 : 32769, this.f7486u, 35, C3231b.a(z19.f6950a));
                builderA.addTarget(surfaceN5);
                Log.i(this.f7441a, "add raw surface for hdr reprocess, size is " + this.f7486u, new Object[0]);
            } else if (C3232c.b(i25) && !z7) {
                Surface surfaceN6 = this.b.f6868D.n(15);
                if (surfaceN6 == null) {
                    Log.e(this.f7441a, "could not find raw surface for hdr reprocess", new Object[0]);
                }
                this.f7485A = o(CameraOperationMode.SESSION_OPERATION_MODE_RAW_SUPER_NIGHT_SE, Xb.E.d(surfaceN6), 32, C3231b.a(this.b.f6950a));
                this.f7486u = this.b.f6871F.f6521a.f6688i;
                builderA.addTarget(surfaceN6);
                Log.i(this.f7441a, "add raw surface for hdr/mfnr reprocess, size is " + this.f7486u, new Object[0]);
            } else if (!z7 && c3593b.L() && com.android.camera.module.L.c()) {
                this.f7485A = p(this.f7486u);
            } else if (!z7 && c3593b.M() && com.android.camera.module.L.c()) {
                this.f7485A = p(this.f7486u);
            } else if (this.f7521c0 && (this.f7518Z & 40) == 0 && (c0996g5 = this.b.f6870E) != null && c0996g5.B0(d6.I.f20769Y0.b()) && this.b.f6871F.f6521a.f6734r1 && com.android.camera.module.L.n() && Z.a.f().Q()) {
                this.f7485A = p(this.f7486u);
            }
            int i26 = this.f7503J;
            Surface surfaceN7 = (15 == i26 || 20 == i26 || C3232c.b(i26)) ? this.b.f6868D.n(16) : this.b.f6868D.n(17);
            if (surfaceN7 != null) {
                Log.d(this.f7441a, "add tuning surface to capture request, size is: %s", Xb.E.d(surfaceN7));
                builderA.addTarget(surfaceN7);
            }
        }
        if (c3593b.U()) {
            Log.d(this.f7441a, "mAlgoType:" + this.f7503J, new Object[0]);
            if (27 == this.f7503J) {
                Surface surfaceN8 = this.b.f6868D.n(15);
                if (surfaceN8 == null) {
                    Log.e(this.f7441a, "could not find raw surface for qcom supernight reprocess", new Object[0]);
                }
                this.f7485A = o(CameraOperationMode.SESSION_OPERATION_MODE_RAW_SUPER_NIGHT_SE, Xb.E.d(surfaceN8), 32, C3231b.a(this.b.f6950a));
                this.f7486u = this.b.f6871F.f6521a.f6688i;
                builderA.addTarget(surfaceN8);
                Log.d(this.f7441a, String.format(Locale.ENGLISH, "add surface %s to capture request for qcom night/se, size is: %s", surfaceN8, Xb.E.b(surfaceN8) + "-" + Xb.E.d(surfaceN8)), new Object[0]);
            } else {
                this.f7485A = o(Z.a.f().K() ? 32773 : 32769, this.f7486u, 35, C3231b.a(this.b.f6950a));
            }
        }
        boolean z20 = this.f7450m;
        Z z21 = this.b;
        if (!z20 || (c0996g2 = z21.f6870E) == null || !c0996g2.B0(C2215h.f21072m3.b()) ? !(!this.f7450m || ((this.f7503J != 3 || C0998h.d1(z21.f6870E)) && ((!C3594c.f29863i || ((i16 = this.f7503J) != 1 && 20 != i16 && !C3232c.b(i16))) && (i15 = this.f7503J) != 17 && i15 != 18))) : !((((i17 = this.f7503J) != 1 && 20 != i17 && !C3232c.b(i17)) || (c0996g3 = z21.f6870E) == null || (c0996g3.W() & 1) == 0) && (this.f7503J != 3 || (c0996g4 = z21.f6870E) == null || (c0996g4.W() & 2) == 0))) {
            ImageReader imageReader = this.b.f6868D.f6527f;
            Log.d(this.f7441a, "add preview callback " + this.b.f6873H, new Object[0]);
            if ((this.b.f6873H & 16) != 0 && imageReader != null) {
                Log.d(this.f7441a, "add preview target", new Object[0]);
                builderA.addTarget(imageReader.getSurface());
            }
        }
        d6.K.b(builderA, CaptureRequest.CONTROL_AE_MODE, 1, false);
        Z z22 = this.b;
        if (z22 != null && (builder = z22.f6862A) != null) {
            CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
            d6.K.b(builderA, key, (Integer) builder.get(key), false);
        }
        K.i(builderA, 3, this.b.f6871F.f6521a);
        this.b.D1(builderA, 3);
        int i27 = this.f7503J;
        if (i27 == 1 || i27 == 20 || C3232c.b(i27)) {
            CaptureResult captureResult = this.f7488w;
            List<String> list = M.f6804a;
            if (captureResult == null) {
                Log.w("CaptureResultUtil", "getHdrCapturePreCollectEnable, capture result is null", new Object[0]);
                iArr = new int[0];
            } else {
                iArr = (int[]) d6.K.j(captureResult, d6.I.f20715F1, 47806);
            }
            if (this.f7501H || iArr != null || this.b.f6960n) {
                Log.d(this.f7441a, "enable ZSL for HDR", new Object[0]);
                d6.K.b(builderA, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE, false);
            } else {
                Log.d(this.f7441a, "disable ZSL for HDR", new Object[0]);
                d6.K.b(builderA, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE, false);
            }
        } else if (com.android.camera.module.L.f15593a == 188) {
            boolean z23 = this.f7503J != 3 || c3593b.e.l5();
            Log.d(this.f7441a, (z23 ? "enable" : "disable").concat(" ZSL for SuperMoonMode"), new Object[0]);
            d6.K.b(builderA, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.valueOf(z23), false);
        } else if (!C3594c.f29863i) {
            if (this.f7503J == 7 && c3593b.e.R4()) {
                Log.d(this.f7441a, "enable ZSL for algo " + this.f7503J, new Object[0]);
                d6.K.b(builderA, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE, false);
            } else {
                int i28 = this.f7503J;
                if (18 == i28) {
                    Log.d(this.f7441a, "enable ZSL for pureview algo ", new Object[0]);
                    d6.K.b(builderA, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE, false);
                } else if (i28 != 3 || this.f7513U || this.f7510R || this.f7502I || this.b.f6871F.f6521a.f6689i0 || com.android.camera.module.L.k() || !c3593b.e.l5()) {
                    Log.d(this.f7441a, "disable ZSL for algo " + this.f7503J, new Object[0]);
                    d6.K.b(builderA, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.FALSE, false);
                } else {
                    Log.d(this.f7441a, "enable ZSL for algo " + this.f7503J, new Object[0]);
                    d6.K.b(builderA, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE, false);
                }
            }
        }
        this.f7449l = this.b.f6871F.f6521a.a();
        if (C0998h.t2(this.b.f6870E) && (strB = b()) != null) {
            K.m0(builderA, this.b.f6870E, strB);
        }
        Z z24 = this.b;
        if (z24 != null && z24.f6871F.f6521a.f6697j3) {
            MiCameraCompat.instance().applyNotificationTrigger(builderA, true);
        }
        return builderA;
    }
}
