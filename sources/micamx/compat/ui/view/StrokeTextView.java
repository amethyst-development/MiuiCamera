package micamx.compat.ui.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010¨\u0006\u001e"}, d2 = {"Lmicamx/compat/ui/view/StrokeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "", "a", "Z", "getDrawStroke", "()Z", "setDrawStroke", "(Z)V", "drawStroke", "", "b", "I", "getStrokeColor", "()I", "setStrokeColor", "(I)V", "strokeColor", "", "c", "F", "getStrokeWidth", "()F", "setStrokeWidth", "(F)V", "strokeWidth", "d", "getTextViewColor", "setTextViewColor", "textViewColor", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class StrokeTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public boolean drawStroke;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int strokeColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public float strokeWidth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int textViewColor;

    public final boolean getDrawStroke() {
        return this.drawStroke;
    }

    public final int getStrokeColor() {
        return this.strokeColor;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final int getTextViewColor() {
        return this.textViewColor;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        l.f(canvas, "canvas");
        if (this.drawStroke) {
            getPaint().setStyle(Paint.Style.STROKE);
            getPaint().setStrokeWidth(this.strokeWidth);
            setTextColor(this.strokeColor);
            super.onDraw(canvas);
            getPaint().setStyle(Paint.Style.FILL);
            setTextColor(this.textViewColor);
        }
        super.onDraw(canvas);
    }

    public final void setDrawStroke(boolean z4) {
        this.drawStroke = z4;
    }

    public final void setStrokeColor(int i10) {
        this.strokeColor = i10;
    }

    public final void setStrokeWidth(float f10) {
        this.strokeWidth = f10;
    }

    public final void setTextViewColor(int i10) {
        this.textViewColor = i10;
    }
}
