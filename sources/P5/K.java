package P5;

import A.B2;
import A.C0644w3;
import A.N2;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.text.TextUtils;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.log.LogK;
import com.android.camera.log.LogUtil;
import com.android.camera2.compat.MiCameraCompat;
import d5.C2199c;
import d6.C2215h;
import j6.C2797b;
import java.util.Arrays;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MeteringRectangle[] f6799a = {new MeteringRectangle(0, 0, 0, 0, 0)};

    @JacocoForceIgnore
    public K() {
    }

    @JacocoIgnore(ignore = false, key = "isCinematicPhotoSupported", type = 2)
    public static void A(C0996g c0996g, CaptureRequest.Builder builder, boolean z4) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21318Y0.b())) {
            return;
        }
        Log.d("CaptureRequestBuilder", A.O.b("applyCinematicPhoto: ", z4), new Object[0]);
        MiCameraCompat.instance().applyCinematicPhoto(builder, z4 ? (byte) 1 : (byte) 0);
    }

    @JacocoIgnore(ignore = false, key = "isSupportApertureAdjust", type = 2)
    public static void A0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && C0998h.u1(c0996g)) {
            float f10 = h10.f6663c0;
            Log.v("CaptureRequestBuilder", "applyTargetAperture(): " + f10);
            MiCameraCompat.instance().applyTargetApertureMode(builder, h10.f6667d0);
            if (f10 == -1.0f) {
                MiCameraCompat.instance().applyTargetApertureLock(builder, (byte) 0);
            } else {
                MiCameraCompat.instance().applyTargetAperture(builder, f10);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isCloseFocusSupport", type = 2)
    public static void B(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(C2215h.f21003Z3.b())) {
            return;
        }
        boolean z4 = h10.f6606N2;
        Log.d("CaptureRequestBuilder", A.O.b("applyCloseFocus: ", z4), new Object[0]);
        MiCameraCompat.instance().applyCloseFocusEnable(builder, z4);
    }

    public static void B0(CaptureRequest.Builder builder, H h10) {
        int i10;
        if (builder != null && (i10 = h10.f6628T0) > 0) {
            MiCameraCompat.instance().applyTimeLapseValue(builder, i10);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportedColorEnhance", type = 2)
    public static void C(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21204A2.b())) {
            return;
        }
        MiCameraCompat.instance().applyColorEnhanceEnable(builder, h10.f6749u2);
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackEye", type = 2)
    public static void C0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && C0998h.T2(c0996g)) {
            boolean z4 = h10.f6614P2;
            Log.d("CaptureRequestBuilder", A.O.b("applyTrackEyeEnable: ", z4), new Object[0]);
            Log.d("RequestVendorTag", "applyTrackEyeEnable: value = " + z4, new Object[0]);
            d6.K.d(builder, d6.s.f21331a4, Boolean.valueOf(z4));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportColorRetentionBackRequestTag", type = 2)
    public static void D(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g.w() == 0 || !c0996g.B0(d6.s.f21278Q.b())) {
            return;
        }
        MiCameraCompat.instance().applyVideoFilterColorRetentionBack(builder, h10.f6636V1);
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public static void D0(CaptureRequest.Builder builder, C0996g c0996g, Rect rect) {
        if (builder != null && C0998h.V2(c0996g)) {
            Log.d("CaptureRequestBuilder", B2.f(rect, "applyTrackFocusArea: "), new Object[0]);
            Log.d("RequestVendorTag", "applyTrackFocusArea: rect = " + rect, new Object[0]);
            d6.K.d(builder, d6.s.b4, rect);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportColorRetentionFrontRequestTag", type = 2)
    public static void E(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && c0996g.w() == 0 && c0996g.B0(d6.s.f21283R.b())) {
            MiCameraCompat.instance().applyVideoFilterColorRetentionFront(builder, h10.f6633U1);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public static void E0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && C0998h.V2(c0996g)) {
            boolean z4 = h10.f6598L2;
            Log.d("CaptureRequestBuilder", A.O.b("applyTrackFocus: ", z4), new Object[0]);
            C2199c.c(builder, z4);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportContrast", type = 2)
    public static void F(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        int i10;
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21255L1.b()) || (i10 = h10.f6765y0) == -1) {
            return;
        }
        MiCameraCompat.instance().applyContrast(builder, i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiTuningMode", type = 2)
    public static void F0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.Y2.b())) {
            return;
        }
        byte b = h10.f6630T2;
        Log.d("CaptureRequestBuilder", C0644w3.i("applyTuningMode: ", b), new Object[0]);
        MiCameraCompat.instance().applyTuningMode(builder, b);
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperViewfinderForStreet", type = 2)
    public static void G(CaptureRequest.Builder builder, H h10) {
        if (builder == null || h10 == null) {
            return;
        }
        Log.d("CaptureRequestBuilder", "applyCropRatio: " + h10.f6651Z1, new Object[0]);
        MiCameraCompat.instance().applyCropRatio(builder, h10.f6651Z1);
    }

    @JacocoIgnore(ignore = false, key = "isSupportUltraWideLDC", type = 2)
    public static void G0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21363h1.b())) {
            return;
        }
        MiCameraCompat.instance().applyUltraWideLDC(builder, h10.f6553B0);
    }

    public static void H(CaptureRequest.Builder builder, int i10, C0996g c0996g) {
        Log.d("CaptureRequestBuilder", C0644w3.i("applyCustomAWB: ", i10), new Object[0]);
        MiCameraCompat.instance().applyCustomAWB(builder, i10, c0996g);
    }

    @JacocoIgnore(ignore = false, key = "isSupportUserZoom", type = 2)
    public static void H0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21219D2.b())) {
            return;
        }
        float f10 = h10.f6555B2;
        Log.v("CaptureRequestBuilder", "applyUserZoomRatio(): " + f10);
        MiCameraCompat.instance().applyUserZoom(builder, f10);
    }

    public static void I(CaptureRequest.Builder builder, H h10) {
        if (builder == null || !h10.f6743t0) {
            return;
        }
        MiCameraCompat.instance().applyCustomShadowLevel(builder, h10.f6756w0);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehLevelBack", type = 2)
    public static void I0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g.w() == 0 || !c0996g.B0(d6.s.L.b())) {
            return;
        }
        MiCameraCompat.instance().applyVideoBokehBackLevel(builder, h10.f6605N1);
    }

    public static void J(CaptureRequest.Builder builder, H h10) {
        if (builder == null || !h10.f6743t0) {
            return;
        }
        MiCameraCompat.instance().applyCustomTemperature(builder, h10.f6752v0);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoBokehLevelFront", type = 2)
    public static void J0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && c0996g.w() == 0 && c0996g.B0(d6.s.f21258M.b())) {
            MiCameraCompat.instance().applyVideoBokehFrontLevel(builder, h10.f6609O1);
        }
    }

    public static void K(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || !h10.f6743t0) {
            return;
        }
        MiCameraCompat.instance().applyCustomTextureLevel(builder, !C0998h.y3(c0996g, d6.s.f21449x1.b()), h10.f6761x0);
    }

    @JacocoIgnore(ignore = false, key = "supportVideoCloudFilter", type = 0)
    public static void K0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && c0996g != null && c0996g.B0(d6.s.f21263N.b()) && h10.f6621R1) {
            MiCameraCompat.instance().applyVideoCloudFilterState(builder, true);
        }
    }

    public static void L(CaptureRequest.Builder builder, H h10) {
        if (builder == null || !h10.f6743t0) {
            return;
        }
        MiCameraCompat.instance().applyCustomTuneLevel(builder, h10.f6747u0);
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoFilterRequestTag", type = 2)
    public static void L0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        int i10;
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21263N.b()) || (i10 = h10.f6613P1) == -1) {
            return;
        }
        MiCameraCompat.instance().applyVideoFilterId(builder, i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static void M(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null) {
            return;
        }
        Log.d("CaptureRequestBuilder", "applyCvLens " + h10.f6601M1, new Object[0]);
        if (c0996g == null || c0996g.s().byteValue() <= 0) {
            return;
        }
        MiCameraCompat.instance().applyCvLens(builder, Byte.valueOf((byte) h10.f6601M1));
    }

    @JacocoIgnore(ignore = false, key = "isSupportVideoFilterIntensity", type = 2)
    public static void M0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        int i10;
        if (builder == null || !C0998h.e3(c0996g) || (i10 = h10.f6617Q1) == -1) {
            return;
        }
        MiCameraCompat.instance().applyVideoFilterIntensity(builder, i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportDepurple", type = 2)
    public static void N(int i10, C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null) {
            return;
        }
        boolean z4 = h10.f6771z1;
        if (i10 == 4 || h10.f6734r1) {
            z4 = false;
        }
        if (c0996g == null || !c0996g.B0(d6.s.f21275P1.b())) {
            return;
        }
        Log.d("CaptureRequestBuilder", A.O.b("applyDepurpleEnable: dodepurpleEnabled = ", z4), new Object[0]);
        MiCameraCompat.instance().applyDepurpleEnable(builder, z4);
    }

    public static void N0(CaptureRequest.Builder builder, H h10) {
        if (builder == null) {
            return;
        }
        Range<Integer> range = h10.f6574F1;
        Log.d("CaptureRequestBuilder", "applyVideoFpsRange: fpsRange = " + range, new Object[0]);
        if (range == null) {
            return;
        }
        d6.K.b(builder, CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportDeviceOrientation", type = 2)
    public static void O(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21342d0.b())) {
            return;
        }
        Log.i("CaptureRequestBuilder", "applyDeviceOrientation: " + h10.f6627T, new Object[0]);
        MiCameraCompat.instance().applyDeviceOrientation(builder, h10.f6627T);
    }

    public static void O0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null) {
            return;
        }
        if (c0996g != null && c0996g.B0(d6.s.f21214C2.b())) {
            MiCameraCompat.instance().applyTargetZoom(builder, h10.f6550A2);
        }
        H0(c0996g, h10, builder);
        float fMax = h10 != null ? h10.f6658b0 : 1.0f;
        if (C0998h.f1(c0996g)) {
            fMax = Math.max(fMax, 1.0f);
        }
        if (h10 != null && h10.f6675f0 != null) {
            d6.K.b(builder, CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(1.0f), false);
            Rect rectD = C0998h.d(c0996g);
            Rect rectG = Ch.j.g(rectD, fMax);
            int iWidth = rectG.width();
            int iHeight = rectG.height();
            int iCenterX = rectG.centerX();
            int iCenterY = rectG.centerY();
            Point point = h10.f6675f0;
            if (point != null) {
                iCenterX = point.x;
                iCenterY = point.y;
            }
            int i10 = iWidth / 2;
            int i11 = iCenterX - i10;
            rectG.left = i11;
            rectG.right = iCenterX + i10;
            int i12 = iHeight / 2;
            int i13 = iCenterY - i12;
            rectG.top = i13;
            rectG.bottom = iCenterY + i12;
            int i14 = rectD.left;
            if (i11 < i14) {
                rectG.left = i14;
                rectG.right = i14 + iWidth;
            }
            int i15 = rectG.right;
            int i16 = rectD.right;
            if (i15 > i16) {
                rectG.right = i16;
                rectG.left = i16 - iWidth;
            }
            int i17 = rectD.top;
            if (i13 < i17) {
                rectG.top = i17;
                rectG.bottom = i17 + iHeight;
            }
            int i18 = rectG.bottom;
            int i19 = rectD.bottom;
            if (i18 > i19) {
                rectG.bottom = i19;
                rectG.top = i19 - iHeight;
            }
            Size size = h10.f6679g;
            int height = (size.getHeight() * rectD.width()) / size.getWidth();
            if (rectG.centerY() > height) {
                Log.w("CropRegionUtil", "centerY exceeds 16:9 range! centerY = " + rectG.centerY() + " maxY = " + height, new Object[0]);
                rectG.top = height - i12;
                rectG.bottom = height + i12;
            }
            h10.f6675f0 = new Point(rectG.centerX(), rectG.centerY());
            d6.K.b(builder, CaptureRequest.SCALER_CROP_REGION, rectG, false);
            C2199c.b(builder, rectG);
            Log.d("CaptureRequestBuilder", "applyZoomRatio(): AnyCrop cameraId = " + C0998h.i(c0996g) + ", zoomRatio = " + fMax + ", zoomRatioCenter = " + h10.f6675f0 + ", activeArraySize = " + rectD + ", fixCropRegion = " + rectG, new Object[0]);
        } else if (C0998h.J3(c0996g)) {
            d6.K.b(builder, CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(fMax), false);
            Rect rectD2 = C0998h.d(c0996g);
            Rect rectG2 = Ch.j.g(rectD2, fMax);
            C2199c.b(builder, rectG2);
            Log.d("CaptureRequestBuilder", "applyZoomRatio-R: cameraId: " + C0998h.i(c0996g) + ", zoomRatio: " + fMax + ", activeArraySize = " + rectD2 + ", cropRegion = " + rectG2, new Object[0]);
        } else {
            Rect rectD3 = C0998h.d(c0996g);
            Rect rectG3 = Ch.j.g(rectD3, fMax);
            d6.K.b(builder, CaptureRequest.SCALER_CROP_REGION, rectG3, false);
            C2199c.b(builder, rectG3);
            Log.v("CaptureRequestBuilder", "applyZoomRatio(): cameraId = " + C0998h.i(c0996g) + ", zoomRatio = " + fMax + ", activeArraySize = " + rectD3 + ", cropRegion = " + rectG3);
        }
        if (c0996g.f7347o0 == null) {
            c0996g.f7347o0 = Boolean.valueOf(c0996g.T().length > 0);
        }
        if (c0996g.f7347o0.booleanValue()) {
            Rect rectD4 = C0998h.d(c0996g);
            Log.v("CaptureRequestBuilder", "applyZoomRatio()-dynamic: activeArraySize = " + rectD4);
            d6.K.b(builder, CaptureRequest.SCALER_CROP_REGION, rectD4, false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportDualBokeh", type = 2)
    public static void P(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21231G.b())) {
            return;
        }
        Log.d("CaptureRequestBuilder", "applyDualBokeh: " + h10.f6672e1, new Object[0]);
        MiCameraCompat.instance().applyDualBokehEnable(builder, h10.f6672e1);
    }

    public static void P0(CaptureRequest.Builder builder, H h10) {
        if (builder == null) {
            return;
        }
        boolean z4 = h10.f6649Z;
        Log.v("CaptureRequestBuilder", "applyZsl(): " + z4);
        MiCameraCompat.instance().applyZsl(builder, z4);
    }

    public static void Q(int i10, C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null) {
            return;
        }
        int iMin = h10.f6680g0;
        if (!h10.f6733r0 && com.android.camera.module.L.j() && i10 == 1 && h10.f6723p0 == 0) {
            if (h10.f6738s0 > 125000000) {
                double dLog = Math.log((float) (r6 / 1.25E8d)) / Math.log(2.0d);
                Log.d("CaptureRequestBuilder", "applyExposureCompensation: EV = " + dLog, new Object[0]);
                Rational rationalU = c0996g.u();
                int denominator = (int) ((dLog * ((double) rationalU.getDenominator())) / ((double) rationalU.getNumerator()));
                if (c0996g.f7409w0 == null) {
                    if (c0996g.f7402v0 == null) {
                        c0996g.f7402v0 = (Range) c0996g.d.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
                    }
                    Range<Integer> range = c0996g.f7402v0;
                    c0996g.f7409w0 = Integer.valueOf(range == null ? 0 : ((Integer) range.getUpper()).intValue());
                }
                iMin = Math.min(denominator, c0996g.f7409w0.intValue());
            }
        }
        if (h10.f6738s0 > 125000000 && h10.f6723p0 == 0 && com.android.camera.module.L.g()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.r0()) {
                iMin = 0;
            }
        }
        Log.d("CaptureRequestBuilder", C0644w3.i("applyExposureCompensation: ", iMin), new Object[0]);
        d6.K.b(builder, CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(iMin), false);
    }

    public static void Q0(CaptureRequest.Builder builder, H h10) {
        if (builder == null) {
            return;
        }
        int i10 = h10.f6766y1;
        Log.d("CaptureRequestBuilder", C0644w3.i("updateLiteGalleryStatus: ", i10), new Object[0]);
        MiCameraCompat.instance().updateLiteGalleryStatus(builder, i10);
    }

    public static void R(CaptureRequest.Builder builder, H h10) {
        int i10;
        if (builder == null || (i10 = h10.f6573F0) == -1) {
            return;
        }
        MiCameraCompat.instance().applyExposureMeteringMode(builder, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void S(int i10, C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null) {
            return;
        }
        long jMin = h10.f6738s0;
        boolean z4 = true;
        if (i10 == 1 && !h10.f6733r0) {
            jMin = Math.min(jMin, 125000000L);
        }
        if (c0996g == null) {
            z4 = false;
        } else {
            if (c0996g.f7291g5 == null) {
                c0996g.f7291g5 = Boolean.valueOf((c0996g.d() & 2) != 0);
            }
            if (!c0996g.f7291g5.booleanValue()) {
            }
        }
        Log.d("CaptureRequestBuilder", V1.A.c(jMin, "applyExposureTime: "), new Object[0]);
        MiCameraCompat.instance().applyExposureTime(builder, jMin, z4);
        MiCameraCompat.instance().applyFrameDurationByVideoFps(builder, h10.f6574F1);
    }

    @JacocoIgnore(ignore = false, key = "isSupportBokehAdjust", type = 0)
    public static void T(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || h10.I1 == null || c0996g == null || !c0996g.B0(d6.s.f21250K.b())) {
            return;
        }
        MiCameraCompat.instance().applyFNumber(builder, h10.I1);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFaceAgeAnalyze", type = 2)
    public static void U(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21327a0.b())) {
            return;
        }
        MiCameraCompat.instance().applyFaceAgeAnalyzeEnable(builder, h10.f6676f1);
    }

    public static void V(CaptureRequest.Builder builder, H h10) {
        if (builder == null) {
            return;
        }
        MiCameraCompat.instance().applyFaceDetection(builder, h10.f6586I0, h10.f6598L2);
    }

    public static void W(CaptureRequest.Builder builder, H h10) {
        if (builder != null) {
            if (h10.f6694j0 == 0 || C3594c.f29866l) {
                float f10 = h10.f6699k0;
                if (f10 > -1.0f) {
                    d6.K.b(builder, CaptureRequest.LENS_FOCUS_DISTANCE, Float.valueOf(f10), false);
                }
            }
        }
    }

    public static void X(CaptureRequest.Builder builder, H h10) {
        if (builder == null) {
            return;
        }
        Range<Integer> range = h10.f6674f;
        Log.d("CaptureRequestBuilder", "applyFpsRange: fpsRange = " + range, new Object[0]);
        if (range == null) {
            return;
        }
        d6.K.b(builder, CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range, false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontMirror", type = 2)
    public static void Y(int i10, C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && i10 == 3 && c0996g != null && c0996g.B0(d6.s.f21207B0.b())) {
            Log.d("CaptureRequestBuilder", "applyFrontMirror: " + h10.f6724p1, new Object[0]);
            MiCameraCompat.instance().applyFrontMirror(builder, h10.f6724p1);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSoftLightAdjust", type = 2)
    public static void Z(CaptureRequest.Builder builder, C0996g c0996g, Integer num, H h10) {
        Integer num2;
        if (builder != null && C0998h.S1(c0996g)) {
            MiCameraCompat.instance().applyFrontSoftLightColorTempParameter(builder, c0996g.f7278f, num);
            if (c0996g.f7390t4 == null) {
                d6.J<CameraCharacteristics.Key<Integer[]>> j10 = C2215h.L;
                if (c0996g.B0(j10.b())) {
                    Integer[] numArr = (Integer[]) d6.K.g(c0996g.d, j10, 47806);
                    if (numArr == null) {
                        numArr = new Integer[0];
                    }
                    c0996g.f7390t4 = numArr;
                } else {
                    c0996g.f7390t4 = new Integer[0];
                }
            }
            Integer[] numArr2 = c0996g.f7390t4;
            if (numArr2 == null || numArr2.length <= 0) {
                return;
            }
            if (num == null || (num2 = numArr2[Math.min(Math.max(num.intValue(), 0), numArr2.length - 1)]) == null || num2.intValue() < 0) {
                g(builder, h10.f6708m0, c0996g);
                H(builder, h10.f6713n0, c0996g);
            } else {
                if (C3594c.f29863i) {
                    g(builder, 10, c0996g);
                } else {
                    g(builder, 0, c0996g);
                }
                H(builder, num2.intValue(), c0996g);
            }
        }
    }

    public static void a(CaptureRequest.Builder builder, boolean z4) {
        if (builder == null) {
            return;
        }
        Log.d("CaptureRequestBuilder", A.O.b("applyAELock: ", z4), new Object[0]);
        d6.K.b(builder, CaptureRequest.CONTROL_AE_LOCK, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "isSupportHdr", type = 2)
    public static void a0(int i10, C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && C0998h.U1(c0996g)) {
            if (i10 != 3) {
                MiCameraCompat.instance().applyHDR(builder, false);
                return;
            }
            LogK.i("CaptureRequestBuilder", "applyHDR:" + h10.f6593K0.a());
            MiCameraCompat.instance().applyHDR(builder, h10.f6593K0.a());
        }
    }

    public static void b(CaptureRequest.Builder builder, H h10) {
        if (builder == null) {
            return;
        }
        MeteringRectangle[] meteringRectangleArr = h10.b;
        if (meteringRectangleArr != null) {
            Log.d("CaptureRequestBuilder", "applyAERegions: " + meteringRectangleArr[0].toString(), new Object[0]);
            d6.K.b(builder, CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr, false);
            d6.K.d(builder, d6.s.e, meteringRectangleArr);
            return;
        }
        Log.d("CaptureRequestBuilder", "applyAERegions: default 0", new Object[0]);
        CaptureRequest.Key key = CaptureRequest.CONTROL_AE_REGIONS;
        MeteringRectangle[] meteringRectangleArr2 = f6799a;
        d6.K.b(builder, key, meteringRectangleArr2, false);
        d6.K.d(builder, d6.s.e, meteringRectangleArr2);
    }

    @JacocoIgnore(ignore = false, key = "isSupportHdr10Video", type = 2)
    public static void b0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21213C1.b())) {
            return;
        }
        MiCameraCompat.instance().applyHDR10Video(builder, h10.v2);
    }

    public static void c(CaptureRequest.Builder builder, H h10) {
        if (builder == null) {
            return;
        }
        MeteringRectangle[] meteringRectangleArr = h10.f6662c;
        if (meteringRectangleArr != null) {
            Log.d("CaptureRequestBuilder", "applyAFRegions: " + meteringRectangleArr[0].toString(), new Object[0]);
            d6.K.b(builder, CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, false);
            d6.K.d(builder, d6.s.f21350f, meteringRectangleArr);
            return;
        }
        Log.d("CaptureRequestBuilder", "applyAFRegions: default 0", new Object[0]);
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_REGIONS;
        MeteringRectangle[] meteringRectangleArr2 = f6799a;
        d6.K.b(builder, key, meteringRectangleArr2, false);
        d6.K.d(builder, d6.s.f21350f, meteringRectangleArr2);
    }

    @JacocoIgnore(ignore = false, key = "isSupportHdrCheckerStatus", type = 2)
    public static void c0(int i10, C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null) {
            return;
        }
        if ((i10 == 1 || (i10 == 3 && C0998h.l2(c0996g))) && c0996g != null && c0996g.B0(d6.s.f21407p.b())) {
            MiCameraCompat.instance().applyHDRCheckerStatus(builder, h10.f6612P0);
        }
    }

    @JacocoIgnore(ignore = false, key = "isAIIEEnableSupported", type = 2)
    public static void d(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21223E1.b())) {
            return;
        }
        boolean z4 = h10.f6690i1;
        Log.d("CaptureRequestBuilder", A.O.b("applyAIIEEnable:", z4), new Object[0]);
        MiCameraCompat.instance().applyAIIEEnable(builder, z4);
    }

    @JacocoIgnore(ignore = false, key = "isSupportHighQualityPreferred", type = 2)
    public static void d0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && C0998h.W1(c0996g)) {
            boolean z4 = h10.f6669d2;
            Log.d("CaptureRequestBuilder", A.O.b("applyHighQualityPreferred: ", z4), new Object[0]);
            MiCameraCompat.instance().applyHighQualityPreferred(builder, z4);
        }
    }

    @JacocoIgnore(ignore = false, key = "isASDSceneSupported", type = 2)
    public static void e(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || h10 == null || c0996g == null || !c0996g.B0(d6.s.f21238H1.b())) {
            return;
        }
        int i10 = h10.f6640W1;
        Log.d("CaptureRequestBuilder", C0644w3.i("applyASDScene: ", i10), new Object[0]);
        MiCameraCompat.instance().applyASDScene(builder, i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedHistogramStats", type = 2)
    public static void e0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21454y2.b())) {
            return;
        }
        boolean z4 = h10.f6762x1;
        Log.d("CaptureRequestBuilder", A.O.b("applyHistogramStats: ", z4), new Object[0]);
        MiCameraCompat.instance().applyHistogramStats(builder, z4 ? (byte) 1 : (byte) 0);
    }

    public static void f(CaptureRequest.Builder builder, boolean z4) {
        if (builder == null) {
            return;
        }
        Log.d("CaptureRequestBuilder", A.O.b("applyAWBLock: ", z4), new Object[0]);
        d6.K.b(builder, CaptureRequest.CONTROL_AWB_LOCK, Boolean.valueOf(z4), false);
    }

    @JacocoIgnore(ignore = false, key = "isMFNRBokehSupported", type = 2)
    public static void f0(int i10, C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        int i11;
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21451y.b())) {
            return;
        }
        if (i10 != 3) {
            MiCameraCompat.instance().applyMfnrEnable(builder, false);
            return;
        }
        boolean z4 = h10.f6655a1;
        MiCameraCompat.instance().applyMfnrEnable(builder, z4);
        if (!z4 || (i11 = h10.f6659b1) <= 0) {
            return;
        }
        Log.d("CaptureRequestBuilder", C0644w3.i("applyMfnrFrameNum: ", i11), new Object[0]);
        MiCameraCompat.instance().applyMfnrFrameNum(builder, i11);
    }

    public static void g(CaptureRequest.Builder builder, int i10, C0996g c0996g) {
        if (builder == null) {
            return;
        }
        Log.d("CaptureRequestBuilder", C0644w3.i("applyAWBMode: ", i10), new Object[0]);
        d6.K.b(builder, CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(i10), false);
        if (i10 == 1) {
            MiCameraCompat.instance().applyPartialWBMode(builder, 0, c0996g);
        } else {
            MiCameraCompat.instance().applyPartialWBMode(builder, 1, c0996g);
        }
    }

    public static void g0(int i10, C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null) {
            return;
        }
        int iMin = h10.f6723p0;
        if (i10 == 1 && iMin > 0) {
            long j10 = h10.f6738s0;
            if (j10 > 125000000 && !h10.f6733r0) {
                iMin = Math.min((int) (iMin * ((float) (j10 / 1.25E8d))), C0998h.w(c0996g));
            }
        }
        Log.d("CaptureRequestBuilder", C0644w3.i("applyIso: ", iMin), new Object[0]);
        MiCameraCompat.instance().applyISO(builder, iMin);
        if (c0996g != null) {
            if (c0996g.f7307i5 == null) {
                c0996g.f7307i5 = Boolean.valueOf((c0996g.d() & 8) != 0);
            }
            if (c0996g.f7307i5.booleanValue()) {
                if (c0996g != null) {
                    if (c0996g.f7119I == null) {
                        if (c0996g.f7111H == null) {
                            Range<Integer> range = (Range) c0996g.d.get(CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE);
                            c0996g.f7111H = range;
                            if (range == null) {
                                c0996g.f7111H = new Range<>(0, 0);
                            }
                        }
                        Range<Integer> range2 = c0996g.f7111H;
                        c0996g.f7119I = Integer.valueOf(range2 != null ? ((Integer) range2.getUpper()).intValue() : 0);
                    }
                    iIntValue = c0996g.f7119I.intValue();
                }
                int i11 = 100;
                if (iMin > 0 && h10.f6738s0 > 0 && iMin > iIntValue && iIntValue != 0) {
                    i11 = (iMin * 100) / iIntValue;
                }
                MiCameraCompat.instance().applyPostRawSensitivityBoost(builder, i11);
            }
        }
    }

    public static void h(CaptureRequest.Builder builder, int i10) {
        if (builder == null || i10 == -1) {
            return;
        }
        Log.d("CaptureRequestBuilder", C0644w3.i("applyAfMode: focusMode=", i10), new Object[0]);
        d6.K.b(builder, CaptureRequest.CONTROL_AF_MODE, Integer.valueOf(i10), false);
    }

    public static void h0(CaptureRequest.Builder builder, byte[] bArr) {
        if (builder == null) {
            return;
        }
        Log.d("CaptureRequestBuilder", "applyMIVIRender: " + Arrays.toString(bArr), new Object[0]);
        MiCameraCompat.instance().applyMIVIRender(builder, bArr);
    }

    public static void i(CaptureRequest.Builder builder, int i10, H h10) {
        if (builder == null) {
            return;
        }
        boolean z4 = h10.f6681g1 && !(i10 == 3 && h10.f6685h1);
        Log.d("CaptureRequestBuilder", "applyAiASDEnable:" + z4 + ", applyType = " + i10, new Object[0]);
        MiCameraCompat.instance().applyAiASDEnable(builder, z4);
    }

    @JacocoIgnore(ignore = false, key = "isSupportMacroMode", type = 2)
    public static void i0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || h10 == null) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.M3() && c0996g != null && c0996g.B0(d6.s.f21280Q1.b())) {
            boolean z7 = h10.f6656a2;
            Log.d("CaptureRequestBuilder", A.O.b("applyMacroMode: ", z7), new Object[0]);
            MiCameraCompat.instance().applyMacroMode(builder, z7);
        }
    }

    @JacocoIgnore(ignore = false, key = "supportAiBeauty", type = 2)
    public static void j(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && C0998h.N3(c0996g)) {
            Log.d("CaptureRequestBuilder", "applyAiBeautyEnable: " + h10.f6716n3, new Object[0]);
            MiCameraCompat.instance().applyAiBeautyEnable(builder, h10.f6716n3);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiviNightIconDisabled", type = 2)
    public static void j0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && C0998h.k2(c0996g)) {
            Log.d("CaptureRequestBuilder", "applyMiviNightIconDisabled: " + h10.f6604N0, new Object[0]);
            MiCameraCompat.instance().applyMiviNightIconDisabled(builder, !h10.f6604N0 ? 1 : 0);
        }
    }

    @JacocoIgnore(ignore = false, key = "supportAiBeauty", type = 2)
    public static void k(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && C0998h.N3(c0996g)) {
            Log.d("CaptureRequestBuilder", "applyAiBeautyMode: " + h10.f6721o3, new Object[0]);
            MiCameraCompat.instance().applyAiBeautyMode(builder, h10.f6721o3);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMiviSuperNightMode", type = 2)
    public static void k0(int i10, C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || h10 == null) {
            return;
        }
        if (!C0998h.c1(c0996g) && (c0996g == null || !c0996g.B0(d6.s.f21289S0.b()))) {
            Log.d("CaptureRequestBuilder", "applyMiviSuperNight(): unsupported", new Object[0]);
            return;
        }
        int i11 = h10.U2;
        if (i10 != 3 && i10 != 4) {
            i11 = i11 == 10 ? 10 : 0;
        }
        Log.d("CaptureRequestBuilder", B2.e(i11, i10, "applyMiviSuperNight: ", ", applyType = "), new Object[0]);
        MiCameraCompat.instance().applyMiviSuperNightMode(builder, i11);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAmbilightAutoAeTag", type = 2)
    public static void l(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && C0998h.s1(c0996g)) {
            int i10 = h10.f6559C1;
            Log.d("CaptureRequestBuilder", C0644w3.i("applyAmbilightAeMode: ", i10), new Object[0]);
            MiCameraCompat.instance().applyAmbilightAeMode(builder, i10);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMotionCaptureTip", type = 0)
    public static void l0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || !C0998h.q1(c0996g)) {
            return;
        }
        MiCameraCompat.instance().applyMotionCaptureEnableType(builder, h10.t1);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAmbilightAeTarget", type = 2)
    public static void m(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || h10.f6559C1 == 0 || c0996g == null || !c0996g.B0(d6.s.U2.b())) {
            return;
        }
        int i10 = h10.f6564D1;
        Log.d("CaptureRequestBuilder", C0644w3.i("applyAmbilightAeTarget: ", i10), new Object[0]);
        MiCameraCompat.instance().applyAmbilightAeTarget(builder, i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportParallelImageName", type = 2)
    public static void m0(CaptureRequest.Builder builder, C0996g c0996g, String str) {
        if (C0998h.t2(c0996g)) {
            Log.d("CaptureRequestBuilder", N2.g("applyParallelImageName: ", str), new Object[0]);
            MiCameraCompat.instance().applyParallelImageName(builder, str);
        }
    }

    @JacocoForceIgnore
    public static void n(CaptureRequest.Builder builder, H h10) {
        if (builder == null) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        if (TextUtils.isEmpty(C3593b.C0436b.f29857a.e.o())) {
            return;
        }
        int i10 = h10.f6554B1;
        Log.d("CaptureRequestBuilder", C0644w3.i("applyAmbilightMode: ", i10), new Object[0]);
        MiCameraCompat.instance().applyAmbilightMode(builder, i10);
    }

    public static void n0(CaptureRequest.Builder builder, H h10) {
        if (builder == null) {
            return;
        }
        boolean z4 = h10.e;
        Log.d("CaptureRequestBuilder", A.O.b("applySaliencyAFDetected: ", z4), new Object[0]);
        d6.K.d(builder, d6.s.f21361h, Boolean.valueOf(z4));
    }

    public static void o(CaptureRequest.Builder builder, H h10) {
        int i10;
        if (builder == null || (i10 = h10.f6718o0) == -1) {
            return;
        }
        d6.K.b(builder, CaptureRequest.CONTROL_AE_ANTIBANDING_MODE, Integer.valueOf(i10), false);
    }

    public static void o0(CaptureRequest.Builder builder, H h10) {
        if (builder == null) {
            return;
        }
        MeteringRectangle[] meteringRectangleArr = h10.d;
        if (meteringRectangleArr == null) {
            Log.d("CaptureRequestBuilder", "applySaliencyOriginAFRegions: default 0", new Object[0]);
            d6.K.d(builder, d6.s.f21356g, f6799a);
        } else {
            Log.d("CaptureRequestBuilder", "applySaliencyOriginAFRegions: " + meteringRectangleArr[0].toString(), new Object[0]);
            d6.K.d(builder, d6.s.f21356g, meteringRectangleArr);
        }
    }

    public static void p(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null) {
            return;
        }
        boolean z4 = h10.f6589J0;
        boolean z7 = h10.f6654a0;
        if (z4 && z7 && LogUtil.isDebugOsBuild()) {
            throw new RuntimeException("EIS&OIS are both on");
        }
        String str = "off";
        Log.v("CaptureRequestBuilder", "EIS: ".concat(z4 ? "on" : "off"));
        d6.K.b(builder, CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, Integer.valueOf(z4 ? 1 : 0), false);
        if (C0998h.o2(c0996g)) {
            if (!z4 && z7) {
                str = "on";
            }
            Log.v("CaptureRequestBuilder", "OIS: ".concat(str));
            d6.K.b(builder, CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, Integer.valueOf((z4 || !z7) ? 0 : 1), false);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSatFallbackEnable", type = 2)
    public static void p0(C0996g c0996g, CaptureRequest.Builder builder, boolean z4) {
        if (c0996g == null || !c0996g.B0(d6.s.f21307W.b())) {
            return;
        }
        MiCameraCompat.instance().applySatFallback(builder, z4);
    }

    @JacocoIgnore(ignore = false, key = "isAsdAlgorithmEnable", type = 2)
    public static void q(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || h10 == null || c0996g == null || !c0996g.B0(d6.s.f21428s3.b())) {
            return;
        }
        int i10 = h10.f6661b3;
        Log.d("CaptureRequestBuilder", C0644w3.i("applyAsdAlgorithmEnable: ", i10), new Object[0]);
        MiCameraCompat.instance().applyAsdAlgorithmEnable(builder, i10);
    }

    @JacocoIgnore(ignore = false, key = "isSatFallbackDisable", type = 2)
    public static void q0(C0996g c0996g, CaptureRequest.Builder builder, boolean z4) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21312X.b())) {
            return;
        }
        MiCameraCompat.instance().applySatFallbackDisable(builder, z4);
    }

    public static void r(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21252K1.b())) {
            return;
        }
        int i10 = h10.f6594K1;
        Log.d("CaptureRequestBuilder", C0644w3.i("applyAutoMoonStatus:", i10), new Object[0]);
        MiCameraCompat.instance().applyAutoMoonStatus(builder, i10);
    }

    public static void r0(CaptureRequest.Builder builder, H h10) {
        int i10;
        if (builder == null || (i10 = h10.f6770z0) == -1) {
            return;
        }
        MiCameraCompat.instance().applySaturation(builder, i10);
    }

    @JacocoIgnore(ignore = false, key = "isBackSoftLightSupported", type = 2)
    public static void s(C0996g c0996g, CaptureRequest.Builder builder, boolean z4) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.l1.b())) {
            return;
        }
        Log.d("CaptureRequestBuilder", A.O.b("applyBackSoftLight(): ", z4), new Object[0]);
        MiCameraCompat.instance().applyBackSoftLight(builder, z4 ? (byte) 1 : (byte) 0);
    }

    @JacocoIgnore(ignore = false, key = "isScreenLightLevelSupported", type = 2)
    public static void s0(CaptureRequest.Builder builder, int i10, C0996g c0996g) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21381k1.b())) {
            return;
        }
        Log.d("CaptureRequestBuilder", C0644w3.i("applyScreenLightLevel(): ", i10), new Object[0]);
        MiCameraCompat.instance().applyScreenLightLevel(builder, i10);
    }

    public static void t(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || h10.f6579G1 == null) {
            return;
        }
        MiCameraCompat.instance().applyBeautyParameter(builder, Wb.a.f9859a, c0996g.f7278f, h10.f6579G1);
    }

    public static void t0(CaptureRequest.Builder builder, H h10) {
        int i10;
        if (builder == null || (i10 = h10.f6548A0) == -1) {
            return;
        }
        MiCameraCompat.instance().applySharpness(builder, i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBoKehFallBackEnable", type = 2)
    public static void u(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21216D.b())) {
            return;
        }
        int i10 = h10.f6618Q2;
        Log.d("CaptureRequestBuilder", C0644w3.i("applyBokehFallBack: ", i10), new Object[0]);
        MiCameraCompat.instance().applyBokehFallBack(builder, (byte) i10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportQvgaLux", type = 2)
    public static void u0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21206B.b())) {
            return;
        }
        Log.d("CaptureRequestBuilder", "applySingleBokeh: " + h10.f6668d1, new Object[0]);
        MiCameraCompat.instance().applySingleBokehEnable(builder, h10.f6668d1);
    }

    @JacocoIgnore(ignore = false, key = "isSupportPortraitMultiZoom", type = 2)
    public static void v(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && C0998h.v2(c0996g)) {
            MiCameraCompat.instance().applyBokehMode(builder, h10.f6740s2);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportSkinColor", type = 2)
    public static void v0(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21251K0.b())) {
            return;
        }
        int i10 = h10.f6583H1;
        if (i10 < 0) {
            MiCameraCompat.instance().applySkinColor(builder, 0, 0);
        } else {
            MiCameraCompat.instance().applySkinColor(builder, i10, 100);
        }
    }

    public static void w(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (C0998h.w1(c0996g)) {
            w9.c cVar = h10.f6571E3;
            if (cVar == null) {
                Log.e("CaptureRequestBuilder", "applyBokehNewTag bokehRequestInfo is null", new Object[0]);
                return;
            }
            LogC.v("CaptureRequestBuilder", "applyBokehNewTag:" + cVar.toString(), new Object[0]);
            byte[] bArrB = cVar.b(false);
            if (C2797b.f22972P) {
                Log.d("CaptureRequestBuilder", "applyBokehNewTag: request bokehConfig.request = " + Arrays.toString(bArrB), new Object[0]);
            }
            d6.K.e(builder, d6.s.f21378j4, bArrB);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSmoothTransitionEnabled", type = 2)
    public static void w0(C0996g c0996g, CaptureRequest.Builder builder, boolean z4) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21302V.b())) {
            return;
        }
        MiCameraCompat.instance().applySmoothTransition(builder, z4);
    }

    @JacocoIgnore(ignore = false, key = "isSupportBokehRole", type = 2)
    public static void x(C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder != null && C0998h.B1(c0996g)) {
            MiCameraCompat.instance().applyBokehRole(builder, h10.f6735r2);
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperNightBokeh", type = 2)
    public static void x0(C0996g c0996g, CaptureRequest.Builder builder, boolean z4) {
        if (builder == null || !C0998h.X0(c0996g) || c0996g == null || !c0996g.B0(d6.s.f21441v3.b())) {
            return;
        }
        Log.d("CaptureRequestBuilder", A.O.b("applySuperNightBokeh: ", z4), new Object[0]);
        MiCameraCompat.instance().applySuperNightBokeh(builder, z4);
    }

    public static void y(CaptureRequest.Builder builder, Rect rect, byte b) {
        Log.d("RequestVendorTag", "applyCinematicFocus: rect = " + rect + "  type: " + ((int) b), new Object[0]);
        d6.K.d(builder, d6.s.f21360g4, new int[]{rect.left, rect.top, rect.right, rect.bottom});
        d6.K.d(builder, d6.s.f21366h4, Byte.valueOf(b));
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperResolution", type = 2)
    public static void y0(int i10, C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21433u.b())) {
            return;
        }
        boolean z4 = h10.f6616Q0;
        if (C3594c.f29863i) {
            if (i10 != 3) {
                LogK.i("CaptureRequestBuilder", "applySuperResolution: ignored for applyType = " + i10);
                return;
            } else {
                LogK.i("CaptureRequestBuilder", "applySuperResolution: " + z4 + ", applyType = " + i10);
                MiCameraCompat.instance().applySuperResolution(builder, z4);
                return;
            }
        }
        boolean z7 = z4 & (i10 == 3);
        LogK.i("CaptureRequestBuilder", "applySuperResolution: " + z7 + ", applyType = " + i10 + ", configs " + h10 + ", caller > " + DumpTrace.getCallers(5));
        MiCameraCompat.instance().applySuperResolution(builder, z7);
    }

    public static void z(CaptureRequest.Builder builder, Rect rect) {
        Log.d("RequestVendorTag", B2.f(rect, "applyCinematicIntellDollyRegion: rect = "), new Object[0]);
        d6.K.d(builder, d6.s.f21372i4, new int[]{rect.left, rect.top, rect.right, rect.bottom});
    }

    @JacocoIgnore(ignore = false, key = "isSupportSwMfnr", type = 2)
    public static void z0(int i10, C0996g c0996g, H h10, CaptureRequest.Builder builder) {
        if (builder == null || c0996g == null || !c0996g.B0(d6.s.f21201A.b())) {
            return;
        }
        if (i10 != 3) {
            MiCameraCompat.instance().applySwMfnrEnable(builder, false);
            return;
        }
        if (2 != h10.f6684h0) {
            boolean z4 = h10.f6689i0;
        }
        if (c0996g.w() == 1) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
        }
        MiCameraCompat.instance().applySwMfnrEnable(builder, h10.f6664c1);
    }
}
