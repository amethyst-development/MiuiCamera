package com.android.camera2.compat.theme.custom.cv.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class AdaptiveTextViewCv extends AppCompatTextView {
    public static final String TAG = " AdaptiveTv";
    private float mMaxFontScale;
    private float mRealFontScale;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @JacocoForceIgnore
    public AdaptiveTextViewCv(Context context) {
        super(context);
        this.mMaxFontScale = 1.4f;
        this.mRealFontScale = 0.0f;
    }

    @Override // android.view.View
    public boolean isFocused() {
        return true;
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    @JacocoForceIgnore
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 == 66 || i10 == 27 || i10 == 88 || i10 == 87 || i10 == 24 || i10 == 25) {
            return false;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        if (this.mMaxFontScale > 0.0f) {
            float f10 = getResources().getConfiguration().fontScale;
            if (f10 >= this.mMaxFontScale) {
                if (this.mRealFontScale == 0.0f) {
                    this.mRealFontScale = (this.mMaxFontScale / f10) * getTextSize();
                }
                setTextSize(0, this.mRealFontScale);
                Log.i(" AdaptiveTv", "setText:  mMaxFontScale :" + this.mMaxFontScale + "   mRealFontScale : " + this.mRealFontScale, new Object[0]);
            }
        }
    }

    public AdaptiveTextViewCv(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMaxFontScale = 1.4f;
        this.mRealFontScale = 0.0f;
    }

    @JacocoForceIgnore
    public AdaptiveTextViewCv(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mMaxFontScale = 1.4f;
        this.mRealFontScale = 0.0f;
    }
}
