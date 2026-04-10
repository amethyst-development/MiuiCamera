package miuix.internal.widget;

import Ih.k;
import Ih.o;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Point;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import ii.C2780a;
import ii.C2781b;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class AlertActionSheetPanel extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25697a;
    public final Point b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f25698c;
    public int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f25700g;

    public AlertActionSheetPanel(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Point point = new Point();
        this.b = point;
        this.f25698c = context;
        this.f25697a = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_sheet_content_separate_item_margin_top);
        o.c((WindowManager) context.getSystemService("window"), context, point);
        this.f25699f = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_freeform_bottom_height_phone_t);
        this.e = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_freeform_bottom_height_tablet_t);
        this.f25700g = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_width_margin);
        this.d = (int) (point.y * 0.7f);
    }

    private int getAvailableMaxHeightInFreeForm() {
        int i10;
        int i11;
        int i12 = Build.VERSION.SDK_INT;
        WindowInsets rootWindowInsets = getRootWindowInsets();
        if (rootWindowInsets == null || i12 < 30) {
            i10 = 0;
            i11 = 0;
        } else {
            Insets insets = rootWindowInsets.getInsets(WindowInsets.Type.systemBars());
            i10 = insets.top;
            i11 = insets.bottom;
        }
        if (i10 == 0) {
            i10 = (C2780a.b ? this.e : this.f25699f) + this.f25700g;
        }
        if (i11 == 0) {
            i11 = (C2780a.b ? this.e : this.f25699f) + this.f25700g;
        }
        return Ih.a.e(this.f25698c).y - (i10 + i11);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        o.b(this.f25698c, this.b);
        this.d = (int) (r2.y * 0.7f);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        int measuredHeight;
        int size = View.MeasureSpec.getSize(i11);
        boolean z4 = C2780a.f22801g;
        Context context = this.f25698c;
        int measuredHeight2 = 0;
        boolean z7 = z4 && C2781b.c(context);
        Point point = this.b;
        int i13 = point.y;
        boolean z10 = i13 > point.x;
        boolean z11 = k.q(context, (float) i13) >= 500;
        if (Ih.a.f(context)) {
            i11 = View.MeasureSpec.makeMeasureSpec(getAvailableMaxHeightInFreeForm(), Integer.MIN_VALUE);
        } else if (!z7 && ((z10 || z11) && size > (i12 = this.d))) {
            i11 = View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (getChildCount() >= 2) {
            viewGroup = (ViewGroup) getChildAt(0);
            viewGroup2 = (ViewGroup) getChildAt(1);
        } else {
            viewGroup = null;
            viewGroup2 = null;
        }
        int i14 = this.f25697a;
        if (viewGroup2 != null) {
            measureChild(viewGroup2, i10, i11);
            measuredHeight = viewGroup2.getMeasuredHeight();
            i14 += measuredHeight;
        } else {
            measuredHeight = 0;
        }
        if (viewGroup != null) {
            measureChild(viewGroup, i10, i11);
            measuredHeight2 = viewGroup.getMeasuredHeight();
        }
        int i15 = this.f25697a;
        if (measuredHeight2 + measuredHeight + i15 <= size2 || viewGroup == null) {
            return;
        }
        viewGroup.measure(i10, View.MeasureSpec.makeMeasureSpec((size2 - measuredHeight) - i15, 1073741824));
        setMeasuredDimension(getMeasuredWidth(), viewGroup.getMeasuredHeight() + i14);
    }
}
