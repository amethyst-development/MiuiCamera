package com.android.camera2.compat.theme.custom.mm.top.topbarview.bus;

import Y.d;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.VideoQualityTextView;
import com.xiaomi.onetrack.util.ab;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public class VideoQualityTextViewHolder extends TopBarViewHolder {
    public VideoQualityTextViewHolder(@NonNull View view) {
        super(view);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarViewHolder
    public void updateView(h hVar) {
        View view = this.itemView;
        if (view instanceof VideoQualityTextView) {
            VideoQualityTextView videoQualityTextView = (VideoQualityTextView) view;
            videoQualityTextView.setTextColor(d.f10231c.a(R.color.top_config_color_mm, hVar.f27843n));
            if (TextUtils.isEmpty(hVar.f27840k)) {
                return;
            }
            videoQualityTextView.setTexts(hVar.f27840k.split(ab.b));
        }
    }
}
