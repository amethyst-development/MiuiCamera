package miuix.appcompat.app;

import Zh.h;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import ii.C2781b;
import miuix.appcompat.app.floatingactivity.FloatingActivitySwitcher;
import miuix.appcompat.app.floatingactivity.multiapp.MultiAppFloatingActivitySwitcher;
import miuix.appcompat.app.m;
import miuix.appcompat.internal.app.widget.ActionBarImpl;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import miuix.appcompat.internal.app.widget.ActionBarView;
import miuix.view.j;
import oh.C3113a;
import rh.AbstractC3279a;
import xh.C3644b;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"MissingSuperCall"})
public class AppCompatActivity extends FragmentActivity implements u, qh.d, Ei.a<Activity>, Gh.c {
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ih.n f24583a;
    public final m b = new m(this, new a(), new b());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24584c;

    public class a {
        public a() {
        }
    }

    public class b {
        public b() {
        }
    }

    @Override // Gh.a
    public final boolean F1(int i10) {
        return this.b.F1(i10);
    }

    public final View Hi() {
        AbstractC3279a abstractC3279a = this.b.f24702e0;
        if (abstractC3279a != null) {
            return abstractC3279a.b();
        }
        return null;
    }

    public final void Ii() {
        super.finish();
    }

    @Override // qh.d
    public final void L4() {
        AbstractC3279a abstractC3279a = this.b.f24702e0;
        if (abstractC3279a != null) {
            abstractC3279a.L4();
        }
    }

    @Override // miuix.appcompat.app.u
    public final boolean P4() {
        return this.b.q();
    }

    @Override // Gh.a
    public final void P5(int i10) {
        this.b.f24649s = i10;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // Ei.a
    public final Activity Pf() {
        return this;
    }

    @Override // miuix.appcompat.app.v
    public final void Ph() {
    }

    @Override // miuix.appcompat.app.v
    public final Rect Vd() {
        throw null;
    }

    @Override // qh.d
    public final void We() {
        AbstractC3279a abstractC3279a = this.b.f24702e0;
        if (abstractC3279a != null) {
            abstractC3279a.We();
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m mVar = this.b;
        if (!mVar.e) {
            mVar.l();
        }
        ViewGroup viewGroup = mVar.f24695W;
        if (viewGroup != null) {
            viewGroup.addView(view, layoutParams);
        }
        mVar.f24709l0.getWrapped().onContentChanged();
    }

    public void bindViewWithContentInset(View view) {
        m mVar = this.b;
        mVar.f24645o = view;
        mVar.f24646p = new h.b(ViewCompat.getPaddingStart(view), mVar.f24645o.getPaddingTop(), ViewCompat.getPaddingEnd(mVar.f24645o), mVar.f24645o.getPaddingBottom());
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).getClipToPadding();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        boolean zA;
        m mVar = this.b;
        AbstractC3279a abstractC3279a = mVar.f24702e0;
        if (abstractC3279a != null) {
            zA = abstractC3279a.a();
            if (zA) {
                mVar.f24705h0 = true;
            }
        } else {
            zA = false;
        }
        if (zA) {
            return;
        }
        super.finish();
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        m mVar = this.b;
        if (mVar.f24639i == null) {
            ActionBar actionBar = mVar.getActionBar();
            if (actionBar != null) {
                mVar.f24639i = new MenuInflater(actionBar.getThemedContext());
            } else {
                mVar.f24639i = new MenuInflater(mVar.f24634a);
            }
        }
        return mVar.f24639i;
    }

    @Override // Ei.a
    public final void he(Configuration configuration, Fi.d dVar, boolean z4) {
        this.b.getClass();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        this.b.invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public final boolean isFinishing() {
        return this.b.f24705h0 || super.isFinishing();
    }

    @Override // miuix.appcompat.app.v
    public final void m(Rect rect) {
        m mVar = this.b;
        mVar.m(rect);
        mVar.g(rect);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        m mVar = this.b;
        mVar.d = null;
        c cVar = mVar.f24647q;
        if (cVar != null) {
            cVar.setEnabled(false);
        } else {
            mVar.f24647q = new c(mVar, false);
            mVar.f24634a.getOnBackPressedDispatcher().addCallback(mVar.k(), mVar.f24647q);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        m mVar = this.b;
        mVar.d = actionMode;
        c cVar = mVar.f24647q;
        if (cVar != null) {
            cVar.setEnabled(true);
        } else {
            mVar.f24647q = new c(mVar, true);
            mVar.f24634a.getOnBackPressedDispatcher().addCallback(mVar.k(), mVar.f24647q);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        ActionBarImpl actionBarImpl;
        getResources().getConfiguration();
        m mVar = this.b;
        m.a aVar = mVar.f24707j0;
        if (aVar != null) {
            aVar.c();
        }
        Ih.n nVar = this.f24583a;
        if (!nVar.f3834a && !nVar.b) {
            Point point = Ih.a.f3786a;
            nVar.b = true;
            nVar.f3834a = true;
        }
        AppCompatActivity appCompatActivity = mVar.f24634a;
        Ih.a.k(appCompatActivity, appCompatActivity.f24583a, configuration, false);
        mVar.f24710m0 = new G2.d(6, mVar, configuration);
        if (appCompatActivity.getWindow() != null) {
            appCompatActivity.getWindow().getDecorView().post(mVar.f24710m0);
        }
        if (mVar.f24636f && mVar.e && (actionBarImpl = (ActionBarImpl) mVar.getActionBar()) != null) {
            actionBarImpl.onConfigurationChanged(configuration);
        }
        int iA = C2781b.a();
        if (mVar.f24648r != iA) {
            mVar.f24648r = iA;
            mVar.f();
            ActionBarOverlayLayout actionBarOverlayLayout = mVar.f24712y;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setExtraPaddingPolicy(mVar.f24650t);
            }
        }
        super.onConfigurationChanged(configuration);
        m.a aVar2 = mVar.f24707j0;
        if (aVar2 != null) {
            aVar2.b(configuration);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        Ih.a.i(this);
        m mVar = this.b;
        mVar.getClass();
        AppCompatActivity appCompatActivity = mVar.f24634a;
        appCompatActivity.getClass();
        if (!C3644b.f30203a) {
            C3644b.f30203a = true;
            new Thread(new rh.i(appCompatActivity.getApplicationContext(), 1)).start();
        }
        boolean zD = Zh.d.d(appCompatActivity, C3113a.c.windowExtraPaddingHorizontalEnable, Zh.d.i(C3113a.c.windowExtraPaddingHorizontal, appCompatActivity, 0) != 0);
        if (mVar.f24651u) {
            zD = true;
        }
        boolean zD2 = Zh.d.d(appCompatActivity, C3113a.c.windowExtraPaddingHorizontalInitEnable, mVar.f24652w);
        if (mVar.f24652w) {
            zD2 = true;
        }
        boolean zD3 = Zh.d.d(appCompatActivity, C3113a.c.windowExtraPaddingApplyToContentEnable, mVar.f24653x);
        if (mVar.f24653x) {
            zD3 = true;
        }
        mVar.p(zD);
        mVar.f24652w = zD2;
        ActionBarOverlayLayout actionBarOverlayLayout = mVar.f24712y;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setExtraHorizontalPaddingInitEnable(zD2);
        }
        mVar.f24653x = zD3;
        ActionBarOverlayLayout actionBarOverlayLayout2 = mVar.f24712y;
        if (actionBarOverlayLayout2 != null) {
            actionBarOverlayLayout2.setExtraPaddingApplyToContentEnable(zD3);
        }
        super.onCreate(bundle);
        mVar.l();
        if (mVar.f24699b0) {
            Intent intent = appCompatActivity.getIntent();
            if (intent == null || TextUtils.isEmpty(intent.getStringExtra("floating_service_pkg")) || TextUtils.isEmpty(intent.getStringExtra("floating_service_path"))) {
                FloatingActivitySwitcher.e(appCompatActivity, bundle);
            } else {
                MultiAppFloatingActivitySwitcher.f(appCompatActivity, intent, bundle);
            }
        }
        Ih.n nVarA = Ih.a.a(this);
        Ih.a.k(this, nVarA, null, true);
        this.f24583a = nVarA;
        this.f24584c = Ih.k.n(this) ? 16 : 27;
        getWindow().getDecorView().post(new j(this, 0));
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i10, Menu menu) {
        m mVar = this.b;
        if (i10 == 0) {
            mVar.getClass();
        } else if (super.onCreatePanelMenu(i10, menu)) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:13:0x0030 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.activity.ComponentActivity, miuix.appcompat.app.AppCompatActivity] */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.activity.ComponentActivity, miuix.appcompat.app.AppCompatActivity] */
    /* JADX WARN: Type inference failed for: r5v1, types: [miuix.appcompat.app.d, miuix.appcompat.app.m] */
    /* JADX WARN: Type inference failed for: r6v2, types: [miuix.appcompat.internal.view.menu.d] */
    /* JADX WARN: Type inference failed for: r6v3, types: [miuix.appcompat.internal.view.menu.d] */
    /* JADX WARN: Type inference failed for: r6v4, types: [android.view.Menu, miuix.appcompat.internal.view.menu.d] */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.view.Menu, miuix.appcompat.internal.view.menu.d] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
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
    @Override // android.app.Activity, android.view.Window.Callback
    @Nullable
    public final View onCreatePanelView(int i10) {
        ?? r52 = this.b;
        a aVar = r52.f24697Z;
        if (i10 != 0) {
            return super.onCreatePanelView(i10);
        }
        if (r52.f24641k || r52.f24706i0) {
            ?? r62 = r52.f24635c;
            boolean zOnPreparePanel = true;
            r62 = r62;
            if (r52.d == null) {
                if (r62 == 0) {
                    ?? D10 = r52.d();
                    r52.i(D10);
                    D10.w();
                    zOnPreparePanel = super.onCreatePanelMenu(0, D10);
                    r62 = D10;
                }
                if (zOnPreparePanel) {
                    r62.w();
                    zOnPreparePanel = super.onPreparePanel(0, null, r62);
                }
            } else if (r62 == 0) {
                zOnPreparePanel = false;
            }
            if (zOnPreparePanel) {
                r62.v();
            } else {
                r52.i(null);
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        m mVar = this.b;
        ActionMode actionMode = mVar.d;
        if (actionMode != null) {
            actionMode.finish();
        }
        if (mVar.f24636f && mVar.e) {
        }
        AppCompatActivity appCompatActivity = mVar.f24634a;
        if (appCompatActivity != null && appCompatActivity.getWindow() != null) {
            View decorView = appCompatActivity.getWindow().getDecorView();
            decorView.removeCallbacks(mVar.f24711n0);
            G2.d dVar = mVar.f24710m0;
            if (dVar != null) {
                decorView.removeCallbacks(dVar);
            }
        }
        Ih.a.j(this);
        this.f24583a = null;
        super.onDestroy();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        for (androidx.fragment.app.Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).onKeyDown(i10, keyEvent)) {
                return true;
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i10, KeyEvent keyEvent) {
        for (androidx.fragment.app.Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).onKeyLongPress(i10, keyEvent)) {
                return true;
            }
        }
        return super.onKeyLongPress(i10, keyEvent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyMultiple(int i10, int i11, KeyEvent keyEvent) {
        for (androidx.fragment.app.Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).onKeyMultiple(i10, i11, keyEvent)) {
                return true;
            }
        }
        return super.onKeyMultiple(i10, i11, keyEvent);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        for (androidx.fragment.app.Fragment fragment : getSupportFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).onKeyUp(i10, keyEvent)) {
                return true;
            }
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, @NonNull MenuItem menuItem) {
        return this.b.n(i10, menuItem);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i10, @NonNull Menu menu) {
        super.onPanelClosed(i10, menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPostResume() {
        m mVar = this.b;
        super.onPostResume();
        ActionBarImpl actionBarImpl = (ActionBarImpl) mVar.getActionBar();
        if (actionBarImpl != null) {
            actionBarImpl.f24852D = true;
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i10, View view, Menu menu) {
        m mVar = this.b;
        if (i10 == 0) {
            mVar.getClass();
        } else if (super.onPreparePanel(i10, view, menu)) {
            return true;
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray;
        m mVar = this.b;
        super.onRestoreInstanceState(bundle);
        if (mVar.f24694V == null || (sparseParcelableArray = bundle.getSparseParcelableArray("miuix:ActionBar")) == null) {
            return;
        }
        mVar.f24694V.restoreHierarchyState(sparseParcelableArray);
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        MultiAppFloatingActivitySwitcher.ActivitySpec activitySpecC;
        m mVar = this.b;
        if (bundle == null) {
            mVar.getClass();
            return;
        }
        super.onSaveInstanceState(bundle);
        if (mVar.f24702e0 != null) {
            AppCompatActivity appCompatActivity = mVar.f24634a;
            FloatingActivitySwitcher.g(appCompatActivity, bundle);
            int taskId = appCompatActivity.getTaskId();
            String str = appCompatActivity.b.f24704g0;
            MultiAppFloatingActivitySwitcher multiAppFloatingActivitySwitcher = MultiAppFloatingActivitySwitcher.f24664k;
            if (multiAppFloatingActivitySwitcher != null && (activitySpecC = multiAppFloatingActivitySwitcher.c(taskId, str)) != null) {
                bundle.putParcelable("floating_switcher_saved_key", activitySpecC);
            }
        }
        if (mVar.f24694V != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            mVar.f24694V.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("miuix:ActionBar", sparseArray);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        m mVar = this.b;
        super.onStop();
        ActionBarImpl actionBarImpl = (ActionBarImpl) mVar.getActionBar();
        if (actionBarImpl != null) {
            actionBarImpl.setShowHideAnimationEnabled(false);
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i10) {
        super.onTitleChanged(charSequence, i10);
        ActionBarView actionBarView = this.b.b;
        if (actionBarView != null) {
            actionBarView.setWindowTitle(charSequence);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
        m mVar = this.b;
        if (i10 != 0) {
            mVar.getClass();
            return null;
        }
        if (mVar.getActionBar() != null) {
            return ((ActionBarImpl) mVar.getActionBar()).D(callback);
        }
        return null;
    }

    @Override // qh.d
    public final void r9() {
        AbstractC3279a abstractC3279a = this.b.f24702e0;
        if (abstractC3279a != null) {
            abstractC3279a.r9();
        }
    }

    public void registerCoordinateScrollView(View view) {
        ActionBar actionBar = this.b.getActionBar();
        if (actionBar != null) {
            actionBar.g(view);
        }
    }

    @Override // Ei.a
    public final void s9(Configuration configuration, Fi.d dVar, boolean z4) {
    }

    public void setBottomMenuCustomView(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = this.b.f24712y;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setBottomMenuCustomView(view);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        m mVar = this.b;
        mVar.getClass();
        mVar.o(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // android.app.Activity
    public final ActionMode startActionMode(ActionMode.Callback callback) {
        ActionBarOverlayLayout actionBarOverlayLayout;
        m mVar = this.b;
        mVar.getClass();
        if ((callback instanceof j.b) && (actionBarOverlayLayout = mVar.f24712y) != null) {
            ViewStub viewStub = (ViewStub) actionBarOverlayLayout.findViewById(C3113a.h.content_mask_vs);
            actionBarOverlayLayout.setContentMask(viewStub != null ? viewStub.inflate() : actionBarOverlayLayout.findViewById(C3113a.h.content_mask));
        }
        ActionBarOverlayLayout actionBarOverlayLayout2 = mVar.f24712y;
        if (actionBarOverlayLayout2 != null) {
            return actionBarOverlayLayout2.startActionMode(callback);
        }
        return null;
    }

    public void unregisterCoordinateScrollView(View view) {
        ActionBar actionBar = this.b.getActionBar();
        if (actionBar != null) {
            actionBar.q(view);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        this.b.o(view, layoutParams);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void setContentView(int i10) {
        m mVar = this.b;
        if (!mVar.e) {
            mVar.l();
        }
        ViewGroup viewGroup = mVar.f24695W;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            mVar.f24696Y.inflate(i10, mVar.f24695W);
        }
        mVar.f24709l0.getWrapped().onContentChanged();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        m mVar = this.b;
        if (mVar.getActionBar() != null) {
            return ((ActionBarImpl) mVar.getActionBar()).D(callback);
        }
        return null;
    }
}
