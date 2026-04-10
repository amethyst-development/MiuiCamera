package miuix.appcompat.internal.widget;

import Ih.a;
import Ih.k;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import miuix.internal.widget.GroupButton;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class DialogButtonPanel extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25474a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25475c;
    public boolean d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25479i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25480j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f25481k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f25482l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f25483m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f25484n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f25485o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f25486p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f25487q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Context f25488r;

    public DialogButtonPanel(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f25475c = 0;
        this.d = false;
        this.f25479i = false;
        this.f25481k = 17.0f;
        this.f25483m = new ArrayList();
        this.f25484n = new ArrayList();
        this.f25485o = new ArrayList();
        this.f25486p = false;
        this.f25487q = false;
        this.f25488r = context;
        Resources resources = getResources();
        this.b = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_dialog_button_panel_horizontal_margin);
        this.e = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_dialog_btn_margin_horizontal);
        this.f25476f = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_dialog_btn_margin_vertical);
        this.f25477g = resources.getDimensionPixelOffset(C3113a.f.miuix_appcompat_button_height);
        this.f25474a = resources.getConfiguration().densityDpi;
    }

    public static boolean a(TextView textView, int i10) {
        return ((int) textView.getPaint().measureText(textView.getText().toString())) > (i10 - textView.getPaddingStart()) - textView.getPaddingEnd();
    }

    public int getButtonFullyVisibleHeight() {
        return this.f25480j;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i10 = this.f25474a;
        int i11 = configuration.densityDpi;
        if (i10 != i11) {
            this.f25474a = i11;
            float f10 = (i11 * 1.0f) / i10;
            this.b = (int) (this.b * f10);
            this.e = (int) (this.e * f10);
            this.f25476f = (int) (this.f25476f * f10);
            this.f25477g = (int) (this.f25477g * f10);
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt instanceof TextView) {
                    ((TextView) childAt).setTextSize(2, this.f25481k);
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        if (this.f25482l) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        boolean z7 = (((float) this.f25480j) * 1.0f) / ((float) Math.max(a.e(this.f25488r).y, 1)) >= 0.4f;
        if (viewGroup == null || !z7 || (viewGroup instanceof NestedScrollViewExpander) || !(viewGroup instanceof DialogParentPanel2)) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(C3113a.h.contentPanel);
        viewGroup.removeView(this);
        if (viewGroup2 != null) {
            viewGroup2.addView(this);
            ((NestedScrollViewExpander) viewGroup2).setExpandView(null);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z4;
        int size = View.MeasureSpec.getSize(i10);
        int paddingStart = (size - getPaddingStart()) - getPaddingEnd();
        if (this.f25478h) {
            z4 = true;
            break;
        }
        int childCount = getChildCount();
        int i12 = childCount;
        for (int i13 = childCount - 1; i13 >= 0; i13--) {
            if (getChildAt(i13).getVisibility() == 8) {
                i12--;
            }
        }
        if (i12 >= 2) {
            if (i12 < 3) {
                int i14 = (paddingStart - this.e) / 2;
                for (int i15 = 0; i15 < childCount; i15++) {
                    View childAt = getChildAt(i15);
                    if (!(childAt instanceof TextView) || childAt.getVisibility() != 0 || !a((TextView) childAt, i14)) {
                    }
                }
            }
            z4 = true;
            break;
        }
        z4 = false;
        int childCount2 = getChildCount();
        ArrayList<GroupButton> arrayList = this.f25484n;
        ArrayList<GroupButton> arrayList2 = this.f25485o;
        ArrayList<GroupButton> arrayList3 = this.f25483m;
        Context context = this.f25488r;
        if (z4) {
            int paddingStart2 = (size - getPaddingStart()) - getPaddingEnd();
            int i16 = 0;
            while (true) {
                if (i16 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i16);
                if ((childAt2 instanceof TextView) && childAt2.getVisibility() == 0) {
                    TextView textView = (TextView) childAt2;
                    textView.setTextSize(2, 17.0f);
                    if (a(textView, paddingStart2)) {
                        for (int i17 = 0; i17 < getChildCount(); i17++) {
                            View childAt3 = getChildAt(i17);
                            if (childAt3 instanceof TextView) {
                                ((TextView) childAt3).setTextSize(2, 14.0f);
                            }
                        }
                    }
                }
                i16++;
            }
            if ((Ec.a.j() > 2 || this.f25479i) && !this.f25486p) {
                int i18 = 0;
                for (GroupButton groupButton : arrayList3) {
                    removeView(groupButton);
                    addView(groupButton, i18);
                    i18++;
                }
                for (GroupButton groupButton2 : arrayList2) {
                    removeView(groupButton2);
                    addView(groupButton2, i18);
                    i18++;
                }
                for (GroupButton groupButton3 : arrayList) {
                    removeView(groupButton3);
                    addView(groupButton3, i18);
                    i18++;
                }
                this.f25486p = true;
            }
            setOrientation(1);
            int i19 = this.d ? this.f25475c : this.b;
            setPadding(i19, getPaddingTop(), i19, getPaddingBottom());
            int i20 = 0;
            int i21 = 0;
            for (int i22 = 0; i22 < childCount2; i22++) {
                View childAt4 = getChildAt(i22);
                boolean z7 = childAt4.getVisibility() == 0;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt4.getLayoutParams();
                childAt4.setMinimumHeight(this.f25477g);
                layoutParams.width = -1;
                layoutParams.height = -2;
                layoutParams.weight = 0.0f;
                layoutParams.topMargin = z7 ? i21 : 0;
                layoutParams.rightMargin = 0;
                layoutParams.leftMargin = 0;
                if (z7) {
                    i21 = this.f25476f;
                }
                if (z7) {
                    i20++;
                }
                if (z7 && k.n(context) && (childAt4 instanceof TextView)) {
                    ((TextView) childAt4).setFallbackLineSpacing(true);
                }
            }
            this.f25480j = i20 > 0 ? ((i20 - 1) * this.f25476f) + (this.f25477g * i20) : 0;
            this.f25487q = false;
        } else {
            if ((Ec.a.j() > 2 || this.f25479i) && !this.f25487q) {
                int i23 = 0;
                for (GroupButton groupButton4 : arrayList) {
                    removeView(groupButton4);
                    addView(groupButton4, i23);
                    i23++;
                }
                for (GroupButton groupButton5 : arrayList2) {
                    removeView(groupButton5);
                    addView(groupButton5, i23);
                    i23++;
                }
                for (GroupButton groupButton6 : arrayList3) {
                    removeView(groupButton6);
                    addView(groupButton6, i23);
                    i23++;
                }
                this.f25487q = true;
            }
            setOrientation(0);
            int i24 = this.d ? this.f25475c : this.b;
            setPadding(i24, getPaddingTop(), i24, getPaddingBottom());
            boolean z10 = getLayoutDirection() == 1;
            int i25 = 0;
            for (int i26 = 0; i26 < childCount2; i26++) {
                View childAt5 = getChildAt(i26);
                boolean z11 = childAt5.getVisibility() == 0;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) childAt5.getLayoutParams();
                childAt5.setMinimumHeight(this.f25477g);
                layoutParams2.width = 0;
                layoutParams2.height = -2;
                layoutParams2.weight = 1.0f;
                layoutParams2.topMargin = 0;
                if (z11) {
                    if (z10) {
                        layoutParams2.rightMargin = i25;
                    } else {
                        layoutParams2.leftMargin = i25;
                    }
                    if (k.n(context) && (childAt5 instanceof TextView)) {
                        ((TextView) childAt5).setFallbackLineSpacing(true);
                    }
                } else {
                    layoutParams2.rightMargin = 0;
                    layoutParams2.leftMargin = 0;
                }
                if (z11) {
                    i25 = this.e;
                }
            }
            this.f25480j = childCount2 > 0 ? this.f25477g : 0;
            this.f25486p = false;
        }
        super.onMeasure(i10, i11);
    }

    public void setCustomPaddingEnabled(boolean z4) {
        this.d = z4;
    }

    public void setCustomPaddingHorizontal(int i10) {
        this.f25475c = i10;
    }

    public void setForceVertical(boolean z4) {
        if (this.f25478h != z4) {
            this.f25478h = z4;
            requestLayout();
        }
    }

    public void setHorizontalPositionConfirmed(boolean z4) {
        this.f25487q = z4;
    }

    public void setPrimaryButtonFirstEnabled(boolean z4) {
        this.f25479i = z4;
    }

    public void setVerticalPositionConfirmed(boolean z4) {
        this.f25486p = z4;
    }
}
