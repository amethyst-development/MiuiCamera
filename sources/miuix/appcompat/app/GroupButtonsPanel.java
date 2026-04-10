package miuix.appcompat.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import dc.RunnableC2236a;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class GroupButtonsPanel extends FrameLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f24603j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24604a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24605c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24606f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayout f24607g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RunnableC2236a f24608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f24609i;

    public GroupButtonsPanel(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24609i = true;
        this.f24604a = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_button_max_width);
        this.b = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_group_buttons_divider_size);
        this.e = getPaddingBottom();
        this.f24605c = getPaddingLeft();
        this.d = getPaddingRight();
        this.f24608h = new RunnableC2236a(this, 3);
        Zh.h.a(this, new Sc.f(this, 5));
    }

    public final void a(int i10) {
        for (int i11 = 0; i11 < this.f24607g.getChildCount(); i11++) {
            View childAt = this.f24607g.getChildAt(i11);
            if ((childAt instanceof Button) && childAt.getVisibility() == 0) {
                Button button = (Button) childAt;
                button.setTextSize(2, 17.0f);
                if (((int) button.getPaint().measureText(button.getText().toString())) > Math.min(i10, Math.max(0, (button.getMaxWidth() - button.getPaddingStart()) - button.getPaddingEnd()))) {
                    for (int i12 = 0; i12 < this.f24607g.getChildCount(); i12++) {
                        View childAt2 = this.f24607g.getChildAt(i12);
                        if (childAt2 instanceof Button) {
                            ((Button) childAt2).setTextSize(2, 14.0f);
                        }
                    }
                    return;
                }
            }
        }
    }

    public int getContentVisibleChildCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f24607g.getChildCount(); i11++) {
            if (this.f24607g.getChildAt(i11).getVisibility() != 8) {
                i10++;
            }
        }
        return i10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RunnableC2236a runnableC2236a = this.f24608h;
        if (runnableC2236a != null) {
            removeCallbacks(runnableC2236a);
            this.f24608h = null;
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f24607g = (LinearLayout) getChildAt(0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z4 = this.f24607g.getOrientation() == 1;
        int size = (View.MeasureSpec.getSize(i10) - this.f24605c) - this.d;
        int iMin = Math.min(this.f24604a, size);
        int i12 = this.f24604a;
        if (i12 < size && !z4) {
            this.f24606f = (size - i12) / 2;
        }
        if (z4) {
            a(iMin);
        } else {
            int contentVisibleChildCount = getContentVisibleChildCount();
            if (contentVisibleChildCount >= 1) {
                a((iMin - ((contentVisibleChildCount - 1) * this.b)) / contentVisibleChildCount);
            }
        }
        super.onMeasure(i10, i11);
        int i13 = this.f24606f;
        if (i13 > 0) {
            measureChild(this.f24607g, View.MeasureSpec.makeMeasureSpec((size - (i13 * 2)) + this.f24605c + this.d, View.MeasureSpec.getMode(i10)), i11);
        }
    }

    public void setHandleWindowInsetsEnabled(boolean z4) {
        if (this.f24609i != z4) {
            this.f24609i = z4;
        }
    }
}
