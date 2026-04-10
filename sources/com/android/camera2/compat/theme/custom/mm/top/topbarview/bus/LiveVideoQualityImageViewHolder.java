package com.android.camera2.compat.theme.custom.mm.top.topbarview.bus;

import Y.d;
import android.annotation.SuppressLint;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera2.compat.theme.custom.mm.top.LiveVideoQualityImageView;
import com.xiaomi.onetrack.util.ab;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
public class LiveVideoQualityImageViewHolder extends TopBarViewHolder {
    public LiveVideoQualityImageViewHolder(@NonNull View view) {
        super(view);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarViewHolder
    @SuppressLint({"AndroidLog"})
    public void updateView(h hVar) {
        View view = this.itemView;
        if (view instanceof LiveVideoQualityImageView) {
            LiveVideoQualityImageView liveVideoQualityImageView = (LiveVideoQualityImageView) view;
            int iA = d.f10231c.a(R.color.top_config_color_mm, hVar.f27843n);
            liveVideoQualityImageView.setColorFilter(Y.a.c(iA, true), iA);
            int[] iArr = hVar.b;
            String[] strArr = hVar.f27834c;
            if (iArr == null || iArr.length < 2) {
                return;
            }
            liveVideoQualityImageView.setViewImageRes(iArr[0]);
            if (strArr == null || strArr.length != 2) {
                return;
            }
            String str = this.itemView.getResources().getString(R.string.fdc) + ab.b + strArr[0];
            Log.d("LiveVideoQualityImageViewHolder", "updateView: " + str);
            liveVideoQualityImageView.setImageContentDescription(str);
        }
    }
}
