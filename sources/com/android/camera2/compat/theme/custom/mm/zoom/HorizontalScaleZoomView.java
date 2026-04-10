package com.android.camera2.compat.theme.custom.mm.zoom;

import A.C0628t2;
import A.N2;
import A.S;
import Xb.I;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera2.compat.theme.custom.mm.adapter.HorizontalStopPointScaleZoomSliderDrawAdapter;
import com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleApertureSliderDrawAdapter;
import com.android.camera2.compat.theme.custom.mm.adapter.StopPointScaleZoomSliderDrawAdapter;
import com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView;
import j6.C2796a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalScaleZoomView extends BaseScaleZoomView {
    private static final String TAG = "HorizontalScaleZoomView";
    private boolean isSpeedUp;
    private boolean mIsActionDownInPanelScaleValueRegion;
    private boolean mIsFromOnTouchListener;
    protected int mLastTouchStatus;
    private boolean mPreIsMajorTickMarkSelected;
    private long mPressedTime;
    private Integer[] mSlowDown;
    private Integer[] mSpeedUp;
    private boolean mTouchLock;
    private int mTouchState;
    private List<Integer[]> mZoomPanelSpeedThreshold;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HorizontalScaleZoomView(Context context) {
        super(context, null, -1, -1);
        this.mTouchState = 0;
        this.mLastTouchStatus = -1;
        this.mSpeedUp = new Integer[]{300, 200};
        this.mSlowDown = new Integer[]{100};
        this.mPressedTime = 0L;
        this.mIsActionDownInPanelScaleValueRegion = false;
        this.mIsFromOnTouchListener = false;
    }

    private String getClickPanelScaleValue(MotionEvent motionEvent) {
        if (System.currentTimeMillis() - this.mPressedTime < ViewConfiguration.getJumpTapTimeout()) {
            for (String str : this.mDrawAdapter.mScaleTextCoordinate.keySet()) {
                Matrix matrix = this.mDrawAdapter.mScaleTextCoordinate.get(str);
                Matrix matrix2 = new Matrix();
                if (matrix != null) {
                    matrix.invert(matrix2);
                }
                float[] fArr = {motionEvent.getX(), motionEvent.getY()};
                matrix2.mapPoints(fArr);
                if (this.mDrawAdapter.textRect.contains((int) fArr[0], (int) fArr[1])) {
                    return str;
                }
            }
        }
        return null;
    }

    private void initPaint() {
        this.mIsRLT = I.b(getContext());
    }

    private void performPanelScaleClick(String str) {
        Log.e(TAG, N2.g("performPanelScaleClick(): zoom = ", str), new Object[0]);
        AbstractC1571c.e eVar = this.mTouchUpStateListener;
        if (eVar != null) {
            eVar.onClickViewScaleValue(Float.parseFloat(str), 19);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mTouchLock) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int dynamicDampingStrategy(int i10, float f10) {
        if (this.isSpeedUp) {
            if (Math.abs(f10) < this.mSlowDown[0].intValue()) {
                this.isSpeedUp = false;
                this.mDrawAdapter.setIsSpeedDown(true, true);
                this.mDrawAdapter.setIsSpeedUp(false);
            } else if (Math.abs(f10) > this.mSpeedUp[1].intValue()) {
                this.mDrawAdapter.setIsSpeedUp(true);
                this.mDrawAdapter.setIsSpeedDown(false, true);
            }
        } else if (Math.abs(f10) > this.mSpeedUp[0].intValue()) {
            Log.d(TAG, "onTouchEvent dynamicDampingStrategy SpeedUp", new Object[0]);
            this.isSpeedUp = true;
            this.mDrawAdapter.setIsSpeedUp(true);
            this.mDrawAdapter.setIsSpeedDown(false, true);
        } else if (Math.abs(f10) < this.mSlowDown[0].intValue()) {
            this.mDrawAdapter.setIsSpeedDown(true, true);
            this.mDrawAdapter.setIsSpeedUp(false);
        }
        if (Math.abs(f10) <= 60.0f) {
            return i10;
        }
        Log.d(TAG, "onTouchEvent dynamicDampingStrategy noDamping", new Object[0]);
        return 0;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView
    public boolean isIdle() {
        return this.mTouchState == 0;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView
    public boolean isIgnoreVibrator() {
        return !this.isSpeedUp && this.mPreIsMajorTickMarkSelected && this.mIsMajorTickMarkSelected;
    }

    public void normalDampingStrategy(float f10) {
        float f11 = this.mSpeedupCoef;
        if (f11 == 1.0f) {
            if (Math.abs(f10) > this.mSpeedUp[0].intValue()) {
                Log.d(TAG, "normalDampingStrategy onTouchEvent xv1 1.5f", new Object[0]);
                this.mSpeedupCoef = 1.5f;
                this.mDrawAdapter.setIsSpeedUp(true);
                this.mDrawAdapter.setIsSpeedDown(false, true);
            } else if (Math.abs(f10) < this.mSlowDown[0].intValue()) {
                this.mDrawAdapter.setIsSpeedDown(true, true);
                this.mDrawAdapter.setIsSpeedUp(false);
            }
        } else if (f11 > 1.0f) {
            if (Math.abs(f10) < this.mSlowDown[0].intValue()) {
                this.mDrawAdapter.setIsSpeedDown(true, true);
                this.mDrawAdapter.setIsSpeedUp(false);
            } else if (Math.abs(f10) > this.mSpeedUp[1].intValue()) {
                this.mDrawAdapter.setIsSpeedUp(true);
                this.mDrawAdapter.setIsSpeedDown(false, true);
            }
        }
        this.isSpeedUp = Math.abs(f10) > 1000.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        BaseScaleZoomView.BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter = this.mDrawAdapter;
        if (baseScaleZoomDrawAdapter != null) {
            baseScaleZoomDrawAdapter.draw(canvas, getContext());
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.mDrawAdapter == null) {
            return;
        }
        accessibilityNodeInfo.setScrollable(true);
        float currentAngle = this.mDrawAdapter.getCurrentAngle();
        float minRotateAngle = this.mDrawAdapter.getMinRotateAngle();
        if (isEnabled() && currentAngle < 0.0f) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        }
        if (isEnabled() && currentAngle > minRotateAngle) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, minRotateAngle - 1.0f, 1.0f, currentAngle));
        C2796a.f(accessibilityNodeInfo, getContext().getString(R.string.eu1));
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView
    public void onTouch(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1) {
            this.mIsFromOnTouchListener = false;
            this.mTouchLock = false;
            if (this.mDown != -1.0f) {
                onTouchEvent(motionEvent);
                return;
            }
            return;
        }
        if (action != 2) {
            return;
        }
        this.mIsFromOnTouchListener = true;
        if (!this.mTouchLock) {
            this.mTouchLock = true;
        }
        if (this.mDown != -1.0f) {
            onTouchEvent(motionEvent);
        } else {
            motionEvent.setAction(0);
            onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018e  */
    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iDynamicDampingStrategy;
        float yVelocity;
        float stopPointAngle;
        float yVelocity2;
        if (!super.onTouchEvent(motionEvent)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mSpeedupCoef = 1.0f;
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker == null) {
                this.mVelocityTracker = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
            this.mVelocityTracker.addMovement(motionEvent);
            this.mDown = this.mIsVertical ? motionEvent.getY() : motionEvent.getX();
            this.mDownX = motionEvent.getX();
            this.mDownY = motionEvent.getY();
            this.mCheckedAt = this.mDown;
            this.mCurrentAngle = this.mDrawAdapter.getRotateAngle();
            this.mScaleViewSweepAngle = this.mDrawAdapter.getScaleViewSweepAngle();
            this.mScaleViewDisplayWidth = this.mDrawAdapter.getScaleViewDispalyWidth();
            this.mMinRotateAngle = this.mDrawAdapter.getMinRotateAngle();
            boolean zIsMajorTickMarkSelected = this.mDrawAdapter.isMajorTickMarkSelected(this.mCurrentAngle, motionEvent.getAction());
            this.mIsMajorTickMarkSelected = zIsMajorTickMarkSelected;
            this.mPreIsMajorTickMarkSelected = zIsMajorTickMarkSelected;
            this.mTotalDistance = 0.0f;
            this.mDistance = 0.0f;
            this.mPreTemp = 0.0f;
            this.mDelta = 0.0f;
            this.mLastTouchStatus = 0;
            this.mPressedTime = System.currentTimeMillis();
            this.mIsActionDownInPanelScaleValueRegion = (getClickPanelScaleValue(motionEvent) == null || this.mIsFromOnTouchListener) ? false : true;
            setZoomPanelZooming(true);
            AbstractC1571c.e eVar = this.mTouchUpStateListener;
            if (eVar != null) {
                eVar.onTouchDownState(3);
            }
            Log.d(TAG, "ACTION_DOWN : mIsMajorTickMarkSelected = " + this.mIsMajorTickMarkSelected + ", mDown = " + this.mDown + ", mDownX = " + this.mDownX + ", mDownY = " + this.mDownY + ", mIsActionDownInPanelScaleValueRegion = " + this.mIsActionDownInPanelScaleValueRegion, new Object[0]);
        } else if (action == 1) {
            this.isSpeedUp = false;
            this.mTouchLock = false;
            setZoomPanelZooming(false);
            AbstractC1571c.e eVar2 = this.mTouchUpStateListener;
            if (eVar2 != null) {
                eVar2.onTouchUpState(3);
            }
            VelocityTracker velocityTracker2 = this.mVelocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.mVelocityTracker = null;
            }
            String clickPanelScaleValue = getClickPanelScaleValue(motionEvent);
            Log.d(TAG, "onTouchEvent UP: mIsActionDownInPanelScaleValueRegion = " + this.mIsActionDownInPanelScaleValueRegion + " zoomScaleValue = " + clickPanelScaleValue, new Object[0]);
            if (this.mIsActionDownInPanelScaleValueRegion && Math.abs(motionEvent.getX() - this.mDownX) < ViewConfiguration.getTouchSlop() && Math.abs(motionEvent.getY() - this.mDownY) < ViewConfiguration.getTouchSlop() && clickPanelScaleValue != null && !TextUtils.isEmpty(clickPanelScaleValue)) {
                performPanelScaleClick(clickPanelScaleValue);
                return true;
            }
            float y10 = this.mIsVertical ? motionEvent.getY() : motionEvent.getX();
            Log.d(TAG, "onTouchEvent UP: mUpX = " + y10 + " mLastTouchStatus " + this.mLastTouchStatus, new Object[0]);
            float f10 = y10 - this.mDown;
            if (this.mIsMajorTickMarkSelected) {
                this.mDistance = 0.0f;
            } else {
                this.mDistance = f10;
                float f11 = this.mCurrentAngle;
                if (f11 == this.mMinRotateAngle || f11 == 0.0f) {
                    this.mDistance = 0.0f;
                }
            }
            this.mDown = -1.0f;
            this.mDownX = -1.0f;
            this.mDownY = -1.0f;
            this.mIsFromOnTouchListener = false;
            float f12 = ((this.mSpeedupCoef * this.mDistance) / this.mScaleViewDisplayWidth) * this.mScaleViewSweepAngle;
            if (!this.mIsVertical || !(this.mDrawAdapter instanceof StopPointScaleZoomSliderDrawAdapter)) {
                BaseScaleZoomView.BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter = this.mDrawAdapter;
                float f13 = (baseScaleZoomDrawAdapter.mIsVerClockwise || baseScaleZoomDrawAdapter.isRtl()) ? this.mCurrentAngle - f12 : this.mCurrentAngle + f12;
                float f14 = this.mMinRotateAngle;
                if (f13 < f14) {
                    f13 = f14;
                }
                f = f13 <= 0.0f ? f13 : 0.0f;
                this.mCurrentAngle = f;
                if (this.mLastTouchStatus == 2) {
                    selectByAngle(f, motionEvent.getAction(), 3);
                    invalidate();
                    this.mLastTouchStatus = 1;
                }
            }
        } else {
            if (action == 2) {
                VelocityTracker velocityTracker3 = this.mVelocityTracker;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
                float y11 = this.mIsVertical ? motionEvent.getY() : motionEvent.getX();
                Log.d(TAG, S.e(y11, "onTouchEvent mTouch = "), new Object[0]);
                this.isSpeedUp = false;
                setZoomPanelZooming(true);
                if (this.mIsInRecording && this.mIsSupportZoomPanelInRecording) {
                    VelocityTracker velocityTracker4 = this.mVelocityTracker;
                    if (velocityTracker4 != null) {
                        velocityTracker4.computeCurrentVelocity(1000);
                        yVelocity2 = this.mIsVertical ? this.mVelocityTracker.getYVelocity() : this.mVelocityTracker.getXVelocity();
                    } else {
                        yVelocity2 = 0.0f;
                    }
                    iDynamicDampingStrategy = dynamicDampingStrategy(0, yVelocity2);
                } else {
                    if (Math.abs(y11 - this.mCheckedAt) > 60.0f) {
                        this.mCheckedAt = y11;
                        VelocityTracker velocityTracker5 = this.mVelocityTracker;
                        if (velocityTracker5 != null) {
                            velocityTracker5.computeCurrentVelocity(1000);
                            yVelocity = this.mIsVertical ? this.mVelocityTracker.getYVelocity() : this.mVelocityTracker.getXVelocity();
                        } else {
                            yVelocity = 0.0f;
                        }
                        Log.d(TAG, S.e(yVelocity, "onTouchEvent xv0 = "), new Object[0]);
                        if (this.mIsSupportZoomPanelInRecording) {
                            iDynamicDampingStrategy = dynamicDampingStrategy(18, yVelocity);
                        } else {
                            normalDampingStrategy(yVelocity);
                        }
                    } else if (Math.abs(y11 - this.mCheckedAtX) < 25.0f) {
                        this.mDrawAdapter.setIsSpeedDown(true, false);
                        this.mDrawAdapter.setIsSpeedUp(false);
                    }
                    iDynamicDampingStrategy = 18;
                }
                float f15 = y11 - this.mDown;
                Log.d(TAG, "ACTION_MOVE : mIsMajorTickMarkSelected = " + this.mIsMajorTickMarkSelected + ", tempX = " + f15 + ", mTouch = " + y11 + ", mDown = " + this.mDown, new Object[0]);
                if (this.mIsMajorTickMarkSelected && iDynamicDampingStrategy > 0) {
                    if (Math.abs(f15) <= iDynamicDampingStrategy) {
                        float f16 = this.mPreTemp;
                        if (f16 == 0.0f) {
                            this.mPreTemp = f15;
                        } else {
                            if ((f15 < 0.0f && f16 < f15) || (f15 > 0.0f && f16 > f15)) {
                                this.mDown = y11;
                            }
                            this.mPreTemp = f15;
                        }
                    } else {
                        this.mDown = y11;
                        this.mIsMajorTickMarkSelected = false;
                        this.mPreIsMajorTickMarkSelected = true;
                    }
                    return true;
                }
                this.mDistance = f15;
                float f17 = this.mSpeedupCoef;
                float f18 = this.mScaleViewDisplayWidth;
                float f19 = (f17 * f15) / f18;
                if (this.mIsSupportZoomPanelInRecording) {
                    f19 = (((f15 < 0.0f ? 1.0f : 0.9f) * f17) * f15) / f18;
                }
                float f20 = f19 * this.mScaleViewSweepAngle;
                if (!this.mIsVertical || !(this.mDrawAdapter instanceof StopPointScaleZoomSliderDrawAdapter)) {
                    BaseScaleZoomView.BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter2 = this.mDrawAdapter;
                    stopPointAngle = (baseScaleZoomDrawAdapter2.mIsVerClockwise || baseScaleZoomDrawAdapter2.isRtl()) ? this.mCurrentAngle - f20 : this.mCurrentAngle + f20;
                }
                float f21 = this.mMinRotateAngle;
                if (stopPointAngle < f21) {
                    stopPointAngle = f21;
                }
                if (stopPointAngle > 0.0f) {
                    stopPointAngle = 0.0f;
                }
                boolean zIsMajorTickMarkSelected2 = this.mDrawAdapter.isMajorTickMarkSelected(stopPointAngle, motionEvent.getAction());
                this.mIsMajorTickMarkSelected = zIsMajorTickMarkSelected2;
                if (!this.mPreIsMajorTickMarkSelected && zIsMajorTickMarkSelected2 && iDynamicDampingStrategy > 0) {
                    BaseScaleZoomView.BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter3 = this.mDrawAdapter;
                    if (baseScaleZoomDrawAdapter3 instanceof HorizontalStopPointScaleZoomSliderDrawAdapter) {
                        HorizontalStopPointScaleZoomSliderDrawAdapter horizontalStopPointScaleZoomSliderDrawAdapter = (HorizontalStopPointScaleZoomSliderDrawAdapter) baseScaleZoomDrawAdapter3;
                        stopPointAngle = horizontalStopPointScaleZoomSliderDrawAdapter.getStopPointAngle(horizontalStopPointScaleZoomSliderDrawAdapter.getRotateAngle(), stopPointAngle, horizontalStopPointScaleZoomSliderDrawAdapter.getmStopPointsAngleItem());
                    }
                }
                BaseScaleZoomView.BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter4 = this.mDrawAdapter;
                if (baseScaleZoomDrawAdapter4 instanceof StopPointScaleApertureSliderDrawAdapter) {
                    StopPointScaleApertureSliderDrawAdapter stopPointScaleApertureSliderDrawAdapter = (StopPointScaleApertureSliderDrawAdapter) baseScaleZoomDrawAdapter4;
                    if (stopPointScaleApertureSliderDrawAdapter.isSupportAutoAperture()) {
                        boolean z4 = this.mCurrentAngle - stopPointAngle > 0.0f;
                        float fAbs = Math.abs(stopPointAngle);
                        if (fAbs < 0.5d && ((z4 && this.mCurrentAngle == 0.0f) || (!z4 && this.mCurrentAngle == stopPointScaleApertureSliderDrawAdapter.getMinRotateAngle()))) {
                            return true;
                        }
                        float autoRangeAngle = stopPointScaleApertureSliderDrawAdapter.getAutoRangeAngle();
                        if (!z4 || fAbs >= autoRangeAngle || fAbs <= 0.0f) {
                            if (z4 || fAbs >= autoRangeAngle - 1.0f) {
                                if (!z4 && fAbs > autoRangeAngle - 1.0f && fAbs < autoRangeAngle) {
                                    f = autoRangeAngle * (-1.0f);
                                }
                            }
                        }
                    } else {
                        f = stopPointAngle;
                    }
                }
                this.mCurrentAngle = f;
                selectByAngle(f, motionEvent.getAction(), 3);
                this.mDown = y11;
                this.mPreIsMajorTickMarkSelected = this.mIsMajorTickMarkSelected;
                this.mTotalDistance += this.mDistance;
                this.mLastTouchStatus = 2;
                invalidate();
                return true;
            }
            if (action == 3) {
                AbstractC1571c.e eVar3 = this.mTouchUpStateListener;
                if (eVar3 != null) {
                    eVar3.onTouchUpState(3);
                }
                VelocityTracker velocityTracker6 = this.mVelocityTracker;
                if (velocityTracker6 != null) {
                    velocityTracker6.recycle();
                    this.mVelocityTracker = null;
                }
                this.mDown = -1.0f;
                this.mDownX = -1.0f;
                this.mDownY = -1.0f;
                this.isSpeedUp = false;
                this.mTouchLock = false;
                this.mIsFromOnTouchListener = false;
                setZoomPanelZooming(false);
            }
        }
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i10) {
        super.onVisibilityChanged(view, i10);
        Log.d(TAG, "onVisibilityChanged, visibility: " + i10 + ", " + this, new Object[0]);
        if (i10 == 8 || i10 == 4) {
            this.mTouchLock = false;
            setZoomPanelZooming(false);
        }
    }

    @Override // android.view.View
    @JacocoForceIgnore
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (!isEnabled()) {
            return false;
        }
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        BaseScaleZoomView.BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter = this.mDrawAdapter;
        if (baseScaleZoomDrawAdapter == null) {
            return false;
        }
        float currentAngle = baseScaleZoomDrawAdapter.getCurrentAngle();
        float minRotateAngle = this.mDrawAdapter.getMinRotateAngle();
        if (i10 == 8192 && currentAngle < 0.0f) {
            float nextAngle = this.mDrawAdapter.getNextAngle(false);
            selectByAngle(nextAngle, 1, 7);
            setSelection(nextAngle);
        } else if (i10 == 4096 && currentAngle > minRotateAngle) {
            float nextAngle2 = this.mDrawAdapter.getNextAngle(true);
            selectByAngle(nextAngle2, 1, 7);
            setSelection(nextAngle2);
        }
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView
    public void resetDownAction() {
        this.mDown = -1.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView
    public void setDrawAdapter(BaseScaleZoomView.BaseScaleZoomDrawAdapter baseScaleZoomDrawAdapter) {
        if (C0628t2.f402f.d) {
            setClickable(true);
        }
        this.mDrawAdapter = baseScaleZoomDrawAdapter;
        boolean z4 = baseScaleZoomDrawAdapter != null && baseScaleZoomDrawAdapter.isVerType();
        this.mIsVertical = z4;
        if (baseScaleZoomDrawAdapter != null) {
            baseScaleZoomDrawAdapter.setIsRtl(this.mIsRLT && !z4);
        }
        invalidate();
        Log.d(TAG, "setDrawAdapter: end", new Object[0]);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView
    public void setPanelSpeedThreshold(List<Integer[]> list) {
        if (list.size() == 2) {
            this.mZoomPanelSpeedThreshold = list;
            this.mSpeedUp = list.get(0);
            this.mSlowDown = this.mZoomPanelSpeedThreshold.get(1);
        }
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView
    public void setSelection(float f10) {
        this.mDrawAdapter.updateAngleSelect(f10);
        invalidate();
    }

    public HorizontalScaleZoomView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, -1, -1);
    }

    public HorizontalScaleZoomView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public HorizontalScaleZoomView(Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mTouchState = 0;
        this.mLastTouchStatus = -1;
        this.mSpeedUp = new Integer[]{300, 200};
        this.mSlowDown = new Integer[]{100};
        this.mPressedTime = 0L;
        this.mIsActionDownInPanelScaleValueRegion = false;
        this.mIsFromOnTouchListener = false;
        initPaint();
    }
}
