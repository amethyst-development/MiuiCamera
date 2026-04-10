package miuix.appcompat.internal.app.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.widget.TextView;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f25267a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25268c;
    public ValueAnimator d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25269f;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            p pVar = p.this;
            pVar.e = iIntValue;
            pVar.invalidate();
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            p pVar = p.this;
            pVar.e = pVar.getWidth();
        }
    }

    public final void a() {
        ColorStateList textColors = getTextColors();
        this.f25267a = textColors;
        this.b = textColors.getColorForState(TextView.ENABLED_STATE_SET, getResources().getColor(C3113a.e.miuix_appcompat_action_bar_tab_text_color_normal_light));
        this.f25268c = this.f25267a.getColorForState(TextView.ENABLED_SELECTED_STATE_SET, getResources().getColor(C3113a.e.miuix_appcompat_action_bar_tab_text_color_selected_light));
    }

    public final void b(boolean z4) {
        int width;
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator == null) {
            this.d = new ValueAnimator();
        } else {
            valueAnimator.cancel();
        }
        this.f25269f = z4;
        int width2 = 0;
        if (z4) {
            width = getWidth();
        } else {
            width2 = getWidth();
            width = 0;
        }
        this.d.setIntValues(width2, width);
        this.d.setDuration(200L);
        this.d.addUpdateListener(new a());
        this.d.addListener(new b());
        this.d.start();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int scrollX;
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            super.onDraw(canvas);
            return;
        }
        int i10 = ((!this.f25269f || isSelected()) && (this.f25269f || !isSelected())) ? this.f25268c : this.b;
        setTextColor(i10);
        boolean z4 = getLayoutDirection() == 1;
        int scrollX2 = this.e;
        int height = getHeight();
        if (z4) {
            scrollX = getScrollX();
            scrollX2 += getScrollX();
        } else {
            scrollX = 0;
        }
        canvas.save();
        canvas.clipRect(scrollX, 0, scrollX2, height);
        super.onDraw(canvas);
        canvas.restore();
        int i11 = this.b;
        if (i10 == i11) {
            i10 = this.f25268c;
        } else if (i10 == this.f25268c) {
            i10 = i11;
        }
        setTextColor(i10);
        int scrollX3 = this.e;
        int width = getWidth();
        if (z4) {
            scrollX3 += getScrollX();
            width += getScrollX();
        }
        canvas.save();
        canvas.clipRect(scrollX3, 0, width, height);
        super.onDraw(canvas);
        canvas.restore();
        setTextColor(this.f25267a);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        a();
    }
}
