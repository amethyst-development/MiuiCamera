package miuix.appcompat.app;

import android.R;
import android.animation.Animator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.view.LifecycleOwner;
import androidx.view.result.ActivityResultCaller;
import ii.C2781b;
import java.util.List;
import miuix.appcompat.internal.app.widget.ActionBarImpl;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import miuix.appcompat.internal.app.widget.ActionBarView;
import oh.C3113a;
import vh.ViewOnLayoutChangeListenerC3558a;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends miuix.appcompat.app.d implements Ei.a<androidx.fragment.app.Fragment> {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public View f24744V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public View f24745W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f24746Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public ContextThemeWrapper f24747Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public byte f24748a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public d f24749b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    @Nullable
    public b f24750c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f24751d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Handler f24752e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final a f24753f0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final androidx.fragment.app.Fragment f24754y;

    public class a extends yh.h {
        public a() {
        }

        @Override // android.view.Window.Callback
        public final void onActionModeFinished(ActionMode actionMode) {
            ((w) t.this.f24754y).onActionModeFinished(actionMode);
        }

        @Override // android.view.Window.Callback
        public final void onActionModeStarted(ActionMode actionMode) {
            ((w) t.this.f24754y).onActionModeStarted(actionMode);
        }

        @Override // android.view.Window.Callback
        public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
            return t.this.p(i10, menuItem);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: androidx.fragment.app.Fragment */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.Window.Callback
        public final void onPanelClosed(int i10, Menu menu) {
            androidx.fragment.app.Fragment fragment = t.this.f24754y;
            ((w) fragment).getClass();
            if (i10 == 0) {
                fragment.onOptionsMenuClosed(menu);
            }
        }

        @Override // android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            t tVar = t.this;
            if (tVar.getActionBar() != null) {
                return ((ActionBarImpl) tVar.getActionBar()).D(callback);
            }
            return null;
        }
    }

    public class b extends Gi.b {
        public b(t tVar) {
            super(tVar);
        }

        @Override // Gi.c
        public final Context a() {
            return t.this.W7();
        }
    }

    public class c implements View.OnLayoutChangeListener {
        public c() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            t tVar = t.this;
            Context context = tVar.f24754y.getContext();
            Gh.b bVar = tVar.f24650t;
            if (bVar == null || context == null || !tVar.q(context, bVar, i12 - i10, i13 - i11)) {
                return;
            }
            tVar.getClass();
            ((w) tVar.f24754y).P5(tVar.f24649s);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: miuix.appcompat.app.w */
        /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: miuix.appcompat.app.w */
        /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: miuix.appcompat.app.t */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.Menu, miuix.appcompat.internal.view.menu.d] */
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
        @Override // java.lang.Runnable
        public final void run() {
            t tVar = t.this;
            if (tVar.f24641k || tVar.f24751d0) {
                ?? D10 = tVar.d();
                boolean zOnCreatePanelMenu = ((w) tVar.f24754y).onCreatePanelMenu(0, D10);
                if (zOnCreatePanelMenu) {
                    ((w) tVar.f24754y).Ce(D10);
                    zOnCreatePanelMenu = true;
                }
                if (zOnCreatePanelMenu) {
                    tVar.i(D10);
                } else {
                    tVar.i(null);
                }
            } else {
                tVar.i(null);
            }
            tVar.f24748a0 = (byte) (tVar.f24748a0 & (-18));
        }
    }

    public t(androidx.fragment.app.Fragment fragment) {
        super((AppCompatActivity) fragment.getActivity());
        this.f24751d0 = false;
        this.f24752e0 = new Handler(Looper.getMainLooper());
        this.f24753f0 = new a();
        this.f24754y = fragment;
    }

    @Override // miuix.appcompat.app.b
    public final void Ld(@Nullable Menu menu, @Nullable Menu menu2) {
        ((w) this.f24754y).getClass();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Gh.a
    public final void P5(int i10) {
        this.f24649s = i10;
        List<androidx.fragment.app.Fragment> fragments = this.f24754y.getChildFragmentManager().getFragments();
        int size = fragments.size();
        for (int i11 = 0; i11 < size; i11++) {
            androidx.fragment.app.Fragment fragment = fragments.get(i11);
            if ((fragment instanceof w) && fragment.isAdded()) {
                w wVar = (w) fragment;
                if (wVar.K8() && wVar.Oe()) {
                    wVar.P5(i10);
                }
            }
        }
    }

    @Override // miuix.appcompat.app.b
    public final ActionBarImpl Pa() {
        androidx.fragment.app.Fragment fragment = this.f24754y;
        if (!fragment.isAdded() || this.b == null) {
            return null;
        }
        return new ActionBarImpl(fragment);
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // Ei.a
    public final androidx.fragment.app.Fragment Pf() {
        return this.f24754y;
    }

    @Override // miuix.appcompat.app.v
    public final Rect Vd() {
        boolean z4 = this.f24636f;
        if (!z4 && this.f24644n == null) {
            ActivityResultCaller parentFragment = this.f24754y.getParentFragment();
            if (parentFragment instanceof w) {
                this.f24644n = ((w) parentFragment).Vd();
            } else if (parentFragment == null) {
                this.f24644n = this.f24634a.b.f24644n;
            }
        } else if (z4) {
            View view = this.f24745W;
            if (view instanceof ActionBarOverlayLayout) {
                this.f24644n = ((ActionBarOverlayLayout) view).getContentInset();
            }
        }
        return this.f24644n;
    }

    public final Context W7() {
        if (this.f24747Z == null) {
            this.f24747Z = this.f24634a;
            if (this.f24746Y != 0) {
                this.f24747Z = new ContextThemeWrapper(this.f24747Z, this.f24746Y);
            }
        }
        return this.f24747Z;
    }

    @Override // Ei.a
    public final void he(Configuration configuration, Fi.d dVar, boolean z4) {
        s9(configuration, dVar, z4);
    }

    @Override // miuix.appcompat.app.b
    public final void invalidateOptionsMenu() {
        byte b4 = this.f24748a0;
        if ((b4 & 16) == 0) {
            this.f24748a0 = (byte) (b4 | 16);
            if (this.f24749b0 == null) {
                this.f24749b0 = new d();
            }
            this.f24749b0.run();
        }
    }

    public final LifecycleOwner k() {
        return this.f24754y;
    }

    public final void l(Configuration configuration) {
        ActionBarImpl actionBarImpl;
        b bVar = this.f24750c0;
        androidx.fragment.app.Fragment fragment = this.f24754y;
        if (bVar != null) {
            fragment.getResources().getConfiguration();
            bVar.c();
        }
        if (this.f24636f && this.e && (actionBarImpl = (ActionBarImpl) getActionBar()) != null) {
            actionBarImpl.onConfigurationChanged(configuration);
        }
        int iA = C2781b.a();
        if (this.f24648r != iA) {
            this.f24648r = iA;
            f();
            View view = this.f24745W;
            if (view instanceof ActionBarOverlayLayout) {
                ((ActionBarOverlayLayout) view).setExtraPaddingPolicy(this.f24650t);
            }
        }
        View view2 = this.f24745W;
        if (view2 != null && (view2 instanceof ActionBarOverlayLayout)) {
            ((ActionBarOverlayLayout) view2).setExtraPaddingPolicy(this.f24650t);
            FragmentActivity activity = fragment.getActivity();
            if (activity instanceof AppCompatActivity) {
                ((ActionBarOverlayLayout) this.f24745W).j(((AppCompatActivity) activity).b.q());
            }
        }
        b bVar2 = this.f24750c0;
        if (bVar2 != null) {
            bVar2.b(configuration);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.d, miuix.appcompat.app.v
    public final void m(Rect rect) {
        this.f24644n = rect;
        List<androidx.fragment.app.Fragment> fragments = this.f24754y.getChildFragmentManager().getFragments();
        int size = fragments.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.fragment.app.Fragment fragment = fragments.get(i10);
            if ((fragment instanceof w) && fragment.isAdded()) {
                w wVar = (w) fragment;
                if (!wVar.n9()) {
                    wVar.m(rect);
                }
            }
        }
    }

    @Nullable
    public final Animator n(int i10, boolean z4, int i11) {
        int i12 = C3113a.C0372a.miuix_appcompat_fragment_transition_activity_open_enter;
        androidx.fragment.app.Fragment fragment = this.f24754y;
        if (i11 == i12) {
            return new ViewOnLayoutChangeListenerC3558a(fragment, true, true);
        }
        if (i11 == C3113a.C0372a.miuix_appcompat_fragment_transition_activity_open_exit) {
            return new ViewOnLayoutChangeListenerC3558a(fragment, true, false);
        }
        if (i11 == C3113a.C0372a.miuix_appcompat_fragment_transition_activity_close_enter) {
            return new ViewOnLayoutChangeListenerC3558a(fragment, false, true);
        }
        if (i11 == C3113a.C0372a.miuix_appcompat_fragment_transition_activity_close_exit) {
            return new ViewOnLayoutChangeListenerC3558a(fragment, false, false);
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    public final View o(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextW7 = W7();
        int[] iArr = C3113a.m.Window;
        TypedArray typedArrayObtainStyledAttributes = contextW7.obtainStyledAttributes(iArr);
        if (typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_responsiveEnabled, false)) {
            this.f24750c0 = new b(this);
        }
        int i10 = C3113a.m.Window_windowActionBar;
        if (!typedArrayObtainStyledAttributes.hasValue(i10)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a miuix theme (or descendant) with this fragment.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(i10, false)) {
            this.f24636f = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_windowActionBarOverlay, false)) {
            this.f24637g = true;
        }
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_windowExtraPaddingHorizontalEnable, this.f24651u);
        if (this.f24651u) {
            z4 = true;
        }
        this.f24651u = z4;
        Gh.b bVar = this.f24650t;
        if (bVar != null) {
            bVar.f3199a = z4;
        }
        View view = this.f24745W;
        if (view instanceof ActionBarOverlayLayout) {
            ((ActionBarOverlayLayout) view).setExtraHorizontalPaddingEnable(z4);
        }
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_windowExtraPaddingHorizontalInitEnable, this.f24652w);
        if (this.f24652w) {
            z7 = true;
        }
        this.f24652w = z7;
        View view2 = this.f24745W;
        if (view2 instanceof ActionBarOverlayLayout) {
            ((ActionBarOverlayLayout) view2).setExtraHorizontalPaddingInitEnable(z7);
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_windowExtraPaddingApplyToContentEnable, this.f24653x);
        if (this.f24653x) {
            z10 = true;
        }
        this.f24653x = z10;
        View view3 = this.f24745W;
        if (view3 instanceof ActionBarOverlayLayout) {
            ((ActionBarOverlayLayout) view3).setExtraPaddingApplyToContentEnable(z10);
        }
        j(typedArrayObtainStyledAttributes.getInt(C3113a.m.Window_windowTranslucentStatus, 0));
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(W7());
        boolean z11 = this.f24636f;
        androidx.fragment.app.Fragment fragment = this.f24754y;
        if (z11) {
            Context contextW72 = W7();
            if (!this.e) {
                FragmentActivity activity = fragment.getActivity();
                boolean z12 = activity instanceof AppCompatActivity;
                if (z12) {
                    AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
                    appCompatActivity.b.p(false);
                    m mVar = appCompatActivity.b;
                    mVar.f24653x = false;
                    ActionBarOverlayLayout actionBarOverlayLayout = mVar.f24712y;
                    if (actionBarOverlayLayout != null) {
                        actionBarOverlayLayout.setExtraPaddingApplyToContentEnable(false);
                    }
                }
                this.e = true;
                ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) layoutInflaterCloneInContext.inflate(C3113a.j.miuix_appcompat_screen_action_bar, viewGroup, false);
                actionBarOverlayLayout2.setLifecycleOwner(fragment);
                Window.Callback callback = this.f24753f0;
                actionBarOverlayLayout2.setCallback(callback);
                actionBarOverlayLayout2.setContentInsetStateCallback((v) fragment);
                actionBarOverlayLayout2.a((Gh.a) fragment);
                actionBarOverlayLayout2.setRootSubDecor(false);
                actionBarOverlayLayout2.setOverlayMode(this.f24637g);
                actionBarOverlayLayout2.setTranslucentStatus(this.f24640j);
                if (this.f24746Y != 0) {
                    actionBarOverlayLayout2.setBackground(Zh.d.g(contextW72, R.attr.windowBackground));
                }
                if (z12) {
                    actionBarOverlayLayout2.j(((AppCompatActivity) activity).b.q());
                }
                ActionBarView actionBarView = (ActionBarView) actionBarOverlayLayout2.findViewById(C3113a.h.action_bar);
                this.b = actionBarView;
                actionBarView.setLifecycleOwner(fragment);
                this.b.setWindowCallback(callback);
                if (this.f24641k) {
                    this.b.setEndActionMenuEnable(true);
                }
                boolean zEquals = "splitActionBarWhenNarrow".equals(e());
                if (zEquals) {
                    this.f24751d0 = contextW72.getResources().getBoolean(C3113a.d.abc_split_action_bar_is_narrow);
                } else {
                    TypedArray typedArrayObtainStyledAttributes2 = contextW72.obtainStyledAttributes(iArr);
                    this.f24751d0 = typedArrayObtainStyledAttributes2.getBoolean(C3113a.m.Window_windowSplitActionBar, false);
                    typedArrayObtainStyledAttributes2.recycle();
                }
                if (this.f24751d0) {
                    c(true, zEquals, actionBarOverlayLayout2);
                }
                this.f24748a0 = (byte) (this.f24748a0 | 1);
                this.f24745W = actionBarOverlayLayout2;
            } else if (this.f24745W.getParent() != null && (this.f24745W.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup2 = (ViewGroup) this.f24745W.getParent();
                if (viewGroup2.getChildCount() == 0) {
                    viewGroup2.endViewTransition(this.f24745W);
                }
            }
            if (this.f24745W instanceof ActionBarOverlayLayout) {
                f();
                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f24745W;
                actionBarOverlayLayout3.setExtraHorizontalPaddingEnable(this.f24651u);
                actionBarOverlayLayout3.setExtraHorizontalPaddingInitEnable(this.f24652w);
                actionBarOverlayLayout3.setExtraPaddingApplyToContentEnable(this.f24653x);
                actionBarOverlayLayout3.setExtraPaddingPolicy(this.f24650t);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f24745W.findViewById(R.id.content);
            View viewAe = ((w) fragment).ae(layoutInflaterCloneInContext, viewGroup3, bundle);
            this.f24744V = viewAe;
            if (viewAe != null && viewAe.getParent() != viewGroup3) {
                if (this.f24744V.getParent() != null) {
                    ((ViewGroup) this.f24744V.getParent()).removeView(this.f24744V);
                }
                viewGroup3.removeAllViews();
                viewGroup3.addView(this.f24744V);
            }
            if (this.f24751d0) {
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_hyperSplitMenuEnabled, false);
                this.f24642l = z13;
                ActionBarView actionBarView2 = this.b;
                if (actionBarView2 != null) {
                    actionBarView2.setHyperSplitMenuEnabled(z13);
                }
            }
            if (typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_endActionMenuEnabled, false)) {
                h(typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_hyperActionMenuEnabled, false));
            } else {
                byte b4 = this.f24748a0;
                if ((b4 & 16) == 0) {
                    this.f24748a0 = (byte) (b4 | 16);
                    Handler handler = this.f24752e0;
                    if (this.f24749b0 == null) {
                        this.f24749b0 = new d();
                    }
                    handler.post(this.f24749b0);
                }
            }
        } else {
            w wVar = (w) fragment;
            View viewAe2 = wVar.ae(layoutInflaterCloneInContext, viewGroup, bundle);
            this.f24744V = viewAe2;
            this.f24745W = viewAe2;
            if (viewAe2 != null) {
                f();
                if (!wVar.K8()) {
                    if (this.f24652w) {
                        Context context = fragment.getContext();
                        Gh.b bVar2 = this.f24650t;
                        if (bVar2 != null && context != null) {
                            q(context, bVar2, -1, -1);
                        }
                    }
                    this.f24745W.addOnLayoutChangeListener(new c());
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return this.f24745W;
    }

    @Override // miuix.appcompat.internal.view.menu.d.b
    public final boolean onMenuItemSelected(MenuItem menuItem) {
        return p(0, menuItem);
    }

    public final boolean p(int i10, MenuItem menuItem) {
        androidx.fragment.app.Fragment fragment = this.f24754y;
        if (i10 == 0) {
            return fragment.onOptionsItemSelected(menuItem);
        }
        if (i10 == 6) {
            return fragment.onContextItemSelected(menuItem);
        }
        return false;
    }

    public final boolean q(@NonNull Context context, @NonNull Gh.b bVar, int i10, int i11) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        Ih.n nVarA = Ih.a.a(context);
        Ih.a.k(context, nVarA, configuration, false);
        Point point = nVarA.f3835c;
        if (i10 == -1) {
            i10 = point.x;
        }
        int i12 = i10;
        if (i11 == -1) {
            i11 = point.y;
        }
        float f10 = resources.getDisplayMetrics().density;
        Point point2 = nVarA.d;
        bVar.b(point2.x, point2.y, i12, i11, f10, false);
        return F1(bVar.f3199a ? (int) (bVar.a() * f10) : 0);
    }

    @Override // Ei.a
    public final void s9(Configuration configuration, Fi.d dVar, boolean z4) {
        ActivityResultCaller activityResultCaller = this.f24754y;
        if (activityResultCaller instanceof Ei.a) {
            ((Ei.a) activityResultCaller).s9(configuration, dVar, z4);
        }
    }
}
