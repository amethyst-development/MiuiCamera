package com.xiaomi.mimoji.gif;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.EditText;
import android.widget.TextView;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"AppCompatCustomView"})
public class AdaptiveEditText extends EditText {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f19456a;
    public float b;

    public AdaptiveEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19456a = 1.0f;
    }

    @JacocoForceIgnore
    public void setMaxFontScale(float f10) {
        this.f19456a = f10;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        float f10 = getResources().getConfiguration().fontScale;
        if (f10 > this.f19456a) {
            if (this.b == 0.0f) {
                this.b = (this.f19456a / f10) * getTextSize();
            }
            setTextSize(0, this.b);
            Log.i("MIMOJI_AdaptiveEditText", "setText:  mMaxFontScale :" + this.f19456a + "   mRealFontScale : " + this.b, new Object[0]);
        }
    }
}
