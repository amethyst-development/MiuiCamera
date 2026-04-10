package com.android.camera2.compat.theme.custom.mm.zoom;

import Y.d;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleZoomMaskCoverView extends View {
    protected boolean isSupportCineMaster;
    protected boolean isSupportCineMasterManually;
    protected int mArcViewHeight;
    protected int mDisplayRadius;
    protected int mDisplayWidth;
    protected double mHalfSweepAngle;
    protected boolean mIsLandScape;
    protected boolean mIsShowPortraitVirtual;
    protected boolean mIsSupportedCinemaster;
    protected boolean mIsSupportedEqualRatio;
    protected boolean mIsSupportedScaleZoomView;
    protected boolean mIsVertical;
    protected LinearGradient mLinearGradient;
    protected int mMiShotScaleZoomViewWidth;
    protected Paint mPaint;
    protected Path mPath;
    protected int mRectBottom;
    protected int mRectLeft;
    protected int mRectWidth;
    protected int mRrectRadius;
    protected float mStartAngle;
    protected float mSweepAngle;
    protected double mTan;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ScaleZoomMaskCoverView(Context context) {
        this(context, null, -1, -1);
    }

    private void init() {
        this.mPath = new Path();
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mLinearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, getContext().getResources().getDimensionPixelSize(R.dimen.e23), Color.parseColor("#00000000"), Color.parseColor("#66000000"), Shader.TileMode.CLAMP);
        this.mMiShotScaleZoomViewWidth = getResources().getDimensionPixelSize(R.dimen.bh3);
    }

    public void isLandScape(boolean z4) {
        this.mIsLandScape = z4;
    }

    public void isShowPortraitVirtual(boolean z4) {
        this.mIsShowPortraitVirtual = z4;
    }

    public void isSupportedCineMaster(boolean z4) {
        this.mIsSupportedCinemaster = z4;
    }

    public void isSupportedEqualRaito(boolean z4) {
        this.mIsSupportedEqualRatio = z4;
    }

    public void isSupportedZoomScaleView(boolean z4) {
        this.mIsSupportedScaleZoomView = z4;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPaint.reset();
        if (this.mIsShowPortraitVirtual) {
            this.mPaint.setShader(this.mLinearGradient);
        } else {
            this.mPaint.setColor(d.f10231c.a(R.color.scale_zoom_view_bg_color, true));
        }
    }

    public void setVertical(boolean z4) {
        this.mIsVertical = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ScaleZoomMaskCoverView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1, -1);
    }

    public ScaleZoomMaskCoverView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public ScaleZoomMaskCoverView(Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.isSupportCineMaster = false;
        this.isSupportCineMasterManually = false;
        init();
    }
}
