package com.android.camera2.compat.theme.custom.mm.top;

import A3.C0705l0;
import android.content.Context;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.ui.ColorImageView;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public class LiveVideoQualityImageView extends VideoQualityView {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LiveVideoQualityImageView(Context context) {
        super(context);
    }

    private Optional<ColorImageView> getStartImageView() {
        View view = this.mStartView;
        return (view == null || !(view instanceof ColorImageView)) ? Optional.of(null) : Optional.of((ColorImageView) view);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.VideoQualityView
    public void initChildView() {
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.dn9);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelOffset, dimensionPixelOffset, 17.0f);
        VideoQualityFpsColorImageView videoQualityFpsColorImageView = new VideoQualityFpsColorImageView(getContext());
        videoQualityFpsColorImageView.setId(1);
        videoQualityFpsColorImageView.setFocusable(false);
        videoQualityFpsColorImageView.setLayoutParams(layoutParams);
        this.mStartView = videoQualityFpsColorImageView;
        addView(videoQualityFpsColorImageView);
    }

    public void setColorFilter(ColorFilter colorFilter, int i10) {
        getStartImageView().ifPresent(new C1599c(colorFilter, 0));
    }

    public void setImageContentDescription(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        getStartImageView().ifPresent(new C0705l0(str, 6));
    }

    public void setViewImageRes(int i10) {
        if (i10 < 0) {
            return;
        }
        getStartImageView().ifPresent(new E2.j(i10, 5));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public LiveVideoQualityImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
