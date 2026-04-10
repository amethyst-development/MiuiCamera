package com.android.camera.fragment.manually.adapter;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.math.MathUtils;
import b0.C1311m0;
import com.android.camera.R;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {
    @Override // com.android.camera.fragment.manually.adapter.a
    public final void d() {
        this.f14340f = this.b.getComponentValue(this.f14339c);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.A() == 1) {
            this.f14341g = 20.0f;
        } else {
            this.f14341g = 100.0f / (getItemCount() - 2);
        }
        this.f14342h = a();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    @Override // com.android.camera.fragment.manually.adapter.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String e(float f10) {
        int iClamp;
        float fAbs = Math.abs(f10);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.A() == 1) {
            iClamp = fAbs <= 10.0f ? 0 : (int) ((fAbs - 10.0f) / (this.f14341g / 2.0f));
        } else if (fAbs > 10.0f) {
            iClamp = MathUtils.clamp(Math.round(((fAbs - 20.0f) / 100.0f) * (getItemCount() - 2)) + 1, 1, getItemCount() - 1);
        }
        int iClamp2 = MathUtils.clamp(iClamp, 0, getItemCount() - 1);
        List<com.android.camera.data.data.d> list = this.f14343i;
        if (list == null || list.size() <= 0 || iClamp2 < 0 || iClamp2 >= this.f14343i.size()) {
            return this.b.getDefaultValue(this.f14339c);
        }
        this.f14342h = iClamp2;
        return this.f14343i.get(iClamp2).f12804p;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getCurrentAngle() {
        return this.e;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Drawable getDrawable(int i10) {
        if (X.a.b.equals(this.f14343i.get(i10).f12804p)) {
            return this.f14338a.getDrawable(R.drawable.ic_manually_extra_scale_auto);
        }
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Rect getDrawableDestRect(int i10) {
        return new Rect(0, 0, 20, 20);
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Rect getDrawableSrcRect(int i10) {
        return new Rect(0, 0, 20, 20);
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Bitmap getDrawableView(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final int getItemCount() {
        com.android.camera.data.data.c cVar = this.b;
        if (cVar instanceof C1311m0) {
            return cVar.getItems().size();
        }
        return 0;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final int getItemType(int i10) {
        return i10 == 0 ? 0 : 1;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getMinRotateAngle() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.A() == 1) {
            return -(((this.b.getItems().size() - 1) * this.f14341g) + 20.0f);
        }
        return -120.0f;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final String getScaleTextValue(int i10) {
        String str = X.a.b;
        com.android.camera.data.data.c cVar = this.b;
        if (str.equals(cVar.getItems().get(i10).f12804p) || !h(i10)) {
            return null;
        }
        return Float.parseFloat(cVar.getItems().get(i10).f12804p) + "";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isEnable() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isStopPoint(int i10) {
        return true;
    }
}
