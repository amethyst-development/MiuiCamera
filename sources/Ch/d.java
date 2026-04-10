package Ch;

import android.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import miuix.androidbasewidget.widget.CheckedTextView;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class d extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f1803a;
    public LayoutInflater b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1804c;

    public class a {
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CheckedTextView f1805a;
        public ImageView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ImageView f1806c;
    }

    public h a(int i10) {
        return (h) this.f1803a.get(i10);
    }

    /* JADX DEBUG: Method merged with bridge method: getItem(I)Ljava/lang/Object; */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public miuix.appcompat.internal.view.menu.f getItem(int i10) {
        return ((h) this.f1803a.get(i10)).f1818a;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f1803a.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return ((h) this.f1803a.get(i10)).b;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i10) {
        return ((h) this.f1803a.get(i10)) instanceof g ? 1 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008a  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i10, View view, ViewGroup viewGroup) {
        b bVar;
        int itemViewType = getItemViewType(i10);
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                return null;
            }
            if (view != null && view.getTag().getClass() == a.class) {
                return view;
            }
            a aVar = new a();
            View viewInflate = this.b.inflate(C3113a.j.miuix_appcompat_popup_menu_divider, viewGroup, false);
            viewInflate.setTag(aVar);
            return viewInflate;
        }
        if (view == null || view.getTag().getClass() != b.class) {
            b bVar2 = new b();
            View viewInflate2 = this.b.inflate(C3113a.j.miuix_appcompat_hyper_popup_menu_item, viewGroup, false);
            bVar2.f1805a = (CheckedTextView) viewInflate2.findViewById(R.id.text1);
            bVar2.b = (ImageView) viewInflate2.findViewById(R.id.icon);
            bVar2.f1806c = (ImageView) viewInflate2.findViewById(C3113a.h.arrow);
            viewInflate2.setTag(bVar2);
            Zh.b.a(viewInflate2);
            bVar = bVar2;
            view = viewInflate2;
        } else {
            bVar = (b) view.getTag();
        }
        i iVar = (i) this.f1803a.get(i10);
        bVar.f1805a.setText(iVar.f1818a.e);
        bVar.f1805a.setChecked(iVar.a());
        if (this.f1804c) {
            miuix.appcompat.internal.view.menu.f fVar = iVar.f1818a;
            if (fVar.getIcon() != null) {
                bVar.b.setImageDrawable(fVar.getIcon());
                bVar.b.setVisibility(0);
            } else {
                bVar.b.setVisibility(8);
            }
        }
        bVar.f1806c.setVisibility((iVar.f1819c || iVar.e) ? 0 : 8);
        Zh.e.b(i10, view, this.f1803a.size());
        if (f.f1816a.equals(iVar.d)) {
            ViewCompat.setAccessibilityDelegate(view, new c(iVar));
        } else {
            CheckedTextView checkedTextView = bVar.f1805a;
            ViewCompat.setAccessibilityDelegate(view, new Ch.a(checkedTextView));
            ViewCompat.setAccessibilityDelegate(checkedTextView, new Ch.b());
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i10) {
        return getItemViewType(i10) == 0;
    }
}
