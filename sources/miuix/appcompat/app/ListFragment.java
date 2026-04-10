package miuix.appcompat.app;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentFactory;
import miuix.appcompat.internal.app.widget.ActionBarImpl;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class ListFragment extends androidx.fragment.app.ListFragment implements w, Ei.a<androidx.fragment.app.Fragment> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f24610a;
    public boolean b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24611c = true;

    @Override // miuix.appcompat.app.w
    public final void Ce(Menu menu) {
        if (this.b && this.f24611c && !isHidden() && isAdded()) {
            onPrepareOptionsMenu(menu);
        }
    }

    @Override // Gh.a
    public final boolean F1(int i10) {
        return this.f24610a.F1(i10);
    }

    @Override // miuix.appcompat.app.w
    public final boolean K8() {
        t tVar = this.f24610a;
        return tVar.n9() || !tVar.f24651u || tVar.f24650t == null;
    }

    @Override // Gh.c
    public final boolean Oe() {
        return this.f24610a.f24651u;
    }

    @Override // miuix.appcompat.app.w
    public final void Of(View view) {
    }

    @Override // Gh.a
    public final void P5(int i10) {
        this.f24610a.P5(i10);
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // Ei.a
    public final androidx.fragment.app.Fragment Pf() {
        return this;
    }

    @Override // miuix.appcompat.app.v
    public final void Ph() {
        this.f24610a.getClass();
    }

    @Override // miuix.appcompat.app.v
    public final Rect Vd() {
        return this.f24610a.Vd();
    }

    @Override // androidx.fragment.app.Fragment, miuix.appcompat.app.w
    public final Context W7() {
        return this.f24610a.W7();
    }

    @Override // miuix.appcompat.app.w
    public final View ae(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // miuix.appcompat.app.w
    @Nullable
    public final ActionBar getActionBar() {
        return this.f24610a.getActionBar();
    }

    @Override // androidx.fragment.app.Fragment
    public final View getView() {
        t tVar = this.f24610a;
        if (tVar == null) {
            return null;
        }
        return tVar.f24745W;
    }

    @Override // Ei.a
    public final void he(Configuration configuration, Fi.d dVar, boolean z4) {
        this.f24610a.s9(configuration, dVar, z4);
    }

    @Override // miuix.appcompat.app.v
    public final void m(Rect rect) {
        this.f24610a.m(rect);
        this.f24610a.g(rect);
    }

    @Override // miuix.appcompat.app.w
    public final boolean n9() {
        t tVar = this.f24610a;
        if (tVar == null) {
            return false;
        }
        return tVar.n9();
    }

    @Override // miuix.appcompat.app.w
    public final void onActionModeFinished(ActionMode actionMode) {
        t tVar = this.f24610a;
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
    public final void onActionModeStarted(ActionMode actionMode) {
        t tVar = this.f24610a;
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
        FragmentFactory fragmentFactory = getParentFragmentManager().getFragmentFactory();
        if (fragmentFactory instanceof DelegateFragmentFactory) {
            ((DelegateFragmentFactory) fragmentFactory).getClass();
            this.f24610a = new t(this);
        } else {
            this.f24610a = new t(this);
        }
        this.f24610a.getClass();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f24610a.l(configuration);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f24610a.getClass();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final Animator onCreateAnimator(int i10, boolean z4, int i11) {
        return this.f24610a.n(i10, z4, i11);
    }

    @Override // miuix.appcompat.app.w
    public final boolean onCreatePanelMenu(int i10, Menu menu) {
        return this.b && this.f24611c && !isHidden() && isAdded();
    }

    @Override // androidx.fragment.app.ListFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z4;
        View viewO = this.f24610a.o(layoutInflater, viewGroup, bundle);
        if (viewO instanceof ActionBarOverlayLayout) {
            boolean zEquals = "splitActionBarWhenNarrow".equals(this.f24610a.e());
            if (zEquals) {
                z4 = getActivity().getResources().getBoolean(C3113a.d.abc_split_action_bar_is_narrow);
            } else {
                TypedArray typedArrayObtainStyledAttributes = getActivity().obtainStyledAttributes(C3113a.m.Window);
                boolean z7 = typedArrayObtainStyledAttributes.getBoolean(C3113a.m.Window_windowSplitActionBar, false);
                typedArrayObtainStyledAttributes.recycle();
                z4 = z7;
            }
            this.f24610a.c(z4, zEquals, (ActionBarOverlayLayout) viewO);
        }
        return viewO;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f24610a.getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z4) {
        t tVar;
        super.onHiddenChanged(z4);
        if (z4 || (tVar = this.f24610a) == null) {
            return;
        }
        tVar.invalidateOptionsMenu();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        ActionBarImpl actionBarImpl;
        super.onResume();
        t tVar = this.f24610a;
        if (tVar.f24636f && tVar.e && (actionBarImpl = (ActionBarImpl) tVar.getActionBar()) != null) {
            actionBarImpl.f24852D = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        ActionBarImpl actionBarImpl;
        super.onStop();
        t tVar = this.f24610a;
        if (tVar.f24636f && tVar.e && (actionBarImpl = (ActionBarImpl) tVar.getActionBar()) != null) {
            actionBarImpl.setShowHideAnimationEnabled(false);
        }
    }

    @Override // androidx.fragment.app.ListFragment, androidx.fragment.app.Fragment
    @Deprecated
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        t tVar = this.f24610a;
        ((w) tVar.f24754y).Of(tVar.f24744V);
    }

    @Override // Ei.a
    public final void s9(Configuration configuration, Fi.d dVar, boolean z4) {
    }

    @Override // androidx.fragment.app.Fragment
    public final void setHasOptionsMenu(boolean z4) {
        t tVar;
        super.setHasOptionsMenu(z4);
        if (this.b != z4) {
            this.b = z4;
            if (isHidden() || !isAdded() || (tVar = this.f24610a) == null) {
                return;
            }
            tVar.invalidateOptionsMenu();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void setMenuVisibility(boolean z4) {
        t tVar;
        super.setMenuVisibility(z4);
        if (this.f24611c != z4) {
            this.f24611c = z4;
            if (isHidden() || !isAdded() || (tVar = this.f24610a) == null) {
                return;
            }
            tVar.invalidateOptionsMenu();
        }
    }
}
