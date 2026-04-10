package com.android.camera.description;

import A.C0589l2;
import C3.r;
import Fc.k;
import Q1.d;
import Q1.e;
import U0.c;
import Xb.I;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import com.android.camera.R;
import com.android.camera.data.data.m;
import com.android.camera.log.Log;
import fi.C2613a;
import j6.C2796a;
import java.util.ArrayList;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.x;
import miuix.appcompat.internal.app.widget.ActionBarView;
import miuix.appcompat.internal.app.widget.SecondaryTabContainerView;
import miuix.springback.view.SpringBackLayout;
import r0.C3208a;
import r0.b;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public class DescriptionActivity extends AppCompatActivity implements d.InterfaceC0089d, S3.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f12851i = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12852f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12854h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12853g = true;
    public final ArrayList<Integer> e = m.b();

    @Nullable
    public final View Ji(ActionBar actionBar, int i10) {
        SecondaryTabContainerView secondaryTabContainerViewKi = Ki(actionBar);
        if (secondaryTabContainerViewKi == null || secondaryTabContainerViewKi.getChildCount() == 0) {
            Log.w("DescriptionActivity", "findSelectedTabView: tabContainerView is null or no child", new Object[0]);
            return null;
        }
        C2613a c2613a = (C2613a) secondaryTabContainerViewKi.getChildAt(0);
        if (c2613a != null && c2613a.getChildCount() > i10) {
            return c2613a.getChildAt(i10);
        }
        Log.w("DescriptionActivity", "findSelectedTabView: tabViewContainerView is null or less children", new Object[0]);
        return null;
    }

    @Nullable
    public final SecondaryTabContainerView Ki(ActionBar actionBar) {
        ActionBarView actionBarViewE = actionBar.e();
        if (actionBarViewE == null) {
            return null;
        }
        FrameLayout frameLayout = (FrameLayout) actionBarViewE.findViewById(this.f12853g ? R.id.action_bar_movable_tab_container : R.id.action_bar_collapse_tab_container);
        if (frameLayout == null || frameLayout.getChildCount() == 0) {
            Log.w("DescriptionActivity", "findTabContainerView: tabContainerLayout is null or no child", new Object[0]);
            return null;
        }
        View childAt = frameLayout.getChildAt(0);
        if (childAt instanceof SpringBackLayout) {
            SpringBackLayout springBackLayout = (SpringBackLayout) childAt;
            if (springBackLayout.getChildCount() != 0) {
                View childAt2 = springBackLayout.getChildAt(0);
                if (childAt2 instanceof SecondaryTabContainerView) {
                    return (SecondaryTabContainerView) childAt2;
                }
                Log.w("DescriptionActivity", "findTabContainerView: childView isn't SecondaryTabContainerView", new Object[0]);
                return null;
            }
        }
        Log.w("DescriptionActivity", "findTabContainerView: tabContainer is null or no child", new Object[0]);
        return null;
    }

    public final void Li(ActionBar actionBar, int i10, boolean z4) {
        int i11;
        int width;
        Log.d("DescriptionActivity", "scrollToVisibleArea selectedIndex = " + i10 + " anim = " + z4, new Object[0]);
        SecondaryTabContainerView secondaryTabContainerViewKi = Ki(actionBar);
        View viewJi = Ji(actionBar, i10);
        if (secondaryTabContainerViewKi == null || viewJi == null) {
            Log.w("DescriptionActivity", (secondaryTabContainerViewKi != null ? "selectedTabView" : "tabContainer ").concat(" is null!"), new Object[0]);
            return;
        }
        int[] iArr = new int[2];
        secondaryTabContainerViewKi.getLocationOnScreen(iArr);
        viewJi.getLocationOnScreen(new int[2]);
        float f10 = iArr[0];
        float width2 = secondaryTabContainerViewKi.getWidth() + f10;
        int i12 = i10 > 0 ? i10 - 1 : i10;
        boolean zB = I.b(this);
        ArrayList<Integer> arrayList = this.e;
        if (zB && (i12 = i10 + 1) >= arrayList.size()) {
            i12 = i10;
        }
        View viewJi2 = Ji(actionBar, i12);
        if (viewJi2 != null) {
            int[] iArr2 = new int[2];
            viewJi2.getLocationOnScreen(iArr2);
            i11 = iArr2[0];
        } else {
            i11 = 0;
        }
        float f11 = i11;
        int i13 = i10 + 1;
        if (i13 >= arrayList.size()) {
            i13 = i10;
        }
        if (I.b(this)) {
            if (i10 > 0) {
                i10--;
            }
            i13 = i10;
        }
        View viewJi3 = Ji(actionBar, i13);
        if (viewJi3 != null) {
            int[] iArr3 = new int[2];
            viewJi3.getLocationOnScreen(iArr3);
            width = viewJi3.getWidth() + iArr3[0];
        } else {
            width = 0;
        }
        float f12 = width;
        Log.d("DescriptionActivity", "previousTabLeft = " + f11 + " tabContainerLeft = " + f10, new Object[0]);
        if (f11 <= f10) {
            this.f12854h = (secondaryTabContainerViewKi.getScrollX() + f11) - f10;
        }
        Log.d("DescriptionActivity", "nextTabRight = " + f12 + " tabContainerRight = " + width2, new Object[0]);
        if (f12 >= width2) {
            this.f12854h = (secondaryTabContainerViewKi.getScrollX() + f12) - width2;
        }
        Log.d("DescriptionActivity", "scrollToVisibleArea: translateX = " + this.f12854h, new Object[0]);
        if (z4) {
            secondaryTabContainerViewKi.smoothScrollTo((int) this.f12854h, 0);
        } else {
            secondaryTabContainerViewKi.scrollBy((int) this.f12854h, 0);
        }
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        registerProtocol();
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            C3290b.I(this);
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            if (intent.getBooleanExtra("StartActivityWhenLocked", false)) {
                setShowWhenLocked(true);
            }
            ActionBar actionBar = this.b.getActionBar();
            if (actionBar == null) {
                Log.w("DescriptionActivity", "action bar is null", new Object[0]);
            } else {
                actionBar.setTitle(R.string.ffl);
                actionBar.n(this);
                actionBar.p();
                ArrayList<Integer> arrayList = this.e;
                for (Integer num : arrayList) {
                    c cVarK = Ag.a.k(num.intValue());
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("current_mode", num.intValue());
                    String string = getString(cVarK.f8730a);
                    ActionBar.Tab text = actionBar.newTab().setText(string);
                    actionBar.b(bundle2, text, (Class) cVarK.b, String.valueOf(num));
                    if (intent.getIntExtra("modeType", 160) == num.intValue()) {
                        actionBar.j(text, false);
                    }
                    Log.d("DescriptionActivity", "mode = " + num + " tabName = " + string, new Object[0]);
                }
                ActionBarView actionBarViewE = actionBar.e();
                if (arrayList.size() == 1) {
                    View viewFindViewById = actionBarViewE.findViewById(R.id.action_bar_collapse_tab_container);
                    View viewFindViewById2 = actionBarViewE.findViewById(R.id.action_bar_movable_tab_container);
                    if (viewFindViewById != null) {
                        actionBarViewE.removeView(viewFindViewById);
                    }
                    if (viewFindViewById2 != null) {
                        actionBarViewE.removeView(viewFindViewById2);
                    }
                } else {
                    if (intent.getIntExtra("modeType", 160) == 226) {
                        actionBarViewE.post(new k(11, this, actionBar));
                    } else {
                        actionBarViewE.post(new r(9, this, actionBar));
                    }
                    actionBar.d(new C3208a(this, actionBarViewE, actionBar));
                    actionBar.a(new b(this, actionBar));
                }
            }
        }
        if (C3294f.r()) {
            C2796a.e(getWindow());
        }
        x.a(this);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        unRegisterProtocol();
    }

    @Override // Q1.d.InterfaceC0089d
    public final void onFoldStateChange(int i10, int i11, boolean z4) {
        StringBuilder sbB = C0589l2.b(i10, i11, "onFoldStateChange(): state = ", " preState = ", " baseStateChange = ");
        sbB.append(z4);
        Log.d("DescriptionActivity", sbB.toString(), new Object[0]);
        if (i10 != 0 || i11 == -1 || z4) {
            return;
        }
        setShowWhenLocked(false);
        finishAffinity();
    }

    @Override // S3.a
    public final void registerProtocol() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c()) {
            e.c().f7980a.c(this);
        }
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c()) {
            e.c().f7980a.d(this);
        }
    }
}
