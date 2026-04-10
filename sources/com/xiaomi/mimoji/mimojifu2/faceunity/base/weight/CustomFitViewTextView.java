package com.xiaomi.mimoji.mimojifu2.faceunity.base.weight;

import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: loaded from: classes6.dex */
public class CustomFitViewTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19485a;

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        TextPaint paint = getPaint();
        float textSize = getTextSize();
        float fMeasureText = paint.measureText(getText().toString().trim());
        int i10 = this.f19485a;
        if (fMeasureText > i10) {
            float f10 = i10 / (fMeasureText / textSize);
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            setTextSize(0, f10);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f19485a = View.MeasureSpec.getSize(i10);
    }
}
