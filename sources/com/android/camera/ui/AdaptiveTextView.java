package com.android.camera.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.TextView;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class AdaptiveTextView extends TextView {
    private static final float MAX_FONT_SCALE = 1.4f;
    private static final float MIN_FONT_SCALE = 0.86f;
    public static final String TAG = " AdaptiveTv";
    private boolean mFocusTrueForever;
    private float mRealFontScale;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AdaptiveTextView(Context context) {
        super(context);
        this.mRealFontScale = 0.0f;
        this.mFocusTrueForever = true;
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (getTextSizeUnit() != 2) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Sb.i.AdaptiveTextView);
        float f10 = typedArrayObtainStyledAttributes.getFloat(Sb.i.AdaptiveTextView_maxFontScale, MAX_FONT_SCALE);
        float f11 = typedArrayObtainStyledAttributes.getFloat(Sb.i.AdaptiveTextView_minFontScale, MIN_FONT_SCALE);
        this.mFocusTrueForever = typedArrayObtainStyledAttributes.getBoolean(Sb.i.AdaptiveTextView_focusTrueForever, true);
        typedArrayObtainStyledAttributes.recycle();
        float f12 = getResources().getConfiguration().fontScale;
        if (f12 <= f11) {
            if (this.mRealFontScale == 0.0f) {
                this.mRealFontScale = (getTextSize() * f11) / f12;
            }
            setTextSize(0, this.mRealFontScale);
        }
        if (f12 >= f10) {
            if (this.mRealFontScale == 0.0f) {
                this.mRealFontScale = (getTextSize() * f10) / f12;
            }
            setTextSize(0, this.mRealFontScale);
        }
        StringBuilder sbJ = K2.j.j("maxFontScale=", f10, " minFontScale=", f11, " mRealFontScale=");
        sbJ.append(this.mRealFontScale);
        Log.i(" AdaptiveTv", sbJ.toString(), new Object[0]);
    }

    @Override // android.view.View
    public boolean isFocused() {
        if (this.mFocusTrueForever) {
            return true;
        }
        return super.isFocused();
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    @JacocoForceIgnore
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 == 66 || i10 == 27 || i10 == 88 || i10 == 87 || i10 == 24 || i10 == 25) {
            return false;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    public void setCustomText(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder;
        if (charSequence == null) {
            return;
        }
        int textSize = (int) getTextSize();
        getMeasuredHeight();
        if (charSequence instanceof SpannableStringBuilder) {
            spannableStringBuilder = (SpannableStringBuilder) charSequence;
            spannableStringBuilder.setSpan(new C1587s(textSize), 0, charSequence.length(), 33);
        } else {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.setSpan(new C1587s(textSize), 0, charSequence.length(), 33);
        }
        setText(spannableStringBuilder);
    }

    public AdaptiveTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRealFontScale = 0.0f;
        this.mFocusTrueForever = true;
        init(context, attributeSet);
    }

    public AdaptiveTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mRealFontScale = 0.0f;
        this.mFocusTrueForever = true;
        init(context, attributeSet);
    }

    public AdaptiveTextView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mRealFontScale = 0.0f;
        this.mFocusTrueForever = true;
        init(context, attributeSet);
    }
}
