package com.android.camera2.compat.theme.custom.mm.cinemaster.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import com.android.camera.R;
import com.android.camera.ui.VerticalLabelView;

/* JADX INFO: loaded from: classes2.dex */
public class StrokeTextView extends VerticalLabelView {
    private VerticalLabelView outlineTextView;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public StrokeTextView(Context context) {
        super(context);
        this.outlineTextView = null;
        this.outlineTextView = new VerticalLabelView(context);
        init();
    }

    public void init() {
        TextPaint paint = this.outlineTextView.getPaint();
        paint.setStrokeWidth(2.0f);
        paint.setStyle(Paint.Style.STROKE);
        this.outlineTextView.setTextColor(ContextCompat.getColor(getContext(), R.color.monitor_magic_device_camera_param_text_stroke_color));
        this.outlineTextView.setGravity(getGravity());
        this.outlineTextView.setDirection(getDirection());
    }

    @Override // com.android.camera.ui.VerticalLabelView, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        this.outlineTextView.draw(canvas);
        super.onDraw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        this.outlineTextView.layout(i10, i11, i12, i13);
    }

    @Override // com.android.camera.ui.VerticalLabelView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        CharSequence text = this.outlineTextView.getText();
        if (text == null || !text.equals(getText())) {
            this.outlineTextView.setText(getText());
            postInvalidate();
        }
        this.outlineTextView.measure(i10, i11);
    }

    @Override // com.android.camera.ui.VerticalLabelView
    public void setDirection(int i10) {
        VerticalLabelView verticalLabelView = this.outlineTextView;
        if (verticalLabelView != null) {
            verticalLabelView.setDirection(i10);
        }
        super.setDirection(i10);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        this.outlineTextView.setLayoutParams(layoutParams);
    }

    public void setStrokeColor(int i10) {
        VerticalLabelView verticalLabelView = this.outlineTextView;
        if (verticalLabelView != null) {
            verticalLabelView.setTextColor(ContextCompat.getColor(getContext(), i10));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.TextView
    public void setTextSize(float f10) {
        super.setTextSize(f10);
        this.outlineTextView.setTextSize(f10);
        postInvalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        this.outlineTextView.setTextSize(i10, f10);
        postInvalidate();
    }

    public StrokeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.outlineTextView = null;
        this.outlineTextView = new VerticalLabelView(context, attributeSet);
        init();
    }

    public StrokeTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.outlineTextView = null;
        this.outlineTextView = new VerticalLabelView(context, attributeSet, i10);
        init();
    }
}
