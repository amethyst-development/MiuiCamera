package com.android.camera2.compat.theme.custom.mm.top;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.ScrollTextview;
import com.android.camera2.compat.theme.MiThemeCompat;
import j6.C2797b;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class LabelItemViewMM extends FrameLayout {
    private ColorImageView mLabelImageView;
    private ScrollTextview mLabelTextView;
    private ColorImageView mMainImageView;
    private boolean mRTL;
    private LinearLayout mRootView;
    private boolean mShowText;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public LabelItemViewMM(@NonNull Context context) {
        this(context, null);
    }

    private void init(Context context) {
        this.mRTL = Xb.I.b(context);
        View viewInflate = LayoutInflater.from(getContext()).inflate(MiThemeCompat.getImpl().getOperationNewTopMenu().getExpandMenuItemLayout(), (ViewGroup) this, true);
        this.mRootView = (LinearLayout) viewInflate.findViewById(R.id.root_view);
        this.mMainImageView = (ColorImageView) viewInflate.findViewById(R.id.main_image);
        this.mLabelImageView = (ColorImageView) viewInflate.findViewById(R.id.label_image);
        this.mLabelTextView = (ScrollTextview) viewInflate.findViewById(R.id.label_text);
    }

    @JacocoForceIgnore
    public int[] getMarginOrWidth(int i10) {
        int[] iArr = {getResources().getDimensionPixelSize(R.dimen.do4), -2};
        if (i10 == 2) {
            iArr[0] = getResources().getDimensionPixelSize(R.dimen.do5);
            iArr[1] = getResources().getDimensionPixelSize(R.dimen.do_);
        } else if (i10 == 3) {
            iArr[0] = getResources().getDimensionPixelSize(R.dimen.do6);
            iArr[1] = getResources().getDimensionPixelSize(R.dimen.doa);
        } else if (i10 == 4) {
            iArr[0] = getResources().getDimensionPixelSize(R.dimen.do7);
            iArr[1] = getResources().getDimensionPixelSize(R.dimen.dob);
        } else if (i10 == 5) {
            iArr[0] = getResources().getDimensionPixelSize(R.dimen.do8);
            iArr[1] = getResources().getDimensionPixelSize(R.dimen.doc);
        }
        return iArr;
    }

    public void initView(boolean z4, com.android.camera.data.data.d dVar) {
        this.mShowText = z4;
        if (z4) {
            String str = dVar.f12802n;
            if (str != null) {
                this.mLabelTextView.setText(str);
            } else {
                this.mLabelTextView.setText(dVar.f12799k);
            }
            if (C2797b.d("bo")) {
                this.mLabelTextView.setLineSpacing(1.0f, 0.8f);
            }
            this.mLabelTextView.setVisibility(0);
        }
        if (dVar.f12793c >= 0) {
            this.mMainImageView.setVisibility(0);
            this.mMainImageView.setImageResource(dVar.f12795g);
            this.mMainImageView.setColorFilter(Y.a.e(Y.d.f10231c.a(R.color.icon_foreground_normal_cv, Y.a.f10219f.m()), false));
        }
    }

    @JacocoForceIgnore
    public boolean isLabelVisible() {
        return (!this.mShowText && this.mLabelImageView.getVisibility() == 0) || (this.mShowText && this.mLabelTextView.getVisibility() == 0);
    }

    public void setActiveBg(Drawable drawable) {
        this.mRootView.setBackground(drawable);
    }

    public void setColorAndRefresh(@ColorInt int i10) {
        if (this.mMainImageView.getVisibility() == 0) {
            this.mMainImageView.setColorAndRefresh(i10);
        }
        if (this.mLabelImageView.getVisibility() == 0) {
            this.mLabelImageView.setColorAndRefresh(i10);
        }
        if (this.mLabelTextView.getVisibility() == 0) {
            this.mLabelTextView.setTextColor(i10);
        }
    }

    public void setNewLayoutParams(GridLayout.LayoutParams layoutParams, boolean z4, int i10) {
        float f10 = (C3290b.T() || C3290b.X()) ? 0.9f : C3290b.Y() ? 0.8f : 1.0f;
        Size menuItemSize = MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuItemSize(getContext());
        if (z4) {
            layoutParams.width = (int) (f10 * menuItemSize.getWidth());
            layoutParams.height = 0;
        } else {
            layoutParams.height = (int) (f10 * menuItemSize.getHeight());
            layoutParams.width = 0;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public LabelItemViewMM(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }
}
