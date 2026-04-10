package com.android.camera2.compat.theme.custom.mm.top.topbarview.bus;

import Y.d;
import android.view.View;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughTextView;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public class StrikethroughTextViewHolder extends TopBarViewHolder {
    public StrikethroughTextViewHolder(View view) {
        super(view);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarViewHolder
    public void updateView(h hVar) {
        View view = this.itemView;
        if (view instanceof StrikethroughTextView) {
            StrikethroughTextView strikethroughTextView = (StrikethroughTextView) view;
            if (hVar != null) {
                strikethroughTextView.setText(hVar.f27840k);
                strikethroughTextView.setTextColor(d.f10231c.a(R.color.top_config_color_mm, hVar.f27843n));
            }
            if (hVar.f27839j == 0) {
                strikethroughTextView.setVisibility(0);
            } else {
                strikethroughTextView.setVisibility(8);
            }
        }
    }
}
