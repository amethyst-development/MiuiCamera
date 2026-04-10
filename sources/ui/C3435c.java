package ui;

import Ih.o;
import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import miuix.popupwidget.internal.widget.ArrowPopupView;
import miuix.view.HapticCompat;
import qi.C3197a;

/* JADX INFO: renamed from: ui.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3435c extends C3433a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayout f28846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f28849i;

    /* JADX INFO: renamed from: ui.c$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C3435c.this.a();
        }
    }

    public C3435c(Context context) {
        super(context);
        this.f28848h = 0;
        this.f28849i = new a();
    }

    @Override // ui.C3433a
    public final void d(int i10, View view, int i11) {
        this.f28843a.setAnchor(view);
        ArrowPopupView arrowPopupView = this.f28843a;
        arrowPopupView.f26143j = i10;
        arrowPopupView.f26145k = i11;
        showAtLocation(view, 8388659, 0, 0);
        this.f28843a.setAutoDismiss(this.d);
        ArrowPopupView arrowPopupView2 = this.f28843a;
        arrowPopupView2.invalidate();
        arrowPopupView2.getViewTreeObserver().addOnPreDrawListener(new ti.c(arrowPopupView2));
    }

    public final void e(int i10) {
        String[] strArrSplit;
        Context context = this.b;
        String string = context.getString(i10);
        if (TextUtils.isEmpty(string) || (strArrSplit = string.split("\n")) == null || strArrSplit.length == 0) {
            return;
        }
        Point point = new Point();
        o.d(context, point);
        for (String str : strArrSplit) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(context, null, C3197a.guidePopupTextStyle);
            appCompatTextView.setMaxWidth(context.getResources().getDimensionPixelSize(qi.c.miuix_popup_guide_text_view_max_width));
            appCompatTextView.setText(str);
            appCompatTextView.setTextDirection(5);
            appCompatTextView.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
            this.f28848h = Math.max(this.f28848h, new int[]{appCompatTextView.getMeasuredHeight(), appCompatTextView.getMeasuredWidth()}[1]);
            this.f28846f.addView(appCompatTextView);
        }
    }

    public final void f(View view, int i10, int i11, boolean z4) {
        this.d = z4;
        d(i10, view, i11);
        if (z4) {
            this.f28843a.postDelayed(this.f28849i, this.f28847g);
        }
        if (HapticCompat.f26590a.equals("2.0")) {
            return;
        }
        HapticCompat.performHapticFeedback(view, miuix.view.g.f26614o);
    }
}
