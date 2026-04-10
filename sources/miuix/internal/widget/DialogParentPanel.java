package miuix.internal.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import oh.C3113a;
import qh.C3196a;

/* JADX INFO: loaded from: classes6.dex */
public class DialogParentPanel extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3196a f25706a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f25707c;
    public View d;
    public View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f25708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public LinearLayout f25709g;

    public DialogParentPanel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C3196a c3196a = new C3196a(context, attributeSet);
        this.f25706a = c3196a;
        c3196a.d = true;
    }

    public static ConstraintLayout.LayoutParams b(View view) {
        if (view != null) {
            return (ConstraintLayout.LayoutParams) view.getLayoutParams();
        }
        Log.d("DialogParentPanel", "Child View is null!");
        return new ConstraintLayout.LayoutParams(0, 0);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f25706a.b();
        ConstraintLayout.LayoutParams layoutParamsB = b(this.f25708f);
        ConstraintLayout.LayoutParams layoutParamsB2 = b(this.f25707c);
        ConstraintLayout.LayoutParams layoutParamsB3 = b(this.d);
        ConstraintLayout.LayoutParams layoutParamsB4 = b(this.e);
        if (this.b) {
            this.f25709g.setOrientation(1);
            layoutParamsB2.matchConstraintPercentWidth = 0.5f;
            layoutParamsB2.startToStart = 0;
            layoutParamsB2.topToTop = 0;
            layoutParamsB2.endToEnd = -1;
            layoutParamsB3.matchConstraintPercentWidth = 0.5f;
            layoutParamsB3.startToStart = 0;
            layoutParamsB3.endToEnd = -1;
            layoutParamsB3.topToBottom = C3113a.h.topPanel;
            ((ViewGroup.MarginLayoutParams) layoutParamsB3).height = 0;
            layoutParamsB3.constrainedHeight = false;
            layoutParamsB3.matchConstraintDefaultHeight = 0;
            layoutParamsB4.matchConstraintPercentWidth = 0.5f;
            layoutParamsB4.startToStart = 0;
            layoutParamsB4.topToBottom = C3113a.h.contentPanel;
            layoutParamsB4.endToEnd = -1;
            layoutParamsB4.bottomToTop = -1;
            layoutParamsB4.bottomToBottom = 0;
            ((ViewGroup.MarginLayoutParams) layoutParamsB4).height = 0;
            layoutParamsB4.constrainedHeight = false;
            layoutParamsB4.matchConstraintDefaultHeight = 0;
            layoutParamsB.matchConstraintPercentWidth = 0.5f;
            layoutParamsB.startToStart = -1;
            layoutParamsB.topToBottom = -1;
            layoutParamsB.endToEnd = 0;
            layoutParamsB.topToTop = 0;
            layoutParamsB.bottomToBottom = 0;
        } else {
            this.f25709g.setOrientation(0);
            layoutParamsB2.matchConstraintPercentWidth = 1.0f;
            layoutParamsB2.startToStart = 0;
            layoutParamsB2.endToEnd = 0;
            layoutParamsB2.topToTop = 0;
            layoutParamsB3.matchConstraintPercentWidth = 1.0f;
            layoutParamsB3.constrainedHeight = true;
            ((ViewGroup.MarginLayoutParams) layoutParamsB3).height = -2;
            layoutParamsB3.startToStart = 0;
            layoutParamsB3.endToEnd = 0;
            layoutParamsB4.matchConstraintPercentWidth = 1.0f;
            layoutParamsB4.constrainedHeight = true;
            ((ViewGroup.MarginLayoutParams) layoutParamsB4).height = -2;
            layoutParamsB4.startToStart = 0;
            layoutParamsB4.endToEnd = 0;
            layoutParamsB4.bottomToTop = C3113a.h.buttonPanel;
            layoutParamsB.matchConstraintPercentWidth = 1.0f;
            layoutParamsB.startToStart = 0;
            layoutParamsB.endToEnd = 0;
            layoutParamsB.startToEnd = -1;
            layoutParamsB.topToTop = -1;
            layoutParamsB.topToBottom = C3113a.h.customPanel;
            layoutParamsB.bottomToBottom = 0;
        }
        this.f25708f.setLayoutParams(layoutParamsB);
        this.f25707c.setLayoutParams(layoutParamsB2);
        this.d.setLayoutParams(layoutParamsB3);
        this.e.setLayoutParams(layoutParamsB4);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f25708f = findViewById(C3113a.h.buttonPanel);
        this.f25707c = findViewById(C3113a.h.topPanel);
        this.d = findViewById(C3113a.h.contentPanel);
        this.e = findViewById(C3113a.h.customPanel);
        this.f25709g = (LinearLayout) findViewById(C3113a.h.buttonGroup);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        C3196a c3196a = this.f25706a;
        int iA = c3196a.a(i11, false, c3196a.f27768h, c3196a.f27766f, c3196a.f27771k, c3196a.f27772l);
        if (this.b) {
            iA = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(iA), 1073741824);
        }
        super.onMeasure(c3196a.a(i10, true, c3196a.e, c3196a.f27767g, c3196a.f27769i, c3196a.f27770j), iA);
    }

    public void setShouldAdjustLayout(boolean z4) {
        this.b = z4;
    }
}
