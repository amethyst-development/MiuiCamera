package miuix.miuixbasewidget.widget;

import A3.F;
import Ih.a;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import di.C2249a;
import di.c;
import di.e;
import di.f;
import di.h;
import di.i;
import di.j;
import fi.C2613a;
import ii.C2781b;
import java.util.ArrayList;
import miuix.miuixbasewidget.widget.FilterSortView2;
import miuix.view.HapticCompat;
import miuix.view.g;

/* JADX INFO: loaded from: classes6.dex */
public class FilterSortView2 extends HorizontalScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<Integer> f25790a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25791c;
    public final C2613a d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f25794h;

    public static class TabView extends FrameLayout {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final /* synthetic */ int f25795k = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f25796a;
        public ImageView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f25797c;
        public boolean d;
        public boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f25798f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Drawable f25799g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Ti.a f25800h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f25801i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f25802j;

        public class a extends AccessibilityDelegateCompat {
            public a() {
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setSelected(view.isActivated());
                TextView textView = (TextView) view.findViewById(R.id.text1);
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    accessibilityNodeInfoCompat.setContentDescription(textView.getText());
                }
                if (view.isActivated()) {
                    accessibilityNodeInfoCompat.setClickable(false);
                    accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
                } else {
                    accessibilityNodeInfoCompat.setClickable(true);
                    accessibilityNodeInfoCompat.setStateDescription(TabView.this.getContext().getResources().getString(h.accessibility_tab_state_description_unselect));
                }
            }
        }

        public interface b {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public TabView(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, C2249a.filterSortTabView2Style);
        }

        public static void a(TabView tabView, View.OnClickListener onClickListener, View view) {
            if (!tabView.f25797c) {
                tabView.setFiltered(true);
            } else if (tabView.e) {
                tabView.setDescending(!tabView.d);
            }
            onClickListener.onClick(view);
            if (HapticCompat.f26590a.equals("2.0")) {
                tabView.getHapticFeedbackCompat().a(204);
            } else {
                HapticCompat.performHapticFeedback(view, g.f26610k);
            }
        }

        private Ti.a getHapticFeedbackCompat() {
            if (this.f25800h == null) {
                this.f25800h = new Ti.a(getContext());
            }
            return this.f25800h;
        }

        private void setDescending(boolean z4) {
            this.d = z4;
            if (z4) {
                this.b.setRotationX(0.0f);
            } else {
                this.b.setRotationX(180.0f);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFiltered(boolean z4) {
            TabView tabView;
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (z4 && viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    if ((childAt instanceof TabView) && (tabView = (TabView) childAt) != this && tabView.f25797c) {
                        tabView.setFiltered(false);
                    }
                }
            }
            this.f25797c = z4;
            d();
            this.f25796a.setActivated(z4);
            this.b.setActivated(z4);
            setActivated(z4);
            if (viewGroup != null && z4) {
                viewGroup.post(new F(this, 27));
            }
        }

        public final void c(CharSequence charSequence, boolean z4) {
            this.b.setBackground(this.f25799g);
            this.f25796a.setText(charSequence);
            this.b.setVisibility(this.f25798f);
            setDescending(z4);
            d();
        }

        public final void d() {
            TextView textView = this.f25796a;
            if (textView != null) {
                if (this.f25797c) {
                    TextViewCompat.setTextAppearance(textView, this.f25802j);
                } else {
                    TextViewCompat.setTextAppearance(textView, this.f25801i);
                }
                requestLayout();
            }
        }

        public View getArrowView() {
            return this.b;
        }

        public boolean getDescendingEnabled() {
            return this.e;
        }

        public ImageView getIconView() {
            return this.b;
        }

        public int getTabLayoutResource() {
            return f.miuix_appcompat_filter_sort_tab_view_2;
        }

        public TextView getTextView() {
            return this.f25796a;
        }

        public void setActivatedTextAppearance(int i10) {
            this.f25802j = i10;
            d();
        }

        public void setDescendingEnabled(boolean z4) {
            this.e = z4;
        }

        @Override // android.view.View
        public void setEnabled(boolean z4) {
            super.setEnabled(z4);
            this.f25796a.setEnabled(z4);
        }

        public void setIconView(ImageView imageView) {
            this.b = imageView;
        }

        public void setIndicatorVisibility(int i10) {
            this.b.setVisibility(i10);
        }

        @Override // android.view.View
        public void setOnClickListener(final View.OnClickListener onClickListener) {
            super.setOnClickListener(new View.OnClickListener() { // from class: ei.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FilterSortView2.TabView.a(this.f21694a, onClickListener, view);
                }
            });
        }

        public void setOnFilteredListener(b bVar) {
        }

        public void setTextAppearance(int i10) {
            this.f25801i = i10;
            d();
        }

        public void setTextView(TextView textView) {
            this.f25796a = textView;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public TabView(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.e = true;
            LayoutInflater.from(context).inflate(getTabLayoutResource(), (ViewGroup) this, true);
            TextView textView = (TextView) findViewById(R.id.text1);
            this.f25796a = textView;
            textView.setMaxLines(1);
            this.f25796a.setEllipsize(TextUtils.TruncateAt.END);
            this.b = (ImageView) findViewById(e.arrow);
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.FilterSortTabView2, i10, i.Widget_FilterSortTabView2_DayNight);
                String string = typedArrayObtainStyledAttributes.getString(j.FilterSortTabView2_android_text);
                boolean z4 = typedArrayObtainStyledAttributes.getBoolean(j.FilterSortTabView2_descending, true);
                this.f25798f = typedArrayObtainStyledAttributes.getInt(j.FilterSortTabView2_indicatorVisibility, 0);
                this.f25799g = typedArrayObtainStyledAttributes.getDrawable(j.FilterSortTabView2_arrowFilterSortTabView);
                setBackground(typedArrayObtainStyledAttributes.getDrawable(j.FilterSortTabView2_filterSortTabViewBackground));
                setForeground(typedArrayObtainStyledAttributes.getDrawable(j.FilterSortTabView2_filterSortTabViewForeground));
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.FilterSortTabView2_filterSortTabViewHorizontalPadding, c.miuix_appcompat_filter_sort_tab_view2_padding_horizontal);
                int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.FilterSortTabView2_filterSortTabViewVerticalPadding, c.miuix_appcompat_filter_sort_tab_view2_padding_vertical);
                findViewById(e.container).setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
                this.f25801i = typedArrayObtainStyledAttributes.getResourceId(j.FilterSortTabView2_filterSortTabViewTabTextAppearance, 0);
                this.f25802j = typedArrayObtainStyledAttributes.getResourceId(j.FilterSortTabView2_filterSortTabViewTabActivatedTextAppearance, 0);
                typedArrayObtainStyledAttributes.recycle();
                c(string, z4);
            }
            if (getId() == -1) {
                setId(View.generateViewId());
            }
            setImportantForAccessibility(1);
            ViewCompat.setAccessibilityDelegate(this, new a());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FilterSortView2(Context context, AttributeSet attributeSet) {
        int i10 = C2249a.filterSortView2Style;
        super(context, attributeSet, i10);
        this.f25790a = new ArrayList<>();
        this.b = -1;
        this.e = false;
        this.f25792f = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.FilterSortView2, i10, i.Widget_FilterSortView2_DayNight);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(j.FilterSortView2_filterSortViewBackground);
        this.f25791c = typedArrayObtainStyledAttributes.getBoolean(j.FilterSortView2_android_enabled, true);
        this.f25793g = typedArrayObtainStyledAttributes.getInt(j.FilterSortView2_layoutConfig, 0);
        typedArrayObtainStyledAttributes.recycle();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        C2613a c2613a = new C2613a(getContext());
        this.d = c2613a;
        c2613a.setLayoutParams(layoutParams);
        this.d.setHorizontalScrollBarEnabled(false);
        addView(this.d, -1);
        setBackground(drawable);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f25794h = C2781b.a();
        setOverScrollMode(2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    public final void b(TabView tabView, int i10) {
        if (tabView != null) {
            if (i10 > this.f25792f || i10 < 0) {
                this.d.addView(tabView, -1, new FrameLayout.LayoutParams(-2, -2));
            } else {
                this.d.addView(tabView, i10, new FrameLayout.LayoutParams(-2, -2));
            }
            this.f25792f++;
        }
    }

    public void g(int i10) {
        setFilteredTab(i10);
    }

    public boolean getEnabled() {
        return this.f25791c;
    }

    public int getTabCount() {
        return this.f25792f;
    }

    public final TabView i(int i10) {
        if (i10 <= -1) {
            return null;
        }
        View childAt = this.d.getChildAt((this.d.getChildCount() - this.f25792f) + i10);
        if (childAt instanceof TabView) {
            return (TabView) childAt;
        }
        return null;
    }

    public final void k() {
        ArrayList<Integer> arrayList = this.f25790a;
        if (arrayList.isEmpty()) {
            int childCount = this.d.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = this.d.getChildAt(i10);
                if (childAt instanceof TabView) {
                    arrayList.add(Integer.valueOf(((TabView) childAt).getId()));
                }
            }
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        float f10 = getContext().getResources().getDisplayMetrics().density;
        int i12 = this.f25793g;
        int i13 = this.f25794h;
        int i14 = 2;
        if (i12 == 0) {
            i14 = (i13 != 2 || ((int) ((((float) size) * 1.0f) / f10)) <= 410 || ((int) ((((float) a.e(getContext()).x) * 1.0f) / f10)) <= 640) ? 0 : 1;
        } else if (i12 == 1) {
            int i15 = (int) ((a.e(getContext()).x * 1.0f) / f10);
            if (i13 != 2 || i15 <= 640) {
            }
        } else if (i12 != 3) {
            if (i12 != 4) {
            }
        }
        this.d.setTabViewLayoutMode(i14);
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        if (this.f25791c != z4) {
            this.f25791c = z4;
            for (int i10 = 0; i10 < this.d.getChildCount(); i10++) {
                View childAt = this.d.getChildAt(i10);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).setEnabled(this.f25791c);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setFilteredTab(TabView tabView) {
        if (this.b != tabView.getId()) {
            this.b = tabView.getId();
        }
        tabView.setFiltered(true);
        k();
    }

    public void setLayoutConfig(int i10) {
        if (this.f25793g != i10) {
            this.f25793g = i10;
            requestLayout();
        }
    }

    public void setParentApplyBlur(boolean z4) {
        if (this.e != z4) {
            this.e = z4;
        }
        C2613a c2613a = this.d;
        if (c2613a != null) {
            int childCount = c2613a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = c2613a.getChildAt(i10);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).setSelected(z4);
                }
            }
        }
    }

    public void setTabIndicatorVisibility(int i10) {
        for (int i11 = 0; i11 < this.d.getChildCount(); i11++) {
            View childAt = this.d.getChildAt(i11);
            if (childAt instanceof TabView) {
                ((TabView) childAt).setIndicatorVisibility(i10);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i10) {
        if (view == null) {
            throw new IllegalArgumentException("Cannot add a null child view to a ViewGroup");
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addView(view, i10, layoutParams);
    }

    public void setFilteredTab(int i10) {
        TabView tabViewI = i(i10);
        if (tabViewI != null) {
            if (this.b != tabViewI.getId()) {
                this.b = tabViewI.getId();
            }
            tabViewI.setFiltered(true);
        }
        k();
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addView(view, -1, (ViewGroup.LayoutParams) null);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.d == view) {
            super.addView(view, i10, layoutParams);
            return;
        }
        if (view instanceof TabView) {
            TabView tabView = (TabView) view;
            tabView.setEnabled(this.f25791c);
            tabView.setSelected(this.e);
            b(tabView, i10);
            this.f25790a.add(Integer.valueOf(tabView.getId()));
            return;
        }
        throw new IllegalArgumentException("Illegal View! Only support TabView!");
    }
}
