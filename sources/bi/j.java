package bi;

import android.R;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LayoutInflater f11590a;
    public ArrayList<MenuItem> b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ImageView f11591a;
        public TextView b;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i10) {
        return this.b.get(i10);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f11590a.inflate(C3113a.j.miuix_appcompat_popup_menu_item, viewGroup, false);
            a aVar = new a();
            aVar.f11591a = (ImageView) view.findViewById(R.id.icon);
            aVar.b = (TextView) view.findViewById(R.id.text1);
            view.setTag(C3113a.h.tag_popup_menu_item, aVar);
            Zh.b.a(view);
        }
        Zh.e.a(i10, view, this.b.size());
        Object tag = view.getTag(C3113a.h.tag_popup_menu_item);
        if (tag != null) {
            a aVar2 = (a) tag;
            MenuItem menuItem = this.b.get(i10);
            if (menuItem.getIcon() != null) {
                aVar2.f11591a.setImageDrawable(menuItem.getIcon());
                aVar2.f11591a.setVisibility(0);
            } else {
                aVar2.f11591a.setVisibility(8);
            }
            aVar2.b.setText(menuItem.getTitle());
        }
        return view;
    }
}
