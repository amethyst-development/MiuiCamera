package com.xiaomi.camera.features.ocr.ui.fragments;

import A.C0535a3;
import A.C0644w3;
import A.M;
import A.S;
import A3.C2;
import S3.g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V9.a;
import Wb.f;
import Xb.C1113c;
import Xe.u;
import android.app.Activity;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Size;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.view.ViewModelProvider;
import com.android.camera.data.data.v;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera2.compat.theme.custom.mm.filter.a;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.features.ocr.model.data.SharedViewModel;
import com.xiaomi.camera.features.ocr.ui.widgets.OCRRegionView;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import d3.i;
import f0.C2288A;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lb.b;
import lf.l;
import pa.C3153d;
import pa.e;
import qa.C3189a;
import s0.C3290b;
import s0.C3294f;
import ua.c;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
public class FragmentOCR extends BaseFragmentV2 implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f18371h = f.d("camera.debug.direction.judge.threshold", 0.3f);
    public OCRRegionView b;
    public long d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SharedViewModel f18375g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f18372a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2 f18373c = new C2(this, 19);

    /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PointF[] Cb(OCRData.RegionData regionData) {
        final float fMax;
        float[] fArr;
        Size size = C3189a.f27673g.e;
        if (size != null) {
            int width = size.getWidth();
            int height = size.getHeight();
            if (width <= 0 || height <= 0) {
                fMax = 1.0f;
            } else {
                Rect rectF = v.f();
                if (!rectF.isEmpty()) {
                    int iWidth = rectF.width();
                    int iHeight = rectF.height();
                    fMax = Math.max(Math.min(iWidth, iHeight) / Math.min(width, height), Math.max(iWidth, iHeight) / Math.max(width, height));
                }
            }
        }
        float[] fArr2 = regionData.regionLoc.box;
        int i10 = this.f18374f;
        Rect rectF2 = v.f();
        float[] fArrL = C1113c.l(fArr2, new l() { // from class: ua.b
            @Override // lf.l
            public final Object invoke(Object obj) {
                return Float.valueOf(((Float) obj).floatValue() * fMax);
            }
        });
        if (i10 == 90) {
            int i11 = rectF2.left;
            int i12 = rectF2.top;
            float[] fArr3 = new float[fArrL.length];
            for (int i13 = 0; i13 < fArrL.length; i13++) {
                if (i13 % 2 == 0) {
                    fArr3[i13] = fArrL[i13 + 1] + i11;
                } else {
                    fArr3[i13] = (rectF2.height() - fArrL[i13 - 1]) + i12;
                }
            }
            fArr = new float[]{fArr3[2], fArr3[3], fArr3[4], fArr3[5], fArr3[6], fArr3[7], fArr3[0], fArr3[1]};
        } else if (i10 == 180) {
            int i14 = rectF2.left;
            int i15 = rectF2.top;
            float[] fArr4 = new float[fArrL.length];
            for (int i16 = 0; i16 < fArrL.length; i16++) {
                if (i16 % 2 == 0) {
                    fArr4[i16] = (rectF2.width() - fArrL[i16]) + i14;
                } else {
                    fArr4[i16] = (rectF2.height() - fArrL[i16]) + i15;
                }
            }
            fArr = new float[]{fArr4[4], fArr4[5], fArr4[6], fArr4[7], fArr4[0], fArr4[1], fArr4[2], fArr4[3]};
        } else if (i10 != 270) {
            int i17 = rectF2.left;
            int i18 = rectF2.top;
            fArr = new float[fArrL.length];
            for (int i19 = 0; i19 < fArrL.length; i19++) {
                if (i19 % 2 == 0) {
                    fArr[i19] = fArrL[i19] + i17;
                } else {
                    fArr[i19] = fArrL[i19] + i18;
                }
            }
        } else {
            int i20 = rectF2.left;
            int i21 = rectF2.top;
            float[] fArr5 = new float[fArrL.length];
            for (int i22 = 0; i22 < fArrL.length; i22++) {
                if (i22 % 2 == 0) {
                    fArr5[i22] = (rectF2.width() - fArrL[i22 + 1]) + i20;
                } else {
                    fArr5[i22] = fArrL[i22 - 1] + i21;
                }
            }
            fArr = new float[]{fArr5[6], fArr5[7], fArr5[0], fArr5[1], fArr5[2], fArr5[3], fArr5[4], fArr5[5]};
        }
        return C0535a3.E(fArr);
    }

    public final void Db() {
        OCRRegionView oCRRegionView = this.b;
        if (oCRRegionView != null && oCRRegionView.getVisibility() == 0) {
            OCRRegionView oCRRegionView2 = this.b;
            oCRRegionView2.f18422i.reset();
            oCRRegionView2.f18423j.reset();
            oCRRegionView2.f18424k.reset();
            oCRRegionView2.f18426m.set(0.0f, 0.0f);
            oCRRegionView2.f18428o = false;
            oCRRegionView2.invalidate();
        }
        InterfaceC1086o.impl().ifPresent(new i(9));
    }

    public final void Fb() {
        OCRRegionView oCRRegionView = this.b;
        if (oCRRegionView != null) {
            Rect previewBound = v.f();
            kotlin.jvm.internal.l.f(previewBound, "previewBound");
            Rect rect = oCRRegionView.f18425l;
            rect.set(previewBound);
            Log.d("OCRRegionView", "updatePreviewBound: previewBound=" + rect, new Object[0]);
            OCRRegionView oCRRegionView2 = this.b;
            int iF = C3294f.f(getActivity());
            oCRRegionView2.f18427n = iF;
            Log.d("OCRRegionView", C0644w3.i("updateDisplayRotation: displayRotation=", iF), new Object[0]);
        }
    }

    @Override // lb.b
    public final void Ff() {
        this.f18372a.removeCallbacksAndMessages(null);
        Db();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    @Override // lb.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g4(OCRData.Location location) {
        C3189a c3189a;
        C3189a c3189a2;
        PointF[] pointFArrE;
        OCRData.Location[] locationArr;
        float f10;
        if (this.b != null) {
            C3189a c3189a3 = C3189a.f27673g;
            if (c3189a3.f27674a.a()) {
                OCRData.RegionData regionDataB = c3189a3.b();
                if (regionDataB == null || regionDataB.regionImg == null || (locationArr = regionDataB.texts_locations) == null || locationArr.length == 0) {
                    c3189a = c3189a3;
                } else {
                    PointF[] pointFArrCb = Cb(regionDataB);
                    float fK = C0535a3.k(pointFArrCb[0], pointFArrCb[1]);
                    float fK2 = C0535a3.k(pointFArrCb[0], pointFArrCb[3]);
                    Rect rectF = v.f();
                    float fWidth = rectF.width();
                    float fHeight = rectF.height();
                    float f11 = f18371h;
                    float f12 = fWidth * f11;
                    if (fK < f12) {
                        float f13 = fHeight * f11;
                        if (fK2 >= f13 || fK >= f13 || fK2 >= f12) {
                        }
                    }
                    PointF[] pointFArrCb2 = Cb(regionDataB);
                    PointF pointFS = C0535a3.s(pointFArrCb2[0], pointFArrCb2[2]);
                    int i10 = this.f18374f;
                    PointF pointFS2 = C0535a3.s(pointFArrCb2[1], pointFArrCb2[2]);
                    c3189a = c3189a3;
                    float f14 = -((float) Math.toDegrees(Math.atan2(pointFS2.y - pointFS.y, pointFS2.x - pointFS.x)));
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (C3593b.T() && !C3290b.S()) {
                        if (i10 == 90) {
                            f10 = 90.0f;
                        } else if (i10 == 180) {
                            f14 += 180.0f;
                        } else if (i10 != 270) {
                            f14 += 0.0f;
                        } else {
                            f10 = -90.0f;
                        }
                        f14 += f10;
                    }
                    float fSignum = f14 % 360.0f;
                    if (Math.abs(fSignum) > 180.0f) {
                        fSignum -= Math.signum(fSignum) * 360.0f;
                    }
                    if (fSignum < 0.0f) {
                        fSignum += 360.0f;
                    }
                    this.f18375g.f18370a.setValue(Integer.valueOf((int) (fSignum % 360.0f)));
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (location == null || location.box.length != 8) {
                    if (jElapsedRealtime - this.e > 100) {
                        Db();
                        return;
                    } else {
                        if (this.f18372a.hasCallbacks(this.f18373c)) {
                            return;
                        }
                        this.f18372a.postDelayed(this.f18373c, 100 - jElapsedRealtime);
                        return;
                    }
                }
                if (this.d != 0) {
                    c3189a2 = c3189a;
                    Log.d(this.TAG, M.e(SystemClock.elapsedRealtime() - this.d, "ms", new StringBuilder("onRegionDetected: first detect cost time ")), new Object[0]);
                    this.d = 0L;
                } else {
                    c3189a2 = c3189a;
                }
                if (!this.b.f18428o) {
                    c.a("ocr_detection");
                }
                this.f18372a.removeCallbacks(this.f18373c);
                OCRRegionView oCRRegionView = this.b;
                float[] regionPoints = location.box;
                Size frameSize = c3189a2.e;
                oCRRegionView.getClass();
                kotlin.jvm.internal.l.f(regionPoints, "regionPoints");
                kotlin.jvm.internal.l.f(frameSize, "frameSize");
                String string = Arrays.toString(regionPoints);
                kotlin.jvm.internal.l.e(string, "toString(...)");
                LogC.v("OCRRegionView", "updateRegion: frameSize=" + frameSize + ", points=" + string, new Object[0]);
                Rect rect = oCRRegionView.f18425l;
                float fWidth2 = (float) rect.width();
                float fHeight2 = (float) rect.height();
                if (rect.isEmpty()) {
                    pointFArrE = C0535a3.E(Arrays.copyOf(regionPoints, regionPoints.length));
                } else {
                    float fMax = Math.max(Math.min(fWidth2, fHeight2) / Math.min(frameSize.getWidth(), frameSize.getHeight()), Math.max(fWidth2, fHeight2) / Math.max(frameSize.getWidth(), frameSize.getHeight()));
                    LogC.v("OCRRegionView", S.e(fMax, "updateRegion: previewScaleRatio="), new Object[0]);
                    ArrayList arrayList = new ArrayList(regionPoints.length);
                    for (float f15 : regionPoints) {
                        arrayList.add(Float.valueOf(f15 * fMax));
                    }
                    float[] fArrQ0 = u.q0(arrayList);
                    pointFArrE = C0535a3.E(Arrays.copyOf(fArrQ0, fArrQ0.length));
                }
                float fK3 = C0535a3.k(pointFArrE[0], pointFArrE[1]);
                float fK4 = C0535a3.k(pointFArrE[1], pointFArrE[2]);
                PointF pointFS3 = C0535a3.s(pointFArrE[0], pointFArrE[2]);
                PointF pointF = oCRRegionView.f18426m;
                float fK5 = C0535a3.k(pointF, pointFS3);
                LogC.v("OCRRegionView", S.e(fK5, "updateRegion: centerOffset="), new Object[0]);
                if (fK5 < 10.0f) {
                    LogC.v("OCRRegionView", "updateRegion: tiny change, ignored", new Object[0]);
                } else {
                    pointF.set(pointFS3);
                    PointF pointFS4 = C0535a3.s(pointFArrE[1], pointFArrE[2]);
                    float fAtan2 = (float) (((double) (((float) Math.atan2(pointFS4.y - pointF.y, pointFS4.x - pointF.x)) * 180)) / 3.141592653589793d);
                    Matrix matrix = oCRRegionView.f18424k;
                    matrix.reset();
                    matrix.postTranslate((-fK3) / 2.0f, (-fK4) / 2.0f);
                    matrix.postRotate(fAtan2);
                    matrix.postTranslate(pointF.x, pointF.y);
                    matrix.postRotate(-oCRRegionView.f18427n);
                    int i11 = oCRRegionView.f18427n;
                    if (i11 == 0) {
                        matrix.postTranslate(rect.left, rect.top);
                    } else if (i11 == 90) {
                        matrix.postTranslate(rect.left, rect.bottom);
                    } else if (i11 == 180) {
                        matrix.postTranslate(rect.right, rect.bottom);
                    } else if (i11 == 270) {
                        matrix.postTranslate(rect.right, rect.top);
                    }
                    float f16 = oCRRegionView.f18419f;
                    float fMin = (fK3 < f16 || fK4 < f16) ? Math.min(fK3, fK4) / f16 : 1.0f;
                    LogC.v("OCRRegionView", S.e(fMin, "setupDrawingPath: scaleRatio="), new Object[0]);
                    oCRRegionView.f18420g.setStrokeWidth(oCRRegionView.f18417a * fMin);
                    oCRRegionView.f18421h.setStrokeWidth(oCRRegionView.b * fMin);
                    RectF rectF2 = new RectF(0.0f, 0.0f, fK3, fK4);
                    Path path = oCRRegionView.f18422i;
                    float f17 = oCRRegionView.f18418c * fMin;
                    float f18 = oCRRegionView.e * fMin;
                    OCRRegionView.a(path, rectF2, f17, f18, 0.5f);
                    OCRRegionView.a(oCRRegionView.f18423j, rectF2, oCRRegionView.d * fMin, f18, 0.0f);
                    oCRRegionView.f18428o = true;
                    oCRRegionView.invalidate();
                }
                InterfaceC1086o.impl().ifPresent(new g5.c(9));
                this.e = jElapsedRealtime;
            }
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 268435447;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return e.fragment_ocr;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentOCR";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.b = (OCRRegionView) view.findViewById(C3153d.region_view);
        C3189a.f27673g.f27675c.observe(getViewLifecycleOwner(), new a(this, 1));
        this.f18375g = (SharedViewModel) new ViewModelProvider(requireActivity()).get(SharedViewModel.class);
        this.f18374f = C3294f.f((Activity) getContext());
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        this.d = SystemClock.elapsedRealtime();
        Fb();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final boolean notifyLayoutResetType() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        a.c.d.b(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Ff();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        Ff();
        if ((i11 & 256) != 0) {
            Log.d(this.TAG, "provideAnimateElement: ori changed", new Object[0]);
            OCRRegionView oCRRegionView = this.b;
            if (oCRRegionView != null) {
                int iF = C3294f.f(getActivity());
                oCRRegionView.f18427n = iF;
                Log.d("OCRRegionView", C0644w3.i("updateDisplayRotation: displayRotation=", iF), new Object[0]);
            }
        }
        if ((i11 & 512) != 0) {
            Log.d(this.TAG, "provideAnimateElement: layout changed", new Object[0]);
            Fb();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        g.a.f8386a.a(b.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        g.a.f8386a.b(b.class, this);
        Ff();
        InterfaceC1065d0.impl().ifPresent(new C2288A(7));
    }
}
