package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface;

import Z2.c;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.recyclerview.SingleChoiceRecyclerView;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.textstyle.TextStyle;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class TypeFaceAdapter extends SingleChoiceRecyclerView.SingleChoiceRecyclerViewAdapter<c> {
    public ArrayList d;
    public LayoutInflater e;

    public TypeFaceAdapter() {
        throw null;
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.recyclerview.SingleChoiceRecyclerView.SingleChoiceRecyclerViewAdapter
    public final void e(SingleChoiceRecyclerView.SingleChoiceRecyclerViewAdapter.SingleChoiceViewHolder singleChoiceViewHolder, int i10) {
        c cVar = (c) singleChoiceViewHolder;
        TextStyle textStyle = (TextStyle) this.d.get(i10);
        boolean z4 = i10 == this.f15337a;
        cVar.getClass();
        int color = Global.getContext().getColor(R.color.on_primary);
        int color2 = Global.getContext().getColor(R.color.on_surface);
        int i11 = cVar.f10415c;
        ImageView imageView = cVar.e;
        ViewGroup viewGroup = cVar.d;
        if (i11 == 0) {
            viewGroup.setVisibility(0);
            int i12 = z4 ? color : color2;
            TextView textView = cVar.f10418h;
            textView.setTextColor(i12);
            textView.setTypeface(textStyle.f15345f);
            textView.setText(R.string.gp5);
        } else {
            viewGroup.setVisibility(0);
            viewGroup.setContentDescription((String) textStyle.f10413c);
            Glide.with(cVar.itemView).asBitmap().load((String) textStyle.d).apply((BaseRequestOptions<?>) c.f10414i).override(Integer.MIN_VALUE).listener(cVar.f10416f).into(imageView);
            cVar.f10417g.setStateImage(textStyle.f15346g);
        }
        if (!z4) {
            color = color2;
        }
        imageView.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        viewGroup.setSelected(z4);
    }

    @Override // com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.recyclerview.SingleChoiceRecyclerView.SingleChoiceRecyclerViewAdapter
    public final c f(ViewGroup viewGroup, int i10) {
        return new c(this.e.inflate(i10 == 0 ? R.layout.emq : R.layout.emp, viewGroup, false), i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.d;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        return !"type_local".equals((String) ((TextStyle) this.d.get(i10)).b) ? 1 : 0;
    }
}
