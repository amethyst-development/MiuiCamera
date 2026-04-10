package P5;

import A.C0548d1;
import A.C0594m2;
import A.C0644w3;
import A.N2;
import A3.C0697j0;
import A3.T1;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class G {
    public Z0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<AbstractC0984a> f6522c = new WeakReference<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public H f6521a = new H();

    public class a implements Consumer<AbstractC0984a> {
        public a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.util.function.Consumer
        @JacocoIgnore(ignore = false, key = "isSupportDeviceOrientation", type = 2)
        public final void accept(AbstractC0984a abstractC0984a) {
            AbstractC0984a abstractC0984a2 = abstractC0984a;
            K.O(abstractC0984a2.p(), G.this.f6521a, abstractC0984a2.B());
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportPresentationDisplay", type = 0)
    public final void A(boolean z4) {
        Log.d("CameraConfigManager", A.O.b("setESPDislayEnable ", z4), new Object[0]);
        H h10 = this.f6521a;
        if (h10.f6584H2 != z4) {
            h10.f6584H2 = z4;
            c().ifPresent(new C1029x(this, 0));
        }
    }

    public final void B(boolean z4) {
        Log.v("CameraConfigManager", "setEnableEIS: " + z4);
        H h10 = this.f6521a;
        if (h10.f6589J0 != z4) {
            h10.f6589J0 = z4;
            c().ifPresent(new C1023u(this, 1));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportOIS", type = 2)
    public final void C(boolean z4) {
        c().ifPresent(new T1(this, z4, 1));
    }

    public final void D(boolean z4) {
        Log.v("CameraConfigManager", "setEnableZsl " + z4);
        this.f6521a.f6649Z = z4;
        c().ifPresent(new C1002j(this, 4));
    }

    public final void E(int i10) {
        C0594m2.k(i10, "setExposureCompensation: ", "CameraConfigManager");
        H h10 = this.f6521a;
        if (h10.f6680g0 != i10) {
            h10.f6680g0 = i10;
            c().ifPresent(new C1010n(this, 2));
        }
    }

    @JacocoIgnore(ignore = false, key = "isFakeSatV2Supported", type = 2)
    public final void F(Size size) {
        if (Objects.equals(this.f6521a.f6567E, size)) {
            return;
        }
        H h10 = this.f6521a;
        if (Objects.equals(h10.f6567E, size)) {
            return;
        }
        h10.f6567E = size;
    }

    @JacocoIgnore(ignore = false, key = "isFakeSatV2Supported", type = 2)
    public final void G(Size size) {
        if (Objects.equals(this.f6521a.f6562D, size)) {
            return;
        }
        H h10 = this.f6521a;
        if (Objects.equals(h10.f6562D, size)) {
            return;
        }
        h10.f6562D = size;
    }

    public final void H(float f10) {
        Log.v("CameraConfigManager", "setFocusDistance: " + f10);
        H h10 = this.f6521a;
        if (h10.f6699k0 != f10) {
            h10.f6699k0 = f10;
            c().ifPresent(new C1027w(this, 5));
        }
    }

    public final void I(int i10) {
        C0594m2.k(i10, "setFocusMode: ", "CameraConfigManager");
        H h10 = this.f6521a;
        if (h10.f6694j0 != i10) {
            h10.f6694j0 = i10;
            c().ifPresent(new C1014p(this, 3));
        }
    }

    public final void J(Range<Integer> range) {
        Log.v("CameraConfigManager", "setFpsRange: " + range);
        H h10 = this.f6521a;
        if (!Objects.equals(h10.f6674f, range)) {
            h10.f6674f = range;
        }
        c().ifPresent(new C1016q(this, 4));
    }

    public final void K(@NonNull R5.a aVar) {
        StringBuilder sb2 = new StringBuilder("setHDR ");
        sb2.append(aVar);
        sb2.append(", caller: ");
        Log.d("CameraConfigManager", A.S.g(7, sb2), new Object[0]);
        H h10 = this.f6521a;
        if (h10.f6593K0 != aVar) {
            h10.f6593K0 = aVar;
            c().ifPresent(new C1000i(this, 3));
        }
    }

    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    public final void L(boolean z4) {
        Log.d("CameraConfigManager", A.O.b("setInTimerBurstShotting: =", z4), new Object[0]);
        H h10 = this.f6521a;
        if (h10.f6549A1 != z4) {
            h10.f6549A1 = z4;
        }
    }

    public final void M(int i10) {
        H h10 = this.f6521a;
        h10.getClass();
        if (i10 < 1 || i10 > 100) {
            Log.w("CameraConfigs", C0644w3.i("setJpegQuality: invalid jpeg quality ", i10), new Object[0]);
        } else if (h10.f6619R != i10) {
            h10.f6619R = i10;
        }
    }

    @JacocoIgnore(ignore = false, key = "isForceDisableLLS", type = 2)
    public final void N(boolean z4) {
        Log.d("CameraConfigManager", A.O.b("setLLSForceDisabled: ", z4), new Object[0]);
        H h10 = this.f6521a;
        if (h10.f6600M0 != z4) {
            h10.f6600M0 = z4;
        }
        c().ifPresent(new C1010n(this, 4));
    }

    @JacocoIgnore(ignore = false, key = "isMFNRBokehSupported", type = 2)
    public final void O(int i10, boolean z4) {
        H h10 = this.f6521a;
        if (h10.f6659b1 != i10) {
            h10.f6659b1 = i10;
        }
        if (h10.f6655a1 != z4) {
            h10.f6655a1 = z4;
            c().ifPresent(new C1029x(this, 3));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiviSuperNightMode", type = 2)
    public final void P(int i10) {
        Log.d("CameraConfigManager", C0644w3.i("setMiviSuperNightMode: ", i10), new Object[0]);
        this.f6521a.U2 = i10;
        c().ifPresent(new A(this, 2));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionDetectionEnable", type = 2)
    public final void Q(boolean z4) {
        boolean z7;
        H h10 = this.f6521a;
        if (h10.f6652Z2 != z4) {
            h10.f6652Z2 = z4;
            z7 = true;
        } else {
            z7 = false;
        }
        Log.d("CameraConfigManager", A.O.b("isMotionDetectionEnable: ", z7), new Object[0]);
        if (z7) {
            c().ifPresent(new C1006l(this, 1));
        }
    }

    public final void R(Size size) {
        if (Objects.equals(this.f6521a.f6679g, size)) {
            return;
        }
        H h10 = this.f6521a;
        if (Objects.equals(h10.f6679g, size)) {
            return;
        }
        h10.f6679g = size;
    }

    public final void S(boolean z4) {
        Log.v("CameraConfigManager", "setSaliencyAFDetected " + z4);
        H h10 = this.f6521a;
        if (h10.e != z4) {
            h10.e = z4;
            c().ifPresent(new C1002j(this, 0));
        }
    }

    public final void T(int i10) {
        C0594m2.k(i10, "setSaturation: ", "CameraConfigManager");
        H h10 = this.f6521a;
        if (h10.f6770z0 != i10) {
            h10.f6770z0 = i10;
            c().ifPresent(new C1000i(this, 1));
        }
    }

    public final void U(int i10) {
        C0594m2.k(i10, "setSharpness: ", "CameraConfigManager");
        H h10 = this.f6521a;
        if (h10.f6548A0 != i10) {
            h10.f6548A0 = i10;
            c().ifPresent(new C1027w(this, 2));
        }
    }

    public final void V(String str, boolean z4, boolean z7, boolean z10) {
        Log.d("CameraConfigManager", "setShotSavePath: " + str + ", isParallel:" + z4 + ", isSaveToHiddenFolder=" + z10, new Object[0]);
        H h10 = this.f6521a;
        h10.getClass();
        StringBuilder sb2 = new StringBuilder("setShotPath: ");
        sb2.append(str);
        Log.d("CameraConfigs", sb2.toString(), new Object[0]);
        if (!z4 && h10.f6635V0 != 8 && !z10) {
            Log.d("CameraConfigs", "setShotPath: skip. shotType=" + h10.f6635V0, new Object[0]);
            return;
        }
        if (h10.f6639W0 == null) {
            h10.f6639W0 = new ArrayDeque<>(5);
        }
        Log.d("CameraConfigs", N2.g("offer ShotPath: ", str), new Object[0]);
        h10.f6639W0.offer(str);
        if (!z4) {
            Log.d("CameraConfigs", "setShotPath: skip. not parallel", new Object[0]);
            return;
        }
        if (h10.f6643X0 == null) {
            h10.f6643X0 = new ArrayDeque<>(5);
        }
        if (z7) {
            Log.d("CameraConfigs", "offer ShotPathThumbnail: skip. isRefuseOffer", new Object[0]);
        } else {
            Log.d("CameraConfigs", N2.g("offer ShotPathThumbnail: ", str), new Object[0]);
            h10.f6643X0.offer(str);
        }
    }

    public final void W(int i10) {
        boolean z4;
        H h10 = this.f6521a;
        if (h10.f6635V0 != i10) {
            h10.f6635V0 = i10;
            z4 = true;
        } else {
            z4 = false;
        }
        Log.d("CameraConfigManager", "setShotType: type=" + i10 + ",success =" + z4, new Object[0]);
    }

    @JacocoIgnore(ignore = false, key = "isSupportQvgaLux", type = 2)
    public final void X(boolean z4) {
        H h10 = this.f6521a;
        if (h10.f6668d1 != z4) {
            h10.f6668d1 = z4;
            c().ifPresent(new C1002j(this, 2));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperResolution", type = 0)
    public final void Y(boolean z4) {
        H h10 = this.f6521a;
        if (h10.f6616Q0 != z4) {
            h10.f6616Q0 = z4;
            Log.d("CameraConfigs", A.O.b("setSuperResolutionEnabled: ", z4), new Object[0]);
            c().ifPresent(new C1006l(this, 4));
        }
    }

    public final void Z(float f10) {
        Log.v("CameraConfigManager", "setTrackFocusZoomRatio(): " + f10);
        c().ifPresent(new E(this, f10, 0));
    }

    @JacocoForceIgnore
    public final void a(Byte b) {
        H h10 = this.f6521a;
        if (h10 == null) {
            Log.e("CameraConfigManager", "applyLongExposureMode mConfigs is null", new Object[0]);
        } else {
            h10.f6750u3 = b.byteValue();
            c().ifPresent(new C1016q(this, 2));
        }
    }

    public final void a0(float f10) {
        H h10 = this.f6521a;
        if (f10 != h10.f6555B2) {
            Log.d("CameraConfigs", A.S.e(f10, "setUserZoom: "), new Object[0]);
            h10.f6555B2 = f10;
            c().ifPresent(new C1033z(this, 3));
        }
    }

    @JacocoForceIgnore
    public final void b(Byte b) {
        H h10 = this.f6521a;
        h10.getClass();
        h10.f6745t3 = b.byteValue();
        c().ifPresent(new C1016q(this, 3));
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehLevelBack", type = 2)
    public final void b0(int i10) {
        this.f6521a.f6605N1 = i10;
        c().ifPresent(new D(this, 0));
    }

    public final Optional<AbstractC0984a> c() {
        WeakReference<AbstractC0984a> weakReference = this.f6522c;
        return weakReference != null ? Optional.ofNullable(weakReference.get()) : Optional.empty();
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehLevelFront", type = 2)
    public final void c0(float f10) {
        this.f6521a.f6609O1 = f10;
        c().ifPresent(new C1000i(this, 2));
    }

    public final void d(boolean z4) {
        Log.v("CameraConfigManager", "setAELock: " + z4);
        H h10 = this.f6521a;
        if (h10.f6578G0 != z4) {
            h10.f6578G0 = z4;
            c().ifPresent(new C0548d1(z4, 3));
        }
    }

    public final void d0(Range<Integer> range) {
        LogK.i("CameraConfigManager", "setVideoFpsRange: " + range);
        H h10 = this.f6521a;
        if (Objects.equals(h10.f6574F1, range)) {
            return;
        }
        h10.f6574F1 = range;
        c().ifPresent(new C1029x(this, 5));
    }

    public final void e(MeteringRectangle[] meteringRectangleArr) {
        Log.v("CameraConfigManager", "setAERegions");
        H h10 = this.f6521a;
        if (Arrays.equals(h10.b, meteringRectangleArr)) {
            return;
        }
        h10.b = meteringRectangleArr;
        c().ifPresent(new C1019s(this, 4));
    }

    public final void e0(float f10) {
        Log.v("CameraConfigManager", "setZoomRatio(): " + f10);
        if (this.f6521a.f(f10)) {
            c().ifPresent(new C1025v(this, 4));
        }
    }

    public final void f(MeteringRectangle[] meteringRectangleArr) {
        Log.v("CameraConfigManager", "setAFRegions");
        H h10 = this.f6521a;
        if (Arrays.equals(h10.f6662c, meteringRectangleArr)) {
            return;
        }
        h10.f6662c = meteringRectangleArr;
        c().ifPresent(new C1012o(this, 4));
    }

    public final void f0() {
        Log.v("CameraConfigManager", "startFaceDetection");
        H h10 = this.f6521a;
        if (!h10.f6586I0) {
            h10.f6586I0 = true;
        }
        c().ifPresent(new C1014p(this, 0));
    }

    @JacocoIgnore(ignore = false, key = "isSupportAIIE", type = 2)
    public final void g(boolean z4) {
        H h10 = this.f6521a;
        if (h10.l1 != z4) {
            h10.l1 = z4;
            c().ifPresent(new B(this, 1));
        }
    }

    @JacocoIgnore(ignore = false, key = "isASDSceneSupported", type = 2)
    public final void h(int i10) {
        H h10 = this.f6521a;
        if (h10.f6640W1 != i10) {
            h10.f6640W1 = i10;
            c().ifPresent(new C1021t(this, 2));
        }
    }

    public final void i(boolean z4) {
        Log.v("CameraConfigManager", "setAWBLock: " + z4);
        H h10 = this.f6521a;
        if (h10.f6582H0 != z4) {
            h10.f6582H0 = z4;
            c().ifPresent(new C0697j0(z4, 2));
        }
    }

    public final void j(int i10) {
        C0594m2.k(i10, "setAWBMode: ", "CameraConfigManager");
        H h10 = this.f6521a;
        if (h10.f6708m0 != i10) {
            h10.f6708m0 = i10;
            c().ifPresent(new r(this, 1));
        }
    }

    public final void k(boolean z4) {
        H h10 = this.f6521a;
        if (h10.f6681g1 != z4) {
            h10.f6681g1 = z4;
            c().ifPresent(new C1016q(this, 0));
        }
    }

    @JacocoIgnore(ignore = false, key = "supportXiaomiAmbilight", type = 0)
    public final void l(int i10) {
        Log.d("CameraConfigManager", C0644w3.i("setAmbilightAeMode: ", i10), new Object[0]);
        this.f6521a.f6559C1 = i10;
        c().ifPresent(new D(this, 3));
    }

    @JacocoIgnore(ignore = false, key = "isSupportAmbilightAeTarget", type = 2)
    public final void m(int i10) {
        Log.d("CameraConfigManager", C0644w3.i("setAmbilightAeTarget: ", i10), new Object[0]);
        this.f6521a.f6564D1 = i10;
        c().ifPresent(new C1000i(this, 4));
    }

    public final void n(int i10) {
        C0594m2.k(i10, "setAntiBanding: ", "CameraConfigManager");
        H h10 = this.f6521a;
        if (h10.f6718o0 != i10) {
            h10.f6718o0 = i10;
            c().ifPresent(new C1033z(this, 1));
        }
    }

    @JacocoIgnore(ignore = false, key = "isAsdAlgorithmEnable", type = 2)
    public final void o(int i10) {
        Log.d("CameraConfigManager", V1.A.b(i10, new StringBuilder("setAsdAlgorithmDisable: ")), new Object[0]);
        H h10 = this.f6521a;
        h10.f6661b3 = i10 & h10.f6661b3;
        c().ifPresent(new C1031y(this, 4));
    }

    @JacocoIgnore(ignore = false, key = "isAsdAlgorithmEnable", type = 2)
    public final void p(int i10) {
        Log.d("CameraConfigManager", V1.A.b(i10, new StringBuilder("setAsdAlgorithmEnable: ")), new Object[0]);
        H h10 = this.f6521a;
        h10.f6661b3 = i10 | h10.f6661b3;
        c().ifPresent(new C1025v(this, 1));
    }

    public final void q(C1497p c1497p) {
        this.f6521a.f6579G1 = c1497p;
        c().ifPresent(new C1019s(this, 2));
    }

    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public final void r(boolean z4) {
        Log.d("CameraConfigManager", A.O.b("setCloseFocusEnable ", z4), new Object[0]);
        H h10 = this.f6521a;
        if (h10.f6606N2 != z4) {
            h10.f6606N2 = z4;
            c().ifPresent(new C1033z(this, 5));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportedColorEnhance", type = 2)
    public final void s(boolean z4) {
        H h10 = this.f6521a;
        if (h10.f6749u2 != z4) {
            h10.f6749u2 = z4;
            c().ifPresent(new r(this, 4));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportContrast", type = 2)
    public final void t(int i10) {
        C0594m2.k(i10, "setContrast: ", "CameraConfigManager");
        H h10 = this.f6521a;
        if (h10.f6765y0 != i10) {
            h10.f6765y0 = i10;
            c().ifPresent(new C1025v(this, 2));
        }
    }

    public final void u() {
        Log.v("CameraConfigManager", "setCustomQualityEnabled: true");
        H h10 = this.f6521a;
        if (!h10.f6743t0) {
            h10.f6743t0 = true;
            c().ifPresent(new A(this, 1));
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportCustomTone", type = 2)
    public final void v(int i10) {
        C0594m2.k(i10, "setCustomShadowLevel: ", "CameraConfigManager");
        H h10 = this.f6521a;
        if (h10.f6756w0 != i10) {
            h10.f6756w0 = i10;
            c().ifPresent(new r(this, 0));
        }
    }

    public final void w(int i10) {
        C0594m2.k(i10, "setCustomTemperatureLevel: ", "CameraConfigManager");
        H h10 = this.f6521a;
        if (h10.f6752v0 != i10) {
            h10.f6752v0 = i10;
            c().ifPresent(new C1008m(this, 5));
        }
    }

    public final void x(int i10) {
        C0594m2.k(i10, "setCustomTextureLevel: ", "CameraConfigManager");
        H h10 = this.f6521a;
        if (h10.f6761x0 != i10) {
            h10.f6761x0 = i10;
            c().ifPresent(new C1012o(this, 0));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportDeviceOrientation", type = 2)
    public final void y(int i10) {
        C0594m2.k(i10, "setDeviceOrientation: ", "CameraConfigManager");
        H h10 = this.f6521a;
        if (h10.f6627T != i10) {
            h10.f6627T = i10;
            c().ifPresent(new a());
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualBokeh", type = 2)
    public final void z(boolean z4) {
        H h10 = this.f6521a;
        if (h10.f6672e1 != z4) {
            h10.f6672e1 = z4;
            c().ifPresent(new C1025v(this, 3));
        }
    }
}
