package miuix.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.view.LifecycleOwner;
import androidx.view.result.ActivityResultCaller;
import java.util.Arrays;
import java.util.List;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.internal.app.widget.ActionBarContainer;
import miuix.appcompat.internal.app.widget.ActionBarImpl;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import miuix.appcompat.internal.app.widget.ActionBarView;
import oh.C3113a;
import rh.AbstractC3279a;
import rh.C3280b;
import rh.C3281c;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends d implements Ei.a<Activity> {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public ActionBarContainer f24694V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public ViewGroup f24695W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public LayoutInflater f24696Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final AppCompatActivity.a f24697Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final AppCompatActivity.b f24698a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f24699b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f24700c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f24701d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public AbstractC3279a f24702e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ViewGroup f24703f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final String f24704g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f24705h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f24706i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    @Nullable
    public a f24707j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Window f24708k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public c f24709l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public G2.d f24710m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final b f24711n0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ActionBarOverlayLayout f24712y;

    public class a extends Gi.b {
        public a(m mVar) {
            super(mVar);
        }

        @Override // Gi.c
        public final Context a() {
            return m.this.f24634a;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: miuix.appcompat.app.m */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [android.view.Menu, miuix.appcompat.internal.view.menu.d] */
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
            m mVar = m.this;
            ?? D10 = mVar.d();
            if ((mVar.f24641k || mVar.f24706i0) && super/*androidx.activity.ComponentActivity*/.onCreatePanelMenu(0, D10) && super/*androidx.activity.ComponentActivity*/.onPreparePanel(0, null, D10)) {
                mVar.i(D10);
            } else {
                mVar.i(null);
            }
        }
    }

    public class c extends WindowCallbackWrapper {
        public c(Window.Callback callback) {
            super(callback);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: androidx.fragment.app.Fragment */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
            for (androidx.fragment.app.Fragment fragment : m.this.f24634a.getSupportFragmentManager().getFragments()) {
                if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).onGenericMotionEvent(motionEvent)) {
                    return true;
                }
            }
            return super.dispatchGenericMotionEvent(motionEvent);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: androidx.fragment.app.Fragment */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            for (androidx.fragment.app.Fragment fragment : m.this.f24634a.getSupportFragmentManager().getFragments()) {
                if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).B(keyEvent)) {
                    return true;
                }
            }
            return super.dispatchKeyEvent(keyEvent);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: androidx.fragment.app.Fragment */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            for (androidx.fragment.app.Fragment fragment : m.this.f24634a.getSupportFragmentManager().getFragments()) {
                if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).v2(keyEvent)) {
                    return true;
                }
            }
            return super.dispatchKeyShortcutEvent(keyEvent);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: androidx.fragment.app.Fragment */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
            for (androidx.fragment.app.Fragment fragment : m.this.f24634a.getSupportFragmentManager().getFragments()) {
                if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).n(motionEvent)) {
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: androidx.fragment.app.Fragment */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
            for (androidx.fragment.app.Fragment fragment : m.this.f24634a.getSupportFragmentManager().getFragments()) {
                if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).T4(motionEvent)) {
                    return true;
                }
            }
            return super.dispatchTrackballEvent(motionEvent);
        }

        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final void onContentChanged() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: androidx.fragment.app.Fragment */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.appcompat.view.WindowCallbackWrapper, android.view.Window.Callback
        public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            for (androidx.fragment.app.Fragment fragment : m.this.f24634a.getSupportFragmentManager().getFragments()) {
                if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z)) {
                    ((z) fragment).onProvideKeyboardShortcuts(list, menu, i10);
                }
            }
            super.onProvideKeyboardShortcuts(list, menu, i10);
        }
    }

    public m(AppCompatActivity appCompatActivity, AppCompatActivity.a aVar, AppCompatActivity.b bVar) {
        super(appCompatActivity);
        this.f24699b0 = false;
        this.f24700c0 = false;
        this.f24703f0 = null;
        this.f24705h0 = false;
        this.f24711n0 = new b();
        this.f24704g0 = String.valueOf(SystemClock.elapsedRealtimeNanos());
        this.f24697Z = aVar;
        this.f24698a0 = bVar;
    }

    @Override // miuix.appcompat.app.b
    public final void Ld(@Nullable Menu menu, @Nullable Menu menu2) {
        AppCompatActivity.this.getClass();
    }

    @Override // Gh.a
    public final void P5(int i10) {
        this.f24649s = i10;
    }

    @Override // miuix.appcompat.app.b
    public final ActionBarImpl Pa() {
        if (!this.e) {
            l();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f24712y;
        if (actionBarOverlayLayout == null) {
            return null;
        }
        return new ActionBarImpl(this.f24634a, actionBarOverlayLayout);
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // Ei.a
    public final Activity Pf() {
        return this.f24634a;
    }

    @Override // miuix.appcompat.app.v
    public final Rect Vd() {
        throw null;
    }

    @Override // Ei.a
    public final void he(Configuration configuration, Fi.d dVar, boolean z4) {
    }

    @Override // miuix.appcompat.app.b
    public final void invalidateOptionsMenu() {
        AppCompatActivity appCompatActivity = this.f24634a;
        if (appCompatActivity == null || appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
            return;
        }
        this.f24711n0.run();
    }

    public final LifecycleOwner k() {
        return this.f24634a;
    }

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
    public final void l() {
        AbstractC3279a dVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        if (this.e) {
            return;
        }
        Window window = this.f24708k0;
        AppCompatActivity appCompatActivity = this.f24634a;
        if (window == null) {
            if (window == null && appCompatActivity != null) {
                Window window2 = appCompatActivity.getWindow();
                if (this.f24708k0 != null) {
                    throw new IllegalStateException("AppCompat has already installed itself into the Window");
                }
                Window.Callback callback = window2.getCallback();
                if (callback instanceof c) {
                    throw new IllegalStateException("AppCompat has already installed itself into the Window");
                }
                c cVar = new c(callback);
                this.f24709l0 = cVar;
                window2.setCallback(cVar);
                this.f24708k0 = window2;
            }
            if (this.f24708k0 == null) {
                throw new IllegalStateException("We have not been given a Window");
            }
        }
        this.e = true;
        Window window3 = appCompatActivity.getWindow();
        this.f24696Y = window3.getLayoutInflater();
        int[] iArr = C3113a.m.Window;
        TypedArray typedArrayObtainStyledAttributes = appCompatActivity.obtainStyledAttributes(iArr);
        if (typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_responsiveEnabled, false)) {
            this.f24707j0 = new a(this);
        }
        if (typedArrayObtainStyledAttributes.getInt(C3113a.m.Window_windowLayoutMode, 0) == 1) {
            appCompatActivity.getWindow().setGravity(80);
        }
        int i10 = C3113a.m.Window_windowActionBar;
        if (!typedArrayObtainStyledAttributes.hasValue(i10)) {
            Log.i("MiuixException", "miuix theme parse error!! TypedArray:" + typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a miuix theme (or descendant) such as Theme.DayNight with this activity.\n\tR.styleable.Window:" + Arrays.toString(iArr) + "\n\tR.styleable.Window_windowActionBar:" + i10 + "\n\t0x" + Integer.toHexString(i10) + "\n\t theme:" + appCompatActivity.getTheme());
        }
        if (typedArrayObtainStyledAttributes.getBoolean(i10, false)) {
            this.f24636f = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_windowActionBarOverlay, false)) {
            this.f24637g = true;
        }
        this.f24699b0 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_isMiuixFloatingTheme, false);
        this.f24700c0 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_windowFloating, false);
        j(typedArrayObtainStyledAttributes.getInt(C3113a.m.Window_windowTranslucentStatus, 0));
        this.f24701d0 = appCompatActivity.getResources().getConfiguration().uiMode;
        if (this.f24699b0) {
            int iA = C3280b.a(appCompatActivity);
            if (iA == 1) {
                dVar = new rh.d(appCompatActivity);
            } else if (iA != 2) {
                rh.e eVar = new rh.e();
                eVar.b = Zh.d.g(appCompatActivity, R.attr.windowBackground);
                dVar = eVar;
            } else {
                dVar = new C3281c(appCompatActivity);
            }
        } else {
            dVar = null;
        }
        this.f24702e0 = dVar;
        this.f24703f0 = null;
        Context context = window3.getContext();
        int i11 = C3113a.c.windowActionBar;
        int i12 = Zh.d.d(context, i11, false) ? Zh.d.d(context, C3113a.c.windowActionBarMovable, false) ? C3113a.j.miuix_appcompat_screen_action_bar_movable : C3113a.j.miuix_appcompat_screen_action_bar : C3113a.j.miuix_appcompat_screen_simple;
        int iC = Zh.d.c(context, C3113a.c.startingWindowOverlay);
        if (iC > 0 && "android".equals(appCompatActivity.getApplicationContext().getApplicationInfo().packageName) && Zh.d.d(context, i11, true)) {
            i12 = iC;
        }
        if (!window3.isFloating() && (window3.getCallback() instanceof Dialog)) {
            Jh.a.a(window3, Zh.d.i(C3113a.c.windowTranslucentStatus, context, 0));
        }
        View viewInflate = View.inflate(appCompatActivity, i12, null);
        View view = viewInflate;
        if (this.f24702e0 != null) {
            boolean zQ = q();
            this.f24700c0 = zQ;
            this.f24702e0.l(zQ);
            ViewGroup viewGroupJ = this.f24702e0.j(viewInflate, this.f24700c0);
            this.f24703f0 = viewGroupJ;
            r(this.f24700c0);
            view = viewGroupJ;
            if (this.f24702e0.n()) {
                appCompatActivity.getOnBackPressedDispatcher().addCallback(appCompatActivity, new n(this));
                view = viewGroupJ;
            }
        }
        f();
        View viewFindViewById = view.findViewById(C3113a.h.action_bar_overlay_layout);
        if (viewFindViewById instanceof ActionBarOverlayLayout) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) viewFindViewById;
            this.f24712y = actionBarOverlayLayout2;
            actionBarOverlayLayout2.setLifecycleOwner(appCompatActivity);
            this.f24712y.setExtraHorizontalPaddingEnable(this.f24651u);
            this.f24712y.setExtraHorizontalPaddingInitEnable(this.f24652w);
            this.f24712y.setExtraPaddingApplyToContentEnable(this.f24653x);
            this.f24712y.setExtraPaddingPolicy(this.f24650t);
            ViewGroup viewGroup = (ViewGroup) this.f24712y.findViewById(R.id.content);
            ViewGroup viewGroup2 = (ViewGroup) window3.findViewById(R.id.content);
            if (viewGroup2 != null) {
                while (viewGroup2.getChildCount() > 0) {
                    View childAt = viewGroup2.getChildAt(0);
                    viewGroup2.removeViewAt(0);
                    viewGroup.addView(childAt);
                }
                viewGroup2.setId(-1);
                viewGroup.setId(R.id.content);
                if (viewGroup2 instanceof FrameLayout) {
                    ((FrameLayout) viewGroup2).setForeground(null);
                }
            }
        }
        window3.setContentView(view);
        ActionBarOverlayLayout actionBarOverlayLayout3 = this.f24712y;
        if (actionBarOverlayLayout3 != null) {
            this.f24695W = (ViewGroup) actionBarOverlayLayout3.findViewById(R.id.content);
        }
        AbstractC3279a abstractC3279a = this.f24702e0;
        if (abstractC3279a != null) {
            abstractC3279a.f(this.f24703f0, q());
        }
        ActionBarOverlayLayout actionBarOverlayLayout4 = this.f24712y;
        if (actionBarOverlayLayout4 != null) {
            actionBarOverlayLayout4.setCallback(appCompatActivity);
            this.f24712y.setContentInsetStateCallback(appCompatActivity);
            this.f24712y.a(appCompatActivity);
            this.f24712y.setTranslucentStatus(this.f24640j);
        }
        if (this.f24636f && (actionBarOverlayLayout = this.f24712y) != null) {
            this.f24694V = (ActionBarContainer) actionBarOverlayLayout.findViewById(C3113a.h.action_bar_container);
            this.f24712y.setOverlayMode(this.f24637g);
            ActionBarView actionBarView = (ActionBarView) this.f24712y.findViewById(C3113a.h.action_bar);
            this.b = actionBarView;
            actionBarView.setLifecycleOwner(appCompatActivity);
            this.b.setWindowCallback(appCompatActivity);
            if (this.f24641k) {
                this.b.setEndActionMenuEnable(true);
            }
            if (this.b.getCustomNavigationView() != null) {
                ActionBarView actionBarView2 = this.b;
                actionBarView2.setDisplayOptions(actionBarView2.getDisplayOptions() | 16);
            }
            boolean zEquals = "splitActionBarWhenNarrow".equals(e());
            if (zEquals) {
                this.f24706i0 = appCompatActivity.getResources().getBoolean(C3113a.d.abc_split_action_bar_is_narrow);
            } else {
                this.f24706i0 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_windowSplitActionBar, false);
            }
            if (this.f24706i0) {
                c(true, zEquals, this.f24712y);
                boolean z4 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_hyperSplitMenuEnabled, false);
                this.f24642l = z4;
                ActionBarView actionBarView3 = this.b;
                if (actionBarView3 != null) {
                    actionBarView3.setHyperSplitMenuEnabled(z4);
                }
            }
            if (typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_endActionMenuEnabled, false)) {
                h(typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_hyperActionMenuEnabled, false));
            } else if (appCompatActivity.getWindow() != null) {
                appCompatActivity.getWindow().getDecorView().post(this.f24711n0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // miuix.appcompat.app.d, miuix.appcompat.app.v
    public final void m(Rect rect) {
        this.f24644n = rect;
        List<androidx.fragment.app.Fragment> fragments = this.f24634a.getSupportFragmentManager().getFragments();
        int size = fragments.size();
        for (int i10 = 0; i10 < size; i10++) {
            ActivityResultCaller activityResultCaller = (androidx.fragment.app.Fragment) fragments.get(i10);
            if (activityResultCaller instanceof w) {
                w wVar = (w) activityResultCaller;
                if (!wVar.n9()) {
                    wVar.m(rect);
                }
            }
        }
    }

    public final boolean n(int i10, @NonNull MenuItem menuItem) {
        if (super/*androidx.fragment.app.FragmentActivity*/.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 0 && menuItem.getItemId() == 16908332 && getActionBar() != null && (getActionBar().getDisplayOptions() & 4) != 0) {
            Activity activity = this.f24634a;
            if (!(activity.getParent() == null ? activity.onNavigateUp() : activity.getParent().onNavigateUpFromChild(activity))) {
                activity.finish();
            }
        }
        return false;
    }

    public final void o(View view, ViewGroup.LayoutParams layoutParams) {
        if (!this.e) {
            l();
        }
        ViewGroup viewGroup = this.f24695W;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.f24695W.addView(view, layoutParams);
        }
        this.f24709l0.getWrapped().onContentChanged();
    }

    @Override // miuix.appcompat.internal.view.menu.d.b
    public final boolean onMenuItemSelected(MenuItem menuItem) {
        return this.f24634a.b.n(0, menuItem);
    }

    public final void p(boolean z4) {
        this.f24651u = z4;
        Gh.b bVar = this.f24650t;
        if (bVar != null) {
            bVar.f3199a = z4;
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f24712y;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setExtraHorizontalPaddingEnable(z4);
        }
    }

    public final boolean q() {
        AbstractC3279a abstractC3279a = this.f24702e0;
        return abstractC3279a != null && abstractC3279a.g();
    }

    public final void r(boolean z4) {
        Window window = this.f24634a.getWindow();
        int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
        boolean z7 = true;
        boolean z10 = (systemUiVisibility & 1024) != 0;
        boolean z11 = this.f24640j != 0;
        if (!z10 && !z11) {
            z7 = false;
        }
        if (z4) {
            window.addFlags(201326592);
            if (Build.VERSION.SDK_INT >= 30) {
                window.setDecorFitsSystemWindows(false);
            }
        } else {
            systemUiVisibility = z7 ? systemUiVisibility | 1024 : systemUiVisibility & (-1025);
            if (Build.VERSION.SDK_INT >= 30) {
                if (z7) {
                    window.setDecorFitsSystemWindows(false);
                } else {
                    window.setDecorFitsSystemWindows(true);
                }
            }
        }
        window.getDecorView().setSystemUiVisibility(systemUiVisibility);
    }

    @Override // Ei.a
    public final void s9(Configuration configuration, Fi.d dVar, boolean z4) {
    }
}
