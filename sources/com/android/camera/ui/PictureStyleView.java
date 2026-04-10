package com.android.camera.ui;

import A.C0628t2;
import V3.e1;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.fragment.manually.FragmentManualPictureStyle;
import java.util.ArrayList;
import java.util.List;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class PictureStyleView extends View {
    protected int mBackgroundColor;
    private int mBigRadius;
    protected com.android.camera.data.data.c mComponentData;
    protected int mCurrentPointIndex;
    protected Paint mDrawBackgroundPaint;
    private int mInnerHeight;
    protected int mInnerMarginHorizontal;
    private int mInnerMarginVertical;
    private boolean mIsRLT;
    protected int mMiniSmallColor;
    protected int mMiniSmallRadius;
    private a mPictureStyleListener;
    protected int mPointCount;
    protected List<Float> mPointsXList;
    protected float mPointsY;
    private int mSmallColor;
    private int mSmallRadius;

    public interface a {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PictureStyleView(Context context) {
        this(context, null);
    }

    private void getCurrentIndex() {
        String componentValue = this.mComponentData.getComponentValue(160);
        List<com.android.camera.data.data.d> items = this.mComponentData.getItems();
        int i10 = 0;
        while (i10 < items.size()) {
            if (items.get(i10).f12804p.equals(componentValue)) {
                if (this.mIsRLT) {
                    i10 = (this.mPointCount - 1) - i10;
                }
                this.mCurrentPointIndex = i10;
                return;
            }
            i10++;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mComponentData == null || this.mPointsXList.size() == 0 || this.mPointsXList.size() != this.mPointCount) {
            return;
        }
        this.mDrawBackgroundPaint.setColor(this.mBackgroundColor);
        canvas.drawRoundRect(this.mInnerMarginHorizontal, this.mInnerMarginVertical, getWidth() - this.mInnerMarginHorizontal, this.mInnerMarginVertical + this.mInnerHeight, 90.0f, 90.0f, this.mDrawBackgroundPaint);
        for (int i10 = 0; i10 < this.mPointCount; i10++) {
            if (i10 == this.mCurrentPointIndex) {
                this.mDrawBackgroundPaint.setColor(com.android.camera.data.data.o.x());
                canvas.drawCircle(this.mPointsXList.get(i10).floatValue(), this.mPointsY, this.mBigRadius, this.mDrawBackgroundPaint);
                this.mDrawBackgroundPaint.setColor(this.mSmallColor);
                canvas.drawCircle(this.mPointsXList.get(i10).floatValue(), this.mPointsY, this.mSmallRadius, this.mDrawBackgroundPaint);
            } else {
                this.mDrawBackgroundPaint.setColor(this.mMiniSmallColor);
                canvas.drawCircle(this.mPointsXList.get(i10).floatValue(), this.mPointsY, this.mMiniSmallRadius, this.mDrawBackgroundPaint);
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setScrollable(true);
        if (isEnabled() && this.mCurrentPointIndex > 0) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        }
        if (isEnabled() && this.mCurrentPointIndex < this.mPointCount - 1) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, 0.0f, this.mPointCount, this.mCurrentPointIndex));
    }

    @Override // android.view.View
    public void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        this.mPointsY = getHeight() / 2;
        if (this.mComponentData == null || this.mPointCount <= 0) {
            return;
        }
        float width = ((getWidth() - this.mInnerHeight) - (this.mInnerMarginHorizontal * 2)) / (this.mPointCount - 1);
        this.mPointsXList.clear();
        for (int i14 = 0; i14 < this.mPointCount; i14++) {
            this.mPointsXList.add(Float.valueOf((i14 * width) + (this.mInnerHeight / 2) + this.mInnerMarginHorizontal));
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        int i10;
        a aVar2;
        if (this.mPointsXList.size() != 0 && this.mPointsXList.size() == this.mPointCount && (aVar = this.mPictureStyleListener) != null && ((FragmentManualPictureStyle) aVar).isEnableClick() && !Z3.a.b()) {
            int action = motionEvent.getAction();
            int i11 = 0;
            if (action != 0 && action != 1 && action != 2) {
                return false;
            }
            float f10 = 2.14748365E9f;
            int i12 = 0;
            while (true) {
                i10 = this.mPointCount;
                if (i11 >= i10) {
                    break;
                }
                float fAbs = Math.abs(motionEvent.getX() - this.mPointsXList.get(i11).floatValue());
                if (fAbs < f10) {
                    i12 = i11;
                    f10 = fAbs;
                }
                i11++;
            }
            if (i12 != this.mCurrentPointIndex) {
                this.mCurrentPointIndex = i12;
                a aVar3 = this.mPictureStyleListener;
                if (aVar3 != null) {
                    if (this.mIsRLT) {
                        i12 = (i10 - 1) - i12;
                    }
                    ((FragmentManualPictureStyle) aVar3).Ac(i12);
                }
                invalidate();
            }
            if (motionEvent.getAction() == 1 && (aVar2 = this.mPictureStyleListener) != null) {
                ((FragmentManualPictureStyle) aVar2).getClass();
                e1 e1VarA = e1.a();
                if (e1VarA != null) {
                    e1VarA.updateConfigItem(180);
                }
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (!isEnabled()) {
            return false;
        }
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        if (i10 == 8192) {
            this.mCurrentPointIndex--;
        } else if (i10 == 4096) {
            this.mCurrentPointIndex++;
        }
        int i11 = this.mCurrentPointIndex;
        int i12 = this.mPointCount;
        if (i11 > i12 - 1) {
            this.mCurrentPointIndex = i12 - 1;
        }
        if (this.mCurrentPointIndex < 0) {
            this.mCurrentPointIndex = 0;
        }
        a aVar = this.mPictureStyleListener;
        if (aVar != null) {
            ((FragmentManualPictureStyle) aVar).Ac(this.mIsRLT ? (i12 - 1) - this.mCurrentPointIndex : this.mCurrentPointIndex);
        }
        invalidate();
        return true;
    }

    public void setData(com.android.camera.data.data.c cVar) {
        this.mComponentData = cVar;
        this.mPointCount = cVar.getItems().size();
        getCurrentIndex();
        requestLayout();
        if (C0628t2.f402f.d) {
            setClickable(true);
        }
    }

    public void setPictureStyleListener(a aVar) {
        this.mPictureStyleListener = aVar;
    }

    public void updateBackgroundColor() {
        if (C3290b.f()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.k0();
        }
        this.mBackgroundColor = getContext().getColor(R.color.beauty_panel_bg);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public PictureStyleView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCurrentPointIndex = 1;
        this.mBigRadius = 0;
        this.mSmallRadius = 0;
        this.mMiniSmallRadius = 0;
        this.mPointsXList = new ArrayList();
        this.mPointCount = 0;
        this.mIsRLT = Xb.I.b(getContext());
        this.mInnerHeight = getContext().getResources().getDimensionPixelSize(R.dimen.ccd);
        this.mInnerMarginVertical = getContext().getResources().getDimensionPixelSize(R.dimen.ccf);
        this.mInnerMarginHorizontal = getContext().getResources().getDimensionPixelSize(R.dimen.cce);
        this.mBigRadius = getContext().getResources().getDimensionPixelSize(R.dimen.ccc);
        this.mMiniSmallRadius = getContext().getResources().getDimensionPixelSize(R.dimen.ccg);
        this.mSmallRadius = getContext().getResources().getDimensionPixelSize(R.dimen.cch);
        this.mMiniSmallColor = getContext().getColor(R.color.white_alpha_40);
        this.mSmallColor = getContext().getColor(R.color.white);
        updateBackgroundColor();
        Paint paint = new Paint();
        this.mDrawBackgroundPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mDrawBackgroundPaint.setAntiAlias(true);
    }
}
