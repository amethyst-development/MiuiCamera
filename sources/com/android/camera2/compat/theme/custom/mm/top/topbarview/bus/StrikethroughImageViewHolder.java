package com.android.camera2.compat.theme.custom.mm.top.topbarview.bus;

import Y.d;
import android.annotation.SuppressLint;
import android.view.View;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public class StrikethroughImageViewHolder extends TopBarViewHolder {
    private static final String TAG = "StrikethroughImageViewHolder";

    public StrikethroughImageViewHolder(View view) {
        super(view);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarViewHolder
    @SuppressLint({"WrongConstant"})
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
            if (i10 < 0) {
                Log.w(TAG, "configItem=%d,newImageResourceId=%s, topItemResource:%s", Integer.valueOf(this.configItem), Integer.valueOf(i10), hVar);
                return;
            }
            strikethroughImageView.setColorFilter(Y.a.c(hVar.f27837h ? o.x() : d.f10231c.a(R.color.top_config_color_mm, hVar.f27843n), true));
            strikethroughImageView.setImageResource(i10);
            int itemViewVisibility = getItemViewVisibility();
            if (itemViewVisibility >= 0) {
                strikethroughImageView.setVisibility(itemViewVisibility);
            } else if (hVar.f27839j == 0) {
                strikethroughImageView.setVisibility(0);
            } else {
                strikethroughImageView.setVisibility(8);
            }
        }
    }
}
