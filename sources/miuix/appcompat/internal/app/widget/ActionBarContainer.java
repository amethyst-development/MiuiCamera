package miuix.appcompat.internal.app.widget;

import A3.m2;
import Ih.f;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.internal.view.menu.action.ResponsiveActionMenuView;
import miuix.view.i;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class ActionBarContainer extends FrameLayout implements miuix.view.b, ActionBar.a {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f24759V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f24760W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f24761a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f24762a0;
    public ScrollingTabContainerView b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f24763b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarView f24764c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f24765c0;
    public int d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f24766d0;
    public boolean e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f24767e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContextView f24768f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f24769f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24770g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public e f24771g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f24772h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final CopyOnWriteArrayList f24773h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f24774i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable[] f24775j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f24776k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f24777l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f24778m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f24779n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f24780o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final miuix.view.i f24781p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final Ih.g f24782q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f24783r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f24784s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Boolean f24785t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Boolean f24786u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public miuix.appcompat.internal.view.menu.action.b f24787w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public miuix.appcompat.internal.view.menu.action.b f24788x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Rect f24789y;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ActionBarContainer.this.setVisibility(8);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ActionBarContainer.this.getClass();
        }
    }

    public class c implements i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f24794a;

        public c() {
            Context context = ActionBarContainer.this.getContext();
            int i10 = C3113a.e.miuix_default_color_on_surface_light;
            int i11 = Ih.k.f3826a;
            this.f24794a = Ih.k.l(ContextCompat.getColor(context, i10));
        }

        @Override // miuix.view.i.a
        public final boolean a() {
            Integer numD;
            ActionBarContainer actionBarContainer = ActionBarContainer.this;
            Drawable drawable = actionBarContainer.f24774i;
            boolean z4 = this.f24794a;
            return (drawable == null || (numD = Ih.k.d(drawable)) == null) ? !z4 && Zh.d.d(actionBarContainer.getContext(), C3113a.c.isLightTheme, true) : Ih.k.l(numD.intValue()) && !z4;
        }

        @Override // miuix.view.i.a
        @Nullable
        public final f.b b(boolean z4) {
            Ih.f fVarB;
            Ih.g gVar = ActionBarContainer.this.f24782q;
            if (gVar == null || (fVarB = gVar.b(z4)) == null) {
                return null;
            }
            return fVarB.f3797c;
        }

        @Override // miuix.view.i.a
        public final void d(boolean z4) {
            ActionBarContainer actionBarContainer = ActionBarContainer.this;
            if (actionBarContainer.f24778m) {
                actionBarContainer.f24784s = z4;
                if (actionBarContainer.f24787w != null) {
                    Boolean bool = actionBarContainer.f24786u;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : z4;
                    if (z4) {
                        actionBarContainer.f24787w.setSupportBlur(true);
                        actionBarContainer.f24787w.setEnableBlur(true);
                    }
                    actionBarContainer.f24787w.i(zBooleanValue);
                }
            }
        }

        @Override // miuix.view.i.a
        public final void e(boolean z4) {
            ActionBarContainer actionBarContainer = ActionBarContainer.this;
            if (z4) {
                actionBarContainer.f24780o = false;
            } else {
                actionBarContainer.f24780o = true;
            }
            ActionBarView actionBarView = actionBarContainer.f24764c;
            if (actionBarView != null) {
                actionBarView.setApplyBgBlur(z4);
            }
            ActionBarContextView actionBarContextView = actionBarContainer.f24768f;
            if (actionBarContextView != null) {
                actionBarContextView.x(z4);
            }
            actionBarContainer.invalidate();
        }

        @Override // miuix.view.i.a
        @Nullable
        public final Drawable getBackground() {
            return ActionBarContainer.this.f24774i;
        }

        @Override // miuix.view.i.a
        public final int getBackgroundColor() {
            Integer numB;
            if (!this.f24794a || (numB = Zh.d.b(ActionBarContainer.this.getContext(), Pi.a.colorSurface)) == null) {
                return 0;
            }
            return numB.intValue();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean z4 = false;
        this.f24783r = false;
        this.f24784s = false;
        this.f24785t = null;
        this.f24786u = null;
        this.f24787w = null;
        this.f24788x = null;
        this.f24760W = false;
        this.f24765c0 = -1;
        this.f24766d0 = 0.0f;
        this.f24767e0 = 0;
        this.f24769f0 = 0;
        this.f24771g0 = null;
        this.f24773h0 = new CopyOnWriteArrayList();
        new a();
        new b();
        setBackground(null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.ActionBar);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C3113a.m.ActionBar_android_background);
        this.f24774i = drawable;
        this.f24775j = new Drawable[]{drawable, typedArrayObtainStyledAttributes.getDrawable(C3113a.m.ActionBar_actionBarEmbededTabsBackground), typedArrayObtainStyledAttributes.getDrawable(C3113a.m.ActionBar_actionBarStackedBackground)};
        typedArrayObtainStyledAttributes.getBoolean(C3113a.m.ActionBar_customViewAutoFitSystemWindow, false);
        if (getId() == C3113a.h.split_action_bar) {
            this.f24778m = true;
            this.f24777l = typedArrayObtainStyledAttributes.getDrawable(C3113a.m.ActionBar_android_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f24778m) {
            setPadding(0, 0, 0, 0);
        }
        o();
        if (!this.f24778m ? !(this.f24774i != null || this.f24776k != null) : this.f24777l == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        this.f24780o = true;
        if (!Ih.d.f3794a.booleanValue()) {
            this.f24781p = null;
        } else {
            this.f24782q = Ih.g.a(Ec.a.j() > 2 ? Si.b.f8487a : Si.a.f8486a);
            this.f24781p = new miuix.view.i(context, this, false, true, new c());
        }
    }

    public static int k(miuix.appcompat.internal.view.menu.action.b bVar) {
        if (bVar == null || bVar.getVisibility() != 0 || bVar.getAlpha() == 0.0f || bVar.getCollapsedHeight() <= 0) {
            return 0;
        }
        return Math.max(0, bVar.getCollapsedHeight());
    }

    public static int l(miuix.appcompat.internal.view.menu.action.b bVar) {
        if (bVar == null || bVar.getVisibility() != 0 || bVar.getAlpha() == 0.0f || bVar.getCollapsedHeight() <= 0) {
            return 0;
        }
        return Math.max(0, (int) (bVar.getCollapsedHeight() - bVar.getTranslationY()));
    }

    public final void b(View view) {
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        Rect rect = this.f24789y;
        marginLayoutParams.topMargin = rect != null ? rect.top : 0;
        view.setLayoutParams(marginLayoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f24774i;
        if (drawable != null && drawable.isStateful()) {
            this.f24774i.setState(getDrawableState());
        }
        Drawable drawable2 = this.f24776k;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f24776k.setState(getDrawableState());
        }
        Drawable drawable3 = this.f24777l;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f24777l.setState(getDrawableState());
    }

    public e getActionBarCoordinateListener() {
        return this.f24771g0;
    }

    public int getCollapsedHeight() {
        int collapsedHeight;
        int i10;
        ActionBarContextView actionBarContextView = this.f24768f;
        if (actionBarContextView == null || actionBarContextView.getVisibility() == 8 || this.f24768f.getMeasuredHeight() <= 0) {
            ActionBarView actionBarView = this.f24764c;
            if (actionBarView == null) {
                return 0;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) actionBarView.getLayoutParams();
            collapsedHeight = this.f24764c.getCollapsedHeight();
            i10 = marginLayoutParams.topMargin;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f24768f.getLayoutParams();
            collapsedHeight = this.f24768f.getCollapsedHeight();
            i10 = marginLayoutParams2.topMargin;
        }
        return collapsedHeight + i10;
    }

    @Nullable
    public /* bridge */ /* synthetic */ Ih.f getCurrentMaterial() {
        return null;
    }

    public int getExpandedHeight() {
        int expandedHeight;
        int i10;
        ActionBarContextView actionBarContextView = this.f24768f;
        if (actionBarContextView == null || actionBarContextView.getVisibility() == 8 || this.f24768f.getMeasuredHeight() <= 0) {
            ActionBarView actionBarView = this.f24764c;
            if (actionBarView == null) {
                return 0;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) actionBarView.getLayoutParams();
            expandedHeight = this.f24764c.getExpandedHeight();
            i10 = marginLayoutParams.topMargin;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f24768f.getLayoutParams();
            expandedHeight = this.f24768f.getExpandedHeight();
            i10 = marginLayoutParams2.topMargin;
        }
        return expandedHeight + i10;
    }

    public int getInsetHeight() {
        if (this.f24778m) {
            return Math.max(Math.max(0, l(this.f24788x)), l(this.f24787w));
        }
        return 0;
    }

    @Nullable
    public /* bridge */ /* synthetic */ Ih.g getMaterial() {
        return null;
    }

    public Rect getPendingInsets() {
        return this.f24789y;
    }

    public Drawable getPrimaryBackground() {
        return this.f24774i;
    }

    public int getSplitCollapsedHeight() {
        if (this.f24778m) {
            return Math.max(Math.max(0, k(this.f24788x)), k(this.f24787w));
        }
        return 0;
    }

    public View getTabContainer() {
        return this.b;
    }

    @Override // miuix.view.b
    public final void i(boolean z4) {
        miuix.view.i iVar = this.f24781p;
        if (iVar == null || this.f24778m) {
            return;
        }
        if (z4 && getVisibility() == 0) {
            iVar.i(true);
        } else {
            iVar.i(false);
        }
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void j(int i10, float f10, boolean z4, boolean z7) {
        miuix.appcompat.internal.view.menu.action.b bVar;
        if (!this.f24778m || (bVar = this.f24787w) == null) {
            return;
        }
        bVar.l(i10, f10, z4, z7);
    }

    public final boolean m() {
        miuix.view.i iVar = this.f24781p;
        if (iVar == null) {
            return false;
        }
        return iVar.e;
    }

    public final void n(miuix.appcompat.internal.view.menu.action.b bVar) {
        this.f24788x = bVar;
        if (bVar != null) {
            boolean z4 = false;
            miuix.view.i iVar = this.f24781p;
            if (iVar == null ? false : iVar.d) {
                Boolean bool = this.f24786u;
                if ((bool != null ? bool.booleanValue() : m()) && bVar.getMeasuredWidth() > 0 && bVar.getMeasuredHeight() > 0) {
                    z4 = true;
                }
                bVar.i(z4);
            }
        }
    }

    public final void o() {
        TypedValue typedValueJ;
        if (this.f24778m && (typedValueJ = Zh.d.j(getContext(), C3113a.c.actionBarSplitMaxPercentageHeight)) != null && typedValueJ.type == 6) {
            Context context = getContext();
            Point point = new Point();
            Ih.o.d(context, point);
            float f10 = point.y;
            this.f24765c0 = View.MeasureSpec.makeMeasureSpec((int) typedValueJ.getFraction(f10, f10), Integer.MIN_VALUE);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        o();
        miuix.view.i iVar = this.f24781p;
        if (iVar != null) {
            iVar.c();
            if (iVar.e) {
                return;
            }
            p(false);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setActionBarCoordinateListener(null);
        this.f24773h0.clear();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable;
        if (getWidth() == 0 || getHeight() == 0 || this.f24778m || (drawable = this.f24774i) == null || !this.f24780o) {
            return;
        }
        drawable.draw(canvas);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f24764c = (ActionBarView) findViewById(C3113a.h.action_bar);
        this.f24768f = (ActionBarContextView) findViewById(C3113a.h.action_context_bar);
        ActionBarView actionBarView = this.f24764c;
        if (actionBarView != null) {
            actionBarView.f25237q = this.f24773h0;
            this.d = actionBarView.getExpandState();
            this.e = this.f24764c.f25242w;
        }
        ActionBarContextView actionBarContextView = this.f24768f;
        if (actionBarContextView != null) {
            this.f24770g = actionBarContextView.getExpandState();
            ActionBarContextView actionBarContextView2 = this.f24768f;
            this.f24772h = actionBarContextView2.f25242w;
            actionBarContextView2.setActionBarView(this.f24764c);
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        return !this.f24778m;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f24761a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018e  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        ActionBarView actionBarView;
        Drawable[] drawableArr;
        char c6;
        boolean z7;
        int i14;
        int expandedHeight;
        int collapsedHeight;
        ActionBarView actionBarView2;
        int i15;
        int i16;
        e eVar;
        super.onLayout(z4, i10, i11, i12, i13);
        int measuredHeight = getMeasuredHeight();
        getMeasuredWidth();
        float f10 = getContext().getResources().getDisplayMetrics().density;
        ScrollingTabContainerView scrollingTabContainerView = this.b;
        boolean z10 = false;
        if (scrollingTabContainerView != null && scrollingTabContainerView.getVisibility() != 8) {
            int measuredHeight2 = this.b.getMeasuredHeight();
            ActionBarView actionBarView3 = this.f24764c;
            if (actionBarView3 == null || actionBarView3.getVisibility() != 0 || this.f24764c.getMeasuredHeight() <= 0) {
                Rect rect = this.f24789y;
                measuredHeight2 += rect != null ? rect.top : 0;
                ScrollingTabContainerView scrollingTabContainerView2 = this.b;
                int paddingLeft = scrollingTabContainerView2.getPaddingLeft();
                Rect rect2 = this.f24789y;
                scrollingTabContainerView2.setPadding(paddingLeft, rect2 != null ? rect2.top + this.f24759V : this.f24759V, this.b.getPaddingRight(), this.b.getPaddingBottom());
            } else {
                ScrollingTabContainerView scrollingTabContainerView3 = this.b;
                scrollingTabContainerView3.setPadding(scrollingTabContainerView3.getPaddingLeft(), this.f24759V, this.b.getPaddingRight(), this.b.getPaddingBottom());
            }
            this.b.layout(i10, measuredHeight - measuredHeight2, i12, measuredHeight);
        }
        boolean z11 = this.f24778m;
        if (z11) {
            Drawable drawable = this.f24777l;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                z7 = true;
            }
            z7 = false;
        } else {
            if (!this.f24760W && !z11 && (actionBarView = this.f24764c) != null && this.f24774i != null && (drawableArr = this.f24775j) != null && drawableArr.length >= 3) {
                if (actionBarView.K()) {
                    int displayOptions = this.f24764c.getDisplayOptions();
                    c6 = ((displayOptions & 2) == 0 && (displayOptions & 4) == 0 && (displayOptions & 16) == 0) ? (char) 1 : (char) 2;
                } else {
                    c6 = 0;
                }
                Drawable drawable2 = drawableArr[c6];
                if (drawable2 != null) {
                    this.f24774i = drawable2;
                }
            }
            Drawable drawable3 = this.f24774i;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, i12 - i10, measuredHeight);
                z7 = true;
            }
            z7 = false;
        }
        ActionBarContextView actionBarContextView = this.f24768f;
        if (actionBarContextView == null || !this.f24779n) {
            ActionBarView actionBarView4 = this.f24764c;
            if (actionBarView4 == null) {
                i14 = 0;
                this.f24769f0 = Math.max(0, this.f24769f0);
                float f11 = i14 != 0 ? 1.0f : ((i14 - r8) * 1.0f) / i14;
                this.f24767e0 = i14;
                float fMin = Math.min(1.0f, f11);
                if (getTranslationY() < 0.0f) {
                    fMin = 0.0f;
                }
                if (this.f24762a0 && (eVar = this.f24771g0) != null) {
                    ((m2) eVar).a(this.f24769f0 + this.f24763b0, this.f24767e0);
                }
                actionBarView2 = this.f24764c;
                if (actionBarView2 != null && actionBarView2.f25238r == 2) {
                    i15 = actionBarView2.f25241u;
                    i16 = actionBarView2.f25022M1;
                    if (i16 != 0) {
                        i15 = 0;
                    } else if (i16 == actionBarView2.f25091y0.getMeasuredHeight() + actionBarView2.f25030Q1) {
                        i15 = 1;
                    }
                    if (actionBarView2.f25241u != i15) {
                        actionBarView2.f25241u = i15;
                        actionBarView2.f25239s = i15;
                        z10 = true;
                    }
                }
                for (miuix.appcompat.app.e eVar2 : this.f24773h0) {
                    eVar2.getClass();
                    if (z10) {
                        eVar2.a(this.f24764c.f25241u);
                    }
                }
                this.f24766d0 = fMin;
                if (z7) {
                    return;
                }
                invalidate();
                return;
            }
            this.f24769f0 = actionBarView4.getMeasuredHeight() - this.f24764c.getCollapsedHeight();
            expandedHeight = this.f24764c.getExpandedHeight();
            collapsedHeight = this.f24764c.getCollapsedHeight();
        } else {
            this.f24769f0 = actionBarContextView.getMeasuredHeight() - this.f24768f.getCollapsedHeight();
            expandedHeight = this.f24768f.getExpandedHeight();
            collapsedHeight = this.f24768f.getCollapsedHeight();
        }
        i14 = expandedHeight - collapsedHeight;
        this.f24769f0 = Math.max(0, this.f24769f0);
        if (i14 != 0) {
        }
        this.f24767e0 = i14;
        float fMin2 = Math.min(1.0f, f11);
        if (getTranslationY() < 0.0f) {
        }
        if (this.f24762a0) {
            ((m2) eVar).a(this.f24769f0 + this.f24763b0, this.f24767e0);
        }
        actionBarView2 = this.f24764c;
        if (actionBarView2 != null) {
            i15 = actionBarView2.f25241u;
            i16 = actionBarView2.f25022M1;
            if (i16 != 0) {
            }
            if (actionBarView2.f25241u != i15) {
            }
        }
        while (r8.hasNext()) {
        }
        this.f24766d0 = fMin2;
        if (z7) {
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int measuredHeight;
        int measuredHeight2;
        Rect rect;
        if (this.f24778m) {
            if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
                i10 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i10), 1073741824);
            }
            int i12 = this.f24765c0;
            if (i12 != -1) {
                i11 = i12;
            }
            super.onMeasure(i10, i11);
            int childCount = getChildCount();
            int iMax = 0;
            for (int i13 = 0; i13 < childCount; i13++) {
                iMax = Math.max(iMax, getChildAt(i13).getMeasuredHeight());
            }
            if (iMax == 0) {
                setMeasuredDimension(0, 0);
                return;
            }
            miuix.appcompat.internal.view.menu.action.b bVar = this.f24787w;
            if (bVar == null || !bVar.k()) {
                return;
            }
            miuix.appcompat.internal.view.menu.action.b bVar2 = this.f24787w;
            if (!(bVar2 instanceof ResponsiveActionMenuView) || ((ResponsiveActionMenuView) bVar2).f25337f) {
                return;
            }
            setMeasuredDimension(getMeasuredWidth(), iMax);
            return;
        }
        ScrollingTabContainerView scrollingTabContainerView = this.b;
        if (scrollingTabContainerView != null) {
            scrollingTabContainerView.setPadding(scrollingTabContainerView.getPaddingLeft(), this.f24759V, this.b.getPaddingRight(), this.b.getPaddingBottom());
        }
        b(this.f24764c);
        b(this.f24768f);
        super.onMeasure(i10, i11);
        ActionBarView actionBarView = this.f24764c;
        boolean z4 = (actionBarView == null || actionBarView.getVisibility() == 8 || this.f24764c.getMeasuredHeight() <= 0) ? false : true;
        if (z4) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f24764c.getLayoutParams();
            ActionBarView actionBarView2 = this.f24764c;
            measuredHeight = actionBarView2.f25060h1 ? layoutParams.topMargin : layoutParams.bottomMargin + actionBarView2.getMeasuredHeight() + layoutParams.topMargin;
        } else {
            measuredHeight = 0;
        }
        ActionBarContextView actionBarContextView = this.f24768f;
        if (actionBarContextView == null || actionBarContextView.getVisibility() == 8 || this.f24768f.getMeasuredHeight() <= 0) {
            measuredHeight2 = 0;
        } else {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f24768f.getLayoutParams();
            measuredHeight2 = this.f24768f.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
        }
        if (measuredHeight > 0 || measuredHeight2 > 0) {
            setMeasuredDimension(getMeasuredWidth(), Math.max(measuredHeight, measuredHeight2));
        }
        ScrollingTabContainerView scrollingTabContainerView2 = this.b;
        if (scrollingTabContainerView2 != null && scrollingTabContainerView2.getVisibility() != 8 && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE) {
            setMeasuredDimension(getMeasuredWidth(), Math.min(this.b.getMeasuredHeight() + measuredHeight, View.MeasureSpec.getSize(i11)) + ((z4 || (rect = this.f24789y) == null) ? 0 : rect.top));
        }
        int i14 = 0;
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() == 0 && childAt.getMeasuredHeight() > 0 && childAt.getMeasuredWidth() > 0) {
                i14++;
            }
        }
        if (i14 == 0) {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageScrollStateChanged(int i10) {
    }

    @Override // miuix.appcompat.app.ActionBar.a
    public final void onPageSelected(int i10) {
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i10 = savedState.f24790a;
        if (i10 == -1) {
            this.f24785t = null;
        } else if (i10 == 0) {
            this.f24785t = Boolean.FALSE;
        } else if (i10 == 1) {
            this.f24785t = Boolean.TRUE;
        }
        int i11 = savedState.b;
        if (i11 == -1) {
            this.f24786u = null;
        } else if (i11 == 0) {
            this.f24786u = Boolean.FALSE;
        } else if (i11 == 1) {
            this.f24786u = Boolean.TRUE;
        }
        if (savedState.f24791c) {
            setSupportBlur(true);
        }
        if (savedState.d) {
            setEnableBlur(true);
        }
        if (savedState.e && m()) {
            i(true);
        }
    }

    @Override // android.view.View
    @Nullable
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Boolean bool = this.f24785t;
        int i10 = 1;
        savedState.f24790a = bool == null ? -1 : bool.booleanValue() ? 1 : 0;
        Boolean bool2 = this.f24786u;
        if (bool2 == null) {
            i10 = -1;
        } else if (!bool2.booleanValue()) {
            i10 = 0;
        }
        savedState.b = i10;
        miuix.view.i iVar = this.f24781p;
        savedState.f24791c = iVar == null ? false : iVar.d;
        savedState.d = m();
        savedState.e = iVar != null ? iVar.f26629g : false;
        return savedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.f24778m && super.onTouchEvent(motionEvent);
    }

    public final void p(boolean z4) {
        if (z4) {
            this.f24780o = false;
        } else {
            this.f24780o = true;
        }
        ActionBarContextView actionBarContextView = this.f24768f;
        if (actionBarContextView != null) {
            actionBarContextView.x(z4);
        }
        ActionBarView actionBarView = this.f24764c;
        if (actionBarView != null) {
            actionBarView.setApplyBgBlur(z4);
        }
        invalidate();
    }

    public void setActionBarBlur(@Nullable Boolean bool) {
        if (m()) {
            if (bool == null) {
                this.f24785t = null;
                i(this.f24783r);
                return;
            }
            Boolean bool2 = this.f24785t;
            if (bool2 == null || bool2.booleanValue() != bool.booleanValue()) {
                this.f24785t = bool;
                i(bool.booleanValue());
            }
        }
    }

    public void setActionBarBlurByNestedScrolled(boolean z4) {
        this.f24783r = z4;
        if (this.f24785t != null) {
            return;
        }
        i(z4);
    }

    public void setActionBarContextView(ActionBarContextView actionBarContextView) {
        this.f24768f = actionBarContextView;
        if (actionBarContextView != null) {
            actionBarContextView.setActionBarView(this.f24764c);
            this.f24770g = this.f24768f.getExpandState();
            this.f24772h = this.f24768f.f25242w;
        }
    }

    public void setActionBarCoordinateListener(e eVar) {
        this.f24771g0 = eVar;
    }

    @Override // android.view.View
    public void setAlpha(float f10) {
        super.setAlpha(f10);
    }

    public void setCoordinatedOffsetYInSearchModeAnimation(int i10) {
        this.f24763b0 = i10;
        e eVar = this.f24771g0;
        if (eVar != null) {
            ((m2) eVar).a(this.f24769f0 + i10, this.f24767e0);
        }
    }

    public void setEnableBlur(boolean z4) {
        miuix.view.i iVar = this.f24781p;
        if (iVar == null) {
            return;
        }
        iVar.e(z4);
    }

    public void setIsMiuixFloating(boolean z4) {
        ActionBarView actionBarView = this.f24764c;
        if (actionBarView != null) {
            if (z4) {
                this.d = actionBarView.getExpandState();
                ActionBarView actionBarView2 = this.f24764c;
                this.e = actionBarView2.f25242w;
                actionBarView2.setExpandState(0);
                this.f24764c.setResizable(false);
            } else {
                actionBarView.setResizable(this.e);
                this.f24764c.setExpandState(this.d);
            }
        }
        ActionBarContextView actionBarContextView = this.f24768f;
        if (actionBarContextView != null) {
            if (!z4) {
                actionBarContextView.setResizable(this.f24772h);
                this.f24768f.setExpandState(this.f24770g);
                return;
            }
            this.f24770g = actionBarContextView.getExpandState();
            ActionBarContextView actionBarContextView2 = this.f24768f;
            this.f24772h = actionBarContextView2.f25242w;
            actionBarContextView2.setExpandState(0);
            this.f24768f.setResizable(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* bridge */ /* synthetic */ void setMaterial(@Nullable Ih.f fVar) {
    }

    public void setMiuixFloatingOnInit(boolean z4) {
        ActionBarView actionBarView = this.f24764c;
        if (actionBarView != null && z4) {
            this.e = actionBarView.f25242w;
            actionBarView.setExpandState(0);
            this.f24764c.setResizable(false);
            this.d = this.f24764c.getExpandState();
        }
        ActionBarContextView actionBarContextView = this.f24768f;
        if (actionBarContextView == null || !z4) {
            return;
        }
        this.f24772h = actionBarContextView.f25242w;
        actionBarContextView.setExpandState(0);
        this.f24768f.setResizable(false);
        this.f24770g = this.f24768f.getExpandState();
    }

    public void setOverlayMode(boolean z4) {
        this.f24762a0 = z4;
    }

    public void setPendingInsets(Rect rect) {
        if (this.f24778m) {
            return;
        }
        if (this.f24789y == null) {
            this.f24789y = new Rect();
        }
        if (Objects.equals(this.f24789y, rect)) {
            return;
        }
        this.f24789y.set(rect);
        b(this.f24764c);
        b(this.f24768f);
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f24774i;
        Rect rect = null;
        if (drawable2 != null) {
            Rect bounds = drawable2.getBounds();
            this.f24774i.setCallback(null);
            unscheduleDrawable(this.f24774i);
            rect = bounds;
        }
        this.f24774i = drawable;
        boolean z4 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (rect == null) {
                requestLayout();
            } else {
                this.f24774i.setBounds(rect);
            }
            this.f24760W = true;
        } else {
            this.f24760W = false;
        }
        if (!this.f24778m ? !(this.f24774i != null || this.f24776k != null) : this.f24777l == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
    }

    public void setSplitActionBarBlur(@Nullable Boolean bool) {
        if (this.f24778m) {
            this.f24786u = bool;
            miuix.appcompat.internal.view.menu.action.b bVar = this.f24788x;
            if (bVar != null) {
                bVar.i(bool != null ? bool.booleanValue() : this.f24784s);
            }
            miuix.appcompat.internal.view.menu.action.b bVar2 = this.f24787w;
            if (bVar2 != null) {
                bVar2.i(bool != null ? bool.booleanValue() : this.f24784s);
            }
        }
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2 = this.f24777l;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f24777l);
        }
        this.f24777l = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        boolean z4 = false;
        if (!this.f24778m ? !(this.f24774i != null || this.f24776k != null) : this.f24777l == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.f24776k;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f24776k);
        }
        this.f24776k = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        boolean z4 = false;
        if (!this.f24778m ? !(this.f24774i != null || this.f24776k != null) : this.f24777l == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        ScrollingTabContainerView scrollingTabContainerView = this.b;
        if (scrollingTabContainerView != null) {
            scrollingTabContainerView.setBackground(this.f24776k);
        }
    }

    public void setSupportBlur(boolean z4) {
        miuix.view.i iVar = this.f24781p;
        if (iVar != null) {
            iVar.d = z4;
        }
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        ScrollingTabContainerView scrollingTabContainerView2 = this.b;
        if (scrollingTabContainerView2 != null) {
            removeView(scrollingTabContainerView2);
        }
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
            this.f24759V = scrollingTabContainerView.getPaddingTop();
        } else {
            ScrollingTabContainerView scrollingTabContainerView3 = this.b;
            if (scrollingTabContainerView3 != null) {
                scrollingTabContainerView3.setBackground(null);
            }
        }
        this.b = scrollingTabContainerView;
    }

    public void setTransitioning(boolean z4) {
        this.f24761a = z4;
        setDescendantFocusability(z4 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z4 = i10 == 0;
        Drawable drawable = this.f24774i;
        if (drawable != null) {
            drawable.setVisible(z4, false);
        }
        Drawable drawable2 = this.f24776k;
        if (drawable2 != null) {
            drawable2.setVisible(z4, false);
        }
        Drawable drawable3 = this.f24777l;
        if (drawable3 != null) {
            drawable3.setVisible(z4, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f24774i;
        boolean z4 = this.f24778m;
        return (drawable == drawable2 && !z4) || (drawable == this.f24777l && z4) || super.verifyDrawable(drawable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* bridge */ /* synthetic */ void setMaterial(@Nullable Ih.g gVar) {
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.ClassLoaderCreator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24790a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f24791c;
        public boolean d;
        public boolean e;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f24790a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.f24791c ? 1 : 0);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeInt(this.e ? 1 : 0);
        }

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f24790a = parcel.readInt();
                savedState.b = parcel.readInt();
                savedState.f24791c = parcel.readInt() != 0;
                savedState.d = parcel.readInt() != 0;
                savedState.e = parcel.readInt() != 0;
                return savedState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new SavedState[i10];
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState(parcel, classLoader);
                savedState.f24790a = parcel.readInt();
                savedState.b = parcel.readInt();
                savedState.f24791c = parcel.readInt() != 0;
                savedState.d = parcel.readInt() != 0;
                savedState.e = parcel.readInt() != 0;
                return savedState;
            }
        }
    }
}
