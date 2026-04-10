package miuix.pickerwidget.widget;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import li.e;

/* JADX INFO: loaded from: classes6.dex */
public class NumberPickerGroup extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f26074a;

    public NumberPickerGroup(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26074a = new Paint();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        float displayedMaxTextWidth;
        float originalLabelWidth;
        super.onMeasure(i10, i11);
        if (getOrientation() == 0) {
            int childCount = getChildCount();
            int measuredWidth = 0;
            float fMax = 0.0f;
            float f10 = 0.0f;
            float marginLabelLeft = 0.0f;
            float displayedMaxTextWidth2 = 0.0f;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt instanceof NumberPicker) {
                    NumberPicker numberPicker = (NumberPicker) childAt;
                    displayedMaxTextWidth2 += numberPicker.getDisplayedMaxTextWidth();
                    float originalLabelWidth2 = numberPicker.getOriginalLabelWidth();
                    if (originalLabelWidth2 > 0.0f) {
                        f10 += originalLabelWidth2;
                        marginLabelLeft += numberPicker.getMarginLabelLeft();
                    }
                    fMax = Math.max(fMax, numberPicker.getOriginTextSizeHighlight());
                } else {
                    measuredWidth += childAt.getMeasuredWidth();
                }
            }
            Paint paint = this.f26074a;
            paint.setTextSize(fMax);
            float fMeasureText = paint.measureText("    ");
            float f11 = displayedMaxTextWidth2 + (f10 * 2.0f) + fMeasureText;
            float measuredWidth2 = (getMeasuredWidth() - measuredWidth) - (marginLabelLeft * 2.0f);
            float f12 = measuredWidth2 / f11;
            float f13 = f12 < 1.0f ? f12 * fMax : fMax;
            if (f13 <= fMax) {
                for (int i13 = 0; i13 < childCount; i13++) {
                    View childAt2 = getChildAt(i13);
                    if (childAt2 instanceof NumberPicker) {
                        NumberPicker numberPicker2 = (NumberPicker) childAt2;
                        numberPicker2.setTextSizeHighlight((int) f13);
                        numberPicker2.setTextSizeHint((int) ((numberPicker2.getOriginTextSizeHint() * f13) / fMax));
                        float marginLabelLeft2 = numberPicker2.getOriginalLabelWidth() > 0.0f ? numberPicker2.getMarginLabelLeft() * 2 : 0.0f;
                        if (numberPicker2.getId() == e.day) {
                            displayedMaxTextWidth = numberPicker2.getDisplayedMaxTextWidth() + fMeasureText;
                            originalLabelWidth = numberPicker2.getOriginalLabelWidth();
                        } else {
                            displayedMaxTextWidth = numberPicker2.getDisplayedMaxTextWidth();
                            originalLabelWidth = numberPicker2.getOriginalLabelWidth();
                        }
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (((((originalLabelWidth * 2.0f) + displayedMaxTextWidth) * measuredWidth2) / f11) + marginLabelLeft2), 1073741824), View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824));
                    }
                }
            }
        }
    }
}
