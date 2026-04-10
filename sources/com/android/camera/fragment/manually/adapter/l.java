package com.android.camera.fragment.manually.adapter;

import android.graphics.drawable.Drawable;
import androidx.core.math.MathUtils;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends a {
    @Override // com.android.camera.fragment.manually.adapter.a
    public final void d() {
        this.f14340f = this.b.getComponentValue(this.f14339c);
        this.f14341g = 100.0f / (getItemCount() - 2);
        this.f14342h = a();
    }

    @Override // com.android.camera.fragment.manually.adapter.a
    public final String e(float f10) {
        float fAbs = Math.abs(f10);
        int iClamp = MathUtils.clamp(fAbs <= 10.0f ? 0 : MathUtils.clamp(Math.round(((fAbs - 20.0f) / 100.0f) * (getItemCount() - 2)) + 1, 1, getItemCount() - 1), 0, getItemCount() - 1);
        this.f14342h = iClamp;
        return this.f14343i.get(iClamp).f12804p;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Drawable getDrawable(int i10) {
        if (i10 == 0) {
            return this.f14338a.getDrawable(R.drawable.ic_manually_extra_scale_auto);
        }
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final String getScaleTextValue(int i10) {
        int i11;
        if (i10 == 0 || !isStopPoint(i10) || !h(i10) || -1 == (i11 = this.f14343i.get(i10).f12799k)) {
            return null;
        }
        return this.f14338a.getResources().getString(i11);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isEnable() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isStopPoint(int i10) {
        int itemCount;
        int itemCount2;
        return i10 == 0 || i10 == 1 || i10 == (itemCount2 = (itemCount = getItemCount() - 1) / 3) || i10 == itemCount2 * 2 || i10 == itemCount;
    }
}
