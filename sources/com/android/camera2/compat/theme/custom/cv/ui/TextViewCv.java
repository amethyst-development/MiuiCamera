package com.android.camera2.compat.theme.custom.cv.ui;

import Y.a;
import Y.d;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.LongExposureModule;
import g6.C2634a;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class TextViewCv extends AppCompatTextView {
    private DotDrawable mDotDrawable;
    private boolean mNeedAlpha;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public TextViewCv(Context context) {
        this(context, null);
    }

    public void needAlpha(boolean z4) {
        this.mNeedAlpha = z4;
        setAlpha(z4 ? 0.75f : 1.0f);
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        if (z4 && isActivated()) {
            setTextColor(d.f10231c.a(R.color.withe_cv, a.f10219f.h()));
        }
    }

    @Override // android.view.View
    public void setActivated(boolean z4) {
        Typeface typefaceDefaultFromStyle;
        int i10;
        if (this.mDotDrawable == null) {
            this.mDotDrawable = new DotDrawable(getContext());
        }
        setTextColor(d.f10231c.a(R.color.withe_cv, a.f10219f.h()));
        setAlpha((!this.mNeedAlpha || z4) ? 1.0f : 0.75f);
        this.mDotDrawable.setBoundScale(1.0f);
        if (z4) {
            if (C3290b.U()) {
                setCompoundDrawables(null, null, this.mDotDrawable, null);
                setCompoundDrawablePadding(getResources().getDimensionPixelSize(R.dimen.cf8));
                setPadding(0, 0, 0, 0);
            } else {
                setCompoundDrawables(null, null, null, this.mDotDrawable);
                setCompoundDrawablePadding(-3);
            }
            typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
            this.mDotDrawable.setBoundScale(getResources().getConfiguration().fontScale);
            this.mDotDrawable.show();
            i10 = 700;
        } else {
            setCompoundDrawables(null, null, null, null);
            if (C3290b.U()) {
                setPadding(0, 0, getResources().getDimensionPixelSize(R.dimen.d5e), 0);
            }
            typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
            this.mDotDrawable.hide();
            i10 = LongExposureModule.NEXT_UPDATE_DELAY;
        }
        C2634a.i(this, typefaceDefaultFromStyle, i10);
        super.setActivated(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TextViewCv(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TextViewCv(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
