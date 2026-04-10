package com.android.camera2.compat.theme.custom.mm.top;

import A.T3;
import A3.C0690h1;
import A3.C0708m0;
import A3.C0724s;
import android.content.Context;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.ui.ColorImageView;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public class VideoQualityImageView extends VideoQualityView {
    private DotView mDotView;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VideoQualityImageView(Context context) {
        this(context, null);
    }

    private Optional<ColorImageView> getEndImageView() {
        View view = this.mEndView;
        return (view == null || !(view instanceof ColorImageView)) ? Optional.of(null) : Optional.of((ColorImageView) view);
    }

    private Optional<ColorImageView> getStartImageView() {
        View view = this.mStartView;
        return (view == null || !(view instanceof ColorImageView)) ? Optional.of(null) : Optional.of((ColorImageView) view);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.VideoQualityView
    public void initChildView() {
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.dn9);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelOffset, dimensionPixelOffset, 17.0f);
        View videoQualityFpsColorImageView = new VideoQualityFpsColorImageView(getContext());
        videoQualityFpsColorImageView.setId(1);
        videoQualityFpsColorImageView.setFocusable(false);
        videoQualityFpsColorImageView.setLayoutParams(layoutParams);
        this.mStartView = videoQualityFpsColorImageView;
        addView(videoQualityFpsColorImageView);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(getResources().getDimensionPixelOffset(R.dimen.dq5), dimensionPixelOffset, 17.0f);
        DotView dotView = new DotView(getContext());
        dotView.setFocusable(false);
        dotView.setLayoutParams(layoutParams2);
        this.mDotView = dotView;
        addView(dotView);
        this.mDotView.setImportantForAccessibility(2);
        View videoQualityFpsColorImageView2 = new VideoQualityFpsColorImageView(getContext());
        videoQualityFpsColorImageView2.setId(2);
        videoQualityFpsColorImageView2.setFocusable(false);
        videoQualityFpsColorImageView2.setLayoutParams(layoutParams);
        this.mEndView = videoQualityFpsColorImageView2;
        addView(videoQualityFpsColorImageView2);
    }

    public void setColorFilter(ColorFilter colorFilter, int i10) {
        getStartImageView().ifPresent(new C1599c(colorFilter, 1));
        getEndImageView().ifPresent(new C0690h1(colorFilter, 25));
        DotView dotView = this.mDotView;
        if (dotView != null) {
            dotView.setColor(i10);
        }
    }

    public void setEndImageContentDescription(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getEndImageView().ifPresent(new C0724s(str, 6));
    }

    public void setEndImageRes(int i10) {
        if (i10 < 0) {
            return;
        }
        getEndImageView().ifPresent(new T3(i10, 5));
    }

    public void setStartImageContentDescription(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getStartImageView().ifPresent(new C0708m0(str, 5));
    }

    public void setStartImageRes(int i10) {
        if (i10 < 0) {
            return;
        }
        getStartImageView().ifPresent(new M5.c(i10, 2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public VideoQualityImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
