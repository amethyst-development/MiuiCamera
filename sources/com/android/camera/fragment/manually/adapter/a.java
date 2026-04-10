package com.android.camera.fragment.manually.adapter;

import A.C0542c0;
import A.C0624s3;
import A.H2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.math.MathUtils;
import b0.A0;
import b0.B0;
import b0.C1311m0;
import b0.F0;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra;
import com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView;
import java.util.LinkedHashMap;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T> extends BaseScaleZoomView.BaseScaleZoomDrawAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f14338a;
    public final com.android.camera.data.data.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14339c;
    public final FragmentCineManuallyExtra d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f14340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<com.android.camera.data.data.d> f14343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14344j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14345k = false;

    public a(Context context, com.android.camera.data.data.c cVar, int i10, FragmentCineManuallyExtra fragmentCineManuallyExtra) {
        this.f14338a = context;
        this.b = cVar;
        this.f14339c = i10;
        this.d = fragmentCineManuallyExtra;
        a4.d.impl().ifPresent(new H2(this, 12));
        c();
        this.mIsShowStrokeArc = C3290b.Q() || C3290b.P();
    }

    public final int a() {
        for (int i10 = 0; i10 < this.f14343i.size(); i10++) {
            if (this.f14340f.equals(this.f14343i.get(i10).f12804p)) {
                return i10;
            }
        }
        return 0;
    }

    public final float b(float f10) {
        return this.mIsVerClockwise ? -f10 : f10;
    }

    public final void c() {
        this.f14343i = this.b.getItems();
        d();
        initStyle(this.f14338a);
        if (164 == this.f14339c) {
            Resources resources = this.f14338a.getResources();
            if (this.f14344j) {
                this.mOutterArcViewHeight = resources.getDimensionPixelSize(R.dimen.bg7);
            } else {
                this.mOutterArcViewHeight = resources.getDimensionPixelSize(R.dimen.bg6);
            }
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bg4);
            this.mOutterRectRadius = dimensionPixelSize;
            this.mOutterRectWidth = dimensionPixelSize * 2;
            int i10 = dimensionPixelSize * dimensionPixelSize;
            int i11 = dimensionPixelSize - this.mOutterArcViewHeight;
            this.mOutterDisplayRadius = (int) Math.sqrt(i10 - (i11 * i11));
            this.mOutterRectTop = 0;
            this.mOutterRectLeft = (C3290b.l() / 2) - this.mOutterRectRadius;
            int iL = C3290b.l() / 2;
            int i12 = this.mOutterRectRadius;
            this.mOutterRectRight = iL + i12;
            this.mOutterRectBottom = this.mOutterRectTop + this.mOutterRectWidth;
            double d = ((double) this.mOutterDisplayRadius) / ((double) (i12 - this.mOutterArcViewHeight));
            this.mOutterTan = d;
            double dAbs = Math.abs(C0542c0.b(d, 3.141592653589793d, 180.0d));
            this.mOutterHalfSweepAngle = dAbs;
            this.mOutterSweepAngle = (float) (dAbs * 2.0d);
            this.mOutterStartAngle = (float) ((90.0d - dAbs) + 180.0d);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.bgu);
            this.mOutterToMiddleGap = dimensionPixelSize2;
            int i13 = this.mOutterRectRadius;
            int i14 = i13 - dimensionPixelSize2;
            this.mMiddleRectRadius = i14;
            this.mMiddleRectWidth = i14 * 2;
            int i15 = i13 - this.mOutterArcViewHeight;
            this.mMiddleDisplayRadius = Math.sqrt((i14 * i14) - (i15 * i15));
            this.mMiddleRectLeft = (C3290b.l() / 2) - this.mMiddleRectRadius;
            this.mMiddleRectRight = (C3290b.l() / 2) + this.mMiddleRectRadius;
            this.mMiddleRectTop = this.mOutterToMiddleGap;
            this.mMiddleRectBottom = r2 + this.mMiddleRectWidth;
            double d10 = this.mMiddleDisplayRadius / ((double) (this.mOutterRectRadius - this.mOutterArcViewHeight));
            this.mMiddleTan = d10;
            double dAbs2 = Math.abs(C0542c0.b(d10, 3.141592653589793d, 180.0d));
            this.mMiddleHalfSweepAngle = dAbs2;
            this.mMiddleSweepAngle = (float) (dAbs2 * 2.0d);
            this.mMiddleStartAngle = (float) ((90.0d - dAbs2) + 180.0d);
            this.mLineWidth = resources.getDimensionPixelSize(R.dimen.dcy);
            this.mLineHeight = resources.getDimensionPixelSize(R.dimen.dcw);
            this.mLineRadius = resources.getDimensionPixelSize(R.dimen.dcx);
            this.mSelectedLineExtra = resources.getDimensionPixelSize(R.dimen.dd2);
            this.mEachUnitAngle = 120.0f / this.mUnitCount;
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.dcw);
            this.mScaleRingWidth = dimensionPixelSize3;
            this.mScaleRingPaint.setStrokeWidth(dimensionPixelSize3);
            this.mScaleLineToScaleValueGap = resources.getDimensionPixelSize(R.dimen.dcz);
            this.mScaleValueTextSize = resources.getDimensionPixelSize(R.dimen.dd1);
            this.mFocusLengthValueSize = resources.getDimensionPixelSize(R.dimen.dcv);
            this.mScaleValueTextColor = Y.d.f10231c.a(R.color.scale_zoom_view_stop_point_line_color, true);
            this.mOutterBgPaint.setColor(Y.d.f10231c.a(R.color.scale_zoom_view_bg_color, true));
            float fL = C3290b.l() / 2;
            this.mScaleLineLeft = fL;
            float f10 = this.mOutterToMiddleGap;
            this.mScaleLineTop = f10;
            this.mScaleLineRight = fL + this.mLineWidth;
            this.mScaleLineBottom = f10 + this.mLineHeight;
            this.mScaleLineRect = new RectF(this.mScaleLineLeft, this.mScaleLineTop, this.mScaleLineRight, this.mScaleLineBottom);
            float f11 = this.mScaleLineLeft;
            float f12 = this.mSelectedLineExtra;
            this.mSelectedLineRect = new RectF(f11 - f12, this.mScaleLineTop - f12, this.mScaleLineRight + f12, this.mScaleLineBottom + f12);
            float f13 = this.mScaleRingWidth / 2;
            this.mMiddleRectF = new RectF(this.mMiddleRectLeft + f13, this.mMiddleRectTop + f13, this.mMiddleRectRight - f13, this.mMiddleRectBottom - f13);
            this.mRotateX = C3290b.l() / 2;
            this.mRotateY = this.mOutterRectRadius;
            this.mDrawArcStartAngle = 270.0f;
            return;
        }
        Resources resources2 = this.f14338a.getResources();
        if (!this.mIsVerType) {
            this.mOutterDisplayRadius = C3290b.l() / 2;
            int dimensionPixelSize4 = this.f14345k ? resources2.getDimensionPixelSize(R.dimen.dcu) : resources2.getDimensionPixelSize(R.dimen.dct);
            this.mOutterArcViewHeight = dimensionPixelSize4;
            int i16 = this.mOutterDisplayRadius;
            int i17 = ((dimensionPixelSize4 * dimensionPixelSize4) + (i16 * i16)) / (dimensionPixelSize4 * 2);
            this.mOutterRectRadius = i17;
            int i18 = i17 * 2;
            this.mOutterRectWidth = i18;
            this.mOutterRectTop = 0;
            int i19 = i16 - i17;
            this.mOutterRectLeft = i19;
            this.mOutterRectRight = i18 - Math.abs(i19);
            this.mOutterRectBottom = this.mOutterRectTop + this.mOutterRectWidth;
            double d11 = ((double) this.mOutterDisplayRadius) / ((double) (this.mOutterRectRadius - this.mOutterArcViewHeight));
            this.mOutterTan = d11;
            double dAbs3 = Math.abs(C0542c0.b(d11, 3.141592653589793d, 180.0d));
            this.mOutterHalfSweepAngle = dAbs3;
            this.mOutterSweepAngle = (float) (dAbs3 * 2.0d);
            this.mOutterStartAngle = (float) ((90.0d - dAbs3) + 180.0d);
            int dimensionPixelSize5 = resources2.getDimensionPixelSize(R.dimen.dcs);
            this.mOutterToMiddleGap = dimensionPixelSize5;
            int i20 = this.mOutterRectRadius;
            int i21 = i20 - dimensionPixelSize5;
            this.mMiddleRectRadius = i21;
            this.mMiddleRectWidth = i21 * 2;
            int i22 = i20 - this.mOutterArcViewHeight;
            this.mMiddleDisplayRadius = Math.sqrt((i21 * i21) - (i22 * i22));
            float f14 = this.mOutterDisplayRadius - this.mMiddleRectRadius;
            this.mMiddleRectLeft = f14;
            this.mMiddleRectRight = r2 + r3;
            this.mMiddleRectTop = this.mOutterToMiddleGap;
            this.mMiddleRectBottom = Math.abs(f14) + this.mMiddleRectWidth;
            double d12 = this.mMiddleDisplayRadius / ((double) (this.mOutterRectRadius - this.mOutterArcViewHeight));
            this.mMiddleTan = d12;
            double dAbs4 = Math.abs(C0542c0.b(d12, 3.141592653589793d, 180.0d));
            this.mMiddleHalfSweepAngle = dAbs4;
            this.mMiddleSweepAngle = (float) (dAbs4 * 2.0d);
            this.mMiddleStartAngle = (float) ((90.0d - dAbs4) + 180.0d);
            this.mLineWidth = resources2.getDimensionPixelSize(R.dimen.dcy);
            this.mLineHeight = resources2.getDimensionPixelSize(R.dimen.dcw);
            this.mLineRadius = resources2.getDimensionPixelSize(R.dimen.dcx);
            this.mSelectedLineExtra = resources2.getDimensionPixelSize(R.dimen.dd2);
            this.mEachUnitAngle = 120.0f / this.mUnitCount;
            int dimensionPixelSize6 = resources2.getDimensionPixelSize(R.dimen.dcw);
            this.mScaleRingWidth = dimensionPixelSize6;
            this.mScaleRingPaint.setStrokeWidth(dimensionPixelSize6);
            this.mScaleLineToScaleValueGap = resources2.getDimensionPixelSize(R.dimen.dcz);
            this.mScaleLineToFocusLengthGap = resources2.getDimensionPixelSize(R.dimen.dd5);
            this.mScaleValueTextSize = resources2.getDimensionPixelSize(R.dimen.dd1);
            this.mFocusLengthValueSize = resources2.getDimensionPixelSize(R.dimen.dcv);
            this.mScaleValueTextColor = Y.d.f10231c.a(R.color.scale_zoom_view_stop_point_line_color, true);
            float fAbs = this.mOutterRectRadius - Math.abs(this.mOutterRectLeft);
            this.mScaleLineLeft = fAbs;
            float f15 = this.mOutterToMiddleGap;
            this.mScaleLineTop = f15;
            this.mScaleLineRight = fAbs + this.mLineWidth;
            this.mScaleLineBottom = f15 + this.mLineHeight;
            this.mScaleLineRect = new RectF(this.mScaleLineLeft, this.mScaleLineTop, this.mScaleLineRight, this.mScaleLineBottom);
            float f16 = this.mScaleLineLeft;
            float f17 = this.mSelectedLineExtra;
            this.mSelectedLineRect = new RectF(f16 - f17, this.mScaleLineTop - f17, this.mScaleLineRight + f17, this.mScaleLineBottom + f17);
            float f18 = this.mOutterRectLeft;
            float f19 = this.mOutterRectTop;
            float f20 = this.mScaleStrokeWidth;
            this.mStrokeArcLineRect = new RectF(f18, f19 + f20, this.mOutterRectRight, this.mOutterRectBottom + f20);
            float f21 = this.mScaleRingWidth / 2;
            this.mMiddleRectF = new RectF(this.mMiddleRectLeft + f21, this.mMiddleRectTop + f21, this.mMiddleRectRight - f21, this.mMiddleRectBottom - f21);
            this.mOutterBgPaint.setColor(Y.d.f10231c.a(R.color.scale_zoom_view_bg_color, true));
            this.mRotateX = C3290b.l() / 2;
            this.mRotateY = this.mOutterRectRadius;
            this.mDrawArcStartAngle = 270.0f;
            return;
        }
        this.mOutterDisplayRadius = resources2.getDimensionPixelSize(R.dimen.d63) / 2;
        int dimensionPixelSize7 = resources2.getDimensionPixelSize(R.dimen.d64);
        this.mOutterArcViewHeight = dimensionPixelSize7;
        int i23 = this.mOutterDisplayRadius;
        int i24 = ((dimensionPixelSize7 * dimensionPixelSize7) + (i23 * i23)) / (dimensionPixelSize7 * 2);
        this.mOutterRectRadius = i24;
        int i25 = i24 * 2;
        this.mOutterRectWidth = i25;
        int i26 = i23 - i24;
        this.mOutterRectTop = i26;
        this.mOutterRectLeft = dimensionPixelSize7 - i25;
        this.mOutterRectRight = dimensionPixelSize7;
        this.mOutterRectBottom = i25 + i26;
        double d13 = ((double) i23) / ((double) (i24 - dimensionPixelSize7));
        this.mOutterTan = d13;
        double dAbs5 = Math.abs(C0542c0.b(d13, 3.141592653589793d, 180.0d));
        this.mOutterHalfSweepAngle = dAbs5;
        this.mOutterSweepAngle = (float) (dAbs5 * 2.0d);
        this.mOutterStartAngle = (float) ((90.0d - dAbs5) + 270.0d);
        int dimensionPixelSize8 = resources2.getDimensionPixelSize(R.dimen.dcs);
        this.mOutterToMiddleGap = dimensionPixelSize8;
        int i27 = this.mOutterRectRadius;
        int i28 = i27 - dimensionPixelSize8;
        this.mMiddleRectRadius = i28;
        this.mMiddleRectWidth = i28 * 2;
        int i29 = i27 - this.mOutterArcViewHeight;
        double dSqrt = Math.sqrt((i28 * i28) - (i29 * i29));
        this.mMiddleDisplayRadius = dSqrt;
        int i30 = this.mOutterArcViewHeight;
        int i31 = this.mOutterToMiddleGap;
        int i32 = i30 - i31;
        int i33 = this.mMiddleRectWidth;
        this.mMiddleRectLeft = i32 - i33;
        float f22 = this.mOutterRectTop + i31;
        this.mMiddleRectTop = f22;
        this.mMiddleRectRight = i32;
        this.mMiddleRectBottom = f22 + i33;
        double d14 = dSqrt / ((double) (this.mOutterRectRadius - i30));
        this.mMiddleTan = d14;
        double dAbs6 = Math.abs(C0542c0.b(d14, 3.141592653589793d, 180.0d));
        this.mMiddleHalfSweepAngle = dAbs6;
        this.mMiddleSweepAngle = (float) (dAbs6 * 2.0d);
        this.mMiddleStartAngle = (float) ((90.0d - dAbs6) + 270.0d);
        this.mLineWidth = resources2.getDimensionPixelSize(R.dimen.dcy);
        this.mLineHeight = resources2.getDimensionPixelSize(R.dimen.dcw);
        this.mLineRadius = resources2.getDimensionPixelSize(R.dimen.dcx);
        this.mSelectedLineExtra = resources2.getDimensionPixelSize(R.dimen.dd2);
        this.mEachUnitAngle = 120.0f / this.mUnitCount;
        int dimensionPixelSize9 = resources2.getDimensionPixelSize(R.dimen.dcw);
        this.mScaleRingWidth = dimensionPixelSize9;
        this.mScaleRingPaint.setStrokeWidth(dimensionPixelSize9);
        this.mScaleLineToScaleValueGap = resources2.getDimensionPixelSize(R.dimen.dcz);
        this.mScaleLineToFocusLengthGap = resources2.getDimensionPixelSize(R.dimen.dd5);
        this.mFocusLengthHeight = resources2.getDimensionPixelSize(R.dimen.dd0);
        this.mScaleValueTextSize = resources2.getDimensionPixelSize(R.dimen.dd1);
        this.mFocusLengthValueSize = resources2.getDimensionPixelSize(R.dimen.dcv);
        this.mScaleValueTextColor = Y.d.f10231c.a(R.color.scale_zoom_view_stop_point_line_color, true);
        this.mFocusLengthValuePaint.setTextSize(this.mFocusLengthValueSize);
        this.mFocusLengthValuePaint.setColor(Y.d.f10231c.a(R.color.scale_zoom_view_focus_length_value_color, true));
        float f23 = this.mMiddleRectRight;
        this.mScaleLineLeft = f23 - this.mLineHeight;
        float f24 = this.mOutterDisplayRadius;
        float f25 = this.mLineWidth / 2.0f;
        this.mScaleLineTop = f24 - f25;
        this.mScaleLineRight = f23;
        this.mScaleLineBottom = f25 + f24;
        this.mScaleLineRect = new RectF(this.mScaleLineLeft, this.mScaleLineTop, this.mScaleLineRight, this.mScaleLineBottom);
        float f26 = this.mScaleLineLeft;
        float f27 = this.mSelectedLineExtra;
        this.mSelectedLineRect = new RectF(f26 - f27, this.mScaleLineTop - f27, this.mScaleLineRight + f27, this.mScaleLineBottom + f27);
        float f28 = this.mScaleRingWidth / 2;
        this.mMiddleRectF = new RectF(this.mMiddleRectLeft + f28, this.mMiddleRectTop + f28, this.mMiddleRectRight - f28, this.mMiddleRectBottom - f28);
        this.mRotateX = this.mOutterArcViewHeight - this.mOutterRectRadius;
        this.mRotateY = this.mOutterDisplayRadius;
        this.mDrawArcStartAngle = 0.0f;
    }

    public abstract void d();

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final void draw(Canvas canvas, Context context) {
        if (this.f14339c == 164) {
            canvas.save();
            canvas.drawArc(new RectF(this.mOutterRectLeft, this.mOutterRectTop, this.mOutterRectRight, this.mOutterRectBottom), this.mOutterStartAngle, this.mOutterSweepAngle, true, this.mOutterBgPaint);
            canvas.restore();
        }
        super.draw(canvas, context);
    }

    public abstract String e(float f10);

    public void f(float f10, int i10) {
        this.mRotateAngle = f10;
        this.e = f10;
        int i11 = this.f14342h;
        String strE = e(f10);
        int i12 = this.f14342h;
        boolean zEquals = strE.equals(this.f14340f);
        com.android.camera.data.data.c cVar = this.b;
        if (!zEquals) {
            cVar.setComponentValue(this.f14339c, strE);
            this.d.onManuallyDataChanged(this.b, this.f14340f, strE, false, this.f14339c, i10);
            g(i11, i12);
        }
        if (i10 == 1) {
            String str = cVar instanceof A0 ? "exposureTime" : cVar instanceof B0 ? "exposureValue" : cVar instanceof C1311m0 ? "variable_aperture" : cVar instanceof F0 ? "iso" : null;
            if (!TextUtils.isEmpty(str)) {
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_common";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new H4.f(str, strE, 1));
                iVar.d();
            }
        }
        this.f14340f = strE;
    }

    public final void g(int i10, int i11) {
        if (i10 == i11 || Z3.a.h()) {
            return;
        }
        C0624s3.a().j(8);
        if (isStopPoint(i11)) {
            C1439d.f().w();
        } else {
            C1439d.f().h();
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getCurrentAngle() {
        return this.e;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public Drawable getDrawable(int i10) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public Rect getDrawableDestRect(int i10) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public Rect getDrawableSrcRect(int i10) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public Bitmap getDrawableView(int i10) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final String getFocusLengthTextView(int i10) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoForceIgnore
    public final float getInitAngle() {
        return 0.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getItemAngle(int i10) {
        return i10 == 0 ? b(getRotateAngle()) : 1 == i10 ? b(20.0f) : b(this.f14341g);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public int getItemCount() {
        List<com.android.camera.data.data.d> list = this.f14343i;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public int getItemType(int i10) {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getMinRotateAngle() {
        return -120.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoForceIgnore
    public final float getNextAngle(boolean z4) {
        int i10 = this.f14342h;
        int i11 = z4 ? i10 + 1 : i10 - 1;
        return z4 ? this.e - Math.abs(getItemAngle(i11)) : this.e + Math.abs(getItemAngle(i11));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final int getOutterRectRadius() {
        return this.mOutterRectRadius;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float[] getPositionXY() {
        return new float[]{this.mRotateX, this.mRotateY};
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float getRotateAngle() {
        if (this.f14342h == 0) {
            this.e = 0.0f;
        } else {
            this.e = -(((r0 - 1) * this.f14341g) + 20.0f);
        }
        return this.e;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoForceIgnore
    public final int[] getScaleLineViewCirclePoint() {
        return new int[]{this.mOutterDisplayRadius, this.mOutterRectRadius};
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoForceIgnore
    public final int getScaleLineViewRadius() {
        return this.mMiddleRectRadius;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public String getScaleTextValue(int i10) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getScaleViewDispalyWidth() {
        return ((float) this.mMiddleDisplayRadius) * 2.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getScaleViewSweepAngle() {
        return this.mMiddleSweepAngle;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public float[] getTranslate(int i10) {
        return new float[]{0.0f, 0.0f};
    }

    @JacocoForceIgnore
    public final boolean h(int i10) {
        return i10 >= 0 && i10 < getItemCount();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final void init(Context context) {
        this.f14338a = context;
        c();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoForceIgnore
    public final void isLandScape(boolean z4) {
        this.f14344j = z4;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public boolean isMajorTickMarkSelected(float f10, int i10) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoForceIgnore
    public final String mapAngleToValue(float f10) {
        return e(f10);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoForceIgnore
    public final float mapValueToAngle(String str) {
        return 0.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public void onCustomWheelScroll(boolean z4) {
        int iA = a();
        int iClamp = MathUtils.clamp(z4 ? iA + 1 : iA - 1, 0, getItemCount() - 1);
        String str = this.f14343i.get(iClamp).f12804p;
        if (!str.equals(this.f14340f)) {
            this.b.setComponentValue(this.f14339c, str);
            this.d.onManuallyDataChanged(this.b, this.f14340f, str, false, this.f14339c, 8);
            g(iA, iClamp);
        }
        this.f14340f = str;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoForceIgnore
    public final void onPositionSelect(float f10, int i10, int i11) {
        if (f10 < getMinRotateAngle()) {
            f10 = getMinRotateAngle();
        }
        if (f10 > 0.0f) {
            f10 = 0.0f;
        }
        f(f10, i10);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoForceIgnore
    public final void setEnable(boolean z4) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final void setIsSpeedDown(boolean z4, boolean z7) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final void setIsSpeedUp(boolean z4) {
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoForceIgnore
    public final void updateAngleSelect(float f10) {
    }
}
