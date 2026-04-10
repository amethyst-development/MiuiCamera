package miuix.appcompat.app;

import A.Z;
import Gh.b;
import Zh.h;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import android.view.ActionMode;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import ii.C2781b;
import java.util.ArrayList;
import java.util.HashMap;
import miuix.appcompat.internal.app.widget.ActionBarContainer;
import miuix.appcompat.internal.app.widget.ActionBarContextView;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import miuix.appcompat.internal.app.widget.ActionBarView;
import miuix.appcompat.internal.app.widget.ActionBarView.n;
import miuix.appcompat.internal.view.menu.d;
import miuix.appcompat.internal.view.menu.h;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public abstract class d implements b, Gh.c, Gh.a, h.a, d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f24634a;
    public ActionBarView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public miuix.appcompat.internal.view.menu.d f24635c;
    public ActionMode d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f24636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f24637g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ActionBar f24638h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MenuInflater f24639i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f24641k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f24642l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public Rect f24644n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public View f24645o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public h.b f24646p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f24647q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Gh.b f24650t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f24651u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f24652w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f24653x;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f24640j = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f24643m = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f24649s = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f24648r = C2781b.a();

    public d(AppCompatActivity appCompatActivity) {
        this.f24634a = appCompatActivity;
    }

    @Override // Gh.a
    public final boolean F1(int i10) {
        if (this.f24649s == i10) {
            return false;
        }
        this.f24649s = i10;
        return true;
    }

    @Override // miuix.appcompat.app.v
    public final void Ph() {
    }

    @Override // miuix.appcompat.internal.view.menu.h.a
    public final void a(miuix.appcompat.internal.view.menu.d dVar, boolean z4) {
        this.f24634a.closeOptionsMenu();
    }

    @Override // miuix.appcompat.internal.view.menu.h.a
    public final boolean b(miuix.appcompat.internal.view.menu.j jVar) {
        return false;
    }

    public final void c(boolean z4, boolean z7, ActionBarOverlayLayout actionBarOverlayLayout) {
        if (this.f24643m) {
            return;
        }
        this.f24643m = true;
        ViewStub viewStub = (ViewStub) actionBarOverlayLayout.findViewById(C3113a.h.split_action_bar_vs);
        ActionBarContainer actionBarContainer = viewStub != null ? (ActionBarContainer) viewStub.inflate() : (ActionBarContainer) actionBarOverlayLayout.findViewById(C3113a.h.split_action_bar);
        if (actionBarContainer != null) {
            this.b.setSplitView(actionBarContainer);
            this.b.setSplitActionBar(z4);
            this.b.setSplitWhenNarrow(z7);
            actionBarOverlayLayout.setSplitActionBarView(actionBarContainer);
            ViewStub viewStub2 = (ViewStub) actionBarOverlayLayout.findViewById(C3113a.h.content_mask_vs);
            actionBarOverlayLayout.setContentMask(viewStub2 != null ? viewStub2.inflate() : actionBarOverlayLayout.findViewById(C3113a.h.content_mask));
        }
        ActionBarContainer actionBarContainer2 = (ActionBarContainer) actionBarOverlayLayout.findViewById(C3113a.h.action_bar_container);
        ViewStub viewStub3 = (ViewStub) actionBarOverlayLayout.findViewById(C3113a.h.action_context_bar_vs);
        ActionBarContextView actionBarContextView = viewStub3 != null ? (ActionBarContextView) viewStub3.inflate() : (ActionBarContextView) actionBarOverlayLayout.findViewById(C3113a.h.action_context_bar);
        if (actionBarContextView != null) {
            actionBarContainer2.setActionBarContextView(actionBarContextView);
            actionBarOverlayLayout.setActionBarContextView(actionBarContextView);
            if (actionBarContainer != null) {
                actionBarContextView.setSplitView(actionBarContainer);
                actionBarContextView.setSplitActionBar(z4);
                actionBarContextView.setSplitWhenNarrow(z7);
            }
        }
    }

    public final miuix.appcompat.internal.view.menu.d d() {
        ActionBar actionBar = getActionBar();
        miuix.appcompat.internal.view.menu.d dVar = new miuix.appcompat.internal.view.menu.d(actionBar != null ? actionBar.getThemedContext() : this.f24634a);
        dVar.e = this;
        return dVar;
    }

    public final String e() {
        AppCompatActivity appCompatActivity = this.f24634a;
        try {
            Bundle bundle = appCompatActivity.getPackageManager().getActivityInfo(appCompatActivity.getComponentName(), 128).metaData;
            if (bundle != null) {
                return bundle.getString("android.support.UI_OPTIONS");
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("ActionBarDelegate", "getUiOptionsFromMetadata: Activity '" + appCompatActivity.getClass().getSimpleName() + "' not in manifest");
            return null;
        }
    }

    public final void f() {
        int i10 = this.f24648r;
        int i11 = Ri.f.f8324a;
        Gh.b bVarA = b.a.a(i10);
        this.f24650t = bVarA;
        if (bVarA != null) {
            bVarA.f3199a = this.f24651u;
        }
    }

    public final void g(Rect rect) {
        if (this.f24645o == null) {
            return;
        }
        h.b bVar = this.f24646p;
        int i10 = bVar.f10638a;
        int i11 = bVar.b;
        int i12 = bVar.f10639c;
        int i13 = bVar.d;
        boolean zC = Zh.h.c(this.f24645o);
        int i14 = i10 + (zC ? rect.right : rect.left);
        int i15 = i11 + rect.top;
        int i16 = i12 + (zC ? rect.left : rect.right);
        View view = this.f24645o;
        if (!(view instanceof ViewGroup) || !(view instanceof ScrollingView)) {
            ViewCompat.setPaddingRelative(view, i14, i15, i16, i13);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        ViewCompat.setPaddingRelative(viewGroup, i14, i15, i16, i13);
        viewGroup.setClipToPadding(true);
    }

    public final ActionBar getActionBar() {
        if (!n9()) {
            this.f24638h = null;
        } else if (this.f24638h == null) {
            this.f24638h = Pa();
        }
        return this.f24638h;
    }

    public final void h(boolean z4) {
        this.f24641k = true;
        if (this.e && this.f24636f) {
            this.b.setEndActionMenuEnable(true);
            this.b.setHyperActionMenuEnable(z4);
            this.b.setHyperSplitMenuEnabled(this.f24642l);
            this.f24634a.getWindow().getDecorView().post(new Z(this, 23));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r14v0, resolved type: miuix.appcompat.internal.view.menu.d */
    /* JADX WARN: Multi-variable type inference failed */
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
    public final void i(miuix.appcompat.internal.view.menu.d dVar) {
        SubMenu subMenu;
        miuix.appcompat.internal.view.menu.d dVar2;
        miuix.appcompat.internal.view.menu.action.c cVar;
        miuix.appcompat.internal.view.menu.action.a aVar;
        SubMenu subMenu2;
        if (dVar == this.f24635c) {
            return;
        }
        this.f24635c = dVar;
        ActionBarView actionBarView = this.b;
        if (actionBarView != null) {
            miuix.appcompat.internal.view.menu.d dVar3 = actionBarView.f25073o1;
            if (dVar3 != null) {
                dVar3.s(actionBarView.f25228h);
                actionBarView.f25073o1.s(actionBarView.f25086v1);
            }
            miuix.appcompat.internal.view.menu.d dVar4 = actionBarView.f25075p1;
            if (dVar4 != null) {
                dVar4.s(actionBarView.f25027P0);
            }
            ActionBarView.Q(actionBarView.f25227g);
            ActionBarView.Q(actionBarView.f25025O0);
            if (dVar == 0 || !(actionBarView.f25230j || actionBarView.f25231k)) {
                actionBarView.f25228h = null;
                actionBarView.f25027P0 = null;
                actionBarView.f25086v1 = null;
            } else {
                boolean z4 = actionBarView.f25231k;
                Context context = actionBarView.f25072o0;
                if (z4 && actionBarView.f25232l) {
                    miuix.appcompat.internal.view.menu.d dVar5 = new miuix.appcompat.internal.view.menu.d(context);
                    dVar5.e = dVar.e;
                    ArrayList arrayList = new ArrayList();
                    for (int size = dVar.size() - 1; size >= 0; size--) {
                        miuix.appcompat.internal.view.menu.f fVar = (miuix.appcompat.internal.view.menu.f) dVar.getItem(size);
                        if (fVar.b == C3113a.h.miuix_split_action_menu_group) {
                            dVar.r(size, true);
                            miuix.appcompat.internal.view.menu.j jVar = fVar.f25451p;
                            if (jVar != null) {
                                jVar.f25472y = dVar5;
                            }
                            fVar.f25450o = dVar5;
                            arrayList.add(fVar);
                        }
                    }
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        dVar5.a((miuix.appcompat.internal.view.menu.f) arrayList.get(size2));
                    }
                    int size3 = dVar.f25419f.size() - 1;
                    while (true) {
                        if (size3 < 0) {
                            subMenu2 = null;
                            break;
                        }
                        MenuItem item = dVar.getItem(size3);
                        if (item.getItemId() == C3113a.h.miuix_hyper_split_parent_item) {
                            dVar.r(size3, true);
                            subMenu2 = item.getSubMenu();
                            break;
                        }
                        size3--;
                    }
                    if (actionBarView.f25233m && subMenu2 != null) {
                        for (int i10 = 0; i10 < subMenu2.size(); i10++) {
                            MenuItem item2 = subMenu2.getItem(i10);
                            if (item2 instanceof miuix.appcompat.internal.view.menu.f) {
                                dVar5.a((miuix.appcompat.internal.view.menu.f) item2);
                            }
                        }
                        subMenu2.clear();
                    }
                    Pair pair = new Pair(dVar5, dVar);
                    actionBarView.f25073o1 = (miuix.appcompat.internal.view.menu.d) pair.first;
                    actionBarView.f25075p1 = (miuix.appcompat.internal.view.menu.d) pair.second;
                } else {
                    miuix.appcompat.internal.view.menu.d dVar6 = new miuix.appcompat.internal.view.menu.d(context);
                    dVar6.e = dVar.e;
                    ArrayList arrayList2 = new ArrayList();
                    for (int size4 = dVar.size() - 1; size4 >= 0; size4--) {
                        miuix.appcompat.internal.view.menu.f fVar2 = (miuix.appcompat.internal.view.menu.f) dVar.getItem(size4);
                        if (fVar2.b == C3113a.h.miuix_action_end_menu_group) {
                            dVar.r(size4, true);
                            miuix.appcompat.internal.view.menu.j jVar2 = fVar2.f25451p;
                            if (jVar2 != null) {
                                jVar2.f25472y = dVar6;
                            }
                            fVar2.f25450o = dVar6;
                            arrayList2.add(fVar2);
                        }
                    }
                    for (int size5 = arrayList2.size() - 1; size5 >= 0; size5--) {
                        dVar6.a((miuix.appcompat.internal.view.menu.f) arrayList2.get(size5));
                    }
                    int i11 = 0;
                    while (true) {
                        if (i11 >= dVar.f25419f.size()) {
                            subMenu = null;
                            break;
                        }
                        MenuItem item3 = dVar.getItem(i11);
                        if (item3.getItemId() == C3113a.h.miuix_hyper_split_parent_item) {
                            dVar.r(i11, true);
                            subMenu = item3.getSubMenu();
                            break;
                        }
                        i11++;
                    }
                    if (actionBarView.f25233m && subMenu != null) {
                        for (int i12 = 0; i12 < subMenu.size(); i12++) {
                            MenuItem item4 = subMenu.getItem(i12);
                            if (item4 instanceof miuix.appcompat.internal.view.menu.f) {
                                dVar.a((miuix.appcompat.internal.view.menu.f) item4);
                            }
                        }
                        subMenu.clear();
                    }
                    Pair pair2 = new Pair(dVar, dVar6);
                    actionBarView.f25073o1 = (miuix.appcompat.internal.view.menu.d) pair2.first;
                    actionBarView.f25075p1 = (miuix.appcompat.internal.view.menu.d) pair2.second;
                }
                boolean z7 = actionBarView.f25230j;
                boolean z10 = actionBarView.f25077q1;
                if (z7) {
                    if (actionBarView.f25228h == null) {
                        boolean z11 = actionBarView.f25233m;
                        ActionBarOverlayLayout actionBarOverlayLayoutC = actionBarView.C();
                        if (z11) {
                            miuix.appcompat.internal.view.menu.action.e eVar = new miuix.appcompat.internal.view.menu.action.e(context, actionBarOverlayLayoutC, C3113a.j.miuix_appcompat_responsive_action_menu_layout, C3113a.j.miuix_appcompat_action_menu_item_layout);
                            eVar.f25398V = new HashMap();
                            eVar.f25399W = new HashMap();
                            eVar.f25400Y = false;
                            aVar = eVar;
                        } else {
                            aVar = new miuix.appcompat.internal.view.menu.action.a(context, actionBarOverlayLayoutC, C3113a.j.miuix_appcompat_responsive_action_menu_layout, C3113a.j.miuix_appcompat_action_menu_item_layout);
                        }
                        aVar.e = this;
                        actionBarView.f25228h = aVar;
                        actionBarView.f25086v1 = actionBarView.new n();
                    }
                    miuix.appcompat.internal.view.menu.d dVar7 = actionBarView.f25073o1;
                    if (dVar7 != null) {
                        dVar7.c(actionBarView.f25228h);
                        actionBarView.f25073o1.c(actionBarView.f25086v1);
                        actionBarView.f25073o1.f25431r = z10;
                    } else {
                        actionBarView.f25228h.d(context, null);
                        actionBarView.f25086v1.d(context, null);
                    }
                    actionBarView.f25228h.b();
                    actionBarView.f25086v1.b();
                    actionBarView.v();
                }
                if (actionBarView.f25231k && (dVar2 = actionBarView.f25075p1) != null && dVar2.f25419f.size() > 0) {
                    if (actionBarView.f25027P0 == null) {
                        boolean z12 = actionBarView.f25232l;
                        ActionBarOverlayLayout actionBarOverlayLayoutC2 = actionBarView.C();
                        if (z12) {
                            miuix.appcompat.internal.view.menu.action.d dVar8 = new miuix.appcompat.internal.view.menu.action.d(actionBarView.f25072o0, actionBarOverlayLayoutC2, C3113a.j.miuix_appcompat_action_end_menu_layout, C3113a.j.miuix_appcompat_action_end_menu_item_layout, C3113a.j.miuix_appcompat_action_bar_expanded_menu_layout, C3113a.j.miuix_appcompat_action_bar_list_menu_item_layout);
                            dVar8.f25394W = new HashMap();
                            dVar8.f25395Y = new HashMap();
                            dVar8.f25396Z = false;
                            cVar = dVar8;
                        } else {
                            cVar = new miuix.appcompat.internal.view.menu.action.c(actionBarView.f25072o0, actionBarOverlayLayoutC2, C3113a.j.miuix_appcompat_action_end_menu_layout, C3113a.j.miuix_appcompat_action_end_menu_item_layout, C3113a.j.miuix_appcompat_action_bar_expanded_menu_layout, C3113a.j.miuix_appcompat_action_bar_list_menu_item_layout);
                        }
                        cVar.e = this;
                        actionBarView.f25027P0 = cVar;
                    }
                    actionBarView.f25075p1.c(actionBarView.f25027P0);
                    actionBarView.f25075p1.f25431r = z10;
                    actionBarView.f25027P0.b();
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
                    miuix.appcompat.internal.view.menu.action.c cVar2 = actionBarView.f25027P0;
                    actionBarView.getResources().getBoolean(C3113a.d.abc_action_bar_expanded_action_views_exclusive);
                    cVar2.getClass();
                    actionBarView.f25027P0.q(actionBarView.l1);
                    layoutParams.width = -2;
                    layoutParams.height = -2;
                    layoutParams.gravity = GravityCompat.END;
                    miuix.appcompat.internal.view.menu.action.b bVar = (miuix.appcompat.internal.view.menu.action.b) actionBarView.f25027P0.j(actionBarView);
                    ViewGroup viewGroup = (ViewGroup) bVar.getParent();
                    if (viewGroup != null && viewGroup != actionBarView) {
                        viewGroup.removeView(bVar);
                    }
                    actionBarView.addView(bVar, layoutParams);
                    actionBarView.f25025O0 = bVar;
                }
                actionBarView.W();
                actionBarView.V();
            }
            ActionBarView actionBarView2 = this.b;
            if (actionBarView2.f25231k) {
                Ld(this.f24635c, actionBarView2.getEndMenu());
            }
        }
    }

    public final void j(int i10) {
        AppCompatActivity appCompatActivity = this.f24634a;
        int integer = appCompatActivity.getResources().getInteger(C3113a.i.window_translucent_status);
        if (integer >= 0 && integer <= 2) {
            i10 = integer;
        }
        if (this.f24640j == i10 || !Jh.a.a(appCompatActivity.getWindow(), i10)) {
            return;
        }
        this.f24640j = i10;
    }

    @Override // miuix.appcompat.app.v
    public void m(Rect rect) {
        this.f24644n = rect;
    }

    public final boolean n9() {
        return this.f24636f || this.f24637g;
    }
}
