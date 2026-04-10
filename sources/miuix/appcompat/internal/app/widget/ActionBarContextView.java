package miuix.appcompat.internal.app.widget;

import A.C0564g2;
import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import miuix.animation.Folme;
import miuix.animation.IHoverStyle;
import miuix.animation.IStateStyle;
import miuix.animation.ITouchStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.physics.DynamicAnimation;
import miuix.animation.physics.SpringAnimation;
import miuix.animation.property.ViewProperty;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.internal.app.widget.ActionBarContextView;
import miuix.appcompat.internal.app.widget.b;
import miuix.appcompat.internal.view.menu.action.ResponsiveActionMenuView;
import miuix.appcompat.internal.view.menu.action.a;
import oh.C3113a;
import wh.C3607a;
import wh.C3608b;
import yh.C3726a;
import yh.C3727b;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ActionBarContextView extends miuix.appcompat.internal.app.widget.b implements k {

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public static final /* synthetic */ int f24795U0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f24796A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final Handler f24797B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final a f24798C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final b f24799D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public final int f24800E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public TextView f24801F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final b.C0345b f24802G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final b.C0345b f24803H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public LinearLayout f24804I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public final FrameLayout f24805J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public int f24806K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public int f24807L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public int f24808M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public AnimConfig f24809N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public c f24810O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public boolean f24811P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public boolean f24812Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public boolean f24813R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public final Scroller f24814S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public final d f24815T0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public CharSequence f24816f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public LinearLayout f24817g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Button f24818h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Button f24819i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public TextView f24820j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f24821k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Drawable f24822l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final Drawable f24823m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f24824n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f24825o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final Ah.a f24826p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final Ah.a f24827q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public WeakReference<ActionMode> f24828r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public SpringAnimation f24829s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f24830t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f24831u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f24832v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public ArrayList f24833w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public float f24834x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f24835y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f24836z0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarContextView actionBarContextView = ActionBarContextView.this;
            d dVar = actionBarContextView.f24815T0;
            if (dVar != null) {
                actionBarContextView.postOnAnimation(dVar);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            yh.e eVar;
            int id2 = view.getId();
            ActionBarContextView actionBarContextView = ActionBarContextView.this;
            Ah.a aVar = id2 == 16908313 ? actionBarContextView.f24826p0 : actionBarContextView.f24827q0;
            WeakReference<ActionMode> weakReference = actionBarContextView.f24828r0;
            if (weakReference == null || (eVar = (yh.e) weakReference.get()) == null) {
                return;
            }
            eVar.onMenuItemSelected(aVar);
        }
    }

    public class c extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24841a = Ih.j.b.getAndIncrement();
        public final /* synthetic */ boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ActionBarOverlayLayout f24842c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f24843f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ e f24844g;

        public c(boolean z4, ActionBarOverlayLayout actionBarOverlayLayout, int i10, int i11, int i12, e eVar) {
            this.b = z4;
            this.f24842c = actionBarOverlayLayout;
            this.d = i10;
            this.e = i11;
            this.f24843f = i12;
            this.f24844g = eVar;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            Ih.j.a(this.f24841a);
            ActionBarContextView actionBarContextView = ActionBarContextView.this;
            if (actionBarContextView.f24836z0) {
                return;
            }
            ArrayList arrayList = actionBarContextView.f24833w0;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((miuix.view.a) it.next()).g(this.b);
                }
            }
            actionBarContextView.f24836z0 = true;
            actionBarContextView.f24811P0 = true;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            Ih.j.b(this.f24841a);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            ActionBarContextView.this.f24811P0 = false;
            e eVar = this.f24844g;
            int i10 = eVar.f24847a - 1;
            eVar.f24847a = i10;
            if (i10 == 0) {
                eVar.b.a();
            }
            Ih.j.b(this.f24841a);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, View.TRANSLATION_Y.getName());
            if (updateInfoFindByName == null) {
                return;
            }
            float floatValue = updateInfoFindByName.getFloatValue();
            this.f24842c.k((int) (this.d - floatValue), 1);
            int i10 = this.e;
            int i11 = this.f24843f;
            float f10 = i10 == i11 ? 1.0f : (floatValue - i11) / (i10 - i11);
            ArrayList arrayList = ActionBarContextView.this.f24833w0;
            if (arrayList == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((miuix.view.a) it.next()).d(f10, this.b);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarContextView actionBarContextView = ActionBarContextView.this;
            if (actionBarContextView.f24814S0.computeScrollOffset()) {
                actionBarContextView.f24806K0 = actionBarContextView.f24814S0.getCurrY() - actionBarContextView.f24807L0;
                actionBarContextView.requestLayout();
                if (!actionBarContextView.f24814S0.isFinished()) {
                    actionBarContextView.postOnAnimation(this);
                    return;
                }
                if (actionBarContextView.f24814S0.getCurrY() == actionBarContextView.f24807L0) {
                    actionBarContextView.setExpandState(0);
                    return;
                }
                if (actionBarContextView.f24814S0.getCurrY() == actionBarContextView.f24805J0.getMeasuredHeight() + actionBarContextView.f24807L0) {
                    actionBarContextView.setExpandState(1);
                }
            }
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24847a;
        public final a b;

        public interface a {
            void a();
        }

        public e(int i10, a aVar) {
            this.f24847a = i10;
            this.b = aVar;
        }
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        this.f24825o0 = true;
        this.f24796A0 = false;
        this.f24797B0 = new Handler(Looper.myLooper());
        this.f24798C0 = new a();
        this.f24799D0 = new b();
        this.f24802G0 = new b.C0345b();
        b.C0345b c0345b = new b.C0345b();
        this.f24803H0 = c0345b;
        this.f24812Q0 = false;
        this.f24813R0 = false;
        this.f24815T0 = new d();
        this.f24814S0 = new Scroller(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f24805J0 = frameLayout;
        frameLayout.setId(C3113a.h.action_bar_movable_container);
        Resources resources = context.getResources();
        int i10 = C3113a.f.miuix_appcompat_action_bar_title_horizontal_padding;
        frameLayout.setPaddingRelative(resources.getDimensionPixelOffset(i10), context.getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_top_padding), context.getResources().getDimensionPixelOffset(i10), context.getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_bottom_padding));
        frameLayout.setVisibility(0);
        c0345b.b(frameLayout);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.ActionMode, R.attr.actionModeStyle, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C3113a.m.ActionMode_android_background);
        this.f24823m0 = drawable;
        setBackground(drawable);
        this.f24821k0 = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.ActionMode_android_titleTextStyle, 0);
        this.f24800E0 = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.ActionMode_expandTitleTextStyle, 0);
        this.f25235o = typedArrayObtainStyledAttributes.getLayoutDimension(C3113a.m.ActionMode_android_minHeight, 0);
        this.f24822l0 = typedArrayObtainStyledAttributes.getDrawable(C3113a.m.ActionMode_android_backgroundSplit);
        this.f24826p0 = new Ah.a(context, R.id.button1, context.getString(R.string.cancel));
        this.f24827q0 = new Ah.a(context, R.id.button2, context.getString(C3113a.k.miuix_appcompat_action_mode_select_all));
        this.f24825o0 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.ActionMode_actionModeAnim, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void p(ActionBarContextView actionBarContextView) {
        miuix.appcompat.internal.view.menu.action.b bVar;
        actionBarContextView.setSplitAnimating(false);
        actionBarContextView.f24836z0 = false;
        boolean z4 = actionBarContextView.f24835y0;
        ArrayList arrayList = actionBarContextView.f24833w0;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((miuix.view.a) it.next()).a(z4);
            }
        }
        if (actionBarContextView.f24831u0 == 2) {
            actionBarContextView.b();
        }
        actionBarContextView.f24831u0 = 0;
        actionBarContextView.f24829s0 = null;
        actionBarContextView.setVisibility(actionBarContextView.f24835y0 ? 0 : 8);
        if (actionBarContextView.f25229i != null && (bVar = actionBarContextView.f25227g) != null) {
            bVar.setVisibility(actionBarContextView.f24835y0 ? 0 : 8);
        }
        miuix.appcompat.internal.view.menu.action.b bVar2 = actionBarContextView.f25227g;
        if (bVar2 != null) {
            Folme.clean(bVar2);
        }
    }

    private void setSplitAnimating(boolean z4) {
        ActionBarContainer actionBarContainer = this.f25229i;
        if (actionBarContainer != null) {
            ((ActionBarOverlayLayout) actionBarContainer.getParent()).setAnimating(z4);
        }
    }

    @Override // miuix.appcompat.internal.app.widget.k
    public final void b() {
        removeAllViews();
        ArrayList arrayList = this.f24833w0;
        if (arrayList != null) {
            arrayList.clear();
            this.f24833w0 = null;
        }
        if (this.f25229i != null) {
            miuix.appcompat.internal.view.menu.action.b bVar = this.f25227g;
            if (bVar != null) {
                bVar.m();
            }
            this.f25229i.removeView(this.f25227g);
            ActionBarContainer actionBarContainer = this.f25229i;
            if (actionBarContainer.f24788x == this.f25227g) {
                actionBarContainer.f24788x = null;
            }
        }
        this.f25227g = null;
        this.f24828r0 = null;
    }

    @Override // miuix.appcompat.internal.app.widget.k
    public final void c(miuix.view.a aVar) {
        if (this.f24833w0 == null) {
            this.f24833w0 = new ArrayList();
        }
        this.f24833w0.add(aVar);
    }

    @Override // miuix.appcompat.internal.app.widget.k
    public final void e(boolean z4) {
        SpringAnimation springAnimation = this.f24829s0;
        if (springAnimation != null) {
            springAnimation.cancel();
            this.f24829s0 = null;
        }
        w();
        setSplitAnimating(false);
        setSplitAnimating(this.f24825o0);
        if (!z4) {
            if (this.f24825o0) {
                u(false);
                return;
            } else {
                t(false);
                return;
            }
        }
        if (!this.f24825o0) {
            t(true);
        } else {
            setVisibility(0);
            this.f24830t0 = true;
        }
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:15:0x0044 */
    @Override // miuix.appcompat.internal.app.widget.k
    public final void f(C3727b c3727b) {
        if (this.f24828r0 != null) {
            SpringAnimation springAnimation = this.f24829s0;
            if (springAnimation != null) {
                springAnimation.cancel();
                this.f24829s0 = null;
            }
            w();
            setSplitAnimating(false);
            b();
        }
        s();
        if (this.f24820j0.getEllipsize() == TextUtils.TruncateAt.MARQUEE) {
            this.f24820j0.requestFocus();
        }
        this.f24828r0 = new WeakReference<>(c3727b);
        miuix.appcompat.internal.view.menu.d dVar = (miuix.appcompat.internal.view.menu.d) c3727b.getMenu();
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        if (aVar != null) {
            aVar.n(false);
        }
        Object parent = getParent();
        while (true) {
            View view = (View) parent;
            if (view instanceof ActionBarOverlayLayout) {
                miuix.appcompat.internal.view.menu.action.a aVar2 = new miuix.appcompat.internal.view.menu.action.a(getContext(), (ActionBarOverlayLayout) view, C3113a.j.miuix_appcompat_responsive_action_menu_layout, C3113a.j.miuix_appcompat_action_mode_menu_item_layout);
                this.f25228h = aVar2;
                aVar2.f25369j = true;
                aVar2.f25370k = true;
                aVar2.f25375p = C3113a.c.actionModeOverflowButtonStyle;
                int i10 = this.f25221b0;
                if (i10 != Integer.MIN_VALUE) {
                    aVar2.q(i10);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
                dVar.c(this.f25228h);
                if (this.f25230j) {
                    q();
                    return;
                }
                miuix.appcompat.internal.view.menu.action.b bVar = (miuix.appcompat.internal.view.menu.action.b) this.f25228h.j(this);
                this.f25227g = bVar;
                bVar.setBackground(null);
                addView(this.f25227g, layoutParams);
                return;
            }
            if (!(view.getParent() instanceof View)) {
                throw new IllegalStateException("ActionBarOverlayLayout not found");
            }
            parent = view.getParent();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public int getActionBarStyle() {
        return R.attr.actionModeStyle;
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ miuix.appcompat.internal.view.menu.action.b getActionMenuView() {
        return super.getActionMenuView();
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    public float getAnimationProgress() {
        return this.f24834x0;
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public C3607a getCollapseTitle() {
        return null;
    }

    public int getCollapsedHeight() {
        return this.f24807L0;
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ int getExpandState() {
        return super.getExpandState();
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public C3608b getExpandTitle() {
        return null;
    }

    public int getExpandedHeight() {
        return this.f24808M0;
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ miuix.appcompat.internal.view.menu.action.b getMenuView() {
        return super.getMenuView();
    }

    public CharSequence getTitle() {
        return this.f24816f0;
    }

    @Override // miuix.appcompat.internal.app.widget.k
    public int getViewHeight() {
        return getCollapsedHeight();
    }

    @Override // miuix.appcompat.internal.app.widget.k
    public final void h() {
        SpringAnimation springAnimation = this.f24829s0;
        if (springAnimation != null) {
            springAnimation.skipToEnd();
            this.f24829s0 = null;
        }
        w();
        setSplitAnimating(false);
        this.f24831u0 = 2;
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public final void j(int i10, int i11) {
        if (i10 == 2) {
            this.f24806K0 = 0;
            Scroller scroller = this.f24814S0;
            if (!scroller.isFinished()) {
                scroller.forceFinished(true);
            }
        }
        b.C0345b c0345b = this.f24803H0;
        if (i11 == 2 && c0345b != null) {
            c0345b.h(0);
        }
        b.C0345b c0345b2 = this.f24802G0;
        if (i11 == 1) {
            if (this.f24805J0.getAlpha() > 0.0f) {
                if (c0345b2 != null) {
                    c0345b2.g(0.0f, 20, true);
                }
                if (c0345b != null) {
                    c0345b.g(1.0f, 0, true);
                }
            }
            if (c0345b != null) {
                c0345b.h(0);
            }
        }
        if (i11 != 0) {
            this.f24806K0 = getHeight() - this.f24807L0;
            return;
        }
        if (c0345b2 != null) {
            c0345b2.g(1.0f, 0, true);
            c0345b2.h(0);
            c0345b2.e();
        }
        if (c0345b != null) {
            c0345b.g(0.0f, 0, true);
            c0345b.h(8);
        }
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public final void m() {
        if (!this.f25230j || this.f25228h == null || this.f24828r0 == null) {
            return;
        }
        q();
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public final boolean o() {
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        return aVar != null && aVar.s();
    }

    @Override // miuix.appcompat.internal.app.widget.b, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        TextView textView;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, C3113a.m.ActionMode, getActionBarStyle(), 0);
        this.f25235o = typedArrayObtainStyledAttributes.getLayoutDimension(C3113a.m.ActionMode_android_minHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_horizontal_padding);
        this.f24805J0.setPaddingRelative(dimensionPixelOffset, getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_top_padding), dimensionPixelOffset, getResources().getDimensionPixelOffset(C3113a.f.miuix_appcompat_action_bar_title_bottom_padding));
        setPaddingRelative(Zh.d.f(getContext(), C3113a.c.actionBarPaddingStart), getPaddingTop(), Zh.d.f(getContext(), C3113a.c.actionBarPaddingEnd), getPaddingBottom());
        int i10 = this.f24821k0;
        if (i10 == 0 || (textView = this.f24820j0) == null) {
            return;
        }
        textView.setTextAppearance(getContext(), i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AlertDialog alertDialog;
        super.onDetachedFromWindow();
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        if (aVar != null) {
            aVar.n(false);
            a.C0346a c0346a = this.f25228h.f25379t;
            if (c0346a == null || (alertDialog = c0346a.b) == null) {
                return;
            }
            alertDialog.dismiss();
            c0346a.b = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0133  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int i14;
        int measuredHeight;
        int i15;
        int i16;
        int paddingEnd;
        miuix.appcompat.internal.view.menu.action.b bVar;
        int i17;
        int i18 = i12 - i10;
        int i19 = (int) (i18 / getContext().getResources().getDisplayMetrics().density);
        int i20 = this.f25238r;
        FrameLayout frameLayout = this.f24805J0;
        if (i20 == 2) {
            measuredHeight = this.f24806K0;
        } else {
            if (i20 != 1) {
                i14 = 0;
                int i21 = i13 - i11;
                i15 = i21 - i14;
                int paddingStart = getPaddingStart();
                int measuredHeight2 = (((i13 - i14) - i11) - this.f24804I0.getMeasuredHeight()) / 2;
                if (this.f24804I0.getVisibility() == 8) {
                    LinearLayout linearLayout = this.f24804I0;
                    i16 = i21;
                    Zh.h.e(this, linearLayout, paddingStart, measuredHeight2, linearLayout.getMeasuredWidth() + paddingStart, this.f24804I0.getMeasuredHeight() + measuredHeight2);
                } else {
                    i16 = i21;
                }
                paddingEnd = i18 - getPaddingEnd();
                bVar = this.f25227g;
                if (bVar != null && bVar.getParent() == this) {
                    l(paddingEnd, this.f25227g);
                }
                if (!this.f24830t0) {
                    this.f24831u0 = 1;
                    u(true);
                    this.f24830t0 = false;
                } else if (this.f25227g != null) {
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) getParent().getParent();
                    if (!actionBarOverlayLayout.f24963l0) {
                        actionBarOverlayLayout.k(this.f25227g.getCollapsedHeight(), 1);
                    }
                }
                if (frameLayout != null && frameLayout.getVisibility() == 0 && this.f25238r != 0) {
                    frameLayout.layout(i10, i16 - frameLayout.getMeasuredHeight(), i12, i16);
                    int measuredWidth = getLayoutDirection() != 1 ? i12 - frameLayout.getMeasuredWidth() : i10;
                    Rect rect = new Rect();
                    rect.set(measuredWidth, frameLayout.getMeasuredHeight() - (i16 - i15), frameLayout.getMeasuredWidth() + measuredWidth, frameLayout.getMeasuredHeight());
                    frameLayout.setClipBounds(rect);
                }
                float fMin = Math.min(1.0f, (frameLayout.getMeasuredHeight() - i14) / frameLayout.getMeasuredHeight());
                float fMin2 = 1.0f - Math.min(1.0f, 3.0f * fMin);
                i17 = this.f25238r;
                AnimConfig animConfig = this.f25219a;
                AnimConfig animConfig2 = this.b;
                AnimConfig animConfig3 = this.f25226f;
                b.C0345b c0345b = this.f24803H0;
                b.C0345b c0345b2 = this.f24802G0;
                if (i17 != 2) {
                    if (fMin2 > 0.0f) {
                        c0345b2.a(0.0f, 20, animConfig2);
                    } else {
                        c0345b2.a(1.0f, 0, animConfig);
                    }
                    c0345b.a(fMin2, 0, animConfig3);
                } else if (i17 == 1) {
                    c0345b2.a(0.0f, 20, animConfig2);
                    c0345b.a(1.0f, 0, animConfig3);
                } else if (i17 == 0) {
                    c0345b2.a(1.0f, 0, animConfig);
                    c0345b.a(0.0f, 0, animConfig3);
                }
                this.f25218W = fMin;
                this.f25224d0 = i19 > 640;
            }
            measuredHeight = frameLayout.getMeasuredHeight();
        }
        i14 = measuredHeight;
        int i212 = i13 - i11;
        i15 = i212 - i14;
        int paddingStart2 = getPaddingStart();
        int measuredHeight22 = (((i13 - i14) - i11) - this.f24804I0.getMeasuredHeight()) / 2;
        if (this.f24804I0.getVisibility() == 8) {
        }
        paddingEnd = i18 - getPaddingEnd();
        bVar = this.f25227g;
        if (bVar != null) {
            l(paddingEnd, this.f25227g);
        }
        if (!this.f24830t0) {
        }
        if (frameLayout != null) {
            frameLayout.layout(i10, i16 - frameLayout.getMeasuredHeight(), i12, i16);
            if (getLayoutDirection() != 1) {
            }
            Rect rect2 = new Rect();
            rect2.set(measuredWidth, frameLayout.getMeasuredHeight() - (i16 - i15), frameLayout.getMeasuredWidth() + measuredWidth, frameLayout.getMeasuredHeight());
            frameLayout.setClipBounds(rect2);
        }
        float fMin3 = Math.min(1.0f, (frameLayout.getMeasuredHeight() - i14) / frameLayout.getMeasuredHeight());
        float fMin22 = 1.0f - Math.min(1.0f, 3.0f * fMin3);
        i17 = this.f25238r;
        AnimConfig animConfig4 = this.f25219a;
        AnimConfig animConfig22 = this.b;
        AnimConfig animConfig32 = this.f25226f;
        b.C0345b c0345b3 = this.f24803H0;
        b.C0345b c0345b22 = this.f24802G0;
        if (i17 != 2) {
        }
        this.f25218W = fMin3;
        this.f25224d0 = i19 > 640;
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int iMax;
        int size = View.MeasureSpec.getSize(i10);
        int i12 = this.f25236p;
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((i12 > 0 ? i12 : View.MeasureSpec.getSize(i11)) - paddingBottom, Integer.MIN_VALUE);
        miuix.appcompat.internal.view.menu.action.b bVar = this.f25227g;
        if (bVar == null || bVar.getParent() != this) {
            iMax = 0;
        } else {
            paddingLeft = miuix.appcompat.internal.app.widget.b.i(this.f25227g, paddingLeft, iMakeMeasureSpec, 0);
            iMax = this.f25227g.getMeasuredHeight();
        }
        if (this.f24804I0.getVisibility() != 8) {
            this.f24804I0.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), iMakeMeasureSpec);
            iMax = Math.max(iMax, this.f24804I0.getMeasuredHeight());
            TextView textView = this.f24820j0;
            if (textView != null) {
                boolean z4 = (!this.f25242w && getExpandState() == 0) || textView.getPaint().measureText(this.f24816f0.toString()) <= ((float) this.f24820j0.getMeasuredWidth());
                if (Zh.d.d(C3726a.a(getContext()).f30515a, C3113a.c.actionBarTitleEnableEllipsis, false) && !z4) {
                    z4 = true;
                }
                textView.setVisibility(z4 ? 0 : 4);
            }
        }
        FrameLayout frameLayout = this.f24805J0;
        if (frameLayout.getVisibility() != 8) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        if (i12 <= 0) {
            this.f24807L0 = iMax > 0 ? Math.max(iMax, this.f25235o) + this.f24832v0 : 0;
        } else if (iMax >= i12) {
            this.f24807L0 = i12 + this.f24832v0;
        }
        int measuredHeight = frameLayout.getMeasuredHeight() + this.f24807L0;
        this.f24808M0 = measuredHeight;
        int i13 = this.f25238r;
        if (i13 == 2) {
            setMeasuredDimension(size, this.f24807L0 + this.f24806K0);
        } else if (i13 == 1) {
            setMeasuredDimension(size, measuredHeight);
        } else {
            setMeasuredDimension(size, this.f24807L0);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setTitle(savedState.f24837a);
        CharSequence charSequence = savedState.b;
        s();
        Button button = this.f24819i0;
        r(button, charSequence, 0);
        Ah.a aVar = this.f24827q0;
        if (aVar != null) {
            aVar.b = charSequence;
        }
        if (button != null) {
            button.setImportantForAccessibility(0);
        }
        if (savedState.f24838c) {
            post(new miuix.appcompat.internal.app.widget.a(this, 0));
        }
        setExpandState(savedState.d);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        savedState.f24838c = aVar != null && aVar.p();
        savedState.f24837a = getTitle();
        Button button = this.f24819i0;
        if (button != null) {
            savedState.b = button.getText();
        }
        int i10 = this.f25238r;
        if (i10 == 2) {
            savedState.d = 0;
        } else {
            savedState.d = i10;
        }
        return savedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public final void q() {
        miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
        int i10 = getContext().getResources().getDisplayMetrics().widthPixels;
        aVar.getClass();
        miuix.appcompat.internal.view.menu.action.b bVar = (miuix.appcompat.internal.view.menu.action.b) this.f25228h.j(this);
        this.f25227g = bVar;
        ViewGroup viewGroup = (ViewGroup) bVar.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.f25227g);
            ActionBarContainer actionBarContainer = this.f25229i;
            if (actionBarContainer.f24788x == this.f25227g) {
                actionBarContainer.f24788x = null;
            }
        }
        miuix.appcompat.internal.view.menu.action.b bVar2 = this.f25227g;
        if (bVar2 != null) {
            miuix.view.i iVar = this.f25229i.f24781p;
            bVar2.setSupportBlur(iVar == null ? false : iVar.d);
            this.f25227g.setEnableBlur(this.f25229i.m());
            this.f25227g.i(this.f25229i.m() && this.f25227g.getMeasuredWidth() > 0 && this.f25227g.getMeasuredHeight() > 0);
            miuix.appcompat.internal.view.menu.action.b bVar3 = this.f25227g;
            boolean z4 = this.f24796A0;
            bVar3.d = z4;
            if (z4) {
                bVar3.e();
            } else {
                bVar3.n();
            }
        }
        boolean z7 = this.f25220a0 == 3;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 1;
        if (z7) {
            layoutParams.bottomMargin = Ih.k.c(getContext(), 16.0f);
        }
        Rect rect = this.f25223c0;
        if (rect != null) {
            if (z7) {
                layoutParams.bottomMargin += rect.bottom;
                Zh.h.f(0, this.f25227g);
            } else {
                Zh.h.f(rect.bottom, this.f25227g);
            }
        }
        miuix.appcompat.internal.view.menu.action.b bVar4 = this.f25227g;
        if (bVar4 instanceof ResponsiveActionMenuView) {
            ((ResponsiveActionMenuView) bVar4).setSuspendEnabled(z7);
        }
        this.f25229i.addView(this.f25227g, layoutParams);
        this.f25229i.n(this.f25227g);
        requestLayout();
    }

    public final void r(Button button, CharSequence charSequence, int i10) {
        if (button == null) {
            return;
        }
        button.setVisibility((TextUtils.isEmpty(charSequence) && i10 == 0) ? 8 : 0);
        button.setText(charSequence);
        button.setBackgroundResource(i10);
        if (!TextUtils.isEmpty(null)) {
            button.setContentDescription(null);
        }
        if (!TextUtils.isEmpty(charSequence) || i10 == 0) {
            button.setMaxHeight(Integer.MAX_VALUE);
        } else {
            button.setMaxHeight(getContext().getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_mode_title_button_height));
        }
    }

    public final void s() {
        if (this.f24817g0 == null) {
            LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(getContext()).inflate(C3113a.j.miuix_appcompat_action_mode_title_item, (ViewGroup) this, false);
            this.f24817g0 = linearLayout;
            this.f24818h0 = (Button) linearLayout.findViewById(R.id.button1);
            this.f24819i0 = (Button) this.f24817g0.findViewById(R.id.button2);
            Button button = this.f24818h0;
            b bVar = this.f24799D0;
            if (button != null) {
                button.setOnClickListener(bVar);
                Folme.useAt(this.f24818h0).touch().setScale(1.0f, new ITouchStyle.TouchType[0]).setAlpha(0.6f, new ITouchStyle.TouchType[0]).handleTouchOf(this.f24818h0, new AnimConfig[0]);
                Folme.useAt(this.f24818h0).hover().setFeedbackRadius(60.0f);
                Folme.useAt(this.f24818h0).hover().setEffect(IHoverStyle.HoverEffect.FLOATED_WRAPPED).handleHoverOf(this.f24818h0, new AnimConfig[0]);
            }
            Button button2 = this.f24819i0;
            if (button2 != null) {
                button2.setOnClickListener(bVar);
                Folme.useAt(this.f24819i0).touch().setScale(1.0f, new ITouchStyle.TouchType[0]).setAlpha(0.6f, new ITouchStyle.TouchType[0]).handleTouchOf(this.f24819i0, new AnimConfig[0]);
                Folme.useAt(this.f24819i0).hover().setFeedbackRadius(60.0f);
                Folme.useAt(this.f24819i0).hover().setEffect(IHoverStyle.HoverEffect.FLOATED_WRAPPED).handleHoverOf(this.f24819i0, new AnimConfig[0]);
            }
            TextView textView = (TextView) this.f24817g0.findViewById(R.id.title);
            this.f24820j0 = textView;
            int i10 = this.f24821k0;
            if (i10 != 0) {
                textView.setTextAppearance(getContext(), i10);
            }
            TextView textView2 = new TextView(getContext());
            this.f24801F0 = textView2;
            int i11 = this.f24800E0;
            if (i11 != 0) {
                textView2.setTextAppearance(getContext(), i11);
                if (Ec.a.j() <= 1) {
                    Ag.c.l(this.f24801F0);
                }
            }
        }
        this.f24820j0.setText(this.f24816f0);
        this.f24801F0.setText(this.f24816f0);
        this.f24804I0 = this.f24817g0;
        TextView textView3 = this.f24820j0;
        b.C0345b c0345b = this.f24802G0;
        c0345b.b(textView3);
        boolean zIsEmpty = TextUtils.isEmpty(this.f24816f0);
        this.f24817g0.setVisibility(!zIsEmpty ? 0 : 8);
        this.f24801F0.setVisibility(zIsEmpty ? 8 : 0);
        if (this.f24817g0.getParent() == null) {
            addView(this.f24817g0);
        }
        ViewParent parent = this.f24801F0.getParent();
        FrameLayout frameLayout = this.f24805J0;
        if (parent == null) {
            this.f24801F0.setId(C3113a.h.action_context_bar_expand_title);
            frameLayout.addView(this.f24801F0);
        }
        if (frameLayout.getParent() == null) {
            addView(frameLayout);
        }
        int i12 = this.f25238r;
        b.C0345b c0345b2 = this.f24803H0;
        if (i12 == 0) {
            c0345b.g(1.0f, 0, false);
            c0345b2.g(0.0f, 0, false);
        } else if (i12 == 1) {
            c0345b.g(0.0f, 20, false);
            c0345b2.g(1.0f, 0, false);
        }
    }

    public void setActionBarView(ActionBarView actionBarView) {
    }

    public void setActionModeAnim(boolean z4) {
        this.f24825o0 = z4;
    }

    public void setAnimationProgress(float f10) {
        this.f24834x0 = f10;
        boolean z4 = this.f24835y0;
        ArrayList arrayList = this.f24833w0;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((miuix.view.a) it.next()).d(f10, z4);
        }
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setBottomMenuMode(int i10) {
        super.setBottomMenuMode(i10);
    }

    public void setContentInset(int i10) {
        this.f24832v0 = i10;
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setExpandState(int i10) {
        super.setExpandState(i10);
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setPendingInset(Rect rect) {
        super.setPendingInset(rect);
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setResizable(boolean z4) {
        super.setResizable(z4);
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public void setSplitActionBar(boolean z4) {
        if (this.f25230j != z4) {
            if (this.f25228h != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
                if (z4) {
                    miuix.appcompat.internal.view.menu.action.a aVar = this.f25228h;
                    int i10 = getContext().getResources().getDisplayMetrics().widthPixels;
                    aVar.getClass();
                    layoutParams.width = -1;
                    layoutParams.height = -2;
                    layoutParams.gravity = this.f25224d0 ? 17 : 80;
                    miuix.appcompat.internal.view.menu.action.b bVar = (miuix.appcompat.internal.view.menu.action.b) this.f25228h.j(this);
                    this.f25227g = bVar;
                    bVar.setBackground(this.f24822l0);
                    ViewGroup viewGroup = (ViewGroup) this.f25227g.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(this.f25227g);
                        ActionBarContainer actionBarContainer = this.f25229i;
                        if (actionBarContainer.f24788x == this.f25227g) {
                            actionBarContainer.f24788x = null;
                        }
                    }
                    this.f25229i.addView(this.f25227g, layoutParams);
                    this.f25229i.n(this.f25227g);
                } else {
                    miuix.appcompat.internal.view.menu.action.b bVar2 = (miuix.appcompat.internal.view.menu.action.b) this.f25228h.j(this);
                    this.f25227g = bVar2;
                    bVar2.setBackground(null);
                    ViewGroup viewGroup2 = (ViewGroup) this.f25227g.getParent();
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(this.f25227g);
                    }
                    addView(this.f25227g, layoutParams);
                }
            }
            super.setSplitActionBar(z4);
        }
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setSplitView(ActionBarContainer actionBarContainer) {
        super.setSplitView(actionBarContainer);
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setSplitWhenNarrow(boolean z4) {
        super.setSplitWhenNarrow(z4);
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setSubTitleClickListener(View.OnClickListener onClickListener) {
        super.setSubTitleClickListener(onClickListener);
    }

    public void setTitle(CharSequence charSequence) {
        this.f24816f0 = charSequence;
        s();
    }

    @Override // miuix.appcompat.internal.app.widget.b
    public /* bridge */ /* synthetic */ void setTitleClickable(boolean z4) {
        super.setTitleClickable(z4);
    }

    public void setTitleOptional(boolean z4) {
        if (z4 != this.f24824n0) {
            requestLayout();
        }
        this.f24824n0 = z4;
    }

    @Override // miuix.appcompat.internal.app.widget.b, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    public final void t(boolean z4) {
        setAlpha(z4 ? 1.0f : 0.0f);
        if (!this.f25230j) {
            v(z4);
            return;
        }
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f25229i.getParent();
        miuix.appcompat.internal.view.menu.action.b bVar = this.f25227g;
        if (bVar != null) {
            int collapsedHeight = bVar.getCollapsedHeight();
            this.f25227g.setTranslationY(z4 ? 0.0f : collapsedHeight);
            if (!z4) {
                collapsedHeight = 0;
            }
            actionBarOverlayLayout.b(collapsedHeight);
            this.f25227g.setAlpha(z4 ? 1.0f : 0.0f);
        }
        v(z4);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void u(boolean z4) {
        int i10;
        int i11;
        int i12 = 9;
        if (z4 != this.f24835y0 || this.f24829s0 == null) {
            this.f24835y0 = z4;
            this.f24836z0 = false;
            float f10 = 1.0f;
            float f11 = 0.0f;
            if (z4) {
                f11 = 1.0f;
                f10 = 0.0f;
            }
            float f12 = z4 ? 322.27f : 986.96f;
            SpringAnimation springAnimation = new SpringAnimation(this, ViewProperty.ALPHA, f11);
            springAnimation.setStartValue(f10);
            springAnimation.getSpring().setStiffness(f12);
            springAnimation.getSpring().setDampingRatio(0.9f);
            springAnimation.setMinimumVisibleChange(0.00390625f);
            springAnimation.setStartDelay(z4 ? 50L : 0L);
            setAlpha(f10);
            this.f24829s0 = springAnimation;
            if (!this.f25230j) {
                final e eVar = new e(1, new C0564g2(this, i12));
                springAnimation.addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: miuix.appcompat.internal.app.widget.c
                    @Override // miuix.animation.physics.DynamicAnimation.OnAnimationEndListener
                    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z7, float f13, float f14) {
                        int i13 = ActionBarContextView.f24795U0;
                        ActionBarContextView.e eVar2 = eVar;
                        int i14 = eVar2.f24847a - 1;
                        eVar2.f24847a = i14;
                        if (i14 == 0) {
                            eVar2.b.a();
                        }
                    }
                });
                springAnimation.start();
                return;
            }
            final e eVar2 = new e(2, new C0564g2(this, i12));
            springAnimation.addEndListener(new DynamicAnimation.OnAnimationEndListener() { // from class: miuix.appcompat.internal.app.widget.d
                @Override // miuix.animation.physics.DynamicAnimation.OnAnimationEndListener
                public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z7, float f13, float f14) {
                    int i13 = ActionBarContextView.f24795U0;
                    ActionBarContextView.e eVar3 = eVar2;
                    int i14 = eVar3.f24847a - 1;
                    eVar3.f24847a = i14;
                    if (i14 == 0) {
                        eVar3.b.a();
                    }
                }
            });
            springAnimation.start();
            miuix.appcompat.internal.view.menu.action.b bVar = this.f25227g;
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) getParent().getParent();
            int collapsedHeight = bVar == null ? 0 : bVar.getCollapsedHeight();
            if (z4) {
                i11 = collapsedHeight;
                i10 = 0;
            } else {
                i10 = collapsedHeight;
                i11 = 0;
            }
            if (bVar != null) {
                if (this.f24809N0 == null) {
                    this.f24809N0 = new AnimConfig().setEase(-2, 0.95f, 0.25f);
                }
                c cVar = this.f24810O0;
                if (cVar != null) {
                    this.f24809N0.removeListeners(cVar);
                }
                AnimConfig animConfig = this.f24809N0;
                c cVar2 = new c(z4, actionBarOverlayLayout, collapsedHeight, i10, i11, eVar2);
                this.f24810O0 = cVar2;
                animConfig.addListeners(cVar2);
                IStateStyle iStateStyleState = Folme.useAt(bVar).state();
                ViewProperty viewProperty = ViewProperty.TRANSLATION_Y;
                iStateStyleState.setTo(viewProperty, Integer.valueOf(i11)).to(viewProperty, Integer.valueOf(i10), this.f24809N0);
                actionBarOverlayLayout.k(0, 1);
            }
        }
    }

    public final void v(boolean z4) {
        miuix.appcompat.internal.view.menu.action.b bVar;
        ArrayList arrayList = this.f24833w0;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((miuix.view.a) it.next()).a(z4);
            }
        }
        setVisibility(z4 ? 0 : 8);
        if (this.f25229i == null || (bVar = this.f25227g) == null) {
            return;
        }
        bVar.setVisibility(z4 ? 0 : 8);
    }

    public final void w() {
        if (this.f25227g != null) {
            Folme.useAt(this.f25227g).state().setTo(new AnimState().add(ViewProperty.TRANSLATION_Y, this.f24835y0 ? 0 : r1.getCollapsedHeight()));
        }
    }

    public final void x(boolean z4) {
        ActionBarContainer actionBarContainer;
        ActionBarContainer actionBarContainer2;
        this.f24796A0 = z4;
        if (z4) {
            setBackground(null);
            if (!this.f25230j || (actionBarContainer2 = this.f25229i) == null) {
                return;
            }
            actionBarContainer2.p(true);
            return;
        }
        setBackground(this.f24823m0);
        if (!this.f25230j || (actionBarContainer = this.f25229i) == null) {
            return;
        }
        actionBarContainer.p(false);
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.ClassLoaderCreator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CharSequence f24837a;
        public CharSequence b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f24838c;
        public int d;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f24838c ? 1 : 0);
            TextUtils.writeToParcel(this.f24837a, parcel, 0);
            TextUtils.writeToParcel(this.b, parcel, 0);
            parcel.writeInt(this.d);
        }

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f24838c = parcel.readInt() != 0;
                Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
                savedState.f24837a = (CharSequence) creator.createFromParcel(parcel);
                savedState.b = (CharSequence) creator.createFromParcel(parcel);
                savedState.d = parcel.readInt();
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
                savedState.f24838c = parcel.readInt() != 0;
                Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
                savedState.f24837a = (CharSequence) creator.createFromParcel(parcel);
                savedState.b = (CharSequence) creator.createFromParcel(parcel);
                savedState.d = parcel.readInt();
                return savedState;
            }
        }
    }
}
