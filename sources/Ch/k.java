package Ch;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends d {
    public View d;
    public final HashMap e;

    public k(@NonNull LayoutInflater layoutInflater, @NonNull ArrayList arrayList, @NonNull HashMap map) {
        this.b = layoutInflater;
        this.f1803a = arrayList;
        this.e = map;
    }

    @Override // Ch.d, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i10, view, viewGroup);
        if (i10 == 0) {
            view2.setId(C3113a.h.tag_secondary_popup_menu_item_head);
            this.d = view2;
        }
        return view2;
    }
}
