package miuix.miuixbasewidget.widget;

import A3.R0;
import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import di.c;
import di.d;
import di.e;
import di.f;
import di.h;
import di.i;
import di.j;
import java.util.ArrayList;
import miuix.animation.Folme;
import miuix.animation.IStateStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import miuix.miuixbasewidget.widget.FilterSortView;
import miuix.view.HapticCompat;
import miuix.view.g;

/* JADX INFO: loaded from: classes6.dex */
public class FilterSortView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f25767a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TabView f25768c;
    public boolean d;
    public final View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f25772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f25773j;

    public static class TabView extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f25774a;
        public ImageView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f25775c;
        public boolean d;
        public boolean e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f25776f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Drawable f25777g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ColorStateList f25778h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public d f25779i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public c f25780j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Ti.a f25781k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f25782l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final int f25783m;

        public class a extends AccessibilityDelegateCompat {
            public a() {
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                TabView tabView = TabView.this;
                TextView textView = tabView.f25774a;
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    accessibilityNodeInfoCompat.setContentDescription(tabView.f25774a.getText());
                }
                accessibilityNodeInfoCompat.setSelected(view.isSelected());
                if (view.isSelected()) {
                    accessibilityNodeInfoCompat.setClickable(false);
                    accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
                } else {
                    accessibilityNodeInfoCompat.setClickable(true);
                    accessibilityNodeInfoCompat.setStateDescription(tabView.getContext().getResources().getString(h.accessibility_tab_state_description_unselect));
                }
            }
        }

        public class b implements View.OnClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ View.OnClickListener f25785a;

            /* JADX DEBUG: Incorrect args count in method signature: ()V */
            public b(View.OnClickListener onClickListener) {
                this.f25785a = onClickListener;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabView tabView = TabView.this;
                if (!tabView.f25775c) {
                    tabView.setFiltered(true);
                } else if (tabView.e) {
                    tabView.setDescending(!tabView.d);
                }
                this.f25785a.onClick(view);
                if (HapticCompat.f26590a.equals("2.0")) {
                    tabView.getHapticFeedbackCompat().a(204);
                } else {
                    HapticCompat.performHapticFeedback(view, g.f26610k);
                }
            }
        }

        public interface c {
        }

        public interface d {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public TabView(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Ti.a getHapticFeedbackCompat() {
            if (this.f25781k == null) {
                this.f25781k = new Ti.a(getContext());
            }
            return this.f25781k;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDescending(boolean z4) {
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
            FilterSortView filterSortView = (FilterSortView) getParent();
            if (z4 && filterSortView != null) {
                int childCount = filterSortView.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = filterSortView.getChildAt(i10);
                    if ((childAt instanceof TabView) && (tabView = (TabView) childAt) != this && tabView.f25775c) {
                        tabView.setFiltered(false);
                    }
                }
            }
            this.f25775c = z4;
            TextView textView = this.f25774a;
            if (textView != null) {
                if (z4) {
                    TextViewCompat.setTextAppearance(textView, this.f25783m);
                } else {
                    TextViewCompat.setTextAppearance(textView, this.f25782l);
                }
            }
            this.f25774a.setSelected(z4);
            this.b.setSelected(z4);
            setSelected(z4);
            d dVar = this.f25779i;
            if (dVar == null || !z4) {
                return;
            }
            a aVar = (a) dVar;
            a.RunnableC0351a runnableC0351a = aVar.f25786a;
            if (runnableC0351a != null) {
                runnableC0351a.f25787a = true;
                IStateStyle iStateStyle = runnableC0351a.d;
                if (iStateStyle != null) {
                    iStateStyle.cancel();
                }
                TabView tabView2 = runnableC0351a.f25788c;
                if (tabView2 != null) {
                    tabView2.removeCallbacks(runnableC0351a);
                }
                runnableC0351a.b = null;
                runnableC0351a.f25788c = null;
            }
            if (z4) {
                a.RunnableC0351a runnableC0351a2 = aVar.new RunnableC0351a(FilterSortView.this.f25768c, this);
                aVar.f25786a = runnableC0351a2;
                post(runnableC0351a2);
            }
        }

        public final void d(String str, boolean z4) {
            TextView textView = this.f25774a;
            if (textView != null) {
                TextViewCompat.setTextAppearance(textView, this.f25782l);
            }
            setGravity(17);
            if (getBackground() == null) {
                setBackground(getResources().getDrawable(di.d.miuix_appcompat_filter_sort_tab_view_bg_normal));
            }
            this.b.setBackground(this.f25777g);
            ColorStateList colorStateList = this.f25778h;
            if (colorStateList != null) {
                this.f25774a.setTextColor(colorStateList);
            }
            this.f25774a.setText(str);
            setDescending(z4);
            setOnHoverListener(new View.OnHoverListener() { // from class: ei.b
                @Override // android.view.View.OnHoverListener
                public final boolean onHover(View view, MotionEvent motionEvent) {
                    FilterSortView.TabView tabView = this.f21693a;
                    if (tabView.f25780j == null || motionEvent.getSource() == 4098) {
                        return false;
                    }
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 9) {
                        if (tabView.f25775c) {
                            FilterSortView filterSortView = FilterSortView.this;
                            FilterSortView.TabView tabView2 = filterSortView.f25768c;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(tabView2, "scaleX", tabView2.getScaleX(), 1.05f);
                            FilterSortView.TabView tabView3 = filterSortView.f25768c;
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(tabView3, "scaleY", tabView3.getScaleY(), 1.05f);
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                            animatorSet.setDuration(350L);
                            animatorSet.setInterpolator(new DecelerateInterpolator(1.5f));
                            animatorSet.start();
                        }
                        View view2 = FilterSortView.this.e;
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, "alpha", view2.getAlpha(), 1.0f);
                        objectAnimatorOfFloat3.setDuration(350L);
                        objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(1.5f));
                        objectAnimatorOfFloat3.start();
                        return true;
                    }
                    if (actionMasked != 10) {
                        return true;
                    }
                    if (tabView.f25775c) {
                        FilterSortView filterSortView2 = FilterSortView.this;
                        FilterSortView.TabView tabView4 = filterSortView2.f25768c;
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(tabView4, "scaleX", tabView4.getScaleX(), 1.0f);
                        FilterSortView.TabView tabView5 = filterSortView2.f25768c;
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(tabView5, "scaleY", tabView5.getScaleY(), 1.0f);
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                        animatorSet2.setDuration(350L);
                        animatorSet2.setInterpolator(new DecelerateInterpolator(1.5f));
                        animatorSet2.start();
                    }
                    FilterSortView.TabView.c cVar = tabView.f25780j;
                    float x2 = motionEvent.getX() + tabView.getLeft();
                    float y10 = motionEvent.getY();
                    FilterSortView filterSortView3 = FilterSortView.this;
                    if (x2 >= filterSortView3.f25769f && y10 >= 0.0f) {
                        int right = filterSortView3.getRight() - filterSortView3.getLeft();
                        int i10 = filterSortView3.f25769f * 2;
                        if (x2 <= right - i10 && y10 <= (filterSortView3.getBottom() - filterSortView3.getTop()) - i10) {
                            return true;
                        }
                    }
                    View view3 = filterSortView3.e;
                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view3, "alpha", view3.getAlpha(), 0.0f);
                    objectAnimatorOfFloat6.setDuration(350L);
                    objectAnimatorOfFloat6.setInterpolator(new DecelerateInterpolator(1.5f));
                    objectAnimatorOfFloat6.start();
                    return true;
                }
            });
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
            return f.miuix_appcompat_filter_sort_tab_view;
        }

        public TextView getTextView() {
            return this.f25774a;
        }

        public void setDescendingEnabled(boolean z4) {
            this.e = z4;
        }

        @Override // android.view.View
        public void setEnabled(boolean z4) {
            super.setEnabled(z4);
            this.f25774a.setEnabled(z4);
        }

        public void setFilterHoverListener(c cVar) {
            this.f25780j = cVar;
        }

        public void setIconView(ImageView imageView) {
            this.b = imageView;
        }

        public void setIndicatorVisibility(int i10) {
            this.b.setVisibility(i10);
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            super.setOnClickListener(new b(onClickListener));
        }

        public void setOnFilteredListener(d dVar) {
            this.f25779i = dVar;
        }

        public void setTextView(TextView textView) {
            this.f25774a = textView;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public TabView(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.e = true;
            int tabLayoutResource = getTabLayoutResource();
            LayoutInflater.from(context).inflate(tabLayoutResource, (ViewGroup) this, true);
            this.f25774a = (TextView) findViewById(R.id.text1);
            this.b = (ImageView) findViewById(e.arrow);
            this.f25774a.setImportantForAccessibility(2);
            this.b.setImportantForAccessibility(2);
            if (tabLayoutResource == f.miuix_appcompat_filter_sort_tab_view) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.FilterSortTabView, i10, i.Widget_FilterSortTabView_DayNight);
                String string = typedArrayObtainStyledAttributes.getString(j.FilterSortTabView_android_text);
                boolean z4 = typedArrayObtainStyledAttributes.getBoolean(j.FilterSortTabView_descending, true);
                this.f25776f = typedArrayObtainStyledAttributes.getInt(j.FilterSortTabView_indicatorVisibility, 0);
                this.f25777g = typedArrayObtainStyledAttributes.getDrawable(j.FilterSortTabView_arrowFilterSortTabView);
                this.f25778h = typedArrayObtainStyledAttributes.getColorStateList(j.FilterSortTabView_filterSortTabViewTextColor);
                this.f25782l = typedArrayObtainStyledAttributes.getResourceId(j.FilterSortTabView_filterSortTabViewTabTextAppearance, 0);
                this.f25783m = typedArrayObtainStyledAttributes.getResourceId(j.FilterSortTabView_filterSortTabViewTabActivatedTextAppearance, 0);
                typedArrayObtainStyledAttributes.recycle();
                d(string, z4);
            }
            this.b.setVisibility(this.f25776f);
            if (getId() == -1) {
                setId(View.generateViewId());
            }
            ViewCompat.setAccessibilityDelegate(this, new a());
        }
    }

    public class a implements TabView.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RunnableC0351a f25786a;

        /* JADX INFO: renamed from: miuix.miuixbasewidget.widget.FilterSortView$a$a, reason: collision with other inner class name */
        public class RunnableC0351a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f25787a = false;
            public TabView b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public TabView f25788c;
            public IStateStyle d;

            public RunnableC0351a(TabView tabView, TabView tabView2) {
                this.b = tabView;
                this.f25788c = tabView2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.f25787a) {
                    return;
                }
                a aVar = a.this;
                FilterSortView filterSortView = FilterSortView.this;
                int i10 = 0;
                while (true) {
                    if (i10 >= filterSortView.getChildCount()) {
                        filterSortView.addView(filterSortView.f25768c, 0);
                        break;
                    } else if (filterSortView.getChildAt(i10) == filterSortView.f25768c) {
                        break;
                    } else {
                        i10++;
                    }
                }
                TabView tabView = this.b;
                if (tabView == null || this.f25788c == null) {
                    return;
                }
                if (tabView.getVisibility() == 0) {
                    this.d = Folme.useAt(this.b).state().setFlags(1L).to(new AnimState(TypedValues.AttributesType.S_TARGET).add(ViewProperty.f24433X, this.f25788c.getX()).add(ViewProperty.WIDTH, this.f25788c.getWidth()), new AnimConfig[0]);
                }
                FilterSortView.this.b = this.f25788c.getId();
            }
        }

        public a() {
        }
    }

    public class b implements TabView.c {
        public b() {
        }
    }

    public FilterSortView(Context context, int i10) {
        super(context, null, i10);
        this.f25767a = new ArrayList();
        this.b = -1;
        this.d = true;
        this.f25770g = false;
        this.f25771h = 0;
        this.f25772i = new a();
        this.f25773j = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, j.FilterSortView, i10, i.Widget_FilterSortView_DayNight);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(j.FilterSortView_filterSortViewBackground);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(j.FilterSortView_filterSortTabViewCoverBg);
        this.d = typedArrayObtainStyledAttributes.getBoolean(j.FilterSortView_android_enabled, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f25769f = getResources().getDimensionPixelSize(c.miuix_appcompat_filter_sort_view_padding);
        setBackground(drawable);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(0, 0);
        View view = new View(getContext());
        this.e = view;
        view.setLayoutParams(layoutParams);
        this.e.setId(View.generateViewId());
        this.e.setBackgroundResource(d.miuix_appcompat_filter_sort_hover_bg);
        this.e.setAlpha(0.0f);
        addView(this.e);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this);
        constraintSet.connect(this.e.getId(), 3, getId(), 3);
        constraintSet.connect(this.e.getId(), 4, getId(), 4);
        constraintSet.connect(this.e.getId(), 6, getId(), 6);
        constraintSet.connect(this.e.getId(), 7, getId(), 7);
        constraintSet.applyTo(this);
        TabView tabView = (TabView) LayoutInflater.from(getContext()).inflate(f.layout_filter_tab_view, (ViewGroup) null);
        this.f25768c = tabView;
        tabView.setBackground(drawable2);
        this.f25768c.b.setVisibility(8);
        this.f25768c.f25774a.setVisibility(8);
        this.f25768c.setVisibility(4);
        this.f25768c.setEnabled(this.d);
        this.f25768c.setImportantForAccessibility(2);
        addView(this.f25768c);
        setForceDarkAllowed(false);
    }

    public final void b(ConstraintSet constraintSet) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f25767a;
            if (i10 >= arrayList.size()) {
                return;
            }
            int iIntValue = ((Integer) arrayList.get(i10)).intValue();
            constraintSet.constrainWidth(iIntValue, 0);
            constraintSet.constrainHeight(iIntValue, -2);
            constraintSet.setHorizontalWeight(iIntValue, 1.0f);
            int iIntValue2 = i10 == 0 ? 0 : ((Integer) arrayList.get(i10 - 1)).intValue();
            int iIntValue3 = i10 == arrayList.size() + (-1) ? 0 : ((Integer) arrayList.get(i10 + 1)).intValue();
            constraintSet.centerVertically(iIntValue, 0);
            int i11 = iIntValue2 == 0 ? 6 : 7;
            int i12 = this.f25769f;
            constraintSet.connect(iIntValue, 6, iIntValue2, i11, iIntValue2 == 0 ? i12 : 0);
            constraintSet.connect(iIntValue, 7, iIntValue3, iIntValue3 == 0 ? 7 : 6, iIntValue3 == 0 ? i12 : 0);
            constraintSet.connect(iIntValue, 3, 0, 3, this.f25769f);
            constraintSet.connect(iIntValue, 4, 0, 4, this.f25769f);
            i10++;
        }
    }

    public void g(int i10) {
        setFilteredTab(i10);
    }

    public boolean getEnabled() {
        return this.d;
    }

    public TabView.c getFilterHoverListener() {
        return this.f25773j;
    }

    public TabView.d getOnFilteredListener() {
        return this.f25772i;
    }

    public int getTabCount() {
        return this.f25771h;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f25770g = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        TabView tabView;
        super.onLayout(z4, i10, i11, i12, i13);
        if (this.f25768c.getVisibility() != 8) {
            int left = this.f25768c.getLeft();
            int measuredWidth = this.f25768c.getMeasuredWidth() + left;
            int measuredHeight = this.f25768c.getMeasuredHeight();
            int i14 = this.f25769f;
            this.f25768c.layout(left, i14, measuredWidth, measuredHeight + i14);
        }
        int i15 = this.b;
        if (i15 == -1 || this.f25770g || (tabView = (TabView) findViewById(i15)) == null) {
            return;
        }
        a aVar = this.f25772i;
        a.RunnableC0351a runnableC0351a = aVar.f25786a;
        if (runnableC0351a != null) {
            tabView.removeCallbacks(runnableC0351a);
            aVar.f25786a = null;
        }
        if (this.f25768c.getVisibility() != 0) {
            this.f25768c.setVisibility(0);
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f25768c.getLayoutParams();
        this.f25768c.setX(tabView.getX());
        this.f25768c.setY(this.f25769f);
        post(new R0(10, this, layoutParams));
        if (tabView.getWidth() > 0) {
            this.f25770g = true;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        TabView tabView;
        super.onMeasure(i10, i11);
        if (this.b == -1 || this.f25768c.getVisibility() == 8 || (tabView = (TabView) findViewById(this.b)) == null) {
            return;
        }
        this.f25768c.measure(View.MeasureSpec.makeMeasureSpec(tabView.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() - (this.f25769f * 2), 1073741824));
    }

    public void onPageSelected(int i10) {
        setFilteredTab(i10);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f25770g = false;
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        if (this.d != z4) {
            this.d = z4;
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).setEnabled(this.d);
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
        ArrayList arrayList = this.f25767a;
        if (arrayList.size() == 0) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = getChildAt(i10);
                if (childAt instanceof TabView) {
                    TabView tabView2 = (TabView) childAt;
                    if (tabView2.getId() != this.f25768c.getId()) {
                        tabView2.setOnFilteredListener(this.f25772i);
                        arrayList.add(Integer.valueOf(tabView2.getId()));
                        tabView2.setFilterHoverListener(this.f25773j);
                    }
                }
            }
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this);
            b(constraintSet);
            constraintSet.applyTo(this);
        }
    }

    public void setFilteredUpdated(boolean z4) {
        this.f25770g = z4;
    }

    public void setTabIncatorVisibility(int i10) {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof TabView) {
                ((TabView) childAt).setIndicatorVisibility(i10);
            }
        }
    }

    public void setFilteredTab(int i10) {
        TabView tabView = null;
        if (i10 > -1) {
            View childAt = getChildAt((getChildCount() - this.f25771h) + i10);
            if (childAt instanceof TabView) {
                tabView = (TabView) childAt;
            }
        }
        if (tabView != null) {
            setFilteredTab(tabView);
        }
    }
}
