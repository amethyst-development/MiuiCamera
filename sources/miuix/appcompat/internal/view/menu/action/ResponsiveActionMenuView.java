package miuix.appcompat.internal.view.menu.action;

import Ih.f;
import Ih.g;
import Ih.h;
import Ih.k;
import K2.j;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import java.util.Collection;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.appcompat.internal.view.menu.action.ResponsiveActionMenuView;
import miuix.appcompat.internal.view.menu.action.b;
import miuix.view.i;
import oh.C3113a;
import rh.AbstractC3279a;
import yh.f;

/* JADX INFO: loaded from: classes6.dex */
public class ResponsiveActionMenuView extends miuix.appcompat.internal.view.menu.action.b {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Drawable f25330V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    @Nullable
    public final i f25331W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @Nullable
    public g f25332a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public f f25333b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Ah.e f25334c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f25335d0;
    public final Context e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final AttributeSet f25336e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25337f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public View f25338f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25339g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f25340g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25341h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Rect f25342h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25343i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f25344i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25345j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean[] f25346j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f25347k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f25348k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25349l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final boolean f25350l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f25351m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f25352m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @ColorInt
    public final int f25353n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final a f25354n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f25355o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f25356p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f25357q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f25358r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f25359s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f25360t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f25361u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f25362w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Drawable f25363x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public ColorDrawable f25364y;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), ResponsiveActionMenuView.this.f25351m);
        }
    }

    public class b extends TransitionListener {
        public b() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            int intValue = UpdateInfo.findByName(collection, TypedValues.AttributesType.S_TARGET).getIntValue();
            ResponsiveActionMenuView responsiveActionMenuView = ResponsiveActionMenuView.this;
            responsiveActionMenuView.f25340g0 = intValue;
            responsiveActionMenuView.requestLayout();
        }
    }

    public class c implements i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f25367a;

        public c() {
            Context context = ResponsiveActionMenuView.this.getContext();
            int i10 = C3113a.e.miuix_default_color_on_surface_light;
            int i11 = k.f3826a;
            this.f25367a = k.l(ContextCompat.getColor(context, i10));
        }

        @Override // miuix.view.i.a
        public final boolean a() {
            Integer numD;
            ResponsiveActionMenuView responsiveActionMenuView = ResponsiveActionMenuView.this;
            Drawable drawable = responsiveActionMenuView.f25337f ? responsiveActionMenuView.f25330V : responsiveActionMenuView.f25363x;
            boolean z4 = this.f25367a;
            return (drawable == null || (numD = k.d(drawable)) == null) ? !z4 && Zh.d.d(responsiveActionMenuView.getContext(), C3113a.c.isLightTheme, true) : k.l(numD.intValue()) && !z4;
        }

        @Override // miuix.view.i.a
        @Nullable
        public final f.b b(boolean z4) {
            Ih.f fVarB;
            g gVar = ResponsiveActionMenuView.this.f25332a0;
            if (gVar == null || (fVarB = gVar.b(z4)) == null) {
                return null;
            }
            return fVarB.f3797c;
        }

        @Override // miuix.view.i.a
        public final void d(boolean z4) {
        }

        @Override // miuix.view.i.a
        public final void e(boolean z4) {
            ResponsiveActionMenuView responsiveActionMenuView = ResponsiveActionMenuView.this;
            responsiveActionMenuView.f25348k0 = z4;
            responsiveActionMenuView.r();
        }

        @Override // miuix.view.i.a
        @Nullable
        public final Drawable getBackground() {
            ResponsiveActionMenuView responsiveActionMenuView = ResponsiveActionMenuView.this;
            return responsiveActionMenuView.f25337f ? responsiveActionMenuView.f25330V : responsiveActionMenuView.f25363x;
        }

        @Override // miuix.view.i.a
        public final int getBackgroundColor() {
            Integer numB;
            if (!this.f25367a || (numB = Zh.d.b(ResponsiveActionMenuView.this.getContext(), Pi.a.colorSurface)) == null) {
                return 0;
            }
            return numB.intValue();
        }
    }

    public ResponsiveActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25337f = false;
        this.f25339g = false;
        this.f25341h = false;
        this.f25333b0 = null;
        this.f25334c0 = null;
        this.f25340g0 = 0;
        this.f25344i0 = false;
        this.f25348k0 = false;
        this.f25350l0 = false;
        this.f25354n0 = new a();
        new AnimConfig().setEase(-2, 0.9f, 0.25f).addListeners(new b());
        boolean z4 = Zh.d.d(context, C3113a.c.largeFontAdaptationEnabled, true) && k.e(context) == 2;
        this.f25350l0 = z4;
        this.f25343i = z4 ? k.c(context, 16.0f) : k.c(context, 11.0f);
        Resources resources = context.getResources();
        this.f25345j = z4 ? resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_bottom_menu_height_in_large_font) : resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_bottom_menu_height);
        this.f25347k = k.c(context, 16.0f);
        this.f25349l = k.c(context, 196.0f);
        this.f25360t = k.c(context, 8.0f);
        this.f25361u = k.c(context, 5.0f);
        this.f25362w = k.c(context, 2.0f);
        this.f25351m = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_suspend_menu_bg_radius);
        this.f25353n = context.getResources().getColor(C3113a.e.miuix_appcompat_suspend_menu_mi_shadow);
        this.f25355o = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_suspend_menu_mi_shadow_radius);
        this.f25356p = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_suspend_menu_mi_shadow_radius_offset_x);
        this.f25357q = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_suspend_menu_mi_shadow_radius_offset_y);
        this.f25335d0 = context.getResources().getDisplayMetrics().densityDpi;
        this.e = context;
        this.f25336e0 = attributeSet;
        setClickable(true);
        p(attributeSet);
        setClipToPadding(false);
        setWillNotDraw(false);
        miuix.smooth.c.b(this, true);
        if (Ih.d.f3794a.booleanValue()) {
            this.f25332a0 = g.a(Ec.a.j() > 2 ? Si.b.f8487a : Si.a.f8486a);
            this.f25331W = new i(context, this, false, true, new c());
        } else {
            this.f25331W = null;
        }
        r();
    }

    private int getActionMenuItemCount() {
        int childCount = getChildCount();
        return indexOfChild(this.f25338f0) != -1 ? childCount - 1 : childCount;
    }

    private Rect getCustomViewClipBounds() {
        if (this.f25342h0 == null) {
            this.f25342h0 = new Rect();
        }
        this.f25342h0.set(0, 0, this.f25338f0.getMeasuredWidth(), this.f25338f0.getMeasuredHeight() - this.f25340g0);
        return this.f25342h0;
    }

    private int getMaxChildrenTotalHeight() {
        int childCount = getChildCount();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != this.f25338f0 && (childAt instanceof LinearLayout)) {
                LinearLayout linearLayout = (LinearLayout) childAt;
                int childCount2 = linearLayout.getChildCount();
                int measuredHeight = 0;
                for (int i12 = 0; i12 < childCount2; i12++) {
                    measuredHeight += linearLayout.getChildAt(i12).getMeasuredHeight();
                }
                if (i10 < measuredHeight) {
                    i10 = measuredHeight;
                }
            }
        }
        return i10;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b, miuix.appcompat.internal.view.menu.i
    public final boolean b(int i10) {
        View childAt = getChildAt(i10);
        if (childAt == this.f25338f0) {
            return false;
        }
        b.a aVar = (b.a) childAt.getLayoutParams();
        if (aVar != null && aVar.f25390a) {
            return false;
        }
        super.b(i10);
        return true;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public final void e() {
        setBackground(null);
    }

    public int getBottomMenuCustomViewOffset() {
        return this.f25340g0;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public int getCollapsedHeight() {
        if (this.f25341h) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int measuredHeight = getMeasuredHeight();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            measuredHeight = measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        }
        View view = (View) getParent();
        int measuredHeight2 = view != null ? view.getMeasuredHeight() : 0;
        if (measuredHeight2 <= 0) {
            return 0;
        }
        return Math.max(measuredHeight2, measuredHeight);
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    @Nullable
    public /* bridge */ /* synthetic */ Ih.f getCurrentMaterial() {
        return null;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    @Nullable
    public g getMaterial() {
        return this.f25332a0;
    }

    @Override // miuix.view.b
    public final void i(boolean z4) {
        i iVar = this.f25331W;
        if (iVar == null) {
            return;
        }
        iVar.i(z4);
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public final boolean k() {
        return this.f25339g;
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public final void l(int i10, float f10, boolean z4, boolean z7) {
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public final void m() {
        i(false);
        q(this);
        yh.f fVar = this.f25333b0;
        if (fVar != null) {
            Rh.c cVar = fVar.b;
            if (cVar.f8303l) {
                cVar.a(fVar, false);
            }
            ViewGroup viewGroup = (ViewGroup) getParent();
            viewGroup.removeView(this.f25333b0);
            viewGroup.removeOnLayoutChangeListener(this.f25334c0);
            this.f25333b0 = null;
        }
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public final void n() {
        r();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(int i10, int i11, boolean z4) {
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt != this.f25338f0) {
                if (childAt instanceof LinearLayout) {
                    ((LinearLayout) childAt).setGravity(1);
                }
                if (z4) {
                    childAt.setPadding(0, 0, 0, 0);
                } else if (k.k(this)) {
                    Context context = this.e;
                    int i13 = (!k.i(context) || k.m(context)) ? this.f25360t : this.f25361u;
                    childAt.setPadding(0, i13, 0, 0);
                }
                childAt.measure(i10, i11);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: android.view.ViewGroup */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [Ah.e, android.view.View$OnLayoutChangeListener] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z4 = h.f3821a;
        if (z4) {
            if (!this.f25337f) {
                q(this);
                h.a(this, 0, 0.0f, 0.0f, 0.0f, 1.0f);
                return;
            }
            if (z4 && this.f25346j0 == null) {
                this.f25346j0 = new boolean[2];
                View view = this;
                for (int i10 = 0; i10 < 2; i10++) {
                    Object parent = view.getParent();
                    if (!(parent instanceof ViewGroup)) {
                        break;
                    }
                    ViewGroup viewGroup = (ViewGroup) parent;
                    this.f25346j0[i10] = viewGroup.getClipChildren();
                    viewGroup.setClipChildren(false);
                    view = (View) parent;
                }
            }
            h.a(this, this.f25353n, this.f25356p, this.f25357q, this.f25351m, 1.0f);
            return;
        }
        if (!this.f25337f) {
            yh.f fVar = this.f25333b0;
            if (fVar != null) {
                Rh.c cVar = fVar.b;
                if (cVar.f8303l) {
                    cVar.a(fVar, false);
                }
                ViewGroup viewGroup2 = (ViewGroup) getParent();
                viewGroup2.removeOnLayoutChangeListener(this.f25334c0);
                viewGroup2.removeView(this.f25333b0);
                this.f25333b0 = null;
                return;
            }
            return;
        }
        if (this.f25333b0 == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
            yh.f fVar2 = new yh.f(getContext());
            fVar2.f30523a = 0;
            fVar2.f30524c = new Path();
            fVar2.d = fVar2.getContext().getResources().getDisplayMetrics().densityDpi;
            BlurMaskFilter.Blur blur = BlurMaskFilter.Blur.NORMAL;
            Rh.a aVar = new Rh.a(Color.parseColor("#0D000000"), Color.parseColor("#0DFFFFFF"), 0.0f, 0.0f, 50.0f, 1.0f);
            aVar.e = 6;
            Rh.c cVar2 = new Rh.c(fVar2.getContext(), aVar, Zh.d.d(fVar2.getContext(), C3113a.c.isLightTheme, true));
            fVar2.b = cVar2;
            cVar2.f8296c = false;
            float f10 = 0;
            cVar2.f8300i.set(0.0f, 0.0f, fVar2.getMeasuredWidth() - f10, fVar2.getMeasuredHeight() - f10);
            fVar2.setBackgroundColor(0);
            fVar2.setImportantForAccessibility(4);
            this.f25333b0 = fVar2;
            fVar2.setShadowHostViewRadius(this.f25351m);
            ViewGroup viewGroup3 = (ViewGroup) getParent();
            viewGroup3.addView(this.f25333b0, layoutParams);
            ?? r12 = new View.OnLayoutChangeListener() { // from class: Ah.e
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                    ResponsiveActionMenuView responsiveActionMenuView = this.f1004a;
                    yh.f fVar3 = responsiveActionMenuView.f25333b0;
                    if (fVar3 != null) {
                        fVar3.layout(responsiveActionMenuView.getLeft(), responsiveActionMenuView.getTop(), responsiveActionMenuView.getRight(), responsiveActionMenuView.getBottom());
                    }
                }
            };
            this.f25334c0 = r12;
            viewGroup3.addOnLayoutChangeListener(r12);
        }
    }

    @Override // miuix.appcompat.internal.view.menu.action.b, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Activity activity;
        super.onConfigurationChanged(configuration);
        i iVar = this.f25331W;
        if (iVar != null) {
            iVar.c();
        }
        int i10 = configuration.densityDpi;
        int i11 = this.f25335d0;
        Context context = this.e;
        if (i10 == i11) {
            boolean z4 = this.f25352m0;
            Context baseContext = context;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                        break;
                    }
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
            }
            if (z4 != AbstractC3279a.h(activity)) {
                this.f25352m0 = AbstractC3279a.h(context);
                p(this.f25336e0);
                r();
                return;
            }
            return;
        }
        this.f25335d0 = i10;
        boolean z7 = this.f25350l0;
        this.f25343i = z7 ? k.c(context, 16.0f) : k.c(context, 11.0f);
        this.f25347k = k.c(context, 16.0f);
        this.f25349l = k.c(context, 196.0f);
        this.f25360t = k.c(context, 8.0f);
        this.f25361u = k.c(context, 5.0f);
        this.f25362w = k.c(context, 2.0f);
        Resources resources = getContext().getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_bottom_menu_height);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_bottom_menu_height_in_large_font);
        if (z7) {
            dimensionPixelSize = dimensionPixelSize2;
        }
        this.f25345j = dimensionPixelSize;
        this.f25351m = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_suspend_menu_bg_radius);
        this.f25355o = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_suspend_menu_mi_shadow_radius);
        this.f25356p = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_suspend_menu_mi_shadow_radius_offset_x);
        float dimensionPixelSize3 = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_suspend_menu_mi_shadow_radius_offset_y);
        this.f25357q = dimensionPixelSize3;
        if (h.f3821a) {
            if (this.f25337f) {
                h.a(this, this.f25353n, this.f25356p, dimensionPixelSize3, this.f25355o, 1.0f);
            } else {
                h.a(this, 0, 0.0f, 0.0f, 0.0f, 1.0f);
            }
        }
        p(this.f25336e0);
        r();
        yh.f fVar = this.f25333b0;
        if (fVar != null) {
            fVar.setShadowHostViewRadius(this.f25351m);
        }
    }

    @Override // miuix.appcompat.internal.view.menu.action.b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        i(false);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054 A[PHI: r3
      0x0054: PHI (r3v1 int) = (r3v0 int), (r3v0 int), (r3v5 int) binds: [B:11:0x002e, B:13:0x0034, B:15:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int i14;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int measuredHeight2 = 0;
        if (this.f25339g) {
            View view = this.f25338f0;
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            View view2 = this.f25338f0;
            Zh.h.e(this, view2, 0, 0, view2.getMeasuredWidth(), this.f25338f0.getMeasuredHeight());
            return;
        }
        View view3 = this.f25338f0;
        boolean z7 = false;
        if (view3 == null || view3.getVisibility() == 8) {
            i14 = measuredHeight2;
        } else {
            View view4 = this.f25338f0;
            Zh.h.e(this, view4, 0, 0, view4.getMeasuredWidth(), this.f25338f0.getMeasuredHeight());
            measuredHeight2 = this.f25338f0.getMeasuredHeight() - this.f25340g0;
            if (measuredHeight2 < 0) {
                i14 = 0;
            }
        }
        int childCount = getChildCount();
        int actionMenuItemCount = getActionMenuItemCount();
        int iB = androidx.appcompat.widget.a.b((measuredWidth - getPaddingStart()) - getPaddingEnd(), ((actionMenuItemCount - 1) * this.f25343i) + (this.f25358r * actionMenuItemCount), 2, getPaddingStart());
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt != this.f25338f0) {
                Zh.h.e(this, childAt, iB, i14, childAt.getMeasuredWidth() + iB, measuredHeight);
                iB = childAt.getMeasuredWidth() + this.f25343i + iB;
            }
        }
        i iVar = this.f25331W;
        if ((iVar == null ? false : iVar.e) && measuredWidth > 0 && measuredHeight > 0) {
            z7 = true;
        }
        i(z7);
    }

    @Override // miuix.appcompat.internal.view.menu.action.b, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        this.f25339g = false;
        this.f25341h = false;
        int paddingBottom = getPaddingBottom();
        int paddingTop = getPaddingTop() + paddingBottom;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int childCount = getChildCount();
        int actionMenuItemCount = getActionMenuItemCount();
        int size = View.MeasureSpec.getSize(i10);
        if (childCount == 0 || actionMenuItemCount == 0) {
            this.f25359s = 0;
            View view = this.f25338f0;
            if (view == null || view.getVisibility() == 8) {
                this.f25341h = true;
                setMeasuredDimension(0, 0);
            } else {
                this.f25339g = true;
                b.a aVar = (b.a) this.f25338f0.getLayoutParams();
                if (this.f25337f) {
                    this.f25338f0.measure(View.MeasureSpec.makeMeasureSpec(size - (this.f25347k * 2), 1073741824), ViewGroup.getChildMeasureSpec(i11, paddingTop, ((LinearLayout.LayoutParams) aVar).height));
                } else {
                    this.f25338f0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), ViewGroup.getChildMeasureSpec(i11, paddingTop, ((LinearLayout.LayoutParams) aVar).height));
                }
                this.f25338f0.setClipBounds(getCustomViewClipBounds());
                int measuredWidth = this.f25338f0.getMeasuredWidth();
                int measuredHeight = (this.f25338f0.getMeasuredHeight() + paddingTop) - this.f25340g0;
                setMeasuredDimension(measuredWidth, measuredHeight >= 0 ? measuredHeight : 0);
            }
            if (this.f25344i0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                int measuredHeight2 = getMeasuredHeight();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight2 = measuredHeight2 + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                }
                setTranslationY(measuredHeight2);
                return;
            }
            return;
        }
        if (this.f25337f) {
            Context context = this.e;
            this.f25358r = k.c(context, 115.0f);
            int iC = k.c(context, 80.0f);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iC, Integer.MIN_VALUE);
            int i12 = (actionMenuItemCount - 1) * this.f25343i;
            int i13 = (this.f25358r * actionMenuItemCount) + i12;
            int i14 = this.f25347k * 2;
            if (i13 >= size - i14) {
                this.f25358r = (((size - paddingRight) - i14) - i12) / actionMenuItemCount;
            }
            o(View.MeasureSpec.makeMeasureSpec(this.f25358r, 1073741824), iMakeMeasureSpec, true);
            int maxChildrenTotalHeight = (iC - ((this.f25362w * 2) + getMaxChildrenTotalHeight())) / 2;
            int childCount2 = getChildCount();
            for (int i15 = 0; i15 < childCount2; i15++) {
                View childAt = getChildAt(i15);
                if (childAt != this.f25338f0 && (childAt instanceof LinearLayout)) {
                    ((LinearLayout) childAt).setPadding(0, maxChildrenTotalHeight, 0, 0);
                }
            }
            this.f25359s = iC;
            size = Math.max(j.c(this.f25358r, actionMenuItemCount, paddingRight, i12), this.f25349l);
        } else {
            int i16 = ((size - paddingRight) - ((actionMenuItemCount - 1) * this.f25343i)) / actionMenuItemCount;
            this.f25358r = i16;
            int i17 = this.f25345j + paddingBottom;
            o(View.MeasureSpec.makeMeasureSpec(i16, 1073741824), View.MeasureSpec.makeMeasureSpec(i17, 1073741824), this.f25337f);
            this.f25359s = i17;
        }
        int measuredHeight3 = this.f25359s + paddingTop;
        if (!this.f25337f) {
            measuredHeight3 -= paddingBottom;
        }
        View view2 = this.f25338f0;
        if (view2 != null && view2.getVisibility() != 8) {
            this.f25338f0.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), ViewGroup.getChildMeasureSpec(i11, paddingTop, ((LinearLayout.LayoutParams) ((b.a) this.f25338f0.getLayoutParams())).height));
            this.f25338f0.setClipBounds(getCustomViewClipBounds());
            measuredHeight3 = (this.f25338f0.getMeasuredHeight() + measuredHeight3) - this.f25340g0;
        }
        setMeasuredDimension(size, measuredHeight3);
        if (this.f25344i0) {
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            int measuredHeight4 = getMeasuredHeight();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                measuredHeight4 = measuredHeight4 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            }
            setTranslationY(measuredHeight4);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        i(false);
    }

    public final void p(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        Activity activity;
        Context context = this.e;
        if (context == null) {
            return;
        }
        Context baseContext = context;
        while (true) {
            typedArrayObtainStyledAttributes = null;
            try {
                if (!(baseContext instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                        break;
                    }
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
            } catch (Throwable th2) {
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
                throw th2;
            }
        }
        this.f25352m0 = AbstractC3279a.h(activity);
        typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.ResponsiveActionMenuView, C3113a.c.responsiveActionMenuViewStyle, 0);
        this.f25363x = typedArrayObtainStyledAttributes.getDrawable(this.f25352m0 ? C3113a.m.ResponsiveActionMenuView_floatingWindowBottomMenuBackground : C3113a.m.ResponsiveActionMenuView_bottomMenuBackground);
        this.f25330V = typedArrayObtainStyledAttributes.getDrawable(this.f25352m0 ? C3113a.m.ResponsiveActionMenuView_floatingWindowSuspendMenuBackground : C3113a.m.ResponsiveActionMenuView_suspendMenuBackground);
        typedArrayObtainStyledAttributes.recycle();
        if (Ih.d.f3794a.booleanValue()) {
            this.f25364y = new ColorDrawable(0);
        }
    }

    public final void q(ResponsiveActionMenuView responsiveActionMenuView) {
        boolean[] zArr;
        if (!h.f3821a || (zArr = this.f25346j0) == null) {
            return;
        }
        int length = zArr.length;
        int i10 = 0;
        View view = responsiveActionMenuView;
        while (i10 < length) {
            Object parent = view.getParent();
            if (!(parent instanceof ViewGroup)) {
                break;
            }
            ((ViewGroup) parent).setClipChildren(this.f25346j0[i10]);
            i10++;
            view = (View) parent;
        }
        this.f25346j0 = null;
    }

    public final void r() {
        if (this.f25337f) {
            setOutlineProvider(this.f25354n0);
            setBackground(this.f25348k0 ? this.f25364y : this.f25330V);
            return;
        }
        setOutlineProvider(null);
        if (this.d) {
            setBackground(null);
        } else {
            setBackground(this.f25348k0 ? this.f25364y : this.f25363x);
        }
    }

    public void setBottomMenuCustomViewTranslationYWithPx(int i10) {
        if (this.f25338f0 == null || i10 < 0) {
            return;
        }
        this.f25340g0 = i10;
        requestLayout();
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public void setEnableBlur(boolean z4) {
        i iVar = this.f25331W;
        if (iVar == null) {
            return;
        }
        iVar.e(z4);
        i(z4 && getMeasuredWidth() > 0 && getMeasuredHeight() > 0);
    }

    public void setHidden(boolean z4) {
        this.f25344i0 = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // miuix.appcompat.internal.view.menu.action.b
    public /* bridge */ /* synthetic */ void setMaterial(@Nullable Ih.f fVar) {
    }

    @Override // miuix.appcompat.internal.view.menu.action.b
    public void setSupportBlur(boolean z4) {
        i iVar = this.f25331W;
        if (iVar == null) {
            return;
        }
        iVar.d = z4;
    }

    public void setSuspendEnabled(boolean z4) {
        if (this.f25337f != z4) {
            this.f25337f = z4;
            i iVar = this.f25331W;
            if (iVar != null) {
                iVar.f26632j = null;
                iVar.f26633k = null;
                iVar.f26634l = 0;
                iVar.d();
            }
        }
        r();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        super.setTranslationY(f10);
        yh.f fVar = this.f25333b0;
        if (fVar != null) {
            fVar.setTranslationY(f10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // miuix.appcompat.internal.view.menu.action.b
    public void setMaterial(@Nullable g gVar) {
        boolean z4 = this.f25332a0 == null && gVar != null;
        if (gVar == null) {
            this.f25332a0 = null;
            i(false);
            return;
        }
        this.f25332a0 = gVar;
        i iVar = this.f25331W;
        if (iVar != null) {
            if (!(iVar != null ? iVar.f26629g : false) && z4) {
                i(true);
            }
            iVar.c();
        }
    }
}
