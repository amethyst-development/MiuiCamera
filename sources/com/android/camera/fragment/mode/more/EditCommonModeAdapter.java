package com.android.camera.fragment.mode.more;

import Y.a;
import Y.d;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.mode.more.BaseEditCommonModeAdapter;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public class EditCommonModeAdapter extends BaseEditCommonModeAdapter {

    public class ModeSelectViewHolder extends BaseEditCommonModeAdapter.BaseModeSelectViewHolder {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final View f14400c;

        public ModeSelectViewHolder(@NonNull EditCommonModeAdapter editCommonModeAdapter, View view, int i10) {
            super(editCommonModeAdapter, view, i10);
            if (i10 != 0 && i10 != 10) {
                editCommonModeAdapter.g(i10, view);
                return;
            }
            View viewFindViewById = view.findViewById(R.id.mode_select_edit_item);
            this.f14400c = viewFindViewById;
            TextView textView = (TextView) view.findViewById(R.id.mode_select_edit_item_text);
            boolean z4 = editCommonModeAdapter.e;
            int i11 = R.color.more_mode_edit_common_list_text_color;
            if (z4) {
                textView.setTextColor(editCommonModeAdapter.f14397c.getResources().getColor(i10 == 10 ? R.color.more_mode_edit_common_list_disabled_text_color : i11));
                return;
            }
            boolean zH = a.f10219f.h();
            textView.setTextColor(d.f10231c.a(i10 == 10 ? R.color.more_mode_edit_common_list_disabled_text_color : i11, zH));
            d.f10231c.c(viewFindViewById, R.drawable.bg_common_mode_edit_bg, R.color.more_mode_item_edit_bg_color, zH);
        }
    }

    public EditCommonModeAdapter() {
        throw null;
    }

    /* JADX DEBUG: Method merged with bridge method: f(Landroid/view/ViewGroup;I)Lcom/android/camera/fragment/mode/more/BaseEditCommonModeAdapter$BaseModeSelectViewHolder; */
    /* JADX DEBUG: Method merged with bridge method: onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder; */
    @Override // com.android.camera.fragment.mode.more.BaseEditCommonModeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final ModeSelectViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        if (i10 == 1 || i10 == 2) {
            View view = new View(this.f14397c);
            Log.d("EditCommonModeAdapter", "[onCreateViewHolder] h&f", new Object[0]);
            return new ModeSelectViewHolder(this, view, i10);
        }
        View viewD = androidx.appcompat.widget.a.d(viewGroup, R.layout.ejv, viewGroup, false);
        viewD.setOnLongClickListener(this.b);
        return new ModeSelectViewHolder(this, viewD, i10);
    }
}
