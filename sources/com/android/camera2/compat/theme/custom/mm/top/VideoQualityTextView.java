package com.android.camera2.compat.theme.custom.mm.top;

import A.C0592m0;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.module.LongExposureModule;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public class VideoQualityTextView extends VideoQualityView {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public VideoQualityTextView(Context context) {
        this(context, null);
    }

    private Optional<TextView> getEndTextView() {
        View view = this.mEndView;
        return (view == null || !(view instanceof TextView)) ? Optional.of(null) : Optional.of((TextView) view);
    }

    private Optional<TextView> getStartTextView() {
        View view = this.mStartView;
        return (view == null || !(view instanceof TextView)) ? Optional.of(null) : Optional.of((TextView) view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setTexts$0(String[] strArr, TextView textView) {
        textView.setText(strArr[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setTexts$1(String[] strArr, TextView textView) {
        textView.setText(strArr[1]);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.VideoQualityView
    public void initChildView() {
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.dn9);
        float dimension = getResources().getDimension(R.dimen.dng);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelOffset, dimensionPixelOffset, 17.0f);
        Typeface typefaceCreate = Typeface.create("misans-normal", 0);
        TextView textView = new TextView(getContext());
        textView.setText("1080");
        textView.setTextColor(-1);
        textView.setTextSize(0, dimension);
        Y.a aVar = Y.a.f10219f;
        boolean z4 = aVar.b;
        int i10 = R.style.h_w;
        Y.d.e(textView, z4 ? R.style.h_z : R.style.h_w);
        textView.setTypeface(Typeface.create(typefaceCreate, LongExposureModule.NEXT_UPDATE_DELAY, false));
        textView.setId(1);
        textView.setGravity(17);
        textView.setFocusable(false);
        textView.setLayoutParams(layoutParams);
        this.mStartView = textView;
        addView(textView);
        View dotView = new DotView(getContext());
        dotView.setFocusable(false);
        dotView.setLayoutParams(layoutParams);
        addView(dotView);
        TextView textView2 = new TextView(getContext());
        textView2.setText("30");
        textView2.setTextColor(-1);
        textView2.setTextSize(0, dimension);
        if (aVar.b) {
            i10 = R.style.h_z;
        }
        Y.d.e(textView2, i10);
        textView2.setTypeface(Typeface.create(typefaceCreate, LongExposureModule.NEXT_UPDATE_DELAY, false));
        textView2.setId(2);
        textView2.setGravity(17);
        textView2.setFocusable(false);
        textView2.setLayoutParams(layoutParams);
        this.mEndView = textView2;
        addView(textView2);
    }

    public void setTextColor(int i10) {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (getChildAt(i11) instanceof TextView) {
                ((TextView) getChildAt(i11)).setTextColor(i10);
            } else if (getChildAt(i11) instanceof DotView) {
                ((DotView) getChildAt(i11)).setColor(i10);
            }
        }
    }

    public void setTexts(String[] strArr) {
        if (strArr.length == 2) {
            getStartTextView().ifPresent(new A.H0(strArr, 22));
            getEndTextView().ifPresent(new C0592m0(strArr, 22));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public VideoQualityTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
