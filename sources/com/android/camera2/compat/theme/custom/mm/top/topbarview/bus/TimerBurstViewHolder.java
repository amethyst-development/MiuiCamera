package com.android.camera2.compat.theme.custom.mm.top.topbarview.bus;

import Y.d;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.TimerBurstView;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public class TimerBurstViewHolder extends TopBarViewHolder {
    public TimerBurstViewHolder(@NonNull View view) {
        super(view);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarViewHolder
    public void updateView(h hVar) {
        View view = this.itemView;
        if (view instanceof TimerBurstView) {
            TimerBurstView timerBurstView = (TimerBurstView) view;
            if (hVar != null) {
                String str = hVar.f27840k;
                if (!TextUtils.isEmpty(str)) {
                    timerBurstView.setTexts(str.split(";"));
                }
                int iA = d.f10231c.a(R.color.top_config_color_mm, hVar.f27843n);
                timerBurstView.setTextColor(iA, !Y.a.f10219f.b);
                timerBurstView.setColorFilter(Y.a.c(iA, true));
                if (hVar.f27839j == 0) {
                    timerBurstView.setVisibility(0);
                } else {
                    timerBurstView.setVisibility(8);
                }
            }
        }
    }
}
