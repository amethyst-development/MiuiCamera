package miuix.appcompat.internal.app.widget;

import A.H1;
import A.M2;
import A.RunnableC0621s0;
import A3.m2;
import android.R;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.IBinder;
import android.util.AttributeSet;
import android.util.EventLog;
import android.view.ActionMode;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.Insets;
import androidx.core.view.DisplayCutoutCompat;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.view.LifecycleOwner;
import ii.C2781b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.v;
import miuix.appcompat.app.y;
import miuix.appcompat.internal.app.widget.ActionBarContextView;
import miuix.appcompat.internal.view.menu.action.PhoneActionMenuView;
import miuix.appcompat.internal.view.menu.d;
import miuix.appcompat.internal.view.menu.h;
import miuix.autodensity.AutoDensityConfig;
import miuix.view.j;
import oh.C3113a;
import qh.C3196a;
import rh.AbstractC3279a;

/* JADX INFO: loaded from: classes6.dex */
public class ActionBarOverlayLayout extends FrameLayout implements NestedScrollingParent3, Gh.c {

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public static final /* synthetic */ int f24925P0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f24926A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final int f24927B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public boolean f24928C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public v f24929D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public CopyOnWriteArrayList f24930E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final Rect f24931F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public final boolean f24932G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final boolean f24933H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public boolean f24934I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public final Scroller f24935J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public miuix.view.k f24936K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public miuix.view.k f24937L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public final boolean f24938M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public final int[] f24939N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public final a f24940O0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Rect f24941V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Rect f24942W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionBarView f24943a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Rect f24944a0;
    public ActionBarContainer b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Rect f24945b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f24946c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Rect f24947c0;
    public final HashSet<View> d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int[] f24948d0;

    @Nullable
    public ActionBar e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f24949e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActionBarContainer f24950f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f24951f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ActionBarContextView f24952g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Rect f24953g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f24954h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Bh.a f24955h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ActionMode f24956i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public miuix.appcompat.internal.view.menu.e f24957i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Window.Callback f24958j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Bh.c f24959j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LifecycleOwner f24960k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final d f24961k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f24962l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f24963l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f24964m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final C3196a f24965m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f24966n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final boolean f24967n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f24968o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f24969o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f24970p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f24971p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Drawable f24972q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f24973q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f24974r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    @Nullable
    public Gh.b f24975r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Rect f24976s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f24977s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Rect f24978t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f24979t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f24980u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f24981u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f24982v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f24983w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f24984w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Rect f24985x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f24986x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Rect f24987y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f24988y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f24989z0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            if (actionBarOverlayLayout.f24935J0.computeScrollOffset()) {
                ActionBar actionBar = actionBarOverlayLayout.e;
                if (actionBarOverlayLayout.f24935J0.isFinished()) {
                    return;
                }
                actionBarOverlayLayout.postOnAnimation(this);
            }
        }
    }

    public class b implements ActionMode.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ActionMode.Callback f24991a;

        public b(ActionMode.Callback callback) {
            this.f24991a = callback;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.f24991a.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.f24991a.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
            this.f24991a.onDestroyActionMode(actionMode);
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            ActionBarView actionBarView = actionBarOverlayLayout.f24943a;
            if (actionBarView != null && actionBarView.f25230j) {
                actionBarView.N(true);
            }
            if (actionBarOverlayLayout.getCallback() != null) {
                actionBarOverlayLayout.getCallback().onActionModeFinished(actionMode);
            }
            actionBarOverlayLayout.f24956i = null;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return this.f24991a.onPrepareActionMode(actionMode, menu);
        }
    }

    public class c implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ObjectAnimator f24992a;
        public final ObjectAnimator b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PhoneActionMenuView.b f24993c;

        public c(PhoneActionMenuView.b bVar) {
            this.f24993c = bVar;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(ActionBarOverlayLayout.this.f24954h, "alpha", 0.0f, 1.0f);
            this.f24992a = objectAnimatorOfFloat;
            objectAnimatorOfFloat.addListener(this);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(ActionBarOverlayLayout.this.f24954h, "alpha", 1.0f, 0.0f);
            this.b = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.addListener(this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ActionBarContainer actionBarContainer;
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            if (actionBarOverlayLayout.f24954h == null || (actionBarContainer = actionBarOverlayLayout.f24950f) == null || animator != this.b) {
                return;
            }
            actionBarContainer.bringToFront();
            actionBarOverlayLayout.f24954h.setOnClickListener(null);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            View view = actionBarOverlayLayout.f24954h;
            if (view == null || actionBarOverlayLayout.f24950f == null || view.getAlpha() != 0.0f) {
                return;
            }
            actionBarOverlayLayout.f24950f.bringToFront();
            actionBarOverlayLayout.f24954h.setOnClickListener(null);
            actionBarOverlayLayout.f24954h.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            View view = actionBarOverlayLayout.f24954h;
            if (view == null || actionBarOverlayLayout.f24950f == null || animator != this.f24992a) {
                return;
            }
            view.setVisibility(0);
            actionBarOverlayLayout.f24954h.bringToFront();
            actionBarOverlayLayout.f24950f.bringToFront();
            actionBarOverlayLayout.f24954h.setOnClickListener(this.f24993c);
        }
    }

    public class d implements d.b, h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public miuix.appcompat.internal.view.menu.e f24994a;

        public d() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: miuix.appcompat.internal.view.menu.d */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // miuix.appcompat.internal.view.menu.h.a
        public final void a(miuix.appcompat.internal.view.menu.d dVar, boolean z4) {
            Window.Callback callback;
            miuix.appcompat.internal.view.menu.d dVarL = dVar.l();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            if (dVarL != dVar && (callback = actionBarOverlayLayout.f24958j) != null) {
                callback.onPanelClosed(6, dVar.l());
            }
            if (z4) {
                Window.Callback callback2 = actionBarOverlayLayout.f24958j;
                if (callback2 != null) {
                    callback2.onPanelClosed(6, dVar);
                }
                miuix.appcompat.internal.view.menu.e eVar = actionBarOverlayLayout.f24957i0;
                if (eVar != null) {
                    AlertDialog alertDialog = eVar.b;
                    if (alertDialog != null) {
                        alertDialog.dismiss();
                        eVar.b = null;
                    }
                    actionBarOverlayLayout.f24957i0 = null;
                    actionBarOverlayLayout.f24955h0 = null;
                }
                miuix.appcompat.internal.view.menu.e eVar2 = this.f24994a;
                if (eVar2 != null) {
                    AlertDialog alertDialog2 = eVar2.b;
                    if (alertDialog2 != null) {
                        alertDialog2.dismiss();
                        eVar2.b = null;
                    }
                    this.f24994a = null;
                }
            }
        }

        @Override // miuix.appcompat.internal.view.menu.h.a
        public final boolean b(miuix.appcompat.internal.view.menu.j jVar) {
            if (jVar == null) {
                return false;
            }
            jVar.t(this);
            miuix.appcompat.internal.view.menu.e eVar = new miuix.appcompat.internal.view.menu.e(jVar);
            this.f24994a = eVar;
            eVar.c(null);
            return true;
        }

        @Override // miuix.appcompat.internal.view.menu.d.b
        public final boolean onMenuItemSelected(MenuItem menuItem) {
            Window.Callback callback = ActionBarOverlayLayout.this.f24958j;
            if (callback != null) {
                return callback.onMenuItemSelected(6, menuItem);
            }
            return false;
        }
    }

    public class e extends b implements j.b {

        public class a implements j.a {
            public a() {
            }

            public final void a(int i10) {
                e eVar = e.this;
                ActionBarContainer actionBarContainer = ActionBarOverlayLayout.this.b;
                if (actionBarContainer != null) {
                    actionBarContainer.setCoordinatedOffsetYInSearchModeAnimation(i10);
                    ActionBarOverlayLayout.this.b.requestLayout();
                }
            }
        }

        public e(ActionMode.Callback callback) {
            super(callback);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: android.view.ActionMode */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // miuix.appcompat.internal.app.widget.ActionBarOverlayLayout.b, android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            ((miuix.view.j) actionMode).b(new a());
            return this.f24991a.onCreateActionMode(actionMode, menu);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d = new HashSet<>();
        this.f24960k = null;
        this.f24962l = false;
        this.f24966n = true;
        this.f24976s = new Rect();
        this.f24978t = new Rect();
        this.f24980u = new Rect();
        this.f24983w = new Rect();
        this.f24985x = new Rect();
        this.f24987y = new Rect();
        this.f24941V = new Rect();
        this.f24942W = new Rect();
        this.f24944a0 = new Rect();
        this.f24945b0 = new Rect();
        this.f24947c0 = new Rect();
        this.f24948d0 = new int[2];
        this.f24953g0 = null;
        this.f24961k0 = new d();
        this.f24967n0 = false;
        this.f24969o0 = false;
        this.f24971p0 = 0;
        this.f24973q0 = 0;
        this.f24928C0 = true;
        this.f24931F0 = new Rect();
        this.f24932G0 = false;
        this.f24933H0 = false;
        this.f24934I0 = true;
        this.f24938M0 = true;
        this.f24939N0 = new int[2];
        this.f24940O0 = new a();
        if (miuix.smooth.c.f26496a) {
            miuix.smooth.c.a(context);
        }
        this.f24935J0 = new Scroller(context);
        this.f24965m0 = new C3196a(context, attributeSet);
        this.f24927B0 = C2781b.a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.Window, 0, 0);
        this.f24967n0 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_isMiuixFloatingTheme, false);
        this.f24969o0 = AbstractC3279a.h(context);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_contentAutoFitSystemWindow, false);
        this.f24970p = z4;
        if (z4) {
            this.f24972q = typedArrayObtainStyledAttributes.getDrawable(C3113a.m.Window_contentHeaderBackground);
        }
        this.f24938M0 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_enableWindowStatusBarInsets, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f24989z0 = Zh.d.i(C3113a.c.bottomMenuMode, context, 0);
        this.f24932G0 = Zh.d.d(context, C3113a.c.squeezeContentByIme, false);
        this.f24933H0 = Zh.d.d(context, C3113a.c.layoutStable, false);
        this.f24951f0 = getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_floating_window_top_offset);
    }

    public static boolean c(@Nullable View view, Rect rect, boolean z4, boolean z7) {
        boolean z10 = false;
        if (view == null) {
            return false;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        int i10 = layoutParams.leftMargin;
        int i11 = rect.left;
        if (i10 != i11) {
            layoutParams.leftMargin = i11;
            z10 = true;
        }
        if (z4) {
            int i12 = layoutParams.topMargin;
            int i13 = rect.top;
            if (i12 != i13) {
                layoutParams.topMargin = i13;
                z10 = true;
            }
        }
        int i14 = layoutParams.rightMargin;
        int i15 = rect.right;
        if (i14 != i15) {
            layoutParams.rightMargin = i15;
            z10 = true;
        }
        if (z7) {
            int i16 = layoutParams.bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                layoutParams.bottomMargin = i17;
                return true;
            }
        }
        return z10;
    }

    public static void e(ViewGroup viewGroup, boolean z4) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            KeyEvent.Callback childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof miuix.view.l) {
                ((miuix.view.l) childAt).a();
            }
            if (childAt instanceof ViewGroup) {
                e((ViewGroup) childAt, z4);
            }
        }
    }

    @RequiresApi(api = 28)
    private Insets getDisplayCoutInsets() {
        DisplayCutout cutout;
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(this);
        if (rootWindowInsets == null) {
            return null;
        }
        DisplayCutoutCompat displayCutout = rootWindowInsets.getDisplayCutout();
        if (displayCutout != null) {
            return Insets.of(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
        }
        Context context = ((ViewGroup) getRootView()).getChildAt(0).getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (cutout = activity.getWindowManager().getDefaultDisplay().getCutout()) == null) {
            return null;
        }
        return Insets.of(cutout.getSafeInsetLeft(), cutout.getSafeInsetTop(), cutout.getSafeInsetRight(), cutout.getSafeInsetBottom());
    }

    public final void a(Gh.a aVar) {
        if (this.f24930E0 == null) {
            this.f24930E0 = new CopyOnWriteArrayList();
        }
        if (this.f24930E0.contains(aVar)) {
            return;
        }
        this.f24930E0.add(aVar);
        aVar.F1(this.f24977s0);
    }

    public final void b(int i10) {
        if (this.f24953g0 == null) {
            this.f24953g0 = new Rect();
        }
        Rect rect = this.f24953g0;
        Rect rect2 = this.f24980u;
        rect.top = rect2.top;
        rect.bottom = i10;
        rect.right = rect2.right;
        rect.left = rect2.left;
        c(this.f24946c, rect, true, true);
        this.f24946c.requestLayout();
    }

    public final void d(Rect rect, boolean z4) {
        Rect rect2 = this.f24944a0;
        if (rect2.equals(rect)) {
            return;
        }
        rect2.set(rect);
        i(z4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable drawable;
        if (this.f24970p && (drawable = this.f24972q) != null) {
            drawable.setBounds(0, 0, getRight() - getLeft(), this.f24976s.top);
            drawable.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        miuix.appcompat.internal.view.menu.action.a aVar;
        miuix.appcompat.internal.view.menu.action.a aVar2;
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            if (this.f24956i != null) {
                ActionBarContextView actionBarContextView = this.f24952g;
                if (actionBarContextView != null && (aVar2 = actionBarContextView.f25228h) != null && aVar2.n(false)) {
                    return true;
                }
                this.f24956i.finish();
                this.f24956i = null;
                return true;
            }
            ActionBarView actionBarView = this.f24943a;
            if (actionBarView != null && (aVar = actionBarView.f25228h) != null && aVar.n(false)) {
                return true;
            }
        }
        return false;
    }

    public final View f(View view) {
        HashSet<View> hashSet = this.d;
        return (hashSet.isEmpty() || !hashSet.contains(view)) ? this.f24946c : view;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean fitSystemWindows(Rect rect) {
        Activity activity;
        boolean z4;
        int i10;
        boolean zC;
        boolean zC2;
        Insets insets;
        Insets insets2;
        boolean z7 = this.f24933H0;
        e(this, z7);
        boolean zG = g();
        boolean zH = h();
        this.f24973q0 = 0;
        Rect rect2 = this.f24947c0;
        rect2.set(rect);
        Rect rect3 = this.f24945b0;
        rect3.set(rect);
        Rect rect4 = this.f24983w;
        rect4.set(rect);
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(this);
        boolean z10 = this.f24932G0;
        if (rootWindowInsets != null) {
            if (z7) {
                insets = rootWindowInsets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars());
                insets2 = rootWindowInsets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            } else {
                insets = rootWindowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
                insets2 = rootWindowInsets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            }
            this.f24973q0 = insets.bottom;
            int i11 = rootWindowInsets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
            this.f24971p0 = i11;
            rect3.left = insets2.left;
            rect3.right = insets2.right;
            rect3.bottom = this.f24973q0;
            if (z10 && i11 > 0) {
                rect3.bottom = 0;
            }
        }
        if (!zG) {
            rect3.bottom = 0;
            if (rootWindowInsets != null) {
                if ((z7 ? rootWindowInsets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.captionBar() | WindowInsetsCompat.Type.navigationBars()) : rootWindowInsets.getInsets(WindowInsetsCompat.Type.captionBar() | WindowInsetsCompat.Type.navigationBars())).left > 0) {
                    rect3.left = 0;
                }
            }
            if (rootWindowInsets != null) {
                if ((z7 ? rootWindowInsets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.captionBar() | WindowInsetsCompat.Type.navigationBars()) : rootWindowInsets.getInsets(WindowInsetsCompat.Type.captionBar() | WindowInsetsCompat.Type.navigationBars())).right > 0) {
                    rect3.right = 0;
                }
            }
        }
        boolean z11 = this.f24949e0;
        Rect rect5 = this.f24976s;
        if (z11) {
            rect4.top = this.f24951f0;
            rect4.left = 0;
            rect4.right = 0;
            rect3.top = rect5.top;
            rect3.bottom = 0;
            rect3.left = 0;
            rect3.right = 0;
        }
        Context context = getContext();
        boolean z12 = true;
        if (Ih.k.o(context)) {
            z4 = true;
        } else {
            Context baseContext = context;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (baseContext instanceof Activity) {
                    activity = (Activity) baseContext;
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            if (activity != null) {
                Window window = activity.getWindow();
                if (window == null) {
                    z4 = false;
                } else {
                    int i12 = window.getAttributes().layoutInDisplayCutoutMode;
                    z4 = i12 == 1;
                    if (Build.VERSION.SDK_INT >= 30) {
                        if (z4 || i12 == 3) {
                        }
                    }
                }
            } else {
                int i13 = Zh.d.i(R.attr.windowLayoutInDisplayCutoutMode, context, 0);
                z4 = i13 == 1;
                if (Build.VERSION.SDK_INT >= 30) {
                    if (z4 || i13 == 3) {
                    }
                }
            }
        }
        if (z4) {
            rect4.left = 0;
            rect4.right = 0;
            Insets displayCoutInsets = getDisplayCoutInsets();
            if (displayCoutInsets != null && displayCoutInsets.left > 0) {
                rect3.left = 0;
            }
            if (displayCoutInsets != null && displayCoutInsets.right > 0) {
                rect3.right = 0;
            }
        }
        if (this.f24964m) {
            m();
        } else {
            Rect rect6 = this.f24942W;
            rect6.set(0, 0, 0, 0);
            int iMax = Math.max(Math.max(getBottomInset(), this.f24986x0), this.f24988y0);
            if (!g() || iMax >= (i10 = rect3.bottom)) {
                rect6.bottom = iMax;
            } else {
                rect6.bottom = i10;
            }
            int i14 = rect6.left;
            int i15 = rect3.left;
            if (i14 < i15) {
                rect6.left = i15;
            }
            int i16 = rect6.right;
            int i17 = rect3.right;
            if (i16 < i17) {
                rect6.right = i17;
            }
        }
        boolean z13 = this.f24966n;
        if (!z13 && (!zG || rect4.bottom != this.f24973q0)) {
            rect4.bottom = 0;
        }
        miuix.view.k kVar = this.f24936K0;
        if (kVar != null) {
            if (kVar.b) {
                rect4.left = 0;
                rect3.left = 0;
            }
            if (kVar.f26638c) {
                rect4.right = 0;
                rect3.right = 0;
            }
        }
        int i18 = this.f24971p0;
        rect5.set(rect4);
        if ((!z13 || zH) && !this.f24970p) {
            rect5.top = 0;
        }
        if (this.f24969o0 || zG) {
            rect5.bottom = 0;
        } else {
            int i19 = rect5.bottom;
            if (i19 != 0) {
                int i20 = i19 - i18;
                rect5.bottom = i20;
                if (i20 < 0) {
                    rect5.bottom = 0;
                }
            }
        }
        if (z10 && i18 > 0) {
            rect5.bottom = rect2.bottom;
        }
        ActionBarContainer actionBarContainer = this.b;
        if (actionBarContainer != null) {
            if (zH) {
                actionBarContainer.setPendingInsets(rect4);
            }
            ActionMode actionMode = this.f24956i;
            if (actionMode instanceof yh.g) {
                ((yh.g) actionMode).f(rect4);
            }
            zC = c(this.b, rect3, this.f24966n && !zH, false);
        } else {
            zC = false;
        }
        ActionBarContextView actionBarContextView = this.f24952g;
        if (actionBarContextView != null) {
            actionBarContextView.setPendingInset(rect3);
        }
        ActionBarContainer actionBarContainer2 = this.f24950f;
        if (actionBarContainer2 != null) {
            actionBarContainer2.setPendingInsets(rect3);
            this.f24941V.set(rect4);
            Rect rect7 = new Rect();
            rect7.set(rect5);
            if (this.f24969o0) {
                rect7.bottom = 0;
            }
            if (z10) {
                Rect rect8 = new Rect(rect3);
                rect8.bottom = rect5.bottom;
                zC2 = c(this.f24950f, rect8, false, true);
            } else {
                zC2 = c(this.f24950f, rect3, false, false);
            }
            zC |= zC2;
        }
        ActionBarView actionBarView = this.f24943a;
        if (actionBarView != null) {
            actionBarView.setPendingInset(rect3);
        }
        Rect rect9 = this.f24978t;
        if (rect9.equals(rect5)) {
            z12 = zC;
        } else {
            rect9.set(rect5);
        }
        if (z12) {
            requestLayout();
        }
        return super.fitSystemWindows(rect);
    }

    public final boolean g() {
        miuix.view.k kVar;
        return Ih.k.k(this) || ((kVar = this.f24936K0) != null && kVar.f26637a);
    }

    public ActionBar getActionBar() {
        return this.e;
    }

    public ActionBarView getActionBarView() {
        return this.f24943a;
    }

    public Rect getBaseInnerInsets() {
        return this.f24983w;
    }

    public int getBottomInset() {
        ActionBarContainer actionBarContainer = this.f24950f;
        if (actionBarContainer != null) {
            return actionBarContainer.getInsetHeight();
        }
        return 0;
    }

    public int getBottomMenuCustomViewTranslationY() {
        ActionBarView actionBarView = this.f24943a;
        if (actionBarView != null) {
            return actionBarView.getBottomMenuCustomViewOffset();
        }
        return 0;
    }

    public int getBottomMenuMode() {
        return this.f24926A0;
    }

    public Window.Callback getCallback() {
        return this.f24958j;
    }

    public Rect getContentInset() {
        return this.f24942W;
    }

    public View getContentMask() {
        return this.f24954h;
    }

    public View getContentView() {
        return this.f24946c;
    }

    public int getDeviceType() {
        return this.f24927B0;
    }

    @Nullable
    public Gh.b getExtraPaddingPolicy() {
        return this.f24975r0;
    }

    public Rect getInnerInsets() {
        return this.f24987y;
    }

    public final boolean h() {
        if (Ih.k.o(getContext())) {
            return true;
        }
        int windowSystemUiVisibility = getWindowSystemUiVisibility();
        boolean z4 = (windowSystemUiVisibility & 256) != 0;
        boolean z7 = (windowSystemUiVisibility & 1024) != 0;
        boolean z10 = this.f24974r != 0;
        return this.f24967n0 ? z7 || z10 : (z4 && z7) || z10;
    }

    public final void i(boolean z4) {
        boolean z7 = this.f24964m;
        if (z7 || z4) {
            ActionBar actionBar = this.e;
            Rect rect = this.f24944a0;
            if (actionBar != null && z7) {
                ActionBarImpl actionBarImpl = (ActionBarImpl) actionBar;
                actionBarImpl.f24862O = rect;
                int i10 = rect.top;
                int i11 = i10 - actionBarImpl.f24863P;
                actionBarImpl.f24863P = i10;
                Iterator<Kh.a> it = actionBarImpl.f24884r.iterator();
                while (it.hasNext()) {
                    it.next().m(rect);
                }
                HashMap<View, Integer> map = actionBarImpl.f24883q;
                for (View view : map.keySet()) {
                    Integer num = map.get(view);
                    if (num != null && i11 != 0) {
                        if (num.equals(-1)) {
                            num = 0;
                        } else if (num.intValue() == 0) {
                        }
                        int iMax = Math.max(0, num.intValue() + i11);
                        map.put(view, Integer.valueOf(iMax));
                        actionBarImpl.u(iMax, view);
                    }
                }
            }
            v vVar = this.f24929D0;
            if (vVar != null) {
                vVar.m(rect);
            }
        }
    }

    public final void j(boolean z4) {
        if (this.f24949e0 != (this.f24967n0 && z4)) {
            this.f24969o0 = z4;
            this.f24949e0 = z4;
            if (z4) {
                this.f24951f0 = getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_floating_window_top_offset);
            }
            boolean z7 = this.f24949e0;
            C3196a c3196a = this.f24965m0;
            if (c3196a.b) {
                c3196a.f27765c = z7;
            }
            ActionBar actionBar = this.e;
            if (actionBar != null) {
                ActionBarImpl actionBarImpl = (ActionBarImpl) actionBar;
                actionBarImpl.f24872f.setIsMiuixFloating(z7);
                SearchActionModeView searchActionModeView = actionBarImpl.f24854F;
                if (searchActionModeView != null) {
                    searchActionModeView.f25161n0 = Integer.MAX_VALUE;
                }
            }
            requestFitSystemWindows();
            requestLayout();
        }
    }

    public final void k(int i10, int i11) {
        int i12;
        int[] iArr = this.f24948d0;
        iArr[i11] = i10;
        int iMax = Math.max(iArr[0], iArr[1]);
        if (!this.f24964m) {
            b(iMax);
            return;
        }
        if (g() && iMax <= (i12 = this.f24945b0.bottom)) {
            iMax = i12;
        }
        int iMax2 = Math.max(Math.max(iMax, this.f24988y0), this.f24986x0);
        Rect rect = this.f24942W;
        rect.bottom = iMax2;
        d(rect, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        int i10 = this.f24989z0;
        float f10 = getContext().getResources().getDisplayMetrics().density;
        int i11 = this.f24927B0;
        if (i10 == 0) {
            i10 = (i11 != 2 || ((int) ((((float) getMeasuredWidth()) * 1.0f) / f10)) <= 410 || ((int) ((((float) Ih.a.e(getContext()).x) * 1.0f) / f10)) <= 640) ? 2 : 3;
        } else if (i10 == 1) {
            int i12 = (int) ((Ih.a.e(getContext()).x * 1.0f) / f10);
            if (i11 != 2 || i12 <= 640) {
            }
        }
        if (i10 != this.f24926A0) {
            this.f24926A0 = i10;
            ActionBarContextView actionBarContextView = this.f24952g;
            if (actionBarContextView != null) {
                actionBarContextView.setBottomMenuMode(i10);
                this.f24952g.m();
            }
            ActionBarView actionBarView = this.f24943a;
            if (actionBarView != null) {
                actionBarView.setBottomMenuMode(this.f24926A0);
                this.f24943a.m();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v19, types: [android.view.ViewGroup, miuix.appcompat.internal.app.widget.k] */
    public final void m() {
        int iMax;
        int i10;
        int i11;
        ActionBarContainer actionBarContainer;
        int collapsedHeight;
        ?? r42;
        Rect rect = this.f24942W;
        Rect rect2 = this.f24945b0;
        rect.set(rect2);
        if (this.e == null || (actionBarContainer = this.b) == null || actionBarContainer.getVisibility() == 8 || this.b.getMeasuredHeight() <= 0) {
            iMax = 0;
        } else {
            ActionBarImpl actionBarImpl = (ActionBarImpl) this.e;
            if (actionBarImpl.f24870a == null || (r42 = actionBarImpl.f24882p) == 0) {
                ActionBarView actionBarView = actionBarImpl.f24873g;
                collapsedHeight = actionBarView.f25060h1 ? 0 : actionBarView.getCollapsedHeight();
            } else {
                collapsedHeight = r42.getViewHeight();
            }
            iMax = Math.max(0, (int) (this.b.getTranslationY() + collapsedHeight + (this.f24938M0 ? rect2.top : 0) + (this.f24949e0 ? this.f24951f0 : 0)));
        }
        int iMax2 = Math.max(Math.max(Math.max(getBottomInset(), this.f24986x0), this.f24988y0), this.f24931F0.bottom);
        if (!h() || iMax >= (i11 = rect2.top)) {
            rect.top = iMax;
        } else {
            rect.top = i11;
        }
        if (!g() || iMax2 >= (i10 = rect2.bottom)) {
            rect.bottom = iMax2;
        } else {
            rect.bottom = i10;
        }
        int i12 = rect.left;
        int i13 = rect2.left;
        if (i12 < i13) {
            rect.left = i13;
        }
        int i14 = rect.right;
        int i15 = rect2.right;
        if (i14 < i15) {
            rect.right = i15;
        }
        d(rect, false);
    }

    public final void n(@NonNull Context context, @NonNull Gh.b bVar, int i10, int i11) {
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
        bVar.b(point2.x, point2.y, i12, i11, f10, this.f24949e0);
        int iA = bVar.f3199a ? (int) (bVar.a() * f10) : 0;
        if (iA != this.f24977s0) {
            this.f24977s0 = iA;
            this.f24984w0 = true;
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        return (windowInsetsOnApplyWindowInsets.isConsumed() || !this.f24966n) ? windowInsetsOnApplyWindowInsets : windowInsets.consumeDisplayCutout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        requestFitSystemWindows();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Bh.c cVar;
        Bh.f fVar;
        super.onConfigurationChanged(configuration);
        Context context = getContext();
        M2.j("->processActionBarOverlayLayout ConfigurationChanged newConfig.densityDpi " + configuration.densityDpi);
        miuix.autodensity.e.c().g(context, configuration);
        AutoDensityConfig.updateDensity(context);
        this.f24965m0.b();
        post(new H1(this, 21));
        Bh.a aVar = this.f24955h0;
        if (aVar != null) {
            Bh.c cVar2 = aVar.f1279y;
            if (!(cVar2 == null ? false : cVar2.f1282c.d.isShowing()) || (cVar = this.f24955h0.f1279y) == null || (fVar = cVar.f1282c) == null) {
                return;
            }
            fVar.d.update();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setContentInsetStateCallback(null);
        CopyOnWriteArrayList copyOnWriteArrayList = this.f24930E0;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (this.f24946c == null) {
            this.f24946c = findViewById(R.id.content);
            ActionBarContainer actionBarContainer = (ActionBarContainer) findViewById(C3113a.h.action_bar_container);
            this.b = actionBarContainer;
            boolean z4 = false;
            boolean z7 = this.f24967n0;
            if (z7 && this.f24969o0 && actionBarContainer != null && !Zh.d.d(getContext(), C3113a.c.windowActionBar, false)) {
                this.b.setVisibility(8);
                this.b = null;
            }
            ActionBarContainer actionBarContainer2 = this.b;
            if (actionBarContainer2 != null) {
                actionBarContainer2.setOverlayMode(this.f24964m);
                ActionBarView actionBarView = (ActionBarView) this.b.findViewById(C3113a.h.action_bar);
                this.f24943a = actionBarView;
                actionBarView.setBottomMenuMode(this.f24926A0);
                if (z7 && this.f24969o0) {
                    z4 = true;
                }
                this.f24949e0 = z4;
                if (z4) {
                    this.f24951f0 = getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_floating_window_top_offset);
                }
                this.b.setMiuixFloatingOnInit(this.f24949e0);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        super.onLayout(z4, i10, i11, i12, i13);
        if (this.f24964m) {
            m();
        }
        Gh.b bVar = this.f24975r0;
        boolean z7 = false;
        boolean z10 = true;
        if (bVar != null && bVar.f3199a) {
            if (this.f24984w0 && this.f24930E0 != null) {
                this.f24984w0 = false;
                for (int i16 = 0; i16 < this.f24930E0.size(); i16++) {
                    ((Gh.a) this.f24930E0.get(i16)).P5(this.f24977s0);
                }
            }
            if (this.f24982v0) {
                Gh.b bVar2 = this.f24975r0;
                View view = this.f24946c;
                if (bVar2.f3199a) {
                    int left = view.getLeft();
                    int top = view.getTop();
                    int right = view.getRight();
                    int bottom = view.getBottom();
                    int iA = (int) (bVar2.a() * (view.getResources().getConfiguration().densityDpi / 160.0f));
                    if (view.getLayoutDirection() == 1) {
                        i14 = left - iA;
                        i15 = right - iA;
                    } else {
                        i14 = left + iA;
                        i15 = right + iA;
                    }
                    view.layout(i14, top, i15, bottom);
                }
            }
        }
        ActionBar actionBar = this.e;
        if (actionBar != null && !this.f24962l) {
            ((ActionBarImpl) actionBar).F();
        }
        Context context = getContext();
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(this);
        if (rootWindowInsets != null) {
            Insets insetsIgnoringVisibility = this.f24933H0 ? rootWindowInsets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()) : rootWindowInsets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            int i17 = Ih.a.b(context).x;
            if (i17 != -1) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i18 = iArr[0];
                int width = i17 - (getWidth() + i18);
                boolean z11 = i18 >= insetsIgnoringVisibility.left;
                boolean z12 = width >= insetsIgnoringVisibility.right;
                boolean zK = Ih.k.k(this);
                if (this.f24937L0 == null) {
                    this.f24937L0 = new miuix.view.k();
                }
                miuix.view.k kVar = this.f24937L0;
                kVar.getClass();
                if (kVar.f26637a != zK) {
                    kVar.f26637a = zK;
                }
                if (kVar.b != z11) {
                    kVar.b = z11;
                }
                if (kVar.f26638c != z12) {
                    kVar.f26638c = z12;
                }
                if (this.f24936K0 == null) {
                    this.f24936K0 = new miuix.view.k();
                }
                miuix.view.k kVar2 = this.f24936K0;
                kVar2.getClass();
                boolean z13 = kVar2.f26637a;
                boolean z14 = kVar.f26637a;
                if (z13 != z14) {
                    kVar2.f26637a = z14;
                    z7 = true;
                }
                boolean z15 = kVar2.b;
                boolean z16 = kVar.b;
                if (z15 != z16) {
                    kVar2.b = z16;
                    z7 = true;
                }
                boolean z17 = kVar2.f26638c;
                boolean z18 = kVar.f26638c;
                if (z17 != z18) {
                    kVar2.f26638c = z18;
                } else {
                    z10 = z7;
                }
                if (z10) {
                    requestApplyInsets();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01f9  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i10, int i11) {
        int i12;
        int iMakeMeasureSpec;
        C3196a c3196a = this.f24965m0;
        boolean z4 = c3196a.b;
        int iA = c3196a.a(i10, true, (z4 && c3196a.f27765c) ? c3196a.e : null, (z4 && c3196a.f27765c) ? c3196a.f27767g : null, (z4 && c3196a.f27765c) ? c3196a.f27769i : null, (z4 && c3196a.f27765c) ? c3196a.f27770j : null);
        boolean z7 = c3196a.b;
        int iA2 = c3196a.a(i11, false, (z7 && c3196a.f27765c) ? c3196a.f27768h : null, (z7 && c3196a.f27765c) ? c3196a.f27766f : null, (z7 && c3196a.f27765c) ? c3196a.f27771k : null, (z7 && c3196a.f27765c) ? c3196a.f27772l : null);
        View view = this.f24946c;
        View view2 = this.f24954h;
        int iCombineMeasuredStates = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt == view || childAt == view2 || childAt.getVisibility() == 8) {
                iCombineMeasuredStates = iCombineMeasuredStates;
            } else {
                measureChildWithMargins(childAt, iA, 0, iA2, 0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                iMax = Math.max(iMax, childAt.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
                iMax2 = Math.max(iMax2, childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i14 = iCombineMeasuredStates;
        ActionBarContainer actionBarContainer = this.b;
        int measuredHeight = (actionBarContainer == null || actionBarContainer.getVisibility() == 8) ? 0 : this.b.getMeasuredHeight();
        int bottomInset = getBottomInset();
        ActionBarView actionBarView = this.f24943a;
        int i15 = (actionBarView == null || !actionBarView.f25230j) ? 0 : bottomInset;
        Rect rect = this.f24983w;
        Rect rect2 = this.f24987y;
        rect2.set(rect);
        Rect rect3 = this.f24980u;
        Rect rect4 = this.f24976s;
        rect3.set(rect4);
        boolean zG = g();
        boolean zH = h();
        if (zH && measuredHeight > 0) {
            rect3.top = 0;
        }
        if (this.f24964m) {
            if (!zH) {
                rect2.top += measuredHeight;
            } else if (measuredHeight > 0) {
                rect2.top = measuredHeight;
            }
            rect2.bottom += i15;
        } else {
            rect3.top += measuredHeight;
            rect3.bottom += i15;
        }
        if ((!this.f24967n0 || !this.f24969o0) && zG) {
            if (getResources().getConfiguration().orientation == 2) {
                i12 = 0;
                rect3.right = 0;
                rect3.left = 0;
            } else {
                i12 = 0;
            }
            if (bottomInset == 0 && (!this.f24932G0 || this.f24971p0 <= 0)) {
                rect3.bottom = i12;
            }
        }
        if (!this.f24963l0) {
            c(view, this.f24980u, true, true);
            this.f24953g0 = null;
        }
        if (!this.f24964m) {
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
        Rect rect5 = this.f24985x;
        if (!rect5.equals(rect2) || this.f24968o) {
            rect5.set(rect2);
            this.f24968o = false;
        }
        if (h() && this.f24970p) {
            Drawable drawable = this.f24972q;
            if (drawable != null) {
                drawable.setBounds(0, 0, getRight() - getLeft(), rect4.top);
            } else {
                ViewGroup viewGroup = (ViewGroup) findViewById(R.id.content);
                if (viewGroup != null && viewGroup.getChildCount() == 1) {
                    View childAt2 = viewGroup.getChildAt(0);
                    childAt2.setPadding(childAt2.getPaddingLeft(), 0, childAt2.getPaddingRight(), childAt2.getPaddingBottom());
                }
            }
        }
        Gh.b bVar = this.f24975r0;
        if (bVar == null || !bVar.f3199a) {
            iMakeMeasureSpec = iA;
        } else {
            int size = View.MeasureSpec.getSize(iA);
            n(getContext(), this.f24975r0, size, View.MeasureSpec.getSize(iA2));
            if (this.f24982v0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - (this.f24977s0 * 2), View.MeasureSpec.getMode(iA));
            }
        }
        measureChildWithMargins(view, iMakeMeasureSpec, 0, iA2, 0);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view.getLayoutParams();
        int iMax3 = Math.max(iMax, view.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
        int iMax4 = Math.max(iMax2, view.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(i14, view.getMeasuredState());
        if (view2 != null && view2.getVisibility() == 0) {
            c(view2, this.f24941V, false, true);
            measureChildWithMargins(view2, iA, 0, iA2, 0);
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), iA, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), iA2, iCombineMeasuredStates2 << 16));
        post(new RunnableC0621s0(this, 28));
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        int i13;
        ActionBar actionBar;
        int i14;
        int i15;
        Scroller scroller = this.f24935J0;
        if (!scroller.isFinished()) {
            scroller.forceFinished(true);
        }
        removeCallbacks(this.f24940O0);
        View viewF = f(view);
        if (viewF == null) {
            return;
        }
        int[] iArr2 = this.f24939N0;
        int iIntValue = 0;
        iArr2[1] = 0;
        ActionBarContainer actionBarContainer = this.b;
        if (actionBarContainer != null && !this.f24962l) {
            ActionBarContextView actionBarContextView = actionBarContainer.f24768f;
            boolean z4 = actionBarContainer.f24778m;
            if (actionBarContextView != null && actionBarContextView.getVisibility() == 0) {
                ActionBarContextView actionBarContextView2 = actionBarContainer.f24768f;
                if (actionBarContextView2.f25242w) {
                    int height = actionBarContextView2.getHeight();
                    if (i11 > 0 && height > (i15 = actionBarContextView2.f24807L0)) {
                        int i16 = height - i11;
                        int i17 = actionBarContextView2.f24806K0;
                        if (i16 >= i15) {
                            actionBarContextView2.f24806K0 = i17 - i11;
                        } else {
                            actionBarContextView2.f24806K0 = 0;
                        }
                        iArr[1] = iArr[1] + i11;
                        if (actionBarContextView2.f24806K0 != i17) {
                            if (actionBarContextView2.f25238r != 2) {
                                Scroller scroller2 = actionBarContextView2.f24814S0;
                                if (!scroller2.isFinished()) {
                                    scroller2.forceFinished(true);
                                }
                                actionBarContextView2.setExpandState(2);
                            }
                            iArr2[1] = i11;
                            actionBarContextView2.requestLayout();
                        }
                    }
                }
            } else if (!z4 && actionBarContainer.getVisibility() != 8) {
                ActionBarView actionBarView = actionBarContainer.f24764c;
                if (actionBarView.y()) {
                    int height2 = actionBarView.getHeight();
                    if (i11 > 0 && height2 > (i14 = actionBarView.f25024N1)) {
                        int i18 = height2 - i11;
                        int i19 = actionBarView.f25022M1;
                        if (i18 >= i14) {
                            actionBarView.f25022M1 = i19 - i11;
                        } else {
                            actionBarView.f25022M1 = 0;
                        }
                        iArr[1] = iArr[1] + i11;
                        if (actionBarView.f25022M1 != i19) {
                            Scroller scroller3 = actionBarView.f25040V1;
                            if (!scroller3.isFinished()) {
                                scroller3.forceFinished(true);
                                actionBarView.removeCallbacks(actionBarView.f25050a2);
                            }
                            if (actionBarView.f25238r != 2) {
                                actionBarView.setExpandState(2);
                            }
                            iArr2[1] = i11;
                            actionBarView.requestLayout();
                        }
                    }
                }
            }
            if (actionBarContainer.f24762a0 && i11 > 0 && i11 - iArr[1] > 0) {
                if (!z4 && actionBarContainer.getVisibility() == 8) {
                    actionBarContainer.setActionBarBlurByNestedScrolled(true);
                    actionBarContainer.f24764c.setExpandState(0);
                    miuix.appcompat.internal.app.widget.e eVar = actionBarContainer.f24771g0;
                    if (eVar != null) {
                        ((m2) eVar).a(0, actionBarContainer.f24767e0);
                    }
                }
                if (!actionBarContainer.isLayoutRequested()) {
                    actionBarContainer.setActionBarBlurByNestedScrolled(true);
                }
            }
        }
        if (i11 > 0 && (i13 = i11 - iArr[1]) > 0 && (actionBar = this.e) != null && (actionBar instanceof ActionBarImpl)) {
            ActionBarImpl actionBarImpl = (ActionBarImpl) actionBar;
            int iIntValue2 = actionBarImpl.f24883q.containsKey(view) ? actionBarImpl.w(view).intValue() : -1;
            if (iIntValue2 != -1) {
                int i20 = iIntValue2 - i13;
                ActionBarImpl actionBarImpl2 = (ActionBarImpl) this.e;
                int iMax = Math.max(0, i20);
                HashMap<View, Integer> map = actionBarImpl2.f24883q;
                if (map.containsKey(view)) {
                    Integer numW = actionBarImpl2.w(view);
                    if (numW.intValue() > iMax) {
                        map.put(view, Integer.valueOf(iMax));
                        actionBarImpl2.u(iMax, view);
                        iIntValue = numW.intValue() - iMax;
                    }
                }
                iArr[1] = iArr[1] + iIntValue;
            }
        }
        if (!this.f24964m || this.f24928C0) {
            viewF.offsetTopAndBottom(-iArr2[1]);
            return;
        }
        v vVar = this.f24929D0;
        if (vVar != null) {
            vVar.Ph();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        int i15;
        int i16;
        ActionBar actionBar;
        View viewF = f(view);
        if (viewF == null) {
            return;
        }
        if (i13 >= 0 || (i16 = i13 - iArr[1]) > 0 || (actionBar = this.e) == null || !(actionBar instanceof ActionBarImpl)) {
            i15 = i13;
        } else {
            ActionBarImpl actionBarImpl = (ActionBarImpl) actionBar;
            HashMap<View, Integer> map = actionBarImpl.f24883q;
            int i17 = 0;
            for (View view2 : map.keySet()) {
                int iIntValue = actionBarImpl.w(view2).intValue();
                int i18 = iIntValue - i16;
                Rect rect = actionBarImpl.f24862O;
                int iMin = Math.min(i18, rect == null ? 0 : rect.top);
                if (iIntValue < iMin) {
                    map.put(view2, Integer.valueOf(iMin));
                    actionBarImpl.u(iMin, view2);
                    if (view == view2) {
                        i17 = iIntValue - iMin;
                    }
                }
            }
            i15 = i13 - i17;
            iArr[1] = iArr[1] + i17;
        }
        int[] iArr2 = this.f24939N0;
        iArr2[1] = 0;
        ActionBarContainer actionBarContainer = this.b;
        if (actionBarContainer != null && !this.f24962l) {
            int i19 = iArr[1];
            ActionBarContextView actionBarContextView = actionBarContainer.f24768f;
            boolean z4 = actionBarContainer.f24778m;
            if (actionBarContextView != null && actionBarContextView.getVisibility() == 0) {
                ActionBarContextView actionBarContextView2 = actionBarContainer.f24768f;
                if (actionBarContextView2.f25242w) {
                    int measuredHeight = actionBarContextView2.f24805J0.getMeasuredHeight();
                    int i20 = actionBarContextView2.f24807L0 + measuredHeight;
                    int height = actionBarContextView2.getHeight();
                    if (i15 < 0 && height < i20) {
                        int i21 = actionBarContextView2.f24806K0;
                        if (height - i15 <= i20) {
                            actionBarContextView2.f24806K0 = i21 - i15;
                            iArr[1] = iArr[1] + i15;
                        } else {
                            actionBarContextView2.f24806K0 = measuredHeight;
                            iArr[1] = iArr[1] + (-(i20 - height));
                        }
                        if (actionBarContextView2.f24806K0 != i21) {
                            if (actionBarContextView2.f25238r != 2) {
                                Scroller scroller = actionBarContextView2.f24814S0;
                                if (!scroller.isFinished()) {
                                    scroller.forceFinished(true);
                                }
                                actionBarContextView2.setExpandState(2);
                            }
                            iArr2[1] = i15;
                            actionBarContextView2.requestLayout();
                        }
                    }
                }
            } else if (!z4 && actionBarContainer.getVisibility() != 8) {
                ActionBarView actionBarView = actionBarContainer.f24764c;
                if (actionBarView.y()) {
                    int measuredHeight2 = actionBarView.f25091y0.getMeasuredHeight() + actionBarView.f25030Q1;
                    if (!actionBarView.F() && (actionBarView.f25059h0 & 16) != 0 && actionBarView.f25017K0 != null) {
                        measuredHeight2 = 0;
                    }
                    int i22 = (actionBarView.f25024N1 - actionBarView.f25028P1) + measuredHeight2;
                    int height2 = actionBarView.getHeight();
                    if (i15 < 0 && height2 < i22) {
                        int i23 = actionBarView.f25022M1;
                        if (height2 - i15 <= i22) {
                            actionBarView.f25022M1 = i23 - i15;
                            iArr[1] = iArr[1] + i15;
                        } else {
                            actionBarView.f25022M1 = measuredHeight2;
                            iArr[1] = iArr[1] + (-(i22 - height2));
                        }
                        if (actionBarView.f25022M1 != i23) {
                            Scroller scroller2 = actionBarView.f25040V1;
                            if (!scroller2.isFinished()) {
                                scroller2.forceFinished(true);
                                actionBarView.removeCallbacks(actionBarView.f25050a2);
                            }
                            if (actionBarView.f25238r != 2) {
                                actionBarView.setExpandState(2);
                            }
                            iArr2[1] = i15;
                            actionBarView.requestLayout();
                        }
                    }
                }
            }
            int i24 = iArr[1] - i19;
            if (actionBarContainer.f24762a0 && i15 < 0 && i24 <= 0) {
                actionBarContainer.setActionBarBlurByNestedScrolled(false);
                if (!z4 && actionBarContainer.getVisibility() == 8) {
                    actionBarContainer.f24764c.setExpandState(1);
                    miuix.appcompat.internal.app.widget.e eVar = actionBarContainer.f24771g0;
                    if (eVar != null) {
                        int i25 = actionBarContainer.f24767e0;
                        ((m2) eVar).a(i25, i25);
                    }
                }
            }
        }
        if (!this.f24964m || this.f24928C0) {
            viewF.offsetTopAndBottom(-iArr2[1]);
            return;
        }
        v vVar = this.f24929D0;
        if (vVar != null) {
            vVar.Ph();
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10, int i11) {
        ActionBarContainer actionBarContainer;
        Scroller scroller = this.f24935J0;
        if (!scroller.isFinished()) {
            scroller.forceFinished(true);
        }
        if (f(view2) == null || (actionBarContainer = this.b) == null) {
            return;
        }
        ActionBarContextView actionBarContextView = actionBarContainer.f24768f;
        if (actionBarContextView == null || actionBarContextView.getVisibility() != 0) {
            if (actionBarContainer.f24778m || actionBarContainer.getVisibility() == 8) {
                return;
            }
            ActionBarView actionBarView = actionBarContainer.f24764c;
            if (actionBarView.y()) {
                if (i11 == 0) {
                    actionBarView.f25036T1 = true;
                } else {
                    actionBarView.f25038U1 = true;
                }
                Scroller scroller2 = actionBarView.f25040V1;
                if (!scroller2.isFinished()) {
                    scroller2.forceFinished(true);
                }
                actionBarView.setExpandState(2);
                return;
            }
            return;
        }
        ActionBarContextView actionBarContextView2 = actionBarContainer.f24768f;
        if (actionBarContextView2.f25242w) {
            if (i11 == 0) {
                actionBarContextView2.f24812Q0 = true;
            } else {
                actionBarContextView2.f24813R0 = true;
            }
            Scroller scroller3 = actionBarContextView2.f24814S0;
            if (!scroller3.isFinished()) {
                scroller3.forceFinished(true);
                ActionBarContextView.d dVar = actionBarContextView2.f24815T0;
                if (dVar != null) {
                    actionBarContextView2.removeCallbacks(dVar);
                }
            }
            actionBarContextView2.setExpandState(2);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10, int i11) {
        ActionBarContainer actionBarContainer;
        if (!this.f24934I0) {
            return false;
        }
        Scroller scroller = this.f24935J0;
        if (!scroller.isFinished()) {
            scroller.forceFinished(true);
        }
        if (f(view2) == null || (actionBarContainer = this.b) == null) {
            return false;
        }
        ActionBarContextView actionBarContextView = actionBarContainer.f24768f;
        if (actionBarContextView == null || actionBarContextView.getVisibility() != 0) {
            ActionBarView actionBarView = actionBarContainer.f24764c;
            if (actionBarView.f25088w1 != null && actionBarView.f25017K0 == null) {
                return false;
            }
        } else {
            actionBarContainer.f24768f.getClass();
        }
        return true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(@NonNull View view, int i10) {
        ActionBarContainer actionBarContainer;
        boolean z4;
        if (f(view) == null || (actionBarContainer = this.b) == null) {
            return;
        }
        ActionBarContextView actionBarContextView = actionBarContainer.f24768f;
        if (actionBarContextView != null && actionBarContextView.getVisibility() == 0) {
            ActionBarContextView actionBarContextView2 = actionBarContainer.f24768f;
            if (actionBarContextView2.f25242w) {
                int measuredHeight = actionBarContextView2.f24805J0.getMeasuredHeight();
                int height = actionBarContextView2.getHeight();
                if (actionBarContextView2.f24812Q0) {
                    actionBarContextView2.f24812Q0 = false;
                    if (actionBarContextView2.f24813R0) {
                        return;
                    }
                } else if (!actionBarContextView2.f24813R0) {
                    return;
                } else {
                    actionBarContextView2.f24813R0 = false;
                }
                int i11 = actionBarContextView2.f24806K0;
                if (i11 == 0) {
                    actionBarContextView2.setExpandState(0);
                    return;
                }
                if (i11 == measuredHeight) {
                    actionBarContextView2.setExpandState(1);
                    return;
                }
                int i12 = actionBarContextView2.f24807L0;
                int i13 = (measuredHeight / 2) + i12;
                Scroller scroller = actionBarContextView2.f24814S0;
                if (height > i13) {
                    scroller.startScroll(0, height, 0, (i12 + measuredHeight) - height);
                } else {
                    scroller.startScroll(0, height, 0, i12 - height);
                }
                actionBarContextView2.f24797B0.postDelayed(actionBarContextView2.f24798C0, 17L);
                return;
            }
            return;
        }
        if (actionBarContainer.f24778m || actionBarContainer.getVisibility() == 8) {
            return;
        }
        ActionBarView actionBarView = actionBarContainer.f24764c;
        if (actionBarView.f25036T1) {
            actionBarView.f25036T1 = false;
            z4 = !actionBarView.f25038U1;
        } else {
            if (actionBarView.f25038U1) {
                actionBarView.f25038U1 = false;
            }
        }
        if (actionBarView.y()) {
            int measuredHeight2 = actionBarView.f25091y0.getMeasuredHeight();
            int height2 = actionBarView.getHeight();
            if (z4) {
                int i14 = actionBarView.f25022M1;
                if (i14 == 0) {
                    actionBarView.setExpandState(0);
                    return;
                }
                int i15 = actionBarView.f25030Q1 + measuredHeight2;
                if (i14 >= i15) {
                    actionBarView.setExpandState(1);
                    return;
                }
                int i16 = actionBarView.f25024N1;
                int i17 = (i15 / 2) + i16;
                Scroller scroller2 = actionBarView.f25040V1;
                if (height2 > i17) {
                    scroller2.startScroll(0, height2, 0, (i16 + measuredHeight2) - height2);
                } else {
                    scroller2.startScroll(0, height2, 0, i16 - height2);
                }
                actionBarView.postOnAnimation(actionBarView.f25050a2);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (super.onTouchEvent(motionEvent)) {
            return true;
        }
        return this.f24967n0;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestFitSystemWindows() {
        super.requestFitSystemWindows();
        this.f24968o = true;
    }

    public void setActionBar(ActionBar actionBar) {
        this.e = actionBar;
        if (actionBar != null) {
            ActionBarImpl actionBarImpl = (ActionBarImpl) actionBar;
            Gh.b bVar = this.f24975r0;
            if (actionBarImpl.f24853E != bVar) {
                actionBarImpl.f24853E = bVar;
                ActionBarView actionBarView = actionBarImpl.f24873g;
                if (actionBarView != null) {
                    actionBarView.setExtraPaddingPolicy(bVar);
                }
                SearchActionModeView searchActionModeView = actionBarImpl.f24854F;
                if (searchActionModeView != null) {
                    searchActionModeView.setExtraPaddingPolicy(actionBarImpl.f24853E);
                }
            }
        }
    }

    public void setActionBarContextView(ActionBarContextView actionBarContextView) {
        this.f24952g = actionBarContextView;
        if (actionBarContextView != null) {
            actionBarContextView.setActionBarView(this.f24943a);
            this.f24952g.setBottomMenuMode(this.f24926A0);
            this.f24952g.setPendingInset(this.f24945b0);
        }
    }

    public void setAnimating(boolean z4) {
        this.f24963l0 = z4;
    }

    public void setBottomExtraInset(int i10) {
        int i11;
        if (this.f24986x0 != i10) {
            this.f24986x0 = i10;
            int iMax = Math.max(getBottomInset(), this.f24988y0);
            if (g() && iMax <= (i11 = this.f24945b0.bottom)) {
                iMax = i11;
            }
            int iMax2 = Math.max(iMax, this.f24986x0);
            Rect rect = this.f24942W;
            if (rect.bottom != iMax2) {
                rect.bottom = iMax2;
                d(rect, true);
            }
        }
    }

    public void setBottomMenuCustomView(View view) {
        ActionBarView actionBarView = this.f24943a;
        if (actionBarView != null) {
            actionBarView.setBottomMenuCustomView(view);
        }
    }

    public void setBottomMenuCustomViewTranslationYWithPx(int i10) {
        ActionBarView actionBarView = this.f24943a;
        if (actionBarView != null) {
            actionBarView.setBottomMenuCustomViewTranslationYWithPx(i10);
        }
    }

    public void setBottomMenuExtraInset(int i10) {
        this.f24988y0 = i10;
    }

    public void setBottomMenuMode(int i10) {
        if (this.f24989z0 != i10) {
            this.f24989z0 = i10;
            l();
        }
    }

    public void setCallback(Window.Callback callback) {
        this.f24958j = callback;
    }

    public void setContentInsetStateCallback(v vVar) {
        this.f24929D0 = vVar;
    }

    public void setContentMask(View view) {
        this.f24954h = view;
    }

    public void setContentView(View view) {
        this.f24946c = view;
    }

    public void setCorrectNestedScrollMotionEventEnabled(boolean z4) {
        this.f24928C0 = z4;
    }

    public void setExtraHorizontalPaddingEnable(boolean z4) {
        if (this.f24979t0 != z4) {
            this.f24979t0 = z4;
            Gh.b bVar = this.f24975r0;
            if (bVar != null) {
                bVar.f3199a = z4;
                requestLayout();
            }
        }
    }

    public void setExtraHorizontalPaddingInitEnable(boolean z4) {
        if (this.f24981u0 != z4) {
            this.f24981u0 = z4;
        }
    }

    public void setExtraPaddingApplyToContentEnable(boolean z4) {
        if (this.f24982v0 != z4) {
            this.f24982v0 = z4;
            requestLayout();
        }
    }

    public void setExtraPaddingPolicy(Gh.b bVar) {
        if (this.f24975r0 != null || bVar == null) {
            this.f24975r0 = bVar;
            if (bVar != null) {
                bVar.f3199a = this.f24979t0;
            }
        } else {
            this.f24975r0 = bVar;
            bVar.f3199a = this.f24979t0;
            if (this.f24981u0) {
                n(getContext(), this.f24975r0, -1, -1);
                this.f24984w0 = false;
                if (this.f24930E0 != null) {
                    for (int i10 = 0; i10 < this.f24930E0.size(); i10++) {
                        ((Gh.a) this.f24930E0.get(i10)).F1(this.f24977s0);
                    }
                }
            }
        }
        ActionBar actionBar = this.e;
        if (actionBar != null) {
            ActionBarImpl actionBarImpl = (ActionBarImpl) actionBar;
            Gh.b bVar2 = this.f24975r0;
            if (actionBarImpl.f24853E != bVar2) {
                actionBarImpl.f24853E = bVar2;
                ActionBarView actionBarView = actionBarImpl.f24873g;
                if (actionBarView != null) {
                    actionBarView.setExtraPaddingPolicy(bVar2);
                }
                SearchActionModeView searchActionModeView = actionBarImpl.f24854F;
                if (searchActionModeView != null) {
                    searchActionModeView.setExtraPaddingPolicy(actionBarImpl.f24853E);
                }
            }
        }
        requestLayout();
    }

    public void setGroupButtonsPanelBackground(Drawable drawable) {
    }

    public void setGroupButtonsPanelBackgroundColor(int i10) {
    }

    public void setGroupButtonsPanelBackgroundResource(int i10) {
    }

    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.f24960k = lifecycleOwner;
    }

    public void setNestedScrollingParentEnabled(boolean z4) {
        this.f24934I0 = z4;
    }

    public void setOnStatusBarChangeListener(y yVar) {
    }

    public void setOverlayMode(boolean z4) {
        this.f24964m = z4;
        ActionBarContainer actionBarContainer = this.b;
        if (actionBarContainer != null) {
            actionBarContainer.setOverlayMode(z4);
        }
    }

    public void setRootSubDecor(boolean z4) {
        this.f24966n = z4;
    }

    public void setSplitActionBarView(ActionBarContainer actionBarContainer) {
        this.f24950f = actionBarContainer;
        actionBarContainer.setPendingInsets(this.f24945b0);
    }

    public void setTranslucentStatus(int i10) {
        if (this.f24974r != i10) {
            this.f24974r = i10;
            requestFitSystemWindows();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean showContextMenuForChild(View view, float f10, float f11) {
        boolean zShowContextMenuForChild;
        Bh.c cVar;
        Bh.a aVar = this.f24955h0;
        d dVar = this.f24961k0;
        if (aVar == null) {
            Bh.a aVar2 = new Bh.a(getContext());
            this.f24955h0 = aVar2;
            aVar2.e = dVar;
        } else {
            aVar.clear();
        }
        if (view != null) {
            Bh.a aVar3 = this.f24955h0;
            view.getWindowToken();
            aVar3.getClass();
            view.createContextMenu(aVar3);
            if (aVar3.m().size() > 0) {
                EventLog.writeEvent(50001, 1);
                Bh.c cVar2 = new Bh.c();
                cVar2.f1281a = aVar3;
                aVar3.f1279y = cVar2;
                view.getRootView();
                Context context = aVar3.f25417a;
                cVar2.e = context;
                cVar2.d = view;
                Bh.f fVar = new Bh.f(context, view);
                cVar2.f1282c = fVar;
                Context context2 = cVar2.e;
                Bh.d dVar2 = new Bh.d();
                dVar2.f1283a = f10;
                dVar2.b = f11;
                dVar2.f1284c = context2.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_context_menu_window_margin_screen);
                fVar.d.f2001j0.d = dVar2;
                Bh.f fVar2 = cVar2.f1282c;
                Bh.b bVar = new Bh.b(cVar2);
                Dh.e eVar = fVar2.d;
                eVar.f2008q0 = bVar;
                eVar.f28911u = cVar2;
                Bh.e eVar2 = new Bh.e(fVar2.f1285a, false);
                fVar2.f1286c = eVar2;
                eVar2.e(aVar3);
                Bh.f fVar3 = cVar2.f1282c;
                boolean z4 = !fVar3.f1286c.e.isEmpty();
                Dh.e eVar3 = fVar3.d;
                eVar3.f2010s0 = z4;
                eVar3.f2001j0.b = fVar3.f1286c;
                eVar3.E(fVar3.b);
                cVar = aVar3.f1279y;
            } else {
                cVar = null;
            }
            this.f24959j0 = cVar;
        }
        Bh.c cVar3 = this.f24959j0;
        if (cVar3 != null) {
            cVar3.b = dVar;
            zShowContextMenuForChild = true;
        } else {
            zShowContextMenuForChild = super.showContextMenuForChild(view);
        }
        if (zShowContextMenuForChild) {
            return true;
        }
        return getParent() != null && getParent().showContextMenuForChild(view, f10, f11);
    }

    @Override // android.view.View
    public final ActionMode startActionMode(ActionMode.Callback callback) {
        ActionBarContextView actionBarContextView = this.f24952g;
        ActionMode actionModeOnWindowStartingActionMode = null;
        if (actionBarContextView != null && actionBarContextView.f24811P0) {
            return null;
        }
        ActionMode actionMode = this.f24956i;
        if (actionMode != null) {
            actionMode.finish();
        }
        this.f24956i = null;
        if (getCallback() != null) {
            actionModeOnWindowStartingActionMode = getCallback().onWindowStartingActionMode(callback instanceof j.b ? new e(callback) : new b(callback));
        }
        if (actionModeOnWindowStartingActionMode != null) {
            this.f24956i = actionModeOnWindowStartingActionMode;
        }
        if (this.f24956i != null && getCallback() != null) {
            getCallback().onActionModeStarted(this.f24956i);
        }
        ActionBarView actionBarView = this.f24943a;
        if (actionBarView != null && actionBarView.f25230j) {
            miuix.appcompat.internal.view.menu.action.b actionMenuView = actionBarView.getActionMenuView();
            if (actionMenuView != null) {
                setBottomMenuExtraInset(actionMenuView.getCollapsedHeight());
            }
            this.f24943a.N(false);
        }
        if ((this.f24956i instanceof miuix.view.j) && this.f24964m) {
            m();
        }
        return this.f24956i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        if (!(view instanceof ActionBarOverlayLayout)) {
            return startActionMode(callback);
        }
        ActionMode actionMode = this.f24956i;
        if (actionMode != null) {
            actionMode.finish();
        }
        ActionMode actionModeStartActionMode = view.startActionMode(callback instanceof j.b ? new e(callback) : new b(callback));
        this.f24956i = actionModeStartActionMode;
        return actionModeStartActionMode;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean showContextMenuForChild(View view) {
        miuix.appcompat.internal.view.menu.e eVar;
        Bh.a aVar = this.f24955h0;
        d dVar = this.f24961k0;
        if (aVar == null) {
            Bh.a aVar2 = new Bh.a(getContext());
            this.f24955h0 = aVar2;
            aVar2.e = dVar;
        } else {
            aVar.clear();
        }
        Bh.a aVar3 = this.f24955h0;
        IBinder windowToken = view.getWindowToken();
        aVar3.getClass();
        view.createContextMenu(aVar3);
        if (aVar3.m().size() > 0) {
            EventLog.writeEvent(50001, 1);
            eVar = new miuix.appcompat.internal.view.menu.e(aVar3);
            eVar.c(windowToken);
        } else {
            eVar = null;
        }
        this.f24957i0 = eVar;
        if (eVar != null) {
            eVar.d = dVar;
            return true;
        }
        return super.showContextMenuForChild(view);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        Scroller scroller = this.f24935J0;
        if (!scroller.isFinished()) {
            scroller.forceFinished(true);
        }
        removeCallbacks(this.f24940O0);
    }
}
