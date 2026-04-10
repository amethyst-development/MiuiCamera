package com.android.camera2.compat.theme.custom.mm.adapter;

import A.C0542c0;
import A.N2;
import A3.H2;
import Xe.u;
import android.content.Context;
import android.graphics.Canvas;
import android.util.Range;
import android.util.SparseArray;
import android.view.View;
import com.android.camera.R;
import com.android.camera.data.data.h;
import com.android.camera.log.Log;
import com.android.camera.ui.AbstractC1571c;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.onetrack.api.al;
import i2.InterfaceC2753i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002IJB1\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0002J\b\u0010(\u001a\u00020%H\u0002J\b\u0010)\u001a\u00020%H\u0014J(\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000bH\u0002J\b\u0010/\u001a\u00020%H\u0002J\u0010\u00100\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u0006H\u0016J\b\u00101\u001a\u00020%H\u0002J\b\u00102\u001a\u00020\u000bH\u0002J\u0010\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u0002H\u0016J\u0010\u00105\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u0006H\u0016JB\u00106\u001a\u00020%2\b\u00107\u001a\u0004\u0018\u0001082\u0006\u0010,\u001a\u00020\u00062\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u0006H\u0014J\u0010\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00020\u000bH\u0016J\b\u0010A\u001a\u00020\u0006H\u0016J*\u0010B\u001a\u00020%2\b\u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\u0006H\u0016J\u001a\u0010G\u001a\u00020%2\b\u0010H\u001a\u0004\u0018\u00010\u00022\u0006\u0010E\u001a\u00020\u0006H\u0016R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0018j\b\u0012\u0004\u0012\u00020\u000b`\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0018j\b\u0012\u0004\u0012\u00020\u0006`\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0018j\b\u0012\u0004\u0012\u00020\u000b`\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0018j\b\u0012\u0004\u0012\u00020\u000b`\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0018j\b\u0012\u0004\u0012\u00020\u000b`\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u0018j\b\u0012\u0004\u0012\u00020\u000b`\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/android/camera2/compat/theme/custom/mm/adapter/ZoomSliderAdapter;", "Lcom/android/camera/fragment/manually/adapter/AbstractZoomSliderAdapter;", "", "context", "Landroid/content/Context;", "currentMode", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/android/camera/fragment/manually/ZoomValueListener;", "currentZoomRange", "Landroid/util/Range;", "", "<init>", "(Landroid/content/Context;ILcom/android/camera/fragment/manually/ZoomValueListener;Landroid/util/Range;)V", "mIsModePro", "", "mStopPointValueListener", "mCurrentMode", "mZoomRatioMax", "mZoomRatioMin", "mUnitCount", "mCurrentZoomRange", "mStopLength", "mZoomIndexs", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "mRulerLines", "mRulerLineZoom", "mUnitRatios", "mStopPointUnitRatios", "mZoomStopPoints", "Landroid/util/SparseArray;", "Lcom/android/camera2/compat/theme/custom/mm/adapter/ZoomSliderAdapter$ZoomStopPoint;", "mIndexs", "mScaleLineUnitOneEnd", "mIsSuperMoon", "getSupportedZoomInnerValues", "", "initUnitRatioAndZoomIndex", "indexAndZoomRangeFilter", "initValue", "stopPointUnitRatios", "initStopPointUnitRatios", "zoomRatioBasic", "index", "temp", "finalValue", "initRulerLines", "measureGapMm", "initStopPoints", "getRulerEndZoom", "mapValueToPosition", "zoomStr", "isStopPoint", "draw", "info", "Lcom/android/camera/ui/BaseHorizontalZoomView$HorizontalDrawAdapter$EdgeInfo;", "canvas", "Landroid/graphics/Canvas;", "selected", "viewState", "interpolation", "color", "mapPositionToValue", "position", "getCount", "onPositionSelect", al.f19795ah, "Landroid/view/View;", com.xiaomi.onetrack.api.a.f19720a, "feedback", "onChangeValue", "value", "Companion", "ZoomStopPoint", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ZoomSliderAdapter extends com.android.camera.fragment.manually.adapter.b<String> {
    public static final String TAG = "ZoomSliderAdapter";
    public static final float ZOOM_SCALE_BEFORE_10x = 0.1f;
    public static final float ZOOM_SCALE_BEFORE_30x = 0.2f;
    public static final float ZOOM_SCALE_BEFORE_Max = 1.0f;
    private int mCurrentMode;
    private Range<Float> mCurrentZoomRange;
    private ArrayList<Float> mIndexs;
    private boolean mIsModePro;
    private boolean mIsSuperMoon;
    private ArrayList<Float> mRulerLineZoom;
    private ArrayList<Integer> mRulerLines;
    private int mScaleLineUnitOneEnd;
    private float mStopLength;
    private ArrayList<Float> mStopPointUnitRatios;
    private InterfaceC2753i mStopPointValueListener;
    private float mUnitCount;
    private ArrayList<Float> mUnitRatios;
    private ArrayList<Float> mZoomIndexs;
    private float mZoomRatioMax;
    private float mZoomRatioMin;
    private SparseArray<ZoomStopPoint> mZoomStopPoints;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0018\u001a\u00020\u0012H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/android/camera2/compat/theme/custom/mm/adapter/ZoomSliderAdapter$ZoomStopPoint;", "", "<init>", "()V", "zoomIndex", "", "getZoomIndex", "()I", "setZoomIndex", "(I)V", "zoomRatio", "", "getZoomRatio", "()F", "setZoomRatio", "(F)V", "cameraLens", "focalLens", "", "isShowFocalLens", "", "()Z", "setShowFocalLens", "(Z)V", "toString", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ZoomStopPoint {
        private int cameraLens;
        private String focalLens;
        private boolean isShowFocalLens;
        private int zoomIndex;
        private float zoomRatio;

        public final int getZoomIndex() {
            return this.zoomIndex;
        }

        public final float getZoomRatio() {
            return this.zoomRatio;
        }

        /* JADX INFO: renamed from: isShowFocalLens, reason: from getter */
        public final boolean getIsShowFocalLens() {
            return this.isShowFocalLens;
        }

        public final void setShowFocalLens(boolean z4) {
            this.isShowFocalLens = z4;
        }

        public final void setZoomIndex(int i10) {
            this.zoomIndex = i10;
        }

        public final void setZoomRatio(float f10) {
            this.zoomRatio = f10;
        }

        public String toString() {
            int i10 = this.zoomIndex;
            float f10 = this.zoomRatio;
            int i11 = this.cameraLens;
            String str = this.focalLens;
            boolean z4 = this.isShowFocalLens;
            StringBuilder sb2 = new StringBuilder(" zoomIndex = ");
            sb2.append(i10);
            sb2.append(" zoomRatio = ");
            sb2.append(f10);
            sb2.append(" cameraLens = ");
            N2.j(sb2, i11, " focalLens = ", str, " isShowFocalLens = ");
            sb2.append(z4);
            return sb2.toString();
        }
    }

    public ZoomSliderAdapter(Context context, int i10, InterfaceC2753i listener, Range<Float> currentZoomRange) {
        l.f(listener, "listener");
        l.f(currentZoomRange, "currentZoomRange");
        this.mZoomIndexs = new ArrayList<>();
        this.mRulerLines = new ArrayList<>();
        this.mRulerLineZoom = new ArrayList<>();
        this.mUnitRatios = new ArrayList<>();
        this.mStopPointUnitRatios = new ArrayList<>();
        this.mZoomStopPoints = new SparseArray<>();
        this.mIndexs = new ArrayList<>();
        this.mStopPointValueListener = listener;
        this.mCurrentMode = i10;
        if (i10 == 167 || i10 == 180) {
            this.mIsModePro = true;
        } else if (i10 == 188) {
            this.mIsSuperMoon = true;
        }
        this.mContext = context;
        this.mStopLength = context.getResources().getDimensionPixelSize(R.dimen.die);
        this.mCurrentZoomRange = currentZoomRange;
        initStyle(this.mContext);
        initValue();
    }

    private final float getRulerEndZoom() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.a1() || F3.f.T().j() < 0) {
            c3593b.U0();
            return 2.0f;
        }
        c3593b.U0();
        return Wb.g.d();
    }

    private final void getSupportedZoomInnerValues() {
        if (!Z.a.f().I()) {
            this.mIndexs = new ArrayList<>(Arrays.asList(Wb.g.l(false, 163, false, Wb.g.b)));
        } else {
            this.mIndexs = h.R(this.mIsSuperMoon, h.y0(this.mCurrentMode), Wb.g.b);
        }
    }

    private final void indexAndZoomRangeFilter() {
        Log.d(TAG, "indexAndZoomRangeFilter(): before mIndexs = " + this.mIndexs, new Object[0]);
        int size = this.mIndexs.size();
        for (int i10 = 0; i10 < size; i10++) {
            float fFloatValue = this.mIndexs.get(i10).floatValue();
            float f10 = this.mZoomRatioMax;
            if (fFloatValue > f10) {
                this.mIndexs.set(i10, Float.valueOf(f10));
            } else {
                float fFloatValue2 = this.mIndexs.get(i10).floatValue();
                float f11 = this.mZoomRatioMin;
                if (fFloatValue2 < f11) {
                    this.mIndexs.set(i10, Float.valueOf(f11));
                }
            }
        }
        ArrayList<Float> arrayList = this.mIndexs;
        l.f(arrayList, "<this>");
        ArrayList<Float> arrayList2 = (ArrayList) u.s0(u.v0(arrayList));
        this.mIndexs = arrayList2;
        if (this.mZoomRatioMax > ((Number) H2.f(1, arrayList2)).floatValue()) {
            ArrayList<Float> arrayList3 = this.mIndexs;
            Float f12 = arrayList3.get(arrayList3.size() - 1);
            l.e(f12, "get(...)");
            this.mZoomRatioMax = f12.floatValue();
        } else if (this.mZoomRatioMin < this.mIndexs.get(0).floatValue()) {
            Float f13 = this.mIndexs.get(0);
            l.e(f13, "get(...)");
            this.mZoomRatioMin = f13.floatValue();
        }
        Log.d(TAG, "indexAndZoomRangeFilter(): after mIndexs = " + this.mIndexs, new Object[0]);
    }

    private final void initRulerLines() {
        int size = this.mIndexs.size();
        int i10 = 1;
        while (true) {
            if (i10 >= size) {
                break;
            }
            float f10 = this.mIndexs.get(i10).floatValue() > 30.0f ? 1.0f : this.mIndexs.get(i10).floatValue() > 10.0f ? 0.2f : 0.1f;
            float fFloatValue = this.mIndexs.get(i10).floatValue();
            int i11 = i10 - 1;
            Float f11 = this.mIndexs.get(i11);
            l.e(f11, "get(...)");
            int iRound = Math.round((fFloatValue - f11.floatValue()) / f10);
            this.mRulerLines.add(Integer.valueOf(iRound));
            for (int i12 = 0; i12 < iRound; i12++) {
                Float f12 = this.mIndexs.get(i11);
                l.e(f12, "get(...)");
                float fFloatValue2 = f12.floatValue() + (i12 * f10);
                if (!this.mRulerLineZoom.contains(Float.valueOf(fFloatValue2))) {
                    this.mRulerLineZoom.add(Float.valueOf(fFloatValue2));
                }
            }
            i10++;
        }
        if (!this.mRulerLineZoom.contains(Float.valueOf(this.mZoomRatioMax))) {
            this.mRulerLineZoom.add(Float.valueOf(this.mZoomRatioMax));
        }
        Log.d(TAG, "initRulerLines(): mRulerLines = " + this.mRulerLines + " mRulerLineZoom = " + this.mRulerLineZoom, new Object[0]);
    }

    private final void initStopPointUnitRatios(float zoomRatioBasic, int index, float temp, float finalValue) {
        float f10;
        while (true) {
            f10 = 2;
            float f11 = zoomRatioBasic * f10;
            if (f11 > this.mZoomRatioMax) {
                break;
            }
            if (this.mIndexs.get(index).floatValue() <= f11) {
                if (this.mIndexs.get(index).floatValue() == f11) {
                    temp = 1.0f;
                } else if (this.mIndexs.get(index).floatValue() != f11) {
                    temp = (1.0f / (f11 - zoomRatioBasic)) * (this.mIndexs.get(index).floatValue() - zoomRatioBasic);
                }
                this.mStopPointUnitRatios.add(Float.valueOf(temp + finalValue));
                finalValue += 1.0f;
                zoomRatioBasic = f11;
            } else {
                finalValue += 1.0f;
                zoomRatioBasic = f11;
            }
        }
        float f12 = f10 * zoomRatioBasic;
        if (f12 <= this.mZoomRatioMax || this.mIndexs.get(index).floatValue() <= zoomRatioBasic) {
            return;
        }
        this.mStopPointUnitRatios.add(Float.valueOf(finalValue + ((this.mIndexs.get(index).floatValue() - zoomRatioBasic) * (1.0f / (f12 - zoomRatioBasic)))));
    }

    private final void initStopPoints() {
        int size = this.mIndexs.size();
        int iIntValue = 0;
        for (int i10 = 0; i10 < size; i10++) {
            ZoomStopPoint zoomStopPoint = new ZoomStopPoint();
            zoomStopPoint.setZoomIndex(iIntValue);
            Float f10 = this.mIndexs.get(i10);
            l.e(f10, "get(...)");
            zoomStopPoint.setZoomRatio(f10.floatValue());
            this.mZoomStopPoints.put(zoomStopPoint.getZoomIndex(), zoomStopPoint);
            if (i10 != this.mIndexs.size() - 1) {
                Integer num = this.mRulerLines.get(i10);
                l.e(num, "get(...)");
                iIntValue += num.intValue();
            }
        }
        Log.d(TAG, "initStopPoints(): mZoomStopPoints = " + this.mZoomStopPoints, new Object[0]);
    }

    private final void initUnitRatioAndZoomIndex() {
        float f10;
        float f11 = this.mZoomRatioMin;
        Float fValueOf = Float.valueOf(1.0f);
        if (f11 < 1.0f) {
            this.mUnitRatios.add(fValueOf);
            this.mScaleLineUnitOneEnd = Math.round((1.0f - this.mZoomRatioMin) / 0.1f);
            this.mZoomIndexs.add(Float.valueOf(this.mZoomRatioMin));
            f11 = 1.0f;
        }
        this.mZoomIndexs.add(Float.valueOf(f11));
        while (true) {
            float f12 = 2 * f11;
            f10 = this.mZoomRatioMax;
            if (f12 > f10) {
                break;
            }
            this.mUnitRatios.add(fValueOf);
            f11 *= 2.0f;
            this.mZoomIndexs.add(Float.valueOf(f11));
        }
        if (this.mZoomIndexs.contains(Float.valueOf(f10))) {
            this.mUnitCount = this.mUnitRatios.size();
        } else {
            float f13 = (1.0f / f11) * (this.mZoomRatioMax - f11);
            this.mUnitCount = this.mUnitRatios.size() + f13;
            this.mUnitRatios.add(Float.valueOf(f13));
            this.mZoomIndexs.add(Float.valueOf(this.mZoomRatioMax));
        }
        Log.d(TAG, "initUnitRatioAndZoomIndex(): mUnitRatios = " + this.mUnitRatios + " mZoomIndexs = " + this.mZoomIndexs, new Object[0]);
    }

    private final void initValue() {
        float fFloatValue;
        Range<Float> range = this.mCurrentZoomRange;
        if (range == null) {
            return;
        }
        l.c(range);
        Object upper = range.getUpper();
        l.e(upper, "getUpper(...)");
        this.mZoomRatioMax = ((Number) upper).floatValue();
        Range<Float> range2 = this.mCurrentZoomRange;
        l.c(range2);
        Object lower = range2.getLower();
        l.e(lower, "getLower(...)");
        float fFloatValue2 = ((Number) lower).floatValue();
        this.mZoomRatioMin = fFloatValue2;
        if (this.mIsModePro) {
            ArrayList<Float> arrayList = this.mIndexs;
            int i10 = this.mCurrentMode;
            float f10 = this.mZoomRatioMax;
            boolean z4 = C3593b.f29847h;
            h.a0(arrayList, i10, fFloatValue2, f10, C3593b.C0436b.f29857a.c());
        } else {
            getSupportedZoomInnerValues();
        }
        if (this.mIndexs.get(this.mIndexs.size() - 1).floatValue() < this.mZoomRatioMax) {
            ArrayList<Float> arrayList2 = this.mIndexs;
            Range<Float> range3 = this.mCurrentZoomRange;
            l.c(range3);
            if (!arrayList2.contains(range3.getUpper())) {
                this.mIndexs.add(Float.valueOf(this.mZoomRatioMax));
            }
        }
        if (this.mIsSuperMoon) {
            fFloatValue = 5.0f;
        } else {
            Range<Float> range4 = this.mCurrentZoomRange;
            l.c(range4);
            Object lower2 = range4.getLower();
            l.c(lower2);
            fFloatValue = ((Number) lower2).floatValue();
        }
        this.mZoomRatioMin = fFloatValue;
        Log.d(TAG, "ZOOM RATIO RANGE [" + fFloatValue + ", " + this.mZoomRatioMax + "]", new Object[0]);
        indexAndZoomRangeFilter();
        initUnitRatioAndZoomIndex();
        initRulerLines();
        initStopPoints();
        stopPointUnitRatios();
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public void draw(AbstractC1571c.a.C0217a c0217a, int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
        l.f(canvas, "canvas");
        drawLineLite(c0217a, i10, canvas, z4, z4 ? this.mLineSelectWidth : isStopPoint(i10) ? this.mLineStopPointWidth : this.mLineWidth);
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public int getCount() {
        Iterator<Integer> it = this.mRulerLines.iterator();
        l.e(it, "iterator(...)");
        int iIntValue = 0;
        while (it.hasNext()) {
            Integer next = it.next();
            l.e(next, "next(...)");
            iIntValue += next.intValue();
        }
        return iIntValue;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public boolean isStopPoint(int index) {
        return this.mZoomStopPoints.contains(index) || index == 0 || index == getCount() - 1;
    }

    @Override // com.android.camera.ui.AbstractC1571c.a
    public float measureGapMm(int index) {
        float f10;
        float f11;
        if (index == 0) {
            return 0.0f;
        }
        float count = getCount() / 2.0f;
        int size = this.mZoomStopPoints.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = this.mZoomStopPoints.keyAt(i10);
            if (this.mZoomStopPoints.get(iKeyAt).getZoomRatio() == 10.0f) {
                count = this.mZoomStopPoints.get(iKeyAt).getZoomIndex();
            }
            if (index <= this.mZoomStopPoints.get(iKeyAt).getZoomIndex()) {
                if (this.mZoomStopPoints.get(iKeyAt).getZoomRatio() <= 1.0f) {
                    return this.mStopLength;
                }
                if (this.mZoomStopPoints.get(iKeyAt).getZoomRatio() <= 2.0f) {
                    f10 = this.mStopLength;
                    f11 = 0.8f;
                } else {
                    if (this.mZoomStopPoints.get(iKeyAt).getZoomRatio() > 5.0f) {
                        if (this.mZoomStopPoints.get(iKeyAt).getZoomRatio() <= 10.0f) {
                            return this.mStopLength * 0.3f;
                        }
                        float f12 = this.mStopLength;
                        return (0.3f * f12) - (((index - count) * (f12 * 0.25f)) / ((getCount() - 1) - count));
                    }
                    f10 = this.mStopLength;
                    f11 = 0.5f;
                }
                return f10 * f11;
            }
        }
        return 0.0f;
    }

    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public void onChangeValue(String value, int action) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public void onPositionSelect(View view, float index, int action, int feedback) {
    }

    public void stopPointUnitRatios() {
        int size = this.mIndexs.size();
        float f10 = 1.0f;
        float f11 = 0.0f;
        for (int i10 = 0; i10 < size; i10++) {
            if (this.mIndexs.get(i10).floatValue() >= 1.0f) {
                if (this.mIndexs.get(i10).floatValue() == 1.0f) {
                    this.mStopPointUnitRatios.add(Float.valueOf(1.0f));
                    f11 = 1.0f;
                } else if (this.mIsSuperMoon && this.mIndexs.get(i10).floatValue() == 5.0f) {
                    f10 = 5.0f;
                } else {
                    initStopPointUnitRatios(f10, i10, 0.0f, f11);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapPositionToValue(F)Ljava/lang/Object; */
    @Override // com.android.camera.fragment.manually.adapter.b, com.android.camera.ui.J
    public String mapPositionToValue(float position) {
        int i10 = 1;
        if (((int) position) == getCount() - 1) {
            return String.valueOf(this.mZoomRatioMax);
        }
        if (position == 0.0f) {
            return String.valueOf(this.mZoomRatioMin);
        }
        float fD = this.mZoomRatioMin;
        int size = this.mZoomStopPoints.size();
        while (true) {
            if (i10 >= size) {
                break;
            }
            int iKeyAt = this.mZoomStopPoints.keyAt(i10);
            int iKeyAt2 = this.mZoomStopPoints.keyAt(i10 - 1);
            if (position < this.mZoomStopPoints.get(iKeyAt).getZoomIndex()) {
                fD = C0542c0.d(position, this.mZoomStopPoints.get(iKeyAt2).getZoomIndex(), (this.mZoomStopPoints.get(iKeyAt).getZoomRatio() - this.mZoomStopPoints.get(iKeyAt2).getZoomRatio()) / (this.mZoomStopPoints.get(iKeyAt).getZoomIndex() - this.mZoomStopPoints.get(iKeyAt2).getZoomIndex()), this.mZoomStopPoints.get(iKeyAt2).getZoomRatio());
                break;
            }
            if (position == this.mZoomStopPoints.get(iKeyAt).getZoomIndex()) {
                fD = this.mZoomStopPoints.get(iKeyAt).getZoomRatio();
            }
            i10++;
        }
        return String.valueOf(fD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: mapValueToPosition(Ljava/lang/Object;)F */
    @Override // com.android.camera.fragment.manually.adapter.b
    public float mapValueToPosition(String zoomStr) {
        l.f(zoomStr, "zoomStr");
        float f10 = Float.parseFloat(zoomStr);
        if (f10 == this.mZoomRatioMax) {
            return getCount() - 1.0f;
        }
        float zoomIndex = 0.0f;
        if (f10 == this.mZoomRatioMin) {
            return 0.0f;
        }
        int size = this.mZoomStopPoints.size();
        for (int i10 = 1; i10 < size; i10++) {
            int iKeyAt = this.mZoomStopPoints.keyAt(i10);
            int iKeyAt2 = this.mZoomStopPoints.keyAt(i10 - 1);
            if (f10 < this.mZoomStopPoints.get(iKeyAt).getZoomRatio()) {
                return (((f10 - this.mZoomStopPoints.get(iKeyAt2).getZoomRatio()) * (this.mZoomStopPoints.get(iKeyAt).getZoomIndex() - this.mZoomStopPoints.get(iKeyAt2).getZoomIndex())) / (this.mZoomStopPoints.get(iKeyAt).getZoomRatio() - this.mZoomStopPoints.get(iKeyAt2).getZoomRatio())) + this.mZoomStopPoints.get(iKeyAt2).getZoomIndex();
            }
            if (f10 == this.mZoomStopPoints.get(iKeyAt).getZoomRatio()) {
                zoomIndex = this.mZoomStopPoints.get(iKeyAt).getZoomIndex();
            }
        }
        return zoomIndex;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.android.camera.ui.AbstractC1571c.InterfaceC0218c
    public void onPositionSelect(View view, float f10, int i10, int i11, int i12) {
        onPositionSelect(view, f10, i10, i11);
    }
}
