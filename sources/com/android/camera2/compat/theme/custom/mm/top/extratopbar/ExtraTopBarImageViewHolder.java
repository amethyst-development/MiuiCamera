package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import android.view.View;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public class ExtraTopBarImageViewHolder extends ExtraTopBarViewHolder {
    public ExtraTopBarImageViewHolder(View view) {
        super(view);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.extratopbar.ExtraTopBarViewHolder
    public void updateView(h hVar) {
        View view = this.itemView;
        if (view instanceof StrikethroughImageView) {
            StrikethroughImageView strikethroughImageView = (StrikethroughImageView) view;
            if (hVar == null) {
                strikethroughImageView.clearColorFilter();
                strikethroughImageView.clear();
                strikethroughImageView.setVisibility(0);
                return;
            }
            int i10 = hVar.f27833a;
            boolean z4 = hVar.f27843n;
            strikethroughImageView.setColorFilter(Y.a.c(hVar.f27837h ? o.x() : Y.d.f10231c.a(R.color.top_config_color_mm, z4), z4));
            strikethroughImageView.setImageResource(i10);
            int i11 = hVar.f27835f;
            if (i11 > 0) {
                strikethroughImageView.setContentDescription(strikethroughImageView.getResources().getString(i11));
            }
            if (hVar.f27839j == 0) {
                strikethroughImageView.setVisibility(0);
            } else {
                strikethroughImageView.setVisibility(8);
            }
        }
    }
}
