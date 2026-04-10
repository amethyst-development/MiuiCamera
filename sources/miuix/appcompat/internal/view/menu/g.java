package miuix.appcompat.internal.view.menu;

import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.PopupWindow;
import java.util.ArrayList;
import miuix.appcompat.internal.view.menu.h;
import miuix.appcompat.internal.view.menu.i;
import oh.C3113a;
import ui.C3440h;

/* JADX INFO: loaded from: classes6.dex */
public class g implements AdapterView.OnItemClickListener, View.OnKeyListener, PopupWindow.OnDismissListener, h {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f25460m = C3113a.j.miuix_appcompat_popup_menu_item_layout;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25461a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LayoutInflater f25462c;
    public C3440h d;
    public final d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f25463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f25464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f25465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f25466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h.a f25467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f25468k = f25460m;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25469l = 0;

    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f25470a;
        public int b = -1;

        public a(d dVar) {
            this.f25470a = dVar;
            a();
        }

        public final void a() {
            d dVar = g.this.e;
            f fVar = dVar.f25435v;
            if (fVar != null) {
                dVar.j();
                ArrayList<f> arrayList = dVar.f25423j;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (arrayList.get(i10) == fVar) {
                        this.b = i10;
                        return;
                    }
                }
            }
            this.b = -1;
        }

        /* JADX DEBUG: Method merged with bridge method: getItem(I)Ljava/lang/Object; */
        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final f getItem(int i10) {
            ArrayList<f> arrayListM;
            boolean z4 = g.this.f25465h;
            d dVar = this.f25470a;
            if (z4) {
                dVar.j();
                arrayListM = dVar.f25423j;
            } else {
                arrayListM = dVar.m();
            }
            int i11 = this.b;
            if (i11 >= 0 && i10 >= i11) {
                i10++;
            }
            return arrayListM.get(i10);
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            ArrayList<f> arrayListM;
            boolean z4 = g.this.f25465h;
            d dVar = this.f25470a;
            if (z4) {
                dVar.j();
                arrayListM = dVar.f25423j;
            } else {
                arrayListM = dVar.m();
            }
            return this.b < 0 ? arrayListM.size() : arrayListM.size() - 1;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            g gVar = g.this;
            if (view == null) {
                view = gVar.f25462c.inflate(gVar.f25468k, viewGroup, false);
                Zh.b.a(view);
            }
            Zh.e.b(i10, view, getCount());
            i.a aVar = (i.a) view;
            if (gVar.f25461a) {
                ((ListMenuItemView) view).setForceShowIcon(true);
            }
            aVar.a(getItem(i10));
            return view;
        }

        @Override // android.widget.BaseAdapter
        public final void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public g(Context context, d dVar, View view, View view2, boolean z4) {
        this.b = context;
        this.f25462c = LayoutInflater.from(context);
        this.e = dVar;
        this.f25465h = z4;
        this.f25464g = view;
        this.f25463f = view2;
        dVar.c(this);
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final void a(d dVar, boolean z4) {
        if (dVar != this.e) {
            return;
        }
        e(true);
        h.a aVar = this.f25467j;
        if (aVar != null) {
            aVar.a(dVar, z4);
        }
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final void b() {
        a aVar = this.f25466i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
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
        if (isShowing()) {
            this.d.dismiss();
        }
    }

    public final boolean f() {
        C3440h c3440h = new C3440h(this.b, this.f25463f);
        this.d = c3440h;
        c3440h.c(81);
        C3440h c3440h2 = this.d;
        c3440h2.f28911u = this;
        c3440h2.f28913x = this;
        a aVar = new a(this.e);
        this.f25466i = aVar;
        this.d.o(aVar);
        this.d.setHorizontalOffset(0);
        this.d.setVerticalOffset(0);
        int i10 = this.f25469l;
        if (i10 > 0) {
            this.d.f28902l = i10;
        }
        C3440h c3440h3 = this.d;
        View view = this.f25464g;
        if (!c3440h3.m(view)) {
            return true;
        }
        C3440h c3440h4 = this.d;
        c3440h4.c(81);
        c3440h4.showAsDropDown(view);
        this.d.f28893f.setOnKeyListener(this);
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
        boolean z4 = false;
        if (!jVar.hasVisibleItems()) {
            return false;
        }
        g gVar = new g(this.b, jVar, this.f25464g, this.f25463f, false);
        gVar.f25467j = this.f25467j;
        int size = jVar.f25419f.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            MenuItem item = jVar.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z4 = true;
                break;
            }
            i10++;
        }
        gVar.f25461a = z4;
        gVar.f();
        h.a aVar = this.f25467j;
        if (aVar != null) {
            aVar.b(jVar);
        }
        return true;
    }

    public final boolean isShowing() {
        C3440h c3440h = this.d;
        return (c3440h == null || !c3440h.isShowing() || this.d.f28892e0) ? false : true;
    }

    public void onDismiss() {
        this.d = null;
        this.e.close();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        a aVar = this.f25466i;
        aVar.f25470a.q(aVar.getItem(i10), 0);
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        e(false);
        return true;
    }
}
