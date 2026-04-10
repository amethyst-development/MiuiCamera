package miuix.appcompat.internal.app.widget;

import A.RunnableC0648x2;
import A3.m2;
import android.R;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SpinnerAdapter;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.OriginalViewPager;
import com.android.camera.fragment.settings.CameraHandleFragment;
import com.android.camera.fragment.settings.SettingsActionBarStrategy;
import dc.RunnableC2236a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import miuix.animation.Folme;
import miuix.animation.IStateStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ViewProperty;
import miuix.animation.utils.EaseManager;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.strategy.CommonActionBarStrategy;
import miuix.appcompat.app.w;
import miuix.appcompat.internal.app.widget.b;
import miuix.appcompat.internal.app.widget.i;
import miuix.appcompat.internal.app.widget.i.a;
import miuix.appcompat.internal.app.widget.m;
import miuix.springback.view.SpringBackLayout;
import miuix.view.j;
import miuix.viewpager.widget.ViewPager;
import oh.C3113a;
import th.C3395a;
import th.C3396b;
import th.InterfaceC3398d;
import vh.C3559b;
import yh.C3726a;
import yh.C3727b;

/* JADX INFO: loaded from: classes6.dex */
public class ActionBarImpl extends ActionBar {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final a f24848W = new a();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f24849A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f24850B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f24852D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Gh.b f24853E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public SearchActionModeView f24854F;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public IStateStyle f24856H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f24858J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f24859K;
    public int L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public InterfaceC3398d f24860M;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public Rect f24862O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3727b f24870a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f24871c;
    public int d;
    public ActionBarOverlayLayout e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContainer f24872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ActionBarView f24873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ActionBarContextView f24874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ActionBarContainer f24875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f24876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i f24877k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l f24878l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public n f24879m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ViewGroup f24880n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ViewGroup f24881o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ViewGroup f24882p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public TabImpl f24886t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final FragmentManager f24888v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f24891y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f24892z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final HashMap<View, Integer> f24883q = new HashMap<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final HashSet<Kh.a> f24884r = new HashSet<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList<TabImpl> f24885s = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f24887u = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f24889w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList<ActionBar.OnMenuVisibilityListener> f24890x = new ArrayList<>();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f24851C = true;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final b f24855G = new b();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f24857I = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final int f24861N = -1;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f24863P = 0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f24864Q = 0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f24865R = 0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f24866S = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f24867T = 0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f24868U = 0.0f;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final e f24869V = new e();

    public class a implements ActionBar.TabListener {
        @Override // androidx.appcompat.app.ActionBar.TabListener
        public final void onTabReselected(ActionBar.Tab tab, FragmentTransaction fragmentTransaction) {
            TabImpl tabImpl = (TabImpl) tab;
            i.a aVar = tabImpl.b;
            ActionBar.TabListener tabListener = tabImpl.f24893a;
            if (tabListener != null) {
                tabListener.onTabReselected(tab, fragmentTransaction);
            }
        }

        @Override // androidx.appcompat.app.ActionBar.TabListener
        public final void onTabSelected(ActionBar.Tab tab, FragmentTransaction fragmentTransaction) {
            TabImpl tabImpl = (TabImpl) tab;
            i.a aVar = tabImpl.b;
            if (aVar != null) {
                aVar.onTabSelected(tab, fragmentTransaction);
            }
            ActionBar.TabListener tabListener = tabImpl.f24893a;
            if (tabListener != null) {
                tabListener.onTabSelected(tab, fragmentTransaction);
            }
        }

        @Override // androidx.appcompat.app.ActionBar.TabListener
        public final void onTabUnselected(ActionBar.Tab tab, FragmentTransaction fragmentTransaction) {
            TabImpl tabImpl = (TabImpl) tab;
            i.a aVar = tabImpl.b;
            ActionBar.TabListener tabListener = tabImpl.f24893a;
            if (tabListener != null) {
                tabListener.onTabUnselected(tab, fragmentTransaction);
            }
        }
    }

    public class b {
        public b() {
        }
    }

    public class c implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24901a = 0;

        public c() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ActionBarImpl actionBarImpl = ActionBarImpl.this;
            int measuredWidth = actionBarImpl.e.getMeasuredWidth();
            if (this.f24901a == measuredWidth && !actionBarImpl.f24892z) {
                return true;
            }
            actionBarImpl.f24892z = false;
            this.f24901a = measuredWidth;
            actionBarImpl.r(actionBarImpl.f24873g, actionBarImpl.f24874h);
            actionBarImpl.e.getViewTreeObserver().removeOnPreDrawListener(this);
            return false;
        }
    }

    public class d implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24902a = 0;

        public d() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int i18 = i12 - i10;
            int i19 = this.f24902a;
            ActionBarImpl actionBarImpl = ActionBarImpl.this;
            if (i19 != i18 || actionBarImpl.f24892z) {
                actionBarImpl.f24892z = false;
                this.f24902a = i18;
                actionBarImpl.f24873g.post(new com.xiaomi.mimoji.common.module.f(this, 3));
            }
        }
    }

    public class e extends TransitionListener {
        public e() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            super.onCancel(obj);
            ActionBarImpl.this.f24857I = false;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            ActionBarImpl.this.f24857I = false;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            super.onUpdate(obj, collection);
            ActionBarImpl actionBarImpl = ActionBarImpl.this;
            float translationY = (actionBarImpl.f24868U - actionBarImpl.f24872f.getTranslationY()) / actionBarImpl.f24868U;
            actionBarImpl.f24865R = (int) Math.max(0.0f, actionBarImpl.f24867T * translationY);
            actionBarImpl.f24864Q = (int) Math.max(0.0f, actionBarImpl.f24866S * translationY);
            actionBarImpl.e.m();
            actionBarImpl.F();
        }
    }

    public static class f extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<View> f24904a;
        public WeakReference<ActionBarImpl> b;

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            ActionBarImpl actionBarImpl = this.b.get();
            View view = this.f24904a.get();
            if (view == null || actionBarImpl == null || actionBarImpl.f24851C) {
                return;
            }
            view.setVisibility(8);
            if (view.getId() == C3113a.h.action_bar_container) {
                view.setTranslationY(-view.getHeight());
            }
        }
    }

    public static class g extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<View> f24905a;
        public WeakReference<ActionBarImpl> b;

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            ActionBarImpl actionBarImpl = this.b.get();
            View view = this.f24905a.get();
            if (view == null || actionBarImpl == null || !actionBarImpl.f24851C || view.getId() != C3113a.h.action_bar_container) {
                return;
            }
            view.setTranslationY(0.0f);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ActionBarImpl(AppCompatActivity appCompatActivity, ViewGroup viewGroup) {
        this.b = appCompatActivity;
        this.f24888v = appCompatActivity.getSupportFragmentManager();
        x(viewGroup);
        this.f24873g.setWindowTitle(appCompatActivity.getTitle());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    public final void A(int i10) {
        l lVar = this.f24878l;
        if (lVar == null) {
            return;
        }
        TabImpl tabImpl = this.f24886t;
        int i11 = tabImpl != null ? tabImpl.f24896g : this.f24889w;
        LinearLayout linearLayout = lVar.f25119f;
        if (linearLayout != null && linearLayout.getChildAt(i10) != null) {
            linearLayout.removeViewAt(i10);
        }
        if (lVar.f25120g) {
            lVar.requestLayout();
        }
        n nVar = this.f24879m;
        LinearLayout linearLayout2 = nVar.f25119f;
        if (linearLayout2 != null && linearLayout2.getChildAt(i10) != null) {
            linearLayout2.removeViewAt(i10);
        }
        if (nVar.f25120g) {
            nVar.requestLayout();
        }
        this.f24880n.a(i10);
        this.f24881o.a(i10);
        ArrayList<TabImpl> arrayList = this.f24885s;
        TabImpl tabImplRemove = arrayList.remove(i10);
        if (tabImplRemove != null) {
            tabImplRemove.f24896g = -1;
        }
        int size = arrayList.size();
        for (int i12 = i10; i12 < size; i12++) {
            arrayList.get(i12).f24896g = i12;
        }
        if (i11 == i10) {
            j(arrayList.isEmpty() ? null : arrayList.get(Math.max(0, i10 - 1)), true);
        }
        if (arrayList.isEmpty()) {
            this.f24889w = -1;
        }
    }

    public final boolean B() {
        return this.f24877k != null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: miuix.appcompat.internal.app.widget.ActionBarView */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void C() {
        ActionBarContainer actionBarContainer = this.f24872f;
        if (actionBarContainer != null) {
            actionBarContainer.setTabContainer(null);
        }
        this.f24873g.S(this.f24878l, this.f24879m, this.f24880n, this.f24881o);
        boolean z4 = this.f24873g.getNavigationMode() == 2;
        l lVar = this.f24878l;
        if (lVar != null) {
            if (z4) {
                lVar.setVisibility(0);
            } else {
                lVar.setVisibility(8);
            }
            this.f24878l.setEmbeded(true);
        }
        n nVar = this.f24879m;
        if (nVar != null) {
            if (z4) {
                nVar.setVisibility(0);
            } else {
                nVar.setVisibility(8);
            }
            this.f24879m.setEmbeded(true);
        }
        ?? r12 = this.f24880n;
        if (r12 != 0) {
            if (z4) {
                r12.f().setVisibility(0);
            } else {
                r12.f().setVisibility(8);
            }
        }
        ?? r13 = this.f24881o;
        if (r13 != 0) {
            if (z4) {
                r13.f().setVisibility(0);
            } else {
                r13.f().setVisibility(8);
            }
        }
        this.f24873g.setCollapsable(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.ViewGroup, java.lang.Object, miuix.appcompat.internal.app.widget.k] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.k] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.k] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.k] */
    public final C3727b D(ActionMode.Callback callback) {
        C3727b gVar;
        ?? r02;
        Rect baseInnerInsets;
        int i10;
        C3727b c3727b = this.f24870a;
        if (c3727b != null) {
            c3727b.finish();
        }
        boolean z4 = callback instanceof j.b;
        Context context = this.b;
        if (z4) {
            gVar = new yh.g(context, callback);
        } else {
            yh.e eVar = new yh.e(context, callback);
            eVar.f30522g = true;
            gVar = eVar;
        }
        ?? r72 = this.f24882p;
        if (((r72 instanceof SearchActionModeView) && (gVar instanceof yh.g)) || ((r72 instanceof ActionBarContextView) && (gVar instanceof yh.e))) {
            r72.h();
            this.f24882p.b();
        }
        if (z4) {
            if (this.f24854F == null) {
                SearchActionModeView searchActionModeView = (SearchActionModeView) LayoutInflater.from(getThemedContext()).inflate(C3113a.j.miuix_appcompat_search_action_mode_view, (ViewGroup) this.e, false);
                searchActionModeView.setOverlayModeView(this.e);
                searchActionModeView.setOnBackClickListener(new miuix.appcompat.internal.app.widget.f(this));
                this.f24854F = searchActionModeView;
                searchActionModeView.setExtraPaddingPolicy(this.f24853E);
            }
            if (this.e != this.f24854F.getParent()) {
                this.e.addView(this.f24854F);
            }
            this.f24854F.measure(ViewGroup.getChildMeasureSpec(this.e.getMeasuredWidth(), 0, this.f24854F.getLayoutParams().width), ViewGroup.getChildMeasureSpec(this.e.getMeasuredHeight(), 0, this.f24854F.getLayoutParams().height));
            this.f24854F.c(this.f24873g);
            r02 = this.f24854F;
        } else {
            ActionBarContextView actionBarContextView = this.f24874h;
            r02 = actionBarContextView;
            if (actionBarContextView == null) {
                throw new IllegalStateException("not set windowSplitActionBar true in activity style!");
            }
        }
        if ((r02 instanceof ActionBarContextView) && (i10 = this.f24861N) != -1) {
            ((ActionBarContextView) r02).setActionMenuItemLimit(i10);
        }
        this.f24882p = r02;
        if (r02 == 0) {
            throw new IllegalStateException("not set windowSplitActionBar true in activity style!");
        }
        r02.c(gVar);
        gVar.b = new WeakReference<>(r02);
        if ((gVar instanceof yh.g) && (baseInnerInsets = this.e.getBaseInnerInsets()) != null) {
            ((yh.g) gVar).f(baseInnerInsets);
        }
        gVar.e = this.f24855G;
        if (!gVar.e()) {
            return null;
        }
        gVar.invalidate();
        this.f24882p.f(gVar);
        animateToMode(true);
        ActionBarContainer actionBarContainer = this.f24875i;
        if (actionBarContainer != null && this.f24891y == 1 && actionBarContainer.getVisibility() != 0) {
            this.f24875i.setVisibility(0);
        }
        ViewGroup viewGroup = this.f24882p;
        if (viewGroup instanceof ActionBarContextView) {
            ((ActionBarContextView) viewGroup).sendAccessibilityEvent(32);
        }
        this.f24870a = gVar;
        return gVar;
    }

    public final IStateStyle E(boolean z4, String str, AnimState animState) {
        AnimState animStateAdd;
        int height = this.f24872f.getHeight();
        if (height == 0) {
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(this.e.getMeasuredWidth(), 0, this.e.getLayoutParams().width);
            int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.e.getMeasuredHeight(), 0, this.e.getLayoutParams().height);
            this.f24872f.measure(childMeasureSpec, childMeasureSpec2);
            r(this.f24873g, this.f24874h);
            this.f24872f.measure(childMeasureSpec, childMeasureSpec2);
            height = this.f24872f.getMeasuredHeight();
        }
        int i10 = -height;
        this.f24868U = i10;
        AnimConfig animConfig = new AnimConfig();
        animConfig.addListeners(this.f24869V);
        if (z4) {
            animConfig.setEase(EaseManager.getStyle(-2, 0.9f, 0.25f));
            ActionBarContainer actionBarContainer = this.f24872f;
            g gVar = new g();
            gVar.f24905a = new WeakReference<>(actionBarContainer);
            gVar.b = new WeakReference<>(this);
            animConfig.addListeners(gVar);
            AnimState animState2 = new AnimState(str);
            ViewProperty viewProperty = ViewProperty.TRANSLATION_Y;
            AnimState animStateAdd2 = animState2.add(viewProperty, 0.0d);
            ViewProperty viewProperty2 = ViewProperty.ALPHA;
            animStateAdd = animStateAdd2.add(viewProperty2, 1.0d);
            if (animState == null) {
                animState = new AnimState(str).add(viewProperty, i10).add(viewProperty2, 0.0d);
            }
        } else {
            animConfig.setEase(EaseManager.getStyle(-2, 1.0f, 0.35f));
            ActionBarContainer actionBarContainer2 = this.f24872f;
            f fVar = new f();
            fVar.f24904a = new WeakReference<>(actionBarContainer2);
            fVar.b = new WeakReference<>(this);
            animConfig.addListeners(fVar);
            AnimState animState3 = new AnimState(str);
            ViewProperty viewProperty3 = ViewProperty.TRANSLATION_Y;
            AnimState animStateAdd3 = animState3.add(viewProperty3, i10);
            ViewProperty viewProperty4 = ViewProperty.ALPHA;
            animStateAdd = animStateAdd3.add(viewProperty4, 0.0d);
            if (animState == null) {
                animState = K2.j.k(str, viewProperty3, 0.0d).add(viewProperty4, 1.0d);
            }
        }
        IStateStyle iStateStyleState = Folme.useAt(this.f24872f).state();
        if (animState != null) {
            animState.setTag(str);
            iStateStyleState = iStateStyleState.setTo(animState);
        }
        iStateStyleState.to(animStateAdd, animConfig);
        this.f24857I = true;
        return iStateStyleState;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    public final void F() {
        HashMap<View, Integer> map = this.f24883q;
        int size = map.size();
        HashSet<Kh.a> hashSet = this.f24884r;
        if (size == 0 && hashSet.size() == 0) {
            this.f24872f.setActionBarCoordinateListener(null);
            return;
        }
        for (View view : map.keySet()) {
            u(w(view).intValue(), view);
        }
        Iterator<Kh.a> it = hashSet.iterator();
        while (it.hasNext()) {
            View view2 = (View) ((Kh.a) it.next());
            if (view2 instanceof Kh.b) {
                ((Kh.b) view2).a(this.f24864Q, this.f24865R);
            }
            u(0, view2);
        }
    }

    public final void G() {
        boolean z4 = this.f24849A;
        if (!this.f24850B && z4) {
            if (this.f24851C) {
                this.f24851C = false;
                s();
                return;
            }
            return;
        }
        if (this.f24851C) {
            return;
        }
        this.f24851C = true;
        t();
    }

    @Override // miuix.appcompat.app.ActionBar
    public final void a(miuix.appcompat.app.e eVar) {
        this.f24872f.f24773h0.add(eVar);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void addOnMenuVisibilityListener(ActionBar.OnMenuVisibilityListener onMenuVisibilityListener) {
        this.f24890x.add(onMenuVisibilityListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.appcompat.app.ActionBar
    public final void addTab(ActionBar.Tab tab) {
        addTab(tab, this.f24885s.isEmpty());
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.k] */
    /* JADX WARN: Type inference failed for: r0v26, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    public final void animateToMode(boolean z4) {
        int i10 = 4;
        if (z4) {
            if (!this.f24850B) {
                this.f24850B = true;
                G();
                int expandState = this.f24873g.getExpandState();
                this.f24858J = expandState;
                this.f24859K = this.f24873g.f25242w;
                ViewGroup viewGroup = this.f24882p;
                if (viewGroup instanceof SearchActionModeView) {
                    o(false);
                } else {
                    this.f24872f.f24779n = true;
                    ((ActionBarContextView) viewGroup).setExpandState(expandState);
                    ((ActionBarContextView) this.f24882p).setResizable(this.f24859K);
                }
                this.L = this.f24873g.getImportantForAccessibility();
                this.f24873g.setImportantForAccessibility(4);
                ActionBarView actionBarView = this.f24873g;
                boolean z7 = this.f24882p instanceof SearchActionModeView;
                boolean z10 = (32768 & actionBarView.getDisplayOptions()) != 0;
                actionBarView.f25042W1 = true;
                actionBarView.f25044X1 = z7;
                b.C0345b c0345b = actionBarView.f25034S1;
                b.C0345b c0345b2 = actionBarView.f25032R1;
                if (z7) {
                    c0345b2.f();
                    c0345b.f();
                } else {
                    c0345b2.h(8);
                    c0345b.h(8);
                    actionBarView.setVisibility(8);
                }
                View view = actionBarView.f25021M0;
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                View view2 = actionBarView.f25023N0;
                if (view2 != null) {
                    view2.setAlpha(0.0f);
                }
                FrameLayout frameLayout = actionBarView.f25008F0;
                if (frameLayout != null) {
                    frameLayout.setAlpha(0.0f);
                }
                View view3 = actionBarView.f25078r0;
                if (view3 != null) {
                    C3559b c3559b = (C3559b) view3.getTag(C3113a.h.miuix_appcompat_navigator_switch_presenter);
                    if (c3559b != null) {
                        c3559b.f29619a.setAlpha(0.0f);
                    } else {
                        actionBarView.f25078r0.setAlpha(0.0f);
                    }
                }
                if (z10) {
                    c0345b.b = false;
                    c0345b2.b = false;
                }
            }
        } else if (this.f24850B) {
            this.f24850B = false;
            ActionBarView actionBarView2 = this.f24873g;
            boolean z11 = (32768 & actionBarView2.getDisplayOptions()) != 0;
            actionBarView2.f25042W1 = false;
            if (!actionBarView2.f25044X1) {
                actionBarView2.setAlpha(0.0f);
                actionBarView2.setVisibility(0);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionBarView2, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.start();
            }
            actionBarView2.f25044X1 = false;
            int expandState2 = actionBarView2.getExpandState();
            b.C0345b c0345b3 = actionBarView2.f25034S1;
            b.C0345b c0345b4 = actionBarView2.f25032R1;
            if (expandState2 == 0) {
                c0345b4.h(0);
                c0345b3.h(8);
            } else if (actionBarView2.getExpandState() == 1) {
                c0345b4.h(4);
                c0345b3.h(0);
            }
            View view4 = actionBarView2.f25021M0;
            if (view4 != null) {
                view4.setAlpha(1.0f);
            }
            View view5 = actionBarView2.f25023N0;
            if (view5 != null) {
                view5.setAlpha(1.0f);
            }
            FrameLayout frameLayout2 = actionBarView2.f25008F0;
            if (frameLayout2 != null) {
                frameLayout2.setAlpha(1.0f);
            }
            View view6 = actionBarView2.f25078r0;
            if (view6 != null) {
                C3559b c3559b2 = (C3559b) view6.getTag(C3113a.h.miuix_appcompat_navigator_switch_presenter);
                if (c3559b2 != null) {
                    c3559b2.f29619a.setAlpha(c3559b2.f29620c);
                } else {
                    actionBarView2.f25078r0.setAlpha(1.0f);
                }
            }
            if (z11) {
                c0345b3.b = true;
                c0345b4.b = true;
                actionBarView2.post(new RunnableC2236a(actionBarView2, i10));
            }
            G();
            ViewGroup viewGroup2 = this.f24882p;
            if (viewGroup2 instanceof SearchActionModeView) {
                o(this.f24859K);
            } else {
                this.f24872f.f24779n = false;
                ActionBarContextView actionBarContextView = (ActionBarContextView) viewGroup2;
                this.f24859K = actionBarContextView.f25242w;
                this.f24858J = actionBarContextView.getExpandState();
                o(this.f24859K);
                this.f24873g.setExpandState(this.f24858J);
            }
            this.f24873g.setImportantForAccessibility(this.L);
        }
        this.f24882p.e(z4);
        if (this.f24878l == null || this.f24873g.K() || !this.f24873g.f25060h1) {
            return;
        }
        boolean z12 = !z4;
        this.f24878l.setEnabled(z12);
        this.f24879m.setEnabled(z12);
        this.f24880n.f().setEnabled(z12);
        this.f24881o.f().setEnabled(z12);
    }

    @Override // miuix.appcompat.app.ActionBar
    public final int b(Bundle bundle, ActionBar.Tab tab, Class cls, String str) {
        i iVar = this.f24877k;
        iVar.getClass();
        ((TabImpl) tab).b = iVar.f25255f;
        ActionBarImpl actionBarImpl = iVar.f25253a;
        actionBarImpl.z(tab, actionBarImpl.f24885s.size() == 0);
        m mVar = iVar.d;
        boolean zB = mVar.b();
        ArrayList<m.a> arrayList = mVar.f25262c;
        if (zB) {
            arrayList.add(0, new m.a(bundle, tab, cls, str));
        } else {
            arrayList.add(new m.a(bundle, tab, cls, str));
        }
        mVar.notifyDataSetChanged();
        int size = arrayList.size() - 1;
        if (mVar.b()) {
            iVar.b.setCurrentItem(arrayList.size() - 1);
        }
        return size;
    }

    @Override // miuix.appcompat.app.ActionBar
    public final void c(String str, ActionBar.Tab tab, Bundle bundle) {
        i iVar = this.f24877k;
        iVar.getClass();
        ((TabImpl) tab).b = iVar.f25255f;
        ActionBarImpl actionBarImpl = iVar.f25253a;
        actionBarImpl.y(tab, 0, actionBarImpl.f24885s.size() == 0);
        m mVar = iVar.d;
        mVar.getClass();
        m.a aVar = new m.a(bundle, tab, CameraHandleFragment.class, str);
        boolean zB = mVar.b();
        ArrayList<m.a> arrayList = mVar.f25262c;
        if (!zB || arrayList.size() <= 0) {
            arrayList.add(0, aVar);
        } else {
            arrayList.add(mVar.c(0) + 1, aVar);
        }
        mVar.notifyDataSetChanged();
        if (mVar.b()) {
            iVar.b.setCurrentItem(arrayList.size() - 1);
        }
    }

    public final void configureTab(ActionBar.Tab tab, int i10) {
        TabImpl tabImpl = (TabImpl) tab;
        tabImpl.getClass();
        tabImpl.f24896g = i10;
        ArrayList<TabImpl> arrayList = this.f24885s;
        arrayList.add(i10, tabImpl);
        int size = arrayList.size();
        while (true) {
            i10++;
            if (i10 >= size) {
                return;
            } else {
                arrayList.get(i10).f24896g = i10;
            }
        }
    }

    @Override // miuix.appcompat.app.ActionBar
    public final void d(ActionBar.a aVar) {
        i iVar = this.f24877k;
        if (iVar.e == null) {
            iVar.e = new ArrayList<>();
        }
        iVar.e.add(aVar);
    }

    @Override // miuix.appcompat.app.ActionBar
    public final ActionBarView e() {
        return this.f24873g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v4, types: [miuix.appcompat.internal.app.widget.ActionBarView] */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void ensureTabsExist() {
        ?? secondarySegmentTabBar;
        ?? secondarySegmentTabBar2;
        if (this.f24878l != null) {
            ActionBarView actionBarView = this.f24873g;
            if (actionBarView.f25058g1 && actionBarView.f25057g0 == 2 && actionBarView.f25010G0.getParent() == null) {
                actionBarView.w();
                return;
            }
            return;
        }
        Context context = this.b;
        l lVar = new l(context);
        lVar.setContentHeight(lVar.getTabContainerHeight());
        n nVar = new n(context);
        nVar.setContentHeight(nVar.getTabContainerHeight());
        nVar.f25265q = new int[]{context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_bar_tab_expand_text_size), context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_bar_tab_expand_text_size_1), context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_bar_tab_expand_text_size_2)};
        int i10 = Zh.d.i(C3113a.c.actionBarSecondaryTabBarType, context, 0);
        if (i10 == 0) {
            secondarySegmentTabBar2 = new SecondaryCollapseTabContainer(context);
            secondarySegmentTabBar = new SecondaryExpandTabContainer(context);
        } else {
            if (i10 != 1) {
                throw new IllegalArgumentException(K2.j.g(i10, "actionBarSecondaryTabBarType: ", " is invalid."));
            }
            secondarySegmentTabBar2 = new SecondarySegmentTabBar(context);
            secondarySegmentTabBar = new SecondarySegmentTabBar(context);
        }
        lVar.setVisibility(0);
        nVar.setVisibility(0);
        secondarySegmentTabBar2.f().setVisibility(0);
        secondarySegmentTabBar.f().setVisibility(0);
        this.f24873g.S(lVar, nVar, secondarySegmentTabBar2, secondarySegmentTabBar);
        lVar.setEmbeded(true);
        this.f24878l = lVar;
        this.f24879m = nVar;
        this.f24880n = secondarySegmentTabBar2;
        this.f24881o = secondarySegmentTabBar;
    }

    @Override // miuix.appcompat.app.ActionBar
    public final Fragment f(int i10) {
        return this.f24877k.d.a(i10, true, true);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.ActionBar
    public final void g(View view) {
        if (view == 0) {
            Log.w("miuix-appcompat", "warning!! the view is null on registerCoordinateScrollView!!");
            return;
        }
        if (view instanceof Kh.a) {
            Kh.a aVar = (Kh.a) view;
            this.f24884r.add(aVar);
            Rect rect = this.f24862O;
            if (rect != null) {
                aVar.m(rect);
            }
        } else {
            Rect rect2 = this.f24862O;
            Integer numValueOf = Integer.valueOf(rect2 != null ? rect2.top : -1);
            HashMap<View, Integer> map = this.f24883q;
            map.put(view, numValueOf);
            Rect rect3 = this.f24862O;
            if (rect3 != null) {
                map.put(view, Integer.valueOf(rect3.top));
                u(this.f24862O.top, view);
            }
        }
        if (this.f24872f.getActionBarCoordinateListener() == null) {
            this.f24872f.setActionBarCoordinateListener(new m2(this));
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final View getCustomView() {
        return this.f24873g.getCustomNavigationView();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final int getDisplayOptions() {
        return this.f24873g.getDisplayOptions();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final int getHeight() {
        return this.f24872f.getHeight();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final int getNavigationItemCount() {
        int navigationMode = this.f24873g.getNavigationMode();
        if (navigationMode != 1) {
            if (navigationMode != 2) {
                return 0;
            }
            return this.f24885s.size();
        }
        SpinnerAdapter dropdownAdapter = this.f24873g.getDropdownAdapter();
        if (dropdownAdapter != null) {
            return dropdownAdapter.getCount();
        }
        return 0;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final int getNavigationMode() {
        return this.f24873g.getNavigationMode();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final int getSelectedNavigationIndex() {
        TabImpl tabImpl;
        int navigationMode = this.f24873g.getNavigationMode();
        if (navigationMode == 1) {
            return this.f24873g.getDropdownSelectedPosition();
        }
        if (navigationMode == 2 && (tabImpl = this.f24886t) != null) {
            return tabImpl.f24896g;
        }
        return -1;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final ActionBar.Tab getSelectedTab() {
        return this.f24886t;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final CharSequence getSubtitle() {
        return this.f24873g.getSubtitle();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final ActionBar.Tab getTabAt(int i10) {
        return this.f24885s.get(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final int getTabCount() {
        return this.f24885s.size();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final Context getThemedContext() {
        if (this.f24871c == null) {
            TypedValue typedValue = new TypedValue();
            Context context = this.b;
            context.getTheme().resolveAttribute(R.attr.actionBarWidgetTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f24871c = new ContextThemeWrapper(context, i10);
            } else {
                this.f24871c = context;
            }
        }
        return this.f24871c;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final CharSequence getTitle() {
        return this.f24873g.getTitle();
    }

    @Override // miuix.appcompat.app.ActionBar
    public final void h(ActionBar.Tab tab) {
        FragmentManager fragmentManager;
        i iVar = this.f24877k;
        ActionBarImpl actionBarImpl = iVar.f25253a;
        actionBarImpl.getClass();
        actionBarImpl.A(tab.getPosition());
        m mVar = iVar.d;
        ArrayList<m.a> arrayList = mVar.f25262c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            m.a aVar = arrayList.get(i10);
            if (aVar.e == tab) {
                Fragment fragment = aVar.f25264c;
                if (fragment != null && (fragmentManager = fragment.getFragmentManager()) != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragment);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    fragmentManager.executePendingTransactions();
                }
                arrayList.remove(i10);
                if (mVar.e == aVar.f25264c) {
                    mVar.e = null;
                }
                mVar.notifyDataSetChanged();
                mVar.c(i10);
                return;
            }
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void hide() {
        if (this.f24849A) {
            return;
        }
        this.f24849A = true;
        G();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    @Override // miuix.appcompat.app.ActionBar
    public final void i(String str, Class cls, Bundle bundle) {
        FragmentManager fragmentManager;
        i iVar = this.f24877k;
        ActionBarImpl actionBarImpl = iVar.f25253a;
        actionBarImpl.ensureTabsExist();
        actionBarImpl.f24878l.d(0);
        actionBarImpl.f24879m.d(0);
        actionBarImpl.f24880n.d(0);
        actionBarImpl.f24881o.d(0);
        ActionBar.Tab tabAt = actionBarImpl.getTabAt(0);
        m mVar = iVar.d;
        Fragment fragmentA = mVar.a(0, false, true);
        if (fragmentA != null && (fragmentManager = fragmentA.getFragmentManager()) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentA);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            fragmentManager.executePendingTransactions();
        }
        ArrayList<m.a> arrayList = mVar.f25262c;
        arrayList.remove(mVar.c(0));
        m.a aVar = new m.a(bundle, tabAt, cls, str);
        if (!mVar.b() || arrayList.size() <= 0) {
            arrayList.add(0, aVar);
        } else {
            arrayList.add(mVar.c(0) + 1, aVar);
        }
        mVar.notifyDataSetChanged();
    }

    @Override // androidx.appcompat.app.ActionBar
    public final boolean isShowing() {
        return this.f24851C;
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    @Override // miuix.appcompat.app.ActionBar
    public final void j(ActionBar.Tab tab, boolean z4) {
        if (this.f24887u) {
            this.f24887u = false;
            return;
        }
        this.f24887u = true;
        Context context = this.b;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isDestroyed() || activity.isFinishing()) {
                return;
            }
        }
        if (this.f24873g.getNavigationMode() != 2) {
            this.f24889w = tab != null ? tab.getPosition() : -1;
            return;
        }
        FragmentTransaction fragmentTransactionDisallowAddToBackStack = this.f24888v.beginTransaction().disallowAddToBackStack();
        TabImpl tabImpl = this.f24886t;
        a aVar = f24848W;
        if (tabImpl != tab) {
            this.f24878l.k(tab != null ? tab.getPosition() : -1, z4);
            this.f24879m.k(tab != null ? tab.getPosition() : -1, z4);
            this.f24880n.setTabSelected(tab != null ? tab.getPosition() : -1);
            this.f24881o.setTabSelected(tab != null ? tab.getPosition() : -1);
            TabImpl tabImpl2 = this.f24886t;
            if (tabImpl2 != null) {
                aVar.onTabUnselected(tabImpl2, fragmentTransactionDisallowAddToBackStack);
            }
            TabImpl tabImpl3 = (TabImpl) tab;
            this.f24886t = tabImpl3;
            if (tabImpl3 != null) {
                tabImpl3.f24898i = z4;
                aVar.onTabSelected(tabImpl3, fragmentTransactionDisallowAddToBackStack);
            }
        } else if (tabImpl != null) {
            aVar.onTabReselected(tabImpl, fragmentTransactionDisallowAddToBackStack);
            this.f24878l.g(tab.getPosition());
            this.f24879m.g(tab.getPosition());
            this.f24880n.g(tab.getPosition());
            this.f24881o.g(tab.getPosition());
        }
        if (!fragmentTransactionDisallowAddToBackStack.isEmpty()) {
            fragmentTransactionDisallowAddToBackStack.commit();
        }
        this.f24887u = false;
    }

    @Override // miuix.appcompat.app.ActionBar
    public final void k(SettingsActionBarStrategy settingsActionBarStrategy) {
        this.f24860M = settingsActionBarStrategy;
        this.e.post(new RunnableC0648x2(this, 26));
    }

    @Override // miuix.appcompat.app.ActionBar
    public final void l(ImageView imageView) {
        this.f24873g.setEndView(imageView);
    }

    @Override // miuix.appcompat.app.ActionBar
    public final void m() {
        this.f24873g.setExpandStateByUser(0);
        this.f24873g.setExpandState(0);
        ActionBarContextView actionBarContextView = this.f24874h;
        if (actionBarContextView != null) {
            actionBarContextView.setExpandStateByUser(0);
            this.f24874h.setExpandState(0);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: miuix.appcompat.internal.app.widget.ActionBarImpl */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10, types: [android.view.ViewGroup, miuix.appcompat.app.ActionBar$a] */
    /* JADX WARN: Type inference failed for: r8v11, types: [android.view.ViewGroup, miuix.appcompat.app.ActionBar$a] */
    @Override // miuix.appcompat.app.ActionBar
    public final void n(AppCompatActivity appCompatActivity) {
        if (B()) {
            return;
        }
        removeAllTabs();
        setNavigationMode(2);
        appCompatActivity.getLifecycle();
        i iVar = new i();
        iVar.f25255f = iVar.new a();
        iVar.f25253a = this;
        ActionBarOverlayLayout actionBarOverlayLayout = this.e;
        Context context = actionBarOverlayLayout.getContext();
        int i10 = C3113a.h.view_pager;
        View viewFindViewById = actionBarOverlayLayout.findViewById(i10);
        if (viewFindViewById instanceof ViewPager) {
            iVar.b = (ViewPager) viewFindViewById;
        } else {
            ViewPager viewPager = new ViewPager(context);
            viewPager.f26639a = true;
            iVar.b = viewPager;
            viewPager.setId(i10);
            SpringBackLayout springBackLayout = new SpringBackLayout(context, null);
            iVar.f25254c = springBackLayout;
            springBackLayout.setScrollOrientation(5);
            springBackLayout.addView(viewPager, new OriginalViewPager.LayoutParams());
            springBackLayout.setTarget(viewPager);
            springBackLayout.setSpringBackEnable(viewPager.f26639a);
            ((ViewGroup) actionBarOverlayLayout.findViewById(R.id.content)).addView(springBackLayout, new ViewGroup.LayoutParams(-1, -1));
        }
        m mVar = new m();
        mVar.f25262c = new ArrayList<>();
        mVar.d = null;
        mVar.e = null;
        mVar.f25261a = context;
        mVar.b = this.f24888v;
        iVar.d = mVar;
        iVar.b.setAdapter(mVar);
        iVar.b.addOnPageChangeListener(new j(iVar));
        ViewPager viewPager2 = iVar.b;
        s sVar = new s();
        sVar.f25272a = new Rect();
        sVar.b = new ArrayList<>();
        sVar.f25273c = -1;
        sVar.d = true;
        sVar.e = -1;
        sVar.f25274f = -1;
        sVar.f25275g = null;
        sVar.f25276h = viewPager2;
        sVar.f25277i = mVar;
        if (iVar.e == null) {
            iVar.e = new ArrayList<>();
        }
        iVar.e.add(sVar);
        this.f24877k = iVar;
        d(this.f24878l);
        d(this.f24879m);
        d(this.f24880n);
        d(this.f24881o);
        ActionBarContainer actionBarContainer = this.f24875i;
        if (actionBarContainer != null) {
            d(actionBarContainer);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final ActionBar.Tab newTab() {
        return new TabImpl();
    }

    @Override // miuix.appcompat.app.ActionBar
    public final void o(boolean z4) {
        this.f24873g.setResizable(z4);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void onConfigurationChanged(Configuration configuration) {
        this.f24892z = true;
        Context context = this.b;
        this.d = Ih.a.d(context, configuration).f3837g;
        C3726a c3726aA = C3726a.a(context);
        Zh.d.d(c3726aA.f30515a, C3113a.c.actionBarEmbedTabs, false);
        C();
        SearchActionModeView searchActionModeView = this.f24854F;
        if (searchActionModeView == null || searchActionModeView.isAttachedToWindow()) {
            return;
        }
        this.f24854F.onConfigurationChanged(configuration);
    }

    @Override // miuix.appcompat.app.ActionBar
    public final void p() {
        i iVar = this.f24877k;
        iVar.b.setDraggable(false);
        SpringBackLayout springBackLayout = iVar.f25254c;
        if (springBackLayout != null) {
            springBackLayout.setSpringBackEnable(false);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.ActionBar
    public final void q(View view) {
        boolean z4 = view instanceof Kh.a;
        HashMap<View, Integer> map = this.f24883q;
        HashSet<Kh.a> hashSet = this.f24884r;
        if (z4) {
            hashSet.remove((Kh.a) view);
        } else {
            map.remove(view);
        }
        if (map.size() == 0 && hashSet.size() == 0) {
            this.f24872f.setActionBarCoordinateListener(null);
        }
    }

    public final void r(ActionBarView actionBarView, ActionBarContextView actionBarContextView) {
        if (this.f24860M == null) {
            return;
        }
        int expandState = this.f24873g.getExpandState();
        InterfaceC3398d interfaceC3398d = this.f24860M;
        ActionBarContainer actionBarContainer = this.f24872f;
        ActionBarView actionBarView2 = this.f24873g;
        C3396b c3396b = new C3396b();
        c3396b.f28585a = this.e.getDeviceType();
        c3396b.b = this.d;
        if (actionBarContainer != null && actionBarView2 != null) {
            float f10 = actionBarView2.getContext().getResources().getDisplayMetrics().density;
            Point pointE = Ih.a.e(actionBarView2.getContext());
            int i10 = pointE.x;
            c3396b.d = pointE.y;
            c3396b.f28586c = Ih.k.p(f10, i10);
            c3396b.e = Ih.k.p(f10, c3396b.d);
            int measuredWidth = actionBarContainer.getMeasuredWidth();
            c3396b.f28587f = measuredWidth;
            if (measuredWidth == 0) {
                c3396b.f28587f = this.e.getMeasuredWidth();
            }
            c3396b.f28588g = Ih.k.p(f10, c3396b.f28587f);
            actionBarView2.getMeasuredHeight();
            actionBarView2.getExpandState();
            actionBarView2.getEndActionMenuItemLimit();
        }
        Context context = this.b;
        if (context instanceof AppCompatActivity) {
            c3396b.f28589h = ((AppCompatActivity) context).b.q();
        }
        C3395a c3395aConfig = interfaceC3398d.config(this, c3396b);
        if (actionBarView != null && c3395aConfig != null) {
            if (!actionBarView.f25244y) {
                if (!actionBarView.f25242w || !c3395aConfig.b) {
                    actionBarView.n(c3395aConfig.f28583a, true);
                }
                actionBarView.setResizable(c3395aConfig.b);
            }
            if (!actionBarView.f25069m1) {
                actionBarView.setEndActionMenuItemLimit(c3395aConfig.f28584c);
            }
        }
        if (actionBarContextView != null && c3395aConfig != null && !actionBarContextView.f25244y) {
            if (!actionBarContextView.f25242w || !c3395aConfig.b) {
                actionBarContextView.n(c3395aConfig.f28583a, true);
            }
            actionBarContextView.setResizable(c3395aConfig.b);
        }
        int expandState2 = this.f24873g.getExpandState();
        this.f24858J = expandState2;
        this.f24859K = this.f24873g.f25242w;
        if (expandState2 != 1 || expandState == expandState2 || this.f24862O == null) {
            return;
        }
        HashMap<View, Integer> map = this.f24883q;
        Iterator<View> it = map.keySet().iterator();
        while (it.hasNext()) {
            map.put(it.next(), Integer.valueOf(this.f24862O.top));
        }
        Iterator<Kh.a> it2 = this.f24884r.iterator();
        while (it2.hasNext()) {
            it2.next().m(this.f24862O);
        }
        ActionBarContainer actionBarContainer2 = this.f24872f;
        if (actionBarContainer2 != null) {
            actionBarContainer2.setActionBarBlurByNestedScrolled(false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    @Override // androidx.appcompat.app.ActionBar
    public final void removeAllTabs() {
        if (B()) {
            throw new IllegalStateException("Cannot add tab directly in fragment view pager mode!\n Please using addFragmentTab().");
        }
        if (this.f24886t != null) {
            j(null, true);
        }
        this.f24885s.clear();
        l lVar = this.f24878l;
        if (lVar != null) {
            lVar.f25119f.removeAllViews();
            if (lVar.f25120g) {
                lVar.requestLayout();
            }
        }
        n nVar = this.f24879m;
        if (nVar != null) {
            nVar.f25119f.removeAllViews();
            if (nVar.f25120g) {
                nVar.requestLayout();
            }
        }
        ?? r02 = this.f24880n;
        if (r02 != 0) {
            r02.h();
        }
        ?? r03 = this.f24881o;
        if (r03 != 0) {
            r03.h();
        }
        this.f24889w = -1;
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void removeOnMenuVisibilityListener(ActionBar.OnMenuVisibilityListener onMenuVisibilityListener) {
        this.f24890x.remove(onMenuVisibilityListener);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void removeTab(ActionBar.Tab tab) {
        if (B()) {
            throw new IllegalStateException("Cannot add tab directly in fragment view pager mode!\n Please using addFragmentTab().");
        }
        A(tab.getPosition());
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void removeTabAt(int i10) {
        if (B()) {
            throw new IllegalStateException("Cannot add tab directly in fragment view pager mode!\n Please using addFragmentTab().");
        }
        A(i10);
    }

    public final void s() {
        AnimState currentState;
        IStateStyle iStateStyle = this.f24856H;
        if (iStateStyle == null || !this.f24857I) {
            currentState = null;
        } else {
            currentState = iStateStyle.getCurrentState();
            this.f24856H.cancel();
        }
        if (this.f24852D) {
            this.f24856H = E(false, "HideActionBar", currentState);
            return;
        }
        this.f24872f.setTranslationY(-r0.getHeight());
        this.f24872f.setAlpha(0.0f);
        this.f24865R = 0;
        this.f24864Q = 0;
        this.f24872f.setVisibility(8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void selectTab(ActionBar.Tab tab) {
        j(tab, true);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setBackgroundDrawable(Drawable drawable) {
        this.f24872f.setPrimaryBackground(drawable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.appcompat.app.ActionBar
    public final void setCustomView(View view) {
        this.f24873g.setCustomNavigationView(view);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setDisplayHomeAsUpEnabled(boolean z4) {
        int iV = v();
        setDisplayOptions((z4 ? 4 : 0) | iV, iV | 4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.appcompat.app.ActionBar
    public final void setDisplayOptions(int i10, int i11) {
        this.f24873g.setDisplayOptions((i10 & i11) | ((~i11) & this.f24873g.getDisplayOptions()));
        int displayOptions = this.f24873g.getDisplayOptions();
        ActionBarContainer actionBarContainer = this.f24872f;
        if (actionBarContainer != null) {
            actionBarContainer.setEnableBlur((32768 & displayOptions) != 0);
        }
        ActionBarContainer actionBarContainer2 = this.f24875i;
        if (actionBarContainer2 != null) {
            actionBarContainer2.setEnableBlur((displayOptions & 16384) != 0);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setDisplayShowCustomEnabled(boolean z4) {
        int iV = v();
        setDisplayOptions((z4 ? 16 : 0) | iV, iV | 16);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setDisplayShowHomeEnabled(boolean z4) {
        int iV = v();
        setDisplayOptions((z4 ? 2 : 0) | iV, iV | 2);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setDisplayShowTitleEnabled(boolean z4) {
        int iV = v();
        setDisplayOptions((z4 ? 8 : 0) | iV, iV | 8);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setDisplayUseLogoEnabled(boolean z4) {
        int iV = v();
        setDisplayOptions((z4 ? 1 : 0) | iV, iV | 1);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setHomeButtonEnabled(boolean z4) {
        this.f24873g.setHomeButtonEnabled(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.appcompat.app.ActionBar
    public final void setIcon(int i10) {
        this.f24873g.setIcon(i10);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setListNavigationCallbacks(SpinnerAdapter spinnerAdapter, ActionBar.OnNavigationListener onNavigationListener) {
        this.f24873g.setDropdownAdapter(spinnerAdapter);
        this.f24873g.setCallback(onNavigationListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.appcompat.app.ActionBar
    public final void setLogo(int i10) {
        this.f24873g.setLogo(i10);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    @Override // androidx.appcompat.app.ActionBar
    public final void setNavigationMode(int i10) {
        if (this.f24873g.getNavigationMode() == 2) {
            this.f24889w = getSelectedNavigationIndex();
            j(null, true);
            this.f24878l.setVisibility(8);
            this.f24879m.setVisibility(8);
            this.f24880n.f().setVisibility(8);
            this.f24881o.f().setVisibility(8);
        }
        this.f24873g.setNavigationMode(i10);
        if (i10 == 2) {
            ensureTabsExist();
            this.f24878l.setVisibility(0);
            this.f24879m.setVisibility(0);
            this.f24880n.f().setVisibility(0);
            this.f24881o.f().setVisibility(0);
            int i11 = this.f24889w;
            if (i11 != -1) {
                setSelectedNavigationItem(i11);
                this.f24889w = -1;
            }
        }
        this.f24873g.setCollapsable(false);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setSelectedNavigationItem(int i10) {
        int navigationMode = this.f24873g.getNavigationMode();
        if (navigationMode == 1) {
            this.f24873g.setDropdownSelectedPosition(i10);
        } else {
            if (navigationMode != 2) {
                throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
            }
            j(this.f24885s.get(i10), true);
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    @SuppressLint({"RestrictedApi"})
    public final void setShowHideAnimationEnabled(boolean z4) {
        this.f24852D = z4;
        if (z4) {
            return;
        }
        if (this.f24851C) {
            t();
        } else {
            s();
        }
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setSplitBackgroundDrawable(Drawable drawable) {
        if (this.f24875i != null) {
            for (int i10 = 0; i10 < this.f24875i.getChildCount(); i10++) {
                if (this.f24875i.getChildAt(i10) instanceof miuix.appcompat.internal.view.menu.action.b) {
                    this.f24875i.getChildAt(i10).setBackground(drawable);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.appcompat.app.ActionBar
    public final void setSubtitle(CharSequence charSequence) {
        this.f24873g.setSubtitle(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.appcompat.app.ActionBar
    public final void setTitle(CharSequence charSequence) {
        this.f24873g.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void show() {
        if (this.f24849A) {
            this.f24849A = false;
            G();
        }
    }

    public final void t() {
        AnimState currentState;
        IStateStyle iStateStyle = this.f24856H;
        if (iStateStyle == null || !this.f24857I) {
            currentState = null;
        } else {
            currentState = iStateStyle.getCurrentState();
            this.f24856H.cancel();
        }
        boolean z4 = this.f24852D;
        if (this.f24870a instanceof miuix.view.j) {
            this.f24872f.setVisibility(this.e.f24964m ? 4 : 8);
        } else {
            this.f24872f.setVisibility(0);
        }
        ActionBarContainer actionBarContainer = this.f24872f;
        Boolean bool = actionBarContainer.f24785t;
        if (bool != null) {
            actionBarContainer.i(bool.booleanValue());
        } else {
            actionBarContainer.i(actionBarContainer.f24783r);
        }
        if (z4) {
            this.f24856H = E(true, "ShowActionBar", currentState);
        } else {
            this.f24872f.setTranslationY(0.0f);
            this.f24872f.setAlpha(1.0f);
        }
    }

    public final void u(int i10, View view) {
        int top = view.getTop();
        int i11 = this.f24864Q;
        if (top != i11 + i10) {
            view.offsetTopAndBottom((Math.max(0, i11) + i10) - top);
        }
    }

    public final int v() {
        return ((this.f24873g.getDisplayOptions() & 32768) != 0 ? 32768 : 0) | ((this.f24873g.getDisplayOptions() & 16384) != 0 ? 16384 : 0);
    }

    public final Integer w(View view) {
        Integer num = this.f24883q.get(view);
        return Integer.valueOf(Objects.equals(num, -1) ? 0 : num.intValue());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v24, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void x(@Nullable ViewGroup viewGroup) {
        int i10;
        Gh.b bVar;
        if (viewGroup == null) {
            return;
        }
        int i11 = C3113a.c.actionBarStrategy;
        Context context = this.b;
        TypedValue typedValueJ = Zh.d.j(context, i11);
        if (typedValueJ != null) {
            try {
                this.f24860M = (InterfaceC3398d) Class.forName(typedValueJ.string.toString()).getDeclaredConstructor(null).newInstance(null);
            } catch (Exception unused) {
            }
        }
        Ih.n nVarA = Ih.a.a(context);
        Ih.a.k(context, nVarA, null, false);
        this.d = nVarA.f3837g;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup;
        this.e = actionBarOverlayLayout;
        actionBarOverlayLayout.setActionBar(this);
        ActionBarView actionBarView = (ActionBarView) viewGroup.findViewById(C3113a.h.action_bar);
        this.f24873g = actionBarView;
        if (actionBarView != null && (bVar = this.f24853E) != null) {
            actionBarView.setExtraPaddingPolicy(bVar);
        }
        this.f24874h = (ActionBarContextView) viewGroup.findViewById(C3113a.h.action_context_bar);
        this.f24872f = (ActionBarContainer) viewGroup.findViewById(C3113a.h.action_bar_container);
        this.f24875i = (ActionBarContainer) viewGroup.findViewById(C3113a.h.split_action_bar);
        this.f24876j = viewGroup.findViewById(C3113a.h.content_mask);
        ActionBarView actionBarView2 = this.f24873g;
        if (actionBarView2 == null && this.f24874h == null && this.f24872f == null) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        this.f24891y = actionBarView2.f25230j ? 1 : 0;
        Object[] objArr = (actionBarView2.getDisplayOptions() & 4) != 0;
        C3726a c3726aA = C3726a.a(context);
        setHomeButtonEnabled(c3726aA.f30515a.getApplicationInfo().targetSdkVersion < 14 || objArr == true);
        Zh.d.d(c3726aA.f30515a, C3113a.c.actionBarEmbedTabs, false);
        C();
        boolean z4 = Ih.d.f3794a.booleanValue() && !bc.f.n();
        ActionBarContainer actionBarContainer = this.f24872f;
        if (actionBarContainer != null) {
            actionBarContainer.setSupportBlur(z4);
        }
        ActionBarContainer actionBarContainer2 = this.f24875i;
        if (actionBarContainer2 != null) {
            actionBarContainer2.setSupportBlur(z4);
        }
        if (z4 && (i10 = Zh.d.i(C3113a.c.bgBlurOptions, context, 0)) != 0) {
            int displayOptions = this.f24873g.getDisplayOptions();
            if ((i10 & 1) != 0) {
                displayOptions |= 32768;
            }
            if ((i10 & 2) != 0) {
                displayOptions |= 16384;
            }
            setDisplayOptions(displayOptions);
        }
        if (this.f24860M == null) {
            this.f24860M = new CommonActionBarStrategy();
        }
        this.e.getViewTreeObserver().addOnPreDrawListener(new c());
        this.e.addOnLayoutChangeListener(new d());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    public final void y(ActionBar.Tab tab, int i10, boolean z4) {
        ensureTabsExist();
        this.f24878l.e(tab, i10, z4);
        this.f24879m.e(tab, i10, z4);
        this.f24880n.e(tab, i10, z4);
        this.f24881o.e(tab, i10, z4);
        configureTab(tab, i10);
        if (z4) {
            j(tab, true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
    public final void z(ActionBar.Tab tab, boolean z4) {
        ensureTabsExist();
        this.f24878l.c(tab, z4);
        this.f24879m.c(tab, z4);
        this.f24880n.c(tab, z4);
        this.f24881o.c(tab, z4);
        configureTab(tab, this.f24885s.size());
        if (z4) {
            j(tab, true);
        }
    }

    public class TabImpl extends ActionBar.Tab {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ActionBar.TabListener f24893a;
        public i.a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f24894c;
        public Drawable d;
        public CharSequence e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f24895f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public View f24897h;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f24896g = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f24898i = true;

        public TabImpl() {
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final CharSequence getContentDescription() {
            return this.f24895f;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final View getCustomView() {
            return this.f24897h;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final Drawable getIcon() {
            return this.d;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final int getPosition() {
            return this.f24896g;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final Object getTag() {
            return this.f24894c;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final CharSequence getText() {
            return this.e;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final void select() {
            ActionBarImpl.this.j(this, false);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // androidx.appcompat.app.ActionBar.Tab
        public final ActionBar.Tab setContentDescription(int i10) {
            setContentDescription(ActionBarImpl.this.b.getResources().getText(i10));
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // androidx.appcompat.app.ActionBar.Tab
        public final ActionBar.Tab setCustomView(View view) {
            this.f24897h = view;
            ActionBarImpl actionBarImpl = ActionBarImpl.this;
            ActionBarView actionBarView = actionBarImpl.f24873g;
            if (!actionBarView.f25244y) {
                actionBarView.setExpandState(0);
                actionBarImpl.o(false);
            }
            int i10 = this.f24896g;
            if (i10 >= 0) {
                actionBarImpl.f24878l.d(i10);
            }
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // androidx.appcompat.app.ActionBar.Tab
        public final ActionBar.Tab setIcon(int i10) {
            setIcon(ActionBarImpl.this.b.getResources().getDrawable(i10));
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final ActionBar.Tab setTabListener(ActionBar.TabListener tabListener) {
            this.f24893a = tabListener;
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final ActionBar.Tab setTag(Object obj) {
            this.f24894c = obj;
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // androidx.appcompat.app.ActionBar.Tab
        public final ActionBar.Tab setText(int i10) {
            setText(ActionBarImpl.this.b.getResources().getText(i10));
            return this;
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
        /* JADX WARN: Type inference failed for: r3v4, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
        @Override // androidx.appcompat.app.ActionBar.Tab
        public final ActionBar.Tab setIcon(Drawable drawable) {
            this.d = drawable;
            int i10 = this.f24896g;
            if (i10 >= 0) {
                ActionBarImpl actionBarImpl = ActionBarImpl.this;
                actionBarImpl.f24878l.d(i10);
                actionBarImpl.f24879m.d(this.f24896g);
                actionBarImpl.f24880n.d(this.f24896g);
                actionBarImpl.f24881o.d(this.f24896g);
            }
            return this;
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
        /* JADX WARN: Type inference failed for: r3v4, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
        @Override // androidx.appcompat.app.ActionBar.Tab
        public final ActionBar.Tab setText(CharSequence charSequence) {
            this.e = charSequence;
            int i10 = this.f24896g;
            if (i10 >= 0) {
                ActionBarImpl actionBarImpl = ActionBarImpl.this;
                actionBarImpl.f24878l.d(i10);
                actionBarImpl.f24879m.d(this.f24896g);
                actionBarImpl.f24880n.d(this.f24896g);
                actionBarImpl.f24880n.d(this.f24896g);
            }
            return this;
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
        /* JADX WARN: Type inference failed for: r3v4, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.q] */
        @Override // androidx.appcompat.app.ActionBar.Tab
        public final ActionBar.Tab setContentDescription(CharSequence charSequence) {
            this.f24895f = charSequence;
            int i10 = this.f24896g;
            if (i10 >= 0) {
                ActionBarImpl actionBarImpl = ActionBarImpl.this;
                actionBarImpl.f24878l.d(i10);
                actionBarImpl.f24879m.d(this.f24896g);
                actionBarImpl.f24880n.d(this.f24896g);
                actionBarImpl.f24881o.d(this.f24896g);
            }
            return this;
        }

        @Override // androidx.appcompat.app.ActionBar.Tab
        public final ActionBar.Tab setCustomView(int i10) {
            setCustomView(LayoutInflater.from(ActionBarImpl.this.getThemedContext()).inflate(i10, (ViewGroup) null));
            return this;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.appcompat.app.ActionBar
    public final void addTab(ActionBar.Tab tab, boolean z4) {
        if (B()) {
            throw new IllegalStateException("Cannot add tab directly in fragment view pager mode!\n Please using addFragmentTab().");
        }
        z(tab, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.appcompat.app.ActionBar
    public final void setCustomView(View view, ActionBar.LayoutParams layoutParams) {
        view.setLayoutParams(layoutParams);
        this.f24873g.setCustomNavigationView(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.appcompat.app.ActionBar
    public final void setIcon(Drawable drawable) {
        this.f24873g.setIcon(drawable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.appcompat.app.ActionBar
    public final void setLogo(Drawable drawable) {
        this.f24873g.setLogo(drawable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.appcompat.app.ActionBar
    public final void setSubtitle(int i10) {
        setSubtitle(this.b.getString(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.appcompat.app.ActionBar
    public final void setTitle(int i10) {
        setTitle(this.b.getString(i10));
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setCustomView(int i10) {
        setCustomView(LayoutInflater.from(getThemedContext()).inflate(i10, (ViewGroup) this.f24873g, false));
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void addTab(ActionBar.Tab tab, int i10) {
        addTab(tab, i10, this.f24885s.isEmpty());
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void addTab(ActionBar.Tab tab, int i10, boolean z4) {
        if (!B()) {
            y(tab, i10, z4);
            return;
        }
        throw new IllegalStateException("Cannot add tab directly in fragment view pager mode!\n Please using addFragmentTab().");
    }

    @Override // androidx.appcompat.app.ActionBar
    public final void setDisplayOptions(int i10) {
        this.f24873g.setDisplayOptions(i10);
        int displayOptions = this.f24873g.getDisplayOptions();
        ActionBarContainer actionBarContainer = this.f24872f;
        if (actionBarContainer != null) {
            actionBarContainer.setEnableBlur((displayOptions & 32768) != 0);
        }
        ActionBarContainer actionBarContainer2 = this.f24875i;
        if (actionBarContainer2 != null) {
            actionBarContainer2.setEnableBlur((i10 & 16384) != 0);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    public ActionBarImpl(Fragment fragment) {
        this.b = ((w) fragment).W7();
        this.f24888v = fragment.getChildFragmentManager();
        x((ViewGroup) fragment.getView());
        FragmentActivity activity = fragment.getActivity();
        this.f24873g.setWindowTitle(activity != null ? activity.getTitle() : null);
    }
}
