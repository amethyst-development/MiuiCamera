package Wb;

import A.O;
import P5.AbstractC0984a;
import P5.C0996g;
import P5.C0998h;
import Xb.H;
import Xb.x;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.util.Range;
import android.util.SparseArray;
import android.view.animation.LinearInterpolator;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.L;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import r9.C3231b;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9889a = f();
    public static final Float[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Range<Float> f9890c;
    public static Boolean d;
    public static x.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static x.a f9891f;

    static {
        C3593b c3593b = C3593b.C0436b.f29857a;
        b = c3593b.a1() ? new Float[]{Float.valueOf(0.6f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(5.0f), Float.valueOf(10.0f)} : new Float[]{Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(4.0f), Float.valueOf(6.0f), Float.valueOf(8.0f), Float.valueOf(10.0f)};
        c3593b.a1();
        Range<Float> range = L5.b.f4757a;
        Range<Float> range2 = L5.b.b;
        Range<Float> rangeM0 = c3593b.e.M0();
        if (rangeM0 != null) {
            range2 = rangeM0;
        }
        f9890c = range2;
        d = null;
    }

    public static float a() {
        float[] fArrN0 = C0998h.n0(F3.f.T().S());
        if (fArrN0.length != 0) {
            return fArrN0[1];
        }
        return 1.0f;
    }

    public static List<Float> b() {
        ArrayList arrayListB = C3231b.b();
        if (arrayListB.size() <= 1) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (F3.f.T().O(iIntValue) != null) {
                if (F3.f.f0(iIntValue)) {
                    arrayList.add(Float.valueOf(f()));
                } else if (F3.f.c0(iIntValue)) {
                    arrayList.add(Float.valueOf(1.0f));
                } else if (F3.f.Z(iIntValue)) {
                    arrayList.add(Float.valueOf(d()));
                } else if (F3.f.e0(iIntValue)) {
                    arrayList.add(Float.valueOf(e()));
                }
            }
        }
        return arrayList;
    }

    public static List<Float> c() {
        ArrayList arrayListB = C3231b.b();
        if (arrayListB.size() <= 1) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            C0996g c0996gO = F3.f.T().O(iIntValue);
            if (c0996gO != null && C0998h.q3(c0996gO)) {
                if (F3.f.f0(iIntValue)) {
                    arrayList.add(Float.valueOf(f()));
                } else if (F3.f.c0(iIntValue)) {
                    arrayList.add(Float.valueOf(1.0f));
                } else if (F3.f.Z(iIntValue)) {
                    arrayList.add(Float.valueOf(d()));
                } else if (F3.f.e0(iIntValue)) {
                    arrayList.add(Float.valueOf(e()));
                }
            }
        }
        return arrayList;
    }

    public static float d() {
        C0996g c0996gO;
        int iJ = F3.f.T().j();
        if (iJ == -1 || (c0996gO = F3.f.T().O(iJ)) == null) {
            return 2.0f;
        }
        return c0996gO.z(2.0f);
    }

    public static float e() {
        C0996g c0996gO;
        int iS = F3.f.T().s();
        if (iS == -1 || (c0996gO = F3.f.T().O(iS)) == null) {
            return 5.0f;
        }
        return c0996gO.z(5.0f);
    }

    public static float f() {
        C0996g c0996gO;
        int iA = F3.f.T().A();
        if (iA == -1 || (c0996gO = F3.f.T().O(iA)) == null) {
            return 0.6f;
        }
        return c0996gO.z(0.6f);
    }

    public static float g(float f10, int i10) {
        if (L.m(i10) && C0998h.K2()) {
            C3593b.C0436b.f29857a.b();
            throw null;
        }
        Log.w("ZoomUtil", "not supported six focal length", new Object[0]);
        return -1.0f;
    }

    public static float h(Rect rect, CaptureResult captureResult) {
        float fFloatValue;
        try {
            fFloatValue = ((Float) captureResult.get(CaptureResult.CONTROL_ZOOM_RATIO)).floatValue();
        } catch (IllegalArgumentException unused) {
            Log.w("ZoomUtil", "getZoomRatio by capture result error", new Object[0]);
            fFloatValue = 0.0f;
        }
        return fFloatValue > 0.0f ? fFloatValue : H.e(rect, (Rect) captureResult.getRequest().get(CaptureRequest.SCALER_CROP_REGION));
    }

    public static ValueAnimator i(float f10, float f11) {
        ValueAnimator valueAnimator = new ValueAnimator();
        float fB = e.b(f10);
        float fB2 = e.b(f11);
        valueAnimator.removeAllUpdateListeners();
        valueAnimator.removeAllListeners();
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setFloatValues(fB, fB2);
        valueAnimator.setDuration(Math.abs(Math.round(fB2 - fB)));
        return valueAnimator;
    }

    public static float j(float f10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.b();
        throw null;
    }

    public static boolean k(AbstractC0984a abstractC0984a, HashMap<Integer, Float> map, float f10) {
        if (abstractC0984a == null) {
            Log.w("ZoomUtil", "SR Trigger optimization cameraDevice == null", new Object[0]);
            return false;
        }
        if (map == null) {
            Log.w("ZoomUtil", "SR Trigger optimization thresholdZoomMap == null", new Object[0]);
            return false;
        }
        float fFloatValue = map.getOrDefault(21, Float.valueOf(0.0f)).floatValue();
        float fFloatValue2 = map.getOrDefault(0, Float.valueOf(0.0f)).floatValue();
        float fFloatValue3 = map.getOrDefault(20, Float.valueOf(0.0f)).floatValue();
        float fFloatValue4 = map.getOrDefault(23, Float.valueOf(0.0f)).floatValue();
        int iG = abstractC0984a.G();
        LogC.v("ZoomUtil", "SR Trigger satCameraId = " + iG + ", value = " + f10 + ", ultraDivision = " + fFloatValue + ", wideDivision = " + fFloatValue2 + ", tele2XDivision = " + fFloatValue3 + ", ultraTeleDivision = " + fFloatValue4, new Object[0]);
        boolean z4 = true;
        if ((fFloatValue == 0.0f || f10 < fFloatValue || f10 >= 1.0f) && ((fFloatValue2 == 0.0f || 2 != iG || f10 < fFloatValue2) && ((3 != iG || fFloatValue3 == 0.0f || f10 < fFloatValue3) && (fFloatValue4 == 0.0f || 4 != iG || f10 < fFloatValue4)))) {
            z4 = false;
        }
        LogC.v("ZoomUtil", O.b("SR Trigger isEnableSR：  = ", z4), new Object[0]);
        return z4;
    }

    public static Float[] l(boolean z4, int i10, boolean z7, Float[] fArr) {
        Float[] fArr2;
        if (z4) {
            boolean z10 = C3593b.f29847h;
            SparseArray<Float[]> sparseArrayX0 = C3593b.C0436b.f29857a.e.X0();
            if (sparseArrayX0 == null || !sparseArrayX0.contains(i10)) {
                return fArr;
            }
            fArr2 = sparseArrayX0.get(i10);
        } else {
            boolean z11 = C3593b.f29847h;
            SparseArray<SparseArray<Float[]>> sparseArrayC1 = C3593b.C0436b.f29857a.e.c1();
            if (sparseArrayC1 == null || !sparseArrayC1.contains(i10)) {
                return fArr;
            }
            fArr2 = sparseArrayC1.get(i10).get(!z7 ? 1 : 0);
        }
        return fArr2 == null ? fArr : fArr2;
    }

    public static Rect m(Rect rect, float f10) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("toCropRegionConsiderZoomRatio: zoomRatio must be greater than 0.0f");
        }
        Objects.requireNonNull(rect, "toCropRegionConsiderZoomRatio: activeArraySize must be non null");
        Rect rect2 = new Rect();
        if (C0998h.J3(F3.f.T().P())) {
            rect2.set(rect.left, rect.top, rect.right, rect.bottom);
        } else {
            int iWidth = rect.width() / 2;
            int iHeight = rect.height() / 2;
            float f11 = 2.0f * f10;
            int iWidth2 = (int) (rect.width() / f11);
            int iHeight2 = (int) (rect.height() / f11);
            rect2.set(iWidth - iWidth2, iHeight - iHeight2, iWidth + iWidth2, iHeight + iHeight2);
        }
        Log.d("ZoomUtil", "toCropRegion(): zoom ratio = " + f10 + ", consider crop region = " + rect2, new Object[0]);
        return rect2;
    }

    public static String n(float f10) {
        if (f9889a == f10 || 1.0f == f10 || d() == f10 || e() == f10) {
            return String.format(Locale.US, "%.1fx", Float.valueOf(f10));
        }
        if (0.0f == f10) {
            return "macro";
        }
        return String.format(Locale.US, "%.1fx", Float.valueOf(Ag.a.z(f10)));
    }
}
