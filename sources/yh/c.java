package yh;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends d {
    public final boolean d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f30519f;

    public c(Context context, int i10) {
        super(context, i10);
        this.e = getTextSize();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, C3113a.m.CollapseTitleView, i10, 0);
        this.d = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.CollapseTitleView_smallTextSizeEnabled, true);
        this.f30519f = typedArrayObtainStyledAttributes.getDimensionPixelSize(C3113a.m.CollapseTitleView_smallTextSize, context.getResources().getDimensionPixelSize(C3113a.f.miuix_font_size_headline1));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.d) {
            float f10 = this.e;
            float f11 = this.f30519f;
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        this.e = getTextSize();
    }

    @Override // android.widget.TextView
    public void setTextSize(float f10) {
        super.setTextSize(f10);
        this.e = getTextSize();
    }
}
