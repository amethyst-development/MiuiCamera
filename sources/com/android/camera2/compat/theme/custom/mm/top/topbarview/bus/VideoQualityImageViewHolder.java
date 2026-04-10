package com.android.camera2.compat.theme.custom.mm.top.topbarview.bus;

import Y.d;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.VideoQualityImageView;
import com.xiaomi.onetrack.util.ab;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public class VideoQualityImageViewHolder extends TopBarViewHolder {
    public VideoQualityImageViewHolder(@NonNull View view) {
        super(view);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarViewHolder
    public void updateView(h hVar) {
        View view = this.itemView;
        if (view instanceof VideoQualityImageView) {
            VideoQualityImageView videoQualityImageView = (VideoQualityImageView) view;
            int iA = d.f10231c.a(R.color.top_config_color_mm, hVar.f27843n);
            videoQualityImageView.setColorFilter(Y.a.c(iA, true), iA);
            int[] iArr = hVar.b;
            String[] strArr = hVar.f27834c;
            if (iArr == null || iArr.length < 2) {
                return;
            }
            videoQualityImageView.setStartImageRes(iArr[0]);
            videoQualityImageView.setEndImageRes(iArr[1]);
            if (strArr == null || strArr.length != 2) {
                return;
            }
            videoQualityImageView.setStartImageContentDescription(this.itemView.getResources().getString(R.string.fdc) + ab.b + strArr[0]);
            videoQualityImageView.setEndImageContentDescription(this.itemView.getResources().getString(R.string.fdk) + ab.b + strArr[1]);
        }
    }
}
