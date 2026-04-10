package com.android.camera2.compat.theme.custom.mm.top;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.GridLayout;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import f0.C2291D;
import java.util.List;
import miuix.animation.Folme;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class MenuExpendViewMM extends GridLayout {
    private MenuExpandAdapterMM mAdapter;
    private boolean mAnimEnable;
    private int mColumn;
    private int mDegree;
    private boolean mIsExpendAnimRunning;
    private boolean mIsShrinkAnimRunning;
    private final Paint mPaint;
    int mRadius;
    int mRow;
    int mRowHeight;
    int mTopHorizontalOffset;
    int mTopVerticalOffset;
    int mTotalHeight;
    int mTotalWidth;
    private float mTranslationX;
    private float mTranslationY;
    private boolean mVerticalExpandView;
    private final PorterDuffXfermode mXfermode;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public MenuExpendViewMM(Context context) {
        this(context, null);
    }

    private void addItemInAnimator(final View view, int i10) {
        TranslateAnimation translateAnimation;
        boolean zM = Y.a.f10219f.m();
        if (isDisableColorItem(i10)) {
            ((LabelItemViewMM) view).setColorAndRefresh(Y.d.f10231c.a(R.color.top_expend_disable_color, zM));
        } else {
            ((LabelItemViewMM) view).setColorAndRefresh(Y.d.f10231c.a(R.color.top_config_color_cv, zM));
        }
        if (i10 == this.mAdapter.getDefaultSelectPosition()) {
            LabelItemViewMM labelItemViewMM = (LabelItemViewMM) view;
            labelItemViewMM.setActiveBg(MiThemeCompat.getImpl().getOperationNewTopMenu().getExpandMenuSelectBg(getContext()));
            labelItemViewMM.setColorAndRefresh(MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuItemActiveColor(zM));
        }
        Folme.clean(view);
        view.clearAnimation();
        if (this.mVerticalExpandView) {
            this.mTranslationY = -(view.getTop() - this.mAdapter.getAnchorViewY());
            translateAnimation = new TranslateAnimation(0.0f, 0.0f, this.mTranslationY, 0.0f);
        } else {
            this.mTranslationX = -((Xb.I.b(getContext()) ? view.getRight() : view.getLeft()) - this.mAdapter.getAnchorViewX());
            translateAnimation = new TranslateAnimation(this.mTranslationX, 0.0f, 0.0f, 0.0f);
        }
        translateAnimation.setInterpolator(new Ui.g());
        translateAnimation.setDuration(330L);
        final boolean zIsEnabled = view.isEnabled();
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.android.camera2.compat.theme.custom.mm.top.MenuExpendViewMM.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MenuExpendViewMM.this.mIsExpendAnimRunning = false;
                if (zIsEnabled) {
                    view.setEnabled(true);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                MenuExpendViewMM.this.mIsExpendAnimRunning = true;
                view.setVisibility(0);
                view.setEnabled(false);
            }
        });
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setInterpolator(new Ui.j());
        alphaAnimation.setDuration(200L);
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(translateAnimation);
        view.startAnimation(animationSet);
    }

    @JacocoForceIgnore
    private void addItemOutAnimator(final View view, int i10, final Runnable runnable) {
        Folme.clean(view);
        view.clearAnimation();
        TranslateAnimation translateAnimation = this.mVerticalExpandView ? new TranslateAnimation(0.0f, 0.0f, 0.0f, -this.mTranslationY) : new TranslateAnimation(0.0f, -this.mTranslationX, 0.0f, 0.0f);
        translateAnimation.setInterpolator(new Ui.g());
        translateAnimation.setDuration(330L);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.android.camera2.compat.theme.custom.mm.top.MenuExpendViewMM.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                MenuExpendViewMM.this.mIsShrinkAnimRunning = false;
                view.setVisibility(4);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                MenuExpendViewMM.this.setOnClickListener(null);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                MenuExpendViewMM.this.mIsShrinkAnimRunning = false;
                view.setVisibility(4);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                MenuExpendViewMM.this.setOnClickListener(null);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                view.setEnabled(false);
                MenuExpendViewMM.this.mIsShrinkAnimRunning = true;
            }
        });
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setInterpolator(new Ui.j());
        alphaAnimation.setDuration(200L);
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(alphaAnimation);
        animationSet.addAnimation(translateAnimation);
        view.startAnimation(animationSet);
    }

    private void initView() {
        removeAllViews();
        setWillNotDraw(false);
        int count = this.mAdapter.getCount();
        for (int i10 = 0; i10 < count; i10++) {
            CommonRecyclerViewHolder commonRecyclerViewHolderOnCreateViewHolder = this.mAdapter.onCreateViewHolder((ViewGroup) this, 0);
            View view = commonRecyclerViewHolderOnCreateViewHolder.itemView;
            this.mAdapter.onBindViewHolder(commonRecyclerViewHolderOnCreateViewHolder, i10);
            GridLayout.LayoutParams layoutParams = (GridLayout.LayoutParams) view.getLayoutParams();
            ((LabelItemViewMM) view).setNewLayoutParams(layoutParams, this.mVerticalExpandView, count);
            if (C3290b.T() || C3290b.X()) {
                if (Xb.I.b(getContext())) {
                    layoutParams.rightMargin = this.mTopHorizontalOffset * this.mColumn;
                } else {
                    layoutParams.leftMargin = this.mTopHorizontalOffset * this.mColumn;
                }
                setRowCount(MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuExpandedSize(count));
                layoutParams.rowSpec = GridLayout.spec(Integer.MIN_VALUE, 1.0f);
                layoutParams.setGravity(GravityCompat.START);
            } else {
                setColumnCount(MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuExpandedSize(count));
                layoutParams.columnSpec = GridLayout.spec(Integer.MIN_VALUE, 1.0f);
                layoutParams.setGravity(C3290b.Y() ? 48 : 80);
            }
            view.setLayoutParams(layoutParams);
            view.setVisibility(4);
            addView(view);
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.android.camera2.compat.theme.custom.mm.top.MenuExpendViewMM.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                MenuExpendViewMM.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                MenuExpendViewMM.this.updateUI();
            }
        });
        invalidate();
    }

    private boolean isDisableColorItem(int i10) {
        return this.mAdapter.getDatas().get(i10).f12807s;
    }

    private boolean isSelectOnColorItem() {
        com.android.camera.data.data.c componentData;
        MenuExpandAdapterMM menuExpandAdapterMM = this.mAdapter;
        if (menuExpandAdapterMM == null || (componentData = menuExpandAdapterMM.getComponentData()) == null) {
            return false;
        }
        com.android.camera.data.data.d selectComponentDataItem = this.mAdapter.getSelectComponentDataItem();
        if ((componentData instanceof b0.F) && (selectComponentDataItem.f12804p.equals("on") || selectComponentDataItem.f12804p.equals("normal"))) {
            return true;
        }
        if ((componentData instanceof b0.D) && (selectComponentDataItem.f12804p.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) || selectComponentDataItem.f12804p.equals(ExifInterface.GPS_MEASUREMENT_2D) || selectComponentDataItem.f12804p.equals("101") || selectComponentDataItem.f12804p.equals("104") || selectComponentDataItem.f12804p.equals("107"))) {
            return true;
        }
        return (componentData instanceof C2291D) && !TextUtils.equals("off", selectComponentDataItem.f12804p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUI() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            childAt.setRotation(this.mDegree);
            if (this.mAnimEnable) {
                addItemInAnimator(childAt, i10);
            }
        }
    }

    public void initWidthHeight(int i10, int i11) {
        this.mTotalHeight = i10;
        this.mTotalWidth = i11;
        this.mRadius = 20;
    }

    public boolean isExpendAnimRunning() {
        return this.mIsExpendAnimRunning;
    }

    public boolean isShrinkAnimRunning() {
        return this.mIsShrinkAnimRunning;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.mPaint.setColor(Y.d.f10231c.a(R.color.top_expend_mask_color, Y.a.f10219f.m()));
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        this.mPaint.setXfermode(this.mXfermode);
        this.mPaint.setAlpha(0);
        if (this.mVerticalExpandView) {
            float f10 = this.mColumn * r2 * 1.0f;
            canvas.drawRoundRect(f10, 0.0f, f10 + this.mTopHorizontalOffset, this.mTotalHeight, 0.0f, 0.0f, this.mPaint);
        } else {
            int i10 = this.mTopVerticalOffset;
            int i11 = this.mRow;
            int i12 = this.mRowHeight;
            canvas.drawRoundRect(0.0f, (i11 * i12 * 1.0f) + i10, this.mTotalWidth - (this.mTopHorizontalOffset * 2.0f), ((i11 + 1) * i12 * 1.0f) + i10, 0.0f, 0.0f, this.mPaint);
        }
        this.mPaint.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        super.onDraw(canvas);
    }

    public void provideRotateItem(List<View> list, int i10) {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            list.add(getChildAt(i11));
        }
        this.mDegree = i10;
    }

    public void revertExpendView(boolean z4, Runnable runnable) {
        if (!z4) {
            if (runnable != null) {
                runnable.run();
            }
            setOnClickListener(null);
        }
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (!z4) {
                childAt.setVisibility(4);
            } else if (this.mAdapter.getSelectPosition() == i10) {
                addItemOutAnimator(childAt, i10, runnable);
            } else {
                addItemOutAnimator(childAt, i10, null);
            }
        }
    }

    public void setAdapter(MenuExpandAdapterMM menuExpandAdapterMM) {
        this.mAdapter = menuExpandAdapterMM;
        initView();
    }

    @JacocoForceIgnore
    public void setAnimEnable(boolean z4) {
        this.mAnimEnable = z4;
    }

    public void setRotation(int i10) {
        this.mDegree = i10;
    }

    public void setTopExpendViewSize(int i10, int i11, int i12) {
        this.mTopHorizontalOffset = i11;
        this.mTopVerticalOffset = i10;
        this.mRowHeight = i12;
    }

    @JacocoIgnore(ignore = false, key = "isFlipPhone", type = 0)
    public void setTouchColumn(int i10) {
        this.mColumn = i10;
    }

    public void setTouchRow(int i10) {
        this.mRow = i10;
    }

    public void setVerticalExpandView(boolean z4) {
        this.mVerticalExpandView = z4;
    }

    public void updateTheme() {
        boolean zM = Y.a.f10219f.m();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            LabelItemViewMM labelItemViewMM = (LabelItemViewMM) getChildAt(i10);
            if (this.mAdapter.getSelectPosition() == i10) {
                labelItemViewMM.setActiveBg(MiThemeCompat.getImpl().getOperationNewTopMenu().getExpandMenuSelectBg(getContext()));
                labelItemViewMM.setColorAndRefresh(MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuItemActiveColor(zM));
            } else {
                labelItemViewMM.setColorAndRefresh(Y.d.f10231c.a(R.color.top_config_color_mm, zM));
            }
            labelItemViewMM.initView(this.mAdapter.getComponentData().isShowText(), this.mAdapter.getDatas().get(i10));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public MenuExpendViewMM(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mAnimEnable = true;
        this.mPaint = new Paint();
        this.mXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
    }
}
