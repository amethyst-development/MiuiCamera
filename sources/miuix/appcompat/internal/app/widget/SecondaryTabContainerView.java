package miuix.appcompat.internal.app.widget;

import Dh.a;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.internal.view.menu.action.EndActionMenuItemView;
import miuix.appcompat.internal.view.menu.action.EndActionMenuView;
import miuix.miuixbasewidget.widget.FilterSortView2;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class SecondaryTabContainerView extends FilterSortView2 implements q, ActionBar.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f25205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25206j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25207k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f25208l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f25209m;

    public static class SecondaryTabView extends FilterSortView2.TabView {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public ActionBar.Tab f25210l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public SecondaryTabContainerView f25211m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final Dh.a f25212n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f25213o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f25214p;

        public SecondaryTabView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet, 0);
            this.f25213o = false;
            this.f25214p = true;
            a.EnumC0025a enumC0025a = a.EnumC0025a.f1994a;
            Dh.a aVar = new Dh.a();
            aVar.f1993c = 2;
            aVar.b = context;
            aVar.e = enumC0025a;
            context.getResources().getColor(C3113a.e.miuix_appcompat_badge_drawable_color);
            aVar.f1992a = Zh.d.g(context, C3113a.c.actionBarTabBadgeIcon);
            this.f25212n = aVar;
        }

        private void setBadgeDisappearOnClick(boolean z4) {
            this.f25214p = z4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void setBadgeNeeded(boolean z4) {
            SecondaryTabView secondaryTabView;
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            Rect rect;
            this.f25213o = z4;
            Dh.a aVar = this.f25212n;
            if (!z4) {
                if (aVar == null || (secondaryTabView = aVar.d) == null) {
                    return;
                }
                secondaryTabView.getOverlay().clear();
                return;
            }
            if (aVar != null) {
                int i18 = aVar.f1993c;
                if (i18 < 0 || i18 > 3) {
                    Log.d("BadgeDrawable", "set invalid gravity value.");
                    aVar.f1993c = 2;
                } else {
                    aVar.f1993c = i18;
                }
                Drawable drawable = aVar.f1992a;
                if (drawable == null) {
                    Log.d("BadgeDrawable", "can not find badge drawable resource.");
                    rect = null;
                } else {
                    Rect rect2 = new Rect();
                    int intrinsicWidth = drawable.getCurrent().getIntrinsicWidth();
                    int intrinsicHeight = drawable.getCurrent().getIntrinsicHeight();
                    getDrawingRect(rect2);
                    boolean z7 = getLayoutDirection() == 1;
                    a.EnumC0025a enumC0025a = a.EnumC0025a.b;
                    a.EnumC0025a enumC0025a2 = aVar.e;
                    Context context = aVar.b;
                    int iC = (enumC0025a2 == enumC0025a || enumC0025a2 == a.EnumC0025a.f1995c) ? Ih.k.c(context, 10.0f) : Ih.k.c(context, 2.0f);
                    Ih.k.c(context, 6.0f);
                    int i19 = aVar.f1993c;
                    if (i19 == 0) {
                        boolean z10 = (!z7 && i19 == 0) || (z7 && i19 == 2);
                        int iOrdinal = enumC0025a2.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                if (iOrdinal == 3) {
                                    i10 = rect2.top - iC;
                                    i13 = intrinsicHeight + i10;
                                    if (z10) {
                                        i12 = rect2.left - iC;
                                        i14 = intrinsicWidth + i12;
                                        int i20 = i10;
                                        i15 = i12;
                                        i16 = i20;
                                        rect2.top = i16;
                                        rect2.left = i15;
                                        rect2.bottom = i13;
                                        rect2.right = i14;
                                        rect = rect2;
                                    } else {
                                        int i21 = rect2.right + iC;
                                        i17 = i21 - intrinsicWidth;
                                        i14 = i21;
                                        i16 = i10;
                                    }
                                } else if (iOrdinal != 4) {
                                    i10 = rect2.top - iC;
                                    if (z10) {
                                        i12 = rect2.left - iC;
                                    } else {
                                        i11 = rect2.right + iC;
                                        i12 = i11 - intrinsicWidth;
                                    }
                                } else {
                                    int i22 = rect2.top + iC;
                                    int i23 = i22 - intrinsicHeight;
                                    if (z10) {
                                        int i24 = rect2.left + iC;
                                        i17 = i24 - intrinsicWidth;
                                        i14 = i24;
                                        i16 = i23;
                                        i13 = i22;
                                    } else {
                                        int i25 = rect2.right - iC;
                                        i14 = intrinsicWidth + i25;
                                        i15 = i25;
                                        i16 = i23;
                                        i13 = i22;
                                        rect2.top = i16;
                                        rect2.left = i15;
                                        rect2.bottom = i13;
                                        rect2.right = i14;
                                        rect = rect2;
                                    }
                                }
                                i15 = i17;
                                rect2.top = i16;
                                rect2.left = i15;
                                rect2.bottom = i13;
                                rect2.right = i14;
                                rect = rect2;
                            } else {
                                i10 = rect2.top - (intrinsicHeight / 2);
                                i12 = (z10 ? rect2.left : rect2.right) - (intrinsicWidth / 2);
                            }
                            i13 = intrinsicHeight + i10;
                            i14 = intrinsicWidth + i12;
                            int i202 = i10;
                            i15 = i12;
                            i16 = i202;
                            rect2.top = i16;
                            rect2.left = i15;
                            rect2.bottom = i13;
                            rect2.right = i14;
                            rect = rect2;
                        } else {
                            i10 = rect2.top;
                            if (z10) {
                                i12 = rect2.left;
                                i13 = intrinsicHeight + i10;
                                i14 = intrinsicWidth + i12;
                                int i2022 = i10;
                                i15 = i12;
                                i16 = i2022;
                                rect2.top = i16;
                                rect2.left = i15;
                                rect2.bottom = i13;
                                rect2.right = i14;
                                rect = rect2;
                            } else {
                                i11 = rect2.right;
                                i12 = i11 - intrinsicWidth;
                                i13 = intrinsicHeight + i10;
                                i14 = intrinsicWidth + i12;
                                int i20222 = i10;
                                i15 = i12;
                                i16 = i20222;
                                rect2.top = i16;
                                rect2.left = i15;
                                rect2.bottom = i13;
                                rect2.right = i14;
                                rect = rect2;
                            }
                        }
                    } else if (i19 == 1) {
                        i16 = rect2.bottom - intrinsicHeight;
                        i13 = intrinsicHeight + i16;
                        i15 = ((z7 || i19 != 1) && !(z7 && i19 == 3)) ? rect2.right - intrinsicWidth : rect2.left;
                        i14 = intrinsicWidth + i15;
                        rect2.top = i16;
                        rect2.left = i15;
                        rect2.bottom = i13;
                        rect2.right = i14;
                        rect = rect2;
                    } else {
                        if (i19 != 2) {
                            if (i19 != 3) {
                                Log.d("BadgeDrawable", "invalid gravity value.");
                                i16 = 0;
                                i15 = 0;
                                i14 = 0;
                                i13 = 0;
                            }
                        }
                        rect2.top = i16;
                        rect2.left = i15;
                        rect2.bottom = i13;
                        rect2.right = i14;
                        rect = rect2;
                    }
                }
                if (rect == null) {
                    Log.d("BadgeDrawable", "attach failed.");
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(false);
                    viewGroup.setClipToPadding(false);
                    ViewParent parent = viewGroup.getParent();
                    if ((viewGroup instanceof EndActionMenuItemView) && (parent instanceof EndActionMenuView)) {
                        EndActionMenuView endActionMenuView = (EndActionMenuView) parent;
                        endActionMenuView.setClipChildren(false);
                        endActionMenuView.setClipToPadding(false);
                    }
                }
                drawable.setBounds(rect);
                getOverlay().add(drawable);
                aVar.d = this;
            }
        }

        public final void f() {
            ActionBar.Tab tab = this.f25210l;
            View customView = tab.getCustomView();
            ImageView iconView = getIconView();
            TextView textView = getTextView();
            if (customView != null) {
                this.f25211m.getClass();
                return;
            }
            Context context = getContext();
            Drawable icon = tab.getIcon();
            CharSequence text = tab.getText();
            if (icon != null) {
                if (iconView == null) {
                    ImageView imageView = new ImageView(context);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    imageView.setLayoutParams(layoutParams);
                    addView(imageView, 0);
                    setIconView(imageView);
                } else {
                    iconView.setImageDrawable(icon);
                    iconView.setVisibility(0);
                }
            } else if (iconView != null) {
                iconView.setVisibility(8);
                iconView.setImageDrawable(null);
            }
            if (text != null) {
                if (textView == null) {
                    TextView textView2 = new TextView(context);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    textView2.setLayoutParams(layoutParams2);
                    addView(textView2);
                    setTextView(textView2);
                } else {
                    textView.setText(text);
                    textView.setVisibility(0);
                }
            } else if (textView != null) {
                textView.setVisibility(8);
                textView.setText((CharSequence) null);
            }
            if (iconView != null) {
                iconView.setContentDescription(tab.getContentDescription());
            }
        }

        public ActionBar.Tab getTab() {
            return this.f25210l;
        }

        @Override // android.view.View
        public final void onConfigurationChanged(Configuration configuration) {
            super.onConfigurationChanged(configuration);
            ImageView iconView = getIconView();
            if (iconView != null) {
                iconView.setImageDrawable(this.f25210l.getIcon());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onDraw(Canvas canvas) {
            SecondaryTabView secondaryTabView;
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            int i17;
            Rect rect;
            super.onDraw(canvas);
            boolean z4 = this.f25213o;
            Dh.a aVar = this.f25212n;
            if (!z4) {
                if (aVar == null || (secondaryTabView = aVar.d) == null) {
                    return;
                }
                secondaryTabView.getOverlay().clear();
                return;
            }
            if (aVar != null) {
                int i18 = aVar.f1993c;
                if (i18 < 0 || i18 > 3) {
                    Log.d("BadgeDrawable", "set invalid gravity value.");
                    aVar.f1993c = 2;
                } else {
                    aVar.f1993c = i18;
                }
                Drawable drawable = aVar.f1992a;
                if (drawable == null) {
                    Log.d("BadgeDrawable", "can not find badge drawable resource.");
                    rect = null;
                } else {
                    Rect rect2 = new Rect();
                    int intrinsicWidth = drawable.getCurrent().getIntrinsicWidth();
                    int intrinsicHeight = drawable.getCurrent().getIntrinsicHeight();
                    getDrawingRect(rect2);
                    boolean z7 = getLayoutDirection() == 1;
                    a.EnumC0025a enumC0025a = a.EnumC0025a.b;
                    a.EnumC0025a enumC0025a2 = aVar.e;
                    Context context = aVar.b;
                    int iC = (enumC0025a2 == enumC0025a || enumC0025a2 == a.EnumC0025a.f1995c) ? Ih.k.c(context, 10.0f) : Ih.k.c(context, 2.0f);
                    Ih.k.c(context, 6.0f);
                    int i19 = aVar.f1993c;
                    if (i19 == 0) {
                        boolean z10 = (!z7 && i19 == 0) || (z7 && i19 == 2);
                        int iOrdinal = enumC0025a2.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal != 1) {
                                if (iOrdinal == 3) {
                                    i10 = rect2.top - iC;
                                    i13 = intrinsicHeight + i10;
                                    if (z10) {
                                        i12 = rect2.left - iC;
                                        i14 = intrinsicWidth + i12;
                                        int i20 = i10;
                                        i15 = i12;
                                        i16 = i20;
                                        rect2.top = i16;
                                        rect2.left = i15;
                                        rect2.bottom = i13;
                                        rect2.right = i14;
                                        rect = rect2;
                                    } else {
                                        int i21 = rect2.right + iC;
                                        i17 = i21 - intrinsicWidth;
                                        i14 = i21;
                                        i16 = i10;
                                    }
                                } else if (iOrdinal != 4) {
                                    i10 = rect2.top - iC;
                                    if (z10) {
                                        i12 = rect2.left - iC;
                                    } else {
                                        i11 = rect2.right + iC;
                                        i12 = i11 - intrinsicWidth;
                                    }
                                } else {
                                    int i22 = rect2.top + iC;
                                    int i23 = i22 - intrinsicHeight;
                                    if (z10) {
                                        int i24 = rect2.left + iC;
                                        i17 = i24 - intrinsicWidth;
                                        i14 = i24;
                                        i16 = i23;
                                        i13 = i22;
                                    } else {
                                        int i25 = rect2.right - iC;
                                        i14 = intrinsicWidth + i25;
                                        i15 = i25;
                                        i16 = i23;
                                        i13 = i22;
                                        rect2.top = i16;
                                        rect2.left = i15;
                                        rect2.bottom = i13;
                                        rect2.right = i14;
                                        rect = rect2;
                                    }
                                }
                                i15 = i17;
                                rect2.top = i16;
                                rect2.left = i15;
                                rect2.bottom = i13;
                                rect2.right = i14;
                                rect = rect2;
                            } else {
                                i10 = rect2.top - (intrinsicHeight / 2);
                                i12 = (z10 ? rect2.left : rect2.right) - (intrinsicWidth / 2);
                            }
                            i13 = intrinsicHeight + i10;
                            i14 = intrinsicWidth + i12;
                            int i202 = i10;
                            i15 = i12;
                            i16 = i202;
                            rect2.top = i16;
                            rect2.left = i15;
                            rect2.bottom = i13;
                            rect2.right = i14;
                            rect = rect2;
                        } else {
                            i10 = rect2.top;
                            if (z10) {
                                i12 = rect2.left;
                                i13 = intrinsicHeight + i10;
                                i14 = intrinsicWidth + i12;
                                int i2022 = i10;
                                i15 = i12;
                                i16 = i2022;
                                rect2.top = i16;
                                rect2.left = i15;
                                rect2.bottom = i13;
                                rect2.right = i14;
                                rect = rect2;
                            } else {
                                i11 = rect2.right;
                                i12 = i11 - intrinsicWidth;
                                i13 = intrinsicHeight + i10;
                                i14 = intrinsicWidth + i12;
                                int i20222 = i10;
                                i15 = i12;
                                i16 = i20222;
                                rect2.top = i16;
                                rect2.left = i15;
                                rect2.bottom = i13;
                                rect2.right = i14;
                                rect = rect2;
                            }
                        }
                    } else if (i19 == 1) {
                        i16 = rect2.bottom - intrinsicHeight;
                        i13 = intrinsicHeight + i16;
                        i15 = ((z7 || i19 != 1) && !(z7 && i19 == 3)) ? rect2.right - intrinsicWidth : rect2.left;
                        i14 = intrinsicWidth + i15;
                        rect2.top = i16;
                        rect2.left = i15;
                        rect2.bottom = i13;
                        rect2.right = i14;
                        rect = rect2;
                    } else {
                        if (i19 != 2) {
                            if (i19 != 3) {
                                Log.d("BadgeDrawable", "invalid gravity value.");
                                i16 = 0;
                                i15 = 0;
                                i14 = 0;
                                i13 = 0;
                            }
                        }
                        rect2.top = i16;
                        rect2.left = i15;
                        rect2.bottom = i13;
                        rect2.right = i14;
                        rect = rect2;
                    }
                }
                if (rect == null) {
                    Log.d("BadgeDrawable", "attach failed.");
                    return;
                }
                ViewGroup viewGroup = (ViewGroup) getParent();
                if (viewGroup != null) {
                    viewGroup.setClipChildren(false);
                    viewGroup.setClipToPadding(false);
                    ViewParent parent = viewGroup.getParent();
                    if ((viewGroup instanceof EndActionMenuItemView) && (parent instanceof EndActionMenuView)) {
                        EndActionMenuView endActionMenuView = (EndActionMenuView) parent;
                        endActionMenuView.setClipChildren(false);
                        endActionMenuView.setClipToPadding(false);
                    }
                }
                drawable.setBounds(rect);
                getOverlay().add(drawable);
                aVar.d = this;
            }
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            if (this.f25213o) {
                StringBuilder sb2 = new StringBuilder();
                TextView textView = getTextView();
                if (textView != null && textView.getText() != null) {
                    sb2.append(textView.getText());
                }
                sb2.append(getResources().getString(C3113a.k.miuix_appcompat_accessibility_new_message));
                accessibilityNodeInfo.setContentDescription(sb2);
            }
        }
    }

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<SecondaryTabContainerView> f25215a;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            WeakReference<SecondaryTabContainerView> weakReference = this.f25215a;
            SecondaryTabContainerView secondaryTabContainerView = weakReference != null ? weakReference.get() : null;
            if (secondaryTabContainerView == null) {
                return;
            }
            SecondaryTabView secondaryTabView = (SecondaryTabView) view;
            secondaryTabView.getTab().select();
            int tabCount = secondaryTabContainerView.getTabCount();
            for (int i10 = 0; i10 < tabCount; i10++) {
                FilterSortView2.TabView tabViewI = secondaryTabContainerView.i(i10);
                tabViewI.setActivated(tabViewI == view);
            }
            if (secondaryTabView.f25214p) {
                secondaryTabView.setBadgeNeeded(false);
            }
        }
    }

    public SecondaryTabContainerView(Context context) {
        super(context, null);
        this.f25208l = Zh.d.c(context, getDefaultTabTextStyle());
        this.f25209m = Zh.d.c(context, getTabActivatedTextStyle());
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void a(int i10) {
        FilterSortView2.TabView tabViewI = i(i10);
        if (tabViewI instanceof SecondaryTabView) {
            ArrayList<Integer> arrayList = this.f25790a;
            if (i10 > -1) {
                View childAt = this.d.getChildAt(i10);
                if (childAt instanceof FilterSortView2.TabView) {
                    this.d.removeView(childAt);
                    this.f25792f--;
                    arrayList.remove(Integer.valueOf(childAt.getId()));
                }
            }
            arrayList.remove(Integer.valueOf(tabViewI.getId()));
        }
        if (this.f25207k) {
            requestLayout();
        }
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void c(@NonNull ActionBar.Tab tab, boolean z4) {
        SecondaryTabView secondaryTabViewL = l(tab);
        b(secondaryTabViewL, -1);
        this.f25790a.add(Integer.valueOf(secondaryTabViewL.getId()));
        secondaryTabViewL.c(tab.getText(), true);
        secondaryTabViewL.setSelected(this.e);
        if (z4) {
            setFilteredTab(secondaryTabViewL);
            secondaryTabViewL.setActivated(true);
        }
        requestLayout();
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void d(int i10) {
        FilterSortView2.TabView tabViewI = i(i10);
        if (tabViewI instanceof SecondaryTabView) {
            ((SecondaryTabView) tabViewI).f();
        }
        if (this.f25207k) {
            requestLayout();
        }
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void e(@NonNull ActionBar.Tab tab, int i10, boolean z4) {
        SecondaryTabView secondaryTabViewL = l(tab);
        b(secondaryTabViewL, i10);
        this.f25790a.add(Integer.valueOf(secondaryTabViewL.getId()));
        secondaryTabViewL.c(tab.getText(), true);
        secondaryTabViewL.setSelected(this.e);
        if (z4) {
            setFilteredTab(secondaryTabViewL);
            secondaryTabViewL.setActivated(true);
        }
        requestLayout();
    }

    @Override // miuix.appcompat.internal.app.widget.q
    @NonNull
    public final ViewGroup f() {
        return this;
    }

    public int getDefaultTabTextStyle() {
        return C3113a.c.actionBarTabTextSecondaryStyle;
    }

    public int getTabActivatedTextStyle() {
        return C3113a.c.actionBarTabActivatedTextSecondaryStyle;
    }

    public int getTabContainerHeight() {
        return -2;
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public final void h() {
        this.d.removeAllViews();
        ArrayList<Integer> arrayList = this.f25790a;
        arrayList.clear();
        this.f25792f = 0;
        arrayList.clear();
        if (this.f25207k) {
            requestLayout();
        }
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void j(int i10, float f10, boolean z4, boolean z7) {
    }

    public final SecondaryTabView l(ActionBar.Tab tab) {
        SecondaryTabView secondaryTabView = (SecondaryTabView) LayoutInflater.from(getContext()).inflate(C3113a.j.miuix_appcompat_action_bar_filter_tab_view, (ViewGroup) null);
        secondaryTabView.f25211m = this;
        secondaryTabView.f25210l = tab;
        secondaryTabView.f();
        secondaryTabView.setFocusable(true);
        if (this.f25205i == null) {
            a aVar = new a();
            aVar.f25215a = new WeakReference<>(this);
            this.f25205i = aVar;
        }
        secondaryTabView.setOnClickListener(this.f25205i);
        secondaryTabView.setEnabled(getEnabled());
        secondaryTabView.setTextAppearance(this.f25208l);
        secondaryTabView.setActivatedTextAppearance(this.f25209m);
        return secondaryTabView;
    }

    @Override // miuix.miuixbasewidget.widget.FilterSortView2, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12 = this.f25206j;
        if (i12 != -2) {
            i11 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageScrollStateChanged(int i10) {
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageSelected(int i10) {
        FilterSortView2.TabView tabViewI = i(i10);
        if (tabViewI instanceof SecondaryTabView) {
            setFilteredTab(tabViewI);
        }
    }

    public void setAllowCollapse(boolean z4) {
        this.f25207k = z4;
    }

    public void setContentHeight(int i10) {
        if (this.f25206j != i10) {
            this.f25206j = i10;
            requestLayout();
        }
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public void setParentBlurEnabled(boolean z4) {
    }

    @Override // miuix.appcompat.internal.app.widget.q
    public void setTabSelected(int i10) {
        setFilteredTab(i10);
    }
}
