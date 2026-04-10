package miuix.appcompat.internal.view.menu.action;

import A.T1;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.util.SparseBooleanArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import miuix.appcompat.internal.view.menu.ExpandedMenuView;
import miuix.appcompat.internal.view.menu.action.PhoneActionMenuView;
import miuix.appcompat.internal.view.menu.c.a;
import miuix.appcompat.internal.view.menu.d;
import miuix.appcompat.internal.view.menu.g;
import miuix.appcompat.internal.view.menu.h;
import miuix.appcompat.internal.view.menu.i;
import miuix.appcompat.internal.view.menu.j;
import oh.C3113a;
import yh.C3726a;
import zh.C3798e;

/* JADX INFO: loaded from: classes6.dex */
public class a extends miuix.appcompat.internal.view.menu.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f25368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f25369j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f25372m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f25373n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f25374o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f25375p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public d f25376q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f25377r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public miuix.appcompat.internal.view.menu.f f25378s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0346a f25379t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f25380u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ActionBarOverlayLayout f25381w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final f f25382x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public View f25383y;

    /* JADX INFO: renamed from: miuix.appcompat.internal.view.menu.action.a$a, reason: collision with other inner class name */
    public class C0346a extends miuix.appcompat.internal.view.menu.e {
        public C0346a(j jVar) {
            super(jVar);
            a.this.e = a.this.f25382x;
        }

        @Override // miuix.appcompat.internal.view.menu.e, android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            super.onDismiss(dialogInterface);
            a aVar = a.this;
            aVar.f25379t = null;
            aVar.getClass();
        }
    }

    public class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public miuix.appcompat.internal.view.menu.c f25384a;

        public b() {
        }

        @Override // miuix.appcompat.internal.view.menu.action.a.d
        public final void e(boolean z4) {
            a aVar = a.this;
            i iVar = aVar.f25296h;
            if (iVar instanceof PhoneActionMenuView) {
                ((PhoneActionMenuView) iVar).p(aVar.f25381w);
            }
        }

        @Override // miuix.appcompat.internal.view.menu.action.a.d
        public final boolean f() {
            a aVar = a.this;
            i iVar = aVar.f25296h;
            if (iVar instanceof PhoneActionMenuView) {
                return ((PhoneActionMenuView) iVar).r(aVar.f25381w);
            }
            return false;
        }

        @Override // miuix.appcompat.internal.view.menu.action.a.d
        public final void g(miuix.appcompat.internal.view.menu.d dVar) {
            a aVar = a.this;
            i iVar = aVar.f25296h;
            if (iVar instanceof PhoneActionMenuView) {
                PhoneActionMenuView phoneActionMenuView = (PhoneActionMenuView) iVar;
                ExpandedMenuView expandedMenuView = null;
                if (dVar != null) {
                    dVar.j();
                    if (dVar.f25423j.size() > 0) {
                        if (this.f25384a == null) {
                            Context context = aVar.b;
                            miuix.appcompat.internal.view.menu.c cVar = new miuix.appcompat.internal.view.menu.c(aVar.f25373n, aVar.f25372m);
                            cVar.f25410a = context;
                            cVar.b = LayoutInflater.from(context);
                            this.f25384a = cVar;
                        }
                        dVar.c(this.f25384a);
                        miuix.appcompat.internal.view.menu.c cVar2 = this.f25384a;
                        ViewGroup viewGroup = (ViewGroup) aVar.f25296h;
                        if (cVar2.f25414h == null) {
                            cVar2.f25414h = cVar2.new a();
                        }
                        if (!cVar2.f25414h.isEmpty()) {
                            if (cVar2.d == null) {
                                ExpandedMenuView expandedMenuView2 = (ExpandedMenuView) cVar2.b.inflate(cVar2.f25412f, viewGroup, false);
                                cVar2.d = expandedMenuView2;
                                expandedMenuView2.setAdapter((ListAdapter) cVar2.f25414h);
                                cVar2.d.setOnItemClickListener(cVar2);
                            }
                            expandedMenuView = cVar2.d;
                        }
                    }
                }
                phoneActionMenuView.setOverflowMenuView(expandedMenuView);
            }
        }

        @Override // miuix.appcompat.internal.view.menu.action.a.d
        public final boolean isShowing() {
            i iVar = a.this.f25296h;
            if (!(iVar instanceof PhoneActionMenuView)) {
                return false;
            }
            PhoneActionMenuView.a aVar = ((PhoneActionMenuView) iVar).f25311j;
            return aVar == PhoneActionMenuView.a.b || aVar == PhoneActionMenuView.a.f25327c;
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f25385a;

        public c(d dVar) {
            this.f25385a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            View view = (View) aVar.f25296h;
            if (view != null && view.getWindowToken() != null) {
                d dVar = this.f25385a;
                if (dVar.f()) {
                    aVar.f25376q = dVar;
                }
            }
            aVar.f25380u = null;
        }
    }

    public interface d {
        void e(boolean z4);

        boolean f();

        void g(miuix.appcompat.internal.view.menu.d dVar);

        boolean isShowing();
    }

    public class e extends g implements d {
        public e(Context context, miuix.appcompat.internal.view.menu.d dVar, View view, View view2) {
            super(context, dVar, view, view2, true);
            TypedValue typedValueJ = Zh.d.j(context, C3113a.c.overflowMenuMaxHeight);
            int dimensionPixelSize = (typedValueJ == null || typedValueJ.type != 5) ? 0 : typedValueJ.resourceId > 0 ? context.getResources().getDimensionPixelSize(typedValueJ.resourceId) : TypedValue.complexToDimensionPixelSize(typedValueJ.data, context.getResources().getDisplayMetrics());
            if (dimensionPixelSize > 0) {
                this.f25469l = dimensionPixelSize;
            }
            this.f25467j = a.this.f25382x;
            this.f25468k = C3113a.j.miuix_appcompat_overflow_popup_menu_item_layout;
            a.this.l(view);
        }

        @Override // miuix.appcompat.internal.view.menu.g, miuix.appcompat.internal.view.menu.action.a.d
        public final void e(boolean z4) {
            super.e(z4);
            View view = a.this.f25368i;
            if (view != null) {
                view.setSelected(false);
            }
        }

        @Override // miuix.appcompat.internal.view.menu.action.a.d
        public final void g(miuix.appcompat.internal.view.menu.d dVar) {
        }

        @Override // miuix.appcompat.internal.view.menu.g, android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            super.onDismiss();
            a aVar = a.this;
            aVar.f25293c.close();
            aVar.f25376q = null;
        }
    }

    public class f implements h.a {
        public f() {
        }

        @Override // miuix.appcompat.internal.view.menu.h.a
        public final void a(miuix.appcompat.internal.view.menu.d dVar, boolean z4) {
            if (dVar instanceof j) {
                ((j) dVar).f25472y.d(false);
            }
        }

        @Override // miuix.appcompat.internal.view.menu.h.a
        public final boolean b(j jVar) {
            if (jVar == null) {
                return false;
            }
            jVar.f25473z.getClass();
            a.this.getClass();
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a(Context context, ActionBarOverlayLayout actionBarOverlayLayout, int i10, int i11, int i12, int i13) {
        this.f25292a = context;
        this.d = LayoutInflater.from(context);
        this.f25294f = i10;
        this.f25295g = i11;
        this.f25375p = R.attr.actionOverflowButtonStyle;
        new SparseBooleanArray();
        this.f25382x = new f();
        this.f25373n = i12;
        this.f25372m = i13;
        this.f25381w = actionBarOverlayLayout;
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final void a(miuix.appcompat.internal.view.menu.d dVar, boolean z4) {
        n(true);
        h.a aVar = this.e;
        if (aVar != null) {
            aVar.a(dVar, z4);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:68:0x007d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:71:0x0020 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:0x0020 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:78:0x007d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:80:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [miuix.appcompat.internal.view.menu.i] */
    /* JADX WARN: Type inference failed for: r0v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    /* JADX WARN: Type inference failed for: r0v28, types: [int] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r4v2, types: [miuix.appcompat.internal.view.menu.i] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r6v9, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r9v0, types: [miuix.appcompat.internal.view.menu.a, miuix.appcompat.internal.view.menu.action.a] */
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
    @Override // miuix.appcompat.internal.view.menu.h
    public final void b() {
        ?? r02 = this.f25296h;
        ?? r12 = (ViewGroup) r02;
        ArrayList<miuix.appcompat.internal.view.menu.f> arrayList = null;
        boolean z4 = false;
        if (r12 != 0) {
            ?? D10 = r02.d();
            miuix.appcompat.internal.view.menu.d dVar = this.f25293c;
            if (dVar != null) {
                dVar.j();
                for (miuix.appcompat.internal.view.menu.f fVar : this.f25293c.m()) {
                    if (fVar != null && (fVar.f25453r & 32) == 32) {
                        ?? childAt = r12.getChildAt(D10);
                        miuix.appcompat.internal.view.menu.f itemData = childAt instanceof i.a ? ((i.a) childAt).getItemData() : null;
                        View viewG = g(fVar, childAt, r12);
                        if (fVar != itemData) {
                            viewG.setPressed(false);
                        }
                        if (viewG != childAt) {
                            ViewGroup viewGroup = (ViewGroup) viewG.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(viewG);
                            }
                            ((ViewGroup) this.f25296h).addView(viewG, D10);
                        }
                        ViewCompat.setAccessibilityDelegate(viewG, new C3798e());
                        View viewFindViewById = viewG.findViewById(C3113a.h.action_menu_item_child_icon);
                        if (viewFindViewById != null) {
                            fVar.f25457v = viewFindViewById;
                        }
                        fVar.f25456u = viewG;
                        fVar.a();
                        D10++;
                    }
                }
            }
            while (D10 < r12.getChildCount()) {
                if (!this.f25296h.b(D10)) {
                    D10++;
                }
            }
        }
        if (this.f25296h == null) {
            return;
        }
        miuix.appcompat.internal.view.menu.d dVar2 = this.f25293c;
        if (dVar2 != null) {
            dVar2.j();
            arrayList = dVar2.f25423j;
        }
        if (this.f25369j && arrayList != null) {
            int size = arrayList.size();
            if (size == 1) {
                z4 = !arrayList.get(0).f25459x;
            } else if (size > 0) {
                z4 = true;
            }
        }
        if (z4) {
            View view = this.f25368i;
            if (view == null) {
                this.f25368i = e(this.f25292a);
            } else {
                view.setTranslationY(0.0f);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f25368i.getParent();
            if (viewGroup2 != this.f25296h) {
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.f25368i);
                }
                miuix.appcompat.internal.view.menu.action.b bVar = (miuix.appcompat.internal.view.menu.action.b) this.f25296h;
                View view2 = this.f25368i;
                bVar.addView(view2, bVar.j(view2));
            }
        } else {
            View view3 = this.f25368i;
            if (view3 != null) {
                Object parent = view3.getParent();
                Object obj = this.f25296h;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f25368i);
                }
            }
        }
        ((miuix.appcompat.internal.view.menu.action.b) this.f25296h).setOverflowReserved(this.f25369j);
        if (r()) {
            return;
        }
        k().g(this.f25293c);
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final void d(Context context, miuix.appcompat.internal.view.menu.d dVar) {
        this.b = context;
        LayoutInflater.from(context);
        this.f25293c = dVar;
        context.getResources();
        C3726a.a(context);
        if (!this.f25370k) {
            this.f25369j = true;
        }
        if (!this.f25374o) {
            this.f25371l = f();
        }
        if (!this.f25369j) {
            this.f25368i = null;
        } else if (this.f25368i == null) {
            this.f25368i = e(this.f25292a);
        }
    }

    public View e(Context context) {
        Ah.d dVar = new Ah.d(context, this.f25375p);
        dVar.b = new T1(this);
        return dVar;
    }

    public int f() {
        Context context = this.b;
        if (context != null) {
            return Zh.d.i(C3113a.c.actionMenuItemLimit, context, 5);
        }
        return 5;
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final boolean flagActionItems() {
        ArrayList<miuix.appcompat.internal.view.menu.f> arrayListM = this.f25293c.m();
        int size = arrayListM.size();
        int i10 = this.f25371l;
        if (i10 < size) {
            i10--;
        }
        int i11 = 0;
        while (true) {
            boolean z4 = true;
            if (i11 >= size || i10 <= 0) {
                break;
            }
            miuix.appcompat.internal.view.menu.f fVar = arrayListM.get(i11);
            int i12 = fVar.f25454s;
            if ((i12 & 1) != 1 && (i12 & 2) != 2) {
                z4 = false;
            }
            if (z4) {
                fVar.f25453r |= 32;
            } else {
                fVar.f25453r &= -33;
            }
            if (z4) {
                i10--;
            }
            i11++;
        }
        while (i11 < size) {
            arrayListM.get(i11).f25453r &= -33;
            i11++;
        }
        return true;
    }

    public final View g(miuix.appcompat.internal.view.menu.f fVar, View view, ViewGroup viewGroup) {
        i.a aVar;
        View view2 = fVar.f25455t;
        View viewD = null;
        View view3 = view2 != null ? view2 : null;
        if (view3 == null || ((fVar.f25454s & 8) != 0 && view2 != null)) {
            boolean zO = o(view);
            Object obj = view;
            if (!zO) {
                obj = null;
            }
            if (obj instanceof i.a) {
                aVar = (i.a) obj;
            } else {
                Zh.c cVar = Zh.c.b;
                int i10 = this.f25295g;
                Integer numValueOf = Integer.valueOf(i10);
                if (viewGroup == null) {
                    cVar.getClass();
                } else {
                    HashMap<Integer, List<View>> map = cVar.f10630a;
                    List<View> list = map.get(numValueOf);
                    if (list == null || list.isEmpty()) {
                        viewD = androidx.appcompat.widget.a.d(viewGroup, i10, viewGroup, false);
                    } else {
                        View viewRemove = list.remove(0);
                        if (list.isEmpty()) {
                            map.remove(numValueOf);
                        }
                        viewD = viewRemove;
                    }
                }
                aVar = (i.a) viewD;
            }
            aVar.a(fVar);
            aVar.setItemInvoker((d.c) this.f25296h);
            view3 = (View) aVar;
        }
        view3.setVisibility(fVar.f25459x ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (!((miuix.appcompat.internal.view.menu.action.b) viewGroup).checkLayoutParams(layoutParams)) {
            view3.setLayoutParams(miuix.appcompat.internal.view.menu.action.b.h(layoutParams));
        }
        return view3;
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public boolean i(j jVar) {
        KeyEvent.Callback childAt;
        if (!jVar.hasVisibleItems()) {
            return false;
        }
        j jVar2 = jVar;
        while (jVar2.x() != this.f25293c) {
            jVar2 = (j) jVar2.x();
        }
        miuix.appcompat.internal.view.menu.f fVar = jVar2.f25473z;
        ViewGroup viewGroup = (ViewGroup) this.f25296h;
        if (viewGroup == null) {
            childAt = null;
        } else {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                childAt = viewGroup.getChildAt(i10);
                if ((childAt instanceof i.a) && ((i.a) childAt).getItemData() == fVar) {
                    break;
                }
            }
            childAt = null;
        }
        if (childAt == null && this.f25368i == null) {
            return false;
        }
        jVar.f25473z.getClass();
        C0346a c0346a = new C0346a(jVar);
        this.f25379t = c0346a;
        c0346a.c(null);
        h.a aVar = this.e;
        if (aVar == null) {
            return true;
        }
        aVar.b(jVar);
        return true;
    }

    @NonNull
    public final i j(ViewGroup viewGroup) {
        if (this.f25296h == null) {
            i iVar = (i) this.d.inflate(this.f25294f, viewGroup, false);
            this.f25296h = iVar;
            iVar.c(this.f25293c);
            b();
        }
        i iVar2 = this.f25296h;
        ((miuix.appcompat.internal.view.menu.action.b) iVar2).setPresenter(this);
        View view = this.f25383y;
        if (view != null && view.getParent() == null && (iVar2 instanceof ResponsiveActionMenuView)) {
            ResponsiveActionMenuView responsiveActionMenuView = (ResponsiveActionMenuView) iVar2;
            View view2 = this.f25383y;
            if (view2 == null) {
                responsiveActionMenuView.getClass();
            } else {
                responsiveActionMenuView.f25338f0 = view2;
                responsiveActionMenuView.addView(view2);
            }
        }
        return iVar2;
    }

    public d k() {
        if (r()) {
            return new e(this.b, this.f25293c, this.f25368i, this.f25381w);
        }
        if (this.f25377r == null) {
            this.f25377r = new b();
        }
        return this.f25377r;
    }

    public void l(View view) {
    }

    public final miuix.appcompat.internal.view.menu.f m() {
        if (this.f25378s == null) {
            this.f25378s = new miuix.appcompat.internal.view.menu.f(this.f25293c, 0, C3113a.h.more, 0, 0, this.b.getString(C3113a.k.more), 0);
        }
        return this.f25378s;
    }

    public final boolean n(boolean z4) {
        if (this.f25380u != null && this.f25296h != null) {
            this.f25368i.setSelected(false);
            ((View) this.f25296h).removeCallbacks(this.f25380u);
            this.f25380u = null;
            return true;
        }
        d dVar = this.f25376q;
        if (dVar == null) {
            return false;
        }
        boolean zIsShowing = dVar.isShowing();
        if (zIsShowing) {
            this.f25368i.setSelected(false);
        }
        this.f25376q.e(z4);
        return zIsShowing;
    }

    public boolean o(View view) {
        return view instanceof ActionMenuItemView;
    }

    public final boolean p() {
        d dVar = this.f25376q;
        return dVar != null && dVar.isShowing();
    }

    public final void q(int i10) {
        this.f25374o = true;
        int i11 = this.f25371l;
        this.f25371l = i10;
        miuix.appcompat.internal.view.menu.d dVar = this.f25293c;
        if (dVar == null || i11 == i10) {
            return;
        }
        dVar.p(true);
    }

    public final boolean r() {
        View view = this.f25368i;
        return (view == null || view.getParent() == null) ? false : true;
    }

    public final boolean s() {
        if (!this.f25369j || p() || this.f25293c == null || this.f25296h == null || this.f25380u != null || this.f25368i == null) {
            return false;
        }
        c cVar = new c(k());
        this.f25380u = cVar;
        ((View) this.f25296h).post(cVar);
        h.a aVar = this.e;
        if (aVar != null) {
            aVar.b(null);
        }
        this.f25368i.setSelected(true);
        return true;
    }

    public a(Context context, ActionBarOverlayLayout actionBarOverlayLayout, int i10, int i11) {
        this(context, actionBarOverlayLayout, i10, i11, 0, 0);
    }
}
