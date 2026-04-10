package com.android.camera.fragment.manually.adapter;

import android.graphics.drawable.Drawable;
import androidx.core.math.MathUtils;
import com.android.camera.R;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends a {
    @Override // com.android.camera.fragment.manually.adapter.a
    public final void d() {
        this.f14340f = this.b.getComponentValue(this.f14339c);
        this.f14341g = 100.0f / (getItemCount() - 2);
        this.f14342h = a();
    }

    @Override // com.android.camera.fragment.manually.adapter.a
    public final String e(float f10) {
        int iClamp;
        float fAbs = Math.abs(f10);
        if (i()) {
            iClamp = MathUtils.clamp(fAbs <= 10.0f ? 0 : MathUtils.clamp(Math.round(((fAbs - 20.0f) / 100.0f) * (getItemCount() - 2)) + 1, 1, Math.max(getItemCount() - 1, 0)), 0, Math.max(getItemCount() - 1, 0));
        } else {
            iClamp = MathUtils.clamp(Math.round((fAbs / 100.0f) * (getItemCount() - 1)), 0, getItemCount() - 1);
        }
        this.f14342h = iClamp;
        return this.f14343i.get(iClamp).f12804p;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Drawable getDrawable(int i10) {
        if (SessionDescription.SUPPORTED_SDP_VERSION.equals(this.f14343i.get(i10).f12804p) && i10 == 0) {
            return this.f14338a.getDrawable(R.drawable.ic_manually_extra_scale_auto);
        }
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getItemAngle(int i10) {
        return i() ? super.getItemAngle(i10) : i10 == 0 ? b(getRotateAngle()) : b(this.f14341g);
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getRotateAngle() {
        if (i()) {
            return super.getRotateAngle();
        }
        float f10 = -(this.f14342h * this.f14341g);
        this.e = f10;
        return f10;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final String getScaleTextValue(int i10) {
        int i11;
        if (i() && i10 != 0 && isStopPoint(i10) && h(i10) && -1 != (i11 = this.f14343i.get(i10).f12799k)) {
            return this.f14338a.getResources().getString(i11);
        }
        return null;
    }

    public final boolean i() {
        com.android.camera.data.data.c cVar = this.b;
        if (cVar == null || cVar.getItems() == null || cVar.getItems().isEmpty()) {
            return false;
        }
        return SessionDescription.SUPPORTED_SDP_VERSION.equals(cVar.getItems().get(0).f12804p);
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
