package Dh;

import Dh.n;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import com.android.internal.view.menu.MenuBuilder;
import java.util.ArrayList;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2083a;
    public final miuix.appcompat.internal.view.menu.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f2084c;
    public final a d;
    public b e;

    public class a extends bi.n {
        public a(Context context) {
            super(context, null);
            bi.j jVar = new bi.j();
            jVar.f11590a = LayoutInflater.from(context);
            jVar.b = new ArrayList<>();
            this.f11595i0 = jVar;
            o(jVar);
            this.f28913x = new AdapterView.OnItemClickListener() { // from class: bi.k
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                    final n.a aVar = this.f11592a;
                    MenuItem menuItem = aVar.f11595i0.b.get(i10);
                    if (menuItem.hasSubMenu()) {
                        final SubMenu subMenu = menuItem.getSubMenu();
                        aVar.f28911u = new PopupWindow.OnDismissListener() { // from class: bi.m
                            @Override // android.widget.PopupWindow.OnDismissListener
                            public final void onDismiss() {
                                n.a aVar2 = aVar;
                                aVar2.f28911u = null;
                                j jVar2 = aVar2.f11595i0;
                                ArrayList<MenuItem> arrayList = jVar2.b;
                                arrayList.clear();
                                SubMenu subMenu2 = subMenu;
                                if (subMenu2 != null) {
                                    int size = subMenu2.size();
                                    for (int i11 = 0; i11 < size; i11++) {
                                        MenuItem item = subMenu2.getItem(i11);
                                        if (item.isVisible()) {
                                            arrayList.add(item);
                                        }
                                    }
                                }
                                jVar2.notifyDataSetChanged();
                                aVar2.showAsDropDown(aVar2.f11596j0);
                            }
                        };
                    } else {
                        n.b bVar = Dh.n.this.e;
                        if (bVar != null) {
                            bVar.onMenuItemClick(menuItem);
                        }
                    }
                    aVar.dismiss();
                }
            };
            this.f28911u = new bi.l(this, 0);
        }
    }

    public interface b {
        void onMenuItemClick(MenuItem menuItem);
    }

    public n(@NonNull Context context, @NonNull View view, int i10) {
        if (i10 == 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C3113a.m.miuiPopupMenu, C3113a.c.miuiPopupMenuStyle, 0);
            try {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.miuiPopupMenu_miuiPopupTheme, 0);
                typedArrayObtainStyledAttributes.recycle();
                i10 = resourceId;
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        if (i10 != 0) {
            this.f2083a = new ContextThemeWrapper(context, i10);
        } else {
            this.f2083a = context;
        }
        this.f2084c = view;
        this.b = new miuix.appcompat.internal.view.menu.d(this.f2083a);
        this.d = new a(this.f2083a);
    }

    public final Menu a() {
        return this.b;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(int i10, int i11) {
        a aVar = this.d;
        MenuBuilder menuBuilder = this.b;
        bi.j jVar = aVar.f11595i0;
        ArrayList<MenuItem> arrayList = jVar.b;
        arrayList.clear();
        if (menuBuilder != null) {
            int size = menuBuilder.size();
            for (int i12 = 0; i12 < size; i12++) {
                MenuItem item = menuBuilder.getItem(i12);
                if (item.isVisible()) {
                    arrayList.add(item);
                }
            }
        }
        jVar.notifyDataSetChanged();
        aVar.setHorizontalOffset(i10);
        aVar.setVerticalOffset(i11);
        aVar.showAsDropDown(this.f2084c);
    }
}
