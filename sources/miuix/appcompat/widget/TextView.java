package miuix.appcompat.widget;

import android.content.res.ColorStateList;
import androidx.appcompat.widget.AppCompatTextView;
import miuix.animation.property.ColorProperty;

/* JADX INFO: loaded from: classes6.dex */
public class TextView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25590a;

    public class a extends ColorProperty<TextView> {
        @Override // miuix.animation.property.ColorProperty, miuix.animation.property.IIntValueProperty
        public final int getIntValue(Object obj) {
            return ((TextView) obj).getCurrentTextColorInAnim();
        }

        @Override // miuix.animation.property.ColorProperty, miuix.animation.property.IIntValueProperty
        public final void setIntValue(Object obj, int i10) {
            TextView textView = (TextView) obj;
            super.setIntValue(textView, i10);
            textView.setCurrentTextColorInAnim(i10);
        }
    }

    static {
        new a("textColorInAnim");
    }

    public int getCurrentTextColorInAnim() {
        return this.f25590a;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(null);
    }

    public void setCurrentTextColorInAnim(int i10) {
        if (this.f25590a != i10) {
            this.f25590a = i10;
            super.setTextColor(i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }
}
