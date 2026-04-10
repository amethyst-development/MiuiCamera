package com.android.camera.fragment.manually.adapter;

import androidx.core.math.MathUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends a {
    @Override // com.android.camera.fragment.manually.adapter.a
    public final void d() {
        this.f14340f = this.b.getComponentValue(this.f14339c);
        this.f14341g = 100.0f / (getItemCount() - 1);
        this.f14342h = a();
    }

    @Override // com.android.camera.fragment.manually.adapter.a
    public final String e(float f10) {
        int iClamp = MathUtils.clamp(Math.round((Math.abs(f10) / 100.0f) * (getItemCount() - 1)), 0, getItemCount() - 1);
        this.f14342h = iClamp;
        return this.f14343i.get(iClamp).f12804p;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getItemAngle(int i10) {
        return i10 == 0 ? b(getRotateAngle()) : b(this.f14341g);
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getMinRotateAngle() {
        return -100.0f;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getRotateAngle() {
        float f10 = -(this.f14342h * this.f14341g);
        this.e = f10;
        return f10;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final String getScaleTextValue(int i10) {
        if (isStopPoint(i10) && h(i10)) {
            return this.f14343i.get(i10).f12802n;
        }
        return null;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isEnable() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isStopPoint(int i10) {
        return i10 % ((getItemCount() - 1) / 4) == 0;
    }
}
