package miuix.appcompat.internal.app.widget;

import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import miuix.appcompat.internal.app.widget.ScrollingTabContainerView;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends ScrollingTabContainerView {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f25265q;

    @Override // miuix.appcompat.internal.app.widget.ScrollingTabContainerView
    public int getDefaultTabTextStyle() {
        return C3113a.c.actionBarTabTextExpandStyle;
    }

    @Override // miuix.appcompat.internal.app.widget.ScrollingTabContainerView
    public int getTabBarLayoutRes() {
        return C3113a.j.miuix_appcompat_action_bar_tabbar_expand;
    }

    @Override // miuix.appcompat.internal.app.widget.ScrollingTabContainerView
    public int getTabContainerHeight() {
        return -2;
    }

    @Override // miuix.appcompat.internal.app.widget.ScrollingTabContainerView
    public int getTabViewLayoutRes() {
        return C3113a.j.miuix_appcompat_action_bar_tab_expand;
    }

    @Override // miuix.appcompat.internal.app.widget.ScrollingTabContainerView
    public int getTabViewMarginHorizontal() {
        return getContext().getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_tab_expand_margin);
    }

    @Override // miuix.appcompat.internal.app.widget.ScrollingTabContainerView
    public final void m(p pVar) {
        if (Ec.a.j() <= 1) {
            Ag.c.l(pVar);
        }
    }

    @Override // miuix.appcompat.internal.app.widget.ScrollingTabContainerView, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        LinearLayout linearLayout;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i10), 0);
        int[] iArr = this.f25265q;
        int i12 = iArr[0];
        int tabViewMarginHorizontal = getTabViewMarginHorizontal();
        int i13 = 0;
        while (true) {
            int length = iArr.length;
            linearLayout = this.f25119f;
            if (i13 >= length) {
                break;
            }
            i12 = iArr[i13];
            TextPaint textPaint = null;
            int iMeasureText = 0;
            for (int i14 = 0; i14 < linearLayout.getChildCount(); i14++) {
                TextView textView = ((ScrollingTabContainerView.TabView) linearLayout.getChildAt(i14)).getTextView();
                if (textView != null) {
                    if (textPaint == null) {
                        textPaint = new TextPaint(textView.getPaint());
                        iMeasureText += tabViewMarginHorizontal;
                    }
                    textPaint.setTextSize(i12);
                    iMeasureText = (int) (textPaint.measureText(textView.getText().toString()) + iMeasureText);
                }
            }
            if (iMeasureText <= Math.max(getMeasuredWidth(), View.MeasureSpec.getSize(iMakeMeasureSpec))) {
                break;
            } else {
                i13++;
            }
        }
        for (int i15 = 0; i15 < linearLayout.getChildCount(); i15++) {
            TextView textView2 = ((ScrollingTabContainerView.TabView) linearLayout.getChildAt(i15)).getTextView();
            if (textView2 != null) {
                textView2.setTextSize(0, i12);
            }
        }
        super.onMeasure(i10, i11);
    }
}
