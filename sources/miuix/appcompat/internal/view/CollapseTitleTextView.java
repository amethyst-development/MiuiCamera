package miuix.appcompat.internal.view;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class CollapseTitleTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25278a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f25279c;

    public CollapseTitleTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.textViewStyle);
        this.b = getTextSize();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C3113a.m.CollapseTitleView, R.attr.textViewStyle, 0);
        this.f25278a = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.CollapseTitleView_smallTextSizeEnabled, true);
        this.f25279c = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.CollapseTitleView_smallTextSize, context.getResources().getDimensionPixelSize(C3113a.f.miuix_font_size_headline1));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.f25278a) {
            float f10 = this.b;
            float f11 = this.f25279c;
            if (f10 > f11) {
                setTextSize(0, f10);
                super.onMeasure(i10, i11);
                Layout layout = getLayout();
                int lineCount = layout.getLineCount();
                if (getMaxLines() <= 0 || lineCount <= getMaxLines()) {
                    for (int i12 = 0; i12 < lineCount; i12++) {
                        if (layout.getEllipsisCount(i12) <= 0) {
                        }
                    }
                    return;
                }
                setTextSize(0, f11);
                super.onMeasure(i10, i11);
                return;
            }
        }
        super.onMeasure(i10, i11);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        this.b = getTextSize();
    }

    @Override // android.widget.TextView
    public void setTextSize(float f10) {
        super.setTextSize(f10);
        this.b = getTextSize();
    }
}
