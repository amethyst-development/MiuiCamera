package com.android.camera.fragment.manually.adapter;

import A.C0535a3;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.math.MathUtils;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14358l;

    @Override // com.android.camera.fragment.manually.adapter.a
    public final void d() {
        float f10 = 119;
        this.f14341g = 100.0f / f10;
        String componentValue = this.b.getComponentValue(this.f14339c);
        this.f14340f = componentValue;
        this.f14342h = 0;
        try {
            this.f14358l = Integer.parseInt(componentValue);
        } catch (NumberFormatException unused) {
            this.f14358l = 1000;
        }
        if (C0535a3.q(Integer.parseInt(this.f14340f)) == 0) {
            this.f14342h = 121 - Math.round(((Float.parseFloat(this.f14340f) / 990.0f) * f10) + 1.0f);
        }
    }

    @Override // com.android.camera.fragment.manually.adapter.a
    public final String e(float f10) {
        float fAbs = Math.abs(f10);
        if (fAbs < 20.0f) {
            this.f14342h = 0;
            return String.valueOf(1000);
        }
        this.f14342h = MathUtils.clamp(Math.round((((fAbs - 20.0f) / 100.0f) * 119) + 1.0f), 1, 120);
        return String.valueOf(MathUtils.clamp((Math.round(((120.0f - fAbs) * 1000.0f) / 100.0f) / 10) * 10, 0, 990));
    }

    @Override // com.android.camera.fragment.manually.adapter.a
    public final void f(float f10, int i10) {
        this.mRotateAngle = f10;
        this.e = f10;
        int i11 = this.f14342h;
        String strE = e(f10);
        int i12 = this.f14342h;
        int i13 = Integer.parseInt(strE);
        if (this.f14358l != i13) {
            this.f14358l = i13;
        }
        if (!strE.equals(this.f14340f)) {
            this.b.setComponentValue(this.f14339c, strE);
            FragmentCineManuallyExtra fragmentCineManuallyExtra = this.d;
            if (fragmentCineManuallyExtra != null) {
                fragmentCineManuallyExtra.onManuallyDataChanged(this.b, this.f14340f, strE, false, this.f14339c, i10);
            }
            this.f14340f = strE;
        }
        if (i10 == 1) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_common";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.a(new H4.f("focus_position", strE, 1));
            iVar.d();
        }
        g(i11, i12);
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Drawable getDrawable(int i10) {
        if (i10 == 0) {
            return this.f14338a.getDrawable(R.drawable.ic_manually_extra_scale_auto);
        }
        if (1 == i10) {
            return this.f14338a.getDrawable(R.drawable.ic_manually_extra_scale_focus_near);
        }
        if (120 == i10) {
            return this.f14338a.getDrawable(R.drawable.ic_manually_extra_scale_focus_far);
        }
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Rect getDrawableDestRect(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Rect getDrawableSrcRect(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Bitmap getDrawableView(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final int getItemCount() {
        return 121;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getRotateAngle() {
        if (this.f14342h == 0) {
            this.e = 0.0f;
        } else {
            this.e = -(((r0 - 1) * this.f14341g) + 20.0f);
        }
        return this.e;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isEnable() {
        return false;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isMajorTickMarkSelected(float f10, int i10) {
        float fAbs = Math.abs(f10);
        float f11 = this.f14341g;
        return fAbs >= 20.0f - (f11 / 2.0f) && fAbs <= (f11 / 2.0f) + 20.0f;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isStopPoint(int i10) {
        return 120 == i10 || i10 == 0 || 1 == i10;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public final void onCustomWheelScroll(boolean z4) {
        d();
        int i10 = this.f14342h;
        int i11 = this.f14358l;
        String strValueOf = String.valueOf(1000);
        int i12 = z4 ? i11 - 10 : i11 + 10;
        int iRound = 0;
        int iClamp = MathUtils.clamp(i12, 0, 1000);
        if (C0535a3.q(iClamp) == 0) {
            strValueOf = String.valueOf(iClamp);
            iRound = 121 - Math.round(((iClamp / 990.0f) * 119) + 1.0f);
            this.f14342h = iRound;
        }
        String str = strValueOf;
        if (!str.equals(this.f14340f)) {
            this.b.setComponentValue(this.f14339c, str);
            FragmentCineManuallyExtra fragmentCineManuallyExtra = this.d;
            if (fragmentCineManuallyExtra != null) {
                fragmentCineManuallyExtra.onManuallyDataChanged(this.b, this.f14340f, str, false, this.f14339c, 8);
            }
            this.f14340f = str;
        }
        g(i10, iRound);
        this.f14340f = str;
    }
}
