package com.android.camera2.compat.theme.custom.mm.top;

import A.Y1;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.android.camera2.compat.theme.custom.mm.top.IStrikethrough;
import com.xiaomi.camera.basic.Global;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public class TimerBurstView extends FrameLayout implements IStrikethrough {
    private int mCapital;
    private Context mContext;
    private float mFontSize;
    private int mImageViewHeight;
    private int mImageViewMargins;
    private ImageView mInfinityImageView;
    private Optional<StrikethroughDrawable> mStrikethroughDrawable;
    private int mTintColor;
    private int textsHeight;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public TimerBurstView(Context context) {
        super(context);
        this.mCapital = 2;
        this.mFontSize = getContext().getResources().getDimension(R.dimen.dnf);
        this.mImageViewMargins = -1;
        this.mContext = context;
        this.mStrikethroughDrawable = Optional.of(new StrikethroughDrawable(this));
        initView(context);
    }

    private void initView(Context context) {
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        this.mImageViewHeight = (int) getResources().getDimension(R.dimen.dgb);
        ImageView imageView = new ImageView(context);
        this.mInfinityImageView = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.mInfinityImageView.setImageDrawable(ContextCompat.getDrawable(this.mContext, R.drawable.ic_timerburst_infinity_hibernation_mm));
        this.mInfinityImageView.setVisibility(8);
        addView(this.mInfinityImageView);
        Typeface typefaceCreate = Typeface.create(Typeface.create("misans-normal", 0), 550, false);
        int color = Color.parseColor("#FFFFFF");
        for (int i10 = 0; i10 < this.mCapital; i10++) {
            StrokeAdaptiveTextView strokeAdaptiveTextView = new StrokeAdaptiveTextView(context);
            strokeAdaptiveTextView.setIncludeFontPadding(false);
            strokeAdaptiveTextView.setGravity(17);
            strokeAdaptiveTextView.setTextColor(color);
            strokeAdaptiveTextView.setTypeface(typefaceCreate);
            strokeAdaptiveTextView.setTextSize(0, this.mFontSize);
            addView(strokeAdaptiveTextView);
        }
    }

    private void reFreshTextViewMargin() {
        this.textsHeight = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (i12 != 0) {
                TextView textView = (TextView) getChildAt(i12);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 1);
                layoutParams.setMargins(0, i11, 0, 0);
                int iApplyDimension = (int) TypedValue.applyDimension(0, textView.getTextSize(), this.mContext.getResources().getDisplayMetrics());
                i11 += iApplyDimension;
                textView.setLayoutParams(layoutParams);
                i10 = iApplyDimension;
            }
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, this.mImageViewHeight, 1);
        int i13 = i10 - this.mImageViewHeight;
        this.mImageViewMargins = i13;
        layoutParams2.setMargins(0, i13, 0, 0);
        this.mInfinityImageView.setLayoutParams(layoutParams2);
        this.textsHeight = i11;
    }

    private void reFreshViewPadding() {
        int dimension = ((((int) getResources().getDimension(R.dimen.dn9)) - ((int) getResources().getDimension(R.dimen.dne))) - this.textsHeight) / 2;
        setPadding(0, dimension, 0, dimension);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.saveLayer(new RectF(0.0f, 0.0f, getWidth(), getHeight()), null);
        super.dispatchDraw(canvas);
        this.mStrikethroughDrawable.ifPresent(new Y1(4, canvas, new PorterDuffColorFilter(this.mTintColor, PorterDuff.Mode.SRC_ATOP)));
        canvas.restore();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.IStrikethrough
    public void init() {
        this.mStrikethroughDrawable.ifPresent(new com.android.camera.features.mode.capture.j(19));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.IStrikethrough
    public void reset() {
        this.mStrikethroughDrawable.ifPresent(new V1.v(29));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setColorFilter(ColorFilter colorFilter) {
        this.mInfinityImageView.setColorFilter(colorFilter);
    }

    public void setTextColor(int i10, boolean z4) {
        this.mTintColor = i10;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (i11 != 0) {
                StrokeAdaptiveTextView strokeAdaptiveTextView = (StrokeAdaptiveTextView) getChildAt(i11);
                strokeAdaptiveTextView.setTextColor(i10);
                strokeAdaptiveTextView.setEnableStroke(z4);
            }
        }
    }

    public void setTexts(String[] strArr) {
        if (this.mCapital != strArr.length) {
            throw new RuntimeException("The length of texts is not match the number of textview.");
        }
        if (strArr[0].equals(Global.getApplication().getString(R.string.gq2))) {
            this.mInfinityImageView.setVisibility(0);
            TextView textView = (TextView) getChildAt(1);
            TextView textView2 = (TextView) getChildAt(2);
            textView.setVisibility(8);
            textView2.setText(strArr[1]);
        } else {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                if (i10 != 0) {
                    TextView textView3 = (TextView) getChildAt(i10);
                    textView3.setVisibility(0);
                    textView3.setText(strArr[i10 - 1]);
                }
            }
            this.mInfinityImageView.setVisibility(8);
        }
        reFreshTextViewMargin();
        reFreshViewPadding();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.IStrikethrough
    public void showStrikethrough(IStrikethrough.IStrikethroughCallable iStrikethroughCallable, int i10) {
        this.mStrikethroughDrawable.ifPresent(new A3.C(iStrikethroughCallable, i10, 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setColorFilter(int i10, PorterDuff.Mode mode) {
        this.mInfinityImageView.setColorFilter(i10, mode);
    }

    @JacocoForceIgnore
    public TimerBurstView(Context context, int i10) {
        super(context);
        this.mCapital = 2;
        this.mFontSize = getContext().getResources().getDimension(R.dimen.dnf);
        this.mImageViewMargins = -1;
        this.mContext = context;
        this.mStrikethroughDrawable = Optional.of(new StrikethroughDrawable(this));
        this.mCapital = i10;
        initView(context);
    }

    @JacocoForceIgnore
    public TimerBurstView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @JacocoForceIgnore
    public TimerBurstView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mCapital = 2;
        this.mFontSize = getContext().getResources().getDimension(R.dimen.dnf);
        this.mImageViewMargins = -1;
        this.mContext = context;
        this.mStrikethroughDrawable = Optional.of(new StrikethroughDrawable(this));
        initView(context);
    }
}
