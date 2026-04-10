package miuix.appcompat.internal.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import miuix.animation.Folme;
import miuix.animation.IHoverStyle;
import miuix.animation.ITouchStyle;
import miuix.animation.base.AnimConfig;
import miuix.appcompat.internal.view.menu.i;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements h, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f25410a;
    public LayoutInflater b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f25411c;
    public ExpandedMenuView d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f25413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f25414h;

    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25415a = -1;

        public a() {
            a();
        }

        public final void a() {
            d dVar = c.this.f25411c;
            f fVar = dVar.f25435v;
            if (fVar != null) {
                dVar.j();
                ArrayList<f> arrayList = dVar.f25423j;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (arrayList.get(i10) == fVar) {
                        this.f25415a = i10;
                        return;
                    }
                }
            }
            this.f25415a = -1;
        }

        /* JADX DEBUG: Method merged with bridge method: getItem(I)Ljava/lang/Object; */
        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final f getItem(int i10) {
            c cVar = c.this;
            d dVar = cVar.f25411c;
            dVar.j();
            ArrayList<f> arrayList = dVar.f25423j;
            cVar.getClass();
            int i11 = this.f25415a;
            if (i11 >= 0 && i10 >= i11) {
                i10++;
            }
            return arrayList.get(i10);
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            c cVar = c.this;
            d dVar = cVar.f25411c;
            dVar.j();
            int size = dVar.f25423j.size();
            cVar.getClass();
            return this.f25415a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = c.this;
                view = cVar.b.inflate(cVar.e, viewGroup, false);
                ITouchStyle scale = Folme.useAt(view).touch().setTint(0).setScale(1.0f, new ITouchStyle.TouchType[0]);
                IHoverStyle effect = Folme.useAt(view).hover().setTint(0).setEffect(IHoverStyle.HoverEffect.NORMAL);
                if (Zh.d.d(view.getContext(), C3113a.c.isLightTheme, true)) {
                    scale.setBackgroundColor(335544320);
                    effect.setBackgroundColor(335544320);
                } else {
                    scale.setBackgroundColor(620756991);
                    effect.setBackgroundColor(620756991);
                }
                scale.handleTouchOf(view, new AnimConfig[0]);
                effect.handleHoverOf(view, new AnimConfig[0]);
            }
            ((i.a) view).a(getItem(i10));
            return view;
        }

        @Override // android.widget.BaseAdapter
        public final void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(int i10, int i11) {
        this.e = i11;
        this.f25412f = i10;
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final void a(d dVar, boolean z4) {
        e eVar = this.f25413g;
        if (eVar != null) {
            eVar.a(dVar, z4);
        }
    }

    @Override // miuix.appcompat.internal.view.menu.h
    public final void b() {
        a aVar = this.f25414h;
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
        if (this.f25410a != null) {
            this.f25410a = context;
            if (this.b == null) {
                this.b = LayoutInflater.from(context);
            }
        }
        d dVar2 = this.f25411c;
        if (dVar2 != null) {
            dVar2.s(this);
        }
        this.f25411c = dVar;
        a aVar = this.f25414h;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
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
        if (!jVar.hasVisibleItems()) {
            return false;
        }
        new e(jVar).c(null);
        e eVar = this.f25413g;
        if (eVar == null) {
            return true;
        }
        eVar.b(jVar);
        return true;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f25411c.q(this.f25414h.getItem(i10), 0);
    }
}
