package miuix.appcompat.app;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentFactory;
import java.util.List;
import miuix.appcompat.app.t;
import miuix.appcompat.internal.app.widget.ActionBarImpl;
import miuix.autodensity.AutoDensityConfig;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class Fragment extends androidx.fragment.app.Fragment implements w, v, Ei.a<Fragment>, z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f24601a;
    public boolean b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24602c = true;
    public int d;

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.z
    public final boolean B(KeyEvent keyEvent) {
        for (androidx.fragment.app.Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).B(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // miuix.appcompat.app.w
    public final void Ce(Menu menu) {
        if (this.b && this.f24602c && !isHidden() && isAdded()) {
            onPrepareOptionsMenu(menu);
        }
    }

    @Override // Gh.a
    public final boolean F1(int i10) {
        return this.f24601a.F1(i10);
    }

    @Override // miuix.appcompat.app.w
    public final boolean K8() {
        t tVar = this.f24601a;
        return tVar.n9() || !tVar.f24651u || tVar.f24650t == null;
    }

    @Override // Gh.c
    public final boolean Oe() {
        return this.f24601a.f24651u;
    }

    public void Of(@NonNull View view) {
    }

    @Override // Gh.a
    public final void P5(int i10) {
        this.f24601a.P5(i10);
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // Ei.a
    public final Fragment Pf() {
        return this;
    }

    @Override // miuix.appcompat.app.v
    public final void Ph() {
        this.f24601a.getClass();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.z
    public final boolean T4(MotionEvent motionEvent) {
        for (androidx.fragment.app.Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).T4(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // miuix.appcompat.app.v
    public final Rect Vd() {
        return this.f24601a.Vd();
    }

    @Override // androidx.fragment.app.Fragment, miuix.appcompat.app.w
    public final Context W7() {
        return this.f24601a.W7();
    }

    public View ae(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    @Override // miuix.appcompat.app.w
    @Nullable
    public final ActionBar getActionBar() {
        return this.f24601a.getActionBar();
    }

    @Override // androidx.fragment.app.Fragment
    public final View getView() {
        t tVar = this.f24601a;
        if (tVar == null) {
            return null;
        }
        return tVar.f24745W;
    }

    @Override // Ei.a
    public final void he(Configuration configuration, Fi.d dVar, boolean z4) {
        this.f24601a.s9(configuration, dVar, z4);
    }

    @Override // miuix.appcompat.app.v
    @CallSuper
    public final void m(Rect rect) {
        this.f24601a.m(rect);
        this.f24601a.g(rect);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.z
    public final boolean n(MotionEvent motionEvent) {
        for (androidx.fragment.app.Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).n(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // miuix.appcompat.app.w
    public final boolean n9() {
        t tVar = this.f24601a;
        if (tVar == null) {
            return false;
        }
        return tVar.n9();
    }

    @Override // miuix.appcompat.app.w
    @CallSuper
    public final void onActionModeFinished(ActionMode actionMode) {
        t tVar = this.f24601a;
        tVar.d = null;
        c cVar = tVar.f24647q;
        if (cVar != null) {
            cVar.setEnabled(false);
        } else {
            tVar.f24647q = new c(tVar, false);
            tVar.f24634a.getOnBackPressedDispatcher().addCallback(tVar.k(), tVar.f24647q);
        }
    }

    @Override // miuix.appcompat.app.w
    @CallSuper
    public final void onActionModeStarted(ActionMode actionMode) {
        t tVar = this.f24601a;
        tVar.d = actionMode;
        c cVar = tVar.f24647q;
        if (cVar != null) {
            cVar.setEnabled(true);
        } else {
            tVar.f24647q = new c(tVar, true);
            tVar.f24634a.getOnBackPressedDispatcher().addCallback(tVar.k(), tVar.f24647q);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(@NonNull Context context) {
        super.onAttach(context);
        AutoDensityConfig.updateDensity(context);
        FragmentFactory fragmentFactory = getParentFragmentManager().getFragmentFactory();
        if (fragmentFactory instanceof DelegateFragmentFactory) {
            ((DelegateFragmentFactory) fragmentFactory).getClass();
            this.f24601a = new t(this);
        } else {
            this.f24601a = new t(this);
        }
        this.f24601a.getClass();
        this.d = Ih.k.n(getContext()) ? 16 : 27;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AutoDensityConfig.updateDensityByConfig(getContext(), configuration);
        this.f24601a.l(configuration);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f24601a.getClass();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final Animator onCreateAnimator(int i10, boolean z4, int i11) {
        return this.f24601a.n(i10, z4, i11);
    }

    @Override // miuix.appcompat.app.w
    public final boolean onCreatePanelMenu(int i10, Menu menu) {
        return this.b && this.f24602c && !isHidden() && isAdded();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f24601a.o(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f24601a.getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        t tVar = this.f24601a;
        ActionMode actionMode = tVar.d;
        if (actionMode != null) {
            actionMode.finish();
        }
        if (tVar.f24636f && tVar.e) {
        }
        tVar.f24744V = null;
        tVar.f24745W = null;
        tVar.e = false;
        tVar.f24643m = false;
        tVar.f24638h = null;
        tVar.b = null;
        t.d dVar = tVar.f24749b0;
        if (dVar != null) {
            tVar.f24752e0.removeCallbacks(dVar);
            tVar.f24749b0 = null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.z
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        for (androidx.fragment.app.Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).onGenericMotionEvent(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z4) {
        t tVar;
        super.onHiddenChanged(z4);
        if (z4 || (tVar = this.f24601a) == null) {
            return;
        }
        tVar.invalidateOptionsMenu();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.z
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        for (androidx.fragment.app.Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).onKeyDown(i10, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.z
    public final boolean onKeyLongPress(int i10, KeyEvent keyEvent) {
        for (androidx.fragment.app.Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).onKeyLongPress(i10, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.z
    public final boolean onKeyMultiple(int i10, int i11, KeyEvent keyEvent) {
        for (androidx.fragment.app.Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).onKeyMultiple(i10, i11, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.z
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        for (androidx.fragment.app.Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).onKeyUp(i10, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332 || this.f24601a.getActionBar() == null || (this.f24601a.getActionBar().getDisplayOptions() & 4) == 0) {
            return false;
        }
        FragmentActivity activity = getActivity();
        if (activity.getParent() == null ? activity.onNavigateUp() : activity.getParent().onNavigateUpFromChild(activity)) {
            return true;
        }
        getActivity().getOnBackPressedDispatcher().onBackPressed();
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.z
    public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
        for (androidx.fragment.app.Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z)) {
                ((z) fragment).onProvideKeyboardShortcuts(list, menu, i10);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        ActionBarImpl actionBarImpl;
        super.onResume();
        t tVar = this.f24601a;
        if (tVar == null || !tVar.f24636f || !tVar.e || (actionBarImpl = (ActionBarImpl) tVar.getActionBar()) == null) {
            return;
        }
        actionBarImpl.f24852D = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        ActionBarImpl actionBarImpl;
        super.onStop();
        t tVar = this.f24601a;
        if (tVar.f24636f && tVar.e && (actionBarImpl = (ActionBarImpl) tVar.getActionBar()) != null) {
            actionBarImpl.setShowHideAnimationEnabled(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Deprecated
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        View viewFindViewById;
        t tVar = this.f24601a;
        ((w) tVar.f24754y).Of(tVar.f24744V);
        Rect rectVd = this.f24601a.Vd();
        if (rectVd != null && (rectVd.top != 0 || rectVd.bottom != 0 || rectVd.left != 0 || rectVd.right != 0)) {
            m(rectVd);
        }
        if (view == null || !isAdded() || (viewFindViewById = view.findViewById(C3113a.h.search_mode_stub)) == null) {
            return;
        }
        viewFindViewById.post(new B2.a(4, this, viewFindViewById));
    }

    @Override // Ei.a
    public final void s9(Configuration configuration, Fi.d dVar, boolean z4) {
    }

    @Override // androidx.fragment.app.Fragment
    public final void setHasOptionsMenu(boolean z4) {
        super.setHasOptionsMenu(z4);
        if (this.b != z4) {
            this.b = z4;
            if (!z4 || this.f24601a == null || isHidden() || !isAdded()) {
                return;
            }
            this.f24601a.invalidateOptionsMenu();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void setMenuVisibility(boolean z4) {
        t tVar;
        super.setMenuVisibility(z4);
        if (this.f24602c != z4) {
            this.f24602c = z4;
            if (isHidden() || !isAdded() || (tVar = this.f24601a) == null) {
                return;
            }
            tVar.invalidateOptionsMenu();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: androidx.fragment.app.Fragment */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // miuix.appcompat.app.z
    public final boolean v2(KeyEvent keyEvent) {
        for (androidx.fragment.app.Fragment fragment : getChildFragmentManager().getFragments()) {
            if (fragment.isAdded() && !fragment.isHidden() && fragment.isResumed() && (fragment instanceof z) && ((z) fragment).v2(keyEvent)) {
                return true;
            }
        }
        return false;
    }
}
