package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;

/* JADX INFO: loaded from: classes2.dex */
public class ColorImageView extends LottieAnimationView implements I {
    private boolean isNeedTransparent;
    private int mColor;
    private InterfaceC1594z mExtraCallback;
    private GestureDetector mGestureDetector;
    private Paint mPaint;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ColorImageView(Context context) {
        super(context);
        this.isNeedTransparent = true;
        init();
    }

    private void init() {
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.mPaint.setColor(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        InterfaceC1594z interfaceC1594z;
        if (this.mGestureDetector == null || (interfaceC1594z = this.mExtraCallback) == null) {
            zOnTouchEvent = false;
        } else {
            FragmentBottomPopupTips.c cVar = (FragmentBottomPopupTips.c) interfaceC1594z;
            if (FragmentBottomPopupTips.this.Td(cVar.f13774a)) {
                zOnTouchEvent = this.mGestureDetector.onTouchEvent(motionEvent);
                if (zOnTouchEvent) {
                    FragmentBottomPopupTips.c cVar2 = (FragmentBottomPopupTips.c) this.mExtraCallback;
                    if (!cVar2.f13774a.f27387o) {
                        FragmentBottomPopupTips fragmentBottomPopupTips = FragmentBottomPopupTips.this;
                        fragmentBottomPopupTips.Lg();
                        fragmentBottomPopupTips.q9();
                    }
                }
                if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                    ((H1.b) ((FragmentBottomPopupTips.c) this.mExtraCallback).b).onFling(null, motionEvent, 0.0f, 0.0f);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent) || zOnTouchEvent;
    }

    public int getColor() {
        return this.mColor;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.isNeedTransparent && this.mColor == 0) {
            super.onDraw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        super.onDraw(canvas);
        canvas.drawPaint(this.mPaint);
        canvas.restoreToCount(iSaveLayer);
    }

    public void setColor(@ColorInt int i10) {
        this.mColor = i10;
        this.mPaint.setColor(i10);
    }

    public void setColorAndRefresh(@ColorInt int i10) {
        setColor(i10);
        invalidate();
    }

    @Override // com.android.camera.ui.I
    public void setGestureDetector(GestureDetector gestureDetector, InterfaceC1594z interfaceC1594z) {
        this.mGestureDetector = gestureDetector;
        this.mExtraCallback = interfaceC1594z;
    }

    @JacocoIgnore(ignore = false, key = "isLevelBeautyVersion", type = 2)
    public void setIsNeedTransparent(boolean z4, boolean z7) {
        this.isNeedTransparent = z4;
        if (z7) {
            invalidate();
        }
    }

    public ColorImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isNeedTransparent = true;
        init();
    }

    @JacocoForceIgnore
    public ColorImageView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.isNeedTransparent = true;
        init();
    }
}
