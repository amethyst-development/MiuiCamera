package miuix.appcompat.internal.view.menu.action;

import Zh.h;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import miuix.appcompat.internal.view.menu.f;
import miuix.appcompat.internal.view.menu.g;
import miuix.appcompat.internal.view.menu.j;
import oh.C3113a;
import zh.C3798e;

/* JADX INFO: loaded from: classes6.dex */
public class c extends miuix.appcompat.internal.view.menu.action.a {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public f f25392V;

    public class a extends g {
        public a(Context context, j jVar, View view, View view2) {
            super(context, jVar, view, view2, true);
            this.f25467j = c.this.f25382x;
            this.f25468k = C3113a.j.miuix_appcompat_overflow_popup_menu_item_layout;
        }

        @Override // miuix.appcompat.internal.view.menu.g, miuix.appcompat.internal.view.menu.action.a.d
        public final void e(boolean z4) {
            super.e(z4);
            View view = c.this.f25368i;
            if (view != null) {
                view.setSelected(false);
            }
        }

        @Override // miuix.appcompat.internal.view.menu.g, android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            super.onDismiss();
            c.this.f25293c.close();
        }
    }

    @Override // miuix.appcompat.internal.view.menu.action.a
    public final View e(Context context) {
        ViewGroup viewGroup = (ViewGroup) this.f25296h;
        if (viewGroup == null) {
            return null;
        }
        miuix.appcompat.internal.view.menu.d dVar = this.f25293c;
        int i10 = C3113a.h.more;
        f fVar = new f(dVar, 0, i10, 0, 0, context.getString(C3113a.k.more), 2);
        this.f25293c.w();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{C3113a.c.endActionMoreButtonIcon});
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        fVar.setIcon(drawable);
        fVar.f25452q = new MenuItem.OnMenuItemClickListener() { // from class: Ah.c
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                miuix.appcompat.internal.view.menu.action.c cVar = this.f1001a;
                miuix.appcompat.internal.view.menu.d dVar2 = cVar.f25293c;
                if (dVar2 != null) {
                    dVar2.f(dVar2.l(), cVar.m());
                }
                if (cVar.f25368i.isSelected()) {
                    cVar.n(true);
                } else {
                    cVar.s();
                }
                return true;
            }
        };
        this.f25293c.f25429p = false;
        View viewG = g(fVar, null, viewGroup);
        viewG.setId(i10);
        this.f25392V = fVar;
        ViewCompat.setAccessibilityDelegate(viewG, new C3798e());
        View viewFindViewById = viewG.findViewById(C3113a.h.action_menu_item_child_icon);
        if (viewFindViewById != null) {
            fVar.f25457v = viewFindViewById;
        }
        fVar.f25456u = viewG;
        return viewG;
    }

    @Override // miuix.appcompat.internal.view.menu.action.a
    public final int f() {
        Context context = this.b;
        if (context != null) {
            return context.getResources().getInteger(C3113a.i.action_bar_end_menu_max_item_count);
        }
        return 5;
    }

    @Override // miuix.appcompat.internal.view.menu.action.a, miuix.appcompat.internal.view.menu.h
    public final boolean i(j jVar) {
        if (!jVar.hasVisibleItems()) {
            return false;
        }
        new a(this.b, jVar, this.f25368i, this.f25381w).f();
        return true;
    }

    @Override // miuix.appcompat.internal.view.menu.action.a
    public final void l(View view) {
        h.c(view);
    }

    @Override // miuix.appcompat.internal.view.menu.action.a
    public final boolean o(View view) {
        if (view == null) {
            return false;
        }
        f fVar = this.f25392V;
        return (view instanceof EndActionMenuItemView) && !(fVar != null && fVar.f25456u == view);
    }
}
