package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface;

import A.E3;
import A.RunnableC0621s0;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f15349a;
    public ObjectAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15350c;
    public final RunnableC0621s0 d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f15352g;

    public DownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new RunnableC0621s0(this, 13);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, E3.DownloadView);
        this.f15350c = typedArrayObtainStyledAttributes.getResourceId(3, R.drawable.ic_common_downloading);
        this.e = typedArrayObtainStyledAttributes.getResourceId(8, R.drawable.ic_common_to_download);
        this.f15351f = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f15352g = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ImageView imageView = new ImageView(getContext());
        this.f15349a = imageView;
        addView(imageView, -2, -2);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f15349a.getLayoutParams();
        layoutParams.addRule(13);
        this.f15349a.setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void clearAnimation() {
        super.clearAnimation();
        ObjectAnimator objectAnimator = this.b;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.b = null;
        }
        this.f15349a.clearAnimation();
        setAlpha(1.0f);
        setScaleX(1.0f);
        setScaleY(1.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearAnimation();
        removeCallbacks(this.d);
    }

    public void setColorFilter(int i10) {
        this.f15349a.setColorFilter(i10);
    }

    public void setStateImage(int i10) {
        clearAnimation();
        RunnableC0621s0 runnableC0621s0 = this.d;
        if (i10 != 2) {
            removeCallbacks(runnableC0621s0);
        }
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    setVisibility(0);
                    postDelayed(runnableC0621s0, this.f15351f);
                    return;
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        return;
                    }
                }
            }
            setVisibility(8);
            return;
        }
        removeCallbacks(runnableC0621s0);
        if (!this.f15352g) {
            setVisibility(8);
        } else {
            setVisibility(0);
            this.f15349a.setImageResource(this.e);
        }
    }
}
