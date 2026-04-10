package Y1;

import A.C0542c0;
import android.content.Context;
import android.graphics.Canvas;
import com.android.camera.R;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera2.compat.theme.custom.mm.beauty.ExtraSliderBeautyLevelAdapterMM;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends ExtraSliderBeautyLevelAdapterMM {
    public final void d(Canvas canvas, float f10, float f11, int i10, AbstractC1571c.a.C0217a c0217a) {
        if (isFlagPosition(i10)) {
            if (c0217a != null) {
                float f12 = c0217a.f16840i;
                if (f12 > 0.0f && Math.abs(f12 - c0217a.f16839h) <= f10 / 2.0f) {
                    return;
                }
            }
            if (this.mLayoutType == AbstractC1571c.b.f16843a) {
                float f13 = f11 - this.mPointLineGap;
                float f14 = this.mPointRadius;
                canvas.drawCircle(0.0f, f13 - f14, (this.mStrokeWidth / 2.0f) + f14, this.mStrokePaint);
                float f15 = f11 - this.mPointLineGap;
                float f16 = this.mPointRadius;
                canvas.drawCircle(0.0f, f15 - f16, f16, this.mPointPaint);
                return;
            }
            float f17 = -f11;
            float f18 = this.mPointLineGap + f17;
            float f19 = this.mPointRadius;
            canvas.drawCircle(f18 + f19, 0.0f, (this.mStrokeWidth / 2.0f) + f19, this.mStrokePaint);
            float f20 = f17 + this.mPointLineGap;
            float f21 = this.mPointRadius;
            canvas.drawCircle(f20 + f21, 0.0f, f21, this.mPointPaint);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.ExtraSliderBeautyLevelAdapterMM, com.android.camera.ui.AbstractC1571c.a
    public final void draw(AbstractC1571c.a.C0217a c0217a, int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
        float f11;
        float f12;
        float f13;
        this.mViewCurrentState = i11;
        if (i11 == 0) {
            this.mCurrentLineSelectHalfHeight = this.mLineSelectHalfHeight;
            this.mCurrentLineHalfHeight = this.mLineHalfHeight;
        } else if (i11 == 1) {
            float f14 = this.mLineSelectHalfHeight;
            this.mCurrentLineSelectHalfHeight = C0542c0.d(this.mLineSelectMovingHalfHeight, f14, f10, f14);
            this.mCurrentLineHalfHeight = this.mLineHalfHeight;
        } else if (i11 == 2) {
            float f15 = this.mLineSelectHalfHeight;
            this.mCurrentLineSelectHalfHeight = C0542c0.d(this.mLineSelectMovingHalfHeight, f15, f10, f15);
            float f16 = this.mLineHalfHeight;
            this.mCurrentLineHalfHeight = C0542c0.d(this.mLineMovingHalfHeight, f16, f10, f16);
        }
        float f17 = this.mCurrentLineHalfHeight * 2.0f;
        this.mCurrentLineHalfHeight -= (((getCount() / 2) - Math.abs(i10 - (getCount() / 2))) / 2.0f) * this.mContext.getResources().getDimensionPixelSize(R.dimen.dhj);
        if (z4) {
            drawText(canvas, true, this.mCurrentValue);
            f11 = this.mLineSelectWidth;
        } else {
            f11 = isStopPoint(i10) ? this.mLineStopPointWidth : this.mLineWidth;
        }
        float f18 = this.mCurrentLineSelectHalfHeight;
        float f19 = (-f18) * 2.0f * 0.65f;
        float f20 = f18 * 2.0f * 0.35f;
        float f21 = this.mCurrentLineHalfHeight * 2.0f;
        if (i10 <= getCount() / 2) {
            float f22 = f20 - f17;
            f13 = f22;
            f12 = f21 + f22;
        } else {
            f12 = f17 + f19;
            f13 = f12 - f21;
        }
        AbstractC1571c.b bVar = AbstractC1571c.b.f16843a;
        if (z4) {
            if (this.mLayoutType == bVar) {
                canvas.save();
                float f23 = (-f11) / 2.0f;
                float f24 = this.mStrokeWidth / 2.0f;
                float f25 = f11 / 2.0f;
                canvas.drawRect(f23 - f24, f19 - f24, f24 + f25, f24 + f20, this.mStrokePaint);
                canvas.drawRect(f23, f19, f25, f20, this.mSelectPaint);
                canvas.restore();
                return;
            }
            canvas.save();
            float f26 = -f20;
            float f27 = this.mStrokeWidth / 2.0f;
            float f28 = (-f11) / 2.0f;
            float f29 = -f19;
            float f30 = f11 / 2.0f;
            canvas.drawRect(f26 - f27, f28 - f27, f27 + f29, f27 + f30, this.mStrokePaint);
            canvas.drawRect(f26, f28, f29, f30, this.mSelectPaint);
            canvas.restore();
            return;
        }
        if (isStopPoint(i10)) {
            if (this.mLayoutType != bVar) {
                float f31 = -f12;
                float f32 = this.mStrokeWidth / 2.0f;
                float f33 = (-f11) / 2.0f;
                float f34 = -f13;
                float f35 = f11 / 2.0f;
                canvas.drawRect(f31 - f32, f33 - f32, f32 + f34, f32 + f35, this.mStrokePaint);
                canvas.drawRect(f31, f33, f34, f35, this.mStopPointPaint);
            } else {
                float f36 = (-f11) / 2.0f;
                float f37 = this.mStrokeWidth / 2.0f;
                float f38 = f11 / 2.0f;
                canvas.drawRect(f36 - f37, f13 - f37, f37 + f38, f37 + f12, this.mStrokePaint);
                canvas.drawRect(f36, f13, f38, f12, this.mStopPointPaint);
            }
            d(canvas, f11, f13, i10, c0217a);
            return;
        }
        if (this.mLayoutType != bVar) {
            float f39 = -f12;
            float f40 = this.mStrokeWidth / 2.0f;
            float f41 = (-f11) / 2.0f;
            float f42 = -f13;
            float f43 = f11 / 2.0f;
            canvas.drawRect(f39 - f40, f41 - f40, f40 + f42, f40 + f43, this.mStrokePaint);
            canvas.drawRect(f39, f41, f42, f43, this.mNormalPaint);
        } else {
            float f44 = (-f11) / 2.0f;
            float f45 = this.mStrokeWidth / 2.0f;
            float f46 = f11 / 2.0f;
            canvas.drawRect(f44 - f45, f13 - f45, f45 + f46, f45 + f12, this.mStrokePaint);
            canvas.drawRect(f44, f13, f46, f12, this.mNormalPaint);
        }
        d(canvas, f11, f13, i10, c0217a);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.beauty.ExtraSliderBeautyLevelAdapterMM, com.android.camera.ui.AbstractC1571c.a
    public final void initStyle(Context context) {
        super.initStyle(context);
        this.mLineHalfHeight = context.getResources().getDimension(R.dimen.dhi) / 2.0f;
    }
}
