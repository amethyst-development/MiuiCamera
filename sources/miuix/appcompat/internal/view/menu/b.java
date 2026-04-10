package miuix.appcompat.internal.view.menu;

import Dh.e;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import java.util.HashMap;
import miuix.appcompat.internal.view.menu.h;

/* JADX INFO: loaded from: classes6.dex */
public class b implements e.c, View.OnKeyListener, PopupWindow.OnDismissListener, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f25402a;
    public Dh.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f25403c;
    public final View d;
    public final View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ch.e f25404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h.a f25405g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap f25407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HashMap f25408j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25406h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25409k = false;

    public b(Context context, d dVar, View view, View view2) {
        this.f25402a = context;
        this.f25403c = dVar;
        this.e = view;
        this.d = view2;
        dVar.c(this);
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final void a(d dVar, boolean z4) {
        if (dVar != this.f25403c) {
            return;
        }
        e(true);
        h.a aVar = this.f25405g;
        if (aVar != null) {
            aVar.a(dVar, z4);
        }
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final void b() {
        Ch.e eVar = this.f25404f;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final boolean c(f fVar) {
        return false;
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final void d(Context context, d dVar) {
    }

    public void e(boolean z4) {
        throw null;
    }

    public final boolean f() {
        View view = this.d;
        Context context = this.f25402a;
        Dh.e eVar = new Dh.e(context, view);
        this.b = eVar;
        eVar.c(8388693);
        Dh.e eVar2 = this.b;
        eVar2.f28911u = this;
        eVar2.f2008q0 = this;
        eVar2.f28891d0 = false;
        Ch.e eVar3 = new Ch.e(context, true);
        this.f25404f = eVar3;
        d dVar = this.f25403c;
        eVar3.f1804c = dVar.f25431r;
        eVar3.f1809h = this.f25409k;
        HashMap map = this.f25407i;
        if (map != null) {
            eVar3.c(map);
        }
        HashMap map2 = this.f25408j;
        if (map2 != null) {
            this.f25404f.d(map2);
        }
        this.f25404f.e(dVar);
        Dh.e eVar4 = this.b;
        Ch.e eVar5 = this.f25404f;
        eVar4.f2001j0.b = eVar5;
        boolean z4 = !eVar5.e.isEmpty();
        Dh.e eVar6 = this.b;
        eVar6.f2010s0 = z4;
        eVar6.setHorizontalOffset(0);
        this.b.setVerticalOffset(0);
        int i10 = this.f25406h;
        if (i10 > 0) {
            this.b.f28902l = i10;
        }
        this.b.E(this.e);
        this.b.getContentView().setOnKeyListener(this);
        return true;
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final boolean flagActionItems() {
        return false;
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final boolean h(f fVar) {
        return false;
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final boolean i(j jVar) {
        return true;
    }

    public final boolean isShowing() {
        Dh.e eVar = this.b;
        return (eVar == null || !eVar.isShowing() || this.b.f28892e0) ? false : true;
    }

    public final void j() {
        HashMap map;
        Ch.e eVar = this.f25404f;
        if (eVar != null) {
            HashMap map2 = this.f25407i;
            if (map2 != null && (map = eVar.f1808g) != null) {
                for (Integer num : map.keySet()) {
                    num.getClass();
                    Boolean bool = (Boolean) map.get(num);
                    if (bool != null) {
                        map2.put(num, bool);
                    }
                }
            }
            Ch.e eVar2 = this.f25404f;
            HashMap map3 = this.f25408j;
            if (map3 == null) {
                eVar2.getClass();
                return;
            }
            HashMap map4 = eVar2.f1810i;
            if (map4 == null) {
                return;
            }
            for (Integer num2 : map4.keySet()) {
                num2.getClass();
                Boolean[] boolArr = (Boolean[]) map4.get(num2);
                Boolean[] boolArr2 = new Boolean[boolArr.length];
                System.arraycopy(boolArr, 0, boolArr2, 0, boolArr.length);
                map3.put(num2, boolArr2);
            }
        }
    }

    public void onDismiss() {
        j();
        this.b = null;
        this.f25403c.close();
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        e(false);
        return true;
    }

    @Override // Dh.e.c
    public final void onMenuItemClick(MenuItem menuItem) {
        this.f25403c.q(menuItem, 0);
    }
}
