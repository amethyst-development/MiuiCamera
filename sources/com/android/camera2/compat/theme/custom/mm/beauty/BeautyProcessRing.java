package com.android.camera2.compat.theme.custom.mm.beauty;

import A.InterfaceC0659z3;
import Y.d;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.ui.L;

/* JADX INFO: loaded from: classes2.dex */
public class BeautyProcessRing extends L implements InterfaceC0659z3 {
    public static int NONE = -1;
    public static int NORMAL = 0;
    public static int NO_SELECTION = 2;
    public static int PAIR = 1;
    private boolean isInit;
    private Paint mBackgroundPaint;
    private String mItemTag;
    private int mPairSecondProgress;
    private Paint mProcessPaint;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BeautyProcessRing(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        this.mArcRectF = new RectF();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.bc7);
        this.mOffset = dimensionPixelSize;
        Paint paint = new Paint();
        this.mProcessPaint = paint;
        paint.setAntiAlias(true);
        float f10 = dimensionPixelSize;
        this.mProcessPaint.setStrokeWidth(f10);
        this.mProcessPaint.setStyle(Paint.Style.STROKE);
        this.mProcessPaint.setColor(d.f10231c.a(R.color.beauty_process_mm, true));
        Paint paint2 = new Paint();
        this.mBackgroundPaint = paint2;
        paint2.setAntiAlias(true);
        this.mBackgroundPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mBackgroundPaint.setStrokeWidth(f10);
        this.mBackgroundPaint.setColor(d.f10231c.a(R.color.beauty_func_back_mm, true));
    }

    @Override // A.InterfaceC0659z3
    public String getItemTag() {
        return this.mItemTag;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.android.camera.ui.L, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.isInit) {
            this.isInit = false;
        }
        int iRound = Math.round((this.mProgress / 100.0f) * 360.0f);
        RectF rectF = this.mArcRectF;
        int i10 = this.mOffset;
        rectF.set(i10, i10, this.mWidth - i10, this.mHeight - i10);
        Integer num = (Integer) getTag();
        if (num == null) {
            return;
        }
        if (num.intValue() == NONE) {
            canvas.drawArc(this.mArcRectF, 0.0f, 360.0f, true, this.mBackgroundPaint);
            return;
        }
        if (num.intValue() == NO_SELECTION) {
            canvas.drawArc(this.mArcRectF, 0.0f, 360.0f, false, this.mProcessPaint);
            canvas.drawArc(this.mArcRectF, 0.0f, 360.0f, true, this.mBackgroundPaint);
        } else if (num.intValue() == NORMAL) {
            canvas.drawArc(this.mArcRectF, 0.0f, 360.0f, true, this.mBackgroundPaint);
            canvas.drawArc(this.mArcRectF, -90.0f, iRound, false, this.mProcessPaint);
        } else if (num.intValue() == PAIR) {
            canvas.drawArc(this.mArcRectF, 0.0f, 360.0f, true, this.mBackgroundPaint);
            canvas.drawArc(this.mArcRectF, -180.0f, iRound / 2.0f, false, this.mProcessPaint);
            canvas.drawArc(this.mArcRectF, 0.0f, Math.round((this.mPairSecondProgress / 100.0f) * 360.0f) / 2.0f, false, this.mProcessPaint);
        }
    }

    public void onPairSecondProcessChanged(int i10) {
        this.mPairSecondProgress = i10;
    }

    @Override // A.InterfaceC0659z3
    public void onProcessChanged(int i10) {
        setProgress(i10);
    }

    public void setColor(int i10) {
        this.mProcessPaint.setColor(d.f10231c.a(i10, false));
        postInvalidate();
    }

    public void setItemTag(String str) {
        this.mItemTag = str;
    }

    @Override // com.android.camera.ui.L
    public void setProgress(@IntRange(from = 0, to = 100) int i10) {
        this.mProgress = i10;
        invalidate();
    }

    @Override // A.InterfaceC0659z3
    public void updateProcessColor(int i10) {
        this.mBackgroundPaint.setColor(i10);
        invalidate();
    }

    public BeautyProcessRing(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public BeautyProcessRing(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(context);
    }
}
