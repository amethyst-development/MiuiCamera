package com.android.camera2.compat.theme.custom.mm.top;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class VideoQualityView extends LinearLayout {
    public static final int FPS = 2;
    public static final int QUALITY = 1;
    protected View mEndView;
    private View.OnClickListener mOnClickListener;
    protected View mStartView;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VideoQualityView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public float getRotation() {
        if (getChildCount() > 0 && getChildCount() > 0) {
            return getChildAt(0).getRotation();
        }
        return super.getRotation();
    }

    public abstract void initChildView();

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        if (onClickListener != null) {
            this.mOnClickListener = onClickListener;
            View view = this.mStartView;
            if (view != null) {
                view.setOnClickListener(onClickListener);
            }
            View view2 = this.mEndView;
            if (view2 != null) {
                view2.setOnClickListener(this.mOnClickListener);
            }
        }
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        if (getChildCount() <= 0) {
            return;
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            getChildAt(i10).setRotation(f10);
        }
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag(obj);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            getChildAt(i10).setTag(obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public VideoQualityView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(0);
        setGravity(16);
        initChildView();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            M.i.j(0.8f, getChildAt(i10));
        }
    }
}
